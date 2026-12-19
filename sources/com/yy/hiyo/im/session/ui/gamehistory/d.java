package com.yy.hiyo.im.session.ui.gamehistory;

import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import biz.ESexType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.m;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.y1;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.game.srv.gameinfo.UserStatus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d extends BaseItemBinder.ViewHolder<com.yy.hiyo.im.session.base.data.e> {

    @NotNull
    public static final b u = null;

    @NotNull
    private final View b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    @NotNull
    private final i d;
    private final CircleImageView f;
    private final YYView g;
    private final YYView h;
    private final YYTextView i;
    private final YYImageView j;
    private final FollowView k;
    private final View l;
    private final RoundConerImageView m;
    private final GameDownloadingView n;
    private final YYTextView o;
    private final YYTextView p;
    private final YYImageView q;
    private final YYTextView r;
    private final YYTextView s;
    private final YYImageView t;

    public static final class a implements com.yy.hiyo.relation.base.follow.view.a {
        a() {
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r2) {
            Intrinsics.checkNotNullParameter(r2, "followStatus");
            if (r2.isFollow() == true) goto L5;
            e.a.b();
            return false;
        L5:
            e.a.e();
            return false;
        }
    }

    public static final class b {

        public static final class a extends BaseItemBinder<com.yy.hiyo.im.session.base.data.e, d> {
            a() {
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected d q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_game_history_vh, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new d(r5);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.im.session.base.data.e, d> a() {
            return new a();
        }
    }

    static {
        u = new b(null);
    }

    public d(@NotNull View r6) {
        Intrinsics.checkNotNullParameter(r6, "itemView");
        super(r6);
        this.b = r6;
        this.c = new com.yy.base.event.kvo.helper.a(this);
        this.d = (i) ServiceManagerProxy.getService(i.class);
        CircleImageView r0 = (CircleImageView) r6.findViewById(R.id.avatar);
        this.f = r0;
        this.g = (YYView) r6.findViewById(R.id.bgSvga);
        this.h = (YYView) r6.findViewById(R.id.onlineView);
        this.i = (YYTextView) r6.findViewById(R.id.nickTv);
        this.j = (YYImageView) r6.findViewById(R.id.sex);
        FollowView r1 = (FollowView) r6.findViewById(R.id.followView);
        this.k = r1;
        View r2 = r6.findViewById(R.id.gameCard);
        this.l = r2;
        this.m = (RoundConerImageView) r6.findViewById(R.id.ivGameIcon);
        GameDownloadingView r3 = (GameDownloadingView) r6.findViewById(R.id.gameDownloadView);
        this.n = r3;
        this.o = (YYTextView) r6.findViewById(R.id.tvDesc);
        this.p = (YYTextView) r6.findViewById(R.id.tvBottomDesc);
        this.q = (YYImageView) r6.findViewById(R.id.ivRightArrow);
        this.r = (YYTextView) r6.findViewById(R.id.gameCountTv);
        this.s = (YYTextView) r6.findViewById(R.id.tvAge);
        this.t = (YYImageView) r6.findViewById(R.id.onlineImg);
        int r7 = w0.d(20.0f);
        r3.setType(2);
        r3.setProgressBarWidth(r7);
        r3.setDefaultProgressBarWidth(r7);
        r3.setProgressTextContainerMarginTop(w0.d(2.0f));
        r3.setProgressSizeTextSize(5.0f);
        r3.setProgressTextSize(5.0f);
        r3.setDefaultLightWidth((int) (r7 * 1.5f));
        r3.setMarkBackground(-1291845632);
        r3.setSimpleProgressSize(true);
        r3.setBorderRadius(180);
        r2.setOnClickListener(new com.yy.hiyo.im.session.ui.gamehistory.b(this));
        r0.setOnClickListener(new c(this));
        r1.setClickInterceptor(new a());
    }

    private final void A(int r5) {
        if (r5 != UserStatus.EUS_IN_GAME.getValue()) goto L7;
        YYView r6 = this.g;
        Intrinsics.checkNotNullExpressionValue(r6, "bgSvga");
        k.Y(r6);
        YYImageView r7 = this.t;
        Intrinsics.checkNotNullExpressionValue(r7, "onlineImg");
        k.Y(r7);
        YYImageView r8 = this.t;
        int r0 = R.drawable.icon_online_game;
    L5:
        r8.setImageResource(r0);
        return;
    L7:
        if (r5 != UserStatus.EUS_IN_ROOM.getValue()) goto L10;
        YYView r9 = this.g;
        Intrinsics.checkNotNullExpressionValue(r9, "bgSvga");
        k.Y(r9);
        YYImageView r10 = this.t;
        Intrinsics.checkNotNullExpressionValue(r10, "onlineImg");
        k.Y(r10);
        r8 = this.t;
        r0 = R.drawable.icon_online_room;
        goto L5
    L10:
        if (r5 != UserStatus.EUS_ONLINE.getValue()) goto L12;
        YYView r11 = this.h;
        Intrinsics.checkNotNullExpressionValue(r11, "onlineView");
        k.Y(r11);
        YYView r12 = this.g;
        Intrinsics.checkNotNullExpressionValue(r12, "bgSvga");
        k.J(r12);
        YYImageView r13 = this.t;
        Intrinsics.checkNotNullExpressionValue(r13, "onlineImg");
        k.E(r13);
        return;
    L12:
        YYView r14 = this.h;
        Intrinsics.checkNotNullExpressionValue(r14, "onlineView");
        k.E(r14);
        YYImageView r15 = this.t;
        Intrinsics.checkNotNullExpressionValue(r15, "onlineImg");
        k.E(r15);
        YYView r16 = this.g;
        Intrinsics.checkNotNullExpressionValue(r16, "bgSvga");
        k.J(r16);
    }

    public static /* synthetic */ void s(d r0, View r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void t(d r0, View r1) {
        u(r0, r1);
    }

    private static final void u(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.x();
    }

    private static final void v(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.w();
    }

    private final void w() {
        if (CommonExtensionsKt.k(getData().c()) == true) goto L5;
    L7:
        Long r0 = getData().e().uid;
        Intrinsics.checkNotNullExpressionValue(r0, "data.userInfoKS.uid");
        y(r0.longValue());
    L8:
        e r1 = e.a;
        com.yy.hiyo.im.session.base.data.e r2 = getData();
        Intrinsics.checkNotNullExpressionValue(r2, RemoteMessageConst.DATA);
        r1.a(r2);
        return;
    L5:
        if (getData().d() != UserStatus.EUS_IN_ROOM.getValue()) goto L7;
        EnterParam r3 = EnterParam.of(getData().c()).Z(210).V();
        r3.entryInfo = new EntryInfo(FirstEntType.GAME_HISTORY_PAGE, "", null, 4, null);
        ((t) ServiceManagerProxy.getService(t.class)).zd(r3);
        goto L8
    }

    private final void x() {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        Bundle r1 = new Bundle();
        r1.putInt("im_page_source", 23);
        Long r2 = getData().e().uid;
        Intrinsics.checkNotNullExpressionValue(r2, "data.userInfoKS.uid");
        r1.putLong("target_uid", r2.longValue());
        r1.putInt("bundle_im_from", 16);
        r1.putInt("im_panel_type", 1);
        r0.setData(r1);
        v.r().n(r0);
        e r3 = e.a;
        com.yy.hiyo.im.session.base.data.e r4 = getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.c(r4);
    }

    private final void y(long r3) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r3));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.v()));
        r0.setSource(33);
        v.r().d(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, -1, -1, r0);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.im.session.base.data.e r1) {
        z(r1);
    }

    public void z(@NotNull com.yy.hiyo.im.session.base.data.e r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        GameInfo r0 = this.d.getGameInfoByGid(r8.a());
        A(r8.d());
        float r3 = 50;
        com.yy.base.imageloader.g.C(this.f, r8.e().avatar, w0.d(r3), w0.d(r3));
        RoundConerImageView r1 = this.m;
        String r2 = null;
        if (r0 == null) goto L5;
        String r4 = r0.getIconUrl();
    L6:
        float r5 = 40;
        com.yy.base.imageloader.g.C(r1, r4, w0.d(r5), w0.d(r5));
        this.i.setText(r8.e().nick);
        String r6 = String.valueOf(m.e(r8.e().birthday));
        String r7 = x0.k(y1.b(r8.e().birthday));
        this.s.setText(r6 + ',' + r7);
        YYTextView r9 = this.o;
        Object[] r10 = new Object[1];
        if (r0 == null) goto L9;
        r2 = r0.getGname();
    L9:
        r10[0] = r2;
        r9.setText(x0.l(R.string.tip_game_play_together_game, r10));
        Long r11 = r8.e().sex;
        if (r11 != null) goto L12;
    L14:
        boolean r12 = false;
    L15:
        if (r12 == false) goto L17;
        YYImageView r13 = this.j;
        int r14 = R.drawable.icon_strange_session_male;
    L18:
        r13.setImageResource(r14);
        this.n.setGameInfo(r0);
        FollowView r15 = this.k;
        Long r16 = r8.e().uid;
        Intrinsics.checkNotNullExpressionValue(r16, "data.userInfoKS.uid");
        r15.jc(r16.longValue());
        this.r.setText(x0.l(R.string.tip_game_play_together_times, new Object[]{Long.valueOf(r8.b())}));
        return;
    L17:
        r13 = this.j;
        r14 = R.drawable.icon_strange_session_female;
        goto L18
    L12:
        if (((int) r11.longValue()) != ESexType.ESTMale.getValue()) goto L14;
        r12 = true;
        goto L15
    L5:
        r4 = null;
        goto L6
    }
}
