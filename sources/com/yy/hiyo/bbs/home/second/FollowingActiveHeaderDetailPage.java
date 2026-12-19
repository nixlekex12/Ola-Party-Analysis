package com.yy.hiyo.bbs.home.second;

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
import com.opensource.svgaplayer.z;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.recyclerview.BaseAdapter;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import net.ihago.bbs.srv.mgr.Channel;
import net.ihago.bbs.srv.mgr.EFollowNoticeType;
import net.ihago.bbs.srv.mgr.FollowNotice;
import net.ihago.bbs.srv.mgr.PullFollowNoticeReq;
import net.ihago.bbs.srv.mgr.PullFollowNoticeRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FollowingActiveHeaderDetailPage extends YYLinearLayout {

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
    private BaseAdapter<FollowNotice> f;

    public static final class FollowActiveHeaderDetailItemHolder extends com.yy.framework.core.ui.recyclerview.a<FollowNotice> {

        @NotNull
        private final RoundImageView b;

        @NotNull
        private final View c;

        @NotNull
        private final View d;

        @NotNull
        private final View f;

        @NotNull
        private final YYSvgaImageView g;

        @NotNull
        private final View h;

        @NotNull
        private final YYTextView i;

        @NotNull
        private final YYTextView j;

        @NotNull
        private final YYTextView k;

        @NotNull
        private final View l;

        @NotNull
        private final View m;

        @NotNull
        private final YYTextView n;

        @NotNull
        private final View o;

        @Nullable
        private FollowNotice p;

        @NotNull
        private final com.yy.base.event.kvo.helper.a q;
        private int r;
        private int s;

        public static final class a implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ FollowActiveHeaderDetailItemHolder a;

            a(FollowActiveHeaderDetailItemHolder r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(@NotNull Exception r2) {
                Intrinsics.checkNotNullParameter(r2, "e");
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(@NotNull z r2) {
                Intrinsics.checkNotNullParameter(r2, "svgaVideoEntity");
                if (Intrinsics.c(FollowActiveHeaderDetailItemHolder.w(this.a).getTag(), this.a.x()) == false) goto L6;
                FollowActiveHeaderDetailItemHolder.w(this.a).setVisibility(0);
                FollowActiveHeaderDetailItemHolder.w(this.a).A();
                return;
            }
        }

        public FollowActiveHeaderDetailItemHolder(@NotNull View r8) {
            Intrinsics.checkNotNullParameter(r8, "itemView");
            super(r8);
            View r0 = r8.findViewById(R.id.lfahdi_logo);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.lfahdi_logo)");
            this.b = (RoundImageView) r0;
            View r1 = r8.findViewById(R.id.lfahdi_logo_game_bg);
            Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.lfahdi_logo_game_bg)");
            this.c = r1;
            View r2 = r8.findViewById(R.id.lfahdi_online);
            Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.lfahdi_online)");
            this.d = r2;
            View r3 = r8.findViewById(R.id.lfahdi_game_icon);
            Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.lfahdi_game_icon)");
            this.f = r3;
            View r4 = r8.findViewById(R.id.lfahdi_logo_svga);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.lfahdi_logo_svga)");
            this.g = (YYSvgaImageView) r4;
            View r5 = r8.findViewById(R.id.lfahdi_friends);
            Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.lfahdi_friends)");
            this.h = r5;
            View r6 = r8.findViewById(R.id.lfahdi_name);
            Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.lfahdi_name)");
            this.i = (YYTextView) r6;
            View r7 = r8.findViewById(R.id.lfahdi_content);
            Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.lfahdi_content)");
            this.j = (YYTextView) r7;
            View r9 = r8.findViewById(R.id.lfahdi_count);
            Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.lfahdi_count)");
            this.k = (YYTextView) r9;
            View r10 = r8.findViewById(R.id.lfahdi_count_icon);
            Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.lfahdi_count_icon)");
            this.l = r10;
            View r11 = r8.findViewById(R.id.lfahdi_type_layout);
            Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.lfahdi_type_layout)");
            this.m = r11;
            View r12 = r8.findViewById(R.id.lfahdi_type_text);
            Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.lfahdi_type_text)");
            this.n = (YYTextView) r12;
            View r13 = r8.findViewById(R.id.lfahdi_type_icon);
            Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.lfahdi_type_icon)");
            this.o = r13;
            this.q = new com.yy.base.event.kvo.helper.a(this);
            com.yy.weight.extensions.k.k(r8, 0, new AnonymousClass1(this), 1, null);
        }

        private final boolean A(int r2) {
            if (B(r2) == false) goto L5;
        L8:
            return true;
        L5:
            if (C(r2) == true) goto L8;
            return false;
        }

        private final boolean B(int r2) {
            if (r2 != ChannelCarouselType.CCT_OFFICIAL.getValue()) goto L5;
            return true;
        L5:
            return false;
        }

        private final boolean C(int r2) {
            if (r2 != ChannelCarouselType.CCT_UNION.getValue()) goto L5;
            return true;
        L5:
            return false;
        }

        public static final /* synthetic */ YYSvgaImageView w(FollowActiveHeaderDetailItemHolder r0) {
            return r0.g;
        }

        public void D(int r11, @NotNull FollowNotice r12) {
            Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
            this.r = r11;
            this.p = r12;
            Integer r13 = r12.data_type;
            int r1 = EFollowNoticeType.ChannelFollow.getValue();
            if (r13 != null) goto L6;
        L10:
            String r14 = "";
            String r2 = r14;
        L12:
            if (TextUtils.isEmpty(r14) == false) goto L15;
            r14 = r12.user.avatar;
            Intrinsics.checkNotNullExpressionValue(r14, "data.user.avatar");
        L15:
            if (TextUtils.isEmpty(r2) == false) goto L17;
            r2 = r12.user.nick;
            Intrinsics.checkNotNullExpressionValue(r2, "data.user.nick");
        L17:
            com.yy.base.imageloader.g.R(this.b, r14 + x1.s(75), R.drawable.icon_avatar_default_female);
            this.i.setText(r2);
            boolean r3 = true;
            String r4 = null;
            if (CommonExtensionsKt.k(r12.game.name) == false) goto L21;
            this.s = 3;
            this.f.setVisibility(0);
            this.c.setVisibility(8);
            this.g.setTag(null);
            this.g.setVisibility(8);
            this.m.setVisibility(8);
            this.k.setText("");
            this.l.setVisibility(8);
            this.d.setVisibility(8);
            YYTextView r15 = this.j;
            String r0 = x0.l(R.string.title_playing_game, new Object[]{r12.game.name});
        L20:
            r15.setText(r0);
        L150:
            com.yy.base.event.kvo.helper.a r16 = this.q;
            com.yy.hiyo.relation.base.a r5 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
            Long r17 = r12.user.uid;
            Intrinsics.checkNotNullExpressionValue(r17, "data.user.uid");
            r16.d(r5.zE(r17.longValue()));
            return;
        L21:
            this.f.setVisibility(8);
            this.s = 1;
            Integer r18 = r12.channel.cinfo.carousel_type;
            Intrinsics.checkNotNullExpressionValue(r18, "data.channel.cinfo.carousel_type");
            if (C(r18.intValue()) == false) goto L25;
            com.yy.hiyo.dyres.inner.d r19 = e1.j;
        L24:
            boolean r8 = false;
        L62:
            if (r8 == false) goto L68;
            this.c.setVisibility(0);
            this.k.setText(String.valueOf(r12.channel.onlines));
            this.l.setVisibility(0);
            YYTextView r110 = this.j;
            if (TextUtils.isEmpty(r12.channel.group_name) == false) goto L66;
            String r6 = r12.channel.cinfo.name;
        L67:
            r110.setText(r6);
            this.d.setVisibility(8);
        L83:
            Integer r111 = r12.channel.cinfo.carousel_type;
            Intrinsics.checkNotNullExpressionValue(r111, "data.channel.cinfo.carousel_type");
            if (A(r111.intValue()) == false) goto L88;
            this.s = 2;
            this.m.setBackgroundResource(R.drawable.shape_active_header_detail_showroom);
            this.m.setVisibility(0);
            this.o.setVisibility(8);
            r15 = this.n;
            int r7 = R.string.text_active_detail_show_room;
        L86:
            r0 = x0.k(r7);
            goto L20
        L88:
            if (Intrinsics.c(r12.channel.plugin_info.pid, "MLBB") == false) goto L97;
            this.m.setBackgroundResource(R.drawable.shape_active_header_detail_mlbb);
            this.m.setVisibility(0);
            this.o.setVisibility(0);
            this.o.setBackgroundResource(R.drawable.icon_follow_active_header_detail_mlbb);
            YYTextView r112 = this.n;
            c0 r9 = ServiceManagerProxy.d();
            if (r9 == null) goto L96;
            com.yy.hiyo.game.service.i r10 = (com.yy.hiyo.game.service.i) r9.U(com.yy.hiyo.game.service.i.class);
            if (r10 == null) goto L96;
            GameInfo r20 = r10.getGameInfoByGid("MLBB");
            if (r20 == null) goto L96;
        L95:
            r4 = r20.getGname();
        L96:
            r112.setText(r4);
            goto L150
        L97:
            Integer r113 = r12.channel.plugin_info.type;
            Intrinsics.checkNotNullExpressionValue(r113, "data.channel.plugin_info.type");
            if (ChannelDefine.e(r113.intValue()) == false) goto L109;
            this.m.setVisibility(0);
            this.o.setVisibility(0);
            this.m.setBackground(f.c());
            this.o.setBackgroundResource(R.drawable.icon_follow_active_header_detail_game);
            if (Intrinsics.c(r12.channel.plugin_info.pid, "wangguojizhan_yuyinfang") == false) goto L108;
            r112 = this.n;
            c0 r21 = ServiceManagerProxy.d();
            if (r21 == null) goto L96;
            com.yy.hiyo.game.service.i r22 = (com.yy.hiyo.game.service.i) r21.U(com.yy.hiyo.game.service.i.class);
            if (r22 == null) goto L96;
            r20 = r22.getGameInfoByGid("wangguojizhan_yuyinfang");
            if (r20 == null) goto L96;
        L108:
            r15 = this.n;
            r7 = R.string.home_channel_game_title;
            goto L86
        L109:
            Integer r114 = r12.channel.plugin_info.type;
            if (r114 == null) goto L116;
            if (r114.intValue() != 12) goto L116;
        L122:
            if (r3 == false) goto L126;
            this.m.setVisibility(0);
            this.o.setVisibility(0);
            this.m.setBackground(f.d());
            this.n.setText(x0.k(R.string.home_channel_ktv_title));
            View r115 = this.o;
            int r23 = R.drawable.icon_follow_active_header_detail_ktv;
        L124:
            r115.setBackgroundResource(r23);
            goto L150
        L126:
            if (r114 == null) goto L132;
            if (r114.intValue() != 10) goto L132;
            this.m.setVisibility(0);
            this.o.setVisibility(0);
            this.m.setBackground(f.a());
            this.n.setText(x0.k(R.string.home_channel_chat_title));
            r115 = this.o;
            r23 = R.drawable.icon_follow_active_header_detail_chat;
        L132:
            if (r114 == null) goto L138;
            if (r114.intValue() != 13) goto L138;
            this.m.setVisibility(0);
            this.o.setVisibility(0);
            this.m.setBackground(f.b());
            this.n.setText(x0.k(R.string.home_channel_date_title));
            r115 = this.o;
            r23 = R.drawable.icon_follow_active_header_detail_date;
        L138:
            if (r114 == null) goto L144;
            if (r114.intValue() != 14) goto L144;
            this.m.setVisibility(0);
            this.o.setVisibility(0);
            this.m.setBackground(f.e());
            this.n.setText(x0.k(R.string.home_channel_live_title));
            r115 = this.o;
            r23 = R.drawable.icon_follow_active_header_detail_live;
        L144:
            if (r114 != null) goto L147;
        L149:
            this.m.setVisibility(8);
            goto L150
        L147:
            if (r114.intValue() != 15) goto L149;
            this.m.setVisibility(0);
            this.o.setVisibility(0);
            this.m.setBackground(f.f());
            this.n.setText(x0.k(R.string.home_channel_multivideo_title));
            r115 = this.o;
            r23 = R.drawable.icon_follow_active_header_detail_multivideo;
        L116:
            if (r114 != null) goto L119;
        L121:
            r3 = false;
            goto L122
        L119:
            if (r114.intValue() != 11) goto L121;
        L66:
            r6 = r12.channel.group_name;
            goto L67
        L68:
            this.c.setVisibility(8);
            if (r19 != null) goto L78;
            this.g.setTag(null);
            this.g.setVisibility(8);
            this.k.setText("");
            this.l.setVisibility(8);
            Integer r116 = r12.data_type;
            int r24 = EFollowNoticeType.TodayOnline.getValue();
            if (r116 != null) goto L74;
        L76:
            this.s = 4;
            this.d.setVisibility(0);
            YYTextView r117 = this.j;
            String r25 = x0.k(R.string.follow_title_quick_join_chat);
        L77:
            r117.setText(r25);
            goto L83
        L74:
            if (r116.intValue() != r24) goto L76;
            this.s = 5;
            this.d.setVisibility(8);
            r117 = this.j;
            r25 = com.yy.hiyo.bbs.base.f.a.d(r12.user.last_login_time);
            goto L77
        L78:
            this.d.setVisibility(8);
            this.g.setTag(this.p);
            this.g.setVisibility(0);
            this.k.setText(String.valueOf(r12.channel.onlines));
            this.l.setVisibility(0);
            YYTextView r26 = this.j;
            if (TextUtils.isEmpty(r12.channel.group_name) == false) goto L81;
            String r27 = r12.channel.cinfo.name;
        L82:
            r26.setText(r27);
            DyResLoader.a.k(this.g, r19, new a(this));
            goto L83
        L81:
            r27 = r12.channel.group_name;
            goto L82
        L25:
            Integer r118 = r12.channel.cinfo.carousel_type;
            Intrinsics.checkNotNullExpressionValue(r118, "data.channel.cinfo.carousel_type");
            if (B(r118.intValue()) == false) goto L28;
            r19 = e1.i;
            goto L24
        L28:
            Boolean r119 = r12.channel.isRadio;
            Intrinsics.checkNotNullExpressionValue(r119, "data.channel.isRadio");
            if (r119.booleanValue() == false) goto L31;
            this.s = 2;
            r19 = com.yy.hiyo.channel.base.h.d;
            goto L24
        L31:
            Integer r120 = r12.channel.plugin_info.type;
            if (r120 != null) goto L35;
        L36:
            Integer r121 = r12.channel.plugin_info.type;
            if (r121 != null) goto L40;
        L41:
            Integer r122 = r12.channel.plugin_info.type;
            if (r122 != null) goto L45;
        L46:
            Integer r123 = r12.channel.plugin_info.type;
            if (r123 != null) goto L50;
        L51:
            Integer r124 = r12.channel.plugin_info.type;
            if (r124 == null) goto L58;
            if (r124.intValue() != 400) goto L58;
        L61:
            r19 = null;
            r8 = true;
        L58:
            if (CommonExtensionsKt.k(r12.channel.cinfo.name) == false) goto L60;
            r19 = com.yy.hiyo.channel.base.h.c;
            goto L24
        L60:
            r19 = null;
            goto L24
        L50:
            if (r123.intValue() == 101) goto L61;
        L45:
            if (r122.intValue() == 300) goto L61;
        L40:
            if (r121.intValue() == 200) goto L61;
        L35:
            if (r120.intValue() == 100) goto L61;
        L6:
            if (r13.intValue() != r1) goto L10;
            Integer r125 = r12.channel.cinfo.carousel_type;
            Intrinsics.checkNotNullExpressionValue(r125, "data.channel.cinfo.carousel_type");
            if (A(r125.intValue()) == false) goto L10;
            r14 = r12.channel.cinfo.room_avatar;
            Intrinsics.checkNotNullExpressionValue(r14, "data.channel.cinfo.room_avatar");
            r2 = r12.channel.cinfo.name;
            Intrinsics.checkNotNullExpressionValue(r2, "data.channel.cinfo.name");
            goto L12
        }

        @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
        public final void onRelation(@NotNull com.yy.base.event.kvo.b r2) {
            Intrinsics.checkNotNullParameter(r2, "eventIntent");
            if (((Relation) r2.o()) != Relation.FRIEND) goto L5;
            View r3 = this.h;
            int r0 = 0;
        L6:
            r3.setVisibility(r0);
            return;
        L5:
            r3 = this.h;
            r0 = 8;
            goto L6
        }

        @Override // com.yy.framework.core.ui.recyclerview.a
        public /* bridge */ /* synthetic */ void v(int r1, FollowNotice r2) {
            D(r1, r2);
        }

        @Nullable
        public final FollowNotice x() {
            return this.p;
        }

        public final int y() {
            return this.r;
        }

        public final int z() {
            return this.s;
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
        final /* synthetic */ FollowingActiveHeaderDetailPage a;

        b(FollowingActiveHeaderDetailPage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            if (r3 != 0) goto L6;
            FollowingActiveHeaderDetailPage.F(this.a, r2);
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
        final /* synthetic */ FollowingActiveHeaderDetailPage g;

        d(FollowingActiveHeaderDetailPage r1) {
            this.g = r1;
        }

        public static /* synthetic */ void x(FollowingActiveHeaderDetailPage r0) {
            z(r0);
        }

        private static final void z(FollowingActiveHeaderDetailPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            FollowingActiveHeaderDetailPage.F(r1, FollowingActiveHeaderDetailPage.B(r1));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((PullFollowNoticeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            FollowingActiveHeaderDetailPage.C(this.g).w();
            com.yy.base.logger.m.d("FollowingActiveHeaderDetailPage", "refresh error " + r4 + ", " + r3, new Object[0]);
            FollowingActiveHeaderDetailPage.D(this.g).showError();
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((PullFollowNoticeRes) r1, r2, r4);
        }

        public void y(@NotNull PullFollowNoticeRes r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r5, "msgTip");
            super.w(r2, r3, r5);
            if (q(r3) == true) goto L5;
            FollowingActiveHeaderDetailPage.C(this.g).w();
            com.yy.base.logger.m.d("FollowingActiveHeaderDetailPage", "refresh rpc error: " + r3 + ", " + r5, new Object[0]);
            FollowingActiveHeaderDetailPage.D(this.g).showError();
            return;
        L5:
            if (r2.ids.isEmpty() == false) goto L7;
        L10:
            FollowingActiveHeaderDetailPage.C(this.g).w();
            BaseAdapter r4 = FollowingActiveHeaderDetailPage.A(this.g);
            List<FollowNotice> r6 = r2.users;
            Intrinsics.checkNotNullExpressionValue(r6, "message.users");
            r4.z(r6);
            if (r2.users.isEmpty() == false) goto L13;
            FollowingActiveHeaderDetailPage.D(this.g).showNoData();
        L14:
            final FollowingActiveHeaderDetailPage r7 = this.g;
            com.yy.base.taskexecutor.u.X(new com.yy.hiyo.bbs.home.second.d(r7), 100);
            return;
        L13:
            FollowingActiveHeaderDetailPage.D(this.g).hideAllStatus();
            goto L14
        L7:
            if (r2.users.size() == r2.ids.size()) goto L10;
            FollowingActiveHeaderDetailPage r8 = this.g;
            List<String> r9 = r2.ids;
            Intrinsics.checkNotNullExpressionValue(r9, "message.ids");
            FollowingActiveHeaderDetailPage.E(r8, r9, new ArrayList());
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.k<PullFollowNoticeRes> {
        final /* synthetic */ AtomicInteger g;
        final /* synthetic */ AtomicBoolean h;
        final /* synthetic */ List<FollowNotice> i;
        final /* synthetic */ FollowingActiveHeaderDetailPage j;

        e(AtomicInteger r1, AtomicBoolean r2, List<FollowNotice> r3, FollowingActiveHeaderDetailPage r4) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.j = r4;
        }

        public static /* synthetic */ void x(FollowingActiveHeaderDetailPage r0) {
            z(r0);
        }

        private static final void z(FollowingActiveHeaderDetailPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            FollowingActiveHeaderDetailPage.F(r1, FollowingActiveHeaderDetailPage.B(r1));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((PullFollowNoticeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            this.g.decrementAndGet();
            if (this.h.get() == false) goto L5;
            return;
        L5:
            this.h.set(true);
            FollowingActiveHeaderDetailPage.C(this.j).w();
            com.yy.base.logger.m.d("FollowingActiveHeaderDetailPage", "refresh error " + r4 + ", " + r3, new Object[0]);
            FollowingActiveHeaderDetailPage.D(this.j).showError();
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((PullFollowNoticeRes) r1, r2, r4);
        }

        public void y(@NotNull PullFollowNoticeRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, "msgTip");
            super.w(r3, r4, r6);
            int r0 = this.g.decrementAndGet();
            if (this.h.get() == false) goto L6;
            return;
        L6:
            if (q(r4) == false) goto L14;
            List<FollowNotice> r5 = this.i;
            List<FollowNotice> r7 = r3.users;
            Intrinsics.checkNotNullExpressionValue(r7, "message.users");
            r5.addAll(r7);
            if (r0 != 0) goto L16;
            FollowingActiveHeaderDetailPage.C(this.j).w();
            FollowingActiveHeaderDetailPage.A(this.j).z(this.i);
            if (this.i.isEmpty() == false) goto L12;
            FollowingActiveHeaderDetailPage.D(this.j).showNoData();
        L13:
            final FollowingActiveHeaderDetailPage r8 = this.j;
            com.yy.base.taskexecutor.u.X(new com.yy.hiyo.bbs.home.second.e(r8), 100);
            return;
        L12:
            FollowingActiveHeaderDetailPage.D(this.j).hideAllStatus();
            goto L13
        L16:
            return;
        L14:
            this.h.set(true);
            FollowingActiveHeaderDetailPage.C(this.j).w();
            com.yy.base.logger.m.d("FollowingActiveHeaderDetailPage", "refresh rpc error: " + r4 + ", " + r6, new Object[0]);
            FollowingActiveHeaderDetailPage.D(this.j).showError();
        }
    }

    static {
        g = new c(null);
    }

    public FollowingActiveHeaderDetailPage(@Nullable Context r7) {
        super(r7);
        View.inflate(getContext(), R.layout.window_following_active_header_detail, this);
        View r8 = findViewById(R.id.wfahd_title);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.wfahd_title)");
        SimpleTitleBar r9 = (SimpleTitleBar) r8;
        this.b = r9;
        View r0 = findViewById(R.id.wfahd_list);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.wfahd_list)");
        YYRecyclerView r1 = (YYRecyclerView) r0;
        this.a = r1;
        View r2 = findViewById(R.id.wfahd_status);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.wfahd_status)");
        this.c = (CommonStatusLayout) r2;
        View r3 = findViewById(R.id.wfahd_refresh);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.wfahd_refresh)");
        SmartRefreshLayout r4 = (SmartRefreshLayout) r3;
        this.d = r4;
        r9.setLeftTitle(x0.k(R.string.active_today));
        r9.C3(R.drawable.icon_nav_back, new com.yy.hiyo.bbs.home.second.b());
        a r10 = new a();
        r10.setHasStableIds(true);
        this.f = r10;
        r10.y(0, R.layout.layout_follow_active_header_detail_item, FollowActiveHeaderDetailItemHolder.class);
        r1.setAdapter(this.f);
        r4.L(true);
        r4.K(false);
        r4.T(new com.yy.hiyo.bbs.home.second.c(this));
        r1.addOnScrollListener(new b(this));
        L();
    }

    public FollowingActiveHeaderDetailPage(@Nullable Context r6, @Nullable AttributeSet r7) {
        super(r6, r7);
        View.inflate(getContext(), R.layout.window_following_active_header_detail, this);
        View r8 = findViewById(R.id.wfahd_title);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.wfahd_title)");
        SimpleTitleBar r9 = (SimpleTitleBar) r8;
        this.b = r9;
        View r10 = findViewById(R.id.wfahd_list);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.wfahd_list)");
        YYRecyclerView r11 = (YYRecyclerView) r10;
        this.a = r11;
        View r0 = findViewById(R.id.wfahd_status);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.wfahd_status)");
        this.c = (CommonStatusLayout) r0;
        View r1 = findViewById(R.id.wfahd_refresh);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.wfahd_refresh)");
        SmartRefreshLayout r2 = (SmartRefreshLayout) r1;
        this.d = r2;
        r9.setLeftTitle(x0.k(R.string.active_today));
        r9.C3(R.drawable.icon_nav_back, new com.yy.hiyo.bbs.home.second.b());
        a r12 = new a();
        r12.setHasStableIds(true);
        this.f = r12;
        r12.y(0, R.layout.layout_follow_active_header_detail_item, FollowActiveHeaderDetailItemHolder.class);
        r11.setAdapter(this.f);
        r2.L(true);
        r2.K(false);
        r2.T(new com.yy.hiyo.bbs.home.second.c(this));
        r11.addOnScrollListener(new b(this));
        L();
    }

    public FollowingActiveHeaderDetailPage(@Nullable Context r5, @Nullable AttributeSet r6, int r7) {
        super(r5, r6, r7);
        View.inflate(getContext(), R.layout.window_following_active_header_detail, this);
        View r8 = findViewById(R.id.wfahd_title);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.wfahd_title)");
        SimpleTitleBar r9 = (SimpleTitleBar) r8;
        this.b = r9;
        View r10 = findViewById(R.id.wfahd_list);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.wfahd_list)");
        YYRecyclerView r11 = (YYRecyclerView) r10;
        this.a = r11;
        View r12 = findViewById(R.id.wfahd_status);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.wfahd_status)");
        this.c = (CommonStatusLayout) r12;
        View r13 = findViewById(R.id.wfahd_refresh);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.wfahd_refresh)");
        SmartRefreshLayout r14 = (SmartRefreshLayout) r13;
        this.d = r14;
        r9.setLeftTitle(x0.k(R.string.active_today));
        r9.C3(R.drawable.icon_nav_back, new com.yy.hiyo.bbs.home.second.b());
        a r15 = new a();
        r15.setHasStableIds(true);
        this.f = r15;
        r15.y(0, R.layout.layout_follow_active_header_detail_item, FollowActiveHeaderDetailItemHolder.class);
        r11.setAdapter(this.f);
        r14.L(true);
        r14.K(false);
        r14.T(new com.yy.hiyo.bbs.home.second.c(this));
        r11.addOnScrollListener(new b(this));
        L();
    }

    public static final /* synthetic */ BaseAdapter A(FollowingActiveHeaderDetailPage r0) {
        return r0.f;
    }

    public static final /* synthetic */ YYRecyclerView B(FollowingActiveHeaderDetailPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ SmartRefreshLayout C(FollowingActiveHeaderDetailPage r0) {
        return r0.d;
    }

    public static final /* synthetic */ CommonStatusLayout D(FollowingActiveHeaderDetailPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ void E(FollowingActiveHeaderDetailPage r0, List r1, List r2) {
        r0.M(r1, r2);
    }

    public static final /* synthetic */ void F(FollowingActiveHeaderDetailPage r0, RecyclerView r1) {
        r0.N(r1);
    }

    private final IntRange H(RecyclerView r6, IntRange r7) {
        int r0 = r7.d();
        int r1 = r7.e();
        int r3 = -1;
        if (r0 > r1) goto L14;
    L4:
        RecyclerView.a0 r4 = r6.findViewHolderForAdapterPosition(r0);
        if (r4 == null) goto L12;
        View r5 = r4.itemView;
        if (r5 == null) goto L12;
        if (K(r5) < 0.6f) goto L12;
    L15:
        int r2 = r7.d();
        int r8 = r7.e();
        if (r2 > r8) goto L27;
    L17:
        RecyclerView.a0 r9 = r6.findViewHolderForAdapterPosition(r8);
        if (r9 == null) goto L25;
        View r10 = r9.itemView;
        if (r10 == null) goto L25;
        if (K(r10) < 0.6f) goto L25;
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

    private final IntRange J(RecyclerView r4) {
        RecyclerView.m r0 = r4.getLayoutManager();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int r1 = ((LinearLayoutManager) r0).findFirstVisibleItemPosition();
        RecyclerView.m r2 = r4.getLayoutManager();
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        return H(r4, new IntRange(r1, ((LinearLayoutManager) r2).findLastVisibleItemPosition()));
    }

    private final float K(View r3) {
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

    private final void L() {
        PullFollowNoticeReq r0 = new PullFollowNoticeReq.Builder().build();
        com.yy.hiyo.proto.r.o().H(r0, new d(this));
    }

    private final void M(List<String> r11, List<FollowNotice> r12) {
        if (r11.isEmpty() == false) goto L5;
        return;
    L5:
        int r0 = r11.size();
        com.yy.base.logger.m.l("FollowingActiveHeaderDetailPage", "refresh size: " + r0, new Object[0]);
        int r1 = r0 / 100;
        if ((r0 % 100) != 0) goto L8;
        int r3 = 0;
    L9:
        int r2 = r1 + r3;
        AtomicBoolean r4 = new AtomicBoolean(false);
        AtomicInteger r5 = new AtomicInteger(r2);
        int r6 = 0;
    L10:
        if (r6 >= r2) goto L12;
        int r7 = r6 * 100;
        r6 = r6 + 1;
        List<String> r8 = r11.subList(r7, Math.min(r0, r6 * 100));
        com.yy.base.logger.m.l("FollowingActiveHeaderDetailPage", "refresh subList size: " + r8.size(), new Object[0]);
        com.yy.hiyo.proto.r.o().H(new PullFollowNoticeReq.Builder().ids(r8).build(), new e(r5, r4, r12, this));
        goto L10
    L12:
        return;
    L8:
        r3 = 1;
        goto L9
    }

    private final void N(RecyclerView r8) {
        IntRange r0 = J(r8);
        com.yy.base.logger.m.l("DiscoverPeopleScrollHelper", "reportCurrentShowingUidList visiblePositions: " + r0, new Object[0]);
        if (r0.isEmpty() == false) goto L5;
        return;
    L5:
        int r1 = r0.d();
        int r2 = r0.e();
        if (r1 > r2) goto L37;
    L7:
        RecyclerView.a0 r3 = r8.findViewHolderForAdapterPosition(r1);
        Long r4 = null;
        if ((r3 instanceof FollowActiveHeaderDetailItemHolder) == false) goto L10;
        FollowActiveHeaderDetailItemHolder r5 = (FollowActiveHeaderDetailItemHolder) r3;
    L11:
        if (r5 == null) goto L35;
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "follow_top_module_poster_show").p("user_status", String.valueOf(r5.z())).p("num_id", String.valueOf(r5.y()));
        FollowNotice r7 = r5.x();
        if (r7 == null) goto L20;
        Channel r9 = r7.channel;
        if (r9 == null) goto L20;
        CInfo r10 = r9.cinfo;
        if (r10 == null) goto L20;
        String r11 = r10.cid;
    L21:
        com.yy.yylite.commonbase.hiido.a r12 = r6.p("room_id", r11);
        FollowNotice r13 = r5.x();
        if (r13 == null) goto L28;
        Channel r14 = r13.channel;
        if (r14 == null) goto L28;
        PluginInfo r15 = r14.plugin_info;
        if (r15 == null) goto L28;
        String r16 = r15.pid;
    L29:
        com.yy.yylite.commonbase.hiido.a r17 = r12.p("gid", r16).p("page", "FollowingActiveHeaderDetailWindow");
        FollowNotice r18 = r5.x();
        if (r18 == null) goto L34;
        UserInfo r19 = r18.user;
        if (r19 == null) goto L34;
        r4 = r19.uid;
    L34:
        com.yy.yylite.commonbase.hiido.i.O(r17.p("send_post_uid", String.valueOf(r4)));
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

    public static /* synthetic */ void r(View r0) {
        u(r0);
    }

    public static /* synthetic */ void s(FollowingActiveHeaderDetailPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        z(r0, r1);
    }

    private static final void u(View r1) {
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.CLOSE_FOLLOWING_ACTIVE_HEADER_PAGE);
    }

    private static final void z(FollowingActiveHeaderDetailPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.L();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
