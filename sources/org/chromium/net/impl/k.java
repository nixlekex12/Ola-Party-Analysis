package org.chromium.net.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public class k extends j {
    private r a;

    public k(Context r1) {
        super(r1);
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl
    r libraryLoader() {
        return this.a;
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public CronetEngineBuilderImpl setLibraryLoader(org.chromium.net.d.a.b r2) {
        this.a = new r(r2);
        return this;
    }

    @Override // org.chromium.net.impl.CronetEngineBuilderImpl, org.chromium.net.l
    public /* bridge */ /* synthetic */ org.chromium.net.l setLibraryLoader(org.chromium.net.d.a.b r1) {
        return setLibraryLoader(r1);
    }
}
