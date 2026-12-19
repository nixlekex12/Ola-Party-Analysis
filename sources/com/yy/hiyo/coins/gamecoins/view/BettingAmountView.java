package com.yy.hiyo.coins.gamecoins.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class BettingAmountView extends YYFrameLayout implements com.yy.hiyo.coins.gamecoins.interfaces.a {

    @NotNull
    private final String a;

    @Nullable
    private SVGAImageView b;

    @Nullable
    private YYTextView c;

    @Nullable
    private YYTextView d;
    private int f;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ BettingAmountView a;

        a(BettingAmountView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            com.yy.base.logger.m.d(BettingAmountView.jc(this.a), "load svga fail", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r2) {
            Intrinsics.checkNotNullParameter(r2, "entity");
            SVGAImageView r3 = BettingAmountView.hc(this.a);
            if (r3 == null) goto L6;
            r3.A();
            return;
        }
    }

    public BettingAmountView(@Nullable Context r2, @Nullable AttributeSet r3) {
        super(r2, r3);
        this.a = "BettingAmountView";
        LayoutInflater.from(r2).inflate(R.layout.layout_bet_amount, this);
        setClipChildren(false);
        this.b = (SVGAImageView) findViewById(R.id.sv_big_coins);
        YYTextView r4 = (YYTextView) findViewById(R.id.tv_amount);
        this.c = r4;
        FontUtils.d(r4, FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        this.d = (YYTextView) findViewById(R.id.tv_tips);
        SVGAImageView r5 = this.b;
        if (r5 == null) goto L6;
        r5.setFillMode(SVGAImageView.FillMode.Forward);
    L6:
        SVGAImageView r6 = this.b;
        if (r6 == null) goto L10;
        r6.setClearsAfterStop(false);
    L10:
        SVGAImageView r7 = this.b;
        if (r7 == null) goto L14;
        r7.setLoops(1);
    L14:
        SVGAImageView r8 = this.b;
        if (r8 == null) goto L19;
        r8.setVisibility(0);
        return;
    }

    public static /* synthetic */ void gc(int r0, BettingAmountView r1) {
        lc(r0, r1);
    }

    public static final /* synthetic */ SVGAImageView hc(BettingAmountView r0) {
        return r0.b;
    }

    public static final /* synthetic */ String jc(BettingAmountView r0) {
        return r0.a;
    }

    private static final void lc(int r1, BettingAmountView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 != 1) goto L5;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.appbase.c.a;
        String r0 = "coins_game_double_svga0";
    L18:
        Intrinsics.checkNotNullExpressionValue(r3, r0);
        r2.mc(r3);
        return;
    L5:
        if (r1 != 2) goto L7;
        r3 = com.yy.appbase.c.b;
        r0 = "coins_game_double_svga1";
        goto L18
    L7:
        if (r1 != 4) goto L9;
        r3 = com.yy.appbase.c.c;
        r0 = "coins_game_double_svga2";
        goto L18
    L9:
        if (r1 != 8) goto L11;
        r3 = com.yy.appbase.c.d;
        r0 = "coins_game_double_svga3";
        goto L18
    L11:
        if (r1 != 16) goto L20;
        r3 = com.yy.appbase.c.e;
        r0 = "coins_game_double_svga4";
        goto L18
    }

    private final void mc(com.yy.hiyo.dyres.inner.d r4) {
        DyResLoader.a.k(this.b, r4, new a(this));
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.a
    public void L8(final int r4) {
        com.yy.base.taskexecutor.u.X(new e(r4, this), 800);
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.a
    public void N0() {
        setVisibility(4);
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.a
    @NotNull
    public View getAmountView() {
        SVGAImageView r0 = this.b;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.a
    public void s9(int r2, int r3) {
        if (this.f != r3) goto L5;
        return;
    L5:
        this.f = r3;
        YYTextView r4 = this.d;
        if (r4 == null) goto L9;
        r4.setVisibility(4);
    L9:
        YYTextView r5 = this.c;
        if (r5 == null) goto L14;
        r5.setText(String.valueOf(r3));
        return;
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.a
    public void u0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tips");
        YYTextView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setText(r2);
    L6:
        YYTextView r3 = this.d;
        if (r3 == null) goto L11;
        r3.setVisibility(0);
        return;
    }
}
