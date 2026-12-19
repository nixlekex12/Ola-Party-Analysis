package com.yy.hiyo.channel.component.barrage;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.service.k;
import com.yy.hiyo.channel.base.service.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class f {

    @NotNull
    public static final a c = null;
    private int a;

    @Nullable
    private b b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public final class b implements Runnable {

        @NotNull
        private final k.a a;
        final /* synthetic */ f b;

        public b(@NotNull f r2, k.a r3) {
            Intrinsics.checkNotNullParameter(r3, "barrageMsgListener");
            this.b = r2;
            this.a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.a(this.b, this.a);
        }
    }

    static {
        c = new a(null);
    }

    public f() {
    }

    public static final /* synthetic */ void a(f r0, k.a r1) {
        r0.d(r1);
    }

    private final void d(k.a r6) {
        this.a++;
        com.yy.hiyo.channel.base.bean.barrage.c r1 = new com.yy.hiyo.channel.base.bean.barrage.c();
        if ((this.a % 2) != 0) goto L5;
        long r2 = com.yy.appbase.account.b.n();
    L6:
        r1.e(r2);
        r1.w(12);
        r1.r(56);
        r1.d(this.a);
        r1.u("万人场压测 " + this.a + " uid: " + r1.c());
        r1.q("https://o-static.ihago.net/ikxd/2484539895f92d93d15efa5022de2933/compile.icon_barrage_bg_lv3.9.png");
        r1.v(((l) ServiceManagerProxy.getService(l.class)).OE(((l) ServiceManagerProxy.getService(l.class)).gt().f()));
        u.X(this.b, 10000);
        r6.a(r1);
        m.l("BarrageTest", "sendTestMsg " + this.a, new Object[0]);
        return;
    L5:
        r2 = 101293222;
        goto L6
    }

    public final void b() {
        u.Z(this.b);
    }

    public final void c(@NotNull k.a r6) {
        Intrinsics.checkNotNullParameter(r6, "barrageMsgListener");
        if (com.yy.base.env.l.F() == true) goto L5;
        return;
    L5:
        int r1 = 0;
    L6:
        this.a = r1;
        if (this.a >= 100) goto L13;
        com.yy.hiyo.channel.base.bean.barrage.c r2 = new com.yy.hiyo.channel.base.bean.barrage.c();
        if ((this.a % 2) != 0) goto L11;
        long r3 = com.yy.appbase.account.b.n();
    L12:
        r2.e(r3);
        r2.w(12);
        r2.r(56);
        r2.d(this.a);
        r2.u("万人场压fdajfkdjaflkdjsfklajsdklfjas测 " + this.a + " uid: " + r2.c());
        r2.q("https://o-static.ihago.net/ikxd/2484539895f92d93d15efa5022de2933/compile.icon_barrage_bg_lv3.9.png");
        r2.v(((l) ServiceManagerProxy.getService(l.class)).OE(((l) ServiceManagerProxy.getService(l.class)).gt().f()));
        r6.a(r2);
        r1 = this.a + 1;
        goto L6
    L11:
        r3 = 101293222;
        goto L12
    L13:
        b r0 = this.b;
        if (r0 == null) goto L16;
        u.Z(r0);
    L16:
        b r4 = new b(this, r6);
        this.b = r4;
        u.X(r4, 10000);
    }
}
