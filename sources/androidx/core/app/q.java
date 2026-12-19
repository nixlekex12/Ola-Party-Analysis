package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    @RequiresApi
    static class a {
        @DoNotInline
        static Intent a(Activity r0) {
            return r0.getParentActivityIntent();
        }

        @DoNotInline
        static boolean b(Activity r0, Intent r1) {
            return r0.navigateUpTo(r1);
        }

        @DoNotInline
        static boolean c(Activity r0, Intent r1) {
            return r0.shouldUpRecreateTask(r1);
        }
    }

    @Nullable
    public static Intent a(@NonNull Activity r3) {
        Intent r0 = a.a(r3);
        if (r0 == null) goto L5;
        return r0;
    L5:
        String r1 = c(r3);
        if (r1 != null) goto L8;
        return null;
    L8:
        ComponentName r2 = new ComponentName(r3, r1);
    L14:
        Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + r1 + "' in manifest");
        return null;
    L10:
        if (d(r3, r2) != null) goto L13;
        return Intent.makeMainActivity(r2);
    L13:
        return new Intent().setComponent(r2);
    }

    @Nullable
    public static Intent b(@NonNull Context r2, @NonNull ComponentName r3) throws PackageManager.NameNotFoundException {
        String r0 = d(r2, r3);
        if (r0 != null) goto L6;
        return null;
    L6:
        ComponentName r1 = new ComponentName(r3.getPackageName(), r0);
        if (d(r2, r1) != null) goto L10;
        return Intent.makeMainActivity(r1);
    L10:
        return new Intent().setComponent(r1);
    }

    @Nullable
    public static String c(@NonNull Activity r1) {
        return d(r1, r1.getComponentName());
    L4:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    @Nullable
    public static String d(@NonNull Context r4, @NonNull ComponentName r5) throws PackageManager.NameNotFoundException {
        PackageManager r0 = r4.getPackageManager();
        int r1 = Build.VERSION.SDK_INT;
        int r2 = 640;
        if (r1 < 29) goto L6;
        r2 = 269222528;
    L8:
        ActivityInfo r6 = r0.getActivityInfo(r5, r2);
        String r3 = r6.parentActivityName;
        if (r3 == null) goto L11;
        return r3;
    L11:
        Bundle r7 = r6.metaData;
        if (r7 != null) goto L14;
        return null;
    L14:
        String r8 = r7.getString("android.support.PARENT_ACTIVITY");
        if (r8 != null) goto L18;
        return null;
    L18:
        if (r8.charAt(0) == '.') goto L20;
        return r8;
    L20:
        return r4.getPackageName() + r8;
    L6:
        if (r1 < 24) goto L8;
        r2 = 787072;
        goto L8
    }

    public static void e(@NonNull Activity r0, @NonNull Intent r1) {
        a.b(r0, r1);
    }

    public static boolean f(@NonNull Activity r0, @NonNull Intent r1) {
        return a.c(r0, r1);
    }
}
