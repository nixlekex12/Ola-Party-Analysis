package tv.athena.live.utils;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes12.dex */
public class u {
    public static int a(Context r1) {
        WindowManager r2 = (WindowManager) r1.getSystemService("window");
        DisplayMetrics r0 = new DisplayMetrics();
        r2.getDefaultDisplay().getMetrics(r0);
        return r0.heightPixels;
    }

    public static int b(Context r1) {
        WindowManager r2 = (WindowManager) r1.getSystemService("window");
        DisplayMetrics r0 = new DisplayMetrics();
        r2.getDefaultDisplay().getMetrics(r0);
        return r0.widthPixels;
    }
}
