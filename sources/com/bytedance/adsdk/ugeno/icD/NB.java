package com.bytedance.adsdk.ugeno.icD;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.widget.CompoundButton;
import androidx.core.widget.e;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class NB {
    private static boolean icD;
    private static Field pvs;

    public static Drawable pvs(CompoundButton r4) {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return e.a(r4);
    L7:
        if (icD == false) goto L23;
    L14:
        Field r0 = pvs;
        if (r0 != null) goto L21;
    L20:
        return null;
    L21:
        return (Drawable) r0.get(r4);
    L18:
        e = move-exception;
        Log.i("CompoundButtonCompat", "Failed to get button drawable via reflection", e);
        pvs = null;
        goto L20
    L23:
        Field r2 = CompoundButton.class.getDeclaredField("mButtonDrawable");     // Catch: NoSuchFieldException -> L11
        pvs = r2;     // Catch: NoSuchFieldException -> L11
        r2.setAccessible(true);     // Catch: NoSuchFieldException -> L11
    L13:
        icD = true;
    L11:
        e = move-exception;
        Log.i("CompoundButtonCompat", "Failed to retrieve mButtonDrawable field", e);
        goto L13
    }
}
