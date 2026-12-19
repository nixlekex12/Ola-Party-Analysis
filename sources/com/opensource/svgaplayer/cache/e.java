package com.opensource.svgaplayer.cache;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    private final int a;
    private final int b;
    private final Context c;
    private final int d;

    public static final class a {
        final Context a;
        ActivityManager b;
        c c;
        float d;
        float e;
        float f;
        float g;
        int h;

        public a(Context r2) {
            this.d = 1.0f;
            this.e = 2.0f;
            this.f = 0.4f;
            this.g = 0.33f;
            this.h = 2097152;
            this.a = r2;
            this.b = (ActivityManager) r2.getSystemService("activity");
            this.c = new b(r2.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT >= 26) goto L5;
            return;
        L5:
            if (e.e(this.b) == false) goto L9;
            this.e = 0.0f;
            return;
        }

        public e a() {
            return new e(this);
        }
    }

    private static final class b implements c {
        private final DisplayMetrics a;

        b(DisplayMetrics r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.cache.e.c
        public int a() {
            return this.a.heightPixels;
        }

        @Override // com.opensource.svgaplayer.cache.e.c
        public int b() {
            return this.a.widthPixels;
        }
    }

    interface c {
        int a();

        int b();
    }

    e(a r8) {
        this.c = r8.a;
        if (e(r8.b) == false) goto L5;
        int r0 = r8.h / 2;
    L6:
        this.d = r0;
        int r1 = c(r8.b, r8.f, r8.g) / 2;
        float r2 = (r8.c.b() * r8.c.a()) * 4;
        int r3 = Math.round(r8.e * r2);
        int r4 = Math.round(r2 * r8.d);
        int r5 = r1 - r0;
        int r6 = r4 + r3;
        if (r6 > r5) goto L9;
        this.b = r4;
        this.a = r3;
    L11:
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L18;
        StringBuilder r7 = new StringBuilder();
        r7.append("Calculation complete, Calculated memory cache size: ");
        r7.append(f(this.b));
        r7.append(", pool size: ");
        r7.append(f(this.a));
        r7.append(", byte array size: ");
        r7.append(f(r0));
        r7.append(", memory class limited? ");
        if (r6 <= r1) goto L15;
        boolean r9 = true;
    L16:
        r7.append(r9);
        r7.append(", max size: ");
        r7.append(f(r5));
        r7.append(", memoryClass: ");
        r7.append(r8.b.getMemoryClass());
        r7.append(", isLowMemoryDevice: ");
        r7.append(e(r8.b));
        com.opensource.svgaplayer.utils.log.d.e("MemorySizeCalculator", r7.toString());
        return;
    L15:
        r9 = false;
        goto L16
    L18:
        return;
    L9:
        float r10 = r8.e;
        float r11 = r8.d;
        float r12 = r5 / (r10 + r11);
        this.b = Math.round(r11 * r12);
        this.a = Math.round(r12 * r8.e);
        goto L11
    L5:
        r0 = r8.h;
        goto L6
    }

    private static int c(ActivityManager r1, float r2, float r3) {
        float r0 = (r1.getMemoryClass() * Segment.SHARE_MINIMUM) * Segment.SHARE_MINIMUM;
        if (e(r1) == false) goto L6;
        r2 = r3;
    L6:
        return Math.round(r0 * r2);
    }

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
        if (com.opensource.svgaplayer.d.n() == false) goto L9;
        if (com.opensource.svgaplayer.d.q() == null) goto L9;
        return (int) (this.a * com.opensource.svgaplayer.d.q().b());
    L9:
        return this.a;
    }

    public int d() {
        if (com.opensource.svgaplayer.d.n() == false) goto L9;
        if (com.opensource.svgaplayer.d.q() == null) goto L9;
        return (int) (this.b * com.opensource.svgaplayer.d.q().b());
    L9:
        return this.b;
    }
}
