package com.talhafaki.popular.ui;

import com.talhafaki.popular.data.PopularRepository;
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
public final class PopularViewModel_Factory implements Factory<PopularViewModel> {
  private final Provider<PopularRepository> popularRepositoryProvider;

  public PopularViewModel_Factory(Provider<PopularRepository> popularRepositoryProvider) {
    this.popularRepositoryProvider = popularRepositoryProvider;
  }

  @Override
  public PopularViewModel get() {
    return newInstance(popularRepositoryProvider.get());
  }

  public static PopularViewModel_Factory create(
      Provider<PopularRepository> popularRepositoryProvider) {
    return new PopularViewModel_Factory(popularRepositoryProvider);
  }

  public static PopularViewModel newInstance(PopularRepository popularRepository) {
    return new PopularViewModel(popularRepository);
  }
}
