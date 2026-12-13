package com.fleaudie.novashop.feature.account
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fleaudie.novashop.domain.model.*
import com.fleaudie.novashop.domain.repository.AccountRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
data class AccountUiState(val account: Account = Account(), val loading: Boolean = true, val busy: Boolean = false, val error: String? = null, val saved: Boolean = false)
sealed interface AccountAction {
    data class SaveProfile(val value: UserProfile): AccountAction
    data class SaveAddress(val value: SavedAddress): AccountAction
    data class Primary(val id: Long): AccountAction
    data class Delete(val id: Long): AccountAction
    data object Retry: AccountAction
}
@HiltViewModel class AccountViewModel @Inject constructor(private val repository: AccountRepository): ViewModel() {
    private val mutable = MutableStateFlow(AccountUiState())
    val state = mutable.asStateFlow()
    private var observer: Job? = null
    init { observe() }
    private fun observe() { observer?.cancel(); observer = viewModelScope.launch {
        mutable.update { it.copy(loading = true, error = null) }
        try { repository.observe().collect { account -> mutable.update { it.copy(account = account, loading = false) } } }
        catch (e: CancellationException) { throw e } catch (_: Exception) { mutable.update { it.copy(loading = false, error = "Could not load account.") } }
    } }
    fun action(action: AccountAction) {
        if (mutable.value.busy) return
        if (action == AccountAction.Retry) { observe(); return }
        mutable.update { it.copy(busy = true, error = null, saved = false) }
        viewModelScope.launch {
            try { when(action) {
                is AccountAction.SaveProfile -> repository.save(action.value)
                is AccountAction.SaveAddress -> repository.save(action.value)
                is AccountAction.Primary -> repository.primary(action.id)
                is AccountAction.Delete -> repository.delete(action.id)
                AccountAction.Retry -> Unit
            }; mutable.update { it.copy(busy = false, saved = true) } }
            catch (e: CancellationException) { throw e } catch (_: Exception) { mutable.update { it.copy(busy = false, error = "Could not save changes. Please try again.") } }
        }
    }
}
