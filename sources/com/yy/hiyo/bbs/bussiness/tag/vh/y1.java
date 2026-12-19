package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import biz.UserInfo;
import com.huawei.hms.framework.common.ContainerUtils;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.FollowCard;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class y1 extends BaseVH<com.yy.hiyo.bbs.base.bean.q> {

    @NotNull
    public static final a d = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.vh.y1$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1171a extends BaseItemBinder<com.yy.hiyo.bbs.base.bean.q, y1> {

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
            private YYTextView h;

            @Nullable
            private YYTextView i;

            @Nullable
            private YYTextView j;

            @Nullable
            private RoundImageView k;

            @Nullable
            private View l;

            @Nullable
            private RoundImageView m;

            @Nullable
            private View n;

            @Nullable
            private RoundImageView o;

            @Nullable
            private View p;

            @Nullable
            private View q;

            @Nullable
            private View r;

            @Nullable
            private View s;

            @Nullable
            private View t;

            @NotNull
            private final com.yy.base.event.kvo.helper.a u;

            @Nullable
            private FollowCard v;

            C1171a() {
                this.u = new com.yy.base.event.kvo.helper.a(this);
            }

            private static final void A(C1171a r9, View r10) {
                Intrinsics.checkNotNullParameter(r9, "this$0");
                FollowCard r11 = r9.v;
                if (r11 == null) goto L6;
                com.hgrouter.service.b r12 = ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
                Intrinsics.checkNotNullExpressionValue(r12, "getService(IRelationService::class.java)");
                com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) r12;
                Long r13 = r11.user.uid;
                Intrinsics.checkNotNullExpressionValue(r13, "it.user.uid");
                com.yy.hiyo.relation.base.a.C2277a.b(r1, r13.longValue(), EPath.PATH_BBS.getValue(), null, null, 12, null);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_click").p("follow_enter_type", "46").p("follow_uid ", String.valueOf(r11.user.uid)).p("page", "NewDiscoveryFollowPage"));
                return;
            }

            private static final void B(C1171a r4, View r5) {
                Intrinsics.checkNotNullParameter(r4, "this$0");
                FollowCard r6 = r4.v;
                if (r6 != null) goto L5;
                return;
            L5:
                if (r6.follower.size() <= 1) goto L9;
                ProfileReportBean r7 = new ProfileReportBean();
                r7.setUid(r6.follower.get(1).uid);
                r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
                r7.setSource(0);
                com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r7);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r6.follower.get(1).uid)).p("page", "NewDiscoveryFollowPage").p("post_type", "15"));
                return;
            }

            private static final void C(C1171a r3, View r4) {
                Intrinsics.checkNotNullParameter(r3, "this$0");
                FollowCard r5 = r3.v;
                if (r5 == null) goto L11;
                ProfileReportBean r6 = new ProfileReportBean();
                r6.setUid(r5.user.uid);
                r6.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
                r6.setSource(0);
                com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r6);
                com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "followed_post_click").p("num_id", String.valueOf(r5.fans_num)).p("follow_uid", String.valueOf(r5.user.uid));
                List<UserInfo> r8 = r5.follower;
                Intrinsics.checkNotNullExpressionValue(r8, "it.follower");
                ArrayList r0 = new ArrayList(kotlin.collections.r.w(r8, 10));
                Iterator<T> r9 = r8.iterator();
            L6:
                if (r9.hasNext() == false) goto L8;
                r0.add(((UserInfo) r9.next()).uid);
                goto L6
            L8:
                com.yy.yylite.commonbase.hiido.i.O(r7.p("send_post_uid", TextUtils.join(ContainerUtils.FIELD_DELIMITER, r0)).p("page", "NewDiscoveryFollowPage"));
                return;
            }

            private static final void D(C1171a r1, View r2) {
                Intrinsics.checkNotNullParameter(r1, "this$0");
                com.yy.framework.core.v.r().e(com.yy.framework.core.d.OPEN_FOLLOWING_RECENT_FOLLOW_PAGE, r1.v);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "followed_post_more_click"));
            }

            private static final void E(C1171a r8, View r9) {
                Intrinsics.checkNotNullParameter(r8, "this$0");
                FollowCard r10 = r8.v;
                if (r10 == null) goto L6;
                com.hgrouter.service.b r11 = ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
                Intrinsics.checkNotNullExpressionValue(r11, "getService(IRelationService::class.java)");
                com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) r11;
                Long r12 = r10.user.uid;
                Intrinsics.checkNotNullExpressionValue(r12, "it.user.uid");
                com.yy.hiyo.relation.base.a.C2277a.f(r1, r12.longValue(), null, null, 6, null);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "no_follow_click").p("follow_enter_type", "46").p("follow_uid ", String.valueOf(r10.user.uid)).p("page", "NewDiscoveryFollowPage"));
                return;
            }

            private static final void F(C1171a r4, View r5) {
                Intrinsics.checkNotNullParameter(r4, "this$0");
                FollowCard r6 = r4.v;
                if (r6 != null) goto L5;
                return;
            L5:
                if (r6.follower.size() <= 0) goto L9;
                ProfileReportBean r7 = new ProfileReportBean();
                r7.setUid(r6.follower.get(0).uid);
                r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
                r7.setSource(0);
                com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r7);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r6.follower.get(0).uid)).p("page", "NewDiscoveryFollowPage").p("post_type", "15"));
                return;
            }

            private static final void G(C1171a r4, View r5) {
                Intrinsics.checkNotNullParameter(r4, "this$0");
                FollowCard r6 = r4.v;
                if (r6 != null) goto L5;
                return;
            L5:
                if (r6.follower.size() <= 0) goto L9;
                ProfileReportBean r7 = new ProfileReportBean();
                r7.setUid(r6.follower.get(0).uid);
                r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
                r7.setSource(0);
                com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r7);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r6.follower.get(0).uid)).p("page", "NewDiscoveryFollowPage").p("post_type", "15"));
                return;
            }

            private static final void H(C1171a r4, View r5) {
                Intrinsics.checkNotNullParameter(r4, "this$0");
                FollowCard r6 = r4.v;
                if (r6 != null) goto L5;
                return;
            L5:
                if (r6.follower.size() <= 1) goto L9;
                ProfileReportBean r7 = new ProfileReportBean();
                r7.setUid(r6.follower.get(1).uid);
                r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
                r7.setSource(0);
                com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r7);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r6.follower.get(1).uid)).p("page", "NewDiscoveryFollowPage").p("post_type", "15"));
                return;
            }

            public static /* synthetic */ void q(C1171a r0, View r1) {
                G(r0, r1);
            }

            public static /* synthetic */ void r(C1171a r0, View r1) {
                E(r0, r1);
            }

            public static /* synthetic */ void s(C1171a r0, View r1) {
                B(r0, r1);
            }

            public static /* synthetic */ void t(C1171a r0, View r1) {
                D(r0, r1);
            }

            public static /* synthetic */ void u(C1171a r0, View r1) {
                C(r0, r1);
            }

            public static /* synthetic */ void v(C1171a r0, View r1) {
                F(r0, r1);
            }

            public static /* synthetic */ void w(C1171a r0, View r1) {
                A(r0, r1);
            }

            public static /* synthetic */ void x(C1171a r0, View r1) {
                H(r0, r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                y((y1) r1, (com.yy.hiyo.bbs.base.bean.q) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return z(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.bbs.base.bean.q r2) {
                y((y1) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return z(r1, r2);
            }

            @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
            public final void onRelation(@NotNull com.yy.base.event.kvo.b r4) {
                Intrinsics.checkNotNullParameter(r4, "eventIntent");
                Relation r5 = (Relation) r4.o();
                if (r5 != Relation.FOLLOW) goto L5;
            L15:
                View r6 = this.r;
                if (r6 == null) goto L19;
                r6.setVisibility(8);
            L19:
                View r7 = this.s;
                if (r7 == null) goto L26;
                r7.setVisibility(0);
                return;
            L26:
                return;
            L5:
                if (r5 == Relation.FRIEND) goto L15;
                View r8 = this.r;
                if (r8 == null) goto L11;
                r8.setVisibility(0);
            L11:
                View r9 = this.s;
                if (r9 == null) goto L25;
                r9.setVisibility(8);
                return;
            }

            protected void y(@NotNull y1 r13, @NotNull com.yy.hiyo.bbs.base.bean.q r14) {
                Intrinsics.checkNotNullParameter(r13, "holder");
                Intrinsics.checkNotNullParameter(r14, "item");
                super.l(r13, r14);
                FollowCard r15 = r14.a();
                this.v = r15;
                String r1 = "";
                if (r15.follower.isEmpty() == false) goto L32;
                com.yy.base.logger.m.d("FollowCardVH", "no follower", new Object[0]);
                RoundImageView r16 = this.k;
                if (r16 == null) goto L8;
                r16.setVisibility(8);
            L8:
                View r17 = this.l;
                if (r17 == null) goto L12;
                r17.setVisibility(8);
            L12:
                RoundImageView r18 = this.m;
                if (r18 == null) goto L16;
                r18.setVisibility(8);
            L16:
                View r19 = this.n;
                if (r19 == null) goto L20;
                r19.setVisibility(8);
            L20:
                YYTextView r110 = this.b;
                if (r110 == null) goto L24;
                r110.setText("");
            L24:
                YYTextView r111 = this.c;
                if (r111 == null) goto L28;
                r111.setText("");
            L28:
                YYTextView r112 = this.g;
                if (r112 == null) goto L72;
            L31:
                r112.setText(r1);
            L72:
                YYTextView r113 = this.f;
                if (r113 == null) goto L76;
                r113.setText(com.yy.hiyo.bbs.base.f.a.b(r15.user.last_login_time));
            L76:
                com.yy.base.imageloader.g.R(this.o, CommonExtensionsKt.C(r15.user.avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
                YYTextView r114 = this.d;
                if (r114 == null) goto L81;
                r114.setText(r15.user.nick);
            L81:
                if (((int) r15.user.sex.longValue()) != 1) goto L85;
                View r115 = this.p;
                if (r115 == null) goto L89;
                int r0 = R.drawable.icon_bbs_male;
            L88:
                r115.setBackgroundResource(r0);
            L89:
                YYTextView r116 = this.h;
                if (r116 == null) goto L93;
                r116.setText(String.valueOf(com.yy.base.utils.m.e(r15.user.birthday)));
            L93:
                YYTextView r117 = this.i;
                if (r117 == null) goto L97;
                r117.setText(com.yy.appbase.util.i0.a.a(r15.user.birthday));
            L97:
                Long r118 = r15.total;
                Intrinsics.checkNotNullExpressionValue(r118, "data.total");
                if (r118.longValue() <= 1) goto L111;
                View r119 = this.q;
                if (r119 == null) goto L103;
                r119.setVisibility(8);
            L103:
                View r120 = this.t;
                if (r120 == null) goto L107;
                r120.setVisibility(0);
            L107:
                YYTextView r121 = this.j;
                if (r121 == null) goto L119;
                r121.setText(com.yy.base.utils.x0.l(R.string.text_following_follow_card_view_all, new Object[]{String.valueOf(r15.total)}));
            L119:
                com.yy.base.event.kvo.helper.a r122 = this.u;
                com.yy.hiyo.relation.base.a r2 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
                Long r123 = r15.user.uid;
                Intrinsics.checkNotNullExpressionValue(r123, "data.user.uid");
                r122.d(r2.zE(r123.longValue()));
                return;
            L111:
                View r124 = this.q;
                if (r124 == null) goto L115;
                r124.setVisibility(0);
            L115:
                View r125 = this.t;
                if (r125 == null) goto L119;
                r125.setVisibility(8);
                goto L119
            L85:
                r115 = this.p;
                if (r115 == null) goto L89;
                r0 = R.drawable.icon_bbs_female;
                goto L88
            L32:
                RoundImageView r126 = this.k;
                if (r126 == null) goto L36;
                r126.setVisibility(0);
            L36:
                View r127 = this.l;
                if (r127 == null) goto L40;
                r127.setVisibility(0);
            L40:
                com.yy.base.imageloader.g.R(this.k, CommonExtensionsKt.C(r15.follower.get(0).avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
                YYTextView r128 = this.b;
                if (r128 == null) goto L44;
                r128.setText(r15.follower.get(0).nick);
            L44:
                YYTextView r129 = this.g;
                if (r129 == null) goto L49;
                r129.setText(com.yy.base.utils.x0.l(R.string.other_also_follow_text, new Object[]{String.valueOf(r15.follower.size())}));
            L49:
                if (r15.follower.size() <= 1) goto L62;
                RoundImageView r130 = this.m;
                if (r130 == null) goto L54;
                r130.setVisibility(0);
            L54:
                View r131 = this.n;
                if (r131 == null) goto L58;
                r131.setVisibility(0);
            L58:
                com.yy.base.imageloader.g.R(this.m, CommonExtensionsKt.C(r15.follower.get(1).avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
                r112 = this.c;
                if (r112 == null) goto L72;
                r1 = 12289 + r15.follower.get(1).nick;
                goto L31
            L62:
                RoundImageView r132 = this.m;
                if (r132 == null) goto L66;
                r132.setVisibility(8);
            L66:
                View r133 = this.n;
                if (r133 == null) goto L70;
                r133.setVisibility(8);
            L70:
                r112 = this.c;
                if (r112 != null) goto L31;
                goto L31
            }

            @NotNull
            protected y1 z(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_follow_card, r4, false);
                this.b = (YYTextView) r5.findViewById(R.id.lfc_title_name_one);
                this.c = (YYTextView) r5.findViewById(R.id.lfc_title_name_two);
                this.d = (YYTextView) r5.findViewById(R.id.lfc_name);
                this.f = (YYTextView) r5.findViewById(R.id.lfc_time);
                this.g = (YYTextView) r5.findViewById(R.id.lfc_other_text);
                this.h = (YYTextView) r5.findViewById(R.id.lfc_age);
                this.i = (YYTextView) r5.findViewById(R.id.lfc_zodiac);
                this.k = (RoundImageView) r5.findViewById(R.id.lfc_logo_one);
                this.l = r5.findViewById(R.id.lfc_logo_one_border);
                this.m = (RoundImageView) r5.findViewById(R.id.lfc_logo_another);
                this.n = r5.findViewById(R.id.lfc_logo_another_border);
                this.o = (RoundImageView) r5.findViewById(R.id.lfc_logo_two);
                this.p = r5.findViewById(R.id.lfc_sex);
                this.q = r5.findViewById(R.id.lfc_blank_layout);
                this.r = r5.findViewById(R.id.lfc_follow);
                this.s = r5.findViewById(R.id.lfc_followed);
                this.t = r5.findViewById(R.id.lfc_bottom_all_layout);
                this.j = (YYTextView) r5.findViewById(R.id.lfc_bottom_text);
                View r6 = this.r;
                if (r6 == null) goto L5;
                r6.setOnClickListener(new q1(this));
            L5:
                View r7 = this.s;
                if (r7 == null) goto L8;
                r7.setOnClickListener(new r1(this));
            L8:
                RoundImageView r8 = this.k;
                if (r8 == null) goto L11;
                r8.setOnClickListener(new s1(this));
            L11:
                YYTextView r9 = this.b;
                if (r9 == null) goto L14;
                r9.setOnClickListener(new t1(this));
            L14:
                RoundImageView r10 = this.m;
                if (r10 == null) goto L17;
                r10.setOnClickListener(new u1(this));
            L17:
                YYTextView r11 = this.c;
                if (r11 == null) goto L20;
                r11.setOnClickListener(new v1(this));
            L20:
                r5.setOnClickListener(new w1(this));
                View r12 = this.t;
                if (r12 == null) goto L23;
                r12.setOnClickListener(new x1(this));
            L23:
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new y1(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.base.bean.q, y1> a() {
            return new C1171a();
        }
    }

    static {
        d = new a(null);
    }

    public y1(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
    }
}
