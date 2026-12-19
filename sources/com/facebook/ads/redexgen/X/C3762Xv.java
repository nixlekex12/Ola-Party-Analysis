package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3762Xv implements InterfaceC3175Ab {
    public static String[] A06;
    public int A00;
    public int A01;
    public int A02;
    public ByteBuffer A03;
    public ByteBuffer A04;
    public boolean A05;

    static {
        A06 = new String[]{"LkLK", "abA9PNMrvscgwbqokpbH2", "wszIi3vfQywtet5OFqyTWUvoUYNS5ktb", "liexkOjxlVrdDutCVl0EvpIg3k3OXdWT", "uDjcyehsvUvWAc8oFKsUcicvrdYrbu", "Yx0xuqb7ConKzBOp6wI44fmqMUTcgjwu", "2AEFdY1ASteFDfy1ihWDcuoiihyMOIox", "2HHuLOzdt0KrTaQRoJg3USXKVGpaMcoz"};
    }

    public C3762Xv() {
        this.A02 = -1;
        this.A00 = -1;
        this.A01 = 0;
        this.A03 = InterfaceC3175Ab.A00;
        this.A04 = InterfaceC3175Ab.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final boolean A4Q(int r5, int r6, int r7) throws C3174Aa {
        if (r7 == 3) goto L11;
        if (r7 == 2) goto L11;
        if (r7 == Integer.MIN_VALUE) goto L11;
        if (r7 == 1073741824) goto L11;
        throw new C3174Aa(r5, r6, r7);
    L11:
        if (this.A02 == r5) goto L13;
    L22:
        this.A02 = r5;
        this.A00 = r6;
        this.A01 = r7;
        return true;
    L13:
        if (this.A00 != r6) goto L22;
        if (this.A01 != r7) goto L22;
        String[] r2 = A06;
        String r1 = r2[5];
        String r3 = r2[3];
        if (r1.charAt(14) == r3.charAt(14)) goto L21;
        A06[4] = "26RCfMYW5Do9ItFOuFHGepjFl0G7YQ";
        return false;
    L21:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final ByteBuffer A7W() {
        ByteBuffer r1 = this.A04;
        ByteBuffer outputBuffer = InterfaceC3175Ab.A00;
        this.A04 = outputBuffer;
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final int A7X() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final int A7Y() {
        return 2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final int A7Z() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final boolean A8w() {
        int r1 = this.A01;
        if (r1 != 0) goto L5;
    L8:
        return false;
    L5:
        if (r1 == 2) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final boolean A91() {
        if (this.A05 == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A04 != InterfaceC3175Ab.A00) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void AEE() {
        this.A05 = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void AEF(ByteBuffer r8) {
        int i = r8.position();
        int resampledSize = r8.limit();
        int limit = resampledSize - i;
        int position = this.A01;
        switch(position) {
            case -2147483648: goto L8;
            case 3: goto L7;
            case 1073741824: goto L6;
            default: goto L5;
        };
    L6:
        int limit2 = limit / 2;
    L9:
        int position2 = this.A03.capacity();
        if (position2 >= limit2) goto L18;
        ByteBuffer r5 = ByteBuffer.allocateDirect(limit2).order(ByteOrder.nativeOrder());
        String[] r2 = A06;
        String r1 = r2[5];
        String r3 = r2[3];
        int limit3 = r1.charAt(14);
        int position3 = r3.charAt(14);
        if (limit3 == position3) goto L31;
        String[] r4 = A06;
        r4[6] = "hXv0xOe0fZxBP6BjMdwou1g9whaCh4Nv";
        r4[7] = "rvzJSg8TnEJLrC3bKKMSDNtobyDED6VD";
        this.A03 = r5;
    L14:
        int position4 = this.A01;
        switch(position4) {
            case -2147483648: goto L26;
            case 3: goto L21;
            case 1073741824: goto L19;
            default: goto L17;
        };
    L19:
        if (i >= resampledSize) goto L28;
        int position5 = i + 2;
        this.A03.put(r8.get(position5));
        int position6 = i + 3;
        this.A03.put(r8.get(position6));
        i = i + 4;
    L28:
        int position7 = r8.limit();
        r8.position(position7);
        this.A03.flip();
        this.A04 = this.A03;
        return;
    L21:
        if (i >= resampledSize) goto L28;
        this.A03.put((byte) 0);
        ByteBuffer r6 = this.A03;
        int position8 = r8.get(i);
        byte r7 = (byte) ((position8 & 255) - 128);
        if (A06[1].length() != 4) goto L24;
        r6.put(r7);
        i = i + 1;
        goto L21
    L24:
        String[] r9 = A06;
        r9[5] = "93yfqVEE4BL66fKyhULGxcexfiDPz3ma";
        r9[3] = "pJFS3cGyfO0gWrhajAAEFVsdSj1hVUV9";
        r6.put(r7);
        i = i + 1;
    L26:
        if (i >= resampledSize) goto L28;
        int position9 = i + 1;
        this.A03.put(r8.get(position9));
        int position10 = i + 2;
        this.A03.put(r8.get(position10));
        i = i + 3;
        goto L26
    L17:
        throw new IllegalStateException();
    L31:
        throw new RuntimeException();
    L18:
        this.A03.clear();
        goto L14
    L7:
        limit2 = limit * 2;
        goto L9
    L8:
        int position11 = limit / 3;
        limit2 = position11 * 2;
        goto L9
    L5:
        throw new IllegalStateException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void flush() {
        this.A04 = InterfaceC3175Ab.A00;
        this.A05 = false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void reset() {
        flush();
        this.A02 = -1;
        this.A00 = -1;
        this.A01 = 0;
        this.A03 = InterfaceC3175Ab.A00;
    }
}
