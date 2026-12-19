package com.yy.game.gamemodule.activity.mpl;

import android.content.Context;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.game.gamemodule.activity.mpl.ui.MplRankGameResultItemView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class MPLRankGameResultWindow extends DefaultWindow {

    @NotNull
    public static final a j = null;

    @NotNull
    private final com.yy.game.gamemodule.activity.mpl.a a;
    private final int b;

    @NotNull
    private final View c;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final MplRankGameResultItemView f;

    @NotNull
    private final MplRankGameResultItemView g;

    @NotNull
    private final MplRankGameResultItemView h;

    @NotNull
    private final YYImageView i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public MPLRankGameResultWindow(@Nullable Context r2, @NotNull com.yy.game.gamemodule.activity.mpl.a r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "uiCallBacks");
        super(r2, r3, "MPLRankGameResult");
        this.a = r3;
        this.b = r4;
        View r5 = View.inflate(r2, R.layout.mpl_game_result_rank_layout, getBaseLayer());
        Intrinsics.checkNotNullExpressionValue(r5, "inflate(context, R.layou…t_rank_layout, baseLayer)");
        this.c = r5;
        View r6 = findViewById(R.id.btn_join);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.btn_join)");
        this.d = (YYTextView) r6;
        View r7 = findViewById(R.id.item_new_goal);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.item_new_goal)");
        this.f = (MplRankGameResultItemView) r7;
        View r8 = findViewById(R.id.item_my_record);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.item_my_record)");
        MplRankGameResultItemView r9 = (MplRankGameResultItemView) r8;
        this.g = r9;
        View r10 = findViewById(R.id.item_chasing);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.item_chasing)");
        this.h = (MplRankGameResultItemView) r10;
        View r11 = findViewById(R.id.iv_back);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.iv_back)");
        this.i = (YYImageView) r11;
        Ac(this);
        xc(this);
        r9.T();
    }

    private static final void Ac(MPLRankGameResultWindow r1) {
        r1.setWindowType(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        r1.setNeedFullScreen(true);
    }

    private static final void Bc(MPLRankGameResultWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.y();
    }

    private static final void Cc(MPLRankGameResultWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.d();
    }

    private final void Fc() {
        this.f.setVisibility(0);
        this.h.setVisibility(0);
        float r0 = this.f.getHeight() + w0.d(14.0f);
        float r2 = this.h.getHeight() + w0.d(14.0f);
        TranslateAnimation r1 = new TranslateAnimation(0.0f, 0.0f, r0, 0.0f);
        TranslateAnimation r3 = new TranslateAnimation(0.0f, 0.0f, -r2, 0.0f);
        r1.setDuration(1000);
        r1.setInterpolator(new DecelerateInterpolator());
        r3.setDuration(1000);
        r3.setInterpolator(new DecelerateInterpolator());
        this.f.startAnimation(r1);
        this.h.startAnimation(r3);
    }

    public static /* synthetic */ void uc(MPLRankGameResultWindow r0, View r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void wc(MPLRankGameResultWindow r0, View r1) {
        Bc(r0, r1);
    }

    private static final void xc(final MPLRankGameResultWindow r2) {
        r2.d.setOnClickListener(new g(r2));
        r2.i.setOnClickListener(new h(r2));
    }

    public final void Ec(@NotNull List<e> r7) {
        Intrinsics.checkNotNullParameter(r7, "gameResults");
        m.l("MPLRankGameResultWindow", "onSettleFinished,gameResults:" + r7, new Object[0]);
        int r0 = r7.size();
        if (r0 != 1) goto L5;
        this.g.S(r7.get(0), this.b);
        return;
    L5:
        if (r0 != 2) goto L7;
        m.d("MPLRankGameResultWindow", "gameResults size is 2", new Object[0]);
        return;
    L7:
        if (r0 == 3) goto L9;
        m.d("MPLRankGameResultWindow", "gameResults count is error," + r7.size(), new Object[0]);
        return;
    L9:
        this.f.S(r7.get(0), this.b);
        this.g.S(r7.get(1), this.b);
        this.h.S(r7.get(2), this.b);
        Fc();
    }
}
