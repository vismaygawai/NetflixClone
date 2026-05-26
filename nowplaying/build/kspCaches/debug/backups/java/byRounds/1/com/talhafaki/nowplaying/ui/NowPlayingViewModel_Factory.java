package com.talhafaki.nowplaying.ui;

import com.talhafaki.nowplaying.data.NowPlayingRepository;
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
public final class NowPlayingViewModel_Factory implements Factory<NowPlayingViewModel> {
  private final Provider<NowPlayingRepository> nowPlayingRepositoryProvider;

  public NowPlayingViewModel_Factory(Provider<NowPlayingRepository> nowPlayingRepositoryProvider) {
    this.nowPlayingRepositoryProvider = nowPlayingRepositoryProvider;
  }

  @Override
  public NowPlayingViewModel get() {
    return newInstance(nowPlayingRepositoryProvider.get());
  }

  public static NowPlayingViewModel_Factory create(
      Provider<NowPlayingRepository> nowPlayingRepositoryProvider) {
    return new NowPlayingViewModel_Factory(nowPlayingRepositoryProvider);
  }

  public static NowPlayingViewModel newInstance(NowPlayingRepository nowPlayingRepository) {
    return new NowPlayingViewModel(nowPlayingRepository);
  }
}
