package com.tradplus.ads.common.serialization.parser;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class ParseContext {
    public final Object fieldName;
    public final int level;
    public Object object;
    public final ParseContext parent;
    private transient String path;
    public Type type;

    public ParseContext(ParseContext r1, Object r2, Object r3) {
        this.parent = r1;
        this.object = r2;
        this.fieldName = r3;
        if (r1 != null) goto L5;
        int r4 = 0;
    L6:
        this.level = r4;
        return;
    L5:
        r4 = r1.level + 1;
        goto L6
    }

    public String toString() {
        if (this.path != null) goto L14;
        if (this.parent != null) goto L9;
        String r0 = "$";
    L7:
        this.path = r0;
        goto L14
    L9:
        if ((this.fieldName instanceof Integer) == false) goto L11;
        StringBuilder r1 = new StringBuilder();
        r1.append(this.parent.toString());
        r1.append("[");
        r1.append(this.fieldName);
        r1.append("]");
    L12:
        r0 = r1.toString();
        goto L7
    L11:
        r1 = new StringBuilder();
        r1.append(this.parent.toString());
        r1.append(".");
        r1.append(this.fieldName);
    L14:
        return this.path;
    }
}
