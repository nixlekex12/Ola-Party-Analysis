package com.yy.hiyo.bbs.home.header;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import biz.CInfo;
import biz.ChannelCarouselType;
import biz.PluginInfo;
import biz.UserInfo;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.recyclerview.BaseAdapter;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.proto.r;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import com.yy.yylite.commonbase.hiido.i;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import net.ihago.bbs.srv.mgr.Channel;
import net.ihago.bbs.srv.mgr.EFollowNoticeType;
import net.ihago.bbs.srv.mgr.FollowNotice;
import net.ihago.bbs.srv.mgr.PullFollowNoticeReq;
import net.ihago.bbs.srv.mgr.PullFollowNoticeRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FollowActiveHeader extends YYLinearLayout {

    @NotNull
    public static final c d = null;

    @NotNull
    private final YYTextView a;

    @NotNull
    private final YYRecyclerView b;

    @NotNull
    private final BaseAdapter<FollowNotice> c;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.home.header.FollowActiveHeader$3, reason: invalid class name */
    static final class AnonymousClass3 extends Lambda implements Function1<View, Unit> {
        public static final AnonymousClass3 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass3();
        }

        AnonymousClass3() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View r1) {
            invoke2(r1);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(View r3) {
            v.r().a(com.yy.framework.core.d.OPEN_FOLLOWING_ACTIVE_HEADER_PAGE);
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "follow_top_module_more_click"));
        }
    }

    @SourceDebugExtension
    public static final class FollowActiveHeaderItemHolder extends com.yy.framework.core.ui.recyclerview.a<FollowNotice> {

        @NotNull
        private final YYSvgaImageView b;

        @NotNull
        private final View c;

        @NotNull
        private final RoundImageView d;

        @NotNull
        private final YYTextView f;

        @NotNull
        private final View g;

        @Nullable
        private FollowNotice h;
        private int i;
        private int j;

        public FollowActiveHeaderItemHolder(@NotNull View r9) {
            Intrinsics.checkNotNullParameter(r9, "itemView");
            super(r9);
            View r0 = r9.findViewById(R.id.view_channel_bg);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.view_channel_bg)");
            this.b = (YYSvgaImageView) r0;
            View r1 = r9.findViewById(R.id.lfahi_online);
            Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.lfahi_online)");
            this.c = r1;
            View r2 = r9.findViewById(R.id.lfahi_logo);
            Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.lfahi_logo)");
            this.d = (RoundImageView) r2;
            View r3 = r9.findViewById(R.id.lfahi_name);
            Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.lfahi_name)");
            this.f = (YYTextView) r3;
            View r4 = r9.findViewById(R.id.lfahi_game_icon);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.lfahi_game_icon)");
            this.g = r4;
            k.k(r9, 0, new AnonymousClass1(this), 1, null);
        }

        private final boolean A(int r2) {
            if (r2 != ChannelCarouselType.CCT_OFFICIAL.getValue()) goto L5;
            return true;
        L5:
            return false;
        }

        private final boolean B(int r2) {
            if (r2 != ChannelCarouselType.CCT_UNION.getValue()) goto L5;
            return true;
        L5:
            return false;
        }

        private final boolean z(int r2) {
            if (A(r2) == false) goto L5;
        L8:
            return true;
        L5:
            if (B(r2) == true) goto L8;
            return false;
        }

        public void C(int r5, @NotNull FollowNotice r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
            this.i = r5;
            this.h = r6;
            Integer r7 = r6.data_type;
            int r0 = EFollowNoticeType.ChannelFollow.getValue();
            String r1 = "";
            if (r7 != null) goto L6;
        L10:
            String r8 = "";
        L12:
            if (TextUtils.isEmpty(r1) == false) goto L15;
            r1 = r6.user.avatar;
            Intrinsics.checkNotNullExpressionValue(r1, "data.user.avatar");
        L15:
            if (TextUtils.isEmpty(r8) == false) goto L17;
            r8 = r6.user.nick;
            Intrinsics.checkNotNullExpressionValue(r8, "data.user.nick");
        L17:
            g.R(this.d, r1 + x1.s(75), R.drawable.icon_avatar_default_female);
            this.f.setText(r8);
            DyResLoader r9 = DyResLoader.a;
            YYSvgaImageView r2 = this.b;
            com.yy.hiyo.dyres.inner.d r3 = e1.t;
            Intrinsics.checkNotNullExpressionValue(r3, "svga_follow_live");
            boolean r4 = true;
            r9.m(r2, r3, true);
            if (CommonExtensionsKt.k(r6.game.name) == false) goto L21;
            this.j = 3;
            this.g.setVisibility(0);
            k.E(this.b);
        L20:
            this.c.setVisibility(8);
            return;
        L21:
            this.g.setVisibility(8);
            this.j = 1;
            k.E(this.b);
            Integer r10 = r6.channel.cinfo.carousel_type;
            Intrinsics.checkNotNullExpressionValue(r10, "data.channel.cinfo.carousel_type");
            if (B(r10.intValue()) == false) goto L24;
        L23:
            k.Y(this.b);
        L36:
            boolean r11 = false;
        L37:
            if (r11 == true) goto L20;
            if (this.b.getVisibility() == 0) goto L43;
            r4 = false;
        L43:
            if (r4 == true) goto L20;
            Integer r12 = r6.data_type;
            int r13 = EFollowNoticeType.TodayOnline.getValue();
            if (r12 != null) goto L48;
        L50:
            this.j = 4;
            this.c.setVisibility(0);
            return;
        L48:
            if (r12.intValue() != r13) goto L50;
            this.j = 5;
            goto L20
        L24:
            Integer r14 = r6.channel.cinfo.carousel_type;
            Intrinsics.checkNotNullExpressionValue(r14, "data.channel.cinfo.carousel_type");
            if (A(r14.intValue()) == true) goto L23;
            Boolean r15 = r6.channel.isRadio;
            Intrinsics.checkNotNullExpressionValue(r15, "data.channel.isRadio");
            if (r15.booleanValue() == false) goto L30;
            this.j = 2;
            goto L23
        L30:
            Integer r16 = r6.channel.plugin_info.type;
            Intrinsics.checkNotNullExpressionValue(r16, "data.channel.plugin_info.type");
            if (ChannelDefine.e(r16.intValue()) == false) goto L34;
            k.Y(this.b);
            r11 = true;
            goto L37
        L34:
            if (CommonExtensionsKt.k(r6.channel.cinfo.name) == false) goto L36;
        L6:
            if (r7.intValue() != r0) goto L10;
            Integer r17 = r6.channel.cinfo.carousel_type;
            Intrinsics.checkNotNullExpressionValue(r17, "data.channel.cinfo.carousel_type");
            if (z(r17.intValue()) == false) goto L10;
            r1 = r6.channel.cinfo.room_avatar;
            Intrinsics.checkNotNullExpressionValue(r1, "data.channel.cinfo.room_avatar");
            r8 = r6.channel.cinfo.name;
            Intrinsics.checkNotNullExpressionValue(r8, "data.channel.cinfo.name");
            goto L12
        }

        @Override // com.yy.framework.core.ui.recyclerview.a
        public /* bridge */ /* synthetic */ void v(int r1, FollowNotice r2) {
            C(r1, r2);
        }

        @Nullable
        public final FollowNotice w() {
            return this.h;
        }

        public final int x() {
            return this.i;
        }

        public final int y() {
            return this.j;
        }
    }

    public static final class a extends BaseAdapter<FollowNotice> {
        a() {
            super(null, 1, null);
        }

        @Override // com.yy.framework.core.ui.recyclerview.BaseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int r3) {
            Long r4 = getItem(r3).user.uid;
            Intrinsics.checkNotNullExpressionValue(r4, "getItem(position).user.uid");
            return r4.longValue();
        }
    }

    public static final class b extends RecyclerView.q {
        final /* synthetic */ FollowActiveHeader a;

        b(FollowActiveHeader r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            if (r3 != 0) goto L6;
            FollowActiveHeader.z(this.a, r2);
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

    public static final class d extends com.yy.hiyo.proto.callback.k<PullFollowNoticeRes> {
        final /* synthetic */ FollowActiveHeader g;

        d(FollowActiveHeader r1) {
            this.g = r1;
        }

        public static /* synthetic */ void x(FollowActiveHeader r0) {
            z(r0);
        }

        private static final void z(FollowActiveHeader r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            FollowActiveHeader.z(r1, FollowActiveHeader.s(r1));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((PullFollowNoticeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            m.d("FollowActiveHeader", "refresh error " + r4 + ", " + r3, new Object[0]);
            this.g.setVisibility(8);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((PullFollowNoticeRes) r1, r2, r4);
        }

        public void y(@NotNull PullFollowNoticeRes r4, long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r7, "msgTip");
            super.w(r4, r5, r7);
            if (q(r5) == false) goto L9;
            BaseAdapter r6 = FollowActiveHeader.r(this.g);
            List<FollowNotice> r8 = r4.users;
            Intrinsics.checkNotNullExpressionValue(r8, "message.users");
            r6.z(r8);
            if (r4.users.isEmpty() == false) goto L7;
            this.g.setVisibility(8);
        L8:
            final FollowActiveHeader r9 = this.g;
            u.X(new com.yy.hiyo.bbs.home.header.a(r9), 100);
            return;
        L7:
            this.g.setVisibility(0);
            FollowActiveHeader.u(this.g).setText(x0.l(R.string.active_today_format, new Object[]{String.valueOf(r4.users.size())}));
            goto L8
        L9:
            m.d("FollowActiveHeader", "refresh rpc error: " + r5 + ", " + r7, new Object[0]);
            this.g.setVisibility(8);
        }
    }

    static {
        d = new c(null);
    }

    public FollowActiveHeader(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8);
        setVisibility(8);
        View.inflate(getContext(), R.layout.layout_follow_active_header, this);
        View r9 = findViewById(R.id.lfah_title);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.lfah_title)");
        this.a = (YYTextView) r9;
        View r10 = findViewById(R.id.lfah_list);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.lfah_list)");
        YYRecyclerView r11 = (YYRecyclerView) r10;
        this.b = r11;
        a r0 = new a();
        r0.setHasStableIds(true);
        this.c = r0;
        r0.y(0, R.layout.layout_follow_active_header_item, FollowActiveHeaderItemHolder.class);
        r11.setAdapter(r0);
        k.k(findViewById(R.id.lfah_more), 0, AnonymousClass3.INSTANCE, 1, null);
        r11.addOnScrollListener(new b(this));
        D();
    }

    public FollowActiveHeader(@NotNull Context r7, @NotNull AttributeSet r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "attrs");
        super(r7, r8);
        setVisibility(8);
        View.inflate(getContext(), R.layout.layout_follow_active_header, this);
        View r9 = findViewById(R.id.lfah_title);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.lfah_title)");
        this.a = (YYTextView) r9;
        View r10 = findViewById(R.id.lfah_list);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.lfah_list)");
        YYRecyclerView r11 = (YYRecyclerView) r10;
        this.b = r11;
        a r12 = new a();
        r12.setHasStableIds(true);
        this.c = r12;
        r12.y(0, R.layout.layout_follow_active_header_item, FollowActiveHeaderItemHolder.class);
        r11.setAdapter(r12);
        k.k(findViewById(R.id.lfah_more), 0, AnonymousClass3.INSTANCE, 1, null);
        r11.addOnScrollListener(new b(this));
        D();
    }

    public FollowActiveHeader(@NotNull Context r7, @NotNull AttributeSet r8, int r9) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "attrs");
        super(r7, r8, r9);
        setVisibility(8);
        View.inflate(getContext(), R.layout.layout_follow_active_header, this);
        View r10 = findViewById(R.id.lfah_title);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.lfah_title)");
        this.a = (YYTextView) r10;
        View r11 = findViewById(R.id.lfah_list);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.lfah_list)");
        YYRecyclerView r12 = (YYRecyclerView) r11;
        this.b = r12;
        a r13 = new a();
        r13.setHasStableIds(true);
        this.c = r13;
        r13.y(0, R.layout.layout_follow_active_header_item, FollowActiveHeaderItemHolder.class);
        r12.setAdapter(r13);
        k.k(findViewById(R.id.lfah_more), 0, AnonymousClass3.INSTANCE, 1, null);
        r12.addOnScrollListener(new b(this));
        D();
    }

    private final IntRange A(RecyclerView r6, IntRange r7) {
        int r0 = r7.d();
        int r1 = r7.e();
        int r3 = -1;
        if (r0 > r1) goto L14;
    L4:
        RecyclerView.a0 r4 = r6.findViewHolderForAdapterPosition(r0);
        if (r4 == null) goto L12;
        View r5 = r4.itemView;
        if (r5 == null) goto L12;
        if (C(r5) < 0.6f) goto L12;
    L15:
        int r2 = r7.d();
        int r8 = r7.e();
        if (r2 > r8) goto L27;
    L17:
        RecyclerView.a0 r9 = r6.findViewHolderForAdapterPosition(r8);
        if (r9 == null) goto L25;
        View r10 = r9.itemView;
        if (r10 == null) goto L25;
        if (C(r10) < 0.6f) goto L25;
        r3 = r8;
    L25:
        if (r8 == r2) goto L27;
        r8 = r8 - 1;
    L27:
        m.l("DiscoverPeopleScrollHelper", "filterInvalidRange startPosition: " + r0 + ", endPosition : " + r3, new Object[0]);
        return new IntRange(r0, r3);
    L12:
        if (r0 == r1) goto L14;
        r0 = r0 + 1;
    L14:
        r0 = -1;
        goto L15
    }

    private final IntRange B(RecyclerView r4) {
        RecyclerView.m r0 = r4.getLayoutManager();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int r1 = ((LinearLayoutManager) r0).findFirstVisibleItemPosition();
        RecyclerView.m r2 = r4.getLayoutManager();
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        return A(r4, new IntRange(r1, ((LinearLayoutManager) r2).findLastVisibleItemPosition()));
    }

    private final float C(View r3) {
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

    private final void E(RecyclerView r8) {
        IntRange r0 = B(r8);
        m.l("DiscoverPeopleScrollHelper", "reportCurrentShowingUidList visiblePositions: " + r0, new Object[0]);
        if (r0.isEmpty() == false) goto L5;
        return;
    L5:
        int r1 = r0.d();
        int r2 = r0.e();
        if (r1 > r2) goto L37;
    L7:
        RecyclerView.a0 r3 = r8.findViewHolderForAdapterPosition(r1);
        Long r4 = null;
        if ((r3 instanceof FollowActiveHeaderItemHolder) == false) goto L10;
        FollowActiveHeaderItemHolder r5 = (FollowActiveHeaderItemHolder) r3;
    L11:
        if (r5 == null) goto L35;
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "follow_top_module_poster_show").p("user_status", String.valueOf(r5.y())).p("num_id", String.valueOf(r5.x()));
        FollowNotice r7 = r5.w();
        if (r7 == null) goto L20;
        Channel r9 = r7.channel;
        if (r9 == null) goto L20;
        CInfo r10 = r9.cinfo;
        if (r10 == null) goto L20;
        String r11 = r10.cid;
    L21:
        com.yy.yylite.commonbase.hiido.a r12 = r6.p("room_id", r11);
        FollowNotice r13 = r5.w();
        if (r13 == null) goto L28;
        Channel r14 = r13.channel;
        if (r14 == null) goto L28;
        PluginInfo r15 = r14.plugin_info;
        if (r15 == null) goto L28;
        String r16 = r15.pid;
    L29:
        com.yy.yylite.commonbase.hiido.a r17 = r12.p("gid", r16).p("page", "NewDiscoveryFollowPage");
        FollowNotice r18 = r5.w();
        if (r18 == null) goto L34;
        UserInfo r19 = r18.user;
        if (r19 == null) goto L34;
        r4 = r19.uid;
    L34:
        i.O(r17.p("send_post_uid", String.valueOf(r4)));
    L28:
        r16 = null;
    L20:
        r11 = null;
    L35:
        if (r1 == r2) goto L39;
        r1 = r1 + 1;
        goto L7
    L39:
        return;
    L10:
        r5 = null;
        goto L11
    }

    public static final /* synthetic */ BaseAdapter r(FollowActiveHeader r0) {
        return r0.c;
    }

    public static final /* synthetic */ YYRecyclerView s(FollowActiveHeader r0) {
        return r0.b;
    }

    public static final /* synthetic */ YYTextView u(FollowActiveHeader r0) {
        return r0.a;
    }

    public static final /* synthetic */ void z(FollowActiveHeader r0, RecyclerView r1) {
        r0.E(r1);
    }

    public final void D() {
        PullFollowNoticeReq r0 = new PullFollowNoticeReq.Builder().build();
        r.o().H(r0, new d(this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
