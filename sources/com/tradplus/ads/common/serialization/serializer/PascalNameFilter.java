package com.tradplus.ads.common.serialization.serializer;

/* JADX INFO: loaded from: classes4.dex */
public class PascalNameFilter implements NameFilter {
    public PascalNameFilter() {
    }

    @Override // com.tradplus.ads.common.serialization.serializer.NameFilter
    public String process(Object r1, String r2, Object r3) {
        if (r2 != null) goto L4;
        return r2;
    L4:
        if (r2.length() == 0) goto L9;
        char[] r4 = r2.toCharArray();
        r4[0] = Character.toUpperCase(r4[0]);
        return new String(r4);
    L9:
        return r2;
    }
}
