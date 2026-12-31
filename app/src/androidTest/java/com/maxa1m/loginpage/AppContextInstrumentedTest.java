package com.maxa1m.loginpage;

import static org.junit.Assert.assertEquals;

import android.content.Context;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Instrumented test verifying the application package context on an Android device or emulator.
 */
@RunWith(AndroidJUnit4.class)
public class AppContextInstrumentedTest {

    @Test
    public void useAppContext_matchesApplicationId() {
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        assertEquals("com.maxa1m.loginpage", appContext.getPackageName());
    }
}
