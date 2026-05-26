package com.vismay.upcoming.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.vismay.upcoming.data.UpcomingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class UpcomingViewModel @Inject constructor(
    upcomingRepository: UpcomingRepository,
) : ViewModel() {

    val upcomingList = upcomingRepository.upcoming().cachedIn(viewModelScope)

}
