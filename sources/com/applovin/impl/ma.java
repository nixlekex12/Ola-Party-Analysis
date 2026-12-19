package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.AdError;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface ma extends g5 {

    public static final class a extends c {
        public a(IOException r7, j5 r8) {
            super("Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted", r7, r8, 2007, 1);
        }
    }

    public interface b extends g5.a {
        @Override // com.applovin.impl.g5.a
        ma a();
    }

    public static class c extends h5 {
        public final j5 b;
        public final int c;

        public c(j5 r1, int r2, int r3) {
            super(a(r2, r3));
            this.b = r1;
            this.c = r3;
        }

        public c(IOException r1, j5 r2, int r3, int r4) {
            super(r1, a(r3, r4));
            this.b = r2;
            this.c = r4;
        }

        public c(String r1, j5 r2, int r3, int r4) {
            super(r1, a(r3, r4));
            this.b = r2;
            this.c = r4;
        }

        public c(String r1, IOException r2, j5 r3, int r4, int r5) {
            super(r1, r2, a(r4, r5));
            this.b = r3;
            this.c = r5;
        }

        private static int a(int r1, int r2) {
            if (r1 == 2000) goto L5;
            return r1;
        L5:
            if (r2 != 1) goto L9;
            return AdError.INTERNAL_ERROR_CODE;
        L9:
            return r1;
        }

        public static c a(IOException r3, j5 r4, int r5) {
            String r0 = r3.getMessage();
            if ((r3 instanceof SocketTimeoutException) == false) goto L6;
            int r1 = AdError.CACHE_ERROR_CODE;
        L13:
            if (r1 != 2007) goto L16;
            return new a(r3, r4);
        L16:
            return new c(r3, r4, r1, r5);
        L6:
            if ((r3 instanceof InterruptedIOException) == false) goto L8;
            r1 = 1004;
            goto L13
        L8:
            if (r0 != null) goto L10;
        L12:
            r1 = AdError.INTERNAL_ERROR_CODE;
            goto L13
        L10:
            if (Ascii.toLowerCase(r0).matches("cleartext.*not permitted.*") == false) goto L12;
            r1 = 2007;
            goto L13
        }
    }

    public static final class d extends c {
        public final String d;

        public d(String r4, j5 r5) {
            super("Invalid content type: " + r4, r5, AdError.INTERNAL_ERROR_2003, 1);
            this.d = r4;
        }
    }

    public static final class e extends c {
        public final int d;
        public final String f;
        public final Map g;
        public final byte[] h;

        public e(int r9, String r10, IOException r11, Map r12, j5 r13, byte[] r14) {
            super("Response code: " + r9, r11, r13, AdError.INTERNAL_ERROR_2004, 1);
            this.d = r9;
            this.f = r10;
            this.g = r12;
            this.h = r14;
        }
    }

    public static final class f {
        private final Map a;
        private Map b;

        public f() {
            this.a = new HashMap();
        }

        public synchronized Map a() {
            monitor-enter(this);
        L9:
            th = move-exception;
            throw th;
        L4:
            if (this.b != null) goto L6;
            this.b = Collections.unmodifiableMap(new HashMap(this.a));     // Catch: Throwable -> L9
        L6:
            Map r0 = this.b;     // Catch: Throwable -> L9
            monitor-exit(this);
            return r0;
        }
    }
}
