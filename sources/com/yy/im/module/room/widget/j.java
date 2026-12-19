package com.yy.im.module.room.widget;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class j implements com.yy.framework.core.ui.dialog.frame.f {

    @Nullable
    private Dialog a;

    @Nullable
    private View b;

    @Nullable
    private Context c;

    @Nullable
    private RecycleImageView d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYTextView g;

    public j() {
    }

    public static /* synthetic */ void a(j r0, View r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void b(j r0, View r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void c(Dialog r0, int r1) {
        e(r0, r1);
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
        r4.setOnSystemUiVisibilityChangeListener(new g(r3));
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

    private final void f() {
        View r0 = this.b;
        YYTextView r1 = null;
        if (r0 == null) goto L5;
        RecycleImageView r2 = (RecycleImageView) r0.findViewById(R.id.closeIv);
    L6:
        this.d = r2;
        if (r2 == null) goto L9;
        r2.setOnClickListener(new h(this));
    L9:
        View r3 = this.b;
        if (r3 == null) goto L12;
        YYTextView r4 = (YYTextView) r3.findViewById(R.id.dialogBtn);
    L13:
        this.f = r4;
        if (r4 == null) goto L16;
        r4.setOnClickListener(new i(this));
    L16:
        View r5 = this.b;
        if (r5 == null) goto L19;
        r1 = (YYTextView) r5.findViewById(R.id.dialogContent);
    L19:
        this.g = r1;
        if (r1 == null) goto L24;
        r1.setText(x0.l(R.string.tips_im_mt_manga_dialog_content, new Object[]{x0.k(R.string.hago_app_name), x0.k(R.string.hago_app_name)}));
        return;
    L24:
        return;
    L12:
        r4 = null;
        goto L13
    L5:
        r2 = null;
        goto L6
    }

    private static final void g(j r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Dialog r2 = r0.a;
        if (r2 == null) goto L6;
        r2.dismiss();
        return;
    }

    private static final void h(j r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Dialog r2 = r0.a;
        if (r2 == null) goto L6;
        r2.dismiss();
        return;
    }

    private final void i(Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L8;
        r1.gravity = 17;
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
        return com.yy.framework.core.ui.dialog.frame.g.n2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r4) {
        this.a = r4;
        if (r4 == null) goto L6;
        this.c = r4.getContext();
        i(r4);
        View r0 = LayoutInflater.from(this.c).inflate(R.layout.im_layout_manga_planet_dialog, null);
        this.b = r0;
        Intrinsics.e(r0);
        r4.setContentView(r0);
        f();
        d(r4);
        return;
    }
}
