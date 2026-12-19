package com.yy.hiyo.channel.module.roomgamematch;

import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.mvp.base.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements j.a<q> {

    @NotNull
    public static final C1526a d = null;

    @Nullable
    private final b a;

    @Nullable
    private com.yy.hiyo.channel.base.service.j b;
    private long c;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.roomgamematch.a$a, reason: collision with other inner class name */
    public static final class C1526a {
        private C1526a() {
        }

        public /* synthetic */ C1526a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a7(long r1);
    }

    static {
        d = new C1526a(null);
    }

    public a(@Nullable b r1) {
        this.a = r1;
    }

    private final void d(long r8) {
        long r0 = System.currentTimeMillis();
        m.l("GameMatchModel", "onReceiveUserEnterRoom uid: " + r8 + ", currentTime: " + r0 + ", lastTime: " + this.c, new Object[0]);
        if ((r0 - this.c) <= 5000) goto L8;
        this.c = r0;
        b r1 = this.a;
        if (r1 == null) goto L9;
        r1.a7(r8);
        return;
    L9:
        return;
    }

    public final void a() {
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L6;
        r0.e3(this);
        return;
    }

    public final void b(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        this.b = r2;
        if (r2 == null) goto L6;
        r2.k3(this);
        return;
    }

    public void c(@NotNull q r3) {
        Intrinsics.checkNotNullParameter(r3, "notify");
        if (r3.b != q.b.f0) goto L6;
        d(r3.c.E.a);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.j.a
    public /* bridge */ /* synthetic */ void h0(q r1) {
        c(r1);
    }
}
