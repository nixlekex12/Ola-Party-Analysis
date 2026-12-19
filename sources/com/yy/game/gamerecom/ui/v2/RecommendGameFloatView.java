package com.yy.game.gamerecom.ui.v2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.util.v;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.game.databinding.h0;
import com.yy.game.gamerecom.domain.SaveGameRecordUseCase;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class RecommendGameFloatView extends YYConstraintLayout {

    @NotNull
    private final com.yy.game.gamerecom.bean.c d;

    @NotNull
    private final String f;

    @Nullable
    private final com.yy.game.gamerecom.a g;

    @NotNull
    private final h0 h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;
    private int k;

    @NotNull
    private final b l;

    @NotNull
    private final com.yy.base.event.kvo.helper.a m;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[GameDownloadInfo.DownloadState.values().length];
            r0[GameDownloadInfo.DownloadState.download_finish.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            a = r0;
        }
    }

    public static final class b implements Runnable {
        final /* synthetic */ RecommendGameFloatView a;

        b(RecommendGameFloatView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecommendGameFloatView.w3(this.a);
            RecommendGameFloatView r0 = this.a;
            RecommendGameFloatView.v3(r0, RecommendGameFloatView.u3(r0) + 1);
            this.a.getHandler().postDelayed(this, 1000);
        }
    }

    public RecommendGameFloatView(@NotNull Context r4, @NotNull com.yy.game.gamerecom.bean.c r5, @NotNull String r6, @Nullable com.yy.game.gamerecom.a r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "recommendGame");
        Intrinsics.checkNotNullParameter(r6, "randomText");
        super(r4);
        this.d = r5;
        this.f = r6;
        this.g = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        h0 r10 = h0.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Vie…ameFloatBinding::inflate)");
        this.h = r10;
        this.i = kotlin.k.b(RecommendGameFloatView$gameService$2.INSTANCE);
        this.j = kotlin.k.b(RecommendGameFloatView$gameCenterService$2.INSTANCE);
        this.k = 1;
        this.l = new b(this);
        y3();
        this.m = new com.yy.base.event.kvo.helper.a(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = h0.b(r11, this);
        goto L7
    }

    private final void B3(GameInfo r4) {
        com.yy.base.imageloader.g.R(this.h.d, r4.getIconUrl(), R.drawable.icon_default_photo);
        Map<String, String> r0 = r4.getTagMaps();
        if (r0 == null) goto L5;
        Collection<String> r1 = r0.values();
    L7:
        if (r1 != null) goto L9;
    L12:
        boolean r2 = true;
    L13:
        if (r2 == false) goto L15;
        this.h.k.setVisibility(8);
    L16:
        this.h.f.setText(r4.getGname());
        this.h.i.setText(this.f);
        com.yy.game.gamerecom.ui.a.a.a(this.h.g);
        return;
    L15:
        YYTextView r3 = this.h.k;
        r3.setVisibility(0);
        r3.setText((CharSequence) r.g0(r1));
        goto L16
    L9:
        if (r1.isEmpty() == true) goto L12;
        r2 = false;
        goto L13
    L5:
        r1 = null;
        goto L7
    }

    private final void C3(final GameInfo r6) {
        if (v.b("recommend_game_play_click") == true) goto L6;
        com.yy.base.logger.m.d("RecommendGameFloatView", "click play too fast.", new Object[0]);
        return;
    L6:
        final boolean r0 = getGameService().ry(r6);
        com.yy.game.gamerecom.a r3 = this.g;
        if (r3 == null) goto L9;
        r3.c(r6, r0, "1");
    L9:
        com.yy.base.logger.m.l("RecommendGameFloatView", "game is valid,gid: " + r6.gid, new Object[0]);
        getGameCenterService().eM(new p(r6, r0, this));
    }

    private static final void D3(final GameInfo r0, final boolean r1, final RecommendGameFloatView r2, GameInfo r3, com.yy.hiyo.game.service.bean.j r4) {
        Intrinsics.checkNotNullParameter(r0, "$gameInfo");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        u.W(new q(r0, r1, r2));
    }

    private static final void H3(GameInfo r3, boolean r4, RecommendGameFloatView r5) {
        Intrinsics.checkNotNullParameter(r3, "$gameInfo");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.game.gamerecom.e.a r0 = com.yy.game.gamerecom.e.a;
        String r1 = r3.gid;
        Intrinsics.checkNotNullExpressionValue(r1, "gameInfo.gid");
        r0.n("1", r1);
        if (r4 == true) goto L5;
        Map<String, Object> r6 = j0.e(kotlin.o.a("ignoreValid", Boolean.TRUE));
        r5.getGameCenterService().Qs(r3, GameContextDef$JoinFrom.FROM_GAME, r6);
        return;
    L5:
        r5.getGameCenterService().Bn(r3, GameContextDef$JoinFrom.FROM_GAME);
    }

    private final void K3() {
        this.k = 1;
        Handler r0 = getHandler();
        if (r0 == null) goto L6;
        r0.removeCallbacksAndMessages(null);
        return;
    }

    private final void L3() {
        int r0 = (int) (new BigDecimal((Math.atan(((double) this.k) / 3.5d) / 3.141592653589793d) * ((double) 2)).setScale(2, 1).doubleValue() * ((double) 100));
        this.h.h.setProgress(r0);
    }

    private final com.yy.hiyo.game.service.f getGameCenterService() {
        return (com.yy.hiyo.game.service.f) this.j.getValue();
    }

    private final IGameService getGameService() {
        return (IGameService) this.i.getValue();
    }

    public static /* synthetic */ void r3(GameInfo r0, boolean r1, RecommendGameFloatView r2, GameInfo r3, com.yy.hiyo.game.service.bean.j r4) {
        D3(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void s3(GameInfo r0, boolean r1, RecommendGameFloatView r2) {
        H3(r0, r1, r2);
    }

    public static /* synthetic */ void t3(RecommendGameFloatView r0, View r1) {
        z3(r0, r1);
    }

    public static final /* synthetic */ int u3(RecommendGameFloatView r0) {
        return r0.k;
    }

    public static final /* synthetic */ void v3(RecommendGameFloatView r0, int r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void w3(RecommendGameFloatView r0) {
        r0.L3();
    }

    private final void y3() {
        setLayoutParams(new ViewGroup.LayoutParams(w0.d(155.0f), w0.d(210.0f)));
        this.h.g.setOnClickListener(new o(this));
        B3(this.d.a());
    }

    private static final void z3(RecommendGameFloatView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.C3(r1.d.a());
        SaveGameRecordUseCase r3 = SaveGameRecordUseCase.a;
        String r4 = r1.d.a().gid;
        Intrinsics.checkNotNullExpressionValue(r4, "recommendGame.gameInfo.gid");
        r3.c(r4, true);
    }

    public final void J3() {
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.h.j;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.game.a.k0;
        Intrinsics.checkNotNullExpressionValue(r2, "sv_recom_game_float_wave");
        r0.m(r1, r2, true);
        YYSvgaImageView r3 = this.h.b;
        com.yy.hiyo.dyres.inner.d r4 = com.yy.game.a.d0;
        Intrinsics.checkNotNullExpressionValue(r4, "recommend_game_float_aperture");
        r0.m(r3, r4, true);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void onDestroy() {
        K3();
        this.m.a();
        this.h.g.clearAnimation();
        this.h.j.J(true);
        this.h.b.J(true);
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onUpdateDownloadState(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.checkNotNullExpressionValue(r5, "event.source<GameDownloadInfo>()");
        GameDownloadInfo.DownloadState r6 = ((GameDownloadInfo) r5).getState();
        if (r6 != null) goto L5;
        int r7 = -1;
    L7:
        if (r7 != 1) goto L9;
        K3();
        this.h.h.setProgress(100);
        this.h.h.setVisibility(8);
        this.h.g.setVisibility(0);
        com.yy.game.gamerecom.ui.a.a.a(this.h.g);
        com.yy.game.gamerecom.e.a r8 = com.yy.game.gamerecom.e.a;
        String r0 = this.d.a().gid;
        Intrinsics.checkNotNullExpressionValue(r0, "recommendGame.gameInfo.gid");
        r8.c("1", r0, String.valueOf(this.d.c()));
        return;
    L9:
        this.h.h.setVisibility(0);
        this.h.g.setVisibility(8);
        this.h.g.clearAnimation();
        return;
    L5:
        r7 = a.a[r6.ordinal()];
        goto L7
    }
}
