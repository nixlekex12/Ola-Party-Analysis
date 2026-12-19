package com.yy.hiyo.share.panel;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.Window;
import android.view.WindowManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.hiyo.share.base.q;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class SharePanelDialog implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final q a;
    private SharePanel b;

    public SharePanelDialog(@NotNull q r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.FROM);
        this.a = r2;
    }

    public static /* synthetic */ void a(SharePanelDialog r0, DialogInterface r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void b(SharePanelDialog r0, DialogInterface r1) {
        c(r0, r1);
    }

    private static final void c(SharePanelDialog r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        SharePanel r2 = r0.b;
        if (r2 != null) goto L5;
        Intrinsics.x("sharePanel");
        r2 = null;
    L5:
        r2.onShow();
    }

    private static final void d(SharePanelDialog r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        SharePanel r2 = r0.b;
        if (r2 != null) goto L5;
        Intrinsics.x("sharePanel");
        r2 = null;
    L5:
        r2.onHide();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void beforeShow(@Nullable final Dialog r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        Context r1 = r8.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "dialog.context");
        SharePanel r6 = new SharePanel(r1, null, 0, 6, null);
        r6.u3(this.a, new SharePanelDialog$beforeShow$1$1(r8));
        this.b = r6;
        r8.setOnShowListener(new d(this));
        r8.setOnCancelListener(new e(this));
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 7897;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        SharePanel r0 = this.b;
        WindowManager.LayoutParams r1 = null;
        if (r0 != null) goto L7;
        Intrinsics.x("sharePanel");
        r0 = null;
    L7:
        r3.setContentView(r0);
        Window r4 = r3.getWindow();
        if (r4 == null) goto L14;
        WindowManager.LayoutParams r2 = r4.getAttributes();
        if (r2 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue(r2, "attributes");
        r2.gravity = 80;
        r2.width = -1;
        r2.height = w0.d(495);
        r1 = r2;
    L12:
        r4.setAttributes(r1);
        r4.setWindowAnimations(R.style.bottom_dialog_anim);
        return;
    }
}
