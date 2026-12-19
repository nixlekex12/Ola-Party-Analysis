package com.hago.android.discover.modules.match.matchtool.mask;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final com.hago.android.discover.modules.match.callback.a a;

    @Nullable
    private Dialog b;

    @Nullable
    private View c;

    @Nullable
    private Context d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYTextView g;

    @Nullable
    private YYTextView h;

    public d(@NotNull com.hago.android.discover.modules.match.callback.a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    public static /* synthetic */ void a(d r0, View r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void b(Dialog r0, int r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void c(DialogInterface r0) {
        f(r0);
    }

    private final void d(final Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        View r1 = r0.getDecorView();
    L6:
        if (r1 == null) goto L9;
        r1.setSystemUiVisibility(2050);
    L9:
        Window r2 = r3.getWindow();
        if (r2 == null) goto L15;
        View r4 = r2.getDecorView();
        if (r4 == null) goto L16;
        r4.setOnSystemUiVisibilityChangeListener(new b(r3));
        return;
    L16:
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void e(Dialog r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Window r2 = r0.getWindow();
        if (r2 == null) goto L5;
        View r3 = r2.getDecorView();
    L6:
        if (r3 == null) goto L10;
        r3.setSystemUiVisibility(4354);
        return;
    L10:
        return;
    L5:
        r3 = null;
        goto L6
    }

    private static final void f(DialogInterface r0) {
    }

    private final void g() {
        View r0 = this.c;
        YYTextView r1 = null;
        if (r0 == null) goto L5;
        YYTextView r2 = (YYTextView) r0.findViewById(R.id.plantTv);
    L6:
        this.f = r2;
        View r3 = this.c;
        if (r3 == null) goto L9;
        YYTextView r4 = (YYTextView) r3.findViewById(R.id.contentTv);
    L10:
        this.g = r4;
        View r5 = this.c;
        if (r5 == null) goto L13;
        r1 = (YYTextView) r5.findViewById(R.id.toMaskBtn);
    L13:
        this.h = r1;
        YYTextView r6 = this.f;
        if (r6 == null) goto L17;
        r6.setText(x0.l(R.string.tip_mask_match_dialog_hago_plant, new Object[]{x0.k(R.string.hago_app_name)}));
    L17:
        YYTextView r7 = this.g;
        if (r7 == null) goto L21;
        r7.setText(x0.l(R.string.tip_mask_match_dialog_content, new Object[]{x0.k(R.string.hago_app_name)}));
    L21:
        YYTextView r8 = this.h;
        if (r8 == null) goto L25;
        r8.setOnClickListener(new c(this));
        return;
    L25:
        return;
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    private static final void h(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onClick();
    }

    private final void i(Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L8;
        r1.gravity = 80;
        r1.width = -1;
        Window r2 = r3.getWindow();
        Intrinsics.e(r2);
        r2.setAttributes(r1);
    L8:
        Window r4 = r3.getWindow();
        if (r4 == null) goto L11;
        r4.clearFlags(131072);
    L11:
        Window r5 = r3.getWindow();
        if (r5 == null) goto L15;
        r5.setSoftInputMode(4);
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.m2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r4) {
        this.b = r4;
        if (r4 == null) goto L6;
        this.d = r4.getContext();
        i(r4);
        View r0 = LayoutInflater.from(this.d).inflate(R.layout.layout_mask_match_info_dialog, null);
        this.c = r0;
        Intrinsics.e(r0);
        r4.setContentView(r0);
        g();
        r4.setOnDismissListener(new a());
        d(r4);
        return;
    }
}
