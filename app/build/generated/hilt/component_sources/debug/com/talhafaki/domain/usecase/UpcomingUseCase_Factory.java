package com.talhafaki.domain.usecase;

import com.talhafaki.domain.gateway.NextflixGateway;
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
public final class UpcomingUseCase_Factory implements Factory<UpcomingUseCase> {
  private final Provider<NextflixGateway> nextflixGatewayProvider;

  public UpcomingUseCase_Factory(Provider<NextflixGateway> nextflixGatewayProvider) {
    this.nextflixGatewayProvider = nextflixGatewayProvider;
  }

  @Override
  public UpcomingUseCase get() {
    return newInstance(nextflixGatewayProvider.get());
  }

  public static UpcomingUseCase_Factory create(Provider<NextflixGateway> nextflixGatewayProvider) {
    return new UpcomingUseCase_Factory(nextflixGatewayProvider);
  }

  public static UpcomingUseCase newInstance(NextflixGateway nextflixGateway) {
    return new UpcomingUseCase(nextflixGateway);
  }
}
