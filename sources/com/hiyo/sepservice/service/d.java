package com.hiyo.sepservice.service;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import com.hiyo.sepservice.awake.HiyoGameReceiver1;
import com.hiyo.sepservice.awake.HiyoGameReceiver2;
import com.hiyo.sepservice.awake.HiyoGameReceiver3;
import com.hiyo.sepservice.awake.HiyoGameReceiver4;
import com.hiyo.sepservice.awake.HiyoGameReceiver5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import kotlin.o;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class d {

    @NotNull
    public static final d a = null;

    @NotNull
    private static final AtomicInteger b = null;

    static {
        a = new d();
        b = new AtomicInteger(1);
    }

    private d() {
    }

    private final a c(Context r3, c r4) {
        Pair<Class<?>, Integer> r5 = f(b.getAndIncrement(), r4);
        a r1 = new a(r5.getSecond().intValue());
        r1.k(r4, r5.getFirst());
        return r1;
    }

    private final int d(int r1) {
        return r1 % 5;
    }

    private final String e(int r2) {
        if (r2 != 1) goto L5;
        String r3 = "A";
    L16:
        return Intrinsics.o("hiyoGame", r3);
    L5:
        if (r2 != 2) goto L7;
        r3 = "B";
        goto L16
    L7:
        if (r2 != 3) goto L9;
        r3 = "C";
        goto L16
    L9:
        if (r2 == 4) goto L11;
        r3 = "E";
        goto L16
    L11:
        r3 = "D";
        goto L16
    }

    private final synchronized Pair<Class<?>, Integer> f(int r1, c r2) {
        monitor-enter(this);
        int r3 = d(r1);     // Catch: Throwable -> L6
        Pair<Class<?>, Integer> r4 = o.a(r2.b(r3), Integer.valueOf(r3));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    private final Pair<Class<?>, Integer> g(int r2) {
        int r0 = 1;
        if (r2 == 1) goto L14;
        r0 = 2;
        if (r2 == 2) goto L13;
        r0 = 3;
        if (r2 == 3) goto L12;
        r0 = 4;
        if (r2 == 4) goto L11;
        Object r3 = HiyoGameReceiver5.class;
        r0 = 5;
    L16:
        return o.a(r3, Integer.valueOf(r0));
    L11:
        r3 = HiyoGameReceiver4.class;
        goto L16
    L12:
        r3 = HiyoGameReceiver3.class;
        goto L16
    L13:
        r3 = HiyoGameReceiver2.class;
        goto L16
    L14:
        r3 = HiyoGameReceiver1.class;
        goto L16
    }

    private final int j(String r2) {
        switch(r2.hashCode()) {
            case 65: goto L18;
            case 66: goto L14;
            case 67: goto L10;
            case 68: goto L6;
            default: goto L21;
        };
    L21:
        return 0;
    L6:
        if (r2.equals("D") == false) goto L21;
        return 4;
    L10:
        if (r2.equals("C") == false) goto L21;
        return 3;
    L14:
        if (r2.equals("B") == false) goto L21;
        return 2;
    L18:
        if (r2.equals("A") == false) goto L21;
        return 1;
    }

    public final void a(@NotNull Context r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        int r0 = b.get();
        if (r9 <= 0) goto L9;
        int r2 = 0;
    L5:
        int r3 = r2 + 1;
        Pair<Class<?>, Integer> r4 = g(d(r2 + r0));
        com.hiyo.gamebase.log.a.a("GameServiceManager", Intrinsics.o("awake service ", r4.getSecond()), new Object[0]);
        r8.getApplicationContext().sendBroadcast(new Intent(r8, r4.getFirst()));
        if (r3 >= r9) goto L11;
        r2 = r3;
        goto L5
    L11:
        return;
    }

    public final synchronized void b(@NotNull c r2, @NotNull a r3) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "factory");     // Catch: Throwable -> L8
        Intrinsics.checkNotNullParameter(r3, "wrapper");     // Catch: Throwable -> L8
        if (r3.e(r2) != null) goto L6;
        r3.k(r2, r2.b(r3.d()));     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final synchronized a h(@NotNull Context r3, @NotNull c r4) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r3, "context");     // Catch: Throwable -> L6
        Intrinsics.checkNotNullParameter(r4, "factory");     // Catch: Throwable -> L6
        a r5 = c(r3, r4);     // Catch: Throwable -> L6
        com.hiyo.gamebase.log.a.e("GameServiceManager", Intrinsics.o("get new service $", Integer.valueOf(r5.d())), new Object[0]);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r5;
    L6:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final ArrayList<Integer> i(@NotNull Context r12) {
        Intrinsics.checkNotNullParameter(r12, "context");
        Object r13 = r12.getSystemService("activity");
        if (r13 == null) goto L23;
        ActivityManager r14 = (ActivityManager) r13;
        ArrayList<Integer> r2 = new ArrayList();
        Result.a r3 = Result.Companion;     // Catch: Throwable -> L19
        List<ActivityManager.RunningAppProcessInfo> r15 = r14.getRunningAppProcesses();     // Catch: Throwable -> L19
        Intrinsics.checkNotNullExpressionValue(r15, "manager.runningAppProcesses");     // Catch: Throwable -> L19
        Iterator<T> r16 = r15.iterator();     // Catch: Throwable -> L19
    L7:
        if (r16.hasNext() == false) goto L17;
        ActivityManager.RunningAppProcessInfo r4 = (ActivityManager.RunningAppProcessInfo) r16.next();     // Catch: Throwable -> L19
        String r5 = r4.processName;     // Catch: Throwable -> L19
        Intrinsics.checkNotNullExpressionValue(r5, "it.processName");     // Catch: Throwable -> L19
        if (h.U(r5, "hiyoGame", false, 2, null) == false) goto L7;
        Result.a r6 = Result.Companion;     // Catch: Throwable -> L15
        String r7 = r4.processName;     // Catch: Throwable -> L15
        Intrinsics.checkNotNullExpressionValue(r7, "it.processName");     // Catch: Throwable -> L15
        String r8 = (String) h.J0(r7, new String[]{"hiyoGame"}, false, 0, 6, null).get(1);     // Catch: Throwable -> L15
    L11:
        if (r8.length() != 1) goto L13;
        r2.add(Integer.valueOf(a.j(r8)));     // Catch: Throwable -> L15
    L13:
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        Result.a r9 = Result.Companion;     // Catch: Throwable -> L19
        Result.m826constructorimpl(n.a(th));     // Catch: Throwable -> L19
        goto L7
    L17:
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L19
    L21:
        return r2;
    L19:
        th = move-exception;
        Result.a r0 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        goto L21
    L23:
        throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
    }

    public final boolean k(@NotNull Context r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Result.a r1 = Result.Companion;     // Catch: Throwable -> L27
        Object r8 = r6.getSystemService("activity");     // Catch: Throwable -> L27
        if (r8 == null) goto L26;
        List<ActivityManager.RunningAppProcessInfo> r9 = ((ActivityManager) r8).getRunningAppProcesses();     // Catch: Throwable -> L27
        Intrinsics.checkNotNullExpressionValue(r9, "manager.runningAppProcesses");     // Catch: Throwable -> L27
        Iterator<T> r10 = r9.iterator();     // Catch: Throwable -> L27
    L7:
        if (r10.hasNext() == false) goto L14;
        Object r2 = r10.next();     // Catch: Throwable -> L27
        if (((ActivityManager.RunningAppProcessInfo) r2).pid != r7) goto L11;
        boolean r4 = true;
    L12:
        if (r4 == false) goto L7;
    L15:
        ActivityManager.RunningAppProcessInfo r3 = (ActivityManager.RunningAppProcessInfo) r2;     // Catch: Throwable -> L27
        if (r3 != null) goto L18;
        Result.m826constructorimpl(null);     // Catch: Throwable -> L27
    L29:
        return true;
    L18:
        int r11 = r3.importance;     // Catch: Throwable -> L27
        if (r11 != 200) goto L21;
        return true;
    L21:
        if (r11 == 100) goto L37;
        return false;
    L37:
        return true;
    L11:
        r4 = false;
        goto L12
    L14:
        r2 = null;
        goto L15
    L26:
        throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        Result.a r12 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        goto L29
    }

    public final boolean l(@NotNull Context r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Object r8 = r6.getSystemService("activity");
        if (r8 == null) goto L19;
        ActivityManager r9 = (ActivityManager) r8;
        Result.a r1 = Result.Companion;     // Catch: Throwable -> L15
        String r10 = Intrinsics.o(":", a.e(r7));     // Catch: Throwable -> L15
        List<ActivityManager.RunningAppProcessInfo> r11 = r9.getRunningAppProcesses();     // Catch: Throwable -> L15
        Intrinsics.checkNotNullExpressionValue(r11, "manager.runningAppProcesses");     // Catch: Throwable -> L15
        Iterator<T> r12 = r11.iterator();     // Catch: Throwable -> L15
    L6:
        Object r2 = null;
        if (r12.hasNext() == false) goto L11;
        Object r3 = r12.next();     // Catch: Throwable -> L15
        String r4 = ((ActivityManager.RunningAppProcessInfo) r3).processName;     // Catch: Throwable -> L15
        Intrinsics.checkNotNullExpressionValue(r4, "it.processName");     // Catch: Throwable -> L15
        if (h.U(r4, r10, false, 2, null) == false) goto L6;
        r2 = r3;
    L11:
        if (((ActivityManager.RunningAppProcessInfo) r2) == null) goto L25;
        return true;
    L25:
        return false;
    L15:
        th = move-exception;
        Result.a r13 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        return false;
    L19:
        throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
    }

    @NotNull
    public final synchronized a m(@NotNull Context r4, @NotNull c r5) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "context");     // Catch: Throwable -> L13
        Intrinsics.checkNotNullParameter(r5, "factory");     // Catch: Throwable -> L13
        a r0 = c(r4, r5);     // Catch: Throwable -> L13
        Intent r1 = new Intent(r4, r0.e(r5));     // Catch: Throwable -> L13
        GameServiceCrashHandler.IGameCrashProtectConfigProvider r6 = GameServiceCrashHandler.INSTANCE.getCrashProtectConfigProvider();     // Catch: Throwable -> L13
        if (r6 == null) goto L10;
        String r7 = r6.getConfig();     // Catch: Throwable -> L13
        if (r7 == null) goto L10;
        r1.putExtra("crashProtect", r7);     // Catch: Throwable -> L13
    L10:
        Unit r8 = Unit.a;     // Catch: Throwable -> L13
        r4.startService(r1);     // Catch: Throwable -> L13
        com.hiyo.gamebase.log.a.e("GameServiceManager", Intrinsics.o("Start new service $", Integer.valueOf(r0.d())), new Object[0]);     // Catch: Throwable -> L13
        monitor-exit(this);
        return r0;
    L13:
        th = move-exception;
        throw th;
    }

    public final void n(@NotNull Context r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        if (r5 >= 0) goto L5;
        return;
    L5:
        if (l(r4, r5) == false) goto L9;
        com.hiyo.gamebase.log.a.e("GameServiceManager", Intrinsics.o("stop service: ", Integer.valueOf(r5)), new Object[0]);
        Intent r0 = new Intent(r4, g(r5).getFirst());
        r0.putExtra("forceStop", true);
        Unit r6 = Unit.a;
        r4.sendBroadcast(r0);
        return;
    }
}
