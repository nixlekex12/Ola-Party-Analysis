package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.internal.q0;
import com.huawei.hms.support.api.entity.core.CommonCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public class FacebookBroadcastReceiver extends BroadcastReceiver {
    public FacebookBroadcastReceiver() {
    }

    protected void a(@NotNull String r2, @NotNull String r3, @NotNull Bundle r4) {
        Intrinsics.checkNotNullParameter(r2, "appCallId");
        Intrinsics.checkNotNullParameter(r3, "action");
        Intrinsics.checkNotNullParameter(r4, "extras");
    }

    protected void b(@NotNull String r2, @NotNull String r3, @NotNull Bundle r4) {
        Intrinsics.checkNotNullParameter(r2, "appCallId");
        Intrinsics.checkNotNullParameter(r3, "action");
        Intrinsics.checkNotNullParameter(r4, "extras");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context r3, @NotNull Intent r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        String r5 = r4.getStringExtra("com.facebook.platform.protocol.CALL_ID");
        String r0 = r4.getStringExtra("com.facebook.platform.protocol.PROTOCOL_ACTION");
        Bundle r1 = r4.getExtras();
        if (r5 == null) goto L11;
        if (r0 == null) goto L12;
        if (r1 != null) goto L7;
        return;
    L7:
        if (q0.B(r4) == false) goto L9;
        a(r5, r0, r1);
        return;
    L9:
        b(r5, r0, r1);
        return;
    L12:
        return;
    }
}
