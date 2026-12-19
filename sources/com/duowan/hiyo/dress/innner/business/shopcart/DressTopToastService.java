package com.duowan.hiyo.dress.innner.business.shopcart;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class DressTopToastService implements i {

    @NotNull
    private final com.yy.framework.core.m a;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h b;

    public static final class a implements com.yy.framework.core.ui.dialog.frame.f {
        final /* synthetic */ View a;

        a(View r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public /* synthetic */ void beforeShow(Dialog r1) {
            com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public int getId() {
            return 0;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public void init(@Nullable Dialog r4) {
            if (r4 == null) goto L5;
            r4.setContentView(this.a, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
    }

    public DressTopToastService(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = r2;
    }

    public static final /* synthetic */ com.yy.framework.core.m b(DressTopToastService r0) {
        return r0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.duowan.hiyo.dress.innner.business.shopcart.i
    public void Cz(boolean r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
        Context r1 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "env.context");
        DressTopToastLayout r0 = new DressTopToastLayout(r1, null, 2, 0 == true ? 1 : 0);
        final com.yy.framework.core.ui.dialog.frame.YYDialog.b r2 = new com.yy.framework.core.ui.dialog.frame.YYDialog.b(this.a.getContext(), R.style.cTransparentDialog);
        r2.setContentView(r0);
        Window r3 = r2.getWindow();
        if (r3 == null) goto L5;
        WindowManager.LayoutParams r4 = r3.getAttributes();
        r4.gravity = 48;
        r4.width = -1;
        r4.height = -2;
        r3.setAttributes(r4);
        r3.getDecorView().setPadding(0, 0, 0, 0);
    L5:
        r2.show();
        r0.setOnToastEnd(new DressTopToastService$showToastDialog$2(r2));
        r0.pc(r6, r7);
    }

    @Override // com.duowan.hiyo.dress.innner.business.shopcart.i
    public void aL(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        com.yy.framework.core.ui.dialog.frame.h r3 = this.b;
        if (r3 == null) goto L5;
        r3.g();
    L5:
        this.b = null;
    }

    @Override // com.duowan.hiyo.dress.innner.business.shopcart.i
    public void kt(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "view");
        if (this.b != null) goto L5;
        this.b = new com.yy.framework.core.ui.dialog.frame.h(this.a.getContext());
    L5:
        com.yy.framework.core.ui.dialog.frame.h r0 = this.b;
        if (r0 == null) goto L9;
        r0.x(new a(r3));
        return;
    }
}
