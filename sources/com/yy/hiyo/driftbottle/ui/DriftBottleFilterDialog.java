package com.yy.hiyo.driftbottle.ui;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import biz.ESexType;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class DriftBottleFilterDialog extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private final com.yy.hiyo.driftbottle.databinding.b a;
    private int b;

    @Nullable
    private Function1<? super Integer, Unit> c;

    public DriftBottleFilterDialog(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, R.style.cTransparentDialog);
        com.yy.hiyo.driftbottle.databinding.b r4 = com.yy.hiyo.driftbottle.databinding.b.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r4, "inflate(layoutInflater)");
        this.a = r4;
        this.b = -1;
        setContentView(r4.b());
        Window r5 = getWindow();
        if (r5 == null) goto L5;
        WindowManager.LayoutParams r6 = r5.getAttributes();
    L6:
        if (r6 == null) goto L8;
        r6.gravity = 80;
        r6.width = -1;
        r6.height = CommonExtensionsKt.d(208).intValue();
    L8:
        Window r0 = getWindow();
        if (r0 == null) goto L13;
        View r1 = r0.getDecorView();
        if (r1 == null) goto L13;
        r1.setPadding(0, 0, 0, 0);
    L13:
        Window r2 = getWindow();
        if (r2 == null) goto L17;
        r2.setAttributes(r6);
    L17:
        s();
        return;
    L5:
        r6 = null;
        goto L6
    }

    public static final /* synthetic */ Function1 p(DriftBottleFilterDialog r0) {
        return r0.c;
    }

    public static final /* synthetic */ int r(DriftBottleFilterDialog r0) {
        return r0.b;
    }

    private final void s() {
        k.k(this.a.d, 0, new DriftBottleFilterDialog$initListener$1(this), 1, null);
        k.k(this.a.g, 0, new DriftBottleFilterDialog$initListener$2(this), 1, null);
        k.k(this.a.b, 0, new DriftBottleFilterDialog$initListener$3(this), 1, null);
        k.k(this.a.c, 0, new DriftBottleFilterDialog$initListener$4(this), 1, null);
    }

    public final void v(int r7) {
        if (this.b != r7) goto L5;
        return;
    L5:
        this.b = r7;
        if (r7 != ESexType.ESTFemale.getValue()) goto L10;
        this.a.d.setBackgroundResource(R.drawable.bg_black_33_5p);
        this.a.d.setTypeface(null, 0);
        this.a.g.setBackgroundResource(R.drawable.bg_ffffff0d_1p_5p);
        this.a.g.setTypeface(null, 1);
    L8:
        this.a.b.setBackgroundResource(R.drawable.bg_black_33_5p);
        this.a.b.setTypeface(null, 0);
        return;
    L10:
        if (r7 != ESexType.ESTMale.getValue()) goto L12;
        this.a.d.setBackgroundResource(R.drawable.bg_ffffff0d_1p_5p);
        this.a.d.setTypeface(null, 1);
        this.a.g.setBackgroundResource(R.drawable.bg_black_33_5p);
        this.a.g.setTypeface(null, 0);
        goto L8
    L12:
        this.a.d.setBackgroundResource(R.drawable.bg_black_33_5p);
        this.a.d.setTypeface(null, 0);
        this.a.g.setBackgroundResource(R.drawable.bg_black_33_5p);
        this.a.g.setTypeface(null, 0);
        this.a.b.setBackgroundResource(R.drawable.bg_ffffff0d_1p_5p);
        this.a.b.setTypeface(null, 1);
    }

    public final void z(@NotNull Function1<? super Integer, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.c = r2;
    }
}
