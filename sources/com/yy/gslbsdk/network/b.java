package com.yy.gslbsdk.network;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes5.dex */
public class b implements HostnameVerifier {
    public HttpsURLConnection a;

    public b(HttpsURLConnection r1) {
        this.a = r1;
    }
}
