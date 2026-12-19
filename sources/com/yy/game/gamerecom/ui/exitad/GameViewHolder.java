package com.yy.game.gamerecom.ui.exitad;

import android.content.Context;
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
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.game.databinding.n;
import com.yy.game.gamerecom.domain.SaveGameRecordUseCase;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$GameFrom;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.weight.image.RoundImageView;
import java.util.Collection;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GameViewHolder extends BaseItemBinder.ViewHolder<com.yy.game.gamerecom.bean.c> {

    @NotNull
    public static final a l = null;

    @NotNull
    private final n b;

    @NotNull
    private final com.yy.game.gamerecom.a c;

    @Nullable
    private final String d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;
    private int i;
    private boolean j;

    @NotNull
    private final com.yy.base.event.kvo.helper.a k;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.game.gamerecom.ui.exitad.GameViewHolder$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0960a extends BaseItemBinder<com.yy.game.gamerecom.bean.c, GameViewHolder> {
            final /* synthetic */ com.yy.game.gamerecom.a b;
            final /* synthetic */ String c;

            C0960a(com.yy.game.gamerecom.a r1, String r2) {
                this.b = r1;
                this.c = r2;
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
            protected GameViewHolder q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                n r8 = n.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                return new GameViewHolder(r8, this.b, this.c);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = n.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final me.drakeet.multitype.d<com.yy.game.gamerecom.bean.c, GameViewHolder> a(@NotNull com.yy.game.gamerecom.a r2, @Nullable String r3) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C0960a(r2, r3);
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

    static {
        l = new a(null);
    }

    public GameViewHolder(@NotNull n r2, @NotNull com.yy.game.gamerecom.a r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2.b());
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = k.b(GameViewHolder$gameService$2.INSTANCE);
        this.g = k.b(GameViewHolder$gameCenterService$2.INSTANCE);
        this.h = k.b(GameViewHolder$handler$2.INSTANCE);
        this.i = 1;
        this.k = new com.yy.base.event.kvo.helper.a(this);
    }

    private final void A() {
        if (this.b.d.getVisibility() != 0) goto L5;
        this.b.d.setVisibility(8);
    L5:
        this.b.c.setVisibility(8);
    }

    private final void B(final GameInfo r6) {
        if (v.b("recommend_game_exit_dialog_item_click") == true) goto L6;
        m.l("GameViewHolder", "click too fast.", new Object[0]);
        return;
    L6:
        final boolean r0 = y().ry(r6);
        this.c.c(r6, r0, "2");
        m.l("GameViewHolder", "game is valid,gid: " + r6.gid, new Object[0]);
        x().eM(new g(r6, r0, this));
    }

    private static final void C(final GameInfo r0, final boolean r1, final GameViewHolder r2, GameInfo r3, com.yy.hiyo.game.service.bean.j r4) {
        Intrinsics.checkNotNullParameter(r0, "$gameInfo");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        u.W(new i(r0, r1, r2));
    }

    private static final void D(GameInfo r4, boolean r5, GameViewHolder r6) {
        Intrinsics.checkNotNullParameter(r4, "$gameInfo");
        Intrinsics.checkNotNullParameter(r6, "this$0");
        com.yy.game.gamerecom.e.a r0 = com.yy.game.gamerecom.e.a;
        String r1 = r4.gid;
        Intrinsics.checkNotNullExpressionValue(r1, "gameInfo.gid");
        r0.n("2", r1);
        GameContextDef$JoinFrom r2 = GameContextDef$JoinFrom.FROM_GAME;
        r2.setGameFrom(GameContextDef$GameFrom.GAME_INNER_JONI);
        if (r5 == true) goto L5;
        r6.x().Hv(r4, r2, r6.d, j0.m(new Pair[]{o.a("ignoreValid", Boolean.TRUE)}));
    L6:
        r6.A();
        return;
    L5:
        r6.x().Hv(r4, r2, r6.d, null);
        goto L6
    }

    private final void F() {
        this.j = true;
        this.i = 1;
        z().removeCallbacksAndMessages(null);
    }

    public static /* synthetic */ void s(GameViewHolder r0, com.yy.game.gamerecom.bean.c r1, View r2) {
        w(r0, r1, r2);
    }

    public static /* synthetic */ void t(GameInfo r0, boolean r1, GameViewHolder r2, GameInfo r3, com.yy.hiyo.game.service.bean.j r4) {
        C(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void u(GameInfo r0, boolean r1, GameViewHolder r2) {
        D(r0, r1, r2);
    }

    private final void v(final com.yy.game.gamerecom.bean.c r4) {
        this.itemView.setOnClickListener(new h(this, r4));
        RoundImageView r0 = this.b.f;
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
        this.b.j.setVisibility(8);
    L20:
        this.b.g.setText(r4.a().getGname());
        this.b.i.setText(r4.a().getDesc());
        return;
    L19:
        YYTextView r6 = this.b.j;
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

    private static final void w(GameViewHolder r5, com.yy.game.gamerecom.bean.c r6, View r7) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$data");
        int r8 = r5.getLayoutPosition();
        f r0 = f.a;
        String r1 = r5.d;
        String r2 = "";
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        String r3 = r6.b();
        if (r3 == null) goto L9;
        r2 = r3;
    L9:
        r0.a(r1, r2, String.valueOf(r6.d()), r8);
        r5.B(r6.a());
        SaveGameRecordUseCase r9 = SaveGameRecordUseCase.a;
        String r10 = r6.a().gid;
        Intrinsics.checkNotNullExpressionValue(r10, "data.gameInfo.gid");
        r9.c(r10, true);
    }

    private final com.yy.hiyo.game.service.f x() {
        return (com.yy.hiyo.game.service.f) this.g.getValue();
    }

    private final IGameService y() {
        return (IGameService) this.f.getValue();
    }

    private final Handler z() {
        return (Handler) this.h.getValue();
    }

    public void E(@NotNull com.yy.game.gamerecom.bean.c r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        v(r2);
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
        F();
        this.b.d.setProgress(100);
        com.yy.weight.press.a.a(this.itemView);
        com.yy.game.gamerecom.bean.c r6 = getData();
        if (r6 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.DATA);
        B(r6.a());
        return;
    L13:
        return;
    L11:
        this.itemView.setEnabled(false);
        this.b.c.setVisibility(0);
        this.b.d.setVisibility(0);
        return;
    L5:
        r5 = b.a[r4.ordinal()];
        goto L7
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.game.gamerecom.bean.c r1) {
        E(r1);
    }
}
