package com.ycloud.player.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.Display;
import android.view.WindowManager;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class ScreenResolution {
    public ScreenResolution() {
    }

    @TargetApi(17)
    private static Pair<Integer, Integer> getRealResolution(Context r2) {
        Display r3 = ((WindowManager) r2.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics r0 = new DisplayMetrics();
        r3.getRealMetrics(r0);
        return new Pair(Integer.valueOf(r0.widthPixels), Integer.valueOf(r0.heightPixels));
    }

    private static Pair<Integer, Integer> getRealResolutionOnOldDevice(Context r6) {
        Display r0 = ((WindowManager) r6.getSystemService("window")).getDefaultDisplay();     // Catch: Exception -> L4
        Method r1 = Display.class.getMethod("getRawWidth", new Class[0]);     // Catch: Exception -> L4
        Method r2 = Display.class.getMethod("getRawHeight", new Class[0]);     // Catch: Exception -> L4
        return new Pair((Integer) r1.invoke(r0, new Object[0]), (Integer) r2.invoke(r0, new Object[0]));
    L4:
        DisplayMetrics r7 = r6.getResources().getDisplayMetrics();
        return new Pair(Integer.valueOf(r7.widthPixels), Integer.valueOf(r7.heightPixels));
    }

    public static Pair<Integer, Integer> getResolution(Context r0) {
        return getRealResolution(r0);
    }
}
