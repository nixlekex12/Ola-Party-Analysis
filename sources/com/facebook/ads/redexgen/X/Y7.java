package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto;
import java.util.ArrayList;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Y7 implements AC {
    public static byte[] A04;
    public final int A00;
    public final long A01;
    public final Context A02;
    public final InterfaceC3202Bc<FrameworkMediaCrypto> A03;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 84);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A04 = new byte[]{113, 80, 83, 84, 64, 89, 65, 103, 80, 91, 81, 80, 71, 80, 71, 70, 115, 84, 86, 65, 90, 71, 76, 127, 72, 72, 85, 72, 26, 83, 84, 73, 78, 91, 84, 78, 83, 91, 78, 83, 84, 93, 26, 124, 124, 87, 74, 95, 93, 26, 95, 66, 78, 95, 84, 73, 83, 85, 84, 60, 11, 11, 22, 11, 89, 16, 23, 10, 13, 24, 23, 13, 16, 24, 13, 16, 23, 30, 89, Utf8.REPLACEMENT_BYTE, 53, 56, 58, 89, 28, 1, 13, 28, 23, 10, 16, 22, 23, 59, 12, 12, 17, 12, 94, 23, 16, 13, 10, 31, 16, 10, 23, 31, 10, 23, 16, 25, 94, 49, 14, 11, 13, 94, 27, 6, 10, 27, 16, 13, 23, 17, 16, 24, 47, 47, 50, 47, 125, 52, 51, 46, 41, 60, 51, 41, 52, 60, 41, 52, 51, 58, 125, 11, 13, 100, 125, 56, 37, 41, 56, 51, 46, 52, 50, 51, 93, 126, 112, 117, 116, 117, 49, 87, 119, 124, 97, 116, 118, 80, 100, 117, 120, 126, 67, 116, 127, 117, 116, 99, 116, 99, Utf8.REPLACEMENT_BYTE, 81, 114, 124, 121, 120, 121, 61, 81, 116, 127, 123, 113, 124, 126, 92, 104, 121, 116, 114, 79, 120, 115, 121, 120, 111, 120, 111, 51, 45, 14, 0, 5, 4, 5, 65, 45, 8, 3, 14, 17, 20, 18, 32, 20, 5, 8, 14, 51, 4, 15, 5, 4, 19, 4, 19, 79, 54, 21, 27, 30, 31, 30, 90, 54, 19, 24, 12, 10, 2, 44, 19, 30, 31, 21, 40, 31, 20, 30, 31, 8, 31, 8, 84, 75, 71, 69, 6, 78, 73, 75, 77, 74, 71, 71, 67, 6, 73, 76, 91, 6, 65, 70, 92, 77, 90, 70, 73, 68, 6, 77, 80, 71, 88, 68, 73, 81, 77, 90, 26, 6, 77, 80, 92, 6, 78, 78, 69, 88, 77, 79, 6, 110, 78, 69, 88, 77, 79, 105, 93, 76, 65, 71, 122, 77, 70, 76, 77, 90, 77, 90, 84, 88, 90, 25, 81, 86, 84, 82, 85, 88, 88, 92, 25, 86, 83, 68, 25, 94, 89, 67, 82, 69, 89, 86, 91, 25, 82, 79, 88, 71, 91, 86, 78, 82, 69, 5, 25, 82, 79, 67, 25, 81, 91, 86, 84, 25, 123, 94, 85, 81, 91, 86, 84, 118, 66, 83, 94, 88, 101, 82, 89, 83, 82, 69, 82, 69, 87, 91, 89, 26, 82, 85, 87, 81, 86, 91, 91, 95, 26, 85, 80, 71, 26, 93, 90, 64, 81, 70, 90, 85, 88, 26, 81, 76, 91, 68, 88, 85, 77, 81, 70, 6, 26, 81, 76, 64, 26, 91, 68, 65, 71, 26, 120, 93, 86, 91, 68, 65, 71, 117, 65, 80, 93, 91, 102, 81, 90, 80, 81, 70, 81, 70, 60, 48, 50, 113, 57, 62, 60, 58, 61, 48, 48, 52, 113, 62, 59, 44, 113, 54, 49, 43, 58, 45, 49, 62, 51, 113, 58, 39, 48, 47, 51, 62, 38, 58, 45, 109, 113, 58, 39, 43, 113, 41, 47, 102, 113, 19, 54, 61, 41, 47, 39, 9, 54, 59, 58, 48, 13, 58, 49, 59, 58, 45, 58, 45};
    }

    public Y7(Context r2) {
        this(r2, 0);
    }

    public Y7(Context r7, int r8) {
        this(r7, null, r8, 5000);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    @Deprecated
    public Y7(Context r1, InterfaceC3202Bc<FrameworkMediaCrypto> r2, int r3, long r4) {
        this.A02 = r1;
        this.A00 = r3;
        this.A01 = r4;
        this.A03 = r2;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    private final void A02(Context r19, InterfaceC3202Bc<FrameworkMediaCrypto> r20, long r21, Handler r23, InterfaceC3365Id r24, int extensionRendererIndex, ArrayList<Y5> r26) {
        r26.add(new C3F(r19, DM.A00, r21, r20, false, r23, r24, 50));
        if (extensionRendererIndex != 0) goto L5;
        return;
    L5:
        int r6 = r26.size();
        if (extensionRendererIndex != 2) goto L17;
        r6 = r6 - 1;
    L17:
        Class<?> r2 = Class.forName(A00(469, 64, 11));     // Catch: Exception -> L12 ClassNotFoundException -> L16
        Class<?> clazz = Boolean.TYPE;     // Catch: Exception -> L12 ClassNotFoundException -> L16
        Class<?> clazz2 = Long.TYPE;     // Catch: Exception -> L12 ClassNotFoundException -> L16
        Class<?> clazz3 = Integer.TYPE;     // Catch: Exception -> L12 ClassNotFoundException -> L16
        r26.add(r6, (Y5) r2.getConstructor(new Class[]{clazz, clazz2, Handler.class, InterfaceC3365Id.class, clazz3}).newInstance(new Object[]{true, Long.valueOf(r21), r23, r24, 50}));     // Catch: Exception -> L10 ClassNotFoundException -> L16
        Log.i(A00(0, 23, 97), A00(243, 27, 46));     // Catch: Exception -> L10 ClassNotFoundException -> L16
        return;
    L10:
        e = e;
    L14:
        throw new RuntimeException(A00(127, 33, 9), e);
    L12:
        e = e;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    private final void A03(Context r15, InterfaceC3202Bc<FrameworkMediaCrypto> r16, InterfaceC3175Ab[] r17, Handler r18, InterfaceC3183Aj r19, int r20, ArrayList<Y5> r21) {
        String r2 = A00(0, 23, 97);
        r21.add(new C3G(r15, DM.A00, r16, false, r18, r19, AU.A00(r15), r17));
        if (r20 != 0) goto L5;
        return;
    L5:
        int r6 = r21.size();
        if (r20 != 2) goto L46;
        r6 = r6 - 1;
    L46:
        int extensionRendererIndex = r6 + 1;     // Catch: Exception -> L13 ClassNotFoundException -> L37
        r21.add(r6, (Y5) Class.forName(A00(403, 66, 96)).getConstructor(new Class[]{Handler.class, InterfaceC3183Aj.class, InterfaceC3175Ab[].class}).newInstance(new Object[]{r18, r19, r17}));     // Catch: Exception -> L11 ClassNotFoundException -> L16
        Log.i(r2, A00(215, 28, 53));     // Catch: Exception -> L11 ClassNotFoundException -> L16
    L44:
        int r7 = extensionRendererIndex + 1;     // Catch: Exception -> L22 ClassNotFoundException -> L36
        goto L26
    L48:
        r21.add(extensionRendererIndex, (Y5) Class.forName(A00(337, 66, 99)).getConstructor(new Class[]{Handler.class, InterfaceC3183Aj.class, InterfaceC3175Ab[].class}).newInstance(new Object[]{r18, r19, r17}));     // Catch: Exception -> L20 ClassNotFoundException -> L25
        Log.i(r2, A00(187, 28, 73));     // Catch: Exception -> L20 ClassNotFoundException -> L25
    L40:
        r21.add(r7, (Y5) Class.forName(A00(270, 67, 124)).getConstructor(new Class[]{Handler.class, InterfaceC3183Aj.class, InterfaceC3175Ab[].class}).newInstance(new Object[]{r18, r19, r17}));     // Catch: Exception -> L29 ClassNotFoundException -> L35
        Log.i(r2, A00(160, 27, 69));     // Catch: Exception -> L29 ClassNotFoundException -> L35
        return;
    L29:
        e = e;
    L33:
        throw new RuntimeException(A00(23, 36, 110), e);
    L31:
        e = e;
    L50:
        return;
    L25:
        extensionRendererIndex = r7;
    L20:
        e = e;
    L24:
        throw new RuntimeException(A00(59, 34, 45), e);
    L22:
        e = e;
    L26:
        r7 = extensionRendererIndex;
    L16:
        r6 = extensionRendererIndex;
    L11:
        e = e;
    L15:
        throw new RuntimeException(A00(93, 34, 42), e);
    L13:
        e = e;
    L17:
        extensionRendererIndex = r6;
        goto L44
    }

    private final void A04(Context r2, DZ r3, Looper r4, int r5, ArrayList<Y5> r6) {
        r6.add(new C6W(r3, r4));
    }

    private final void A05(Context r2, InterfaceC3303Fr r3, Looper r4, int r5, ArrayList<Y5> r6) {
        r6.add(new AnonymousClass63(r3, r4));
    }

    private final InterfaceC3175Ab[] A06() {
        return new InterfaceC3175Ab[0];
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    @Override // com.facebook.ads.redexgen.X.AC
    public final Y5[] A4l(Handler r21, InterfaceC3365Id r22, InterfaceC3183Aj r23, InterfaceC3303Fr r24, DZ r25, InterfaceC3202Bc<FrameworkMediaCrypto> r26) {
        InterfaceC3202Bc<FrameworkMediaCrypto> r5 = r26;
        if (r5 != null) goto L5;
        r5 = null;
    L5:
        ArrayList<Y5> r11 = new ArrayList();
        A02(this.A02, r5, this.A01, r21, r22, this.A00, r11);
        InterfaceC3202Bc<FrameworkMediaCrypto> r14 = r5;
        A03(this.A02, r14, A06(), r21, r23, this.A00, r11);
        A05(this.A02, r24, r21.getLooper(), this.A00, r11);
        A04(this.A02, r25, r21.getLooper(), this.A00, r11);
        return (Y5[]) r11.toArray(new Y5[r11.size()]);
    }
}
