package com.talhafaki.upcoming.ui;

import com.talhafaki.upcoming.data.UpcomingRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class UpcomingViewModel_Factory implements Factory<UpcomingViewModel> {
  private final Provider<UpcomingRepository> upcomingRepositoryProvider;

  public UpcomingViewModel_Factory(Provider<UpcomingRepository> upcomingRepositoryProvider) {
    this.upcomingRepositoryProvider = upcomingRepositoryProvider;
  }

  @Override
  public UpcomingViewModel get() {
    return newInstance(upcomingRepositoryProvider.get());
  }

  public static UpcomingViewModel_Factory create(
      Provider<UpcomingRepository> upcomingRepositoryProvider) {
    return new UpcomingViewModel_Factory(upcomingRepositoryProvider);
  }

  public static UpcomingViewModel newInstance(UpcomingRepository upcomingRepository) {
    return new UpcomingViewModel(upcomingRepository);
  }
}
