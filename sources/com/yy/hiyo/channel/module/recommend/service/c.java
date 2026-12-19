package com.yy.hiyo.channel.module.recommend.service;

import androidx.lifecycle.LiveData;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.d1;
import com.yy.base.utils.network.g;
import com.yy.framework.core.m;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.bean.s0;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.module.recommend.base.bean.c1;
import com.yy.hiyo.channel.module.recommend.base.i;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements i, t, l.c {

    @NotNull
    public static final a c = null;

    @NotNull
    private final m a;

    @NotNull
    private final androidx.lifecycle.t<c1> b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements l.e {
        final /* synthetic */ c a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        b(c r1, String r2, String r3, String r4, String r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void a(int r2, @Nullable String r3, @Nullable Exception r4) {
            com.yy.base.logger.m.d("ChannelPermitService", "requestCreatePermit, code=" + r2 + ", msg=" + r3, new Object[0]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.channel.base.l.e
        public void b(@Nullable MyChannelControlConfig r6) {
            if (r6 == null) goto L8;
            c1 r0 = (c1) c.b(this.a).f();
            if (r0 != null) goto L6;
        L7:
            androidx.lifecycle.t r1 = c.b(this.a);
            c1 r2 = new c1();
            r2.g(r6.canCreateChannel);
            r2.h(r6.channelId);
            r2.e(r6.canCreateMultiVideoRoom);
            r2.f(r6.canUseShowVideo);
            r1.q(r2);
            d1.y(this.b, r6.channelId);
            d1.u(this.c, r6.canCreateChannel);
            d1.u(this.d, r6.canCreateMultiVideoRoom);
            d1.u(this.e, r6.canUseShowVideo);
            goto L8
        L6:
            if (r0.d(r6.canCreateChannel, r6.channelId, r6.canCreateMultiVideoRoom, r6.canUseShowVideo) == false) goto L7;
        L8:
            com.yy.base.logger.m.l("ChannelPermitService", "requestCreatePermit success", new Object[0]);
        }
    }

    static {
        c = new a(null);
    }

    public c(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = r2;
        this.b = new androidx.lifecycle.t();
        z.i().p(com.yy.framework.core.e.j, this);
        z.i().p(com.yy.framework.core.e.p, this);
        z.i().p(com.yy.framework.core.e.s, this);
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L8;
        l r4 = (l) r3.U(l.class);
        if (r4 == null) goto L9;
        r4.dH(this);
        return;
    L9:
        return;
    }

    public static final /* synthetic */ androidx.lifecycle.t b(c r0) {
        return r0.b;
    }

    private final void c() {
        String r5 = "my_channel_id_" + com.yy.appbase.account.b.n();
        String r6 = "create_channel_permit_" + com.yy.appbase.account.b.n();
        String r7 = "create_multi_video_permit_" + com.yy.appbase.account.b.n();
        String r8 = "channel_show_video_permit_" + com.yy.appbase.account.b.n();
        if (this.b.f() != null) goto L7;
        String r0 = d1.p(r5, "");
        boolean r2 = d1.g(r6, false);
        boolean r3 = d1.g(r7, false);
        boolean r1 = d1.g(r8, false);
        if (CommonExtensionsKt.k(r0) == false) goto L7;
        androidx.lifecycle.t<c1> r4 = this.b;
        c1 r9 = new c1();
        r9.g(r2);
        r9.h(r0);
        r9.e(r3);
        r9.f(r1);
        r4.q(r9);
    L7:
        c0 r10 = ServiceManagerProxy.d();
        if (r10 == null) goto L13;
        l r11 = (l) r10.U(l.class);
        if (r11 == null) goto L14;
        r11.SJ(new b(this, r5, r6, r7, r8));
        return;
    L14:
        return;
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public void Ej() {
        c();
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public /* synthetic */ void WH(String r1, s0 r2) {
        com.yy.hiyo.channel.base.m.d(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public /* synthetic */ void j8(String r1, int r2) {
        com.yy.hiyo.channel.base.m.a(this, r1, r2);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r6) {
        if (r6 == null) goto L4;
        Integer r7 = Integer.valueOf(r6.a);
    L5:
        int r0 = com.yy.framework.core.e.j;
        if (r7 != null) goto L9;
    L13:
        int r1 = com.yy.framework.core.e.p;
        if (r7 != null) goto L17;
    L23:
        int r2 = com.yy.framework.core.e.s;
        if (r7 != null) goto L27;
        return;
    L27:
        if (r7.intValue() == r2) goto L29;
        return;
    L29:
        if (com.yy.appbase.account.b.n() <= 0) goto L36;
    L12:
        c();
        return;
    L36:
        return;
    L17:
        if (r7.intValue() != r1) goto L23;
        if (this.b.f() == null) goto L21;
        return;
    L21:
        if (g.N(com.yy.base.g.b) == true) goto L12;
        return;
    L9:
        if (r7.intValue() != r0) goto L13;
        if (com.yy.appbase.account.b.n() > 0) goto L12;
        return;
    L4:
        r7 = null;
        goto L5
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.i
    @NotNull
    public LiveData<c1> sG() {
        if (this.b.f() != null) goto L6;
        c();
    L6:
        return this.b;
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public /* synthetic */ void x6() {
        com.yy.hiyo.channel.base.m.c(this);
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public /* synthetic */ void zC(HashMap r1) {
        com.yy.hiyo.channel.base.m.e(this, r1);
    }
}
