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
public final class PopularUseCase_Factory implements Factory<PopularUseCase> {
  private final Provider<NextflixGateway> nextflixGatewayProvider;

  public PopularUseCase_Factory(Provider<NextflixGateway> nextflixGatewayProvider) {
    this.nextflixGatewayProvider = nextflixGatewayProvider;
  }

  @Override
  public PopularUseCase get() {
    return newInstance(nextflixGatewayProvider.get());
  }

  public static PopularUseCase_Factory create(Provider<NextflixGateway> nextflixGatewayProvider) {
    return new PopularUseCase_Factory(nextflixGatewayProvider);
  }

  public static PopularUseCase newInstance(NextflixGateway nextflixGateway) {
    return new PopularUseCase(nextflixGateway);
  }
}
