package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class MurmurHash3 {
    private MurmurHash3() {
    }

    @KeepForSdk
    public static int murmurhash3_x86_32(@NonNull byte[] r7, int r8, int r9, int r10) {
        int r0 = r8;
    L3:
        int r1 = (r9 & (-4)) + r8;
        if (r0 >= r1) goto L6;
        int r2 = r7[r0] & 255;
        int r4 = (r7[r0 + 1] & 255) << 8;
        int r3 = (((r2 | r4) | ((r7[r0 + 2] & 255) << 16)) | (r7[r0 + 3] << 24)) * (-862048943);
        int r11 = r10 ^ (((r3 >>> 17) | (r3 << 15)) * 461845907);
        r10 = (((r11 >>> 19) | (r11 << 13)) * 5) - 430675100;
        r0 = r0 + 4;
        goto L3
    L6:
        int r12 = r9 & 3;
        int r5 = 0;
        if (r12 != 1) goto L9;
    L15:
        int r13 = ((r7[r1] & 255) | r5) * (-862048943);
        r10 = r10 ^ (((r13 >>> 17) | (r13 << 15)) * 461845907);
    L16:
        int r14 = r10 ^ r9;
        int r15 = (r14 ^ (r14 >>> 16)) * (-2048144789);
        int r16 = (r15 ^ (r15 >>> 13)) * (-1028477387);
        return r16 ^ (r16 >>> 16);
    L9:
        if (r12 != 2) goto L11;
    L14:
        r5 = r5 | ((r7[r1 + 1] & 255) << 8);
        goto L15
    L11:
        if (r12 != 3) goto L16;
        r5 = (r7[r1 + 2] & 255) << 16;
        goto L14
    }
}
