package com.yy.hiyo.channel.plugins.party3d.camp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.bean.CampData;
import com.yy.hiyo.channel.base.bean.l1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.party3d.databinding.t;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ScoreboardPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {
    private t h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    public ScoreboardPresenter() {
        this.i = new com.yy.base.event.kvo.helper.a(this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.i.a();
    }

    @KvoMethodAnnotation(name = "kvo_football_score", sourceClass = CampData.class)
    public final void onScoreChange(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "kvoEventIntent");
        l1 r6 = (l1) r5.o();
        if (r6 == null) goto L13;
        t r0 = this.h;
        t r1 = null;
        if (r0 != null) goto L7;
        Intrinsics.x("binding");
        r0 = null;
    L7:
        r0.i.setText(String.valueOf(r6.b()));
        t r2 = this.h;
        if (r2 != null) goto L10;
        Intrinsics.x("binding");
    L11:
        r1.h.setText(String.valueOf(r6.a()));
        return;
    L10:
        r1 = r2;
        goto L11
    }

    public final void setVisible(boolean r3) {
        if (getChannel().M2().J1().a().getShowFootballUI() == true) goto L6;
        if (r3 == false) goto L6;
        return;
    L6:
        t r0 = this.h;
        if (r0 != null) goto L9;
        Intrinsics.x("binding");
        r0 = null;
    L9:
        ConstraintLayout r1 = r0.b();
        Intrinsics.checkNotNullExpressionValue(r1, "binding.root");
        if (r3 == false) goto L12;
        int r4 = 0;
    L13:
        r1.setVisibility(r4);
        return;
    L12:
        r4 = 8;
        goto L13
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        if ((r5 instanceof YYPlaceHolderView) == false) goto L23;
        YYPlaceHolderView r6 = (YYPlaceHolderView) r5;
        Context r1 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "container.context");
        LayoutInflater r2 = LayoutInflater.from(r1);     // Catch: Exception -> L7
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L7
        t r0 = t.c(r2);     // Catch: Exception -> L7
    L9:
        this.h = r0;
        t r3 = null;
        if (r0 != null) goto L12;
        Intrinsics.x("binding");
        r0 = null;
    L12:
        YYTextView r4 = r0.h;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.tvBlue");
        k.H(r4);
        t r7 = this.h;
        if (r7 != null) goto L15;
        Intrinsics.x("binding");
        r7 = null;
    L15:
        YYTextView r8 = r7.i;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.tvRed");
        k.H(r8);
        t r9 = this.h;
        if (r9 != null) goto L18;
        Intrinsics.x("binding");
    L19:
        ConstraintLayout r10 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r10, "binding.root");
        r6.c(r10);
        setVisible(false);
        this.i.d(getChannel().M2().J1().a());
        return;
    L18:
        r3 = r9;
    L7:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r11 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r0 = t.c(r11);
        goto L9
    }
}
