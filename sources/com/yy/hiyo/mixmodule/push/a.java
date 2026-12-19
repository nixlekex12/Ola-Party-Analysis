package com.yy.hiyo.mixmodule.push;

import android.content.Context;
import android.os.Message;
import com.yy.appbase.push.tips.PushPermissionTipManager;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends k {
    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        if (r5 != null) goto L6;
        return;
    L6:
        if (r5.what != com.yy.appbase.a.P) goto L13;
        Object r0 = r5.obj;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.appbase.push.tips.PushPermissionTipManager.Source");
        PushPermissionTipManager.Source r1 = (PushPermissionTipManager.Source) r0;
        PushPermissionTipManager.a r3 = null;
        String r2 = r5.getData().getString("imageUrl", null);
        String r6 = r5.getData().getString("name", null);
        if (r2 != null) goto L10;
        if (r6 != null) goto L10;
    L11:
        Context r7 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r7, "mContext");
        PushPermissionTipManager.d(r7, r1, r3);
        return;
    L10:
        r3 = new PushPermissionTipManager.a(r2, r6);
        goto L11
    }
}
