package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzgd;
import com.inmobi.commons.core.configs.CrashConfig;

/* JADX INFO: loaded from: classes.dex */
final class w implements ServiceConnection {
    private final Object a;
    private boolean b;
    private f c;
    final /* synthetic */ e d;

    /* synthetic */ w(e r1, f r2, v r3) {
        this.d = r1;
        this.a = new Object();
        this.b = false;
        this.c = r2;
    }

    private final void c(g r3) {
        Object r0 = this.a;
        monitor-enter(r0);
        f r1 = this.c;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.a(r3);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ Object a() throws Exception {
        Object r0 = this.a;
        monitor-enter(r0);
    L108:
        th = move-exception;
        throw th;
    L5:
        if (this.b == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L108
        return null;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L108
        if (TextUtils.isEmpty(null) == true) goto L12;
        Bundle r1 = new Bundle();
        r1.putString("accountName", null);
    L13:
        int r3 = 3;
        String r5 = e.G(this.d).getPackageName();     // Catch: Exception -> L101
        int r7 = 20;
        int r8 = 3;
    L16:
        if (r7 < 3) goto L23;
        if (r1 == null) goto L114;
        r8 = e.M(this.d).zzc(r7, r5, "subs", r1);     // Catch: Exception -> L99
    L20:
        if (r8 == 0) goto L21;
        r7 = r7 - 1;     // Catch: Exception -> L99
        goto L16
    L21:
        zzb.zzi("BillingClient", "highestLevelSupportedForSubs: " + r7);     // Catch: Exception -> L99
    L24:
        e r9 = this.d;     // Catch: Exception -> L99
        boolean r11 = true;
        if (r7 < 5) goto L27;
        boolean r10 = true;
    L28:
        e.p(r9, r10);     // Catch: Exception -> L99
        e r12 = this.d;     // Catch: Exception -> L99
        if (r7 < 3) goto L31;
        boolean r13 = true;
    L32:
        e.q(r12, r13);     // Catch: Exception -> L99
        if (r7 >= 3) goto L35;
        zzb.zzi("BillingClient", "In-app billing API does not support subscription on this device.");     // Catch: Exception -> L99
        int r14 = 9;
    L36:
        int r15 = 20;
    L37:
        if (r15 < 3) goto L44;
        if (r1 != null) goto L40;
        r8 = e.M(this.d).zzq(r15, r5, "inapp");     // Catch: Exception -> L99
    L41:
        if (r8 == 0) goto L42;
        r15 = r15 - 1;     // Catch: Exception -> L99
        goto L37
    L42:
        e.T(this.d, r15);     // Catch: Exception -> L99
        zzb.zzi("BillingClient", "mHighestLevelSupportedForInApp: " + e.F(this.d));     // Catch: Exception -> L99
        goto L44
    L40:
        r8 = e.M(this.d).zzc(r15, r5, "inapp", r1);     // Catch: Exception -> L99
    L44:
        e r2 = this.d;     // Catch: Exception -> L99
        if (e.F(r2) < 20) goto L47;
        boolean r6 = true;
    L48:
        e.c0(r2, r6);     // Catch: Exception -> L99
        e r4 = this.d;     // Catch: Exception -> L99
        if (e.F(r4) < 19) goto L51;
        boolean r16 = true;
    L52:
        e.b0(r4, r16);     // Catch: Exception -> L99
        e r17 = this.d;     // Catch: Exception -> L99
        if (e.F(r17) < 18) goto L55;
        boolean r18 = true;
    L56:
        e.a0(r17, r18);     // Catch: Exception -> L99
        e r19 = this.d;     // Catch: Exception -> L99
        if (e.F(r19) < 17) goto L59;
        boolean r20 = true;
    L60:
        e.Z(r19, r20);     // Catch: Exception -> L99
        e r21 = this.d;     // Catch: Exception -> L99
        if (e.F(r21) < 16) goto L63;
        boolean r22 = true;
    L64:
        e.Y(r21, r22);     // Catch: Exception -> L99
        e r23 = this.d;     // Catch: Exception -> L99
        if (e.F(r23) < 15) goto L67;
        boolean r24 = true;
    L68:
        e.X(r23, r24);     // Catch: Exception -> L99
        e r25 = this.d;     // Catch: Exception -> L99
        if (e.F(r25) < 14) goto L71;
        boolean r26 = true;
    L72:
        e.W(r25, r26);     // Catch: Exception -> L99
        e r27 = this.d;     // Catch: Exception -> L99
        if (e.F(r27) < 12) goto L75;
        boolean r28 = true;
    L76:
        e.V(r27, r28);     // Catch: Exception -> L99
        e r29 = this.d;     // Catch: Exception -> L99
        if (e.F(r29) < 10) goto L79;
        boolean r30 = true;
    L80:
        e.U(r29, r30);     // Catch: Exception -> L99
        e r31 = this.d;     // Catch: Exception -> L99
        if (e.F(r31) < 9) goto L83;
        boolean r32 = true;
    L84:
        e.n(r31, r32);     // Catch: Exception -> L99
        e r33 = this.d;     // Catch: Exception -> L99
        if (e.F(r33) < 8) goto L87;
        boolean r34 = true;
    L88:
        e.m(r33, r34);     // Catch: Exception -> L99
        e r35 = this.d;     // Catch: Exception -> L99
        if (e.F(r35) >= 6) goto L92;
        r11 = false;
    L92:
        e.l(r35, r11);     // Catch: Exception -> L99
        if (e.F(this.d) >= 3) goto L95;
        zzb.zzj("BillingClient", "In-app billing API version 3 is not supported on this device.");     // Catch: Exception -> L99
        r14 = 36;
    L95:
        if (r8 != 0) goto L97;
        e.S(this.d, 2);     // Catch: Exception -> L99
    L103:
        e0 r36 = e.K(this.d);
        if (r8 != 0) goto L106;
        r36.c(d0.b(6));
        c(g0.l);
    L107:
        return null;
    L106:
        g r37 = g0.a;
        r36.b(d0.a(r14, 6, r37));
        c(r37);
        goto L107
    L97:
        e.S(this.d, 0);     // Catch: Exception -> L99
        e.o(this.d, null);     // Catch: Exception -> L99
        goto L103
    L87:
        r34 = false;
        goto L88
    L83:
        r32 = false;
        goto L84
    L79:
        r30 = false;
        goto L80
    L75:
        r28 = false;
        goto L76
    L71:
        r26 = false;
        goto L72
    L67:
        r24 = false;
        goto L68
    L63:
        r22 = false;
        goto L64
    L59:
        r20 = false;
        goto L60
    L55:
        r18 = false;
        goto L56
    L51:
        r16 = false;
        goto L52
    L47:
        r6 = false;
        goto L48
    L35:
        r14 = 1;
        goto L36
    L31:
        r13 = false;
        goto L32
    L27:
        r10 = false;
        goto L28
    L114:
        r8 = e.M(this.d).zzq(r7, r5, "subs");     // Catch: Exception -> L99
    L99:
        e = e;
        r3 = r8;
    L102:
        zzb.zzk("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
        e.S(this.d, 0);
        e.o(this.d, null);
        r14 = 42;
        r8 = r3;
        goto L103
    L23:
        r7 = 0;
    L101:
        e = e;
        goto L102
    L12:
        r1 = null;
        goto L13
    }

    final /* synthetic */ void b() {
        e.S(this.d, 0);
        e.o(this.d, null);
        e0 r0 = e.K(this.d);
        g r1 = g0.n;
        r0.b(d0.a(24, 6, r1));
        c(r1);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r7, IBinder r8) {
        zzb.zzi("BillingClient", "Billing service connected.");
        e.o(this.d, com.google.android.gms.internal.play_billing.zzd.zzn(r8));
        e r0 = this.d;
        if (e.R(r0, new t(this), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new u(this), e.J(r0)) != null) goto L6;
        g r9 = e.L(this.d);
        e.K(this.d).b(d0.a(25, 6, r9));
        c(r9);
        return;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r2) {
        zzb.zzj("BillingClient", "Billing service disconnected.");
        e.K(this.d).a(zzgd.zzw());
        e.o(this.d, null);
        e.S(this.d, 0);
        Object r3 = this.a;
        monitor-enter(r3);
        f r0 = this.c;     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        r0.d();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
