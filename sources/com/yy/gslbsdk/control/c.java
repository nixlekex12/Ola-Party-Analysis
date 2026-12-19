package com.yy.gslbsdk.control;

import android.preference.PreferenceManager;
import com.yy.gslbsdk.util.e;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private final AtomicInteger a;
    private final AtomicInteger b;
    private final AtomicBoolean c;

    static /* synthetic */ class a {
    }

    public static final class b {
        private static final c a = null;

        static {
            a = new c(null);
        }

        static /* synthetic */ c a() {
            return a;
        }
    }

    private c() {
        this.a = new AtomicInteger(0);
        this.b = new AtomicInteger(0);
        this.c = new AtomicBoolean(false);
    }

    /* synthetic */ c(a r1) {
        this();
    }

    public static c b() {
        return b.a();
    }

    private boolean c() {
        if (this.c.get() == false) goto L5;
        return true;
    L5:
        AtomicBoolean r0 = this.c;
        monitor-enter(r0);
    L19:
        th = move-exception;
        throw th;
    L8:
        if (this.c.get() == false) goto L12;
        monitor-exit(r0);     // Catch: Throwable -> L19
        return true;
    L12:
        if (d() == false) goto L14;
        this.c.set(true);     // Catch: Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L19
        return true;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L19
        return false;
    }

    private boolean d() {
        int r2 = PreferenceManager.getDefaultSharedPreferences(com.yy.gslbsdk.util.c.a).getInt("gslb_switch", 1);     // Catch: Exception -> L12
        if (r2 == 0) goto L10;
        if (r2 == 1) goto L10;
        if (r2 == (-1)) goto L10;
        e.f("SwitchController", String.format(Locale.US, "SwitchController readCache, switchCache is illegal. switchCache: %d", new Object[]{Integer.valueOf(r2)}));     // Catch: Exception -> L12
        return false;
    L10:
        this.a.compareAndSet(0, r2);     // Catch: Exception -> L12
        return true;
    L12:
        e = move-exception;
        e.g("SwitchController", e);
        return false;
    }

    private boolean f() {
        int r0 = this.b.get();
        if (r0 == 0) goto L9;
        if (r0 == 1) goto L9;
        if (r0 == (-1)) goto L9;
        e.f("SwitchController", String.format(Locale.US, "SwitchController writeCache, switchHttp is illegal. switchCache: %d", new Object[]{Integer.valueOf(r0)}));
        return false;
    L9:
        if (r0 != 0) goto L16;
        return false;
    L16:
        PreferenceManager.getDefaultSharedPreferences(com.yy.gslbsdk.util.c.a).edit().putInt("gslb_switch", r0).apply();     // Catch: Exception -> L13
        return true;
    L13:
        e = move-exception;
        e.g("SwitchController", e);
        return false;
    }

    public boolean a(int r3) {
        int r1 = -1;
        if (r3 != (-1)) goto L5;
        AtomicInteger r4 = this.b;
    L6:
        r4.compareAndSet(0, r1);
        return f();
    L5:
        r4 = this.b;
        r1 = 1;
        goto L6
    }

    public boolean e() {
        if (c() == true) goto L5;
        return true;
    L5:
        int r0 = this.b.get();
        int r2 = this.a.get();
        if (r0 == 0) goto L11;
        if (r0 == 1) goto L16;
        return false;
    L16:
        return true;
    L11:
        if (r2 == 0) goto L17;
        if (r2 == 1) goto L18;
        return false;
    L18:
        return true;
    L17:
        return true;
    }
}
