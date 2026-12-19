package com.tencent.tcr.sdk.hide;

/* JADX INFO: loaded from: classes4.dex */
public class c implements Runnable {
    public final /* synthetic */ d a;

    public c(d r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.e == null) goto L6;
        this.a.e.flush();
        return;
    }
}
