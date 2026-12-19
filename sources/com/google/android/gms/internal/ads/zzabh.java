package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzabh {
    @DoNotInline
    public static boolean zza(Context r5) {
        DisplayManager r6 = (DisplayManager) r5.getSystemService("display");
        if (r6 == null) goto L5;
        Display r7 = r6.getDisplay(0);
    L7:
        if (r7 != null) goto L9;
        return false;
    L9:
        if (a.a(r7) == false) goto L19;
        int[] r8 = c.a(b.a(r7));
        int r2 = r8.length;
        int r3 = 0;
    L11:
        if (r3 >= r2) goto L21;
        if (r8[r3] == 1) goto L14;
        r3 = r3 + 1;
        goto L11
    L14:
        return true;
    L21:
        return false;
    L19:
        return false;
    L5:
        r7 = null;
        goto L7
    }
}
