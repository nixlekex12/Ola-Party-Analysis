package org.chromium.base;

import org.chromium.base.annotations.CheckDiscard;
import org.chromium.base.annotations.MainDex;

/* JADX INFO: loaded from: classes10.dex */
@CheckDiscard
@MainDex
public final class p implements o {
    public static final g<o> a = null;

    class a implements g<o> {
        a() {
        }
    }

    static {
        a = new a();
    }

    public p() {
    }

    public static o b() {
        j.a(true);
        return new p();
    }

    @Override // org.chromium.base.o
    public long a() {
        return org.chromium.base.natives.a.k();
    }
}
