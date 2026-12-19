package com.yy.hiyo.channel.service.role.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.z2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class e extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private final com.yy.hiyo.channel.service.role.a a;

    @NotNull
    private final me.drakeet.multitype.f b;

    @NotNull
    private final me.drakeet.multitype.f c;

    public e(@NotNull com.yy.hiyo.channel.service.role.a r11, @NotNull Context r12) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r12, "context");
        super(r12, R.style.normal_yydialog);
        this.a = r11;
        this.b = new me.drakeet.multitype.f(r11.b());
        this.c = new me.drakeet.multitype.f(r11.c());
        LayoutInflater r13 = LayoutInflater.from(r12);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");     // Catch: Exception -> L5
        z2 r14 = z2.c(r13);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r14, "bindingInflate(context, …erDialogBinding::inflate)");
        YYTextView r1 = r14.f;
        if (this.a.a() == false) goto L10;
        int r2 = R.string.tips_family_barrier_not_reach_one;
    L11:
        r1.setText(r2);
        setContentView(r14.b());
        r14.b.setOnClickListener(new d(this));
        this.b.w(String.class, f.f.a());
        this.c.w(String.class, g.f.a());
        float r9 = 10;
        r14.c.addItemDecoration(new com.yy.appbase.ui.widget.recycler.c(0, w0.d(r9), 0, 0, 12, null));
        com.yy.weight.c r0 = new com.yy.weight.c(r12, 1, w0.d(r9));
        Drawable r3 = x0.e(R.drawable.shape_family_divider);
        Intrinsics.checkNotNullExpressionValue(r3, "getDrawable(R.drawable.shape_family_divider)");
        r0.setDrawable(r3);
        r14.g.addItemDecoration(r0);
        r14.c.setLayoutManager(new LinearLayoutManager(r12));
        r14.g.setLayoutManager(new LinearLayoutManager(r12));
        r14.c.setAdapter(this.b);
        r14.g.setAdapter(this.c);
        setCanceledOnTouchOutside(false);
        return;
    L10:
        r2 = R.string.tips_family_barrier_not_reach_all;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r12, e);
        LayoutInflater r15 = LayoutInflater.from(r12);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        r14 = z2.c(r15);
        goto L7
    }

    public static /* synthetic */ void p(e r0, View r1) {
        r(r0, r1);
    }

    private static final void r(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.hide();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        Window r0 = getWindow();
        Intrinsics.e(r0);
        WindowManager.LayoutParams r1 = r0.getAttributes();
        Window r2 = getWindow();
        if (r2 == null) goto L7;
        View r3 = r2.getDecorView();
        if (r3 == null) goto L7;
        float r4 = 40;
        r3.setPadding(w0.d(r4), 0, w0.d(r4), 0);
    L7:
        r1.gravity = 17;
        r1.width = -1;
        r1.height = -2;
        Window r5 = getWindow();
        if (r5 == null) goto L12;
        r5.setAttributes(r1);
        return;
    }
}
