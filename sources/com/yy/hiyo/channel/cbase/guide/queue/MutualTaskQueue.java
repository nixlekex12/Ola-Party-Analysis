package com.yy.hiyo.channel.cbase.guide.queue;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class MutualTaskQueue {
    private long a;

    @NotNull
    private final ConcurrentHashMap<String, c> b;
    private boolean c;
    private boolean d;

    @Nullable
    private c e;

    @NotNull
    private final j f;

    public MutualTaskQueue() {
        this(0, 1, null);
    }

    public MutualTaskQueue(long r1) {
        this.a = r1;
        this.b = new ConcurrentHashMap();
        this.f = k.b(new MutualTaskQueue$delayRunnable$2(this));
    }

    public /* synthetic */ MutualTaskQueue(long r1, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L5;
        r1 = 0;
    L5:
        this(r1);
    }

    public static /* synthetic */ void a(MutualTaskQueue r0, c r1) {
        o(r0, r1);
    }

    public static final /* synthetic */ void b(MutualTaskQueue r0, c r1) {
        r0.s(r1);
    }

    private final void f() {
        g(this.e);
    }

    private final void g(c r2) {
        if (r2 == null) goto L6;
        if (r2.c() == true) goto L6;
        return;
    L6:
        if (this.d == true) goto L13;
        c r3 = k(r2);
        if (r3 != null) goto L11;
        return;
    L11:
        n(r3);
        return;
    }

    private final MutualTaskQueue$delayRunnable$2.a i() {
        return (MutualTaskQueue$delayRunnable$2.a) this.f.getValue();
    }

    private final c k(c r15) {
        if (this.b.isEmpty() == false) goto L6;
        m.l("MutualTaskQueue", "nextTask tasks is empty", new Object[0]);
        return null;
    L6:
        long r3 = System.currentTimeMillis();
        ArrayList r16 = new ArrayList();
        Iterator<Map.Entry<String, c>> r5 = this.b.entrySet().iterator();
        c r6 = null;
        c r7 = null;
    L8:
        if (r5.hasNext() == false) goto L30;
        Map.Entry<String, c> r8 = r5.next();
        String r9 = r8.getKey();
        c r10 = r8.getValue();
        if (r10 == null) goto L11;
        if (r10.b().a() > r3) goto L14;
        if (r6 == null) goto L26;
        d r11 = r6.b();
        if (r11 == null) goto L26;
        int r12 = r11.c();
    L28:
        if (r12 <= r10.b().c()) goto L8;
        r6 = r10;
    L26:
        r12 = Integer.MAX_VALUE;
        goto L28
    L14:
        if (r7 == null) goto L18;
        d r13 = r7.b();
        if (r13 == null) goto L18;
        long r14 = r13.a();
    L20:
        if (r14 <= r10.b().a()) goto L8;
        r7 = r10;
    L18:
        r14 = Long.MAX_VALUE;
        goto L20
    L11:
        r16.add(r9);
        goto L8
    L30:
        Iterator r17 = r16.iterator();
    L32:
        if (r17.hasNext() == false) goto L34;
        this.b.remove((String) r17.next());
        goto L32
    L34:
        if (r6 == null) goto L37;
        p();
        return r6;
    L37:
        if (r7 != null) goto L39;
    L41:
        return null;
    L39:
        if (Intrinsics.c(i().a(), r7) == true) goto L41;
        p();
        i().b(r7);
        long r18 = r7.b().a() - r3;
        m.l("MutualTaskQueue", "nextTask delay: " + r18 + ", recentDelay: " + r7, new Object[0]);
        u.X(i(), r18);
        goto L41
    }

    private final void n(final c r6) {
        this.e = r6;
        long r0 = this.a;
        if (r0 >= 0) goto L5;
        r0 = 0;
    L5:
        this.a = r0;
        if (r6.b().b() <= 0) goto L8;
        this.a = r6.b().b();
    L8:
        u.X(new e(this, r6), this.a);
    }

    private static final void o(MutualTaskQueue r1, c r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$next");
        r1.s(r2);
    }

    private final void p() {
        u.Z(i());
        i().b(null);
    }

    private final void q() {
        c r0 = this.e;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L11;
        this.e = null;
        return;
    L11:
        return;
    L5:
        if (r0.c() != true) goto L7;
        goto L7
    }

    private final void s(c r4) {
        m.l("MutualTaskQueue", "startTask next: " + r4 + " pause " + this.d, new Object[0]);
        if (this.d == false) goto L5;
        return;
    L5:
        this.e = r4;
        r4.a().b(r4);
    }

    @NotNull
    public final a c(@NotNull d r3, @NotNull b r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r4, "listener");
        if (TextUtils.isEmpty(r3.d()) == true) goto L13;
        c r0 = this.b.get(r3.d());
        if (r0 == null) goto L7;
        m.d("MutualTaskQueue", "add same task duplicated, param: " + r3 + ", task: " + r0, new Object[0]);
    L9:
        if (this.c == false) goto L11;
        f();
    L11:
        return r0;
    L7:
        r0 = new c(this, r3, r4);
        this.b.put(r3.d(), r0);
        goto L9
    L13:
        throw new IllegalArgumentException("task id can not be empty");
    }

    public final void d(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "taskId");
        m.l("MutualTaskQueue", "cancel taskId: " + r4, new Object[0]);
        c r0 = this.e;
        q();
        this.b.remove(r4);
        g(r0);
    }

    public final void e() {
        m.l("MutualTaskQueue", "destroy: " + this.b.size(), new Object[0]);
        p();
        this.b.clear();
        this.d = false;
        this.e = null;
        this.c = false;
    }

    public final void h(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "taskId");
        m.l("MutualTaskQueue", "finish taskId: " + r4, new Object[0]);
        c r0 = this.e;
        q();
        this.b.remove(r4);
        g(r0);
    }

    @Nullable
    public final a j() {
        return this.e;
    }

    public final void l() {
        this.d = false;
        c r0 = this.e;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (r0.c() == true) goto L7;
        c r1 = this.e;
        Intrinsics.e(r1);
        n(r1);
        return;
    L7:
        f();
    }

    public final void m() {
        m.l("MutualTaskQueue", "pause: " + this.b.size(), new Object[0]);
        this.d = true;
    }

    public final void r() {
        m.l("MutualTaskQueue", "start: " + this.b.size(), new Object[0]);
        this.c = true;
        this.d = false;
        f();
    }
}
