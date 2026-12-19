package org.chromium.net.impl;

import android.content.Context;
import java.util.Arrays;
import org.chromium.base.annotations.UsedByReflection;

/* JADX INFO: loaded from: classes10.dex */
public class NativeCronetProvider extends org.chromium.net.e {
    @UsedByReflection
    public NativeCronetProvider(Context r1) {
        super(r1);
    }

    @Override // org.chromium.net.e
    public org.chromium.net.d.a c() {
        return new org.chromium.net.g.a(new k(this.a));
    }

    @Override // org.chromium.net.e
    public String e() {
        return "App-Packaged-Cronet-Provider";
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L4;
    L9:
        return true;
    L4:
        if ((r2 instanceof NativeCronetProvider) == true) goto L6;
    L8:
        return false;
    L6:
        if (this.a.equals(((NativeCronetProvider) r2).a) == false) goto L8;
        goto L8
    }

    @Override // org.chromium.net.e
    public String f() {
        return i.a();
    }

    @Override // org.chromium.net.e
    public boolean g() {
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{NativeCronetProvider.class, this.a});
    }
}
