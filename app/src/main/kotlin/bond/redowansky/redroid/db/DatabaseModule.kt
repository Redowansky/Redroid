package bond.redowansky.redroid.db

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import bond.redowansky.redroid.BuildConfig
import bond.redowansky.redroid.database.FDroidDatabase
import bond.redowansky.redroid.database.FDroidDatabaseHolder

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
  @Provides
  @Singleton
  fun provideFDroidDatabase(
    @ApplicationContext context: Context,
    initialData: InitialData,
  ): FDroidDatabase {
    return FDroidDatabaseHolder.getDb(
      context,
      "fdroid_db",
      initialData,
      logSlowQueries = BuildConfig.DEBUG,
    )
  }
}
