package sp.bvantur.TraceFlow.sample

import android.app.Application
import sp.bvantur.TraceFlow.sample.di.initKoin

class SampleApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin()
    }
}
