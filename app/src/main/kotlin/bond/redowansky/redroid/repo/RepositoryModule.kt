package bond.redowansky.redroid.repo

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import bond.redowansky.redroid.CompatibilityChecker
import bond.redowansky.redroid.database.FDroidDatabase
import bond.redowansky.redroid.download.DownloaderFactory
import bond.redowansky.redroid.download.HttpManager
import bond.redowansky.redroid.index.RepoManager

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
  @Provides
  @Singleton
  fun provideRepoManager(
    @ApplicationContext context: Context,
    db: FDroidDatabase,
    downloaderFactory: DownloaderFactory,
    httpManager: HttpManager,
    compatibilityChecker: CompatibilityChecker,
  ): RepoManager =
    RepoManager(
      context = context,
      db = db,
      downloaderFactory = downloaderFactory,
      httpManager = httpManager,
      compatibilityChecker = compatibilityChecker,
    )
}
