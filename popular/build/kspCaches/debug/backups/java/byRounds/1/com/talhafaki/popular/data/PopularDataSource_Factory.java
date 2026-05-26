package com.talhafaki.popular.data;

import com.talhafaki.domain.usecase.PopularUseCase;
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
public final class PopularDataSource_Factory implements Factory<PopularDataSource> {
  private final Provider<PopularUseCase> popularUseCaseProvider;

  public PopularDataSource_Factory(Provider<PopularUseCase> popularUseCaseProvider) {
    this.popularUseCaseProvider = popularUseCaseProvider;
  }

  @Override
  public PopularDataSource get() {
    return newInstance(popularUseCaseProvider.get());
  }

  public static PopularDataSource_Factory create(Provider<PopularUseCase> popularUseCaseProvider) {
    return new PopularDataSource_Factory(popularUseCaseProvider);
  }

  public static PopularDataSource newInstance(PopularUseCase popularUseCase) {
    return new PopularDataSource(popularUseCase);
  }
}
