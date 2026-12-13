package com.fleaudie.novashop.data.repository
import androidx.room.withTransaction
import com.fleaudie.novashop.data.local.*
import com.fleaudie.novashop.domain.model.*
import com.fleaudie.novashop.domain.repository.AccountRepository
import kotlinx.coroutines.flow.combine
import javax.inject.Inject
class DefaultAccountRepository @Inject constructor(private val db: ProductDatabase): AccountRepository {
    private val dao = db.account()
    override fun observe() = combine(dao.profile(), dao.addresses()) { p, rows -> Account(p?.let { UserProfile(it.first,it.last,it.email,it.phone) } ?: UserProfile(), rows.map { SavedAddress(it.id,it.label,DeliveryAddress(it.name,it.email,it.street,it.city,it.postalCode,it.country),it.isPrimary) }) }
    override suspend fun save(profile: UserProfile) { require(profile.valid()); dao.saveProfile(ProfileEntity(first=profile.first.trim(),last=profile.last.trim(),email=profile.email.trim(),phone=profile.phone.trim())) }
    override suspend fun save(address: SavedAddress) { require(address.label.isNotBlank() && address.address.errors().isEmpty()); db.withTransaction {
        val a = address.address
        val primary = address.primary || dao.all().none { it.isPrimary }
        if (primary) dao.clearPrimary()
        dao.saveAddress(AddressEntity(address.id,address.label.trim(),a.name,a.email,a.street,a.city,a.postalCode,a.country,primary))
        val rows = dao.all(); if (rows.none { it.isPrimary }) rows.firstOrNull()?.let { dao.primary(it.id) }
    } }
    override suspend fun primary(id: Long) { db.withTransaction { require(dao.all().any { it.id == id }); dao.clearPrimary(); dao.primary(id) } }
    override suspend fun delete(id: Long) { db.withTransaction { dao.delete(id); val rows = dao.all(); if (rows.none { it.isPrimary }) rows.firstOrNull()?.let { dao.primary(it.id) } } }
}
