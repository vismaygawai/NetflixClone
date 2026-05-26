package com.talhafaki.upcoming.data;

import com.talhafaki.domain.usecase.UpcomingUseCase;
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
public final class UpcomingDataSource_Factory implements Factory<UpcomingDataSource> {
  private final Provider<UpcomingUseCase> upcomingUseCaseProvider;

  public UpcomingDataSource_Factory(Provider<UpcomingUseCase> upcomingUseCaseProvider) {
    this.upcomingUseCaseProvider = upcomingUseCaseProvider;
  }

  @Override
  public UpcomingDataSource get() {
    return newInstance(upcomingUseCaseProvider.get());
  }

  public static UpcomingDataSource_Factory create(
      Provider<UpcomingUseCase> upcomingUseCaseProvider) {
    return new UpcomingDataSource_Factory(upcomingUseCaseProvider);
  }

  public static UpcomingDataSource newInstance(UpcomingUseCase upcomingUseCase) {
    return new UpcomingDataSource(upcomingUseCase);
  }
}
