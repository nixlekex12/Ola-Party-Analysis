package com.facebook.soloader;

/* JADX INFO: loaded from: classes2.dex */
public class n implements com.facebook.soloader.nativeloader.b {
    public n() {
    }

    @Override // com.facebook.soloader.nativeloader.b
    public boolean a(String r2, int r3) {
        if ((r3 & 1) == 0) goto L5;
        int r4 = 16;
    L7:
        return SoLoader.s(r2, r4 | 0);
    L5:
        r4 = 0;
        goto L7
    }
}
