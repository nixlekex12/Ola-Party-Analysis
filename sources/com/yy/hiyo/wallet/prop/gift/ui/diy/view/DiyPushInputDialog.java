package com.yy.hiyo.wallet.prop.gift.ui.diy.view;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.l3;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.base.utils.a0;
import com.yy.hiyo.wallet.databinding.n;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.GetPropsPartsResult;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class DiyPushInputDialog extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private final DiyGiftInputView a;

    @NotNull
    private final n b;

    @Nullable
    private com.yy.appbase.util.n.a c;

    @Nullable
    private h d;

    public static final class a extends com.yy.appbase.util.n.a {
        final /* synthetic */ DiyPushInputDialog k;

        a(DiyPushInputDialog r1, YYScrollView r2) {
            this.k = r1;
            super(r2);
        }

        @Override // com.yy.appbase.util.n.a
        public void d(boolean r1, int r2) {
            if (r1 == true) goto L5;
            this.k.dismiss();
            return;
        }
    }

    public DiyPushInputDialog(@NotNull Context r2, @NotNull DiyGiftInputView r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "inputView");
        super(r2, R.style.cTransparentDialog);
        this.a = r3;
        n r4 = n.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r4, "inflate(layoutInflater)");
        this.b = r4;
        setContentView(r4.b());
        Window r5 = getWindow();
        if (r5 == null) goto L5;
        r5.clearFlags(131072);
    L5:
        Window r6 = getWindow();
        if (r6 == null) goto L8;
        r6.setSoftInputMode(4);
    L8:
        B();
        v();
    }

    private final void B() {
        Window r0 = getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L8;
        r1.gravity = 80;
        r1.width = -1;
        r1.height = -1;
    L8:
        Window r2 = getWindow();
        if (r2 == null) goto L13;
        View r3 = r2.getDecorView();
        if (r3 == null) goto L13;
        r3.setPadding(0, 0, 0, 0);
    L13:
        Window r4 = getWindow();
        if (r4 == null) goto L18;
        r4.setAttributes(r1);
        return;
    L18:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void F(DiyPushInputDialog r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.s();
        r1.a.setInputViewVisible(false);
        h r3 = r1.d;
        if (r3 == null) goto L6;
        r3.a(false);
        return;
    }

    private final void H() {
        K();
        EditText r0 = this.a.getEditText();
        r0.requestFocus();
        a0.g(getContext(), r0);
    }

    private final void I() {
        com.yy.appbase.util.n.a r0 = this.c;
        if (r0 == null) goto L6;
        com.yy.appbase.util.n.c(this.b.c, r0);
        this.c = null;
        return;
    }

    private final void K() {
        if (this.c != null) goto L6;
        n r0 = this.b;
        YYConstraintLayout r1 = r0.c;
        a r2 = new a(this, r0.b());
        this.c = r2;
        Intrinsics.e(r2);
        r2.f(true);
        com.yy.appbase.util.n.d(r1, this.c);
        return;
    }

    public static /* synthetic */ void p(DiyPushInputDialog r0, DialogInterface r1) {
        F(r0, r1);
    }

    public static /* synthetic */ void r(DiyPushInputDialog r0, View r1) {
        z(r0, r1);
    }

    private final void s() {
        EditText r0 = this.a.getEditText();
        a0.b(getContext(), r0);
        I();
    }

    private final void v() {
        this.b.d.setOnClickListener(new f(this));
        this.a.setOnInputButtonClick(new DiyPushInputDialog$initListener$2(this));
    }

    private static final void z(DiyPushInputDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.setText(l3.b.a());
    }

    public final void C(@NotNull h r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.d = r2;
    }

    public final void D(@NotNull GetPropsPartsResult.PropsPart r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.a.setPropsPart(r2);
    }

    public final void E() {
        if (Intrinsics.c(this.a.getParent(), this.b.b) == true) goto L16;
        DiyGiftInputView r0 = this.a;
        if (r0.getParent() != null) goto L7;
    L15:
        this.b.b.addView(this.a);
        goto L16
    L7:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L15;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L15;
        throw e;
    L16:
        this.a.setInputViewVisible(true);
        H();
        setOnDismissListener(new e(this));
        show();
        h r2 = this.d;
        if (r2 == null) goto L22;
        r2.a(true);
        return;
    }
}
