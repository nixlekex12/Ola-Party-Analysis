package com.yy.webservice;

/* JADX INFO: loaded from: classes10.dex */
public class YYWebViewFeature {
    public YYWebViewFeature() {
    }

    public static boolean isSupportFeature(int r0, int r1) {
        if ((r0 & r1) != r1) goto L5;
        return true;
    L5:
        return false;
    }
}
