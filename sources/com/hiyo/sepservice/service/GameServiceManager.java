package com.hiyo.sepservice.service;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.m;
import androidx.lifecycle.w;
import com.hiyo.sepservice.stat.SubprocessStat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class GameServiceManager implements m {

    @NotNull
    public static final GameServiceManager a = null;

    @Nullable
    private static Context b;

    @Nullable
    private static com.hiyo.sepservice.awake.e c;
    private static boolean d;

    @NotNull
    private static final CopyOnWriteArrayList<com.hiyo.sepservice.service.a> f = null;

    @Nullable
    private static b g;
    private static int h;
    private static boolean i;
    private static volatile boolean j;

    @Metadata
    public static final class a implements ILauncherStageListener {
        final /* synthetic */ com.hiyo.sepservice.service.a a;
        final /* synthetic */ IGameServiceConnection b;
        final /* synthetic */ Context c;

        a(com.hiyo.sepservice.service.a r1, IGameServiceConnection r2, Context r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.hiyo.sepservice.service.ILauncherStageListener
        public void onDestroy() {
            GameServiceManager r0 = GameServiceManager.a;
            if (GameServiceManager.a(r0, this.a, this.b.getGameId()) == false) goto L5;
            GameServiceManager.b(r0, this.a, this.c);
            return;
        L5:
            com.hiyo.gamebase.log.a.e("GameServiceManager", "onGameDestroyed", new Object[0]);
            this.a.l();
        }
    }

    static {
        a = new GameServiceManager();
        f = new CopyOnWriteArrayList();
        h = 2;
    }

    private GameServiceManager() {
    }

    public static final /* synthetic */ boolean a(GameServiceManager r0, com.hiyo.sepservice.service.a r1, String r2) {
        return r0.f(r1, r2);
    }

    public static final /* synthetic */ void b(GameServiceManager r0, com.hiyo.sepservice.service.a r1, Context r2) {
        r0.m(r1, r2);
    }

    private final void c() {
        CopyOnWriteArrayList<com.hiyo.sepservice.service.a> r0 = f;
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L9;
        Object r3 = r2.next();
        if (((com.hiyo.sepservice.service.a) r3).h() == false) goto L4;
        r1.add(r3);
        goto L4
    L9:
        if ((!r1.isEmpty()) == false) goto L14;
        Iterator r4 = r1.iterator();
    L12:
        if (r4.hasNext() == false) goto L21;
        com.hiyo.sepservice.service.a r5 = (com.hiyo.sepservice.service.a) r4.next();
        GameServiceManager r6 = a;
        Intrinsics.checkNotNullExpressionValue(r5, "w");
        r6.m(r5, b);
        goto L12
    L21:
        return;
    }

    private final boolean d(Context r3) {
        if (j == false) goto L5;
    L7:
        return false;
    L5:
        if (d.a.k(r3, com.hiyo.sepservice.a.a()) == false) goto L7;
        return true;
    }

    private final void e(Context r4) {
        if (h != 0) goto L5;
        return;
    L5:
        CopyOnWriteArrayList<com.hiyo.sepservice.service.a> r0 = f;
        if (r0.size() >= h) goto L8;
    L11:
        d r1 = d.a;
        Context r5 = r4.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context.applicationContext");
        r1.a(r5, 1);
        return;
    L8:
        if (r0.size() == h) goto L10;
        return;
    L10:
        if (j() == true) goto L11;
    }

    private final synchronized boolean f(com.hiyo.sepservice.service.a r6, String r7) {
        monitor-enter(this);
    L35:
        th = move-exception;
        throw th;
    L5:
        if (r6.c() == true) goto L8;
        monitor-exit(this);
        return false;
    L8:
        int r0 = r6.d();     // Catch: Throwable -> L35
        boolean r2 = true;
        if (r7 != null) goto L11;
    L14:
        boolean r3 = true;
    L15:
        if (r3 == true) goto L27;
        b r4 = g;     // Catch: Throwable -> L35
        if (r4 != null) goto L20;
    L18:
        boolean r8 = false;
    L22:
        if (r8 == false) goto L27;
        com.hiyo.gamebase.log.a.e("GameServiceManager", "match config and recycle service:" + r0 + " gameId:" + r7, new Object[0]);     // Catch: Throwable -> L35
        monitor-exit(this);
        return true;
    L20:
        if (r4.a(r7, r6.f()) != true) goto L18;
        r8 = true;
    L27:
        if (f.size() > h) goto L29;
    L31:
        r2 = false;
    L32:
        com.hiyo.gamebase.log.a.e("GameServiceManager", "Recycle Game Process " + r2 + " and sId:" + r0 + " gameId:" + r7, new Object[0]);     // Catch: Throwable -> L35
        monitor-exit(this);
        return r2;
    L29:
        if (j() == true) goto L31;
    L11:
        if (r7.length() == 0) goto L14;
        r3 = false;
        goto L15
    }

    private final com.hiyo.sepservice.service.a h(Context r11, String r12, c r13, SubprocessStat r14) {
        b r0 = g;
        if (r0 != null) goto L5;
        boolean r15 = false;
    L6:
        Iterator<T> r1 = f.iterator();
    L7:
        String r3 = null;
        if (r1.hasNext() == false) goto L27;
        Object r2 = r1.next();
        com.hiyo.sepservice.service.a r6 = (com.hiyo.sepservice.service.a) r2;
        boolean r7 = r6.a(r11);
        com.hiyo.gamebase.log.a.e("GameServiceManager", Intrinsics.o("canStartNewGame:", Boolean.valueOf(r7)), new Object[0]);
        if (r7 == false) goto L12;
    L16:
        if (r15 == false) goto L22;
        if (r7 == true) goto L19;
    L21:
        r7 = false;
    L25:
        if (r7 == false) goto L7;
    L28:
        com.hiyo.sepservice.service.a r4 = (com.hiyo.sepservice.service.a) r2;
        c();
        if (r4 != null) goto L49;
        com.hiyo.gamebase.log.a.e("GameServiceManager", "availableProcess==null", new Object[0]);
    L42:
        e = move-exception;
        com.hiyo.gamebase.log.a.b("GameServiceManager", "createService", e, new Object[0]);
        if (r14 == null) goto L47;
        r14.setReuse(2);
    L47:
        com.hiyo.sepservice.service.a r16 = d.a.h(r11, r13);
        r16.n(false);
    L48:
        r4 = r16;
        f.add(r4);
    L56:
        if (r14 == null) goto L59;
        r14.setServiceId(r4.d());
    L59:
        Class<?> r17 = r4.e(r13);
        if (r17 == null) goto L63;
        r3 = r17.getSimpleName();
    L63:
        com.hiyo.gamebase.log.a.e("GameServiceManager", Intrinsics.o("Found available service ", r3), new Object[0]);
        return r4;
    L32:
        if (d(r11) == false) goto L37;
        if (r14 == null) goto L36;
        r14.setReuse(1);     // Catch: IllegalStateException -> L42
    L36:
        r16 = d.a.m(r11, r13);     // Catch: IllegalStateException -> L42
        goto L48
    L37:
        if (r14 == null) goto L40;
        r14.setReuse(2);     // Catch: IllegalStateException -> L42
    L40:
        com.hiyo.sepservice.service.a r5 = d.a.h(r11, r13);     // Catch: IllegalStateException -> L42
        r5.n(false);     // Catch: IllegalStateException -> L42
        r16 = r5;
        goto L48
    L49:
        d.a.b(r13, r4);
        if (r14 == null) goto L53;
        r14.setProcessUseTime(r4.f());
    L53:
        if (r14 == null) goto L56;
        r14.setReuse(0);
        goto L56
    L19:
        if (r6.g() == false) goto L21;
        r7 = true;
        goto L25
    L22:
        if (r14 == null) goto L25;
        r14.setProcessUseTime(r6.f());
        goto L25
    L12:
        if (r6.i() == false) goto L16;
        if (r14 == null) goto L16;
        r14.setFindKillService(true);
        goto L16
    L27:
        r2 = null;
        goto L28
    L5:
        r15 = r0.b(r12);
        goto L6
    }

    private final boolean j() {
        Iterator<T> r0 = f.iterator();
    L3:
        boolean r2 = true;
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if ((!((com.hiyo.sepservice.service.a) r1).i()) == false) goto L3;
    L10:
        if (r1 == null) goto L13;
        r2 = false;
    L13:
        if (r2 == false) goto L15;
        com.hiyo.gamebase.log.a.e("GameServiceManager", "AllServiceIsBusy", new Object[0]);
    L15:
        return r2;
    L8:
        r1 = null;
        goto L10
    }

    private final void l(int r4, Context r5) {
        Iterator<T> r0 = f.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Object r1 = r0.next();
        if (((com.hiyo.sepservice.service.a) r1).d() != r4) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L4;
    L12:
        com.hiyo.sepservice.service.a r3 = (com.hiyo.sepservice.service.a) r1;
        if (r3 == null) goto L15;
        f.remove(r3);
        d.a.n(r5, r3.d());
        return;
    L15:
        d.a.n(r5, r4);
        return;
    L8:
        r2 = false;
        goto L9
    L11:
        r1 = null;
        goto L12
    }

    private final void m(com.hiyo.sepservice.service.a r2, Context r3) {
        f.remove(r2);
        if (r3 == null) goto L6;
        d.a.n(r3, r2.d());
        e(r3);
        return;
    }

    private final synchronized void n(Context r2) {
        monitor-enter(this);
        b = r2.getApplicationContext();     // Catch: Throwable -> L15
        if (d == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        d = true;     // Catch: Throwable -> L15
        Result.a r3 = Result.Companion;     // Catch: Throwable -> L11
        w.h().getLifecycle().a(this);     // Catch: Throwable -> L11
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L11
    L13:
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L15
        Result.m826constructorimpl(n.a(th));     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onStart() {
        com.hiyo.sepservice.awake.e r0 = c;
        if (r0 == null) goto L6;
        r0.g();
    L6:
        j = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private final void onStop() {
        com.hiyo.sepservice.awake.e r0 = c;
        if (r0 == null) goto L6;
        r0.h();
    L6:
        j = true;
    }

    public static /* synthetic */ int r(GameServiceManager r0, Activity r1, IGameServiceConnection r2, c r3, Bundle r4, int r5, Object r6) {
        if ((r5 & 8) == 0) goto L6;
        r4 = null;
    L6:
        return r0.q(r1, r2, r3, r4);
    }

    public final void g() {
        Context r0 = b;
        if (r0 == null) goto L19;
        Iterator<T> r1 = f.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        com.hiyo.sepservice.service.a r2 = (com.hiyo.sepservice.service.a) r1.next();
        if (r2.b(r0) == true) goto L6;
        r2.m();
        com.hiyo.gamebase.log.a.c("GameServiceManager", "find service be killed", new Object[0]);
        goto L6
    L10:
        c();
        d r3 = d.a;
        int r4 = r3.i(r0).size();
        int r5 = h - r4;
        if (r5 <= 0) goto L20;
        r3.a(r0, r5);
        return;
    L20:
        return;
    }

    public final void i(@NotNull Context r2, int r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        if (r4 == false) goto L5;
        c = new com.hiyo.sepservice.awake.e();
    L5:
        n(r2);
        i = r4;
        h = r3;
        if (r4 == true) goto L11;
        int r5 = r3 - f.size();
        if (r5 <= 0) goto L12;
        d.a.a(r2, r5);
        return;
    L12:
        return;
    }

    public final void k(@Nullable Integer r5) {
        if (r5 == null) goto L22;
        Iterator<T> r0 = f.iterator();
    L5:
        if (r0.hasNext() == false) goto L12;
        Object r1 = r0.next();
        if (((com.hiyo.sepservice.service.a) r1).d() != r5.intValue()) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == false) goto L5;
    L13:
        com.hiyo.sepservice.service.a r3 = (com.hiyo.sepservice.service.a) r1;
        if (r3 == null) goto L23;
        r3.m();
        m(r3, b);
        return;
    L23:
        return;
    L9:
        r2 = false;
        goto L10
    L12:
        r1 = null;
        goto L13
    }

    public final void o() {
        com.hiyo.sepservice.awake.e r0 = c;
        if (r0 == null) goto L6;
        r0.h();
    L6:
        c = null;
        Context r1 = b;
        if (r1 == null) goto L18;
        ArrayList<Integer> r2 = d.a.i(r1);
        Iterator<T> r3 = f.iterator();
    L10:
        if (r3.hasNext() == false) goto L14;
        com.hiyo.sepservice.service.a r4 = (com.hiyo.sepservice.service.a) r3.next();
        if (r4.j() == false) goto L10;
        r2.remove(Integer.valueOf(r4.d()));
        goto L10
    L14:
        Iterator<T> r5 = r2.iterator();
    L16:
        if (r5.hasNext() == false) goto L25;
        int r6 = ((Number) r5.next()).intValue();
        a.l(r6, r1);
        goto L16
    L25:
        return;
    }

    public final void p(@Nullable b r1) {
        g = r1;
    }

    public final synchronized int q(@NotNull Activity r9, @NotNull IGameServiceConnection r10, @NotNull c r11, @Nullable Bundle r12) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r9, "activity");     // Catch: Throwable -> L24
        Intrinsics.checkNotNullParameter(r10, "connection");     // Catch: Throwable -> L24
        Intrinsics.checkNotNullParameter(r11, "factory");     // Catch: Throwable -> L24
        int r0 = -1;
        Context r1 = r9.getApplicationContext();     // Catch: Throwable -> L21
        Intrinsics.checkNotNullExpressionValue(r1, "context");     // Catch: Throwable -> L21
        n(r1);     // Catch: Throwable -> L21
        String r2 = r10.getGameId();     // Catch: Throwable -> L21
        if (r2 != null) goto L8;
        r2 = "";
    L8:
        com.hiyo.sepservice.service.a r3 = h(r1, r2, r11, r10.getSubProcessStat());     // Catch: Throwable -> L21
        r0 = r3.d();     // Catch: Throwable -> L21
        Intent r4 = new Intent(r1, r3.e(r11));     // Catch: Throwable -> L21
        GameServiceCrashHandler.IGameCrashProtectConfigProvider r5 = GameServiceCrashHandler.INSTANCE.getCrashProtectConfigProvider();     // Catch: Throwable -> L21
        if (r5 == null) goto L15;
        String r6 = r5.getConfig();     // Catch: Throwable -> L21
        if (r6 == null) goto L15;
        r4.putExtra("crashProtect", r6);     // Catch: Throwable -> L21
    L15:
        if (r12 == null) goto L18;
        r4.putExtras(r12);     // Catch: Throwable -> L21
    L18:
        Unit r13 = Unit.a;     // Catch: Throwable -> L21
        r9.bindService(r4, r10.getRealConnection(), 65);     // Catch: Throwable -> L21
        com.hiyo.gamebase.log.a.e("GameServiceManager", Intrinsics.o("bind service ", Integer.valueOf(r3.d())), new Object[0]);     // Catch: Throwable -> L21
        r3.o();     // Catch: Throwable -> L21
        r10.setLauncherStageListener(new a(r3, r10, r1));     // Catch: Throwable -> L21
        int r14 = r3.d();     // Catch: Throwable -> L21
        monitor-exit(this);
        return r14;
    L21:
        s(r9, r10.getRealConnection(), r0);     // Catch: Throwable -> L24
        return r(this, r9, r10, r11, null, 8, null);
    L24:
        th = move-exception;
        throw th;
    }

    public final void s(@NotNull Activity r4, @NotNull ServiceConnection r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "activity");
        Intrinsics.checkNotNullParameter(r5, "connection");
        r4.unbindService(r5);     // Catch: IllegalArgumentException -> L5
        com.hiyo.gamebase.log.a.e("GameServiceManager", Intrinsics.o("Unbind service ", Integer.valueOf(r6)), new Object[0]);     // Catch: IllegalArgumentException -> L5
        return;
    L5:
        e = move-exception;
        com.hiyo.gamebase.log.a.b("GameServiceManager", "Unbind service " + r6 + " failed", e, new Object[0]);
    }
}
