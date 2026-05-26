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
public final class NowPlayingRepository_Factory implements Factory<NowPlayingRepository> {
  private final Provider<NowPlayingUseCase> nowPlayingUseCaseProvider;

  public NowPlayingRepository_Factory(Provider<NowPlayingUseCase> nowPlayingUseCaseProvider) {
    this.nowPlayingUseCaseProvider = nowPlayingUseCaseProvider;
  }

  @Override
  public NowPlayingRepository get() {
    return newInstance(nowPlayingUseCaseProvider.get());
  }

  public static NowPlayingRepository_Factory create(
      Provider<NowPlayingUseCase> nowPlayingUseCaseProvider) {
    return new NowPlayingRepository_Factory(nowPlayingUseCaseProvider);
  }

  public static NowPlayingRepository newInstance(NowPlayingUseCase nowPlayingUseCase) {
    return new NowPlayingRepository(nowPlayingUseCase);
  }
}
