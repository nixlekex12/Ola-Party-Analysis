package com.google.android.gms.internal.base;

import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;

/* JADX INFO: loaded from: classes3.dex */
final class zan {
    @ChecksSdkIntAtLeast
    static boolean zaa() {
        if (Build.VERSION.SDK_INT < 33) goto L5;
        return true;
    L5:
        if (Build.VERSION.CODENAME.charAt(0) == 'T') goto L10;
        return false;
    L10:
        return true;
    }
}
