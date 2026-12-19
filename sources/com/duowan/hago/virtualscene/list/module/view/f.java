package com.duowan.hago.virtualscene.list.module.view;

import android.app.Dialog;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.FontUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private String a;

    @NotNull
    private CharSequence b;

    @NotNull
    private CharSequence c;
    private boolean d;

    @Nullable
    private Function0<Unit> f;

    @Nullable
    private FontUtils.FontType g;

    @NotNull
    private CharSequence h;

    @NotNull
    private CharSequence i;

    public f() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = true;
        this.h = "";
        this.i = "";
    }

    public static /* synthetic */ void a(Dialog r0, View r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void b(f r0, Dialog r1, View r2) {
        c(r0, r1, r2);
    }

    private static final void c(f r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$dialog");
        Function0<Unit> r3 = r0.f;
        if (r3 == null) goto L5;
        r3.invoke();
    L5:
        r1.dismiss();
    }

    private static final void d(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        r0.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public final void e(boolean r1) {
        this.d = r1;
    }

    public final void f(@Nullable Function0<Unit> r1) {
        this.f = r1;
    }

    public final void g(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.H1;
    }

    public final void h(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void i(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull final Dialog r6) {
        Intrinsics.checkNotNullParameter(r6, "dialog");
        r6.setCancelable(this.d);
        r6.setCanceledOnTouchOutside(this.d);
        Window r0 = r6.getWindow();
        if (r0 == null) goto L26;
        r0.setContentView(R.layout.dialog_theme_purchase);
        TextView r1 = (TextView) r0.findViewById(R.id.titleTv);
        if (TextUtils.isEmpty(this.a) == true) goto L7;
        r1.setText(this.a);
    L7:
        TextView r2 = (TextView) r0.findViewById(R.id.contentTv);
        if (TextUtils.isEmpty(this.b) == true) goto L10;
        r2.setText(this.b);
    L10:
        TextView r3 = (TextView) r0.findViewById(R.id.confirmTv);
        if (TextUtils.isEmpty(this.c) == true) goto L13;
        r3.setText(this.c);
    L13:
        FontUtils.FontType r4 = this.g;
        if (r4 == null) goto L16;
        Intrinsics.checkNotNullExpressionValue(r3, "tvConfirm");
        com.yy.weight.extensions.k.D(r3, r4);
    L16:
        TextView r5 = (TextView) r0.findViewById(R.id.tv_theme_exp);
        if (TextUtils.isEmpty(this.h) == true) goto L19;
        r5.setText(this.h);
    L20:
        TextView r7 = (TextView) r0.findViewById(R.id.tv_crystal);
        TextView r8 = (TextView) r0.findViewById(R.id.tv_leftover);
        if (TextUtils.isEmpty(this.i) == true) goto L23;
        r7.setText(this.i);
    L24:
        r3.setOnClickListener(new d(this, r6));
        ((RecycleImageView) r0.findViewById(R.id.close_icon)).setOnClickListener(new e(r6));
        return;
    L23:
        Intrinsics.checkNotNullExpressionValue(r7, "tvCrystal");
        com.yy.weight.extensions.k.E(r7);
        Intrinsics.checkNotNullExpressionValue(r8, "tvLeftOver");
        com.yy.weight.extensions.k.E(r8);
        goto L24
    L19:
        Intrinsics.checkNotNullExpressionValue(r5, "tvThemeExp");
        com.yy.weight.extensions.k.E(r5);
        goto L20
    }

    public final void j(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void k(@Nullable FontUtils.FontType r1) {
        this.g = r1;
    }

    public final void l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
