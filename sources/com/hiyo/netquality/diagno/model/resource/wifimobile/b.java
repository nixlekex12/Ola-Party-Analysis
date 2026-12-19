package com.hiyo.netquality.diagno.model.resource.wifimobile;

import android.content.Context;
import androidx.annotation.NonNull;
import com.hiyo.grace.bridge.d;
import com.hiyo.netquality.diagno.tester.BaseTestResult;

/* JADX INFO: loaded from: classes2.dex */
public class b implements com.hiyo.netquality.diagno.tester.a<NetBean> {
    private final Context a;

    public b(Context r1) {
        this.a = r1;
    }

    @NonNull
    public NetBean a(@NonNull String r4) {
        long r0 = com.hiyo.netquality.diagno.model.utils.a.b();
        NetBean r5 = new NetBean();
        r5.setNetworkAvailable(d.g());
        r5.setNetWorkType(a.g(this.a));
        r5.setWifiRssi(a.f(this.a));
        r5.setWifiLevel(a.a(r5.getWifiRssi()));
        r5.setWifiLevelValue(a.c(r5.getWifiLevel()));
        r5.setIp(a.d());
        r5.setRoaming(a.b(this.a));
        a.e(this.a, r5);
        r5.setMobLevelValue(a.c(r5.getMobLevel()));
        r5.setTotalName(com.hiyo.netquality.diagno.model.utils.a.a(r0));
        return r5;
    }

    @Override // com.hiyo.netquality.diagno.tester.a
    @NonNull
    public /* bridge */ /* synthetic */ BaseTestResult executeTest(@NonNull String r1) {
        return a(r1);
    }
}
