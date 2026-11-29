package bond.redowansky.redroid.db

import javax.inject.Inject
import javax.inject.Singleton
import bond.redowansky.redroid.database.FDroidDatabase
import bond.redowansky.redroid.database.FDroidFixture
import bond.redowansky.redroid.repo.RepoPreLoader

@Singleton
class InitialData @Inject constructor(private val repoPreLoader: RepoPreLoader) : FDroidFixture {
  override fun prePopulateDb(db: FDroidDatabase) {
    repoPreLoader.addPreloadedRepositories(db)
    // we are kicking off the initial update from the UI,
    // not here to account for metered connection
  }
}
