package com.yy.appbase.http.netquality;

import android.net.Network;
import com.hiyo.netquality.diagno.model.CheckNetworkType;
import com.hiyo.netquality.diagno.model.resource.connect.ConnectTester;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class MobileNetworkDiagnose extends com.hiyo.netquality.detect.c {

    @NotNull
    private final Network targetNetwork;

    public MobileNetworkDiagnose(@NotNull Network r2) {
        Intrinsics.checkNotNullParameter(r2, "targetNetwork");
        this.targetNetwork = r2;
    }

    @Override // com.hiyo.netquality.detect.c
    protected void onStartTest(@NotNull com.hiyo.netquality.diagno.tester.a<?> r2, @NotNull CheckNetworkType r3) {
        Intrinsics.checkNotNullParameter(r2, "tester");
        Intrinsics.checkNotNullParameter(r3, "type");
        if ((r2 instanceof ConnectTester) == false) goto L6;
        ((ConnectTester) r2).c(this.targetNetwork);
        return;
    }
}
