package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.bbs.base.bean.discoverpeople.DiscoverPeopleModuleData;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.RoundImageView;
import java.util.Date;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.ChannelAct;
import net.ihago.channel.srv.callact.BookReq;
import net.ihago.channel.srv.callact.BookRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a1 extends BaseVH<com.yy.hiyo.bbs.base.bean.i> {

    @NotNull
    public static final a d = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.a1$a$a, reason: collision with other inner class name */
        public static final class C1146a extends BaseItemBinder<com.yy.hiyo.bbs.base.bean.i, a1> {

            @Nullable
            private YYTextView b;

            @Nullable
            private YYTextView c;

            @Nullable
            private YYTextView d;

            @Nullable
            private YYTextView f;

            @Nullable
            private YYTextView g;

            @Nullable
            private RoundImageView h;

            @Nullable
            private RoundImageView i;

            @Nullable
            private RoundImageView j;

            @Nullable
            private RoundImageView k;

            @Nullable
            private RoundImageView l;

            @Nullable
            private RoundImageView m;

            @Nullable
            private RoundImageView n;

            @Nullable
            private View o;

            @Nullable
            private View p;

            @Nullable
            private View q;

            @Nullable
            private YYTextView r;

            @Nullable
            private View s;

            @Nullable
            private ChannelAct t;

            @NotNull
            private final com.yy.base.event.kvo.helper.a u;

            /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.a1$a$a$a, reason: collision with other inner class name */
            public static final class C1147a extends com.yy.hiyo.proto.callback.d<BookRes> {
                final /* synthetic */ String d;

                C1147a(String r1) {
                    this.d = r1;
                }

                public static /* synthetic */ void m(String r0) {
                    o(r0);
                }

                private static final void o(String r1) {
                    Intrinsics.checkNotNullParameter(r1, "$aid");
                    ((com.yy.hiyo.bbs.base.service.f) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.f.class)).Jm(r1);
                }

                @Override // com.yy.hiyo.proto.callback.b
                public boolean f(boolean r1, @Nullable String r2, int r3) {
                    return false;
                }

                @Override // com.yy.hiyo.proto.callback.b
                public boolean g(boolean r1) {
                    return false;
                }

                @Override // com.yy.hiyo.proto.callback.d
                public long j() {
                    return Long.MIN_VALUE;
                }

                @Override // com.yy.hiyo.proto.callback.d
                public /* bridge */ /* synthetic */ void l(BookRes r1, long r2, String r4) {
                    n(r1, r2, r4);
                }

                public void n(@NotNull BookRes r2, long r3, @Nullable String r5) {
                    Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
                    super.l(r2, r3, r5);
                    if (com.yy.hiyo.proto.r.u(r3) == false) goto L6;
                    final String r4 = this.d;
                    com.yy.base.taskexecutor.u.W(new z0(r4));
                    return;
                }
            }

            C1146a() {
                this.u = new com.yy.base.event.kvo.helper.a(this);
            }

            private static final void D(C1146a r5, View r6) {
                Intrinsics.checkNotNullParameter(r5, "this$0");
                ChannelAct r7 = r5.t;
                if (r7 == null) goto L6;
                String r0 = r7.act_id;
                Intrinsics.checkNotNullExpressionValue(r0, "it.act_id");
                r5.A(r0);
                Message r8 = Message.obtain();
                r8.what = com.yy.appbase.a.d.V0;
                String r2 = r7.act_id;
                Intrinsics.checkNotNullExpressionValue(r2, "it.act_id");
                r8.obj = new com.yy.hiyo.channel.base.service.channelpartyactivity.a(r2, 0, 2, null);
                com.yy.framework.core.v.r().v(r8);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "channel_activity_post_join").p("room_id", r7.cid).p("activity_id", r7.act_id).p("page", "NewDiscoveryFollowPage"));
                return;
            }

            private static final void E(C1146a r2, View r3) {
                Intrinsics.checkNotNullParameter(r2, "this$0");
                ChannelAct r4 = r2.t;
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

            private static final void F(C1146a r2, View r3) {
                Intrinsics.checkNotNullParameter(r2, "this$0");
                ChannelAct r4 = r2.t;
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

            private static final void G(C1146a r2, View r3) {
                Intrinsics.checkNotNullParameter(r2, "this$0");
                ChannelAct r4 = r2.t;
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

            private static final void H(C1146a r2, View r3) {
                Intrinsics.checkNotNullParameter(r2, "this$0");
                ChannelAct r4 = r2.t;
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

            private static final void I(C1146a r1, View r2) {
                Intrinsics.checkNotNullParameter(r1, "this$0");
                com.yy.framework.core.v.r().e(com.yy.framework.core.d.OPEN_FOLLOWING_PENDING_ACTIVITY_PAGE, r1.t);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "channel_activity_post_more_click"));
            }

            private static final void J(C1146a r4, View r5) {
                Intrinsics.checkNotNullParameter(r4, "this$0");
                EntryInfo r6 = new EntryInfo(FirstEntType.FRIENDS, "4", "1");
                Message r0 = Message.obtain();
                r0.what = com.yy.appbase.a.d.f;
                ChannelAct r1 = r4.t;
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
                ChannelAct r9 = r4.t;
                if (r9 == null) goto L9;
                r2 = r9.cid;
            L9:
                com.yy.yylite.commonbase.hiido.i.O(r8.p("room_id", r2).p("page", "NewDiscoveryFollowPage"));
                return;
            L5:
                r3 = null;
                goto L6
            }

            private static final void K(C1146a r4, View r5) {
                Intrinsics.checkNotNullParameter(r4, "this$0");
                EntryInfo r6 = new EntryInfo(FirstEntType.FRIENDS, "4", "1");
                Message r0 = Message.obtain();
                r0.what = com.yy.appbase.a.d.f;
                ChannelAct r1 = r4.t;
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
                ChannelAct r9 = r4.t;
                if (r9 == null) goto L9;
                r2 = r9.cid;
            L9:
                com.yy.yylite.commonbase.hiido.i.O(r8.p("room_id", r2).p("page", "NewDiscoveryFollowPage"));
                return;
            L5:
                r3 = null;
                goto L6
            }

            private static final void L(C1146a r5, View r6) {
                Intrinsics.checkNotNullParameter(r5, "this$0");
                ChannelAct r7 = r5.t;
                if (r7 == null) goto L13;
                Message r0 = Message.obtain();
                r0.what = com.yy.appbase.a.d.V0;
                String r8 = r7.act_id;
                Intrinsics.checkNotNullExpressionValue(r8, "it.act_id");
                String r4 = null;
                r0.obj = new com.yy.hiyo.channel.base.service.channelpartyactivity.a(r8, 0, 2, null);
                com.yy.framework.core.v.r().v(r0);
                com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "channel_activity_post_click");
                ChannelAct r1 = r5.t;
                if (r1 == null) goto L7;
                String r2 = r1.act_id;
            L8:
                com.yy.yylite.commonbase.hiido.a r10 = r9.p("activity_id", r2);
                ChannelAct r11 = r5.t;
                if (r11 == null) goto L11;
                r4 = r11.cid;
            L11:
                com.yy.yylite.commonbase.hiido.i.O(r10.p("room_id", r4).p("page", "NewDiscoveryFollowPage"));
                return;
            L7:
                r2 = null;
                goto L8
            }

            private static final void M(C1146a r2, View r3) {
                Intrinsics.checkNotNullParameter(r2, "this$0");
                ChannelAct r4 = r2.t;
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

            public static /* synthetic */ void q(C1146a r0, View r1) {
                I(r0, r1);
            }

            public static /* synthetic */ void r(C1146a r0, View r1) {
                D(r0, r1);
            }

            public static /* synthetic */ void s(C1146a r0, View r1) {
                F(r0, r1);
            }

            public static /* synthetic */ void t(C1146a r0, View r1) {
                K(r0, r1);
            }

            public static /* synthetic */ void u(C1146a r0, View r1) {
                G(r0, r1);
            }

            public static /* synthetic */ void v(C1146a r0, View r1) {
                E(r0, r1);
            }

            public static /* synthetic */ void w(C1146a r0, View r1) {
                J(r0, r1);
            }

            public static /* synthetic */ void x(C1146a r0, View r1) {
                L(r0, r1);
            }

            public static /* synthetic */ void y(C1146a r0, View r1) {
                H(r0, r1);
            }

            public static /* synthetic */ void z(C1146a r0, View r1) {
                M(r0, r1);
            }

            public final void A(@NotNull String r4) {
                Intrinsics.checkNotNullParameter(r4, "aid");
                BookReq.Builder r0 = new BookReq.Builder();
                r0.act_id = r4;
                com.yy.hiyo.proto.r.o().M(r0.build(), new C1147a(r4));
            }

            protected void B(@NotNull a1 r14, @NotNull com.yy.hiyo.bbs.base.bean.i r15) {
                Intrinsics.checkNotNullParameter(r14, "holder");
                Intrinsics.checkNotNullParameter(r15, "item");
                super.l(r14, r15);
                ChannelAct r16 = r15.a();
                this.t = r16;
                YYTextView r17 = this.b;
                if (r17 == null) goto L6;
                r17.setText(r16.cinfo.name);
            L6:
                com.yy.base.imageloader.g.R(this.h, CommonExtensionsKt.C(r16.cinfo.avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
                YYTextView r18 = this.d;
                if (r18 == null) goto L10;
                r18.setText(com.yy.hiyo.bbs.base.f.a.b(r16.create_at));
            L10:
                YYTextView r19 = this.c;
                if (r19 == null) goto L14;
                r19.setText(r16.name);
            L14:
                YYTextView r110 = this.f;
                if (r110 == null) goto L18;
                r110.setText(com.yy.base.utils.x0.l(R.string.channel_act_joined_count, new Object[]{String.valueOf(r16.book_total)}));
            L18:
                com.yy.base.imageloader.g.R(this.i, CommonExtensionsKt.C(r16.cover, 80, 0, false, 6, null), R.drawable.icon_following_default_channel_act);
                YYTextView r111 = this.r;
                if (r111 == null) goto L22;
                StringBuilder r4 = new StringBuilder();
                com.yy.base.utils.d r5 = com.yy.base.utils.d.a;
                long r9 = 1000;
                r4.append(r5.b(new Date(r16.start.longValue() * r9), "yyyyMMdd HHmmss"));
                r4.append(" - ");
                r4.append(r5.b(new Date(r16.end.longValue() * r9), "yyyyMMdd HHmmss"));
                r111.setText(r4.toString());
            L22:
                long r6 = System.currentTimeMillis() / ((long) 1000);
                View r112 = this.s;
                if (r112 == null) goto L33;
                Long r7 = r16.end;
                Intrinsics.checkNotNullExpressionValue(r7, "data.end");
                if (r6 >= r7.longValue()) goto L30;
                Long r8 = r16.start;
                Intrinsics.checkNotNullExpressionValue(r8, "data.start");
                if (r6 <= r8.longValue()) goto L30;
                int r10 = 0;
            L31:
                r112.setVisibility(r10);
            L30:
                r10 = 8;
            L33:
                if (r16.users.size() < 5) goto L39;
                RoundImageView r113 = this.n;
                if (r113 == null) goto L38;
                r113.setVisibility(0);
            L38:
                com.yy.base.imageloader.g.R(this.n, CommonExtensionsKt.C(r16.users.get(4).avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
            L44:
                if (r16.users.size() < 4) goto L50;
                RoundImageView r114 = this.m;
                if (r114 == null) goto L49;
                r114.setVisibility(0);
            L49:
                com.yy.base.imageloader.g.R(this.m, CommonExtensionsKt.C(r16.users.get(3).avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
            L55:
                if (r16.users.size() < 3) goto L61;
                RoundImageView r115 = this.l;
                if (r115 == null) goto L60;
                r115.setVisibility(0);
            L60:
                com.yy.base.imageloader.g.R(this.l, CommonExtensionsKt.C(r16.users.get(2).avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
            L66:
                if (r16.users.size() < 2) goto L72;
                RoundImageView r116 = this.k;
                if (r116 == null) goto L71;
                r116.setVisibility(0);
            L71:
                com.yy.base.imageloader.g.R(this.k, CommonExtensionsKt.C(r16.users.get(1).avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
            L77:
                if (r16.users.size() < 1) goto L83;
                RoundImageView r117 = this.j;
                if (r117 == null) goto L82;
                r117.setVisibility(0);
            L82:
                com.yy.base.imageloader.g.R(this.j, CommonExtensionsKt.C(r16.users.get(0).avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
            L87:
                Long r118 = r16.total;
                Intrinsics.checkNotNullExpressionValue(r118, "data.total");
                long r119 = r118.longValue();
                View r120 = this.q;
                if (r119 <= 1) goto L96;
                if (r120 == null) goto L92;
                r120.setVisibility(0);
            L92:
                YYTextView r121 = this.g;
                if (r121 == null) goto L99;
                r121.setText(com.yy.base.utils.x0.k(R.string.text_follow_card_view_all));
            L99:
                this.u.d(((com.yy.hiyo.bbs.base.service.f) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.f.class)).M());
                return;
            L96:
                if (r120 == null) goto L99;
                r120.setVisibility(8);
                goto L99
            L83:
                RoundImageView r122 = this.j;
                if (r122 == null) goto L87;
                r122.setVisibility(8);
                goto L87
            L72:
                RoundImageView r123 = this.k;
                if (r123 == null) goto L77;
                r123.setVisibility(8);
                goto L77
            L61:
                RoundImageView r124 = this.l;
                if (r124 == null) goto L66;
                r124.setVisibility(8);
                goto L66
            L50:
                RoundImageView r125 = this.m;
                if (r125 == null) goto L55;
                r125.setVisibility(8);
                goto L55
            L39:
                RoundImageView r126 = this.n;
                if (r126 == null) goto L44;
                r126.setVisibility(8);
                goto L44
            }

            @NotNull
            protected a1 C(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_channel_act, r4, false);
                this.b = (YYTextView) r5.findViewById(R.id.lac_title_name);
                this.c = (YYTextView) r5.findViewById(R.id.lac_name);
                this.d = (YYTextView) r5.findViewById(R.id.lac_time);
                this.f = (YYTextView) r5.findViewById(R.id.lac_joined_count);
                this.g = (YYTextView) r5.findViewById(R.id.lac_bottom_text);
                this.h = (RoundImageView) r5.findViewById(R.id.lac_logo_one);
                this.i = (RoundImageView) r5.findViewById(R.id.lac_logo_two);
                this.o = r5.findViewById(R.id.lac_join);
                this.p = r5.findViewById(R.id.lac_joined);
                this.q = r5.findViewById(R.id.lac_bottom_all_layout);
                this.r = (YYTextView) r5.findViewById(R.id.lac_time_two);
                this.j = (RoundImageView) r5.findViewById(R.id.lac_small_logo_one);
                this.k = (RoundImageView) r5.findViewById(R.id.lac_small_logo_two);
                this.l = (RoundImageView) r5.findViewById(R.id.lac_small_logo_three);
                this.m = (RoundImageView) r5.findViewById(R.id.lac_small_logo_four);
                this.n = (RoundImageView) r5.findViewById(R.id.lac_small_logo_five);
                this.s = r5.findViewById(R.id.lac_open_flag);
                View r6 = this.o;
                if (r6 == null) goto L5;
                r6.setOnClickListener(new p0(this));
            L5:
                RoundImageView r7 = this.h;
                if (r7 == null) goto L8;
                r7.setOnClickListener(new q0(this));
            L8:
                YYTextView r8 = this.b;
                if (r8 == null) goto L11;
                r8.setOnClickListener(new r0(this));
            L11:
                r5.setOnClickListener(new s0(this));
                RoundImageView r9 = this.j;
                if (r9 == null) goto L14;
                r9.setOnClickListener(new t0(this));
            L14:
                RoundImageView r10 = this.k;
                if (r10 == null) goto L17;
                r10.setOnClickListener(new u0(this));
            L17:
                RoundImageView r11 = this.l;
                if (r11 == null) goto L20;
                r11.setOnClickListener(new v0(this));
            L20:
                RoundImageView r12 = this.m;
                if (r12 == null) goto L23;
                r12.setOnClickListener(new w0(this));
            L23:
                RoundImageView r13 = this.n;
                if (r13 == null) goto L26;
                r13.setOnClickListener(new x0(this));
            L26:
                View r14 = this.q;
                if (r14 == null) goto L29;
                r14.setOnClickListener(new y0(this));
            L29:
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new a1(r5);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                B((a1) r1, (com.yy.hiyo.bbs.base.bean.i) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return C(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.bbs.base.bean.i r2) {
                B((a1) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return C(r1, r2);
            }

            @KvoMethodAnnotation(name = "joinedActivities", sourceClass = DiscoverPeopleModuleData.class)
            public final void onJoinedActivities(@NotNull com.yy.base.event.kvo.b r3) {
                Intrinsics.checkNotNullParameter(r3, "eventIntent");
                ChannelAct r0 = this.t;
                if (r0 == null) goto L25;
                com.yy.base.event.kvo.set.b r4 = (com.yy.base.event.kvo.set.b) r3.o();
                if (r4 != null) goto L7;
                return;
            L7:
                if (r4.contains(r0.act_id) == false) goto L16;
                View r5 = this.o;
                if (r5 == null) goto L12;
                r5.setVisibility(8);
            L12:
                View r6 = this.p;
                if (r6 == null) goto L28;
                r6.setVisibility(0);
                return;
            L28:
                return;
            L16:
                View r7 = this.o;
                if (r7 == null) goto L20;
                r7.setVisibility(0);
            L20:
                View r8 = this.p;
                if (r8 == null) goto L29;
                r8.setVisibility(8);
                return;
            L29:
                return;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.base.bean.i, a1> a() {
            return new C1146a();
        }
    }

    static {
        d = new a(null);
    }

    public a1(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((com.yy.hiyo.bbs.base.bean.i) r1);
    }

    public void w(@NotNull com.yy.hiyo.bbs.base.bean.i r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
    }
}
