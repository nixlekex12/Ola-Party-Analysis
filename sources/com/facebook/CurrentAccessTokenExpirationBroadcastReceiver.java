package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.api.entity.core.CommonCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class CurrentAccessTokenExpirationBroadcastReceiver extends BroadcastReceiver {
    public CurrentAccessTokenExpirationBroadcastReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context r2, @NotNull Intent r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        if (Intrinsics.c("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED", r3.getAction()) == true) goto L5;
        return;
    L5:
        if (w.H() == false) goto L9;
        f.f.e().g();
        return;
    }
}
