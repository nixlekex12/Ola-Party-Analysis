package com.yy.hiyo.channel.component.setting.theme.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.Window;
import android.view.WindowManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.theme.bean.BackgroundGoodsInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class b implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a d = null;

    @NotNull
    private final BackgroundGoodsInfo a;

    @NotNull
    private final com.yy.hiyo.channel.component.setting.theme.callback.a b;
    private Context c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public b(@NotNull BackgroundGoodsInfo r2, @NotNull com.yy.hiyo.channel.component.setting.theme.callback.a r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a = r2;
        this.b = r3;
    }

    public static /* synthetic */ void a(b r0, n r1, DialogInterface r2) {
        c(r0, r1, r2);
    }

    private final void b(Dialog r6) {
        Context r0 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "dialog.context");
        this.c = r0;
        Context r1 = this.c;
        WindowManager.LayoutParams r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mContext");
        r1 = null;
    L5:
        final n r3 = new n(r1, this.a, this.b);
        r6.setContentView(r3);
        Window r4 = r6.getWindow();
        if (r4 == null) goto L9;
        r2 = r4.getAttributes();
    L9:
        if (r2 == null) goto L12;
        r2.height = -1;
    L12:
        if (r2 == null) goto L15;
        r2.width = -1;
    L15:
        Window r5 = r6.getWindow();
        if (r5 == null) goto L18;
        r5.setGravity(80);
    L18:
        Window r7 = r6.getWindow();
        if (r7 == null) goto L22;
        r7.setAttributes(r2);
    L22:
        r6.setOnDismissListener(new com.yy.hiyo.channel.component.setting.theme.ui.a(this, r3));
    }

    private static final void c(b r0, n r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$mView");
        r0.d(r1);
    }

    private final void d(n r1) {
        r1.O3();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.T1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r1) {
        if (r1 == null) goto L5;
        b(r1);
        return;
    }
}
