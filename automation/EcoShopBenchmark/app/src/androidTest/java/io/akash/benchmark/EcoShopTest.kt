package io.akash.benchmark

import android.content.ComponentName
import android.content.Intent
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class EcoShopTest {

    private lateinit var device: UiDevice

    @Before
    fun setup() {
        device = UiDevice.getInstance(
            InstrumentationRegistry.getInstrumentation()
        )
    }

    @Test
    fun completeUserJourneyBenchmark() {

        //cmp and kmp----------------------------------------------------
        val intent = Intent().apply {
            component = ComponentName(
                "io.akash.ecoshopcmp",
                "io.akash.ecoshopcmp.MainActivity"
            )
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        //flutter----------------------------------------------------------
        /*val intent = Intent().apply {
            component = ComponentName(
                "com.example.ecoshop",
                "com.example.ecoshop.MainActivity"
            )
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }*/

        //React Native-----------------------------------------------------------
        /*val intent = Intent().apply {
            component = ComponentName(
                "com.ecoshoprn",
                "com.ecoshoprn.MainActivity"
            )
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }*/

        InstrumentationRegistry
            .getInstrumentation()
            .context
            .startActivity(intent)

        device.wait(
            Until.hasObject(
                By.pkg("io.akash.ecoshopcmp").depth(0)
            ),
            5000
        )

        device.wait(
            Until.hasObject(By.desc("Login button")),
            5000
        )

        /*device.findObject(
            By.desc("Login button")
        ).click()*/
        check(
            device.wait(
                Until.hasObject(By.desc("Login button")),
                5000
            )
        )

        device.findObject(By.desc("Login button"))!!.click()

        device.wait(
            Until.hasObject(
                By.desc("Product list")
            ),
            10000
        )

        repeat(5) {

            device.swipe(
                device.displayWidth / 2,
                (device.displayHeight * 0.8).toInt(),
                device.displayWidth / 2,
                (device.displayHeight * 0.3).toInt(),
                20
            )

            Thread.sleep(1000)
        }

        //flutter
        /* device.wait(
             Until.hasObject(
                 By.descContains("Product Card")
             ),
             5000
         )*/
        device.wait(
            Until.hasObject(
                By.desc("Product Card")
            ),
            5000
        )

        device.findObjects(
            By.desc("Product Card")
        )[0].click()
        /*val cards = device.findObjects(By.descContains("Product Card"))

        check(cards.isNotEmpty()) {
            "No Product Card found."
        }

        cards.first().click()*/

        //kmp and cmp-------------------------------
        device.wait(
            Until.hasObject(
                By.desc("Full Name input field")
            ),
            5000
        )

        //flutter---------------------------------------
        /*check(
            device.wait(
                Until.hasObject(
                    By.clazz("android.widget.EditText")
                ),
                5000
            )
        ) {
            "Checkout screen did not appear."
        }*/

        //cmp and kmp-------------------------------------------------------
        device.findObject(
            By.desc("Full Name input field")
        ).text = "John Doe"

        device.findObject(
            By.desc("Address input field")
        ).text = "Mohali"

        device.findObject(
            By.desc("Phone input field")
        ).text = "9876543210"

        //flutter----------------------------------------------------------
        /*val fields = device.findObjects(
            By.clazz("android.widget.EditText")
        )

        check(fields.size >= 3) {
            "Expected 3 EditText fields, found ${fields.size}"
        }

        fields[0].text = "John Doe"
        fields[1].text = "Mohali"
        fields[2].text = "9876543210"*/

        /*device.wait(
            Until.hasObject(
                By.desc("Submit button")
            ),
            5000
        )

        device.findObject(
            By.desc("Submit button")
        ).click()*/

        //flutter--------------
        device.wait(
            Until.hasObject(
                By.desc("Submit button")
            ),
            5000
        )

        device.findObject(
            By.desc("Submit button")
        )!!.click()
        //------------------

        device.wait(
            Until.hasObject(
                By.desc("Login button")
            ),
            10000
        )

    }

    @Test
    fun benchmark30Runs() {

        repeat(30) { run ->

            println("Starting Run ${run + 1}")

            completeUserJourneyBenchmark()

            Thread.sleep(3000)
        }
    }
}