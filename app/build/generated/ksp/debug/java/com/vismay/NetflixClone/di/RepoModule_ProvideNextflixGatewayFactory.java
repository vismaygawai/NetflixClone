package com.vismay.NetflixClone.di;

import com.vismay.data.NetflixRepository;
import com.vismay.domain.gateway.NetflixGateway;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class RepoModule_ProvideNextflixGatewayFactory implements Factory<NetflixGateway> {
  private final Provider<NetflixRepository> nextflixRepositoryProvider;

  public RepoModule_ProvideNextflixGatewayFactory(
      Provider<NetflixRepository> nextflixRepositoryProvider) {
    this.nextflixRepositoryProvider = nextflixRepositoryProvider;
  }

  @Override
  public NetflixGateway get() {
    return provideNextflixGateway(nextflixRepositoryProvider.get());
  }

  public static RepoModule_ProvideNextflixGatewayFactory create(
      Provider<NetflixRepository> nextflixRepositoryProvider) {
    return new RepoModule_ProvideNextflixGatewayFactory(nextflixRepositoryProvider);
  }

  public static NextflixGateway provideNextflixGateway(NextflixRepository nextflixRepository) {
    return Preconditions.checkNotNullFromProvides(RepoModule.INSTANCE.provideNextflixGateway(nextflixRepository));
  }
}
