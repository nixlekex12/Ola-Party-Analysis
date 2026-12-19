package com.yy.hiyo.channel.component.invite.activity;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.logger.m;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.invite.InviteData;
import com.yy.hiyo.channel.component.invite.friend.share.k;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.share.base.dataprovider.ShareDataProvider;
import com.yy.hiyo.share.base.g;
import com.yy.hiyo.share.base.n;
import com.yy.socialplatformbase.data.HagoShareData;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelActivityShareHelper {

    @Nullable
    private final h a;

    @NotNull
    private final ShareDataProvider b;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h c;
    private long d;

    public static final class a implements com.yy.hiyo.share.base.dataprovider.b {
        final /* synthetic */ ChannelActivityShareHelper a;

        a(ChannelActivityShareHelper r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.base.dataprovider.b
        public void a() {
            ChannelActivityShareHelper.e(this.a);
        }

        @Override // com.yy.hiyo.share.base.dataprovider.b
        public void onStart() {
            ChannelActivityShareHelper.f(this.a);
        }
    }

    public static final class b implements g {
        private boolean a;
        final /* synthetic */ ChannelActivityShareHelper b;
        final /* synthetic */ int c;

        b(ChannelActivityShareHelper r1, int r2) {
            this.b = r1;
            this.c = r2;
        }

        @Override // com.yy.hiyo.share.base.g
        public void a(@NotNull g.a r5) {
            Intrinsics.checkNotNullParameter(r5, "result");
            m.l("shareReal", "onResult, code %d, msg %s, hasReported %b", new Object[]{Integer.valueOf(r5.a()), r5.b(), Boolean.valueOf(this.a)});
            if (r5.a() == 1) goto L5;
            return;
        L5:
            if (this.a == false) goto L7;
            return;
        L7:
            if ((ChannelActivityShareHelper.d(this.b) instanceof com.yy.hiyo.channel.cbase.context.c) == false) goto L12;
            this.a = true;
            new k(((com.yy.hiyo.channel.cbase.context.c) ChannelActivityShareHelper.d(this.b)).getChannel()).b(this.c);
            return;
        }
    }

    public ChannelActivityShareHelper(@NotNull h r2, @NotNull ShareDataProvider r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "provider");
        this.a = r2;
        this.b = r3;
    }

    public static /* synthetic */ void a(ChannelActivityShareHelper r0, InviteData r1, String r2, n r3) {
        q(r0, r1, r2, r3);
    }

    public static /* synthetic */ void b(int r0, ChannelActivityShareHelper r1, InviteData r2, n r3) {
        n(r0, r1, r2, r3);
    }

    public static /* synthetic */ void c(ChannelActivityShareHelper r0, InviteData r1, String r2, n r3) {
        s(r0, r1, r2, r3);
    }

    public static final /* synthetic */ h d(ChannelActivityShareHelper r0) {
        return r0.a;
    }

    public static final /* synthetic */ void e(ChannelActivityShareHelper r0) {
        r0.l();
    }

    public static final /* synthetic */ void f(ChannelActivityShareHelper r0) {
        r0.t();
    }

    private final String g() {
        String r0 = x0.k(R.string.tips_room_act_invite_desc);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.tips_room_act_invite_desc)");
        return r0;
    }

    private final String h() {
        String r0 = x0.k(R.string.tips_room_act_invite_title);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.tips_room_act_invite_title)");
        return r0;
    }

    private final void i(int r31, InviteData r32, n r33, Function1<? super HagoShareData.a, Unit> r34) {
        String r3 = t1.b(com.yy.base.env.a.a() + "channel/activityDetail?", j0.k(new Pair[]{o.a("aid", r32.C.a()), o.a("cuid", String.valueOf(r32.C.c())), o.a("stype", String.valueOf(r32.o)), o.a("suid", String.valueOf(com.yy.appbase.account.b.n()))}));
        Intrinsics.checkNotNullExpressionValue(r3, "addParams(deepLink, param)");
        String r13 = h();
        String r15 = g();
        HagoShareData.c r4 = HagoShareData.Companion;
        HagoShareData.a r5 = new HagoShareData.a(2, "activity", com.yy.appbase.account.b.n(), r32.C.a(), r13, r32.C.d(), r15, r3, r32.C.b(), 0, null, null, null, null, null, null, 0, 0, 261632, null);
        r5.C(0);
        String r0 = r32.a;
        Intrinsics.checkNotNullExpressionValue(r0, "inviteData.pluginId");
        r5.I(r0);
        if (r34 == null) goto L5;
        r34.invoke(r5);
    L5:
        r33.h(r5.a());
        o(r31, r33);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void j(ChannelActivityShareHelper r0, int r1, InviteData r2, n r3, Function1 r4, int r5, Object r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = null;
    L5:
        r0.i(r1, r2, r3, r4);
    }

    private final com.yy.framework.core.ui.dialog.frame.h k() {
        if (this.c != null) goto L8;
        if (this.a == null) goto L8;
        this.c = new com.yy.framework.core.ui.dialog.frame.h(this.a.getContext());
    L8:
        return this.c;
    }

    private final void l() {
        if (this.a != null) goto L5;
        return;
    L5:
        com.yy.framework.core.ui.dialog.frame.h r0 = this.c;
        if (r0 == null) goto L9;
        Intrinsics.e(r0);
        r0.a();
        return;
    }

    private static final void n(int r8, ChannelActivityShareHelper r9, InviteData r10, n r11) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        Intrinsics.checkNotNullParameter(r10, "$inviteData");
        if (r8 == 13) goto L6;
        switch(r8) {
            case 17: goto L6;
            case 18: goto L6;
            case 19: goto L6;
            default: goto L5;
        };
    L5:
        r9.o(r8, r11);
        return;
    L6:
        Intrinsics.checkNotNullExpressionValue(r11, "shareBundle");
        j(r9, r8, r10, r11, null, 8, null);
    }

    private final void o(int r3, n r4) {
        if (r4 == null) goto L5;
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((com.yy.hiyo.share.base.c) r0.U(com.yy.hiyo.share.base.c.class)).LB(r3, r4, new b(this, r3));
        return;
    }

    private static final void q(final ChannelActivityShareHelper r1, InviteData r2, final String r3, n r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$inviteData");
        Intrinsics.checkNotNullParameter(r4, "shareBundle");
        r1.i(16, r2, r4, new ChannelActivityShareHelper$shareToNativeChannel$1$1(r1, r3));
    }

    private static final void s(final ChannelActivityShareHelper r1, InviteData r2, final String r3, n r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$inviteData");
        Intrinsics.checkNotNullParameter(r4, "shareBundle");
        r1.i(16, r2, r4, new ChannelActivityShareHelper$shareToNativeIM$1$1(r1, r3));
    }

    private final void t() {
        if (this.a != null) goto L5;
        return;
    L5:
        com.yy.framework.core.ui.dialog.frame.h r0 = k();
        Intrinsics.e(r0);
        r0.x(new m0());
    }

    public final void m(final int r6, @NotNull final InviteData r7) {
        Intrinsics.checkNotNullParameter(r7, "inviteData");
        if ((System.currentTimeMillis() - this.d) >= 2000) goto L6;
        m.d("FTVoiceRoom", "share too frequent", new Object[0]);
        return;
    L6:
        this.d = System.currentTimeMillis();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L9;
        com.yy.hiyo.share.base.c r1 = (com.yy.hiyo.share.base.c) r0.U(com.yy.hiyo.share.base.c.class);
    L10:
        if (r1 != null) goto L13;
        return;
    L13:
        if (r6 != 10) goto L15;
    L25:
        this.b.M();
        this.b.b(new a(this));
        this.b.d(new d(r6, this, r7));
        return;
    L15:
        if (r6 == 5) goto L25;
        if (r6 == 9) goto L25;
        if (r6 == 13) goto L25;
        if (r6 == 17) goto L25;
        if (r1.sj(r6) == true) goto L25;
        return;
    L9:
        r1 = null;
        goto L10
    }

    public final void p(@NotNull final InviteData r3, @Nullable final String r4) {
        Intrinsics.checkNotNullParameter(r3, "inviteData");
        this.b.d(new c(this, r3, r4));
    }

    public final void r(@NotNull final InviteData r3, @Nullable final String r4) {
        Intrinsics.checkNotNullParameter(r3, "inviteData");
        this.b.d(new e(this, r3, r4));
    }
}
