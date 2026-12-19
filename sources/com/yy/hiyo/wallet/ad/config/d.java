package com.yy.hiyo.wallet.ad.config;

import com.yy.socialplatformbase.data.AdPlatform;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.money.api.appconfigcenter.SdkConfig;

/* JADX INFO: loaded from: classes9.dex */
public class d {
    private boolean a;
    private List<AdPlatform> b;

    public d() {
    }

    static d a(SdkConfig r3) {
        d r0 = new d();
        r0.a = r3.enable_filter_low_machine.booleanValue();
        r0.b = new ArrayList();
        if (r3.init_origins.isEmpty() == true) goto L8;
        Iterator<Integer> r4 = r3.init_origins.iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        int r1 = r4.next().intValue();
        r0.b.add(AdPlatform.platform(r1));
    L8:
        return r0;
    }

    public List<AdPlatform> b() {
        return this.b;
    }

    public boolean c() {
        return this.a;
    }

    public String toString() {
        return "AdSdkConfig:enableFilterLowMachine=" + this.a + ";initOrigin=" + this.b;
    }
}
