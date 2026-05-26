package com.talhafaki.nextflixcomposable.di;

import com.talhafaki.data.remote.NextflixService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import retrofit2.Retrofit;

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
public final class NetworkModule_ProvideDisneyServiceFactory implements Factory<NextflixService> {
  private final Provider<Retrofit> retrofitProvider;

  public NetworkModule_ProvideDisneyServiceFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public NextflixService get() {
    return provideDisneyService(retrofitProvider.get());
  }

  public static NetworkModule_ProvideDisneyServiceFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvideDisneyServiceFactory(retrofitProvider);
  }

  public static NextflixService provideDisneyService(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideDisneyService(retrofit));
  }
}
