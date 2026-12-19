package com.bumptech.glide.load.engine.cache;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.util.l;
import com.bumptech.glide.util.m;
import com.huawei.hms.api.ConnectionResult;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    private final int a;
    private final int b;
    private final Context c;
    private final int d;

    public static final class a {
        static final int i = 0;
        final Context a;
        ActivityManager b;
        c c;
        float d;
        float e;
        float f;
        float g;
        int h;

        static {
            if (Build.VERSION.SDK_INT >= 26) goto L5;
            int r0 = 4;
        L6:
            i = r0;
            return;
        L5:
            r0 = 1;
            goto L6
        }

        public a(Context r2) {
            this.d = 2.0f;
            this.e = i;
            this.f = 0.4f;
            this.g = 0.33f;
            this.h = 4194304;
            this.a = r2;
            this.b = (ActivityManager) r2.getSystemService("activity");
            this.c = new b(r2.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT >= 26) goto L5;
            return;
        L5:
            if (j.e(this.b) == false) goto L9;
            this.e = 0.0f;
            return;
        }

        public j a() {
            return new j(this);
        }

        public a b(float r3) {
            if (r3 >= 0.0f) goto L5;
        L7:
            boolean r0 = false;
        L8:
            l.a(r0, "Low memory max size multiplier must be between 0 and 1");
            this.g = r3;
            return this;
        L5:
            if (r3 > 1.0f) goto L7;
            r0 = true;
            goto L8
        }

        public a c(float r3) {
            if (r3 >= 0.0f) goto L5;
        L7:
            boolean r0 = false;
        L8:
            l.a(r0, "Size multiplier must be between 0 and 1");
            this.f = r3;
            return this;
        L5:
            if (r3 > 1.0f) goto L7;
            r0 = true;
            goto L8
        }
    }

    private static final class b implements c {
        private final DisplayMetrics a;

        b(DisplayMetrics r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.engine.cache.j.c
        public int a() {
            return this.a.heightPixels;
        }

        @Override // com.bumptech.glide.load.engine.cache.j.c
        public int b() {
            return this.a.widthPixels;
        }
    }

    interface c {
        int a();

        int b();
    }

    j(a r7) {
        this.c = r7.a;
        if (e(r7.b) == false) goto L5;
        int r0 = r7.h / 2;
    L6:
        this.d = r0;
        int r1 = c(r7.b, r7.f, r7.g);
        float r2 = (r7.c.b() * r7.c.a()) * 4;
        int r3 = Math.round(r7.e * r2);
        int r4 = Math.round(r2 * r7.d);
        int r5 = r1 - r0;
        int r6 = r4 + r3;
        if (r6 > r5) goto L9;
        this.b = r4;
        this.a = r3;
    L11:
        if (m.u("MemorySizeCalculator", 3) == false) goto L18;
        StringBuilder r8 = new StringBuilder();
        r8.append("Calculation complete, Calculated memory cache size: ");
        r8.append(f(this.b));
        r8.append(", pool size: ");
        r8.append(f(this.a));
        r8.append(", byte array size: ");
        r8.append(f(r0));
        r8.append(", memory class limited? ");
        if (r6 <= r1) goto L15;
        boolean r9 = true;
    L16:
        r8.append(r9);
        r8.append(", max size: ");
        r8.append(f(r1));
        r8.append(", memoryClass: ");
        r8.append(r7.b.getMemoryClass());
        r8.append(", isLowMemoryDevice: ");
        r8.append(e(r7.b));
        Log.d("MemorySizeCalculator", r8.toString());
        return;
    L15:
        r9 = false;
        goto L16
    L18:
        return;
    L9:
        float r10 = r5;
        float r11 = r7.e;
        float r12 = r7.d;
        float r13 = r10 / (r11 + r12);
        this.b = Math.round(r12 * r13);
        this.a = Math.round(r13 * r7.e);
        goto L11
    L5:
        r0 = r7.h;
        goto L6
    }

    private static int c(ActivityManager r1, float r2, float r3) {
        float r0 = (r1.getMemoryClass() * Segment.SHARE_MINIMUM) * Segment.SHARE_MINIMUM;
        if (e(r1) == false) goto L6;
        r2 = r3;
    L6:
        return Math.round(r0 * r2);
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    static boolean e(ActivityManager r0) {
        return r0.isLowRamDevice();
    }

    private String f(int r4) {
        return Formatter.formatFileSize(this.c, r4);
    }

    public int a() {
        return this.d;
    }

    public int b() {
        return this.a;
    }

    public int d() {
        return this.b;
    }
}
