package com.facebook.soloader.nativeloader;

/* JADX INFO: loaded from: classes2.dex */
public class c implements b {
    public c() {
    }

    @Override // com.facebook.soloader.nativeloader.b
    public boolean a(String r1, int r2) {
        System.loadLibrary(r1);
        return true;
    }
}
