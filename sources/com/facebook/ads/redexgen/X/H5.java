package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class H5 {
    public Map<String, String> A00;
    public final Map<String, String> A01;

    public H5() {
        this.A01 = new HashMap();
    }

    public final synchronized Map<String, String> A00() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 != null) goto L6;
        this.A00 = Collections.unmodifiableMap(new HashMap(this.A01));     // Catch: Throwable -> L9
    L6:
        Map<String, String> r0 = this.A00;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }
}
