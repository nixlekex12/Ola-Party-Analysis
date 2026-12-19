package org.chromium.net.impl;

import org.chromium.base.annotations.CheckDiscard;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
final class c implements CronetLibraryLoader.b {
    public static final org.chromium.base.g<CronetLibraryLoader.b> a = null;

    class a implements org.chromium.base.g<CronetLibraryLoader.b> {
        a() {
        }
    }

    static {
        a = new a();
    }

    c() {
    }

    public static CronetLibraryLoader.b c() {
        org.chromium.base.j.a(false);
        return new c();
    }

    @Override // org.chromium.net.impl.CronetLibraryLoader.b
    public void a() {
        org.chromium.base.natives.a.I();
    }

    @Override // org.chromium.net.impl.CronetLibraryLoader.b
    public String b() {
        return org.chromium.base.natives.a.J();
    }
}
