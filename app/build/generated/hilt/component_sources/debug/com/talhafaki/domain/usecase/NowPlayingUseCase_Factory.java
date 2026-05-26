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
public final class NowPlayingUseCase_Factory implements Factory<NowPlayingUseCase> {
  private final Provider<NextflixGateway> nextflixGatewayProvider;

  public NowPlayingUseCase_Factory(Provider<NextflixGateway> nextflixGatewayProvider) {
    this.nextflixGatewayProvider = nextflixGatewayProvider;
  }

  @Override
  public NowPlayingUseCase get() {
    return newInstance(nextflixGatewayProvider.get());
  }

  public static NowPlayingUseCase_Factory create(
      Provider<NextflixGateway> nextflixGatewayProvider) {
    return new NowPlayingUseCase_Factory(nextflixGatewayProvider);
  }

  public static NowPlayingUseCase newInstance(NextflixGateway nextflixGateway) {
    return new NowPlayingUseCase(nextflixGateway);
  }
}
