package com.inmobi.media;

import android.util.SparseArray;
import com.applovin.mediation.MaxErrorCodes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final enum g4 extends Enum<g4> {
    public static final g4 A = null;
    public static final g4 B = null;
    public static final g4 C = null;
    public static final g4 D = null;
    public static final g4 E = null;
    public static final g4 F = null;
    public static final /* synthetic */ g4[] G = null;

    @NotNull
    public static final a b = null;

    @NotNull
    public static final SparseArray<g4> c = null;
    public static final g4 d = null;
    public static final g4 e = null;
    public static final g4 f = null;
    public static final g4 g = null;
    public static final g4 h = null;
    public static final g4 i = null;
    public static final g4 j = null;
    public static final g4 k = null;
    public static final g4 l = null;
    public static final g4 m = null;
    public static final g4 n = null;
    public static final g4 o = null;
    public static final g4 p = null;
    public static final g4 q = null;
    public static final g4 r = null;
    public static final g4 s = null;
    public static final g4 t = null;
    public static final g4 u = null;
    public static final g4 v = null;
    public static final g4 w = null;
    public static final g4 x = null;
    public static final g4 y = null;
    public static final g4 z = null;
    public final int a;

    public static final class a {
        public a() {
        }
    }

    static {
        g4 r0 = new g4("NETWORK_UNAVAILABLE_ERROR", 0, 0);
        d = r0;
        g4 r1 = new g4("UNKNOWN_ERROR", 1, -1);
        e = r1;
        g4 r3 = new g4("NETWORK_IO_ERROR", 2, -2);
        f = r3;
        g4 r5 = new g4("OUT_OF_MEMORY_ERROR", 3, -3);
        g = r5;
        g4 r7 = new g4("INVALID_ENCRYPTED_RESPONSE_RECEIVED", 4, -4);
        h = r7;
        g4 r9 = new g4("RESPONSE_EXCEEDS_SPECIFIED_SIZE_LIMIT", 5, -5);
        i = r9;
        g4 r11 = new g4("GZIP_DECOMPRESSION_FAILED", 6, -6);
        j = r11;
        g4 r13 = new g4("BAD_REQUEST", 7, -7);
        k = r13;
        g4 r12 = new g4("GDPR_COMPLIANCE_ENFORCED", 8, -8);
        l = r12;
        g4 r10 = new g4("GENERIC_HTTP_2XX", 9, -9);
        m = r10;
        g4 r8 = new g4("RESPONSE_PARSING_ERROR", 10, -10);
        n = r8;
        g4 r6 = new g4("RETRY_ATTEMPTED", 11, -11);
        o = r6;
        g4 r4 = new g4("NETWORK_UNAVAILABLE_CONTEXT_LOSS", 12, -12);
        p = r4;
        g4 r2 = new g4("NETWORK_UNAVAILABLE_IDLE_MODE", 13, -13);
        q = r2;
        g4 r14 = new g4("NETWORK_UNAVAILABLE_NO_CONNECTION_M_OR_ABOVE", 14, -14);
        r = r14;
        g4 r15 = new g4("NETWORK_UNAVAILABLE_NO_CONNECTION_BELOW_M", 15, -15);
        s = r15;
        g4 r16 = new g4("NETWORK_UNAVAILABLE_EXCEPTION", 16, -16);
        t = r16;
        g4 r17 = new g4("NETWORK_PREPARE_FAIL", 17, -17);
        u = r17;
        g4 r18 = new g4("HTTP_NO_CONTENT", 18, MaxErrorCodes.NO_FILL);
        v = r18;
        g4 r19 = new g4("HTTP_NOT_MODIFIED", 19, 304);
        w = r19;
        g4 r20 = new g4("HTTP_SEE_OTHER", 20, 303);
        x = r20;
        g4 r21 = new g4("HTTP_SERVER_NOT_FOUND", 21, 404);
        y = r21;
        g4 r22 = new g4("HTTP_MOVED_TEMP", 22, 302);
        z = r22;
        g4 r23 = new g4("HTTP_INTERNAL_SERVER_ERROR", 23, 500);
        A = r23;
        g4 r24 = new g4("HTTP_NOT_IMPLEMENTED", 24, 501);
        B = r24;
        g4 r25 = new g4("HTTP_BAD_GATEWAY", 25, 502);
        C = r25;
        g4 r26 = new g4("HTTP_SERVER_NOT_AVAILABLE", 26, 503);
        D = r26;
        g4 r27 = new g4("HTTP_GATEWAY_TIMEOUT", 27, 504);
        E = r27;
        g4 r28 = new g4("HTTP_VERSION_NOT_SUPPORTED", 28, 505);
        F = r28;
        G = new g4[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28};
        b = new a();
        c = new SparseArray();
        g4[] r29 = values();
        int r30 = r29.length;
        int r31 = 0;
    L3:
        if (r31 >= r30) goto L5;
        g4 r32 = r29[r31];
        c.put(r32.a, r32);
        r31 = r31 + 1;
        goto L3
    }

    public g4(String r1, int r2, int r3) {
        super(r1, r2);
        this.a = r3;
    }

    public static g4 valueOf(String r1) {
        return (g4) Enum.valueOf(g4.class, r1);
    }

    public static g4[] values() {
        return (g4[]) G.clone();
    }
}
