package com.talhafaki.nowplaying.data;

import com.talhafaki.domain.usecase.NowPlayingUseCase;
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
public final class NowPlayingDataSource_Factory implements Factory<NowPlayingDataSource> {
  private final Provider<NowPlayingUseCase> nowPlayingUseCaseProvider;

  public NowPlayingDataSource_Factory(Provider<NowPlayingUseCase> nowPlayingUseCaseProvider) {
    this.nowPlayingUseCaseProvider = nowPlayingUseCaseProvider;
  }

  @Override
  public NowPlayingDataSource get() {
    return newInstance(nowPlayingUseCaseProvider.get());
  }

  public static NowPlayingDataSource_Factory create(
      Provider<NowPlayingUseCase> nowPlayingUseCaseProvider) {
    return new NowPlayingDataSource_Factory(nowPlayingUseCaseProvider);
  }

  public static NowPlayingDataSource newInstance(NowPlayingUseCase nowPlayingUseCase) {
    return new NowPlayingDataSource(nowPlayingUseCase);
  }
}
