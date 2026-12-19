package com.yy.hiyo.bbs.bussiness.tag.square;

import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import biz.CInfo;
import biz.UserInfo;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.recyclerview.BaseAdapter;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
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
import net.ihago.bbs.srv.mgr.Channel;
import net.ihago.bbs.srv.mgr.FollowJoinChannel;
import net.ihago.bbs.srv.mgr.FollowTabType;
import net.ihago.bbs.srv.mgr.GetFollowTabMoreReq;
import net.ihago.bbs.srv.mgr.GetFollowTabMoreRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FollowingJoinChannelPage extends YYLinearLayout {

    @NotNull
    public static final c h = null;

    @NotNull
    private final FollowJoinChannel a;

    @NotNull
    private final YYRecyclerView b;

    @NotNull
    private final SimpleTitleBar c;

    @NotNull
    private final CommonStatusLayout d;

    @NotNull
    private final SmartRefreshLayout f;

    @NotNull
    private BaseAdapter<FollowJoinChannel> g;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.square.FollowingJoinChannelPage$3, reason: invalid class name */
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

    public static final class FollowingJoinChannelDividePageItemHolder extends com.yy.framework.core.ui.recyclerview.a<FollowJoinChannel> {
        public FollowingJoinChannelDividePageItemHolder(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
        }

        @Override // com.yy.framework.core.ui.recyclerview.a
        public /* bridge */ /* synthetic */ void v(int r1, FollowJoinChannel r2) {
            w(r1, r2);
        }

        public void w(int r1, @NotNull FollowJoinChannel r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }
    }

    @SourceDebugExtension
    public static final class FollowingJoinChannelPageItemHolder extends com.yy.framework.core.ui.recyclerview.a<FollowJoinChannel> {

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
        private final RoundImageView p;

        @Nullable
        private FollowJoinChannel q;

        public FollowingJoinChannelPageItemHolder(@NotNull View r8) {
            Intrinsics.checkNotNullParameter(r8, "itemView");
            super(r8);
            View r0 = r8.findViewById(R.id.pfjci_title_name_one);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.pfjci_title_name_one)");
            YYTextView r1 = (YYTextView) r0;
            this.b = r1;
            View r2 = r8.findViewById(R.id.pfjci_title_name_two);
            Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.pfjci_title_name_two)");
            YYTextView r3 = (YYTextView) r2;
            this.c = r3;
            View r4 = r8.findViewById(R.id.pfjci_name);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.pfjci_name)");
            this.d = (YYTextView) r4;
            View r5 = r8.findViewById(R.id.pfjci_time);
            Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.pfjci_time)");
            this.f = (YYTextView) r5;
            View r6 = r8.findViewById(R.id.pfjci_count);
            Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.pfjci_count)");
            this.g = (YYTextView) r6;
            View r7 = r8.findViewById(R.id.pfjci_type);
            Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.pfjci_type)");
            this.h = (YYTextView) r7;
            View r9 = r8.findViewById(R.id.pfjci_other_text);
            Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.pfjci_other_text)");
            this.i = (YYTextView) r9;
            View r10 = r8.findViewById(R.id.pfjci_logo_one);
            Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.pfjci_logo_one)");
            RoundImageView r11 = (RoundImageView) r10;
            this.j = r11;
            View r12 = r8.findViewById(R.id.pfjci_logo_one_border);
            Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.pfjci_logo_one_border)");
            this.k = r12;
            View r13 = r8.findViewById(R.id.pfjci_logo_another);
            Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.pfjci_logo_another)");
            RoundImageView r14 = (RoundImageView) r13;
            this.l = r14;
            View r15 = r8.findViewById(R.id.pfjci_logo_another_border);
            Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.…fjci_logo_another_border)");
            this.m = r15;
            View r16 = r8.findViewById(R.id.pfjci_logo_two);
            Intrinsics.checkNotNullExpressionValue(r16, "itemView.findViewById(R.id.pfjci_logo_two)");
            this.n = (RoundImageView) r16;
            View r17 = r8.findViewById(R.id.pfjci_join);
            Intrinsics.checkNotNullExpressionValue(r17, "itemView.findViewById(R.id.pfjci_join)");
            this.o = r17;
            View r18 = r8.findViewById(R.id.pfjci_channel_bg);
            Intrinsics.checkNotNullExpressionValue(r18, "itemView.findViewById(R.id.pfjci_channel_bg)");
            this.p = (RoundImageView) r18;
            r17.setOnClickListener(new f0(this));
            r11.setOnClickListener(new g0(this));
            r1.setOnClickListener(new h0(this));
            r14.setOnClickListener(new i0(this));
            r3.setOnClickListener(new j0(this));
            r8.setOnClickListener(new k0(this));
        }

        public static /* synthetic */ void A(FollowingJoinChannelPageItemHolder r0, View r1) {
            H(r0, r1);
        }

        public static /* synthetic */ void B(FollowingJoinChannelPageItemHolder r0, View r1) {
            F(r0, r1);
        }

        private static final void C(FollowingJoinChannelPageItemHolder r4, View r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            FollowJoinChannel r6 = r4.q;
            if (r6 != null) goto L5;
            return;
        L5:
            if (r6.users.size() <= 1) goto L9;
            ProfileReportBean r7 = new ProfileReportBean();
            r7.setUid(r6.users.get(1).uid);
            r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
            r7.setSource(0);
            com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r7);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r6.users.get(1).uid)).p("page", "FollowingJoinChannelWindow").p("post_type", "16"));
            return;
        }

        private static final void D(FollowingJoinChannelPageItemHolder r3, View r4) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            FollowJoinChannel r5 = r3.q;
            if (r5 == null) goto L11;
            EntryInfo r6 = new EntryInfo(FirstEntType.FRIENDS, "4", "1");
            Message r0 = Message.obtain();
            r0.what = com.yy.appbase.a.d.f;
            EnterParam r1 = EnterParam.obtain(r5.channel.cinfo.cid, 59);
            r1.joinChannel = false;
            r1.joinMemberFrom = "74";
            r1.entryInfo = r6;
            r0.obj = r1;
            com.yy.framework.core.v.r().v(r0);
            com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_click").p("room_id", r5.channel.cinfo.cid).p("page", "FollowingJoinChannelWindow").p("num_id", String.valueOf(r5.total_join));
            List<UserInfo> r8 = r5.users;
            Intrinsics.checkNotNullExpressionValue(r8, "it.users");
            ArrayList r2 = new ArrayList(kotlin.collections.r.w(r8, 10));
            Iterator<T> r9 = r8.iterator();
        L6:
            if (r9.hasNext() == false) goto L8;
            r2.add(((UserInfo) r9.next()).uid);
            goto L6
        L8:
            com.yy.yylite.commonbase.hiido.i.O(r7.p("send_post_uid", TextUtils.join(ContainerUtils.FIELD_DELIMITER, r2)));
            return;
        }

        private static final void E(FollowingJoinChannelPageItemHolder r3, View r4) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            FollowJoinChannel r5 = r3.q;
            if (r5 == null) goto L11;
            EntryInfo r6 = new EntryInfo(FirstEntType.FRIENDS, "4", "1");
            Message r0 = Message.obtain();
            r0.what = com.yy.appbase.a.d.f;
            EnterParam r1 = EnterParam.obtain(r5.channel.cinfo.cid, 59);
            r1.joinChannel = true;
            r1.joinMemberFrom = "74";
            r1.entryInfo = r6;
            r0.obj = r1;
            com.yy.framework.core.v.r().v(r0);
            com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_join_click").p("room_id", r5.channel.cinfo.cid).p("page", "FollowingJoinChannelWindow").p("discoverd_group_source", "106");
            List<UserInfo> r8 = r5.users;
            Intrinsics.checkNotNullExpressionValue(r8, "it.users");
            ArrayList r2 = new ArrayList(kotlin.collections.r.w(r8, 10));
            Iterator<T> r9 = r8.iterator();
        L6:
            if (r9.hasNext() == false) goto L8;
            r2.add(((UserInfo) r9.next()).uid);
            goto L6
        L8:
            com.yy.yylite.commonbase.hiido.i.O(r7.p("send_post_uid", TextUtils.join(ContainerUtils.FIELD_DELIMITER, r2)).p("post_pg_source", "14"));
            return;
        }

        private static final void F(FollowingJoinChannelPageItemHolder r4, View r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            FollowJoinChannel r6 = r4.q;
            if (r6 != null) goto L5;
            return;
        L5:
            if (r6.users.size() <= 0) goto L9;
            ProfileReportBean r7 = new ProfileReportBean();
            r7.setUid(r6.users.get(0).uid);
            r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
            r7.setSource(0);
            com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r7);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r6.users.get(0).uid)).p("page", "FollowingJoinChannelWindow").p("post_type", "16"));
            return;
        }

        private static final void G(FollowingJoinChannelPageItemHolder r4, View r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            FollowJoinChannel r6 = r4.q;
            if (r6 != null) goto L5;
            return;
        L5:
            if (r6.users.size() <= 0) goto L9;
            ProfileReportBean r7 = new ProfileReportBean();
            r7.setUid(r6.users.get(0).uid);
            r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
            r7.setSource(0);
            com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r7);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r6.users.get(0).uid)).p("page", "FollowingJoinChannelWindow").p("post_type", "16"));
            return;
        }

        private static final void H(FollowingJoinChannelPageItemHolder r4, View r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            FollowJoinChannel r6 = r4.q;
            if (r6 != null) goto L5;
            return;
        L5:
            if (r6.users.size() <= 1) goto L9;
            ProfileReportBean r7 = new ProfileReportBean();
            r7.setUid(r6.users.get(1).uid);
            r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
            r7.setSource(0);
            com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r7);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r6.users.get(1).uid)).p("page", "FollowingJoinChannelWindow").p("post_type", "16"));
            return;
        }

        public static /* synthetic */ void w(FollowingJoinChannelPageItemHolder r0, View r1) {
            E(r0, r1);
        }

        public static /* synthetic */ void x(FollowingJoinChannelPageItemHolder r0, View r1) {
            D(r0, r1);
        }

        public static /* synthetic */ void y(FollowingJoinChannelPageItemHolder r0, View r1) {
            G(r0, r1);
        }

        public static /* synthetic */ void z(FollowingJoinChannelPageItemHolder r0, View r1) {
            C(r0, r1);
        }

        @Nullable
        public final FollowJoinChannel I() {
            return this.q;
        }

        public void J(int r13, @NotNull FollowJoinChannel r14) {
            Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.DATA);
            this.q = r14;
            this.d.setText(r14.channel.group_name);
            com.yy.base.imageloader.g.R(this.n, CommonExtensionsKt.C(r14.channel.group_avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
            com.yy.base.imageloader.g.R(this.p, r14.channel.group_avatar, R.drawable.icon_avatar_default_male);
            this.g.setText(String.valueOf(r14.channel.group_members));
            YYTextView r15 = this.h;
            Integer r0 = r14.channel.plugin_info.type;
            int r2 = R.string.follow_title_channel_plugin_type_game;
            if (r0 == null) goto L9;
            if (r0.intValue() != 11) goto L9;
        L7:
            r2 = R.string.follow_title_channel_plugin_type_ktv;
        L71:
            r15.setText(r2);
            if (r14.users.isEmpty() == false) goto L74;
            com.yy.base.logger.m.d("FollowJoinChannelPage", "users is empty", new Object[0]);
            this.b.setText("");
            this.i.setText("");
            this.c.setText("");
            this.j.setVisibility(8);
            this.k.setVisibility(8);
            this.l.setVisibility(8);
            this.m.setVisibility(8);
        L78:
            this.f.setVisibility(8);
            return;
        L74:
            this.j.setVisibility(0);
            this.k.setVisibility(0);
            com.yy.base.imageloader.g.R(this.j, CommonExtensionsKt.C(r14.users.get(0).avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
            this.b.setText(r14.users.get(0).nick);
            this.i.setText(com.yy.base.utils.x0.l(R.string.others_also_join, new Object[]{String.valueOf(r14.total_join)}));
            if (r14.users.size() <= 1) goto L77;
            this.l.setVisibility(0);
            this.m.setVisibility(0);
            com.yy.base.imageloader.g.R(this.l, CommonExtensionsKt.C(r14.users.get(1).avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
            this.c.setText(12289 + r14.users.get(1).nick);
            goto L78
        L77:
            this.l.setVisibility(8);
            this.m.setVisibility(8);
            this.c.setText("");
        L9:
            if (r0 == null) goto L15;
            if (r0.intValue() == 13) goto L7;
        L15:
            if (r0 == null) goto L21;
            if (r0.intValue() != 10) goto L21;
            r2 = R.string.follow_title_channel_plugin_type_chat;
        L21:
            if (r0 == null) goto L27;
            if (r0.intValue() == 12) goto L71;
        L27:
            if (r0 == null) goto L33;
            if (r0.intValue() != 200) goto L33;
        L31:
            boolean r6 = true;
        L39:
            if (r6 == false) goto L42;
        L40:
            boolean r7 = true;
        L48:
            if (r7 == false) goto L51;
        L49:
            boolean r8 = true;
        L57:
            if (r8 == true) goto L71;
            if (r0 == null) goto L66;
            if (r0.intValue() != 15) goto L66;
            r2 = R.string.follow_title_channel_plugin_type_multi_video;
        L66:
            if (r0 == null) goto L7;
            if (r0.intValue() != 14) goto L7;
            r2 = R.string.follow_title_channel_plugin_type_radio;
            goto L71
        L51:
            if (r0 != null) goto L54;
        L56:
            r8 = false;
            goto L57
        L54:
            if (r0.intValue() != 102) goto L56;
        L42:
            if (r0 != null) goto L45;
        L47:
            r7 = false;
            goto L48
        L45:
            if (r0.intValue() != 300) goto L47;
        L33:
            if (r0 != null) goto L36;
        L38:
            r6 = false;
            goto L39
        L36:
            if (r0.intValue() != 100) goto L38;
            goto L38
        }

        @Override // com.yy.framework.core.ui.recyclerview.a
        public /* bridge */ /* synthetic */ void v(int r1, FollowJoinChannel r2) {
            J(r1, r2);
        }
    }

    public static final class a extends BaseAdapter<FollowJoinChannel> {
        a(AnonymousClass3 r1) {
            super(r1);
        }
    }

    public static final class b extends RecyclerView.q {
        final /* synthetic */ FollowingJoinChannelPage a;

        b(FollowingJoinChannelPage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            if (r3 != 0) goto L6;
            FollowingJoinChannelPage.B(this.a, r2);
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
        final /* synthetic */ FollowingJoinChannelPage g;

        d(FollowingJoinChannelPage r1) {
            this.g = r1;
        }

        public static /* synthetic */ void x(FollowingJoinChannelPage r0) {
            z(r0);
        }

        private static final void z(FollowingJoinChannelPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            FollowingJoinChannelPage.B(r1, FollowingJoinChannelPage.z(r1));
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
            FollowJoinChannel r7 = new FollowJoinChannel.Builder().channel(new Channel.Builder().cinfo(new CInfo.Builder().cid("-1").build()).build()).build();
            Intrinsics.checkNotNullExpressionValue(r7, "Builder().channel(\n     …                ).build()");
            List r9 = kotlin.collections.r.r(new FollowJoinChannel[]{FollowingJoinChannelPage.A(this.g), r7});
            ArrayList r10 = new ArrayList(r5.follow_join_channel);
            FollowingJoinChannelPage r11 = this.g;
            ArrayList r0 = new ArrayList();
            Iterator r12 = r10.iterator();
        L6:
            if (r12.hasNext() == false) goto L10;
            Object r1 = r12.next();
            if ((!Intrinsics.c(((FollowJoinChannel) r1).channel.cinfo.cid, FollowingJoinChannelPage.A(r11).channel.cinfo.cid)) == false) goto L6;
            r0.add(r1);
            goto L6
        L10:
            r9.addAll(r0);
            FollowingJoinChannelPage.u(this.g).z(r9);
            final FollowingJoinChannelPage r13 = this.g;
            com.yy.base.taskexecutor.u.X(new l0(r13), 100);
            return;
        L11:
            com.yy.base.logger.m.d("FollowingFollowCardPage", "refresh rpc error: " + r6 + ", " + r8, new Object[0]);
        }
    }

    static {
        h = new c(null);
    }

    public FollowingJoinChannelPage(@Nullable Context r9, @NotNull FollowJoinChannel r10) {
        Intrinsics.checkNotNullParameter(r10, "topItemData");
        super(r9);
        this.a = r10;
        setOrientation(1);
        View.inflate(r9, R.layout.page_following_join_channel, this);
        View r11 = findViewById(R.id.pfjc_title);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.pfjc_title)");
        SimpleTitleBar r12 = (SimpleTitleBar) r11;
        this.c = r12;
        View r1 = findViewById(R.id.pfjc_list);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.pfjc_list)");
        YYRecyclerView r2 = (YYRecyclerView) r1;
        this.b = r2;
        View r3 = findViewById(R.id.pfjc_status);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.pfjc_status)");
        this.d = (CommonStatusLayout) r3;
        View r4 = findViewById(R.id.pfjc_refresh);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.pfjc_refresh)");
        SmartRefreshLayout r5 = (SmartRefreshLayout) r4;
        this.f = r5;
        r12.setLeftTitle(com.yy.base.utils.x0.k(R.string.recent_concerns));
        r12.C3(R.drawable.icon_nav_back, new e0());
        a r6 = new a(AnonymousClass3.INSTANCE);
        this.g = r6;
        r6.y(0, R.layout.page_following_join_channel_item, FollowingJoinChannelPageItemHolder.class);
        this.g.y(1, R.layout.page_following_join_channel_item_divide, FollowingJoinChannelDividePageItemHolder.class);
        r2.setAdapter(this.g);
        BaseAdapter<FollowJoinChannel> r13 = this.g;
        FollowJoinChannel r14 = new FollowJoinChannel.Builder().channel(new Channel.Builder().cinfo(new CInfo.Builder().cid("-1").build()).build()).build();
        Intrinsics.checkNotNullExpressionValue(r14, "Builder().channel(\n     …                ).build()");
        r13.z(kotlin.collections.r.r(new FollowJoinChannel[]{r10, r14}));
        r5.L(false);
        r5.K(false);
        r2.addOnScrollListener(new b(this));
        F();
    }

    public static final /* synthetic */ FollowJoinChannel A(FollowingJoinChannelPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ void B(FollowingJoinChannelPage r0, RecyclerView r1) {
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
        GetFollowTabMoreReq r0 = new GetFollowTabMoreReq.Builder().data_type(Integer.valueOf(FollowTabType.JoinChannelType.getValue())).build();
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
        if ((r3 instanceof FollowingJoinChannelPageItemHolder) == false) goto L10;
        FollowingJoinChannelPageItemHolder r4 = (FollowingJoinChannelPageItemHolder) r3;
    L11:
        if (r4 == null) goto L20;
        FollowJoinChannel r5 = r4.I();
        if (r5 == null) goto L20;
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "followed_channel_joined_show").p("room_id", r5.channel.cinfo.cid).p("page", "FollowingJoinChannelWindow").p("num_id", String.valueOf(r5.total_join));
        List<UserInfo> r8 = r5.users;
        Intrinsics.checkNotNullExpressionValue(r8, "it.users");
        ArrayList r9 = new ArrayList(kotlin.collections.r.w(r8, 10));
        Iterator<T> r10 = r8.iterator();
    L17:
        if (r10.hasNext() == false) goto L19;
        r9.add(((UserInfo) r10.next()).uid);
        goto L17
    L19:
        com.yy.yylite.commonbase.hiido.i.O(r6.p("send_post_uid", TextUtils.join(ContainerUtils.FIELD_DELIMITER, r9)));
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
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.CLOSE_FOLLOWING_RECENT_JOINED_PAGE);
    }

    public static final /* synthetic */ BaseAdapter u(FollowingJoinChannelPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ YYRecyclerView z(FollowingJoinChannelPage r0) {
        return r0.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
