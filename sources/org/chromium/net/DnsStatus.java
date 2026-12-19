package org.chromium.net;

import java.net.InetAddress;
import java.util.List;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
public class DnsStatus {
    private final List<InetAddress> a;
    private final boolean b;
    private final String c;
    private final String d;

    public DnsStatus(List<InetAddress> r1, boolean r2, String r3, String r4) {
        this.a = r1;
        this.b = r2;
        if (r3 != null) goto L6;
        r3 = "";
    L6:
        this.c = r3;
        if (r4 != null) goto L10;
        r4 = "";
    L10:
        this.d = r4;
    }

    @CalledByNative
    public byte[][] getDnsServers() {
        byte[][] r0 = new byte[this.a.size()][];
        int r1 = 0;
    L4:
        if (r1 >= this.a.size()) goto L6;
        r0[r1] = this.a.get(r1).getAddress();
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @CalledByNative
    public boolean getPrivateDnsActive() {
        return this.b;
    }

    @CalledByNative
    public String getPrivateDnsServerName() {
        return this.c;
    }

    @CalledByNative
    public String getSearchDomains() {
        return this.d;
    }
}
