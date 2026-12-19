package com.yy.hiyo.gamelist.home.adapter.module.coin;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.coins.base.GameCoinStateData;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.x2c.X2CUtils;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class CoinOperationView extends YYConstraintLayout {

    @Nullable
    private TextSwitcher d;

    @Nullable
    private RecycleImageView f;

    @Nullable
    private SVGAImageView g;

    public static final class a implements com.opensource.svgaplayer.e {
        final /* synthetic */ SVGAImageView a;

        a(SVGAImageView r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            this.a.setTranslationY(0.0f);
            com.yy.weight.extensions.k.E(this.a);
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
            this.a.setTranslationY(0.0f);
            com.yy.weight.extensions.k.E(this.a);
        }
    }

    @JvmOverloads
    public CoinOperationView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public CoinOperationView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        setClipChildren(false);
        setClipToPadding(false);
        X2CUtils.mergeInflate(r2, R.layout.layout_home_coin_game_operation, this);
        setLayoutParams(new ConstraintLayout.LayoutParams(-2, -2));
        TextSwitcher r5 = (TextSwitcher) findViewById(R.id.tsw_coin_count);
        this.d = r5;
        if (r5 == null) goto L5;
        r5.setFactory(new l(this));
    L5:
        this.f = (RecycleImageView) findViewById(R.id.iv_coin_icon);
        this.g = (SVGAImageView) findViewById(R.id.svga_coin_icon);
        c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L10;
        com.yy.hiyo.coins.base.g r7 = (com.yy.hiyo.coins.base.g) r6.U(com.yy.hiyo.coins.base.g.class);
        if (r7 == null) goto L10;
        GameCoinStateData r8 = r7.CL();
    L11:
        Intrinsics.e(r8);
        com.yy.base.event.kvo.a.a(r8, this, "onGameCoinCountChanged");
        return;
    L10:
        r8 = null;
        goto L11
    }

    public /* synthetic */ CoinOperationView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ View r3(CoinOperationView r0) {
        return s3(r0);
    }

    private static final View s3(CoinOperationView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        YYTextView r0 = new YYTextView(r1.getContext());
        r0.setTextSize(16.0f);
        r0.setTextColor(x0.b(R.color.black));
        FontUtils.d(r0, FontUtils.b(FontUtils.FontType.HagoNumber));
        return r0;
    }

    private final void u3() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.coins.base.g r1 = (com.yy.hiyo.coins.base.g) r0.U(com.yy.hiyo.coins.base.g.class);
        if (r1 == null) goto L7;
        long r2 = r1.BA();
    L9:
        if (r2 <= 1000000) goto L11;
        String r3 = p1.t(r2, 1);
    L12:
        TextSwitcher r4 = this.d;
        if (r4 == null) goto L15;
        View r5 = r4.getCurrentView();
    L17:
        if ((r5 instanceof TextView) == true) goto L19;
        return;
    L19:
        if (p1.k(((TextView) r5).getText().toString(), r3) == true) goto L25;
        TextSwitcher r6 = this.d;
        if (r6 == null) goto L26;
        r6.setText(r3);
        return;
    L26:
        return;
    L25:
        return;
    L15:
        r5 = null;
        goto L17
    L11:
        r3 = String.valueOf(r2);
    L7:
        r2 = 0;
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "gameCoinCount", sourceClass = GameCoinStateData.class, thread = 1)
    public final void onGameCoinCountChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        u3();
    }

    public final void t3() {
        com.yy.base.logger.m.l("CoinGuidePresenter", "playAwardAnim", new Object[0]);
        SVGAImageView r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.m() == false) goto L7;
        return;
    L7:
        com.yy.weight.extensions.k.Y(r0);
        r0.setLoops(1);
        r0.setCallback(new a(r0));
        RecycleImageView r2 = this.f;
        if (r2 == null) goto L10;
        int r3 = r2.getHeight();
    L11:
        r0.setTranslationY(r3 / 2.0f);
        DyResLoader r4 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r5 = com.yy.hiyo.gamelist.a.b;
        Intrinsics.checkNotNullExpressionValue(r5, "game_coins_award");
        r4.m(r0, r5, true);
        b.a.c();
        return;
    L10:
        r3 = w0.d(20.0f);
        goto L11
    }
}
