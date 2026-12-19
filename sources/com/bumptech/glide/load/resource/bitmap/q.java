package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import com.huawei.hms.adapter.internal.AvailableCode;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public static final boolean g = false;
    public static final boolean h = false;
    private static final File i = null;
    private static volatile q j;
    private static volatile int k;
    private final boolean a;
    private final int b;
    private final int c;

    @GuardedBy
    private int d;

    @GuardedBy
    private boolean e;
    private final AtomicBoolean f;

    static {
        int r0 = Build.VERSION.SDK_INT;
        boolean r1 = true;
        if (r0 >= 29) goto L5;
        boolean r3 = true;
    L6:
        g = r3;
        if (r0 >= 26) goto L10;
        r1 = false;
    L10:
        h = r1;
        i = new File("/proc/self/fd");
        k = -1;
        return;
    L5:
        r3 = false;
        goto L6
    }

    @VisibleForTesting
    q() {
        this.e = true;
        this.f = new AtomicBoolean(false);
        this.a = f();
        if (Build.VERSION.SDK_INT < 28) goto L5;
        this.b = 20000;
        this.c = 0;
        return;
    L5:
        this.b = 700;
        this.c = TJ.FLAG_FORCESSE3;
    }

    private boolean a() {
        if (g == true) goto L5;
    L7:
        return false;
    L5:
        if (this.f.get() == true) goto L7;
        return true;
    }

    public static q b() {
        if (j != null) goto L15;
        monitor-enter(q.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (j != null) goto L9;
        j = new q();     // Catch: Throwable -> L11
    L9:
        monitor-exit(q.class);     // Catch: Throwable -> L11
    L15:
        return j;
    }

    private int c() {
        if (k == (-1)) goto L6;
        return k;
    L6:
        return this.b;
    }

    private synchronized boolean d() {
        monitor-enter(this);
        boolean r1 = true;
        int r0 = this.d + 1;     // Catch: Throwable -> L17
        this.d = r0;     // Catch: Throwable -> L17
        if (r0 < 50) goto L14;
        this.d = 0;     // Catch: Throwable -> L17
        int r2 = i.list().length;     // Catch: Throwable -> L17
        long r3 = c();     // Catch: Throwable -> L17
        if (r2 < r3) goto L9;
        r1 = false;
    L9:
        this.e = r1;     // Catch: Throwable -> L17
        if (r1 == true) goto L14;
        if (com.bumptech.glide.util.m.u("Downsampler", 5) == false) goto L14;
        Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + r2 + ", limit " + r3);     // Catch: Throwable -> L17
    L14:
        boolean r4 = this.e;     // Catch: Throwable -> L17
        monitor-exit(this);
        return r4;
    L17:
        th = move-exception;
        throw th;
    }

    private static boolean f() {
        if (g() == false) goto L5;
    L7:
        return false;
    L5:
        if (h() == true) goto L7;
        return true;
    }

    private static boolean g() {
        if (Build.VERSION.SDK_INT == 26) goto L5;
        return false;
    L5:
        Iterator r0 = Arrays.asList(new String[]{"SC-04J", "SM-N935", "SM-J720", "SM-G570F", "SM-G570M", "SM-G960", "SM-G965", "SM-G935", "SM-G930", "SM-A520", "SM-A720F", "moto e5", "moto e5 play", "moto e5 plus", "moto e5 cruise", "moto g(6) forge", "moto g(6) play"}).iterator();
    L7:
        if (r0.hasNext() == false) goto L12;
        String r2 = (String) r0.next();
        if (Build.MODEL.startsWith(r2) == false) goto L7;
        return true;
    L12:
        return false;
    }

    private static boolean h() {
        if (Build.VERSION.SDK_INT == 27) goto L7;
        return false;
    L7:
        return Arrays.asList(new String[]{"LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM"}).contains(Build.MODEL);
    }

    public boolean e(int r4, int r5, boolean r6, boolean r7) {
        if (r6 == true) goto L7;
        com.bumptech.glide.util.m.u("HardwareConfig", 2);
        return false;
    L7:
        if (this.a == true) goto L11;
        com.bumptech.glide.util.m.u("HardwareConfig", 2);
        return false;
    L11:
        if (h == true) goto L15;
        com.bumptech.glide.util.m.u("HardwareConfig", 2);
        return false;
    L15:
        if (a() == false) goto L18;
        com.bumptech.glide.util.m.u("HardwareConfig", 2);
        return false;
    L18:
        if (r7 == false) goto L21;
        com.bumptech.glide.util.m.u("HardwareConfig", 2);
        return false;
    L21:
        int r8 = this.c;
        if (r4 >= r8) goto L25;
        com.bumptech.glide.util.m.u("HardwareConfig", 2);
        return false;
    L25:
        if (r5 >= r8) goto L29;
        com.bumptech.glide.util.m.u("HardwareConfig", 2);
        return false;
    L29:
        if (d() == true) goto L32;
        com.bumptech.glide.util.m.u("HardwareConfig", 2);
        return false;
    L32:
        return true;
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    public boolean i(int r1, int r2, BitmapFactory.Options r3, boolean r4, boolean r5) {
        boolean r6 = e(r1, r2, r4, r5);
        if (r6 == false) goto L5;
        r3.inPreferredConfig = Bitmap.Config.HARDWARE;
        r3.inMutable = false;
    L5:
        return r6;
    }
}
