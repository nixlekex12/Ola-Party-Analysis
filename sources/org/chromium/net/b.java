package org.chromium.net;

import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.TelephonyManager;
import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import javax.annotation.CheckForNull;
import org.chromium.base.ThreadUtils;
import org.chromium.base.annotations.MainDex;

/* JADX INFO: loaded from: classes10.dex */
@AnyThread
@MainDex
public class b {
    private static volatile b e;

    @CheckForNull
    private volatile String a;

    @CheckForNull
    private volatile String b;

    @CheckForNull
    private volatile String c;
    private C2821b d;

    static /* synthetic */ class a {
    }

    /* JADX INFO: renamed from: org.chromium.net.b$b, reason: collision with other inner class name */
    private class C2821b extends PhoneStateListener {

        @CheckForNull
        private ServiceState a;
        final /* synthetic */ b b;

        private C2821b(b r1) {
            this.b = r1;
        }

        /* synthetic */ C2821b(b r1, a r2) {
            this(r1);
        }

        @Override // android.telephony.PhoneStateListener
        public void onServiceStateChanged(ServiceState r2) {
            ServiceState r0 = this.a;
            if (r0 != null) goto L5;
        L6:
            this.a = r2;
            b.c(this.b, b.b());
            return;
        L5:
            if (r0.equals(r2) == false) goto L6;
        }
    }

    private b() {
    }

    public static /* synthetic */ void a(b r0) {
        i(r0);
    }

    static /* synthetic */ TelephonyManager b() {
        return h();
    }

    static /* synthetic */ void c(b r0, TelephonyManager r1) {
        r0.k(r1);
    }

    private static b d() {
        final b r0 = new b();
        ThreadUtils.g(new org.chromium.net.a(r0));
        return r0;
    }

    public static b e() {
        b r0 = e;
        if (r0 == null) goto L5;
    L14:
        return r0;
    L5:
        monitor-enter(b.class);
        r0 = e;     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = d();     // Catch: Throwable -> L11
        e = r0;     // Catch: Throwable -> L11
    L9:
        monitor-exit(b.class);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @CheckForNull
    private static TelephonyManager h() {
        return (TelephonyManager) org.chromium.base.c.d().getSystemService("phone");
    }

    private static /* synthetic */ void i(b r1) {
        TelephonyManager r0 = h();
        if (r0 == null) goto L6;
        r1.j(r0);
        return;
    }

    @MainThread
    private void j(TelephonyManager r3) {
        ThreadUtils.b();
        C2821b r0 = new C2821b(this, null);
        this.d = r0;
        r3.listen(r0, 1);
    }

    private void k(@CheckForNull TelephonyManager r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.a = r2.getNetworkCountryIso();
        this.b = r2.getNetworkOperator();
        this.c = r2.getSimOperator();
    }

    public String f() {
        if (this.b != null) goto L10;
        TelephonyManager r0 = h();
        if (r0 != null) goto L8;
        return "";
    L8:
        this.b = r0.getNetworkOperator();
    L10:
        return this.b;
    }

    public String g() {
        if (this.c != null) goto L10;
        TelephonyManager r0 = h();
        if (r0 != null) goto L8;
        return "";
    L8:
        this.c = r0.getSimOperator();
    L10:
        return this.c;
    }
}
