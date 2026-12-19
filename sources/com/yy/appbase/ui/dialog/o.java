package com.yy.appbase.ui.dialog;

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

/* JADX INFO: loaded from: classes5.dex */
public final class o implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private String a;

    @NotNull
    private String b;

    @NotNull
    private CharSequence c;
    private boolean d;

    @Nullable
    private Function0<Unit> f;

    @Nullable
    private FontUtils.FontType g;

    public o() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = true;
    }

    public static /* synthetic */ void a(Dialog r0, View r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void b(o r0, Dialog r1, View r2) {
        c(r0, r1, r2);
    }

    private static final void c(o r0, Dialog r1, View r2) {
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
        return com.yy.framework.core.ui.dialog.frame.g.d;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull final Dialog r5) {
        Intrinsics.checkNotNullParameter(r5, "dialog");
        r5.setCancelable(this.d);
        r5.setCanceledOnTouchOutside(this.d);
        Window r0 = r5.getWindow();
        if (r0 == null) goto L18;
        r0.setContentView(R.layout.layout_confirm_title_dialog_new);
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
        r3.setOnClickListener(new m(this, r5));
        ((RecycleImageView) r0.findViewById(R.id.close_icon)).setOnClickListener(new n(r5));
        return;
    }
}
