package com.yy.mobile.framework.revenuesdk.baseapi.protocolbase;

/* JADX INFO: loaded from: classes10.dex */
public abstract class f extends Marshallable {
    public f(byte[] r1) {
        d(r1);
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.d
    public void d(byte[] r1) {
        super.d(r1);
        g();
    }

    public abstract void g();
}
