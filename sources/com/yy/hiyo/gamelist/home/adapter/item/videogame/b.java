package com.yy.hiyo.gamelist.home.adapter.item.videogame;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.nativead.f;
import com.yy.hiyo.gamelist.home.statistics.h;
import com.yy.hiyo.video.base.player.g;
import com.yy.weight.LoadingView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundConerImageView;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.ItemAdvertising;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends com.yy.hiyo.gamelist.home.adapter.item.b<VideoGameItemData> {

    @NotNull
    private static final a t = null;

    @NotNull
    private final View f;

    @NotNull
    private final LoadingView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final RoundConerImageView j;

    @NotNull
    private final RoundImageView k;

    @NotNull
    private final YYFrameLayout l;
    private final View m;
    private final YYPlaceHolderView n;
    private boolean o;

    @Nullable
    private com.yy.hiyo.gamelist.home.adapter.item.videogame.a p;
    private boolean q;
    private long r;

    @NotNull
    private final C1899b s;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.videogame.b$b, reason: collision with other inner class name */
    public static final class C1899b extends g {
        final /* synthetic */ b a;

        C1899b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void b(@NotNull com.yy.hiyo.video.base.player.b r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "player");
            super.b(r2, r3);
            b.M(this.a, r3);
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void j(@NotNull com.yy.hiyo.video.base.player.b r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "player");
            k.E(b.J(this.a));
            switch(r4) {
                case 0: goto L16;
                case 1: goto L16;
                case 2: goto L11;
                case 3: goto L9;
                case 4: goto L16;
                case 5: goto L16;
                case 6: goto L5;
                case 7: goto L16;
                case 8: goto L16;
                default: goto L4;
            };
        L4:
            k.E(b.J(this.a));
            return;
        L5:
            com.yy.hiyo.gamelist.home.adapter.item.videogame.a r6 = b.K(this.a);
            if (r6 == null) goto L8;
            r6.a();
        L8:
            b.M(this.a, 0);
            return;
        L9:
            b.L(this.a);
            return;
        L16:
            return;
        L11:
            if (b.I(this.a) <= 0) goto L20;
            com.yy.hiyo.gamelist.home.adapter.item.videogame.a r7 = b.K(this.a);
            if (r7 == null) goto L21;
            r7.seekTo(b.I(this.a));
            return;
        L21:
            return;
        }
    }

    static {
        t = new a(null);
    }

    public b(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemLayout");
        super(r3);
        this.f = r3;
        View r0 = r3.findViewById(R.id.mLoadingView);
        Intrinsics.checkNotNullExpressionValue(r0, "itemLayout.findViewById(R.id.mLoadingView)");
        this.g = (LoadingView) r0;
        View r1 = r3.findViewById(R.id.mTvGameName);
        Intrinsics.checkNotNullExpressionValue(r1, "itemLayout.findViewById(R.id.mTvGameName)");
        this.h = (YYTextView) r1;
        View r2 = r3.findViewById(R.id.mTvPlayerNum);
        Intrinsics.checkNotNullExpressionValue(r2, "itemLayout.findViewById(R.id.mTvPlayerNum)");
        this.i = (YYTextView) r2;
        View r4 = r3.findViewById(R.id.mIvGameCover);
        Intrinsics.checkNotNullExpressionValue(r4, "itemLayout.findViewById(R.id.mIvGameCover)");
        this.j = (RoundConerImageView) r4;
        View r5 = r3.findViewById(R.id.mIvVideoCover);
        Intrinsics.checkNotNullExpressionValue(r5, "itemLayout.findViewById(R.id.mIvVideoCover)");
        this.k = (RoundImageView) r5;
        View r6 = r3.findViewById(R.id.mVideoContainer);
        Intrinsics.checkNotNullExpressionValue(r6, "itemLayout.findViewById(R.id.mVideoContainer)");
        this.l = (YYFrameLayout) r6;
        this.m = r3.findViewById(R.id.normalLayout);
        this.n = (YYPlaceHolderView) r3.findViewById(R.id.adHolder);
        com.yy.weight.press.d.c(r3);
        this.s = new C1899b(this);
    }

    public static final /* synthetic */ long I(b r2) {
        return r2.r;
    }

    public static final /* synthetic */ LoadingView J(b r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.videogame.a K(b r0) {
        return r0.p;
    }

    public static final /* synthetic */ void L(b r0) {
        r0.P();
    }

    public static final /* synthetic */ void M(b r0, long r1) {
        r0.r = r1;
    }

    private final void P() {
        if (this.q == false) goto L5;
        return;
    L5:
        k.Y(this.g);
    }

    private final void S(VideoGameItemData r15) {
        ItemAdvertising r0 = r15.getAd();
        if (r0 == null) goto L11;
        Integer r3 = r0.ad_loc_id;
        Intrinsics.checkNotNullExpressionValue(r3, "ad.ad_loc_id");
        if (r3.intValue() <= 0) goto L11;
        m.l("VideoGameItemHolder", "onBindView, ad loc id=" + r0.ad_loc_id, new Object[0]);
        YYPlaceHolderView r7 = this.n;
        Intrinsics.checkNotNullExpressionValue(r7, "adHolder");
        String r8 = "VideoGameItemHolder@" + hashCode();
        AModuleData r16 = r15.moduleData;
        if (r16 == null) goto L9;
        Long r17 = Long.valueOf(r16.tabId);
    L10:
        long r9 = CommonExtensionsKt.p(r17);
        Integer r18 = r0.ad_loc_id;
        Intrinsics.checkNotNullExpressionValue(r18, "ad.ad_loc_id");
        int r11 = r18.intValue();
        View r13 = this.m;
        Intrinsics.checkNotNullExpressionValue(r13, "normalLayout");
        f.b(r7, r8, r9, r11, "PORTRAIT_RECTANGLE", r13);
        return;
    L9:
        r17 = null;
    L11:
        YYPlaceHolderView r19 = this.n;
        Intrinsics.checkNotNullExpressionValue(r19, "adHolder");
        f.a(r19);
        YYPlaceHolderView r110 = this.n;
        Intrinsics.checkNotNullExpressionValue(r110, "adHolder");
        k.E(r110);
        View r111 = this.m;
        Intrinsics.checkNotNullExpressionValue(r111, "normalLayout");
        k.Y(r111);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        N((VideoGameItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void C(AItemData r1) {
        O((VideoGameItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        this.q = false;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r1) {
        super.G(r1);
        this.q = true;
        k.E(this.g);
    }

    protected void N(@NotNull VideoGameItemData r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.A(r5);
        com.yy.base.imageloader.g.R(this.k, r5.getVideoCover(), R.drawable.home_video_game_download_video_default_cover);
        com.yy.base.imageloader.g.Q(this.j, r5.getGameCover());
        this.h.setText(r5.title);
        this.i.setText(x0.l(R.string.home_video_game_play_num, new Object[]{Integer.valueOf(r5.player)}));
        S(r5);
    }

    protected void O(@NotNull VideoGameItemData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        i r0 = (i) ServiceManagerProxy.getService(i.class);
        Boolean r1 = null;
        if (r0 == null) goto L5;
        GameInfo r2 = r0.getGameInfoByGid(r4.getGid());
    L6:
        if (r2 != null) goto L10;
        h.f.x(r4);
        ToastUtils.l(this.f.getContext(), R.string.home_list_video_game_game_info_null_tips);
        return;
    L10:
        if (r4.useJumpUri() == false) goto L12;
    L22:
        super.C(r4);
        return;
    L12:
        if (r4.isHagoUri() == true) goto L22;
        IGameService r3 = (IGameService) ServiceManagerProxy.getService(IGameService.class);
        if (r3 == null) goto L18;
        r1 = Boolean.valueOf(r3.ry(r2));
    L18:
        if (Intrinsics.c(r1, Boolean.TRUE) == false) goto L20;
        super.C(r4);
        return;
    L20:
        h.f.x(r4);
        v.r().e(com.yy.framework.core.d.VIDEO_GAME_DOWNLOAD, r4);
        return;
    L5:
        r2 = null;
        goto L6
    }

    public final void Q() {
        k.E(this.g);
    }

    public final void R(@NotNull e r3, int r4, @Nullable com.yy.hiyo.gamelist.home.adapter.item.videogame.a r5) {
        Intrinsics.checkNotNullParameter(r3, "videoPlayerHandler");
        this.p = r5;
        YYFrameLayout r6 = this.l;
        VideoGameItemData r0 = w();
        Intrinsics.checkNotNullExpressionValue(r0, "itemData");
        r3.d(r6, r0, r4, this.s);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b, com.yy.hiyo.gamelist.home.adapter.d
    public void e() {
        super.e();
        this.o = true;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b, com.yy.hiyo.gamelist.home.adapter.d
    public void h() {
        super.h();
        if (this.o == false) goto L9;
        this.o = false;
        VideoGameItemData r0 = w();
        if (r0 != null) goto L7;
        return;
    L7:
        S(r0);
        return;
    }
}
