package androidx.core.content.pm;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    @RequiresApi
    private static class a {
        @Nullable
        @DoNotInline
        static Signature[] a(@NonNull SigningInfo r0) {
            return androidx.core.content.pm.a.a(r0);
        }

        @DoNotInline
        static long b(PackageInfo r2) {
            return d.a(r2);
        }

        @Nullable
        @DoNotInline
        static Signature[] c(@NonNull SigningInfo r0) {
            return e.a(r0);
        }

        @DoNotInline
        static boolean d(@NonNull SigningInfo r0) {
            return c.a(r0);
        }

        @DoNotInline
        static boolean e(@NonNull PackageManager r0, @NonNull String r1, @NonNull byte[] r2, int r3) {
            return b.a(r0, r1, r2, r3);
        }
    }

    public static long a(@NonNull PackageInfo r2) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return a.b(r2);
    L7:
        return r2.versionCode;
    }
}
