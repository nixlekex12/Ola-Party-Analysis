package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzet extends zzes {
    zzet() {
    }

    @Override // com.google.android.gms.internal.play_billing.zzes
    final int zza(int r7, byte[] r8, int r9, int r10) {
    L2:
        if (r9 >= r10) goto L7;
        if (r8[r9] < 0) goto L7;
        r9 = r9 + 1;
    L7:
        if (r9 >= r10) goto L79;
    L9:
        if (r9 >= r10) goto L80;
        int r1 = r9 + 1;
        byte r11 = r8[r9];
        if (r11 >= 0) goto L51;
        if (r11 < (-32)) goto L15;
        if (r11 < (-16)) goto L25;
        if (r1 >= (r10 - 2)) goto L78;
        int r2 = r1 + 1;
        byte r3 = r8[r1];
        if (r3 > (-65)) goto L21;
        if ((((r11 << 28) + (r3 + 112)) >> 30) != 0) goto L21;
        int r12 = r2 + 1;
        if (r8[r2] > (-65)) goto L21;
        r1 = r12 + 1;
        if (r8[r12] <= (-65)) goto L51;
    L21:
        return -1;
    L78:
        return zzev.zza(r8, r1, r10);
    L25:
        if (r1 >= (r10 - 1)) goto L78;
        int r4 = r1 + 1;
        byte r5 = r8[r1];
        if (r5 > (-65)) goto L21;
        if (r11 != (-32)) goto L33;
        if (r5 < (-96)) goto L21;
    L33:
        if (r11 != (-19)) goto L35;
        if (r5 >= (-96)) goto L21;
    L35:
        r9 = r4 + 1;
        if (r8[r4] <= (-65)) goto L9;
    L15:
        if (r1 >= r10) goto L50;
        if (r11 < (-62)) goto L21;
        r9 = r1 + 1;
        if (r8[r1] <= (-65)) goto L9;
    L50:
        return r11;
    L51:
        r9 = r1;
        goto L9
    L80:
        return 0;
    L79:
        return 0;
    }
}
