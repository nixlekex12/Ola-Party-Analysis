package androidx.core.provider;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.i;
import androidx.core.util.h;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class FontsContractCompat {

    public static class FontRequestCallback {

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface FontRequestFailReason {
        }

        public FontRequestCallback() {
        }

        public void a(int r1) {
            throw null;
        }

        public void b(Typeface r1) {
            throw null;
        }
    }

    public static class a {
        private final int a;
        private final b[] b;

        @RestrictTo
        @Deprecated
        public a(int r1, @Nullable b[] r2) {
            this.a = r1;
            this.b = r2;
        }

        static a a(int r1, @Nullable b[] r2) {
            return new a(r1, r2);
        }

        public b[] b() {
            return this.b;
        }

        public int c() {
            return this.a;
        }
    }

    public static class b {
        private final Uri a;
        private final int b;
        private final int c;
        private final boolean d;
        private final int e;

        @RestrictTo
        @Deprecated
        public b(@NonNull Uri r1, @IntRange int r2, @IntRange int r3, boolean r4, int r5) {
            this.a = (Uri) h.g(r1);
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        static b a(@NonNull Uri r7, @IntRange int r8, @IntRange int r9, boolean r10, int r11) {
            return new b(r7, r8, r9, r10, r11);
        }

        public int b() {
            return this.e;
        }

        @IntRange
        public int c() {
            return this.b;
        }

        @NonNull
        public Uri d() {
            return this.a;
        }

        @IntRange
        public int e() {
            return this.c;
        }

        public boolean f() {
            return this.d;
        }
    }

    @Nullable
    public static Typeface a(@NonNull Context r1, @Nullable CancellationSignal r2, @NonNull b[] r3) {
        return i.b(r1, r2, r3, 0);
    }

    @NonNull
    public static a b(@NonNull Context r0, @Nullable CancellationSignal r1, @NonNull e r2) throws PackageManager.NameNotFoundException {
        return d.e(r0, r2, r1);
    }

    @Nullable
    @RestrictTo
    public static Typeface c(@NonNull Context r1, @NonNull e r2, int r3, boolean r4, @IntRange int r5, @NonNull Handler r6, @NonNull FontRequestCallback r7) {
        androidx.core.provider.a r0 = new androidx.core.provider.a(r7, r6);
        if (r4 == false) goto L7;
        return f.e(r1, r2, r0, r3, r5);
    L7:
        return f.d(r1, r2, r3, null, r0);
    }
}
