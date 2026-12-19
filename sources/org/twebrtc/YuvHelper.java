package org.twebrtc;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
public class YuvHelper {
    public YuvHelper() {
    }

    public static void ABGRToI420(ByteBuffer r0, int r1, ByteBuffer r2, int r3, ByteBuffer r4, int r5, ByteBuffer r6, int r7, int r8, int r9) {
        nativeABGRToI420(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    public static void I420Copy(ByteBuffer r13, int r14, ByteBuffer r15, int r16, ByteBuffer r17, int r18, ByteBuffer r19, int r20, int r21) {
        I420Copy(r13, r14, r15, r16, r17, r18, r19, r20, r21, r20, r21, (r20 + 1) / 2, (r21 + 1) / 2);
    }

    public static void I420Copy(ByteBuffer r14, int r15, ByteBuffer r16, int r17, ByteBuffer r18, int r19, ByteBuffer r20, int r21, int r22, int r23, int r24, int r25, int r26) {
        int r2 = (r22 + 1) / 2;
        int r3 = (r23 * r22) + 0;
        int r5 = (r23 * r24) + 0;
        int r6 = (r25 * r2) + r5;
        int r7 = (r25 * r26) + r5;
        int r4 = (((r2 - 1) * r25) + r7) + ((r21 + 1) / 2);
        if (r20.capacity() < r4) goto L7;
        r20.limit(r3);
        r20.position(0);
        ByteBuffer r8 = r20.slice();
        r20.limit(r6);
        r20.position(r5);
        ByteBuffer r9 = r20.slice();
        r20.limit(r4);
        r20.position(r7);
        I420Copy(r14, r15, r16, r17, r18, r19, r8, r23, r9, r25, r20.slice(), r25, r21, r22);
        return;
    L7:
        throw new IllegalArgumentException("Expected destination buffer capacity to be at least " + r4 + " was " + r20.capacity());
    }

    public static void I420Copy(ByteBuffer r0, int r1, ByteBuffer r2, int r3, ByteBuffer r4, int r5, ByteBuffer r6, int r7, ByteBuffer r8, int r9, ByteBuffer r10, int r11, int r12, int r13) {
        if (r0 == null) goto L13;
        if (r2 == null) goto L13;
        if (r4 == null) goto L13;
        if (r6 == null) goto L13;
        if (r8 == null) goto L13;
        if (r10 == null) goto L13;
        if (r12 <= 0) goto L13;
        if (r13 <= 0) goto L13;
        nativeI420Copy(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
        return;
    L13:
        throw new IllegalArgumentException("Invalid I420Copy input arguments");
    }

    public static void I420Rotate(ByteBuffer r15, int r16, ByteBuffer r17, int r18, ByteBuffer r19, int r20, ByteBuffer r21, int r22, int r23, int r24) {
        int r1 = r24 % 180;
        if (r1 != 0) goto L5;
        int r7 = r22;
    L6:
        if (r1 != 0) goto L8;
        int r2 = r23;
    L9:
        int r3 = (r2 + 1) / 2;
        int r11 = (r7 + 1) / 2;
        int r4 = r2 * r7;
        int r5 = r3 * r11;
        int r6 = (r5 * 2) + r4;
        if (r21.capacity() < r6) goto L14;
        r21.position(0);
        ByteBuffer r8 = r21.slice();
        r21.position(r4);
        ByteBuffer r9 = r21.slice();
        r21.position(r5 + r4);
        nativeI420Rotate(r15, r16, r17, r18, r19, r20, r8, r7, r9, r11, r21.slice(), r11, r22, r23, r24);
        return;
    L14:
        throw new IllegalArgumentException("Expected destination buffer capacity to be at least " + r6 + " was " + r21.capacity());
    L8:
        r2 = r22;
        goto L9
    L5:
        r7 = r23;
        goto L6
    }

    public static void I420Rotate(ByteBuffer r0, int r1, ByteBuffer r2, int r3, ByteBuffer r4, int r5, ByteBuffer r6, int r7, ByteBuffer r8, int r9, ByteBuffer r10, int r11, int r12, int r13, int r14) {
        nativeI420Rotate(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    }

    public static void I420ToNV12(ByteBuffer r11, int r12, ByteBuffer r13, int r14, ByteBuffer r15, int r16, ByteBuffer r17, int r18, int r19) {
        I420ToNV12(r11, r12, r13, r14, r15, r16, r17, r18, r19, r18, r19);
    }

    public static void I420ToNV12(ByteBuffer r12, int r13, ByteBuffer r14, int r15, ByteBuffer r16, int r17, ByteBuffer r18, int r19, int r20, int r21, int r22) {
        int r2 = (r19 + 1) / 2;
        int r3 = (r21 * r20) + 0;
        int r5 = (r21 * r22) + 0;
        int r1 = ((((r20 + 1) / 2) * r2) * 2) + r5;
        if (r18.capacity() < r1) goto L7;
        r18.limit(r3);
        r18.position(0);
        ByteBuffer r6 = r18.slice();
        r18.limit(r1);
        r18.position(r5);
        I420ToNV12(r12, r13, r14, r15, r16, r17, r6, r21, r18.slice(), r2 * 2, r19, r20);
        return;
    L7:
        throw new IllegalArgumentException("Expected destination buffer capacity to be at least " + r1 + " was " + r18.capacity());
    }

    public static void I420ToNV12(ByteBuffer r0, int r1, ByteBuffer r2, int r3, ByteBuffer r4, int r5, ByteBuffer r6, int r7, ByteBuffer r8, int r9, int r10, int r11) {
        if (r0 == null) goto L12;
        if (r2 == null) goto L12;
        if (r4 == null) goto L12;
        if (r6 == null) goto L12;
        if (r8 == null) goto L12;
        if (r10 <= 0) goto L12;
        if (r11 <= 0) goto L12;
        nativeI420ToNV12(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
        return;
    L12:
        throw new IllegalArgumentException("Invalid I420ToNV12 input arguments");
    }

    public static void copyPlane(ByteBuffer r0, int r1, ByteBuffer r2, int r3, int r4, int r5) {
        nativeCopyPlane(r0, r1, r2, r3, r4, r5);
    }

    public static native void nativeABGRToI420(ByteBuffer r0, int r1, ByteBuffer r2, int r3, ByteBuffer r4, int r5, ByteBuffer r6, int r7, int r8, int r9);

    public static native void nativeCopyPlane(ByteBuffer r0, int r1, ByteBuffer r2, int r3, int r4, int r5);

    public static native void nativeI420Copy(ByteBuffer r0, int r1, ByteBuffer r2, int r3, ByteBuffer r4, int r5, ByteBuffer r6, int r7, ByteBuffer r8, int r9, ByteBuffer r10, int r11, int r12, int r13);

    public static native void nativeI420Rotate(ByteBuffer r0, int r1, ByteBuffer r2, int r3, ByteBuffer r4, int r5, ByteBuffer r6, int r7, ByteBuffer r8, int r9, ByteBuffer r10, int r11, int r12, int r13, int r14);

    public static native void nativeI420ToNV12(ByteBuffer r0, int r1, ByteBuffer r2, int r3, ByteBuffer r4, int r5, ByteBuffer r6, int r7, ByteBuffer r8, int r9, int r10, int r11);
}
