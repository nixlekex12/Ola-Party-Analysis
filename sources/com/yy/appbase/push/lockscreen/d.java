package com.yy.appbase.push.lockscreen;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.gson.e;
import com.hgrouter.HgRouter;
import com.yy.appbase.push.PushNotificationData;
import com.yy.appbase.push.y;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import ikxd.msg.StyleType;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    private final e a;
    private boolean b;
    private final LinkedList<LockScreenInfo> c;
    private final com.yy.appbase.screen.c d;

    class a implements com.yy.appbase.screen.c {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.screen.c
        public void a(Context r1) {
            d.e(this.a);
        }

        @Override // com.yy.appbase.screen.c
        public void b(Context r1) {
        }

        @Override // com.yy.appbase.screen.c
        public void c(Context r1) {
            d.d(this.a);
        }
    }

    private static class b {
        public static final d a = null;

        static {
            a = new d(null);
        }
    }

    private d() {
        this.c = new LinkedList();
        this.d = new a(this);
        this.a = new e();
        q();
    }

    /* synthetic */ d(a r1) {
        this();
    }

    public static /* synthetic */ void a(Function1 r0, LockScreenInfo r1) {
        l(r0, r1);
    }

    public static /* synthetic */ Unit b(LockScreenInfo r0) {
        return n(r0);
    }

    public static /* synthetic */ void c(d r0, Function1 r1) {
        r0.m(r1);
    }

    static /* synthetic */ void d(d r0) {
        r0.p();
    }

    static /* synthetic */ void e(d r0) {
        r0.o();
    }

    private void g() {
        y.a().edit().remove("lock_sceen_info").apply();
    }

    private void h(final Function1<LockScreenInfo, Unit> r2) {
        u.q(new com.yy.appbase.push.lockscreen.b(this, r2));
    }

    private LockScreenInfo i() {
        String r0 = y.a().getString("lock_sceen_info", "");
        if (TextUtils.isEmpty(r0) == false) goto L7;
        return null;
    L7:
        return (LockScreenInfo) this.a.l(r0, LockScreenInfo.class);
    }

    public static d j() {
        return b.a;
    }

    private static /* synthetic */ void l(Function1 r0, LockScreenInfo r1) {
        r0.invoke(r1);
    }

    private /* synthetic */ void m(final Function1 r3) {
        LinkedList<LockScreenInfo> r0 = this.c;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (r.f(this.c) == true) goto L7;
        final LockScreenInfo r1 = this.c.removeFirst();     // Catch: Throwable -> L15
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L15
        if (r1 != null) goto L11;
        r1 = i();
    L11:
        if (r1 == null) goto L13;
        g();
    L13:
        u.W(new c(r3, r1));
        return;
    L7:
        r1 = null;
        goto L8
    }

    private static /* synthetic */ Unit n(LockScreenInfo r5) {
        if (r5 != null) goto L6;
        m.l("LockScreenPushManager", "onScreenOn info is empty!!!", new Object[0]);
        return null;
    L6:
        m.l("LockScreenPushManager", "onScreenOn showLockPush style: %s title: %s  content: %s", new Object[]{Integer.valueOf(r5.style), r5.title, r5.content});
        Intent r1 = new Intent();
        r1.setComponent(new ComponentName("com.live.party", "com.yy.hiyo.module.push.lockscreen.LockScreenPushActivity"));
        r1.addFlags(268435456);
        r1.addFlags(67108864);
        r1.addFlags(8388608);
        r1.putExtra("lock_data_info", r5);
        g.b.startActivity(r1);
        return null;
    }

    private void o() {
    }

    private void p() {
        if (this.b == false) goto L6;
        m.l("LockScreenPushManager", "onScreenOn isShowingLockActivity!!!", new Object[0]);
        return;
    L6:
        h(new com.yy.appbase.push.lockscreen.a());
    }

    private void q() {
        m.l("LockScreenPushManager", "registerScreenReceiver", new Object[0]);
        ((com.yy.appbase.screen.a) HgRouter.g(com.yy.appbase.screen.a.class)).n3(this.d);
    }

    private void r(LockScreenInfo r3) {
        y.a().edit().putString("lock_sceen_info", this.a.u(r3)).apply();
    }

    public void f(PushNotificationData r18) {
        if (r18 != null) goto L20;
        return;
    L20:
        String r9 = r18.x();     // Catch: Exception -> L15
        m.l("LockScreenPushManager", "addLockScreenPush style: %s title: %s content: %s payload: %s", new Object[]{Integer.valueOf(r18.G()), r18.H(), r18.g(), r9});     // Catch: Exception -> L15
        LockScreenInfo r0 = new LockScreenInfo(r18.G(), String.valueOf(r18.B().getValue()), r18.g(), r18.H(), r18.c(), r9, r18.I(), r18.z(), r18.j(), r18.h(), r18.N());     // Catch: Exception -> L15
        LinkedList<LockScreenInfo> r3 = this.c;     // Catch: Exception -> L15
        monitor-enter(r3);     // Catch: Exception -> L15
        this.c.addFirst(r0);     // Catch: Throwable -> L12
        monitor-exit(r3);     // Catch: Throwable -> L12
        r(r0);     // Catch: Exception -> L15
        return;
    L12:
        th = move-exception;
        throw th;     // Catch: Exception -> L15
    L15:
        e = move-exception;
        m.c("LockScreenPushManager", "addLockScreenPush error", e, new Object[0]);
    }

    public boolean k(int r2) {
        if (r2 != StyleType.StyleTypeLockScreen1.getValue()) goto L5;
    L8:
        return true;
    L5:
        if (r2 == StyleType.StyleTypeLockScreen2.getValue()) goto L8;
        return false;
    }

    public void s(boolean r4) {
        m.l("LockScreenPushManager", "setShowingLockActivity: %s", new Object[]{Boolean.valueOf(r4)});
        this.b = r4;
    }
}
