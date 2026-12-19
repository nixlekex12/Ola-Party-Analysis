package com.tradplus.ads.common.serialization.asm;

/* JADX INFO: loaded from: classes4.dex */
final class Item {
    int hashCode;
    int index;
    int intVal;
    long longVal;
    Item next;
    String strVal1;
    String strVal2;
    String strVal3;
    int type;

    Item() {
    }

    Item(int r3, Item r4) {
        this.index = r3;
        this.type = r4.type;
        this.intVal = r4.intVal;
        this.longVal = r4.longVal;
        this.strVal1 = r4.strVal1;
        this.strVal2 = r4.strVal2;
        this.strVal3 = r4.strVal3;
        this.hashCode = r4.hashCode;
    }

    boolean isEqualTo(Item r9) {
        int r0 = this.type;
        if (r0 == 1) goto L38;
        if (r0 == 15) goto L33;
        if (r0 == 12) goto L26;
        if (r0 == 13) goto L38;
        switch(r0) {
            case 3: goto L21;
            case 4: goto L21;
            case 5: goto L33;
            case 6: goto L33;
            case 7: goto L38;
            case 8: goto L38;
            default: goto L12;
        };
    L12:
        if (r9.strVal1.equals(this.strVal1) == true) goto L14;
    L18:
        return false;
    L14:
        if (r9.strVal2.equals(this.strVal2) == false) goto L18;
        if (r9.strVal3.equals(this.strVal3) == false) goto L18;
        return true;
    L21:
        if (r9.intVal == this.intVal) goto L40;
        return false;
    L40:
        return true;
    L26:
        if (r9.strVal1.equals(this.strVal1) == true) goto L28;
    L30:
        return false;
    L28:
        if (r9.strVal2.equals(this.strVal2) == false) goto L30;
        return true;
    L33:
        if (r9.longVal == this.longVal) goto L42;
        return false;
    L42:
        return true;
    L38:
        return r9.strVal1.equals(this.strVal1);
    }

    void set(int r2) {
        this.type = 3;
        this.intVal = r2;
        this.hashCode = (r2 + 3) & Integer.MAX_VALUE;
    }

    void set(int r3, String r4, String r5, String r6) {
        this.type = r3;
        this.strVal1 = r4;
        this.strVal2 = r5;
        this.strVal3 = r6;
        if (r3 != 1) goto L5;
    L17:
        int r7 = r4.hashCode();
    L14:
        this.hashCode = (r3 + r7) & Integer.MAX_VALUE;
        return;
    L5:
        if (r3 == 7) goto L17;
        if (r3 == 8) goto L17;
        if (r3 != 12) goto L11;
        int r8 = r4.hashCode();
        int r9 = r5.hashCode();
    L13:
        r7 = r8 * r9;
        goto L14
    L11:
        if (r3 == 13) goto L17;
        r8 = r4.hashCode() * r5.hashCode();
        r9 = r6.hashCode();
        goto L13
    }
}
