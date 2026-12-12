package uz.bakhrom.game2048.app

import android.app.Application
import uz.bakhrom.game2048.repository.AppRepository
import uz.bakhrom.game2048.settings.Settings

class App : Application() {
    override fun onCreate() {
        Settings.init(this)
        AppRepository.init(this)
        super.onCreate()
    }
}