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
public final class PopularRepository_Factory implements Factory<PopularRepository> {
  private final Provider<PopularUseCase> popularUseCaseProvider;

  public PopularRepository_Factory(Provider<PopularUseCase> popularUseCaseProvider) {
    this.popularUseCaseProvider = popularUseCaseProvider;
  }

  @Override
  public PopularRepository get() {
    return newInstance(popularUseCaseProvider.get());
  }

  public static PopularRepository_Factory create(Provider<PopularUseCase> popularUseCaseProvider) {
    return new PopularRepository_Factory(popularUseCaseProvider);
  }

  public static PopularRepository newInstance(PopularUseCase popularUseCase) {
    return new PopularRepository(popularUseCase);
  }
}
