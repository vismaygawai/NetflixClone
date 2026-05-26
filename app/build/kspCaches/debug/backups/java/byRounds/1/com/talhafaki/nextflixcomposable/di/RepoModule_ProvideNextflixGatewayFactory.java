package com.talhafaki.nextflixcomposable.di;

import com.talhafaki.data.NextflixRepository;
import com.talhafaki.domain.gateway.NextflixGateway;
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
public final class RepoModule_ProvideNextflixGatewayFactory implements Factory<NextflixGateway> {
  private final Provider<NextflixRepository> nextflixRepositoryProvider;

  public RepoModule_ProvideNextflixGatewayFactory(
      Provider<NextflixRepository> nextflixRepositoryProvider) {
    this.nextflixRepositoryProvider = nextflixRepositoryProvider;
  }

  @Override
  public NextflixGateway get() {
    return provideNextflixGateway(nextflixRepositoryProvider.get());
  }

  public static RepoModule_ProvideNextflixGatewayFactory create(
      Provider<NextflixRepository> nextflixRepositoryProvider) {
    return new RepoModule_ProvideNextflixGatewayFactory(nextflixRepositoryProvider);
  }

  public static NextflixGateway provideNextflixGateway(NextflixRepository nextflixRepository) {
    return Preconditions.checkNotNullFromProvides(RepoModule.INSTANCE.provideNextflixGateway(nextflixRepository));
  }
}
