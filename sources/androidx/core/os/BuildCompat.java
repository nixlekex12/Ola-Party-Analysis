package androidx.core.os;

import android.annotation.SuppressLint;
import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresOptIn;
import androidx.annotation.RestrictTo;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class BuildCompat {

    @RequiresOptIn
    public @interface PrereleaseSdkCheck {
    }

    @RestrictTo
    protected static boolean a(@NonNull String r2, @NonNull String r3) {
        if ("REL".equals(r3) == false) goto L5;
        return false;
    L5:
        Locale r0 = Locale.ROOT;
        if (r3.toUpperCase(r0).compareTo(r2.toUpperCase(r0)) < 0) goto L9;
        return true;
    L9:
        return false;
    }

    @ChecksSdkIntAtLeast
    @Deprecated
    public static boolean b() {
        if (Build.VERSION.SDK_INT < 30) goto L5;
        return true;
    L5:
        return false;
    }

    @ChecksSdkIntAtLeast
    @SuppressLint({"RestrictedApi"})
    @Deprecated
    public static boolean c() {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 < 31) goto L5;
    L10:
        return true;
    L5:
        if (r0 >= 30) goto L7;
    L9:
        return false;
    L7:
        if (a("S", Build.VERSION.CODENAME) == false) goto L9;
        goto L9
    }

    @ChecksSdkIntAtLeast
    @PrereleaseSdkCheck
    public static boolean d() {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 < 33) goto L5;
    L10:
        return true;
    L5:
        if (r0 >= 32) goto L7;
    L9:
        return false;
    L7:
        if (a("Tiramisu", Build.VERSION.CODENAME) == false) goto L9;
        goto L9
    }

    @ChecksSdkIntAtLeast
    @PrereleaseSdkCheck
    public static boolean e() {
        if (Build.VERSION.SDK_INT >= 33) goto L5;
    L7:
        return false;
    L5:
        if (a("UpsideDownCake", Build.VERSION.CODENAME) == false) goto L7;
        return true;
    }
}
