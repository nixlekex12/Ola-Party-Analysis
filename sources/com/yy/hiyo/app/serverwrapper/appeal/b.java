package com.yy.hiyo.app.serverwrapper.appeal;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements f {

    @NotNull
    private String a;

    public b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        this.a = r2;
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
        return g.d0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        Window r0 = r4.getWindow();
        r4.setCanceledOnTouchOutside(false);
        r4.setCancelable(false);
        if (r0 != null) goto L7;
        return;
    L7:
        r0.setContentView(R.layout.dialog_appeal_failed_tip);
        ((TextView) r0.findViewById(R.id.tvBtnOk)).setOnClickListener(new a(r4));
        ((TextView) r0.findViewById(R.id.contentTv)).setText(this.a);
    }
}
