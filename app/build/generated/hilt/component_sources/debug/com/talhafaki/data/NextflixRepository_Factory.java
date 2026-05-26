package com.talhafaki.data;

import com.talhafaki.data.remote.RemoteDataSource;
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
public final class NextflixRepository_Factory implements Factory<NextflixRepository> {
  private final Provider<RemoteDataSource> remoteDataSourceProvider;

  public NextflixRepository_Factory(Provider<RemoteDataSource> remoteDataSourceProvider) {
    this.remoteDataSourceProvider = remoteDataSourceProvider;
  }

  @Override
  public NextflixRepository get() {
    return newInstance(remoteDataSourceProvider.get());
  }

  public static NextflixRepository_Factory create(
      Provider<RemoteDataSource> remoteDataSourceProvider) {
    return new NextflixRepository_Factory(remoteDataSourceProvider);
  }

  public static NextflixRepository newInstance(RemoteDataSource remoteDataSource) {
    return new NextflixRepository(remoteDataSource);
  }
}
