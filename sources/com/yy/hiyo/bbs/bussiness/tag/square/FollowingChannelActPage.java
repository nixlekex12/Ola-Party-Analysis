package com.yy.hiyo.bbs.bussiness.tag.square;

import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.recyclerview.BaseAdapter;
import com.yy.hiyo.bbs.base.bean.discoverpeople.DiscoverPeopleModuleData;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import net.ihago.bbs.srv.mgr.ChannelAct;
import net.ihago.bbs.srv.mgr.FollowTabType;
import net.ihago.bbs.srv.mgr.GetFollowTabMoreReq;
import net.ihago.bbs.srv.mgr.GetFollowTabMoreRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FollowingChannelActPage extends YYLinearLayout {

    @NotNull
    public static final c h = null;

    @NotNull
    private final ChannelAct a;

    @NotNull
    private final YYRecyclerView b;

    @NotNull
    private final SimpleTitleBar c;

    @NotNull
    private final CommonStatusLayout d;

    @NotNull
    private final SmartRefreshLayout f;

    @NotNull
    private BaseAdapter<ChannelAct> g;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.square.FollowingChannelActPage$3, reason: invalid class name */
    static final class AnonymousClass3 extends Lambda implements Function1<Integer, Integer> {
        public static final AnonymousClass3 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass3();
        }

        AnonymousClass3() {
            super(1);
        }

        @NotNull
        public final Integer invoke(int r2) {
            int r0 = 1;
            if (r2 == 1) goto L7;
            r0 = 0;
        L7:
            return Integer.valueOf(r0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer r1) {
            return invoke(r1.intValue());
        }
    }

    public static final class FollowingChannelActPageDivideItemHolder extends com.yy.framework.core.ui.recyclerview.a<ChannelAct> {
        public FollowingChannelActPageDivideItemHolder(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
        }

        @Override // com.yy.framework.core.ui.recyclerview.a
        public /* bridge */ /* synthetic */ void v(int r1, ChannelAct r2) {
            w(r1, r2);
        }

        public void w(int r1, @NotNull ChannelAct r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }
    }

    public static final class FollowingChannelActPageItemHolder extends com.yy.framework.core.ui.recyclerview.a<ChannelAct> {

        @NotNull
        private final YYTextView b;

        @NotNull
        private final YYTextView c;

        @NotNull
        private final YYTextView d;

        @NotNull
        private final YYTextView f;

        @NotNull
        private final RoundImageView g;

        @NotNull
        private final RoundImageView h;

        @NotNull
        private final RoundImageView i;

        @NotNull
        private final RoundImageView j;

        @NotNull
        private final RoundImageView k;

        @NotNull
        private final RoundImageView l;

        @NotNull
        private final RoundImageView m;

        @NotNull
        private final View n;

        @NotNull
        private final View o;

        @NotNull
        private final YYTextView p;

        @NotNull
        private final View q;

        @Nullable
        private ChannelAct r;

        @NotNull
        private final com.yy.base.event.kvo.helper.a s;

        public FollowingChannelActPageItemHolder(@NotNull View r11) {
            Intrinsics.checkNotNullParameter(r11, "itemView");
            super(r11);
            View r0 = r11.findViewById(R.id.pfcai_title_name);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.pfcai_title_name)");
            YYTextView r1 = (YYTextView) r0;
            this.b = r1;
            View r2 = r11.findViewById(R.id.pfcai_name);
            Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.pfcai_name)");
            this.c = (YYTextView) r2;
            View r3 = r11.findViewById(R.id.pfcai_time);
            Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.pfcai_time)");
            this.d = (YYTextView) r3;
            View r4 = r11.findViewById(R.id.pfcai_joined_count);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.pfcai_joined_count)");
            this.f = (YYTextView) r4;
            View r5 = r11.findViewById(R.id.pfcai_logo_one);
            Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.pfcai_logo_one)");
            RoundImageView r6 = (RoundImageView) r5;
            this.g = r6;
            View r7 = r11.findViewById(R.id.pfcai_logo_two);
            Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.pfcai_logo_two)");
            this.h = (RoundImageView) r7;
            View r8 = r11.findViewById(R.id.pfcai_small_logo_one);
            Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.pfcai_small_logo_one)");
            RoundImageView r9 = (RoundImageView) r8;
            this.i = r9;
            View r10 = r11.findViewById(R.id.pfcai_small_logo_two);
            Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.pfcai_small_logo_two)");
            RoundImageView r12 = (RoundImageView) r10;
            this.j = r12;
            View r13 = r11.findViewById(R.id.pfcai_small_logo_three);
            Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.pfcai_small_logo_three)");
            RoundImageView r14 = (RoundImageView) r13;
            this.k = r14;
            View r15 = r11.findViewById(R.id.pfcai_small_logo_four);
            Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.id.pfcai_small_logo_four)");
            RoundImageView r16 = (RoundImageView) r15;
            this.l = r16;
            View r17 = r11.findViewById(R.id.pfcai_small_logo_five);
            Intrinsics.checkNotNullExpressionValue(r17, "itemView.findViewById(R.id.pfcai_small_logo_five)");
            RoundImageView r18 = (RoundImageView) r17;
            this.m = r18;
            View r19 = r11.findViewById(R.id.pfcai_join);
            Intrinsics.checkNotNullExpressionValue(r19, "itemView.findViewById(R.id.pfcai_join)");
            this.n = r19;
            View r20 = r11.findViewById(R.id.pfcai_joined);
            Intrinsics.checkNotNullExpressionValue(r20, "itemView.findViewById(R.id.pfcai_joined)");
            this.o = r20;
            View r21 = r11.findViewById(R.id.pfcai_time_two);
            Intrinsics.checkNotNullExpressionValue(r21, "itemView.findViewById(R.id.pfcai_time_two)");
            this.p = (YYTextView) r21;
            View r22 = r11.findViewById(R.id.pfcai_open_flag);
            Intrinsics.checkNotNullExpressionValue(r22, "itemView.findViewById(R.id.pfcai_open_flag)");
            this.q = r22;
            this.s = new com.yy.base.event.kvo.helper.a(this);
            r6.setOnClickListener(new com.yy.hiyo.bbs.bussiness.tag.square.c(this));
            r19.setOnClickListener(new com.yy.hiyo.bbs.bussiness.tag.square.d(this));
            r11.setOnClickListener(new e(this));
            r1.setOnClickListener(new f(this));
            r9.setOnClickListener(new g(this));
            r12.setOnClickListener(new h(this));
            r14.setOnClickListener(new i(this));
            r16.setOnClickListener(new j(this));
            r18.setOnClickListener(new k(this));
        }

        public static /* synthetic */ void A(FollowingChannelActPageItemHolder r0, View r1) {
            H(r0, r1);
        }

        public static /* synthetic */ void B(FollowingChannelActPageItemHolder r0, View r1) {
            G(r0, r1);
        }

        public static /* synthetic */ void C(FollowingChannelActPageItemHolder r0, View r1) {
            I(r0, r1);
        }

        public static /* synthetic */ void D(FollowingChannelActPageItemHolder r0, View r1) {
            L(r0, r1);
        }

        public static /* synthetic */ void E(FollowingChannelActPageItemHolder r0, View r1) {
            M(r0, r1);
        }

        private static final void F(FollowingChannelActPageItemHolder r4, View r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            EntryInfo r6 = new EntryInfo(FirstEntType.FRIENDS, "4", "1");
            Message r0 = Message.obtain();
            r0.what = com.yy.appbase.a.d.f;
            ChannelAct r1 = r4.r;
            String r2 = null;
            if (r1 == null) goto L5;
            String r3 = r1.cid;
        L6:
            EnterParam r7 = EnterParam.obtain(r3, 59);
            r7.joinChannel = true;
            r7.joinMemberFrom = "74";
            r7.entryInfo = r6;
            r0.obj = r7;
            com.yy.framework.core.v.r().v(r0);
            com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_click").p("discoverd_group_source", "105").p("post_pg_source", "14");
            ChannelAct r9 = r4.r;
            if (r9 == null) goto L9;
            r2 = r9.cid;
        L9:
            com.yy.yylite.commonbase.hiido.i.O(r8.p("room_id", r2).p("page", "FollowingChannelActWindow"));
            return;
        L5:
            r3 = null;
            goto L6
        }

        private static final void G(FollowingChannelActPageItemHolder r2, View r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            ChannelAct r4 = r2.r;
            if (r4 != null) goto L5;
            return;
        L5:
            if (r4.users.size() <= 1) goto L9;
            ProfileReportBean r5 = new ProfileReportBean();
            r5.setUid(r4.users.get(1).uid);
            r5.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
            r5.setSource(0);
            com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r5);
            return;
        }

        private static final void H(FollowingChannelActPageItemHolder r2, View r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            ChannelAct r4 = r2.r;
            if (r4 != null) goto L5;
            return;
        L5:
            if (r4.users.size() <= 2) goto L9;
            ProfileReportBean r5 = new ProfileReportBean();
            r5.setUid(r4.users.get(2).uid);
            r5.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
            r5.setSource(0);
            com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r5);
            return;
        }

        private static final void I(FollowingChannelActPageItemHolder r2, View r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            ChannelAct r4 = r2.r;
            if (r4 != null) goto L5;
            return;
        L5:
            if (r4.users.size() <= 3) goto L9;
            ProfileReportBean r5 = new ProfileReportBean();
            r5.setUid(r4.users.get(3).uid);
            r5.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
            r5.setSource(0);
            com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r5);
            return;
        }

        private static final void J(FollowingChannelActPageItemHolder r2, View r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            ChannelAct r4 = r2.r;
            if (r4 != null) goto L5;
            return;
        L5:
            if (r4.users.size() <= 4) goto L9;
            ProfileReportBean r5 = new ProfileReportBean();
            r5.setUid(r4.users.get(4).uid);
            r5.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
            r5.setSource(0);
            com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r5);
            return;
        }

        private static final void K(FollowingChannelActPageItemHolder r5, View r6) {
            Intrinsics.checkNotNullParameter(r5, "this$0");
            ChannelAct r7 = r5.r;
            if (r7 == null) goto L6;
            Message r8 = Message.obtain();
            r8.what = com.yy.appbase.a.d.V0;
            String r1 = r7.act_id;
            Intrinsics.checkNotNullExpressionValue(r1, "it.act_id");
            r8.obj = new com.yy.hiyo.channel.base.service.channelpartyactivity.a(r1, 0, 2, null);
            com.yy.framework.core.v.r().v(r8);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "channel_activity_post_join").p("room_id", r7.cid).p("activity_id", r7.act_id).p("page", "FollowingChannelActWindow"));
            return;
        }

        private static final void L(FollowingChannelActPageItemHolder r5, View r6) {
            Intrinsics.checkNotNullParameter(r5, "this$0");
            ChannelAct r7 = r5.r;
            if (r7 == null) goto L13;
            Message r0 = Message.obtain();
            r0.what = com.yy.appbase.a.d.V0;
            String r8 = r7.act_id;
            Intrinsics.checkNotNullExpressionValue(r8, "it.act_id");
            String r4 = null;
            r0.obj = new com.yy.hiyo.channel.base.service.channelpartyactivity.a(r8, 0, 2, null);
            com.yy.framework.core.v.r().v(r0);
            com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "channel_activity_post_click");
            ChannelAct r1 = r5.r;
            if (r1 == null) goto L7;
            String r2 = r1.act_id;
        L8:
            com.yy.yylite.commonbase.hiido.a r10 = r9.p("activity_id", r2);
            ChannelAct r11 = r5.r;
            if (r11 == null) goto L11;
            r4 = r11.cid;
        L11:
            com.yy.yylite.commonbase.hiido.i.O(r10.p("room_id", r4).p("page", "FollowingChannelActWindow"));
            return;
        L7:
            r2 = null;
            goto L8
        }

        private static final void M(FollowingChannelActPageItemHolder r4, View r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            EntryInfo r6 = new EntryInfo(FirstEntType.FRIENDS, "4", "1");
            Message r0 = Message.obtain();
            r0.what = com.yy.appbase.a.d.f;
            ChannelAct r1 = r4.r;
            String r2 = null;
            if (r1 == null) goto L5;
            String r3 = r1.cid;
        L6:
            EnterParam r7 = EnterParam.obtain(r3, 59);
            r7.joinChannel = true;
            r7.joinMemberFrom = "74";
            r7.entryInfo = r6;
            r0.obj = r7;
            com.yy.framework.core.v.r().v(r0);
            com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_click").p("discoverd_group_source", "105").p("post_pg_source", "14");
            ChannelAct r9 = r4.r;
            if (r9 == null) goto L9;
            r2 = r9.cid;
        L9:
            com.yy.yylite.commonbase.hiido.i.O(r8.p("room_id", r2).p("page", "FollowingChannelActWindow"));
            return;
        L5:
            r3 = null;
            goto L6
        }

        private static final void N(FollowingChannelActPageItemHolder r2, View r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            ChannelAct r4 = r2.r;
            if (r4 != null) goto L5;
            return;
        L5:
            if (r4.users.size() <= 0) goto L9;
            ProfileReportBean r5 = new ProfileReportBean();
            r5.setUid(r4.users.get(0).uid);
            r5.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
            r5.setSource(0);
            com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r5);
            return;
        }

        public static /* synthetic */ void w(FollowingChannelActPageItemHolder r0, View r1) {
            K(r0, r1);
        }

        public static /* synthetic */ void x(FollowingChannelActPageItemHolder r0, View r1) {
            N(r0, r1);
        }

        public static /* synthetic */ void y(FollowingChannelActPageItemHolder r0, View r1) {
            F(r0, r1);
        }

        public static /* synthetic */ void z(FollowingChannelActPageItemHolder r0, View r1) {
            J(r0, r1);
        }

        @Nullable
        public final ChannelAct O() {
            return this.r;
        }

        public void P(int r13, @NotNull ChannelAct r14) {
            Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.DATA);
            this.r = r14;
            YYTextView r15 = this.b;
            if (r15 == null) goto L6;
            r15.setText(r14.cinfo.name);
        L6:
            com.yy.base.imageloader.g.R(this.g, CommonExtensionsKt.C(r14.cinfo.avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
            this.d.setText(com.yy.hiyo.bbs.base.f.a.b(r14.create_at));
            this.c.setText(r14.name);
            this.f.setText(com.yy.base.utils.x0.l(R.string.channel_act_joined_count, new Object[]{String.valueOf(r14.book_total)}));
            com.yy.base.imageloader.g.R(this.h, CommonExtensionsKt.C(r14.cover, 80, 0, false, 6, null), R.drawable.icon_following_default_channel_act);
            YYTextView r16 = this.p;
            StringBuilder r0 = new StringBuilder();
            com.yy.base.utils.d r3 = com.yy.base.utils.d.a;
            long r8 = 1000;
            r0.append(r3.b(new Date(r14.start.longValue() * r8), "yyyyMMdd HHmmss"));
            r0.append(" - ");
            r0.append(r3.b(new Date(r14.end.longValue() * r8), "yyyyMMdd HHmmss"));
            r16.setText(r0.toString());
            long r4 = System.currentTimeMillis() / r8;
            View r17 = this.q;
            Long r1 = r14.end;
            Intrinsics.checkNotNullExpressionValue(r1, "data.end");
            if (r4 >= r1.longValue()) goto L11;
            Long r6 = r14.start;
            Intrinsics.checkNotNullExpressionValue(r6, "data.start");
            if (r4 <= r6.longValue()) goto L11;
            int r5 = 0;
        L12:
            r17.setVisibility(r5);
            if (r14.users.size() < 5) goto L15;
            this.m.setVisibility(0);
            com.yy.base.imageloader.g.R(this.m, CommonExtensionsKt.C(r14.users.get(4).avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
        L17:
            if (r14.users.size() < 4) goto L19;
            this.l.setVisibility(0);
            com.yy.base.imageloader.g.R(this.l, CommonExtensionsKt.C(r14.users.get(3).avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
        L21:
            if (r14.users.size() < 3) goto L23;
            this.k.setVisibility(0);
            com.yy.base.imageloader.g.R(this.k, CommonExtensionsKt.C(r14.users.get(2).avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
        L25:
            if (r14.users.size() < 2) goto L27;
            this.j.setVisibility(0);
            com.yy.base.imageloader.g.R(this.j, CommonExtensionsKt.C(r14.users.get(1).avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
        L29:
            if (r14.users.size() < 1) goto L31;
            this.i.setVisibility(0);
            com.yy.base.imageloader.g.R(this.i, CommonExtensionsKt.C(r14.users.get(0).avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
        L32:
            this.s.d(((com.yy.hiyo.bbs.base.service.f) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.f.class)).M());
            return;
        L31:
            this.i.setVisibility(8);
            goto L32
        L27:
            this.j.setVisibility(8);
            goto L29
        L23:
            this.k.setVisibility(8);
            goto L25
        L19:
            this.l.setVisibility(8);
            goto L21
        L15:
            this.m.setVisibility(8);
        L11:
            r5 = 8;
            goto L12
        }

        @KvoMethodAnnotation(name = "joinedActivities", sourceClass = DiscoverPeopleModuleData.class)
        public final void onJoinedActivities(@NotNull com.yy.base.event.kvo.b r3) {
            Intrinsics.checkNotNullParameter(r3, "eventIntent");
            ChannelAct r0 = this.r;
            if (r0 == null) goto L11;
            com.yy.base.event.kvo.set.b r4 = (com.yy.base.event.kvo.set.b) r3.o();
            if (r4 != null) goto L7;
            return;
        L7:
            if (r4.contains(r0.act_id) == false) goto L9;
            this.n.setVisibility(8);
            this.o.setVisibility(0);
            return;
        L9:
            this.n.setVisibility(0);
            this.o.setVisibility(8);
            return;
        }

        @Override // com.yy.framework.core.ui.recyclerview.a
        public /* bridge */ /* synthetic */ void v(int r1, ChannelAct r2) {
            P(r1, r2);
        }
    }

    public static final class a extends BaseAdapter<ChannelAct> {
        a(AnonymousClass3 r1) {
            super(r1);
        }
    }

    public static final class b extends RecyclerView.q {
        final /* synthetic */ FollowingChannelActPage a;

        b(FollowingChannelActPage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            if (r3 != 0) goto L6;
            FollowingChannelActPage.B(this.a, r2);
            return;
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class d extends com.yy.hiyo.proto.callback.k<GetFollowTabMoreRes> {
        final /* synthetic */ FollowingChannelActPage g;

        d(FollowingChannelActPage r1) {
            this.g = r1;
        }

        public static /* synthetic */ void x(FollowingChannelActPage r0) {
            z(r0);
        }

        private static final void z(FollowingChannelActPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            FollowingChannelActPage.B(r1, FollowingChannelActPage.z(r1));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((GetFollowTabMoreRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            com.yy.base.logger.m.d("FollowingChannelActPage", "refresh error " + r4 + ", " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((GetFollowTabMoreRes) r1, r2, r4);
        }

        public void y(@NotNull GetFollowTabMoreRes r5, long r6, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r8, "msgTip");
            super.w(r5, r6, r8);
            if (q(r6) == false) goto L11;
            ChannelAct r7 = new ChannelAct.Builder().cid("-1").act_id("-1").build();
            Intrinsics.checkNotNullExpressionValue(r7, "Builder().cid(\"-1\").act_id(\"-1\").build()");
            List r9 = kotlin.collections.r.r(new ChannelAct[]{FollowingChannelActPage.A(this.g), r7});
            ArrayList r10 = new ArrayList(r5.channel_act);
            FollowingChannelActPage r11 = this.g;
            ArrayList r0 = new ArrayList();
            Iterator r12 = r10.iterator();
        L6:
            if (r12.hasNext() == false) goto L10;
            Object r1 = r12.next();
            if ((!Intrinsics.c(((ChannelAct) r1).act_id, FollowingChannelActPage.A(r11).act_id)) == false) goto L6;
            r0.add(r1);
            goto L6
        L10:
            r9.addAll(r0);
            FollowingChannelActPage.u(this.g).z(r9);
            final FollowingChannelActPage r13 = this.g;
            com.yy.base.taskexecutor.u.X(new l(r13), 100);
            return;
        L11:
            com.yy.base.logger.m.d("FollowingChannelActPage", "refresh rpc error: " + r6 + ", " + r8, new Object[0]);
        }
    }

    static {
        h = new c(null);
    }

    public FollowingChannelActPage(@Nullable Context r7, @NotNull ChannelAct r8) {
        Intrinsics.checkNotNullParameter(r8, "topItemData");
        super(r7);
        this.a = r8;
        setOrientation(1);
        View.inflate(r7, R.layout.page_following_channel_act, this);
        View r9 = findViewById(R.id.pfcc_title);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.pfcc_title)");
        SimpleTitleBar r10 = (SimpleTitleBar) r9;
        this.c = r10;
        View r1 = findViewById(R.id.pfcc_list);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.pfcc_list)");
        YYRecyclerView r2 = (YYRecyclerView) r1;
        this.b = r2;
        View r3 = findViewById(R.id.pfcc_status);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.pfcc_status)");
        this.d = (CommonStatusLayout) r3;
        View r4 = findViewById(R.id.pfcc_refresh);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.pfcc_refresh)");
        SmartRefreshLayout r5 = (SmartRefreshLayout) r4;
        this.f = r5;
        r10.setLeftTitle(com.yy.base.utils.x0.k(R.string.following_channel_activity));
        r10.C3(R.drawable.icon_nav_back, new com.yy.hiyo.bbs.bussiness.tag.square.b());
        a r6 = new a(AnonymousClass3.INSTANCE);
        this.g = r6;
        r6.y(0, R.layout.page_following_channel_act_item, FollowingChannelActPageItemHolder.class);
        this.g.y(1, R.layout.page_following_channel_act_item_divide, FollowingChannelActPageDivideItemHolder.class);
        r2.setAdapter(this.g);
        BaseAdapter<ChannelAct> r11 = this.g;
        ChannelAct r12 = new ChannelAct.Builder().cid("-1").act_id("-1").build();
        Intrinsics.checkNotNullExpressionValue(r12, "Builder().cid(\"-1\").act_id(\"-1\").build()");
        r11.z(kotlin.collections.r.r(new ChannelAct[]{r8, r12}));
        r5.L(false);
        r5.K(false);
        r2.addOnScrollListener(new b(this));
        F();
    }

    public static final /* synthetic */ ChannelAct A(FollowingChannelActPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ void B(FollowingChannelActPage r0, RecyclerView r1) {
        r0.H(r1);
    }

    private final IntRange C(RecyclerView r6, IntRange r7) {
        int r0 = r7.d();
        int r1 = r7.e();
        int r3 = -1;
        if (r0 > r1) goto L14;
    L4:
        RecyclerView.a0 r4 = r6.findViewHolderForAdapterPosition(r0);
        if (r4 == null) goto L12;
        View r5 = r4.itemView;
        if (r5 == null) goto L12;
        if (E(r5) < 0.6f) goto L12;
    L15:
        int r2 = r7.d();
        int r8 = r7.e();
        if (r2 > r8) goto L27;
    L17:
        RecyclerView.a0 r9 = r6.findViewHolderForAdapterPosition(r8);
        if (r9 == null) goto L25;
        View r10 = r9.itemView;
        if (r10 == null) goto L25;
        if (E(r10) < 0.6f) goto L25;
        r3 = r8;
    L25:
        if (r8 == r2) goto L27;
        r8 = r8 - 1;
    L27:
        com.yy.base.logger.m.l("DiscoverPeopleScrollHelper", "filterInvalidRange startPosition: " + r0 + ", endPosition : " + r3, new Object[0]);
        return new IntRange(r0, r3);
    L12:
        if (r0 == r1) goto L14;
        r0 = r0 + 1;
    L14:
        r0 = -1;
        goto L15
    }

    private final IntRange D(RecyclerView r4) {
        RecyclerView.m r0 = r4.getLayoutManager();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int r1 = ((LinearLayoutManager) r0).findFirstVisibleItemPosition();
        RecyclerView.m r2 = r4.getLayoutManager();
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        return C(r4, new IntRange(r1, ((LinearLayoutManager) r2).findLastVisibleItemPosition()));
    }

    private final float E(View r3) {
        Rect r0 = new Rect();
        r3.getGlobalVisibleRect(r0);
        if (r3.getWidth() > 0) goto L5;
        return 0.0f;
    L5:
        if (r3.getHeight() > 0) goto L7;
        return 0.0f;
    L7:
        return (r0.width() * r0.height()) / (r3.getWidth() * r3.getHeight());
    }

    private final void F() {
        GetFollowTabMoreReq r0 = new GetFollowTabMoreReq.Builder().data_type(Integer.valueOf(FollowTabType.ChannelActType.getValue())).build();
        com.yy.hiyo.proto.r.o().H(r0, new d(this));
    }

    private final void H(RecyclerView r8) {
        IntRange r0 = D(r8);
        com.yy.base.logger.m.l("DiscoverPeopleScrollHelper", "reportCurrentShowingUidList visiblePositions: " + r0, new Object[0]);
        if (r0.isEmpty() == false) goto L5;
        return;
    L5:
        int r1 = r0.d();
        int r2 = r0.e();
        if (r1 > r2) goto L23;
    L7:
        RecyclerView.a0 r3 = r8.findViewHolderForAdapterPosition(r1);
        String r4 = null;
        if ((r3 instanceof FollowingChannelActPageItemHolder) == false) goto L10;
        FollowingChannelActPageItemHolder r5 = (FollowingChannelActPageItemHolder) r3;
    L11:
        if (r5 == null) goto L21;
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "channel_activity_post_show");
        ChannelAct r7 = r5.O();
        if (r7 == null) goto L16;
        String r9 = r7.act_id;
    L17:
        com.yy.yylite.commonbase.hiido.a r10 = r6.p("activity_id", r9);
        ChannelAct r11 = r5.O();
        if (r11 == null) goto L20;
        r4 = r11.cid;
    L20:
        com.yy.yylite.commonbase.hiido.i.O(r10.p("room_id", r4).p("page", "FollowingChannelActWindow"));
        goto L21
    L16:
        r9 = null;
    L21:
        if (r1 == r2) goto L25;
        r1 = r1 + 1;
        goto L7
    L25:
        return;
    L10:
        r5 = null;
        goto L11
    }

    public static /* synthetic */ void r(View r0) {
        s(r0);
    }

    private static final void s(View r1) {
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.CLOSE_FOLLOWING_PENDING_ACTIVITY_PAGE);
    }

    public static final /* synthetic */ BaseAdapter u(FollowingChannelActPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ YYRecyclerView z(FollowingChannelActPage r0) {
        return r0.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
