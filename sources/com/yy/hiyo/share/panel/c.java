package com.yy.hiyo.share.panel;

import android.os.Message;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.share.base.q;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends k {
    public c(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        super.handleMessage(r3);
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.what != com.yy.framework.core.d.OPEN_SHARE_PANEL) goto L9;
        Object r4 = r3.obj;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.share.base.SharePanelFrom");
        getDialogLinkManager().y(new SharePanelDialog((q) r4));
        return;
    }
}
