package com.hiyo.netquality.keep;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.huawei.hms.support.api.entity.core.CommonCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class NetworkChangeReceiver extends BroadcastReceiver {

    @NotNull
    private final ConnectivityManager a;

    @NotNull
    private final Function1<Integer, Unit> b;

    /* JADX WARN: Multi-variable type inference failed */
    public NetworkChangeReceiver(@NotNull ConnectivityManager r2, @NotNull Function1<? super Integer, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "connectivityManager");
        Intrinsics.checkNotNullParameter(r3, "onChangeCallback");
        this.a = r2;
        this.b = r3;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context r2, @NotNull Intent r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        String r4 = r3.getAction();
        if (r4 != null) goto L5;
        return;
    L5:
        if (Intrinsics.c(r4, "android.net.conn.CONNECTIVITY_CHANGE") == false) goto L21;
        NetworkInfo r5 = this.a.getActiveNetworkInfo();
        if (r5 != null) goto L9;
    L16:
        Function1<Integer, Unit> r6 = this.b;
        int r7 = -1;
    L17:
        int r8 = Integer.valueOf(r7);
    L18:
        r6.invoke(r8);
        return;
    L9:
        if (r5.isConnected() == false) goto L16;
        if (r5.getType() != 1) goto L14;
        r6 = this.b;
        r8 = 1;
        goto L18
    L14:
        if (r5.getType() != 0) goto L22;
        r6 = this.b;
        r7 = 0;
        goto L17
    L22:
        return;
    }
}
