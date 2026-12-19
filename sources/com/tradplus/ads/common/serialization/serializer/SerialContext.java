package com.tradplus.ads.common.serialization.serializer;

/* JADX INFO: loaded from: classes4.dex */
public class SerialContext {
    public final int features;
    public final Object fieldName;
    public final Object object;
    public final SerialContext parent;

    public SerialContext(SerialContext r1, Object r2, Object r3, int r4, int r5) {
        this.parent = r1;
        this.object = r2;
        this.fieldName = r3;
        this.features = r4;
    }

    public Object getFieldName() {
        return this.fieldName;
    }

    public Object getObject() {
        return this.object;
    }

    public SerialContext getParent() {
        return this.parent;
    }

    public String getPath() {
        return toString();
    }

    public String toString() {
        if (this.parent != null) goto L6;
        return "$";
    L6:
        StringBuilder r0 = new StringBuilder();
        toString(r0);
        return r0.toString();
    }

    protected void toString(StringBuilder r13) {
        SerialContext r0 = this.parent;
        if (r0 != null) goto L6;
        char r1 = '$';
    L5:
        r13.append(r1);
        return;
    L6:
        r0.toString(r13);
        Object r2 = this.fieldName;
        if (r2 != null) goto L11;
        String r3 = ".null";
    L9:
        r13.append(r3);
        return;
    L11:
        if ((r2 instanceof Integer) == false) goto L13;
        r13.append('[');
        r13.append(((Integer) this.fieldName).intValue());
        r1 = ']';
        goto L5
    L13:
        r13.append('.');
        r3 = this.fieldName.toString();
        int r4 = 0;
        int r5 = 0;
    L15:
        if (r5 >= r3.length()) goto L26;
        char r6 = r3.charAt(r5);
        if (r6 < '0') goto L19;
        if (r6 > '9') goto L19;
    L24:
        r5 = r5 + 1;
    L19:
        if (r6 < 'A') goto L21;
        if (r6 <= 'Z') goto L24;
    L21:
        if (r6 < 'a') goto L23;
        if (r6 <= 'z') goto L24;
    L23:
        if (r6 > 128) goto L24;
        boolean r7 = true;
    L27:
        if (r7 == false) goto L9;
    L29:
        if (r4 >= r3.length()) goto L60;
        char r8 = r3.charAt(r4);
        if (r8 == '\\') goto L43;
        if (r8 < '0') goto L35;
        if (r8 > '9') goto L35;
    L45:
        r13.append(r8);
        r4 = r4 + 1;
    L35:
        if (r8 < 'A') goto L37;
        if (r8 <= 'Z') goto L45;
    L37:
        if (r8 < 'a') goto L39;
        if (r8 <= 'z') goto L45;
    L39:
        if (r8 > 128) goto L45;
        if (r8 == '\"') goto L43;
    L44:
        r13.append('\\');
        r13.append('\\');
    L43:
        r13.append('\\');
        goto L44
    L60:
        return;
    L26:
        r7 = false;
        goto L27
    }
}
