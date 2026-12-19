package com.yy.hiyo.plugintools.pk;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.plugintools.databinding.l;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PkTypeSelectPanel extends YYConstraintLayout {

    @NotNull
    private final Context d;

    @NotNull
    private final a f;

    @NotNull
    private final l g;

    @NotNull
    private final j h;

    @Nullable
    private AbsChannelWindow i;

    public PkTypeSelectPanel(@NotNull Context r4, @NotNull a r5) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.d = r4;
        this.f = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        l r7 = l.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…lectViewBinding::inflate)");
        this.g = r7;
        this.h = k.b(new PkTypeSelectPanel$mPanel$2(this));
        t3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = l.c(r8, this, true);
        goto L7
    }

    private final com.yy.framework.core.ui.l getMPanel() {
        return (com.yy.framework.core.ui.l) this.h.getValue();
    }

    public static /* synthetic */ void r3(PkTypeSelectPanel r0, View r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void s3(PkTypeSelectPanel r0, View r1) {
        u3(r0, r1);
    }

    private final void t3() {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        getMPanel().setShowAnim(getMPanel().createBottomShowAnimation());
        getMPanel().setHideAnim(getMPanel().createBottomHideAnimation());
        getMPanel().setContent(this, r0);
        this.g.c.setOnClickListener(new b(this));
        this.g.i.setOnClickListener(new c(this));
    }

    private static final void u3(PkTypeSelectPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.sd();
    }

    private static final void v3(PkTypeSelectPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.D2();
    }

    public final void a0(@Nullable AbsChannelWindow r3) {
        this.i = r3;
        if (r3 == null) goto L8;
        e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L9;
        r4.xc(getMPanel(), true);
        return;
    L9:
        return;
    }

    @NotNull
    public final a getCallback() {
        return this.f;
    }

    @NotNull
    public final Context getMContext() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setIsShowPkIncome(boolean r3) {
        YYImageView r0 = this.g.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.audioPkSelected");
        if (r3 == false) goto L8;
        if (r0.getVisibility() == 0) goto L11;
        r0.setVisibility(0);
        return;
    L11:
        return;
    L8:
        if (r0.getVisibility() == 8) goto L13;
        r0.setVisibility(8);
        return;
    }

    public final void w3(boolean r5) {
        YYImageView r0 = this.g.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.innerPkBg");
        int r3 = r0.getVisibility();
        if (r5 == false) goto L6;
        if (r3 == 0) goto L8;
        r0.setVisibility(0);
    L8:
        YYImageView r1 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.innerPKFlag");
        int r4 = r1.getVisibility();
        if (r5 == false) goto L12;
        if (r4 == 0) goto L14;
        r1.setVisibility(0);
    L14:
        YYTextView r2 = this.g.k;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.innerPkTittleTv");
        int r6 = r2.getVisibility();
        if (r5 == false) goto L18;
        if (r6 == 0) goto L20;
        r2.setVisibility(0);
    L20:
        YYTextView r7 = this.g.j;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.innerPkDecsTv");
        if (r5 == false) goto L26;
        if (r7.getVisibility() == 0) goto L29;
        r7.setVisibility(0);
        return;
    L29:
        return;
    L26:
        if (r7.getVisibility() == 8) goto L31;
        r7.setVisibility(8);
        return;
    L31:
        return;
    L18:
        if (r6 == 8) goto L20;
        r2.setVisibility(8);
        goto L20
    L12:
        if (r4 == 8) goto L14;
        r1.setVisibility(8);
        goto L14
    L6:
        if (r3 == 8) goto L8;
        r0.setVisibility(8);
        goto L8
    }
}
