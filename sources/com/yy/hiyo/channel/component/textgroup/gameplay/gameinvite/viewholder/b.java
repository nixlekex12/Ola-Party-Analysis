package com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.viewholder;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.toast.h;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.databinding.z0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.press.d;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends BaseItemBinder.ViewHolder<GameInfo> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final z0 b;
    private GameDownloadingView c;

    @Nullable
    private Function1<? super GameInfo, Unit> d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public b(@NotNull z0 r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        super(r3.b());
        this.b = r3;
        View r4 = r3.d.inflate();
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.game.base.widget.GameDownloadingView");
        GameDownloadingView r5 = (GameDownloadingView) r4;
        r5.setMarkBackground(-1291845632);
        int r0 = w0.d(42.0f);
        r5.setType(2);
        r5.setProgressBarWidth(r0);
        r5.setDefaultProgressBarWidth(r0);
        r5.setDefaultLightWidth(r0);
        r5.setProgressShow(false);
        this.c = r5;
        d.d(this.itemView, true);
    }

    public static /* synthetic */ void s(b r0, GameInfo r1, View r2) {
        w(r0, r1, r2);
    }

    private final void t(GameInfo r5) {
        m.l("PkGameItemViewHolder", "handle game item click gameInfo: %s", new Object[]{r5});
        if (r5 != null) goto L6;
        return;
    L6:
        if (r5.isBetaTest() == false) goto L9;
        h.c(x0.k(R.string.tips_beta_test_game), 1);
    L16:
        Function1<? super GameInfo, Unit> r0 = this.d;
        if (r0 == null) goto L20;
        r0.invoke(r5);
        return;
    L20:
        return;
    L9:
        if (r5.isFull() == false) goto L14;
        int r6 = R.string.tips_game_full;
    L11:
        h.c(x0.k(r6), 1);
        return;
    L14:
        if (r5.isFixing() == false) goto L16;
        r6 = R.string.game_maintening;
        goto L11
    }

    private static final void w(b r0, GameInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$gameInfo");
        r0.t(r1);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(GameInfo r1, List r2) {
        u(r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(GameInfo r1) {
        v(r1);
    }

    public void u(@Nullable GameInfo r2, @Nullable List<Object> r3) {
        super.onPartialUpdate(r2, r3);
        if (r3 != null) goto L5;
        return;
    L5:
        if ((!r3.isEmpty()) == true) goto L7;
        return;
    L7:
        if ((r3.get(0) instanceof String) == true) goto L9;
        return;
    L9:
        if (Intrinsics.c(r3.get(0), "GameHighLight") == false) goto L15;
        x(R.color.color_ffc102);
        return;
    }

    public void v(@NotNull final GameInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "gameInfo");
        super.setData(r4);
        this.itemView.setTag(r4);
        this.itemView.setOnClickListener(new com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.viewholder.a(this, r4));
        g.S(this.b.c, r4.getIconUrl() + x1.s(75), 0, 0);
        if (r4.isBetaTest() == false) goto L7;
        this.b.g.setVisibility(0);
        YYTextView r0 = this.b.g;
        int r1 = R.string.tag_beta_test;
    L5:
        r0.setText(x0.k(r1));
    L12:
        this.b.f.setText(r4.getGname());
        GameDownloadingView r2 = this.c;
        if (r2 != null) goto L15;
        Intrinsics.x("gameDownloadingView");
        r2 = null;
    L15:
        r2.setGameInfo(r4);
        RoundImageView r3 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.iconTag");
        k.E(r3);
        if (r.e(r4.getTagUrl()) == true) goto L19;
        RoundImageView r5 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.iconTag");
        k.Y(r5);
        g.Q(this.b.b, r4.getTagUrl());
        return;
    L19:
        return;
    L7:
        if (r4.isFixing() == false) goto L10;
        this.b.g.setVisibility(0);
        r0 = this.b.g;
        r1 = R.string.maintaining;
        goto L5
    L10:
        if (r4.isFull() == false) goto L12;
        this.b.g.setVisibility(0);
        r0 = this.b.g;
        r1 = R.string.btn_full;
        goto L5
    }

    public final void x(int r2) {
        this.b.c.setBorderColor(x0.b(r2));
        this.b.c.invalidate();
    }

    public final void y(@Nullable Function1<? super GameInfo, Unit> r1) {
        this.d = r1;
    }
}
