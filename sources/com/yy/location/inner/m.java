package com.yy.location.inner;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class m implements com.yy.location.b {
    public m() {
    }

    @Override // com.yy.location.b
    @NotNull
    public l a(int r3) {
        if (r3 != 1) goto L7;
        com.yy.base.logger.m.l("LocationServiceFactory", "use gms location service", new Object[0]);
        return new GMSLocationServiceAdapter();
    L7:
        return new NativeLocationServiceAdapter();
    }
}
