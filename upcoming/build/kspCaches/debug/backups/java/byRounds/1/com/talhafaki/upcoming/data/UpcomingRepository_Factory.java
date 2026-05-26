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
public final class UpcomingRepository_Factory implements Factory<UpcomingRepository> {
  private final Provider<UpcomingUseCase> upcomingUseCaseProvider;

  public UpcomingRepository_Factory(Provider<UpcomingUseCase> upcomingUseCaseProvider) {
    this.upcomingUseCaseProvider = upcomingUseCaseProvider;
  }

  @Override
  public UpcomingRepository get() {
    return newInstance(upcomingUseCaseProvider.get());
  }

  public static UpcomingRepository_Factory create(
      Provider<UpcomingUseCase> upcomingUseCaseProvider) {
    return new UpcomingRepository_Factory(upcomingUseCaseProvider);
  }

  public static UpcomingRepository newInstance(UpcomingUseCase upcomingUseCase) {
    return new UpcomingRepository(upcomingUseCase);
  }
}
