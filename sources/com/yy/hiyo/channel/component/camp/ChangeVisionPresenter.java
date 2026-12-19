package com.yy.hiyo.channel.component.camp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.databinding.n1;
import com.yy.weight.bubble.BubbleFrameLayout;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.g;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChangeVisionPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a i = null;

    @NotNull
    private String h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public ChangeVisionPresenter() {
        this.h = "main";
    }

    public static /* synthetic */ void jf(ChangeVisionPresenter r0, n1 r1, g r2, View r3) {
        rf(r0, r1, r2, r3);
    }

    public static /* synthetic */ void kf(ChangeVisionPresenter r0, n1 r1, g r2, View r3) {
        qf(r0, r1, r2, r3);
    }

    public static /* synthetic */ void lf(ChangeVisionPresenter r0, n1 r1, g r2, View r3) {
        sf(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void mf(ChangeVisionPresenter r0, String r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void nf(ChangeVisionPresenter r0, n1 r1) {
        r0.vf(r1);
    }

    private final void pf(final n1 r3, final g r4) {
        vf(r3);
        r3.b.setOnClickListener(new com.yy.hiyo.channel.component.camp.a(this, r3, r4));
        r3.d.setOnClickListener(new b(this, r3, r4));
        r3.c.setOnClickListener(new c(this, r3, r4));
    }

    private static final void qf(ChangeVisionPresenter r0, n1 r1, g r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$binding");
        Intrinsics.checkNotNullParameter(r2, "$pop");
        r0.tf("main", r1, r2);
    }

    private static final void rf(ChangeVisionPresenter r0, n1 r1, g r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$binding");
        Intrinsics.checkNotNullParameter(r2, "$pop");
        r0.tf("football", r1, r2);
    }

    private static final void sf(ChangeVisionPresenter r0, n1 r1, g r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$binding");
        Intrinsics.checkNotNullParameter(r2, "$pop");
        r0.tf("fishing", r1, r2);
    }

    private final void tf(String r2, n1 r3, g r4) {
        this.h = r2;
        ((ICampGamePresenter) getPresenter(ICampGamePresenter.class)).jf(r2);
        vf(r3);
        r4.dismiss();
        String r5 = this.h;
        if (Intrinsics.c(r5, "main") == false) goto L6;
        int r6 = 1;
    L9:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "change_view").p("game_id", cf()).p("room_id", e()).p("view_type", String.valueOf(r6)));
        return;
    L6:
        if (Intrinsics.c(r5, "football") == false) goto L8;
        r6 = 2;
        goto L9
    L8:
        r6 = 3;
        goto L9
    }

    private final void vf(n1 r6) {
        YYImageView r0 = r6.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivCampChosen");
        int r2 = 4;
        if ((!Intrinsics.c(this.h, "main")) == false) goto L5;
        int r1 = 4;
    L6:
        r0.setVisibility(r1);
        YYImageView r3 = r6.k;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.ivFootballChosen");
        if ((!Intrinsics.c(this.h, "football")) == false) goto L9;
        int r4 = 4;
    L10:
        r3.setVisibility(r4);
        YYImageView r7 = r6.i;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.ivFishingChosen");
        if ((!Intrinsics.c(this.h, "fishing")) == true) goto L14;
        r2 = 0;
    L14:
        r7.setVisibility(r2);
        return;
    L9:
        r4 = 0;
        goto L10
    L5:
        r1 = 0;
        goto L6
    }

    public final void uf(@NotNull View r7) {
        Intrinsics.checkNotNullParameter(r7, "anchorView");
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        View r2 = bf().o();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup r3 = (ViewGroup) r2;
        LayoutInflater r4 = LayoutInflater.from(r1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");     // Catch: Exception -> L5
        final n1 r0 = n1.c(r4, r3, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(\n        …inding::inflate\n        )");
        BubbleFrameLayout r5 = r0.b();
        BubbleFrameLayout r6 = r0.b();
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.weight.bubble.BubbleStyle");
        g r8 = new g(r5, r6);
        pf(r0, r8);
        ((ICampGamePresenter) getPresenter(ICampGamePresenter.class)).kf(new ChangeVisionPresenter$showMenu$1(this, r0));
        r0.b().measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        r8.l(false);
        r8.m(true);
        r8.q(r7, BubbleStyle.ArrowDirection.Down);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r9 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r0 = n1.c(r9, r3, false);
        goto L7
    }
}
