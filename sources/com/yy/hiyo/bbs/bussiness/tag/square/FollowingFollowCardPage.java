package com.yy.hiyo.bbs.bussiness.tag.square;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import biz.UserInfo;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.recyclerview.BaseAdapter;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import net.ihago.bbs.srv.mgr.FollowCard;
import net.ihago.bbs.srv.mgr.FollowTabType;
import net.ihago.bbs.srv.mgr.GetFollowTabMoreReq;
import net.ihago.bbs.srv.mgr.GetFollowTabMoreRes;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FollowingFollowCardPage extends YYLinearLayout {

    @NotNull
    public static final c h = null;

    @NotNull
    private final FollowCard a;

    @NotNull
    private final YYRecyclerView b;

    @NotNull
    private final SimpleTitleBar c;

    @NotNull
    private final CommonStatusLayout d;

    @NotNull
    private final SmartRefreshLayout f;

    @NotNull
    private final BaseAdapter<FollowCard> g;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.square.FollowingFollowCardPage$3, reason: invalid class name */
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

    public static final class FollowingFollowCardDividePageItemHolder extends com.yy.framework.core.ui.recyclerview.a<FollowCard> {
        public FollowingFollowCardDividePageItemHolder(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
        }

        @Override // com.yy.framework.core.ui.recyclerview.a
        public /* bridge */ /* synthetic */ void v(int r1, FollowCard r2) {
            w(r1, r2);
        }

        public void w(int r1, @NotNull FollowCard r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }
    }

    @SourceDebugExtension
    public static final class FollowingFollowCardPageItemHolder extends com.yy.framework.core.ui.recyclerview.a<FollowCard> {

        @NotNull
        private final YYTextView b;

        @NotNull
        private final YYTextView c;

        @NotNull
        private final YYTextView d;

        @NotNull
        private final YYTextView f;

        @NotNull
        private final YYTextView g;

        @NotNull
        private final YYTextView h;

        @NotNull
        private final YYTextView i;

        @NotNull
        private final RoundImageView j;

        @NotNull
        private final View k;

        @NotNull
        private final RoundImageView l;

        @NotNull
        private final View m;

        @NotNull
        private final RoundImageView n;

        @NotNull
        private final View o;

        @NotNull
        private final View p;

        @NotNull
        private final View q;

        @Nullable
        private FollowCard r;

        @NotNull
        private final com.yy.base.event.kvo.helper.a s;

        public FollowingFollowCardPageItemHolder(@NotNull View r8) {
            Intrinsics.checkNotNullParameter(r8, "itemView");
            super(r8);
            View r0 = r8.findViewById(R.id.pffci_title_name_one);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.pffci_title_name_one)");
            YYTextView r1 = (YYTextView) r0;
            this.b = r1;
            View r2 = r8.findViewById(R.id.pffci_title_name_two);
            Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.pffci_title_name_two)");
            YYTextView r3 = (YYTextView) r2;
            this.c = r3;
            View r4 = r8.findViewById(R.id.pffci_name);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.pffci_name)");
            this.d = (YYTextView) r4;
            View r5 = r8.findViewById(R.id.pffci_time);
            Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.pffci_time)");
            this.f = (YYTextView) r5;
            View r6 = r8.findViewById(R.id.pffci_other_text);
            Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.pffci_other_text)");
            this.g = (YYTextView) r6;
            View r7 = r8.findViewById(R.id.pffci_age);
            Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.pffci_age)");
            this.h = (YYTextView) r7;
            View r9 = r8.findViewById(R.id.pffci_zodiac);
            Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.pffci_zodiac)");
            this.i = (YYTextView) r9;
            View r10 = r8.findViewById(R.id.pffci_logo_one);
            Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.pffci_logo_one)");
            RoundImageView r11 = (RoundImageView) r10;
            this.j = r11;
            View r12 = r8.findViewById(R.id.pffci_logo_one_border);
            Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.pffci_logo_one_border)");
            this.k = r12;
            View r13 = r8.findViewById(R.id.pffci_logo_another);
            Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.pffci_logo_another)");
            RoundImageView r14 = (RoundImageView) r13;
            this.l = r14;
            View r15 = r8.findViewById(R.id.pffci_logo_another_border);
            Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.…ffci_logo_another_border)");
            this.m = r15;
            View r16 = r8.findViewById(R.id.pffci_logo_two);
            Intrinsics.checkNotNullExpressionValue(r16, "itemView.findViewById(R.id.pffci_logo_two)");
            this.n = (RoundImageView) r16;
            View r17 = r8.findViewById(R.id.pffci_sex);
            Intrinsics.checkNotNullExpressionValue(r17, "itemView.findViewById(R.id.pffci_sex)");
            this.o = r17;
            View r18 = r8.findViewById(R.id.pffci_follow);
            Intrinsics.checkNotNullExpressionValue(r18, "itemView.findViewById(R.id.pffci_follow)");
            this.p = r18;
            View r19 = r8.findViewById(R.id.pffci_followed);
            Intrinsics.checkNotNullExpressionValue(r19, "itemView.findViewById(R.id.pffci_followed)");
            this.q = r19;
            this.s = new com.yy.base.event.kvo.helper.a(this);
            r11.setOnClickListener(new v(this));
            r1.setOnClickListener(new w(this));
            r14.setOnClickListener(new x(this));
            r3.setOnClickListener(new y(this));
            r8.setOnClickListener(new z(this));
            r18.setOnClickListener(new a0(this));
            r19.setOnClickListener(new b0(this));
        }

        public static /* synthetic */ void A(FollowingFollowCardPageItemHolder r0, View r1) {
            D(r0, r1);
        }

        public static /* synthetic */ void B(FollowingFollowCardPageItemHolder r0, View r1) {
            F(r0, r1);
        }

        public static /* synthetic */ void C(FollowingFollowCardPageItemHolder r0, View r1) {
            H(r0, r1);
        }

        private static final void D(FollowingFollowCardPageItemHolder r4, View r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            FollowCard r6 = r4.r;
            if (r6 != null) goto L5;
            return;
        L5:
            if (r6.follower.size() <= 0) goto L9;
            ProfileReportBean r7 = new ProfileReportBean();
            r7.setUid(r6.follower.get(0).uid);
            r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
            r7.setSource(0);
            com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r7);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r6.follower.get(0).uid)).p("page", "FollowingFollowCardWindow").p("post_type", "15"));
            return;
        }

        private static final void E(FollowingFollowCardPageItemHolder r3, View r4) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            FollowCard r5 = r3.r;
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
            com.yy.yylite.commonbase.hiido.i.O(r7.p("send_post_uid", TextUtils.join(ContainerUtils.FIELD_DELIMITER, r0)).p("page", "FollowingFollowCardWindow"));
            return;
        }

        private static final void F(FollowingFollowCardPageItemHolder r9, View r10) {
            Intrinsics.checkNotNullParameter(r9, "this$0");
            FollowCard r11 = r9.r;
            if (r11 == null) goto L6;
            com.hgrouter.service.b r12 = ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
            Intrinsics.checkNotNullExpressionValue(r12, "getService(IRelationService::class.java)");
            com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) r12;
            Long r13 = r11.user.uid;
            Intrinsics.checkNotNullExpressionValue(r13, "it.user.uid");
            com.yy.hiyo.relation.base.a.C2277a.b(r1, r13.longValue(), EPath.PATH_BBS.getValue(), null, null, 12, null);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_click").p("follow_enter_type", "46").p("follow_uid ", String.valueOf(r11.user.uid)).p("page", "FollowingFollowCardWindow"));
            return;
        }

        private static final void G(FollowingFollowCardPageItemHolder r8, View r9) {
            Intrinsics.checkNotNullParameter(r8, "this$0");
            FollowCard r10 = r8.r;
            if (r10 == null) goto L6;
            com.hgrouter.service.b r11 = ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
            Intrinsics.checkNotNullExpressionValue(r11, "getService(IRelationService::class.java)");
            com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) r11;
            Long r12 = r10.user.uid;
            Intrinsics.checkNotNullExpressionValue(r12, "it.user.uid");
            com.yy.hiyo.relation.base.a.C2277a.f(r1, r12.longValue(), null, null, 6, null);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "no_follow_click").p("follow_enter_type", "46").p("follow_uid ", String.valueOf(r10.user.uid)).p("page", "FollowingFollowCardWindow"));
            return;
        }

        private static final void H(FollowingFollowCardPageItemHolder r4, View r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            FollowCard r6 = r4.r;
            if (r6 != null) goto L5;
            return;
        L5:
            if (r6.follower.size() <= 0) goto L9;
            ProfileReportBean r7 = new ProfileReportBean();
            r7.setUid(r6.follower.get(0).uid);
            r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
            r7.setSource(0);
            com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r7);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r6.follower.get(0).uid)).p("page", "FollowingFollowCardWindow").p("post_type", "15"));
            return;
        }

        private static final void I(FollowingFollowCardPageItemHolder r4, View r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            FollowCard r6 = r4.r;
            if (r6 != null) goto L5;
            return;
        L5:
            if (r6.follower.size() <= 1) goto L9;
            ProfileReportBean r7 = new ProfileReportBean();
            r7.setUid(r6.follower.get(1).uid);
            r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
            r7.setSource(0);
            com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r7);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r6.follower.get(1).uid)).p("page", "FollowingFollowCardWindow").p("post_type", "15"));
            return;
        }

        private static final void J(FollowingFollowCardPageItemHolder r4, View r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            FollowCard r6 = r4.r;
            if (r6 != null) goto L5;
            return;
        L5:
            if (r6.follower.size() <= 1) goto L9;
            ProfileReportBean r7 = new ProfileReportBean();
            r7.setUid(r6.follower.get(1).uid);
            r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
            r7.setSource(0);
            com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r7);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r6.follower.get(1).uid)).p("page", "FollowingFollowCardWindow").p("post_type", "15"));
            return;
        }

        public static /* synthetic */ void w(FollowingFollowCardPageItemHolder r0, View r1) {
            J(r0, r1);
        }

        public static /* synthetic */ void x(FollowingFollowCardPageItemHolder r0, View r1) {
            G(r0, r1);
        }

        public static /* synthetic */ void y(FollowingFollowCardPageItemHolder r0, View r1) {
            I(r0, r1);
        }

        public static /* synthetic */ void z(FollowingFollowCardPageItemHolder r0, View r1) {
            E(r0, r1);
        }

        @Nullable
        public final FollowCard K() {
            return this.r;
        }

        public void L(int r13, @NotNull FollowCard r14) {
            Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.DATA);
            this.r = r14;
            String r1 = "";
            if (r14.follower.isEmpty() == false) goto L6;
            com.yy.base.logger.m.d("FollowingFollowCardPageItemHolder", "no follower", new Object[0]);
            this.j.setVisibility(8);
            this.k.setVisibility(8);
            this.l.setVisibility(8);
            this.m.setVisibility(8);
            this.b.setText("");
            this.c.setText("");
            YYTextView r15 = this.g;
        L5:
            r15.setText(r1);
            this.f.setText(com.yy.hiyo.bbs.base.f.a.b(r14.user.last_login_time));
            com.yy.base.imageloader.g.R(this.n, CommonExtensionsKt.C(r14.user.avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
            this.d.setText(r14.user.nick);
            if (((int) r14.user.sex.longValue()) != 1) goto L13;
            View r16 = this.o;
            int r0 = R.drawable.icon_bbs_male;
        L14:
            r16.setBackgroundResource(r0);
            this.h.setText(String.valueOf(com.yy.base.utils.m.e(r14.user.birthday)));
            this.i.setText(com.yy.appbase.util.i0.a.a(r14.user.birthday));
            com.yy.base.event.kvo.helper.a r17 = this.s;
            com.yy.hiyo.relation.base.a r2 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
            Long r18 = r14.user.uid;
            Intrinsics.checkNotNullExpressionValue(r18, "data.user.uid");
            r17.d(r2.zE(r18.longValue()));
            return;
        L13:
            r16 = this.o;
            r0 = R.drawable.icon_bbs_female;
            goto L14
        L6:
            this.j.setVisibility(0);
            this.k.setVisibility(0);
            com.yy.base.imageloader.g.R(this.j, CommonExtensionsKt.C(r14.follower.get(0).avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
            this.b.setText(r14.follower.get(0).nick);
            this.g.setText(com.yy.base.utils.x0.l(R.string.other_also_follow_text, new Object[]{String.valueOf(r14.follower.size())}));
            if (r14.follower.size() <= 1) goto L9;
            this.l.setVisibility(0);
            this.m.setVisibility(0);
            com.yy.base.imageloader.g.R(this.l, CommonExtensionsKt.C(r14.follower.get(1).avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
            r15 = this.c;
            r1 = 12289 + r14.follower.get(1).nick;
            goto L5
        L9:
            this.l.setVisibility(8);
            this.m.setVisibility(8);
            r15 = this.c;
            goto L5
        }

        @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
        public final void onRelation(@NotNull com.yy.base.event.kvo.b r4) {
            Intrinsics.checkNotNullParameter(r4, "eventIntent");
            Relation r5 = (Relation) r4.o();
            if (r5 != Relation.FOLLOW) goto L5;
        L15:
            View r6 = this.p;
            if (r6 == null) goto L19;
            r6.setVisibility(8);
        L19:
            View r7 = this.q;
            if (r7 == null) goto L26;
            r7.setVisibility(0);
            return;
        L26:
            return;
        L5:
            if (r5 == Relation.FRIEND) goto L15;
            View r8 = this.p;
            if (r8 == null) goto L11;
            r8.setVisibility(0);
        L11:
            View r9 = this.q;
            if (r9 == null) goto L25;
            r9.setVisibility(8);
            return;
        }

        @Override // com.yy.framework.core.ui.recyclerview.a
        public /* bridge */ /* synthetic */ void v(int r1, FollowCard r2) {
            L(r1, r2);
        }
    }

    public static final class a extends BaseAdapter<FollowCard> {
        a(AnonymousClass3 r1) {
            super(r1);
        }
    }

    public static final class b extends RecyclerView.q {
        final /* synthetic */ FollowingFollowCardPage a;

        b(FollowingFollowCardPage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            if (r3 != 0) goto L6;
            FollowingFollowCardPage.B(this.a, r2);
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
        final /* synthetic */ FollowingFollowCardPage g;

        d(FollowingFollowCardPage r1) {
            this.g = r1;
        }

        public static /* synthetic */ void x(FollowingFollowCardPage r0) {
            z(r0);
        }

        private static final void z(FollowingFollowCardPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            FollowingFollowCardPage.B(r1, FollowingFollowCardPage.z(r1));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((GetFollowTabMoreRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            com.yy.base.logger.m.d("FollowingFollowCardPage", "refresh error " + r4 + ", " + r3, new Object[0]);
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
            FollowCard r7 = new FollowCard.Builder().user(new UserInfo.Builder().uid(-1L).build()).build();
            Intrinsics.checkNotNullExpressionValue(r7, "Builder().user(UserInfo.….uid(-1).build()).build()");
            List r9 = kotlin.collections.r.r(new FollowCard[]{FollowingFollowCardPage.A(this.g), r7});
            ArrayList r10 = new ArrayList(r5.follow_card);
            FollowingFollowCardPage r11 = this.g;
            ArrayList r0 = new ArrayList();
            Iterator r12 = r10.iterator();
        L6:
            if (r12.hasNext() == false) goto L10;
            Object r1 = r12.next();
            if ((!Intrinsics.c(((FollowCard) r1).user.uid, FollowingFollowCardPage.A(r11).user.uid)) == false) goto L6;
            r0.add(r1);
            goto L6
        L10:
            r9.addAll(r0);
            FollowingFollowCardPage.u(this.g).z(r9);
            final FollowingFollowCardPage r13 = this.g;
            com.yy.base.taskexecutor.u.X(new c0(r13), 100);
            return;
        L11:
            com.yy.base.logger.m.d("FollowingFollowCardPage", "refresh rpc error: " + r6 + ", " + r8, new Object[0]);
        }
    }

    static {
        h = new c(null);
    }

    public FollowingFollowCardPage(@Nullable Context r9, @NotNull FollowCard r10) {
        Intrinsics.checkNotNullParameter(r10, "topItemData");
        super(r9);
        this.a = r10;
        setOrientation(1);
        View.inflate(r9, R.layout.page_following_follow_card, this);
        View r11 = findViewById(R.id.pffc_title);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.pffc_title)");
        SimpleTitleBar r12 = (SimpleTitleBar) r11;
        this.c = r12;
        View r1 = findViewById(R.id.pffc_list);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.pffc_list)");
        YYRecyclerView r2 = (YYRecyclerView) r1;
        this.b = r2;
        View r3 = findViewById(R.id.pffc_status);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.pffc_status)");
        this.d = (CommonStatusLayout) r3;
        View r4 = findViewById(R.id.pffc_refresh);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.pffc_refresh)");
        SmartRefreshLayout r5 = (SmartRefreshLayout) r4;
        this.f = r5;
        r12.setLeftTitle(com.yy.base.utils.x0.k(R.string.recent_concerns));
        r12.C3(R.drawable.icon_nav_back, new u());
        a r6 = new a(AnonymousClass3.INSTANCE);
        this.g = r6;
        r6.y(0, R.layout.page_following_follow_card_item, FollowingFollowCardPageItemHolder.class);
        r6.y(1, R.layout.page_following_follow_card_item_divide, FollowingFollowCardDividePageItemHolder.class);
        r2.setAdapter(r6);
        FollowCard r13 = new FollowCard.Builder().user(new UserInfo.Builder().uid(-1L).build()).build();
        Intrinsics.checkNotNullExpressionValue(r13, "Builder().user(UserInfo.….uid(-1).build()).build()");
        r6.z(kotlin.collections.r.r(new FollowCard[]{r10, r13}));
        r5.L(false);
        r5.K(false);
        r2.addOnScrollListener(new b(this));
        F();
    }

    public static final /* synthetic */ FollowCard A(FollowingFollowCardPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ void B(FollowingFollowCardPage r0, RecyclerView r1) {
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
        GetFollowTabMoreReq r0 = new GetFollowTabMoreReq.Builder().data_type(Integer.valueOf(FollowTabType.FollowCardType.getValue())).build();
        com.yy.hiyo.proto.r.o().H(r0, new d(this));
    }

    private final void H(RecyclerView r7) {
        IntRange r0 = D(r7);
        com.yy.base.logger.m.l("DiscoverPeopleScrollHelper", "reportCurrentShowingUidList visiblePositions: " + r0, new Object[0]);
        if (r0.isEmpty() == false) goto L5;
        return;
    L5:
        int r1 = r0.d();
        int r2 = r0.e();
        if (r1 > r2) goto L22;
    L7:
        RecyclerView.a0 r3 = r7.findViewHolderForAdapterPosition(r1);
        if ((r3 instanceof FollowingFollowCardPageItemHolder) == false) goto L10;
        FollowingFollowCardPageItemHolder r4 = (FollowingFollowCardPageItemHolder) r3;
    L11:
        if (r4 == null) goto L20;
        FollowCard r5 = r4.K();
        if (r5 == null) goto L20;
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "followed_post_show").p("num_id", String.valueOf(r5.fans_num)).p("follow_uid", String.valueOf(r5.user.uid));
        List<UserInfo> r8 = r5.follower;
        Intrinsics.checkNotNullExpressionValue(r8, "it.follower");
        ArrayList r9 = new ArrayList(kotlin.collections.r.w(r8, 10));
        Iterator<T> r10 = r8.iterator();
    L17:
        if (r10.hasNext() == false) goto L19;
        r9.add(((UserInfo) r10.next()).uid);
        goto L17
    L19:
        com.yy.yylite.commonbase.hiido.i.O(r6.p("send_post_uid", TextUtils.join(ContainerUtils.FIELD_DELIMITER, r9)).p("page", "NewDiscoveryFollowPage"));
    L20:
        if (r1 == r2) goto L25;
        r1 = r1 + 1;
        goto L7
    L25:
        return;
    L10:
        r4 = null;
        goto L11
    }

    public static /* synthetic */ void r(View r0) {
        s(r0);
    }

    private static final void s(View r1) {
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.CLOSE_FOLLOWING_RECENT_FOLLOW_PAGE);
    }

    public static final /* synthetic */ BaseAdapter u(FollowingFollowCardPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ YYRecyclerView z(FollowingFollowCardPage r0) {
        return r0.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
