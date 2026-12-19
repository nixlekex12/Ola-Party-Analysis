package com.yy.hiyo.bbs.bussiness.tag.square;

import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import biz.UserInfo;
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
import net.ihago.bbs.srv.mgr.FollowCreateChannel;
import net.ihago.bbs.srv.mgr.FollowTabType;
import net.ihago.bbs.srv.mgr.GetFollowTabMoreReq;
import net.ihago.bbs.srv.mgr.GetFollowTabMoreRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FollowingCreateChannelPage extends YYLinearLayout {

    @NotNull
    public static final c h = null;

    @NotNull
    private final FollowCreateChannel a;

    @NotNull
    private final YYRecyclerView b;

    @NotNull
    private final SimpleTitleBar c;

    @NotNull
    private final CommonStatusLayout d;

    @NotNull
    private final SmartRefreshLayout f;

    @NotNull
    private BaseAdapter<FollowCreateChannel> g;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.square.FollowingCreateChannelPage$3, reason: invalid class name */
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

    public static final class FollowingCreateChannelDividePageItemHolder extends com.yy.framework.core.ui.recyclerview.a<FollowCreateChannel> {
        public FollowingCreateChannelDividePageItemHolder(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
        }

        @Override // com.yy.framework.core.ui.recyclerview.a
        public /* bridge */ /* synthetic */ void v(int r1, FollowCreateChannel r2) {
            w(r1, r2);
        }

        public void w(int r1, @NotNull FollowCreateChannel r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }
    }

    public static final class FollowingCreateChannelPageItemHolder extends com.yy.framework.core.ui.recyclerview.a<FollowCreateChannel> {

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
        private final RoundImageView h;

        @NotNull
        private final RoundImageView i;

        @NotNull
        private final View j;

        @NotNull
        private final View k;

        @NotNull
        private final View l;

        @NotNull
        private final RoundImageView m;

        @Nullable
        private FollowCreateChannel n;

        public FollowingCreateChannelPageItemHolder(@NotNull View r6) {
            Intrinsics.checkNotNullParameter(r6, "itemView");
            super(r6);
            View r0 = r6.findViewById(R.id.pfcci_title_name);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.pfcci_title_name)");
            YYTextView r1 = (YYTextView) r0;
            this.b = r1;
            View r2 = r6.findViewById(R.id.pfcci_name);
            Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.pfcci_name)");
            this.c = (YYTextView) r2;
            View r3 = r6.findViewById(R.id.pfcci_time);
            Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.pfcci_time)");
            this.d = (YYTextView) r3;
            View r4 = r6.findViewById(R.id.pfcci_count);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.pfcci_count)");
            this.f = (YYTextView) r4;
            View r5 = r6.findViewById(R.id.pfcci_type);
            Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.pfcci_type)");
            this.g = (YYTextView) r5;
            View r7 = r6.findViewById(R.id.pfcci_logo_one);
            Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.pfcci_logo_one)");
            RoundImageView r8 = (RoundImageView) r7;
            this.h = r8;
            View r9 = r6.findViewById(R.id.pfcci_logo_two);
            Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.pfcci_logo_two)");
            this.i = (RoundImageView) r9;
            View r10 = r6.findViewById(R.id.pfcci_online);
            Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.pfcci_online)");
            this.j = r10;
            View r11 = r6.findViewById(R.id.pfcci_official);
            Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.pfcci_official)");
            this.k = r11;
            View r12 = r6.findViewById(R.id.pfcci_join);
            Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.pfcci_join)");
            this.l = r12;
            View r13 = r6.findViewById(R.id.pfcci_channel_bg);
            Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.pfcci_channel_bg)");
            this.m = (RoundImageView) r13;
            r8.setOnClickListener(new o(this));
            r1.setOnClickListener(new p(this));
            r6.setOnClickListener(new q(this));
            r12.setOnClickListener(new r(this));
        }

        private static final void A(FollowingCreateChannelPageItemHolder r3, View r4) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            FollowCreateChannel r5 = r3.n;
            if (r5 == null) goto L6;
            ProfileReportBean r6 = new ProfileReportBean();
            r6.setUid(r5.user.uid);
            r6.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
            r6.setSource(0);
            com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r6);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r5.user.uid)).p("page", "FollowingCreateChannelWindow").p("post_type", "15"));
            return;
        }

        private static final void B(FollowingCreateChannelPageItemHolder r3, View r4) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            FollowCreateChannel r5 = r3.n;
            if (r5 == null) goto L6;
            ProfileReportBean r6 = new ProfileReportBean();
            r6.setUid(r5.user.uid);
            r6.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
            r6.setSource(0);
            com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r6);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_head_click").p("post_detail_pg_source", "8").p("post_pg_source", "14").p("send_post_uid", String.valueOf(r5.user.uid)).p("page", "FollowingCreateChannelWindow").p("post_type", "15"));
            return;
        }

        private static final void C(FollowingCreateChannelPageItemHolder r4, View r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            FollowCreateChannel r6 = r4.n;
            if (r6 != null) goto L5;
            return;
        L5:
            if (r6.channels.isEmpty() == true) goto L9;
            EntryInfo r7 = new EntryInfo(FirstEntType.FRIENDS, "4", "1");
            Message r0 = Message.obtain();
            r0.what = com.yy.appbase.a.d.f;
            EnterParam r1 = EnterParam.obtain(r6.channels.get(0).cinfo.cid, 59);
            r1.joinChannel = false;
            r1.joinMemberFrom = "74";
            r1.entryInfo = r7;
            r0.obj = r1;
            com.yy.framework.core.v.r().v(r0);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_join_click").p("room_id", r6.channels.get(0).cinfo.cid).p("page", "FollowingCreateChannelWindow").p("send_post_uid", String.valueOf(r6.user.uid)));
            return;
        }

        private static final void D(FollowingCreateChannelPageItemHolder r4, View r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            FollowCreateChannel r6 = r4.n;
            if (r6 != null) goto L5;
            return;
        L5:
            if (r6.channels.isEmpty() == true) goto L9;
            EntryInfo r7 = new EntryInfo(FirstEntType.FRIENDS, "4", "1");
            Message r0 = Message.obtain();
            r0.what = com.yy.appbase.a.d.f;
            EnterParam r1 = EnterParam.obtain(r6.channels.get(0).cinfo.cid, 59);
            r1.joinChannel = true;
            r1.joinMemberFrom = "74";
            r1.entryInfo = r7;
            r0.obj = r1;
            com.yy.framework.core.v.r().v(r0);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_join_click").p("room_id", r6.channels.get(0).cinfo.cid).p("page", "NewDiscoveryFollowPage").p("discoverd_group_source", "105").p("send_post_uid", String.valueOf(r6.user.uid)).p("post_pg_source", "14"));
            return;
        }

        public static /* synthetic */ void w(FollowingCreateChannelPageItemHolder r0, View r1) {
            C(r0, r1);
        }

        public static /* synthetic */ void x(FollowingCreateChannelPageItemHolder r0, View r1) {
            A(r0, r1);
        }

        public static /* synthetic */ void y(FollowingCreateChannelPageItemHolder r0, View r1) {
            D(r0, r1);
        }

        public static /* synthetic */ void z(FollowingCreateChannelPageItemHolder r0, View r1) {
            B(r0, r1);
        }

        @Nullable
        public final FollowCreateChannel E() {
            return this.n;
        }

        public void F(int r11, @NotNull FollowCreateChannel r12) {
            Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
            this.n = r12;
            boolean r3 = false;
            com.yy.base.imageloader.g.R(this.h, CommonExtensionsKt.C(r12.user.avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
            View r13 = this.j;
            Boolean r0 = r12.online_status;
            Intrinsics.checkNotNullExpressionValue(r0, "data.online_status");
            if (r0.booleanValue() == false) goto L5;
            int r1 = 0;
        L6:
            r13.setVisibility(r1);
            this.b.setText(r12.user.nick);
            this.d.setText(com.yy.hiyo.bbs.base.f.a.b(r12.user.last_login_time));
            if (r12.channels.isEmpty() == false) goto L9;
            com.yy.base.logger.m.d("FollowCreateChannelVH", "channels is empty", new Object[0]);
        L78:
            this.k.setVisibility(8);
            return;
        L9:
            this.c.setText(r12.channels.get(0).group_name);
            com.yy.base.imageloader.g.R(this.i, CommonExtensionsKt.C(r12.channels.get(0).group_avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
            com.yy.base.imageloader.g.R(this.m, r12.channels.get(0).group_avatar, R.drawable.icon_avatar_default_male);
            this.f.setText(String.valueOf(r12.channels.get(0).group_members));
            YYTextView r14 = this.g;
            Integer r15 = r12.channels.get(0).plugin_info.type;
            int r2 = R.string.follow_title_channel_plugin_type_game;
            if (r15 == null) goto L16;
            if (r15.intValue() != 11) goto L16;
        L14:
            r2 = R.string.follow_title_channel_plugin_type_ktv;
        L77:
            r14.setText(r2);
        L16:
            if (r15 == null) goto L22;
            if (r15.intValue() == 13) goto L14;
        L22:
            if (r15 == null) goto L28;
            if (r15.intValue() != 10) goto L28;
            r2 = R.string.follow_title_channel_plugin_type_chat;
        L28:
            if (r15 == null) goto L34;
            if (r15.intValue() == 12) goto L77;
        L34:
            if (r15 == null) goto L40;
            if (r15.intValue() != 200) goto L40;
        L38:
            boolean r4 = true;
        L46:
            if (r4 == false) goto L49;
        L47:
            boolean r5 = true;
        L55:
            if (r5 == false) goto L58;
        L56:
            r3 = true;
        L63:
            if (r3 == true) goto L77;
            if (r15 == null) goto L72;
            if (r15.intValue() != 15) goto L72;
            r2 = R.string.follow_title_channel_plugin_type_multi_video;
        L72:
            if (r15 == null) goto L14;
            if (r15.intValue() != 14) goto L14;
            r2 = R.string.follow_title_channel_plugin_type_radio;
            goto L77
        L58:
            if (r15 == null) goto L63;
            if (r15.intValue() != 102) goto L63;
        L49:
            if (r15 != null) goto L52;
        L54:
            r5 = false;
            goto L55
        L52:
            if (r15.intValue() != 300) goto L54;
        L40:
            if (r15 != null) goto L43;
        L45:
            r4 = false;
            goto L46
        L43:
            if (r15.intValue() != 100) goto L45;
        L5:
            r1 = 8;
            goto L6
        }

        @Override // com.yy.framework.core.ui.recyclerview.a
        public /* bridge */ /* synthetic */ void v(int r1, FollowCreateChannel r2) {
            F(r1, r2);
        }
    }

    public static final class a extends BaseAdapter<FollowCreateChannel> {
        a(AnonymousClass3 r1) {
            super(r1);
        }
    }

    public static final class b extends RecyclerView.q {
        final /* synthetic */ FollowingCreateChannelPage a;

        b(FollowingCreateChannelPage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            if (r3 != 0) goto L6;
            FollowingCreateChannelPage.B(this.a, r2);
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
        final /* synthetic */ FollowingCreateChannelPage g;

        d(FollowingCreateChannelPage r1) {
            this.g = r1;
        }

        public static /* synthetic */ void x(FollowingCreateChannelPage r0) {
            z(r0);
        }

        private static final void z(FollowingCreateChannelPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            FollowingCreateChannelPage.B(r1, FollowingCreateChannelPage.z(r1));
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

        public void y(@NotNull GetFollowTabMoreRes r7, long r8, @NotNull String r10) {
            Intrinsics.checkNotNullParameter(r7, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r10, "msgTip");
            super.w(r7, r8, r10);
            if (q(r8) == false) goto L21;
            FollowCreateChannel r9 = new FollowCreateChannel.Builder().total_channel(-12345L).build();
            Intrinsics.checkNotNullExpressionValue(r9, "Builder().total_channel(-12345).build()");
            List r11 = kotlin.collections.r.r(new FollowCreateChannel[]{FollowingCreateChannelPage.A(this.g), r9});
            ArrayList r12 = new ArrayList(r7.follow_create_channel);
            FollowingCreateChannelPage r13 = this.g;
            ArrayList r0 = new ArrayList();
            Iterator r14 = r12.iterator();
        L6:
            if (r14.hasNext() == false) goto L20;
            Object r2 = r14.next();
            FollowCreateChannel r3 = (FollowCreateChannel) r2;
            if (Intrinsics.c(r3.user.uid, FollowingCreateChannelPage.A(r13).user.uid) == true) goto L10;
        L17:
            boolean r4 = true;
        L18:
            if (r4 == false) goto L6;
            r0.add(r2);
            goto L6
        L10:
            if (r3.channels.size() != FollowingCreateChannelPage.A(r13).channels.size()) goto L17;
            if (r3.channels.size() <= 0) goto L17;
            if (Intrinsics.c(r3.channels.get(0).cinfo.cid, FollowingCreateChannelPage.A(r13).channels.get(0).cinfo.cid) == false) goto L17;
            r4 = false;
            goto L18
        L20:
            r11.addAll(r0);
            FollowingCreateChannelPage.u(this.g).z(r11);
            final FollowingCreateChannelPage r15 = this.g;
            com.yy.base.taskexecutor.u.X(new s(r15), 100);
            return;
        L21:
            com.yy.base.logger.m.d("FollowingFollowCardPage", "refresh rpc error: " + r8 + ", " + r10, new Object[0]);
        }
    }

    static {
        h = new c(null);
    }

    public FollowingCreateChannelPage(@Nullable Context r8, @NotNull FollowCreateChannel r9) {
        Intrinsics.checkNotNullParameter(r9, "topItemData");
        super(r8);
        this.a = r9;
        setOrientation(1);
        View.inflate(r8, R.layout.page_following_create_channel, this);
        View r10 = findViewById(R.id.pfcc_title);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.pfcc_title)");
        SimpleTitleBar r11 = (SimpleTitleBar) r10;
        this.c = r11;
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
        r11.setLeftTitle(com.yy.base.utils.x0.k(R.string.recently_create_home));
        r11.C3(R.drawable.icon_nav_back, new n());
        a r6 = new a(AnonymousClass3.INSTANCE);
        this.g = r6;
        r6.y(0, R.layout.page_following_create_channel_item, FollowingCreateChannelPageItemHolder.class);
        this.g.y(1, R.layout.page_following_create_channel_item_divide, FollowingCreateChannelDividePageItemHolder.class);
        r2.setAdapter(this.g);
        BaseAdapter<FollowCreateChannel> r12 = this.g;
        FollowCreateChannel r13 = new FollowCreateChannel.Builder().total_channel(-12345L).build();
        Intrinsics.checkNotNullExpressionValue(r13, "Builder().total_channel(-12345).build()");
        r12.z(kotlin.collections.r.r(new FollowCreateChannel[]{r9, r13}));
        r5.L(false);
        r5.K(false);
        r2.addOnScrollListener(new b(this));
        F();
    }

    public static final /* synthetic */ FollowCreateChannel A(FollowingCreateChannelPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ void B(FollowingCreateChannelPage r0, RecyclerView r1) {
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
        GetFollowTabMoreReq r0 = new GetFollowTabMoreReq.Builder().data_type(Integer.valueOf(FollowTabType.CreateChannelType.getValue())).build();
        com.yy.hiyo.proto.r.o().H(r0, new d(this));
    }

    private final void H(RecyclerView r9) {
        IntRange r0 = D(r9);
        com.yy.base.logger.m.l("DiscoverPeopleScrollHelper", "reportCurrentShowingUidList visiblePositions: " + r0, new Object[0]);
        if (r0.isEmpty() == false) goto L5;
        return;
    L5:
        int r1 = r0.d();
        int r2 = r0.e();
        if (r1 > r2) goto L21;
    L7:
        RecyclerView.a0 r3 = r9.findViewHolderForAdapterPosition(r1);
        Long r5 = null;
        if ((r3 instanceof FollowingCreateChannelPageItemHolder) == false) goto L10;
        FollowingCreateChannelPageItemHolder r4 = (FollowingCreateChannelPageItemHolder) r3;
    L11:
        if (r4 == null) goto L19;
        FollowCreateChannel r6 = r4.E();
        if (r6 == null) goto L19;
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "followed_channel_created_show").p("room_id", r6.channels.get(0).cinfo.cid).p("page", "FollowingCreateChannelWindow");
        UserInfo r8 = r6.user;
        if (r8 == null) goto L18;
        r5 = r8.uid;
    L18:
        com.yy.yylite.commonbase.hiido.i.O(r7.p("send_post_uid", String.valueOf(r5)));
    L19:
        if (r1 == r2) goto L23;
        r1 = r1 + 1;
        goto L7
    L23:
        return;
    L10:
        r4 = null;
        goto L11
    }

    public static /* synthetic */ void r(View r0) {
        s(r0);
    }

    private static final void s(View r1) {
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.CLOSE_FOLLOWING_RECENT_CREATE_PAGE);
    }

    public static final /* synthetic */ BaseAdapter u(FollowingCreateChannelPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ YYRecyclerView z(FollowingCreateChannelPage r0) {
        return r0.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
