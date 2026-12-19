package com.platform.riskcontrol.sdk.core.bean;

import com.platform.riskcontrol.sdk.core.d;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public final long a;
    public String b;
    public d<String> c;
    public a d;
    public String e;

    public b(long r1) {
        this.a = r1;
    }

    public String toString() {
        return "RiskInfo{createTime=" + this.a + ", key='" + this.b + "', iResult=" + this.c + ", challenge=" + this.d + '}';
    }
}
