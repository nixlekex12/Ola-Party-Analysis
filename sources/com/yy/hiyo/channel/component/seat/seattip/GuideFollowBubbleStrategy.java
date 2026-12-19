package com.yy.hiyo.channel.component.seat.seattip;

import com.inmobi.commons.core.configs.CrashConfig;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.m0;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.edge.GetFollowBubbleReq;
import net.ihago.channel.srv.edge.GetFollowBubbleRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class GuideFollowBubbleStrategy extends com.yy.hiyo.channel.component.seat.seattip.a {

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;
    private final long f;

    @NotNull
    private final j g;

    @NotNull
    private final j h;

    @NotNull
    private final Runnable i;

    public static final class a extends k<GetFollowBubbleRes> {
        final /* synthetic */ GuideFollowBubbleStrategy g;

        a(GuideFollowBubbleStrategy r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetFollowBubbleRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            if (this.g.b() != null) goto L5;
            return;
        L5:
            if (this.g.b().isDestroyed() == false) goto L7;
            return;
        L7:
            if (this.g.b().getChannel() == null) goto L13;
            m.l("GuideFollowBubbleStrategy", "check 3 " + r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetFollowBubbleRes) r1, r2, r4);
        }

        public void x(@NotNull GetFollowBubbleRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            m.l("GuideFollowBubbleStrategy", "onResponse:" + r3.uid + ' ' + r3.text, new Object[0]);
            if (this.g.b() != null) goto L5;
            return;
        L5:
            if (this.g.b().isDestroyed() == false) goto L7;
            return;
        L7:
            if (this.g.b().getChannel() != null) goto L10;
            return;
        L10:
            if (r.u(r4) == false) goto L15;
            GuideFollowBubbleStrategy r5 = this.g;
            Long r7 = r3.uid;
            Intrinsics.checkNotNullExpressionValue(r7, "res.uid");
            long r8 = r7.longValue();
            String r9 = r3.text;
            Intrinsics.checkNotNullExpressionValue(r9, "res.text");
            GuideFollowBubbleStrategy.h(r5, r8, r9);
            return;
        }
    }

    public GuideFollowBubbleStrategy(@NotNull SeatTipsPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "seatPresenter");
        super(r3);
        this.b = "g_f_i_s_i_c_rec";
        this.c = "g_f_d_s_c_rec";
        this.d = "gfrishow";
        this.e = "gftscount";
        this.f = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        this.g = kotlin.k.b(new GuideFollowBubbleStrategy$mIsShowSettingFlags$2(this));
        this.h = kotlin.k.b(new GuideFollowBubbleStrategy$mDayShowCountSettingFlags$2(this));
        this.i = new c(this);
    }

    public static /* synthetic */ void e(GuideFollowBubbleStrategy r0) {
        l(r0);
    }

    public static final /* synthetic */ String f(GuideFollowBubbleStrategy r0) {
        return r0.c;
    }

    public static final /* synthetic */ String g(GuideFollowBubbleStrategy r0) {
        return r0.b;
    }

    public static final /* synthetic */ void h(GuideFollowBubbleStrategy r0, long r1, String r3) {
        r0.m(r1, r3);
    }

    private final m0 j() {
        return (m0) this.h.getValue();
    }

    private final m0 k() {
        return (m0) this.g.getValue();
    }

    private static final void l(GuideFollowBubbleStrategy r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r.o().N(r4.b().e(), new GetFollowBubbleReq.Builder().build(), new a(r4));
    }

    private final void m(long r5, String r7) {
        if (b().getChannel().T2().Fa(r5) == true) goto L5;
        return;
    L5:
        if (d(r5, r7) == false) goto L12;
        k().m(this.d + b().e(), true);
        int r8 = j().i(this.e + com.yy.base.utils.m.n(), 0);
        j().o(this.e + com.yy.base.utils.m.n(), r8 + 1);
        String r9 = b().getChannel().R2().yf().getPluginId();
        if (com.yy.base.utils.r.e(r9) == false) goto L9;
        r9 = "0";
    L9:
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "follow_guide_toast_show").p("other_uid", String.valueOf(r5)).p("gid", r9).p("roomid", b().e());
        Intrinsics.checkNotNullExpressionValue(r6, "buildHiidoEvent(\"2002882…\"roomid\", host.channelId)");
        com.yy.appbase.extensions.e.b(r6);
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.seattip.e
    public boolean a() {
        return false;
    }

    public final void i() {
        u.Y(this.i);
    }
}
