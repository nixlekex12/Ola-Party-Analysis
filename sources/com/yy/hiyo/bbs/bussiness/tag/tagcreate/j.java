package com.yy.hiyo.bbs.bussiness.tag.tagcreate;

import android.app.Dialog;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.hiyo.bbs.b1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements com.yy.framework.core.ui.dialog.frame.f {
    private final int a;

    public j(int r1) {
        this.a = r1;
    }

    public static /* synthetic */ void a(Dialog r0, View r1) {
        b(r0, r1);
    }

    private static final void b(Dialog r0, View r1) {
        r0.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.p0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r15) {
        b1.a.E(this.a);
        if (r15 == null) goto L5;
        r15.setContentView(R.layout.dialog_tag_create_tip);
    L5:
        if (r15 == null) goto L9;
        View r0 = r15.findViewById(R.id.close);
        if (r0 == null) goto L9;
        r0.setOnClickListener(new i(r15));
    L9:
        if (r15 == null) goto L14;
        TextView r1 = (TextView) r15.findViewById(R.id.tagCreateTip);
        if (r1 == null) goto L15;
        String r2 = r15.getContext().getString(R.string.summary_tag_create_tip);
        Intrinsics.checkNotNullExpressionValue(r2, "init$lambda$2$lambda$1");
        r1.setText(Html.fromHtml(kotlin.text.h.J(kotlin.text.h.J(kotlin.text.h.J(kotlin.text.h.J(kotlin.text.h.J(kotlin.text.h.J(r2, "<h1>", "<p><font color=\"#000000\"><big><b>", false, 4, null), "</h1>", "</b></big></font></p>", false, 4, null), "<h2>", "<p><font color=\"#000000\"><b>", false, 4, null), "</h2>", "</b></font></p>", false, 4, null), "<p>", "<p><font color=\"#000000\">", false, 4, null), "</p>", "</font></p>", false, 4, null)));
        return;
    L15:
        return;
    }
}
