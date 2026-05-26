package com.talhafaki.data.remote;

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
public final class RemoteDataSource_Factory implements Factory<RemoteDataSource> {
  private final Provider<NextflixService> nextflixServiceProvider;

  public RemoteDataSource_Factory(Provider<NextflixService> nextflixServiceProvider) {
    this.nextflixServiceProvider = nextflixServiceProvider;
  }

  @Override
  public RemoteDataSource get() {
    return newInstance(nextflixServiceProvider.get());
  }

  public static RemoteDataSource_Factory create(Provider<NextflixService> nextflixServiceProvider) {
    return new RemoteDataSource_Factory(nextflixServiceProvider);
  }

  public static RemoteDataSource newInstance(NextflixService nextflixService) {
    return new RemoteDataSource(nextflixService);
  }
}
