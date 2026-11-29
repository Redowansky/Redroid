package bond.redowansky.redroid.utils

sealed class Loadable<T>

class Loading<T> : Loadable<T>()

class Loaded<T>(val value: T) : Loadable<T>()
