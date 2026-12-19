package com.yy.gslbsdk;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    public final String a;
    public int b;
    public int c;
    public String[] d;
    public String[] e;
    public String[] f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String[] k;

    public b() {
        this.b = 5;
        this.d = new String[0];
        this.e = new String[0];
        this.f = new String[0];
        this.g = com.yy.gslbsdk.util.c.e;
        this.h = com.yy.gslbsdk.util.c.f;
        this.k = new String[0];
    }

    public b(String r3) {
        this.b = 5;
        this.d = new String[0];
        this.e = new String[0];
        this.f = new String[0];
        this.g = com.yy.gslbsdk.util.c.e;
        this.h = com.yy.gslbsdk.util.c.f;
        this.k = new String[0];
        this.a = r3;
    }

    public String toString() {
        return "DnsResultInfo{mRequestId='" + this.a + "', mErrorCode=" + this.b + ", mDataSource=" + this.c + ", mIps=" + Arrays.toString(this.d) + ", mIpsV4=" + Arrays.toString(this.e) + ", mIpsV6=" + Arrays.toString(this.f) + ", usercfg='" + this.g + "', mRegion='" + this.h + "', mServerId='" + this.i + "', mServerIp='" + this.j + "', mServerIpList=" + Arrays.toString(this.k) + '}';
    }
}
