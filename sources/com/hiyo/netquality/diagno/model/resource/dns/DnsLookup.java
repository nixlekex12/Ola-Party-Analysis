package com.hiyo.netquality.diagno.model.resource.dns;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.hiyo.grace.e0;
import com.hiyo.grace.v;
import com.hiyo.netquality.diagno.tester.BaseTestResult;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class DnsLookup implements com.hiyo.netquality.diagno.tester.a<DnsResult> {
    private final v dns;

    @Keep
    public static class DnsResult extends BaseTestResult {
        public String dnsParseResult;
        public final int duration;

        private DnsResult(boolean r1, int r2, List<String> r3) {
            super(r1);
            this.duration = r2;
            if (r3 == null) goto L11;
            StringBuilder r4 = new StringBuilder();
            Iterator<String> r5 = r3.iterator();
        L6:
            if (r5.hasNext() == false) goto L8;
            r4.append(r5.next());
            r4.append(";");
            goto L6
        L8:
            this.dnsParseResult = r4.toString();
            return;
        }

        /* synthetic */ DnsResult(boolean r1, int r2, List r3, a r4) {
            this(r1, r2, r3);
        }

        public String toString() {
            return "DnsResult{duration=" + this.duration + ", dnsParseResult='" + this.dnsParseResult + "'}";
        }
    }

    static /* synthetic */ class a {
    }

    public DnsLookup(@Nullable v r1) {
        this.dns = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private DnsResult run(String r8) {
        boolean r0 = false;
        a r1 = null;
        Object[] r2 = 0;
        Object[] r3 = 0;
        long r4 = System.currentTimeMillis();     // Catch: Exception -> L23
        v r5 = this.dns;     // Catch: Exception -> L23
        if (r5 == null) goto L6;
        List<String> r9 = r5.lookup(r8);     // Catch: Exception -> L23
    L16:
        if (r9 != null) goto L18;
    L20:
        boolean r6 = false;
    L21:
        return new DnsResult(r6, (int) (System.currentTimeMillis() - r4), r9, r1);
    L18:
        if (r9.isEmpty() == true) goto L20;
        r6 = true;
        goto L21
    L6:
        List<InetAddress> r10 = e0.a.n(r8);     // Catch: Exception -> L23
        if (r10 != null) goto L9;
    L15:
        r9 = null;
        goto L16
    L9:
        if (r10.isEmpty() == true) goto L15;
        ArrayList r7 = new ArrayList();     // Catch: Exception -> L23
        Iterator<InetAddress> r11 = r10.iterator();     // Catch: Exception -> L23
    L12:
        if (r11.hasNext() == false) goto L14;
        r7.add(r11.next().getHostAddress());     // Catch: Exception -> L23
        goto L12
    L14:
        r9 = r7;
    L24:
        return new DnsResult(r0, -1, r3 == true ? 1 : 0, r2 == true ? 1 : 0);
    }

    @Override // com.hiyo.netquality.diagno.tester.a
    @NonNull
    public DnsResult executeTest(@NonNull String r1) {
        return run(r1);
    }

    @Override // com.hiyo.netquality.diagno.tester.a
    @NonNull
    public /* bridge */ /* synthetic */ BaseTestResult executeTest(@NonNull String r1) {
        return executeTest(r1);
    }
}
