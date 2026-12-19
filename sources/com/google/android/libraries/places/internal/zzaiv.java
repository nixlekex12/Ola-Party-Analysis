package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzaiv extends zzaiu {
    zzaiv() {
    }

    @Override // com.google.android.libraries.places.internal.zzaiu
    final int zza(int r7, byte[] r8, int r9, int r10) {
        int r11 = 0;
    L3:
        if (r11 >= r10) goto L8;
        if (r8[r11] < 0) goto L8;
        r11 = r11 + 1;
    L8:
        if (r11 >= r10) goto L80;
    L10:
        if (r11 >= r10) goto L81;
        int r1 = r11 + 1;
        byte r12 = r8[r11];
        if (r12 >= 0) goto L52;
        if (r12 < (-32)) goto L16;
        if (r12 < (-16)) goto L26;
        if (r1 >= (r10 - 2)) goto L79;
        int r2 = r1 + 1;
        byte r3 = r8[r1];
        if (r3 > (-65)) goto L21;
        if ((((r12 << 28) + (r3 + 112)) >> 30) != 0) goto L21;
        int r13 = r2 + 1;
        if (r8[r2] > (-65)) goto L21;
        r1 = r13 + 1;
        if (r8[r13] <= (-65)) goto L52;
    L21:
        return -1;
    L79:
        return zzaix.zza(r8, r1, r10);
    L26:
        if (r1 >= (r10 - 1)) goto L79;
        int r4 = r1 + 1;
        byte r5 = r8[r1];
        if (r5 > (-65)) goto L21;
        if (r12 != (-32)) goto L34;
        if (r5 < (-96)) goto L21;
    L34:
        if (r12 != (-19)) goto L36;
        if (r5 >= (-96)) goto L21;
    L36:
        r11 = r4 + 1;
        if (r8[r4] <= (-65)) goto L10;
    L16:
        if (r1 >= r10) goto L78;
        if (r12 < (-62)) goto L21;
        r11 = r1 + 1;
        if (r8[r1] <= (-65)) goto L10;
    L78:
        return r12;
    L52:
        r11 = r1;
        goto L10
    L81:
        return 0;
    L80:
        return 0;
    }
}
