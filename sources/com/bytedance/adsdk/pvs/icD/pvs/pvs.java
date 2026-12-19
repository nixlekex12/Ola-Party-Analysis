package com.bytedance.adsdk.pvs.icD.pvs;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private Object[] icD;
    private String pvs;

    public pvs() {
    }

    public Object[] icD() {
        return this.icD;
    }

    public String pvs() {
        return this.pvs;
    }

    public void pvs(String r1) {
        this.pvs = r1;
    }

    public void pvs(Object[] r1) {
        this.icD = r1;
    }

    public String toString() {
        return "MethodResult{methodName='" + this.pvs + "', args=" + Arrays.toString(this.icD) + '}';
    }
}
