package com.yy.hiyo.bbs.home.second;

import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import biz.CInfo;
import biz.PluginInfo;
import com.applovin.mediation.MaxErrorCodes;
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
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.recyclerview.BaseAdapter;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import net.ihago.bbs.srv.mgr.Channel;
import net.ihago.bbs.srv.mgr.GetOnlineChannelReq;
import net.ihago.bbs.srv.mgr.GetOnlineChannelRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FollowingPartyHeaderDetailPage extends YYLinearLayout {

    @NotNull
    public static final c g = null;

    @NotNull
    private final YYRecyclerView a;

    @NotNull
    private final SimpleTitleBar b;

    @NotNull
    private final CommonStatusLayout c;

    @NotNull
    private final SmartRefreshLayout d;

    @NotNull
    private BaseAdapter<Channel> f;

    public static final class FollowPartyHeaderDetailItemHolder extends com.yy.framework.core.ui.recyclerview.a<Channel> {

        @NotNull
        private final View b;

        @NotNull
        private final View c;

        @NotNull
        private final View d;

        @NotNull
        private final YYTextView f;

        @NotNull
        private final RoundImageView g;

        @NotNull
        private final RoundImageView h;

        @NotNull
        private final YYTextView i;

        @NotNull
        private final YYTextView j;

        @NotNull
        private final YYTextView k;

        @Nullable
        private Channel l;
        private int m;

        public FollowPartyHeaderDetailItemHolder(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemView");
            super(r3);
            View r0 = r3.findViewById(R.id.lfphdi_layout);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.lfphdi_layout)");
            this.b = r0;
            View r1 = r3.findViewById(R.id.lfphdi_type_logo);
            Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.lfphdi_type_logo)");
            this.c = r1;
            View r2 = r3.findViewById(R.id.lfphdi_bg_image);
            Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.lfphdi_bg_image)");
            this.d = r2;
            View r4 = r3.findViewById(R.id.lfphdi_type_text);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.lfphdi_type_text)");
            this.f = (YYTextView) r4;
            View r5 = r3.findViewById(R.id.lfphdi_avatar);
            Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.lfphdi_avatar)");
            this.g = (RoundImageView) r5;
            View r6 = r3.findViewById(R.id.lfphdi_logo);
            Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.lfphdi_logo)");
            this.h = (RoundImageView) r6;
            View r7 = r3.findViewById(R.id.lfphdi_name_one);
            Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.lfphdi_name_one)");
            this.i = (YYTextView) r7;
            View r8 = r3.findViewById(R.id.lfphdi_name_two);
            Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.lfphdi_name_two)");
            this.j = (YYTextView) r8;
            View r9 = r3.findViewById(R.id.lfphdi_count);
            Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.lfphdi_count)");
            this.k = (YYTextView) r9;
            r3.setOnClickListener(new t(this));
        }

        public static /* synthetic */ void w(FollowPartyHeaderDetailItemHolder r0, View r1) {
            x(r0, r1);
        }

        private static final void x(FollowPartyHeaderDetailItemHolder r4, View r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            EntryInfo r6 = new EntryInfo(FirstEntType.OTHER_ROOM_LIST, "12", "-1");
            Message r0 = Message.obtain();
            r0.what = com.yy.appbase.a.d.f;
            Channel r1 = r4.l;
            String r2 = null;
            if (r1 == null) goto L7;
            CInfo r3 = r1.cinfo;
            if (r3 == null) goto L7;
            String r7 = r3.cid;
        L8:
            EnterParam r8 = EnterParam.obtain(r7, 59);
            r8.joinChannel = true;
            r8.joinMemberFrom = "74";
            r8.entryInfo = r6;
            r8.entry = MaxErrorCodes.NO_FILL;
            r0.obj = r8;
            com.yy.framework.core.v.r().v(r0);
            com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "follow_top_channel_party_click");
            Channel r10 = r4.l;
            if (r10 == null) goto L13;
            CInfo r11 = r10.cinfo;
            if (r11 == null) goto L13;
            String r12 = r11.cid;
        L14:
            com.yy.yylite.commonbase.hiido.a r13 = r9.p("room_id", r12).p("num_id", String.valueOf(r4.m));
            Channel r14 = r4.l;
            if (r14 == null) goto L19;
            PluginInfo r15 = r14.plugin_info;
            if (r15 == null) goto L19;
            r2 = r15.pid;
        L19:
            com.yy.yylite.commonbase.hiido.i.O(r13.p("gid", r2).p("page", "FollowingPartyHeaderDetailWindow"));
            return;
        L13:
            r12 = null;
        L7:
            r7 = null;
            goto L8
        }

        public void A(int r9, @NotNull Channel r10) {
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
            this.m = r9;
            this.l = r10;
            this.j.setText(r10.cinfo.name);
            this.i.setText(r10.group_name);
            com.yy.base.imageloader.g.R(this.g, CommonExtensionsKt.C(r10.group_avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
            com.yy.base.imageloader.g.R(this.h, CommonExtensionsKt.C(r10.user.avatar, 80, 0, false, 6, null), R.drawable.icon_avatar_default_male);
            this.k.setText(String.valueOf(r10.onlines));
            Integer r11 = r10.plugin_info.type;
            Intrinsics.checkNotNullExpressionValue(r11, "data.plugin_info.type");
            if (ChannelDefine.e(r11.intValue()) == false) goto L6;
            this.f.setText(R.string.home_channel_game_title);
            this.b.setBackgroundResource(R.drawable.shape_follow_party_header_item_game);
            this.d.setBackgroundResource(R.drawable.bg_follow_party_header_item_game);
            this.c.setBackgroundResource(R.drawable.icon_follow_party_header_game);
            return;
        L6:
            Integer r12 = r10.plugin_info.type;
            boolean r0 = true;
            if (r12 == null) goto L13;
            if (r12.intValue() != 12) goto L13;
        L19:
            if (r0 == false) goto L23;
            this.f.setText(R.string.home_channel_ktv_title);
            this.b.setBackgroundResource(R.drawable.shape_follow_party_header_item_ktv);
            this.d.setBackgroundResource(R.drawable.bg_follow_party_header_item_ktv);
            View r13 = this.c;
            int r14 = R.drawable.icon_follow_party_header_ktv;
        L21:
            r13.setBackgroundResource(r14);
            return;
        L23:
            if (r12 == null) goto L29;
            if (r12.intValue() != 10) goto L29;
        L27:
            this.f.setText(R.string.home_channel_chat_title);
            this.b.setBackgroundResource(R.drawable.shape_follow_party_header_item_chat);
            this.d.setBackgroundResource(R.drawable.bg_follow_party_header_item_chat);
            this.c.setBackgroundResource(R.drawable.icon_follow_party_header_chat);
            return;
        L29:
            if (r12 == null) goto L35;
            if (r12.intValue() != 13) goto L35;
            this.f.setText(R.string.home_channel_date_title);
            this.b.setBackgroundResource(R.drawable.shape_follow_party_header_item_date);
            this.d.setBackgroundResource(R.drawable.bg_follow_party_header_item_date);
            r13 = this.c;
            r14 = R.drawable.icon_follow_party_header_date;
        L35:
            if (r12 == null) goto L41;
            if (r12.intValue() != 14) goto L41;
            this.f.setText(R.string.home_channel_live_title);
            this.b.setBackgroundResource(R.drawable.shape_follow_party_header_item_live);
            this.d.setBackgroundResource(R.drawable.bg_follow_party_header_item_live);
            r13 = this.c;
            r14 = R.drawable.icon_follow_party_header_live;
        L41:
            if (r12 == null) goto L27;
            if (r12.intValue() != 15) goto L27;
            this.f.setText(R.string.home_channel_multivideo_title);
            this.b.setBackgroundResource(R.drawable.shape_follow_party_header_item_live);
            this.d.setBackgroundResource(R.drawable.bg_follow_party_header_item_live);
            r13 = this.c;
            r14 = R.drawable.icon_follow_party_header_multivideo;
        L13:
            if (r12 != null) goto L16;
        L18:
            r0 = false;
            goto L19
        L16:
            if (r12.intValue() != 11) goto L18;
            goto L18
        }

        @Override // com.yy.framework.core.ui.recyclerview.a
        public /* bridge */ /* synthetic */ void v(int r1, Channel r2) {
            A(r1, r2);
        }

        @Nullable
        public final Channel y() {
            return this.l;
        }

        public final int z() {
            return this.m;
        }
    }

    public static final class a extends BaseAdapter<Channel> {
        a() {
            super(null, 1, null);
        }

        @Override // com.yy.framework.core.ui.recyclerview.BaseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int r3) {
            return getItem(r3).cinfo.cid.hashCode();
        }
    }

    public static final class b extends RecyclerView.q {
        final /* synthetic */ FollowingPartyHeaderDetailPage a;

        b(FollowingPartyHeaderDetailPage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            if (r3 != 0) goto L6;
            FollowingPartyHeaderDetailPage.E(this.a, r2);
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

    public static final class d extends com.yy.hiyo.proto.callback.k<GetOnlineChannelRes> {
        final /* synthetic */ FollowingPartyHeaderDetailPage g;

        d(FollowingPartyHeaderDetailPage r1) {
            this.g = r1;
        }

        public static /* synthetic */ void x(FollowingPartyHeaderDetailPage r0) {
            z(r0);
        }

        private static final void z(FollowingPartyHeaderDetailPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            FollowingPartyHeaderDetailPage.E(r1, FollowingPartyHeaderDetailPage.B(r1));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((GetOnlineChannelRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            FollowingPartyHeaderDetailPage.C(this.g).w();
            com.yy.base.logger.m.d("FollowingPartyHeaderDetailWindow", "refresh error " + r4 + ", " + r3, new Object[0]);
            FollowingPartyHeaderDetailPage.D(this.g).showError();
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((GetOnlineChannelRes) r1, r2, r4);
        }

        public void y(@NotNull GetOnlineChannelRes r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r5, "msgTip");
            super.w(r2, r3, r5);
            FollowingPartyHeaderDetailPage.C(this.g).w();
            if (q(r3) == false) goto L9;
            BaseAdapter r4 = FollowingPartyHeaderDetailPage.A(this.g);
            List<Channel> r6 = r2.channels;
            Intrinsics.checkNotNullExpressionValue(r6, "message.channels");
            r4.z(r6);
            if (r2.channels.isEmpty() == false) goto L7;
            FollowingPartyHeaderDetailPage.D(this.g).showNoData();
        L8:
            final FollowingPartyHeaderDetailPage r7 = this.g;
            com.yy.base.taskexecutor.u.X(new u(r7), 100);
            return;
        L7:
            FollowingPartyHeaderDetailPage.D(this.g).hideAllStatus();
            goto L8
        L9:
            com.yy.base.logger.m.d("FollowingPartyHeaderDetailWindow", "refresh rpc error: " + r3 + ", " + r5, new Object[0]);
            FollowingPartyHeaderDetailPage.D(this.g).showError();
        }
    }

    static {
        g = new c(null);
    }

    public FollowingPartyHeaderDetailPage(@Nullable Context r7) {
        super(r7);
        View.inflate(getContext(), R.layout.window_following_party_header_detail, this);
        View r8 = findViewById(R.id.wfphd_title);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.wfphd_title)");
        SimpleTitleBar r9 = (SimpleTitleBar) r8;
        this.b = r9;
        View r0 = findViewById(R.id.wfphd_list);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.wfphd_list)");
        YYRecyclerView r1 = (YYRecyclerView) r0;
        this.a = r1;
        View r2 = findViewById(R.id.wfphd_status);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.wfphd_status)");
        this.c = (CommonStatusLayout) r2;
        View r3 = findViewById(R.id.wfphd_refresh);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.wfphd_refresh)");
        SmartRefreshLayout r4 = (SmartRefreshLayout) r3;
        this.d = r4;
        r9.setLeftTitle(x0.k(R.string.parties_in_the_channel));
        r9.C3(R.drawable.icon_nav_back, new r());
        a r10 = new a();
        r10.setHasStableIds(true);
        this.f = r10;
        r10.y(0, R.layout.layout_follow_party_header_detail_item, FollowPartyHeaderDetailItemHolder.class);
        r1.setAdapter(this.f);
        r4.L(true);
        r4.K(false);
        r4.T(new s(this));
        r1.addOnScrollListener(new b(this));
        K();
    }

    public FollowingPartyHeaderDetailPage(@Nullable Context r6, @Nullable AttributeSet r7) {
        super(r6, r7);
        View.inflate(getContext(), R.layout.window_following_party_header_detail, this);
        View r8 = findViewById(R.id.wfphd_title);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.wfphd_title)");
        SimpleTitleBar r9 = (SimpleTitleBar) r8;
        this.b = r9;
        View r10 = findViewById(R.id.wfphd_list);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.wfphd_list)");
        YYRecyclerView r11 = (YYRecyclerView) r10;
        this.a = r11;
        View r0 = findViewById(R.id.wfphd_status);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.wfphd_status)");
        this.c = (CommonStatusLayout) r0;
        View r1 = findViewById(R.id.wfphd_refresh);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.wfphd_refresh)");
        SmartRefreshLayout r2 = (SmartRefreshLayout) r1;
        this.d = r2;
        r9.setLeftTitle(x0.k(R.string.parties_in_the_channel));
        r9.C3(R.drawable.icon_nav_back, new r());
        a r12 = new a();
        r12.setHasStableIds(true);
        this.f = r12;
        r12.y(0, R.layout.layout_follow_party_header_detail_item, FollowPartyHeaderDetailItemHolder.class);
        r11.setAdapter(this.f);
        r2.L(true);
        r2.K(false);
        r2.T(new s(this));
        r11.addOnScrollListener(new b(this));
        K();
    }

    public FollowingPartyHeaderDetailPage(@Nullable Context r5, @Nullable AttributeSet r6, int r7) {
        super(r5, r6, r7);
        View.inflate(getContext(), R.layout.window_following_party_header_detail, this);
        View r8 = findViewById(R.id.wfphd_title);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.wfphd_title)");
        SimpleTitleBar r9 = (SimpleTitleBar) r8;
        this.b = r9;
        View r10 = findViewById(R.id.wfphd_list);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.wfphd_list)");
        YYRecyclerView r11 = (YYRecyclerView) r10;
        this.a = r11;
        View r12 = findViewById(R.id.wfphd_status);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.wfphd_status)");
        this.c = (CommonStatusLayout) r12;
        View r13 = findViewById(R.id.wfphd_refresh);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.wfphd_refresh)");
        SmartRefreshLayout r14 = (SmartRefreshLayout) r13;
        this.d = r14;
        r9.setLeftTitle(x0.k(R.string.parties_in_the_channel));
        r9.C3(R.drawable.icon_nav_back, new r());
        a r15 = new a();
        r15.setHasStableIds(true);
        this.f = r15;
        r15.y(0, R.layout.layout_follow_party_header_detail_item, FollowPartyHeaderDetailItemHolder.class);
        r11.setAdapter(this.f);
        r14.L(true);
        r14.K(false);
        r14.T(new s(this));
        r11.addOnScrollListener(new b(this));
        K();
    }

    public static final /* synthetic */ BaseAdapter A(FollowingPartyHeaderDetailPage r0) {
        return r0.f;
    }

    public static final /* synthetic */ YYRecyclerView B(FollowingPartyHeaderDetailPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ SmartRefreshLayout C(FollowingPartyHeaderDetailPage r0) {
        return r0.d;
    }

    public static final /* synthetic */ CommonStatusLayout D(FollowingPartyHeaderDetailPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ void E(FollowingPartyHeaderDetailPage r0, RecyclerView r1) {
        r0.L(r1);
    }

    private final IntRange F(RecyclerView r6, IntRange r7) {
        int r0 = r7.d();
        int r1 = r7.e();
        int r3 = -1;
        if (r0 > r1) goto L14;
    L4:
        RecyclerView.a0 r4 = r6.findViewHolderForAdapterPosition(r0);
        if (r4 == null) goto L12;
        View r5 = r4.itemView;
        if (r5 == null) goto L12;
        if (J(r5) < 0.6f) goto L12;
    L15:
        int r2 = r7.d();
        int r8 = r7.e();
        if (r2 > r8) goto L27;
    L17:
        RecyclerView.a0 r9 = r6.findViewHolderForAdapterPosition(r8);
        if (r9 == null) goto L25;
        View r10 = r9.itemView;
        if (r10 == null) goto L25;
        if (J(r10) < 0.6f) goto L25;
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

    private final IntRange H(RecyclerView r4) {
        RecyclerView.m r0 = r4.getLayoutManager();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int r1 = ((LinearLayoutManager) r0).findFirstVisibleItemPosition();
        RecyclerView.m r2 = r4.getLayoutManager();
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        return F(r4, new IntRange(r1, ((LinearLayoutManager) r2).findLastVisibleItemPosition()));
    }

    private final float J(View r3) {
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

    private final void K() {
        GetOnlineChannelReq r0 = new GetOnlineChannelReq.Builder().build();
        com.yy.hiyo.proto.r.o().H(r0, new d(this));
    }

    private final void L(RecyclerView r8) {
        IntRange r0 = H(r8);
        com.yy.base.logger.m.l("DiscoverPeopleScrollHelper", "reportCurrentShowingUidList visiblePositions: " + r0, new Object[0]);
        if (r0.isEmpty() == false) goto L5;
        return;
    L5:
        int r1 = r0.d();
        int r2 = r0.e();
        if (r1 > r2) goto L27;
    L7:
        RecyclerView.a0 r3 = r8.findViewHolderForAdapterPosition(r1);
        String r4 = null;
        if ((r3 instanceof FollowPartyHeaderDetailItemHolder) == false) goto L10;
        FollowPartyHeaderDetailItemHolder r5 = (FollowPartyHeaderDetailItemHolder) r3;
    L11:
        if (r5 == null) goto L25;
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "follow_top_channel_party_show");
        Channel r7 = r5.y();
        if (r7 == null) goto L18;
        CInfo r9 = r7.cinfo;
        if (r9 == null) goto L18;
        String r10 = r9.cid;
    L19:
        com.yy.yylite.commonbase.hiido.a r11 = r6.p("room_id", r10).p("num_id", String.valueOf(r5.z()));
        Channel r12 = r5.y();
        if (r12 == null) goto L24;
        PluginInfo r13 = r12.plugin_info;
        if (r13 == null) goto L24;
        r4 = r13.pid;
    L24:
        com.yy.yylite.commonbase.hiido.i.O(r11.p("gid", r4).p("page", "FollowingPartyHeaderDetailWindow"));
    L18:
        r10 = null;
    L25:
        if (r1 == r2) goto L29;
        r1 = r1 + 1;
        goto L7
    L29:
        return;
    L10:
        r5 = null;
        goto L11
    }

    public static /* synthetic */ void r(FollowingPartyHeaderDetailPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void s(View r0) {
        u(r0);
    }

    private static final void u(View r1) {
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.CLOSE_FOLLOWING_PARTY_HEADER_PAGE);
    }

    private static final void z(FollowingPartyHeaderDetailPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.K();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
