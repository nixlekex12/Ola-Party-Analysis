package org.cocos2dx.lib.lua;

import android.app.Activity;
import android.content.Context;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxAccelerometerHelper {
    private static boolean sAccelerometerEnabled;
    private static Cocos2dxAccelerometer sCocos2dxAccelerometer;
    private static boolean sCompassEnabled;

    static {
    }

    public Cocos2dxAccelerometerHelper() {
    }

    public static void cleanAccelerometer() {
        Cocos2dxAccelerometer r0 = sCocos2dxAccelerometer;
        if (r0 != null) goto L5;
        return;
    L5:
        sAccelerometerEnabled = false;
        sCompassEnabled = false;
        r0.disable();
        sCocos2dxAccelerometer = null;
    }

    public static void disableAccelerometer() {
        sAccelerometerEnabled = false;
        getAccelerometer().disable();
    }

    public static void enableAccelerometer() {
        sAccelerometerEnabled = true;
        getAccelerometer().enableAccel();
    }

    public static void enableCompass() {
        sCompassEnabled = true;
        getAccelerometer().enableCompass();
    }

    public static float[] getAccelValue() {
        return getAccelerometer().accelerometerValues;
    }

    public static Cocos2dxAccelerometer getAccelerometer() {
        Cocos2dxAccelerometer r0 = sCocos2dxAccelerometer;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Activity r1 = Cocos2dxHelper.getActivity();
        if (r1 != null) goto L9;
        Log.e("Cocos2dxAccelerometerHelper", "getAccelerometer activity is null");
        return null;
    L9:
        initAccelerometer(r1);
        return sCocos2dxAccelerometer;
    }

    public static float[] getCompassValue() {
        return getAccelerometer().compassFieldValues;
    }

    public static void initAccelerometer(Context r1) {
        if (sCocos2dxAccelerometer != null) goto L6;
        sCocos2dxAccelerometer = new Cocos2dxAccelerometer(r1);
        return;
    }

    public static void onEnterBackground() {
        if (sCocos2dxAccelerometer != null) goto L6;
        return;
    L6:
        if (sAccelerometerEnabled == false) goto L9;
        getAccelerometer().disable();
        return;
    }

    public static void onEnterForeground() {
        Cocos2dxAccelerometer r0 = sCocos2dxAccelerometer;
        if (r0 != null) goto L6;
        return;
    L6:
        if (sAccelerometerEnabled == false) goto L9;
        r0.enableAccel();
    L9:
        if (sCompassEnabled == false) goto L12;
        sCocos2dxAccelerometer.enableCompass();
        return;
    }

    public static void setAccelerometerInterval(float r1) {
        getAccelerometer().setInterval(r1);
    }
}
