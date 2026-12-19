package com.yy.game.gamerecom.ui.v2.viewholder;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.v;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.i;
import com.yy.game.databinding.o;
import com.yy.game.gamerecom.domain.SaveGameRecordUseCase;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$GameFrom;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.weight.image.RoundImageView;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class RecommendGameViewHolder extends com.yy.game.gamerecom.ui.v2.viewholder.a<com.yy.game.gamerecom.bean.c> {

    @NotNull
    public static final a n = null;

    @NotNull
    private final o d;

    @NotNull
    private final com.yy.game.gamerecom.a f;

    @NotNull
    private final j g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;
    private int j;
    private boolean k;

    @NotNull
    private final c l;

    @NotNull
    private final com.yy.base.event.kvo.helper.a m;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.game.gamerecom.ui.v2.viewholder.RecommendGameViewHolder$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0962a extends BaseItemBinder<com.yy.game.gamerecom.bean.c, RecommendGameViewHolder> {
            final /* synthetic */ com.yy.game.gamerecom.a b;

            C0962a(com.yy.game.gamerecom.a r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
                q((RecommendGameViewHolder) r1, (com.yy.game.gamerecom.bean.c) r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return r(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.game.gamerecom.bean.c r2) {
                q((RecommendGameViewHolder) r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return r(r1, r2);
            }

            protected void q(@NotNull RecommendGameViewHolder r4, @NotNull com.yy.game.gamerecom.bean.c r5) {
                Intrinsics.checkNotNullParameter(r4, "holder");
                Intrinsics.checkNotNullParameter(r5, "item");
                super.l(r4, r5);
                SaveGameRecordUseCase r6 = SaveGameRecordUseCase.a;
                String r7 = r5.a().gid;
                Intrinsics.checkNotNullExpressionValue(r7, "item.gameInfo.gid");
                SaveGameRecordUseCase.d(r6, r7, false, 2, null);
            }

            @NotNull
            protected RecommendGameViewHolder r(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                o r8 = o.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                return new RecommendGameViewHolder(r8, this.b);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = o.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final me.drakeet.multitype.d<com.yy.game.gamerecom.bean.c, RecommendGameViewHolder> a(@NotNull com.yy.game.gamerecom.a r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C0962a(r2);
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[GameDownloadInfo.DownloadState.values().length];
            r0[GameDownloadInfo.DownloadState.download_finish.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            a = r0;
        }
    }

    public static final class c implements Runnable {
        final /* synthetic */ RecommendGameViewHolder a;

        c(RecommendGameViewHolder r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (RecommendGameViewHolder.C(this.a) == false) goto L5;
            return;
        L5:
            RecommendGameViewHolder.E(this.a);
            RecommendGameViewHolder r0 = this.a;
            RecommendGameViewHolder.D(r0, RecommendGameViewHolder.B(r0) + 1);
            RecommendGameViewHolder.A(this.a).postDelayed(this, 1000);
        }
    }

    static {
        n = new a(null);
    }

    public RecommendGameViewHolder(@NotNull o r3, @NotNull com.yy.game.gamerecom.a r4) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        Intrinsics.checkNotNullParameter(r4, "callback");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.d = r3;
        this.f = r4;
        this.g = k.b(RecommendGameViewHolder$gameService$2.INSTANCE);
        this.h = k.b(RecommendGameViewHolder$gameCenterService$2.INSTANCE);
        this.i = k.b(RecommendGameViewHolder$handler$2.INSTANCE);
        this.j = 1;
        this.l = new c(this);
        this.m = new com.yy.base.event.kvo.helper.a(this);
    }

    public static final /* synthetic */ Handler A(RecommendGameViewHolder r0) {
        return r0.J();
    }

    public static final /* synthetic */ int B(RecommendGameViewHolder r0) {
        return r0.j;
    }

    public static final /* synthetic */ boolean C(RecommendGameViewHolder r0) {
        return r0.k;
    }

    public static final /* synthetic */ void D(RecommendGameViewHolder r0, int r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void E(RecommendGameViewHolder r0) {
        r0.Q();
    }

    private final void F(final com.yy.game.gamerecom.bean.c r4) {
        this.itemView.setOnClickListener(new f(this, r4));
        RoundImageView r0 = this.d.f;
        String r1 = r4.a().getIconUrl();
        if (r1 != null) goto L5;
        r1 = "";
    L6:
        com.yy.base.imageloader.g.R(r0, r1, R.drawable.icon_default_photo);
        Map<String, String> r2 = r4.a().getTagMaps();
        if (r2 == null) goto L9;
        Collection<String> r3 = r2.values();
    L11:
        if (r3 != null) goto L13;
    L16:
        boolean r5 = true;
    L17:
        if (r5 == false) goto L19;
        this.d.j.setVisibility(8);
    L20:
        this.d.g.setText(r4.a().getGname());
        this.d.i.setText(r4.e());
        this.d.h.setImageDrawable(new ColorDrawable(i.f(r4.a().getGameBColor(), -6710887)));
        return;
    L19:
        YYTextView r6 = this.d.j;
        r6.setVisibility(0);
        r6.setText((CharSequence) r.g0(r3));
        goto L20
    L13:
        if (r3.isEmpty() == true) goto L16;
        r5 = false;
        goto L17
    L9:
        r3 = null;
        goto L11
    L5:
        Intrinsics.checkNotNullExpressionValue(r1, "data.gameInfo.iconUrl ?: \"\"");
        goto L6
    }

    private static final void G(RecommendGameViewHolder r0, com.yy.game.gamerecom.bean.c r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        r0.L(r1.a());
        SaveGameRecordUseCase r3 = SaveGameRecordUseCase.a;
        String r4 = r1.a().gid;
        Intrinsics.checkNotNullExpressionValue(r4, "data.gameInfo.gid");
        r3.c(r4, true);
    }

    private final com.yy.hiyo.game.service.f H() {
        return (com.yy.hiyo.game.service.f) this.h.getValue();
    }

    private final IGameService I() {
        return (IGameService) this.g.getValue();
    }

    private final Handler J() {
        return (Handler) this.i.getValue();
    }

    private final void K() {
        if (this.d.d.getVisibility() != 0) goto L5;
        this.d.d.setVisibility(8);
    L5:
        this.d.c.setVisibility(8);
    }

    private final void L(final GameInfo r6) {
        if (v.b("recommend_game_exit_dialog_item_click") == true) goto L6;
        m.l("RecommendGameViewHolder", "click too fast.", new Object[0]);
        return;
    L6:
        w();
        final boolean r0 = I().ry(r6);
        this.f.c(r6, r0, "2");
        m.l("RecommendGameViewHolder", "game is valid,gid: " + r6.gid, new Object[0]);
        H().eM(new e(r6, r0, this));
    }

    private static final void M(final GameInfo r0, final boolean r1, final RecommendGameViewHolder r2, GameInfo r3, com.yy.hiyo.game.service.bean.j r4) {
        Intrinsics.checkNotNullParameter(r0, "$gameInfo");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        u.W(new g(r0, r1, r2));
    }

    private static final void N(GameInfo r3, boolean r4, RecommendGameViewHolder r5) {
        Intrinsics.checkNotNullParameter(r3, "$gameInfo");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.game.gamerecom.e.a r0 = com.yy.game.gamerecom.e.a;
        String r1 = r3.gid;
        Intrinsics.checkNotNullExpressionValue(r1, "gameInfo.gid");
        r0.n("2", r1);
        GameContextDef$JoinFrom r2 = GameContextDef$JoinFrom.FROM_GAME;
        r2.setGameFrom(GameContextDef$GameFrom.GAME_INNER_JONI);
        if (r4 == true) goto L5;
        Map<String, Object> r6 = j0.e(kotlin.o.a("ignoreValid", Boolean.TRUE));
        r5.H().Qs(r3, r2, r6);
    L6:
        r5.K();
        return;
    L5:
        r5.H().Bn(r3, r2);
        goto L6
    }

    private final void P() {
        this.k = true;
        this.j = 1;
        J().removeCallbacksAndMessages(null);
    }

    private final void Q() {
        if (this.k == false) goto L5;
        return;
    L5:
        int r0 = (int) (new BigDecimal((Math.atan(((double) this.j) / 3.5d) / 3.141592653589793d) * ((double) 2)).setScale(2, 1).doubleValue() * ((double) 100));
        this.d.d.setProgress(r0);
    }

    public static /* synthetic */ void x(GameInfo r0, boolean r1, RecommendGameViewHolder r2, GameInfo r3, com.yy.hiyo.game.service.bean.j r4) {
        M(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void y(GameInfo r0, boolean r1, RecommendGameViewHolder r2) {
        N(r0, r1, r2);
    }

    public static /* synthetic */ void z(RecommendGameViewHolder r0, com.yy.game.gamerecom.bean.c r1, View r2) {
        G(r0, r1, r2);
    }

    public void O(@NotNull com.yy.game.gamerecom.bean.c r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        F(r2);
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onUpdateDownloadState(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source<GameDownloadInfo>()");
        GameDownloadInfo.DownloadState r4 = ((GameDownloadInfo) r3).getState();
        if (r4 != null) goto L5;
        int r5 = -1;
    L7:
        if (r5 != 1) goto L11;
        this.itemView.setEnabled(true);
        P();
        this.d.d.setProgress(100);
        com.yy.weight.press.a.a(this.itemView);
        com.yy.game.gamerecom.bean.c r6 = getData();
        if (r6 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.DATA);
        L(r6.a());
        return;
    L13:
        return;
    L11:
        this.itemView.setEnabled(false);
        this.d.c.setVisibility(0);
        this.d.d.setVisibility(0);
        return;
    L5:
        r5 = b.a[r4.ordinal()];
        goto L7
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        O((com.yy.game.gamerecom.bean.c) r1);
    }

    @Override // com.yy.game.gamerecom.ui.v2.viewholder.a
    public void t() {
        super.t();
        P();
        this.m.a();
    }
}
