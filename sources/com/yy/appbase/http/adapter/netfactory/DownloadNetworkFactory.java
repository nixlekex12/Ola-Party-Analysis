package com.yy.appbase.http.adapter.netfactory;

import com.hiyo.grace.components.dispatcher.BizScenc;
import com.yy.appbase.http.utils.LogUtil;
import com.yy.base.net.NetworkConnection;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadNetworkFactory implements NetworkConnection.b {
    private static final DownloadNetworkFactory sDownloadNetworkFactory = null;

    static {
        sDownloadNetworkFactory = new DownloadNetworkFactory();
    }

    private DownloadNetworkFactory() {
    }

    public static DownloadNetworkFactory sDownloadNetworkFactory() {
        return sDownloadNetworkFactory;
    }

    @Override // com.yy.base.net.NetworkConnection.b
    public NetworkConnection create(String r3) throws IOException {
        LogUtil.i("DownloadNetworkFactory", "origin url = " + r3);
        return create(r3, 0);
    }

    public NetworkConnection create(String r3, int r4) throws IOException {
        BizScenc r0 = BizScenc.DOWNLOAD;
        if (r4 != 1) goto L6;
        r0 = BizScenc.VIDEO;
    L6:
        return new GraceNetworkConnection(r3, r0);
    }
}
