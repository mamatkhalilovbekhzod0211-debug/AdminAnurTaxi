package uz.bekhzod0211.adminanurtaxi.navigation

import kotlinx.coroutines.flow.MutableSharedFlow
import jakarta.inject.Inject
import jakarta.inject.Singleton

@Singleton
class NavigationDispatcher @Inject constructor() : AppNavigator, NavigationHandler {
    override val navBuffer = MutableSharedFlow<NavigationArg>()
    private suspend fun navigate(arg: NavigationArg){
        navBuffer.emit(arg)
    }

    override suspend fun navigate(screen: AppScreen) {
        navigate {
            push(screen)
        }
    }

    override suspend fun replace(screen: AppScreen) {
        navigate {
            replace(screen)
        }
    }

    override suspend fun replaceAll(list: List<AppScreen>) {
        navigate {
            replaceAll(list)
        }
    }

    override suspend fun back() {
        navigate {
            pop()
        }
    }

}