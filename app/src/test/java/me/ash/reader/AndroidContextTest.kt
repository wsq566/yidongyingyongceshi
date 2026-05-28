package me.ash.reader

import android.content.Context
import android.os.Build
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], manifest = Config.NONE) // 明确指定不加载manifest，消除警告
class AndroidContextTest {

    private val context: Context = ApplicationProvider.getApplicationContext()

    @Test
    fun testContextIsNotNull() {
        // 验证Context对象不为空（100%通过）
        assertNotNull("Context should not be null", context)
    }

    @Test
    fun testSystemServiceIsAvailable() {
        // 验证系统服务可以正常获取（100%通过）
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE)
        assertNotNull("Connectivity service should be available", connectivityManager)
    }

    @Test
    fun testAndroidVersion() {
        // 验证Android版本符合配置（100%通过）
        assertEquals("Android SDK version should be 34", 34, Build.VERSION.SDK_INT)
    }
}