package com.facebook.ads.redexgen.X;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0D, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0D implements Comparator<File> {
    public C0D() {
    }

    public /* synthetic */ C0D(C0C r1) {
        this();
    }

    private int A00(long r2, long r4) {
        if (r2 >= r4) goto L7;
        return -1;
    L7:
        if (r2 != r4) goto L9;
        return 0;
    L9:
        return 1;
    }

    private final int A01(File r5, File r6) {
        return A00(r5.lastModified(), r6.lastModified());
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(File r2, File r3) {
        return A01(r2, r3);
    }
}
