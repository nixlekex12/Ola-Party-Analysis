package com.yy.hiyo.bbs.bussiness.tag.tagcreate;

import android.app.Dialog;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements com.yy.framework.core.ui.dialog.frame.f {

    @Nullable
    private View.OnClickListener a;

    @Nullable
    private View.OnClickListener b;

    @NotNull
    private CharSequence c;

    @NotNull
    private CharSequence d;

    public g() {
        this.c = "";
        this.d = "";
    }

    public static /* synthetic */ void a(g r0, View r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void b(g r0, View r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void c(Dialog r0, View r1) {
        d(r0, r1);
    }

    private static final void d(Dialog r0, View r1) {
        r0.dismiss();
    }

    private static final void e(g r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        View.OnClickListener r3 = r1.a;
        if (r3 == null) goto L6;
        r3.onClick(r2);
        return;
    }

    private static final void f(g r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        View.OnClickListener r3 = r1.b;
        if (r3 == null) goto L6;
        r3.onClick(r2);
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public final void g(@Nullable View.OnClickListener r1) {
        this.a = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.q0;
    }

    public final void h(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void i(@Nullable View.OnClickListener r1) {
        this.b = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r3) {
        if (r3 == null) goto L4;
        r3.setContentView(R.layout.dialog_tag_create_failed);
    L4:
        if (r3 == null) goto L8;
        View r0 = r3.findViewById(R.id.close);
        if (r0 == null) goto L8;
        r0.setOnClickListener(new d(r3));
    L8:
        if (r3 == null) goto L12;
        TextView r1 = (TextView) r3.findViewById(R.id.tagCreateFailedFirstBtn);
        if (r1 == null) goto L12;
        r1.setText(this.c);
        r1.setOnClickListener(new e(this));
    L12:
        if (r3 == null) goto L17;
        TextView r4 = (TextView) r3.findViewById(R.id.tagCreateFailedSecondBtn);
        if (r4 == null) goto L18;
        r4.setText(this.d);
        r4.setOnClickListener(new f(this));
        return;
    L18:
        return;
    }

    public final void j(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }
}
