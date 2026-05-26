package com.vismay.popular.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.vismay.popular.data.PopularRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class PopularViewModel @Inject constructor(
    private val popularRepository: PopularRepository,
) : ViewModel() {

    val popularList = popularRepository.popular().cachedIn(viewModelScope)
}
