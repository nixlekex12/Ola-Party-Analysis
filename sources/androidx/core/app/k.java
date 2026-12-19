package androidx.core.app;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    @RequiresApi
    static class a {
        @DoNotInline
        static <T> T a(Context r0, Class<T> r1) {
            return (T) androidx.appcompat.widget.j0.a(r0, r1);
        }

        @DoNotInline
        static int b(AppOpsManager r0, String r1, String r2) {
            return j.a(r0, r1, r2);
        }

        @DoNotInline
        static int c(AppOpsManager r0, String r1, String r2) {
            return h.a(r0, r1, r2);
        }

        @DoNotInline
        static String d(String r0) {
            return i.a(r0);
        }
    }

    @RequiresApi
    static class b {
        @DoNotInline
        static int a(@Nullable AppOpsManager r0, @NonNull String r1, int r2, @NonNull String r3) {
            if (r0 != null) goto L6;
            return 1;
        L6:
            return r0.checkOpNoThrow(r1, r2, r3);
        }

        @NonNull
        @DoNotInline
        static String b(@NonNull Context r0) {
            return l.a(r0);
        }

        @Nullable
        @DoNotInline
        static AppOpsManager c(@NonNull Context r1) {
            return (AppOpsManager) androidx.appcompat.widget.j0.a(r1, AppOpsManager.class);
        }
    }

    public static int a(@NonNull Context r2, int r3, @NonNull String r4, @NonNull String r5) {
        if (Build.VERSION.SDK_INT < 29) goto L10;
        AppOpsManager r0 = b.c(r2);
        int r6 = b.a(r0, r4, Binder.getCallingUid(), r5);
        if (r6 == 0) goto L8;
        return r6;
    L8:
        return b.a(r0, r4, r3, b.b(r2));
    L10:
        return b(r2, r4, r5);
    }

    public static int b(@NonNull Context r2, @NonNull String r3, @NonNull String r4) {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        return 1;
    L5:
        return a.c((AppOpsManager) a.a(r2, AppOpsManager.class), r3, r4);
    }

    @Nullable
    public static String c(@NonNull String r2) {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        return null;
    L5:
        return a.d(r2);
    }
}
