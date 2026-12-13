package com.fleaudie.novashop.feature.home
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.*
@dagger.hilt.android.lifecycle.HiltViewModel
class HomeViewModel @javax.inject.Inject constructor() : ViewModel() {
 private val _state = MutableStateFlow(HomeUiState())
 val state = _state.asStateFlow()
 fun onAction(action: HomeAction) { _state.update { state ->
  when(action) {
   is HomeAction.Search -> state.copy(query=action.query)
   is HomeAction.Category -> state.copy(category=action.name)
   is HomeAction.ToggleFavorite -> state.copy(saved=if(action.name in state.saved) state.saved-action.name else state.saved+action.name)
   HomeAction.Reset -> state.copy(category="All", query="")
  }
 } }
}
