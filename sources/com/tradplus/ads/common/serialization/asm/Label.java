package com.tradplus.ads.common.serialization.asm;

/* JADX INFO: loaded from: classes4.dex */
public class Label {
    int inputStackTop;
    Label next;
    int outputStackMax;
    int position;
    private int referenceCount;
    private int[] srcAndRefPositions;
    int status;
    Label successor;

    public Label() {
    }

    private void addReference(int r5, int r6, int r7) {
        if (this.srcAndRefPositions != null) goto L5;
        this.srcAndRefPositions = new int[6];
    L5:
        int r0 = this.referenceCount;
        int[] r2 = this.srcAndRefPositions;
        if (r0 < r2.length) goto L8;
        int[] r1 = new int[r2.length + 6];
        System.arraycopy(r2, 0, r1, 0, r2.length);
        this.srcAndRefPositions = r1;
    L8:
        int[] r3 = this.srcAndRefPositions;
        int r4 = this.referenceCount;
        int r8 = r4 + 1;
        r3[r4] = r5;
        this.referenceCount = r8 + 1;
        r3[r8] = r6 | r7;
    }

    void put(MethodWriter r2, ByteVector r3, int r4, boolean r5) {
        if ((this.status & 2) != 0) goto L8;
        int r6 = -1;
        if (r5 == false) goto L7;
        addReference(r4, r3.length, 536870912);
    L10:
        r3.putInt(r6);
        return;
    L7:
        addReference(r4, r3.length, 268435456);
    L11:
        r3.putShort(r6);
        return;
    L8:
        r6 = this.position - r4;
        if (r5 == false) goto L11;
        goto L10
    }

    void resolve(MethodWriter r5, int r6, byte[] r7) {
        this.status |= 2;
        this.position = r6;
        int r8 = 0;
    L4:
        if (r8 >= this.referenceCount) goto L10;
        int[] r0 = this.srcAndRefPositions;
        int r1 = r8 + 1;
        int r9 = r0[r8];
        int r2 = r1 + 1;
        int r3 = r0[r1];
        int r4 = 268435455 & r3;
        int r10 = r6 - r9;
        if ((r3 & (-268435456)) != 268435456) goto L8;
        r7[r4] = (byte) (r10 >>> 8);
        r7[r4 + 1] = (byte) r10;
    L9:
        r8 = r2;
        goto L4
    L8:
        int r11 = r4 + 1;
        r7[r4] = (byte) (r10 >>> 24);
        int r12 = r11 + 1;
        r7[r11] = (byte) (r10 >>> 16);
        r7[r12] = (byte) (r10 >>> 8);
        r7[r12 + 1] = (byte) r10;
        goto L9
    }
}
