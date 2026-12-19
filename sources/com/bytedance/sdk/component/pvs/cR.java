package com.bytedance.sdk.component.pvs;

/* JADX INFO: loaded from: classes.dex */
class cR extends Exception {
    int pvs;

    cR(int r1) {
        this.pvs = r1;
    }

    cR(int r1, String r2) {
        super(r2);
        this.pvs = r1;
    }
}
