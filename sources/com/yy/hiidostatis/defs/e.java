package com.yy.hiidostatis.defs;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e {
    public static /* synthetic */ String a(CharSequence r3, CharSequence[] r4) {
        if (r3 == null) goto L12;
        StringBuilder r0 = new StringBuilder();
        if (r4.length <= 0) goto L10;
        r0.append(r4[0]);
        int r1 = 1;
    L7:
        if (r1 >= r4.length) goto L10;
        r0.append(r3);
        r0.append(r4[r1]);
        r1 = r1 + 1;
    L10:
        return r0.toString();
    L12:
        throw new NullPointerException("delimiter");
    }
}
