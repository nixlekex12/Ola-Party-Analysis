package com.yy.hiyo.channel.plugins.voiceroom.base.bottombar;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.logger.m;
import com.yy.base.utils.g1;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelDynamicInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.p1;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.base.partytips.PartyTipsPresenter;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.g;
import com.yy.yylite.commonbase.hiido.i;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelJoinGuidePresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    public static final a m = null;

    @Nullable
    private View h;

    @Nullable
    private g i;
    private long j;
    private int k;
    private boolean l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements d1.i {
        final /* synthetic */ ChannelJoinGuidePresenter a;

        public static final class a implements y.c {
            final /* synthetic */ ChannelJoinGuidePresenter a;

            a(ChannelJoinGuidePresenter r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.y.c
            public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
                m.l("ChannelJoinGuidePresenter", "fetchChannelDetailInfo onError:" + r2 + ", " + r3 + ", " + r4, new Object[0]);
            }

            @Override // com.yy.hiyo.channel.base.service.y.c
            public void b(@Nullable String r4, @Nullable ChannelDetailInfo r5) {
                StringBuilder r0 = new StringBuilder();
                r0.append("onlines:");
                if (r5 == null) goto L7;
                ChannelDynamicInfo r1 = r5.dynamicInfo;
                if (r1 == null) goto L7;
                Long r2 = Long.valueOf(r1.onlines);
            L8:
                r0.append(r2);
                r0.append(", mHasOnlineChange:");
                r0.append(ChannelJoinGuidePresenter.lf(this.a));
                m.l("ChannelJoinGuidePresenter", r0.toString(), new Object[0]);
                if (ChannelJoinGuidePresenter.lf(this.a) == true) goto L18;
                ChannelJoinGuidePresenter r3 = this.a;
                if (r5 == null) goto L15;
                ChannelDynamicInfo r6 = r5.dynamicInfo;
                if (r6 == null) goto L15;
                long r7 = r6.onlines;
            L16:
                ChannelJoinGuidePresenter.nf(r3, r4, r7);
                return;
            L15:
                r7 = 0;
                goto L16
            L18:
                return;
            L7:
                r2 = null;
                goto L8
            }
        }

        b(ChannelJoinGuidePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void a(@Nullable j r3, int r4, @Nullable String r5, @Nullable Exception r6) {
            StringBuilder r0 = new StringBuilder();
            r0.append("channel:");
            if (r3 == null) goto L5;
            String r7 = r3.e();
        L6:
            r0.append(r7);
            r0.append(", code:");
            r0.append(r4);
            r0.append(", tips:");
            r0.append(r5);
            r0.append(", e:");
            r0.append(r6);
            m.d("ChannelJoinGuidePresenter", r0.toString(), new Object[0]);
            return;
        L5:
            r7 = null;
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void b(@Nullable j r2, long r3, @Nullable List<ChannelUser> r5) {
            ChannelJoinGuidePresenter.mf(this.a, r3);
            StringBuilder r6 = new StringBuilder();
            r6.append("getMemberAndMasterList id:");
            if (r2 == null) goto L5;
            String r4 = r2.e();
        L6:
            r6.append(r4);
            r6.append(", total:");
            r6.append(r3);
            m.l("ChannelJoinGuidePresenter", r6.toString(), new Object[0]);
            if (ChannelJoinGuidePresenter.lf(this.a) == true) goto L14;
            e0 r7 = this.a.getChannel();
            if (r7 == null) goto L15;
            y r8 = r7.x();
            if (r8 == null) goto L16;
            r8.zb(new a(this.a));
            return;
        L16:
            return;
        L15:
            return;
        L14:
            return;
        L5:
            r4 = null;
            goto L6
        }
    }

    static {
        m = new a(null);
    }

    public ChannelJoinGuidePresenter() {
        this.k = 800;
    }

    public static /* synthetic */ void jf(ChannelJoinGuidePresenter r0, View r1) {
        sf(r0, r1);
    }

    public static /* synthetic */ void kf(ChannelJoinGuidePresenter r0, View r1) {
        rf(r0, r1);
    }

    public static final /* synthetic */ boolean lf(ChannelJoinGuidePresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ void mf(ChannelJoinGuidePresenter r0, long r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void nf(ChannelJoinGuidePresenter r0, String r1, long r2) {
        r0.tf(r1, r2);
    }

    private final void qf() {
        if (this.i != null) goto L5;
        View r0 = LayoutInflater.from(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()).inflate(R.layout.invite_bubble_guide_view, null);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.weight.bubble.BubbleLinearLayout");
        BubbleLinearLayout r1 = (BubbleLinearLayout) r0;
        r1.setFillColor(Color.parseColor("#f3272735"));
        r1.setCornerRadius(w0.d(5.0f));
        g r2 = new g(r1, r1);
        r1.findViewById(R.id.tv_post).setOnClickListener(new com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.a(this));
        this.i = r2;
    L5:
        final View r3 = this.h;
        if (r3 == null) goto L9;
        r3.postDelayed(new com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.b(this, r3), 100);
        return;
    }

    private static final void rf(ChannelJoinGuidePresenter r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "invite_join_channel_point_click").p("room_id", r3.e()).p("user_role", String.valueOf(r3.getChannel().t3().d4())));
        p1 r5 = new p1(r3.getChannel().l());
        r5.q(2);
        r3.getChannel().u3().C8(r5, r3.e(), true);
        g r6 = r3.i;
        if (r6 == null) goto L6;
        r6.dismiss();
        return;
    }

    private static final void sf(ChannelJoinGuidePresenter r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$this_run");
        g r0 = r4.i;
        if (r0 == null) goto L5;
        r0.r(r4.h, BubbleStyle.ArrowDirection.Down, 0);
    L5:
        r5.setTag(R.id.channel_add_bubble_popup_window, r4.i);
        m.l("ChannelJoinGuidePresenter", "show bubble PopWindow " + r4.i, new Object[0]);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "invite_join_channel_point_show").p("room_id", r4.e()).p("user_role", String.valueOf(r4.getChannel().t3().d4())));
    }

    private final void tf(String r11, long r12) {
        boolean r0 = getChannel().t3().S1();
        m.l("ChannelJoinGuidePresenter", "onOnlineNumChangeListener owner:" + r0 + ", channelId:" + r11 + ", onlineNum:" + r12 + ", mTotalChannelPeople:" + this.j + ", mMaxGuidePeopleNum:" + this.k + ", hasOnlineChange:" + this.l, new Object[0]);
        this.l = true;
        if (r0 == false) goto L42;
        long r6 = 0;
        if (this.j <= 0) goto L8;
        return;
    L8:
        if (((PartyTipsPresenter) getPresenter(PartyTipsPresenter.class)).Cf() == false) goto L10;
        return;
    L10:
        View r1 = this.h;
        if (r1 == null) goto L13;
        Object r2 = r1.getTag(R.id.channel_add_bubble_popup_window);
    L15:
        if ((r2 instanceof g) == true) goto L17;
    L20:
        SharedPreferences r3 = g1.d();
        if (r3 != null) goto L23;
    L25:
        boolean r4 = false;
    L27:
        if (r4 == false) goto L33;
        if (r12 < 10) goto L33;
        m.l("ChannelJoinGuidePresenter", "first guide!!!", new Object[0]);
        qf();
        SharedPreferences.Editor r13 = r3.edit();
        Intrinsics.checkNotNullExpressionValue(r13, "editor");
        r13.putBoolean("channel_has_show_first_invite_guide", true);
    L31:
        r13.apply();
        return;
    L33:
        if (r12 >= 80) goto L35;
        return;
    L35:
        if (r3 == null) goto L38;
        r6 = r3.getLong("channel_daily_show_invite_guide", 0);
    L38:
        if (s1.r(r6, System.currentTimeMillis()) == true) goto L45;
        m.l("ChannelJoinGuidePresenter", "daily guide!!!", new Object[0]);
        qf();
        if (r3 == null) goto L46;
        r13 = r3.edit();
        Intrinsics.checkNotNullExpressionValue(r13, "editor");
        r13.putLong("channel_daily_show_invite_guide", System.currentTimeMillis());
        goto L31
    L46:
        return;
    L45:
        return;
    L23:
        if (r3.getBoolean("channel_has_show_first_invite_guide", false) == true) goto L25;
        r4 = true;
        goto L27
    L17:
        if (((g) r2).isShowing() == false) goto L20;
        m.l("ChannelJoinGuidePresenter", "showBubbleView Failed, Cur is Showing " + r2, new Object[0]);
        return;
    L13:
        r2 = null;
        goto L15
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void Hc(@Nullable String r1, long r2) {
        super.Hc(r1, r2);
        tf(r1, r2);
    }

    public final void pf(@Nullable View r4) {
        this.h = r4;
        com.yy.appbase.unifyconfig.config.a r5 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r5 instanceof q2) == false) goto L5;
        q2 r6 = (q2) r5;
    L6:
        if (r6 != null) goto L8;
    L12:
        e0 r7 = getChannel();
        if (r7 == null) goto L20;
        j r8 = r7.q();
        if (r8 == null) goto L21;
        d1 r9 = r8.t3();
        if (r9 == null) goto L22;
        r9.Ha(1, 20, new b(this));
        return;
    L22:
        return;
    L21:
        return;
    L20:
        return;
    L8:
        if (r6.a() == null) goto L12;
        int r10 = r6.a().N1;
        m.l("ChannelJoinGuidePresenter", "config max people:" + r10, new Object[0]);
        if (r10 <= 0) goto L12;
        this.k = r10;
        goto L12
    L5:
        r6 = null;
        goto L6
    }
}
