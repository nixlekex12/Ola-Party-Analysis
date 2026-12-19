package com.bykv.vk.openvk.component.video.pvs.icD;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class Wyp extends ProxySelector {
    private static final List<Proxy> pvs = null;
    private final int Jd;
    private final ProxySelector icD;
    private final String vG;

    static {
        pvs = Collections.singletonList(Proxy.NO_PROXY);
    }

    private Wyp(String r2, int r3) {
        this.icD = ProxySelector.getDefault();
        this.vG = r2;
        this.Jd = r3;
    }

    static void pvs(String r1, int r2) {
        ProxySelector.setDefault(new Wyp(r1, r2));
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI r2, SocketAddress r3, IOException r4) {
        this.icD.connectFailed(r2, r3, r4);
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI r3) {
        if (r3 == null) goto L12;
        if (this.vG.equalsIgnoreCase(r3.getHost()) == false) goto L10;
        if (this.Jd != r3.getPort()) goto L10;
        return pvs;
    L10:
        return this.icD.select(r3);
    L12:
        throw new IllegalArgumentException("URI can't be null");
    }
}
