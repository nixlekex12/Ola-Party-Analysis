package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class HW {
    public final List<String> A00;
    public final Map<String, Object> A01;

    public HW() {
        this.A01 = new HashMap();
        this.A00 = new ArrayList();
    }

    private HW A00(String r4, Object r5) {
        this.A01.put((String) AbstractC3336Ha.A01(r4), AbstractC3336Ha.A01(r5));
        this.A00.remove(r4);
        return this;
    }

    public final HW A01(String r2) {
        this.A00.add(r2);
        this.A01.remove(r2);
        return this;
    }

    public final HW A02(String r2, long r3) {
        return A00(r2, Long.valueOf(r3));
    }

    public final HW A03(String r2, String r3) {
        return A00(r2, r3);
    }

    public final List<String> A04() {
        return Collections.unmodifiableList(new ArrayList(this.A00));
    }

    public final Map<String, Object> A05() {
        HashMap r4 = new HashMap(this.A01);
        Iterator r3 = r4.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        Map.Entry<String, Object> entry = (Map.Entry) r3.next();
        Object r1 = entry.getValue();
        if ((r1 instanceof byte[]) == false) goto L4;
        byte[] r2 = (byte[]) r1;
        entry.setValue(Arrays.copyOf(r2, r2.length));
        goto L4
    L9:
        return Collections.unmodifiableMap(r4);
    }
}
