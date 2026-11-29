package bond.redowansky.redroid.updates

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import bond.redowansky.redroid.CompatibilityChecker
import bond.redowansky.redroid.CompatibilityCheckerImpl
import bond.redowansky.redroid.UpdateChecker
import bond.redowansky.redroid.database.DbAppChecker
import bond.redowansky.redroid.database.DbUpdateChecker
import bond.redowansky.redroid.database.FDroidDatabase

@Module
@InstallIn(SingletonComponent::class)
object UpdatesModule {
  @Provides
  @Singleton
  fun provideCompatibilityChecker(@ApplicationContext context: Context): CompatibilityChecker {
    return CompatibilityCheckerImpl(context.packageManager)
  }

  @Provides
  @Singleton
  fun provideUpdateChecker(compatibilityChecker: CompatibilityChecker): UpdateChecker {
    return UpdateChecker(compatibilityChecker)
  }

  @Provides
  @Singleton
  fun provideDbAppChecker(
    @ApplicationContext context: Context,
    db: FDroidDatabase,
    updateChecker: UpdateChecker,
    compatibilityChecker: CompatibilityChecker,
  ): DbAppChecker {
    return DbAppChecker(db, context, compatibilityChecker, updateChecker)
  }

  @Provides
  @Singleton
  fun provideDbUpdateChecker(
    @ApplicationContext context: Context,
    db: FDroidDatabase,
    updateChecker: UpdateChecker,
    compatibilityChecker: CompatibilityChecker,
  ): DbUpdateChecker {
    return DbUpdateChecker(db, context.packageManager, compatibilityChecker, updateChecker)
  }
}
