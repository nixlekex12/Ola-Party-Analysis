package com.yy.hiyo.channel.plugins.radio.fansclub;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.n;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    private final View a;

    @Nullable
    private PopupWindow b;

    @NotNull
    private final View c;

    @NotNull
    private final View d;

    @NotNull
    private final YYSvgaImageView e;

    @NotNull
    private final YYTextView f;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ d a;
        final /* synthetic */ b b;

        a(d r1, b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r3) {
            if (r3 == null) goto L11;
            d r4 = this.a;
            b r0 = this.b;
            PopupWindow r1 = d.h(r4);
            if (r1 == null) goto L6;
            Boolean r2 = Boolean.valueOf(r1.isShowing());
        L8:
            if (com.yy.appbase.extension.a.a(r2) == false) goto L12;
            d.f(r4).setCallback(r0);
            d.f(r4).A();
            return;
        L12:
            return;
        L6:
            r2 = null;
            goto L8
        }
    }

    public static final class b extends com.yy.appbase.callback.g {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            com.yy.weight.extensions.k.Y(d.g(this.a));
        }
    }

    public d(@NotNull Context r7, @NotNull final View.OnClickListener r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "clickListener");
        View r9 = View.inflate(r7, R.layout.layout_fans_club_bubble_guide, null);
        this.a = r9;
        View r0 = r9.findViewById(R.id.fansClubTopView);
        Intrinsics.checkNotNullExpressionValue(r0, "bubble.findViewById(R.id.fansClubTopView)");
        this.c = r0;
        View r2 = r9.findViewById(R.id.fansClubArrowTv);
        Intrinsics.checkNotNullExpressionValue(r2, "bubble.findViewById(R.id.fansClubArrowTv)");
        this.d = r2;
        View r4 = r9.findViewById(R.id.fansClubArrowIv);
        Intrinsics.checkNotNullExpressionValue(r4, "bubble.findViewById(R.id.fansClubArrowIv)");
        this.e = (YYSvgaImageView) r4;
        View r10 = r9.findViewById(R.id.fansClubArrowTv);
        Intrinsics.checkNotNullExpressionValue(r10, "bubble.findViewById(R.id.fansClubArrowTv)");
        this.f = (YYTextView) r10;
        r0.setOnClickListener(new com.yy.hiyo.channel.plugins.radio.fansclub.a(r8));
        r2.setOnClickListener(new com.yy.hiyo.channel.plugins.radio.fansclub.b(this));
    }

    public static /* synthetic */ void a(View.OnClickListener r0, View r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void b(d r0, View r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void c(PopupWindow.OnDismissListener r0) {
        k(r0);
    }

    private static final void d(View.OnClickListener r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$clickListener");
        r1.onClick(r2);
    }

    private static final void e(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.i();
    }

    public static final /* synthetic */ YYSvgaImageView f(d r0) {
        return r0.e;
    }

    public static final /* synthetic */ YYTextView g(d r0) {
        return r0.f;
    }

    public static final /* synthetic */ PopupWindow h(d r0) {
        return r0.b;
    }

    private static final void k(PopupWindow.OnDismissListener r1) {
        Intrinsics.checkNotNullParameter(r1, "$listener");
        r1.onDismiss();
    }

    private final void l() {
        b r0 = new b(this);
        DyResLoader r1 = DyResLoader.a;
        YYSvgaImageView r2 = this.e;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.channel.creator.base.a.a;
        Intrinsics.checkNotNullExpressionValue(r3, "fans_club_create_guide");
        r1.k(r2, r3, new a(this, r0));
    }

    public final void i() {
        PopupWindow r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isShowing() == false) goto L9;
        r0.dismiss();
        return;
    }

    public final void j(@NotNull View r5, @NotNull final PopupWindow.OnDismissListener r6) {
        Intrinsics.checkNotNullParameter(r5, "rootView");
        Intrinsics.checkNotNullParameter(r6, "listener");
        PopupWindow r0 = this.b;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isShowing());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L9;
        return;
    L9:
        if (r5.getWidth() > 0) goto L11;
        return;
    L11:
        if (r5.getHeight() <= 0) goto L20;
        ConstraintLayout.LayoutParams r2 = new ConstraintLayout.LayoutParams(r5.getWidth(), r5.getHeight());
        this.c.setLayoutParams(r2);
        if (this.b != null) goto L16;
        PopupWindow r3 = new PopupWindow(this.a, -2, -2);
        r3.setOutsideTouchable(true);
        r3.setBackgroundDrawable(new ColorDrawable(0));
        r3.setOnDismissListener(new c(r6));
        this.b = r3;
    L16:
        PopupWindow r7 = this.b;
        Intrinsics.e(r7);
        n.c(r7, r5, 0, -r5.getHeight(), 8388627);
        l();
        return;
    L20:
        return;
    L5:
        r1 = null;
        goto L7
    }
}
