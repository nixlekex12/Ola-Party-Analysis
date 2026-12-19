package com.android.volley.toolbox;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.android.volley.AuthFailureError;
import com.android.volley.ClientError;
import com.android.volley.NetworkError;
import com.android.volley.NoConnectionError;
import com.android.volley.Request;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.List;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
final class l {

    static /* synthetic */ class a {
    }

    static class b {
        private final String a;
        private final VolleyError b;

        private b(String r1, VolleyError r2) {
            this.a = r1;
            this.b = r2;
        }

        /* synthetic */ b(String r1, VolleyError r2, a r3) {
            this(r1, r2);
        }

        static /* synthetic */ VolleyError a(b r0) {
            return r0.b;
        }

        static /* synthetic */ String b(b r0) {
            return r0.a;
        }
    }

    static void a(Request<?> r6, b r7) throws VolleyError {
        com.android.volley.k r0 = r6.getRetryPolicy();
        int r1 = r6.getTimeoutMs();
        r0.c(b.a(r7));     // Catch: VolleyError -> L6
        r6.addMarker(String.format("%s-retry [timeout=%s]", new Object[]{b.b(r7), Integer.valueOf(r1)}));
        return;
    L6:
        e = move-exception;
        r6.addMarker(String.format("%s-timeout-giveup [timeout=%s]", new Object[]{b.b(r7), Integer.valueOf(r1)}));
        throw e;
    }

    static com.android.volley.h b(Request<?> r11, long r12, List<com.android.volley.e> r14) {
        com.android.volley.a.C0104a r13 = r11.getCacheEntry();
        if (r13 == null) goto L5;
        List<com.android.volley.e> r10 = e.a(r14, r13);
        return new com.android.volley.h(304, r13.a, true, r12, r10);
    L5:
        return new com.android.volley.h(304, null, true, r12, r14);
    }

    static byte[] c(InputStream r5, int r6, c r7) throws IOException {
        m r1 = new m(r7, r6);
        byte[] r8 = r7.a(Segment.SHARE_MINIMUM);     // Catch: Throwable -> L15
    L27:
        int r3 = r5.read(r8);     // Catch: Throwable -> L13
        if (r3 == (-1)) goto L7;
        r1.write(r8, 0, r3);     // Catch: Throwable -> L13
        goto L27
    L7:
        byte[] r4 = r1.toByteArray();     // Catch: Throwable -> L13
        r5.close();     // Catch: IOException -> L10
    L11:
        r7.b(r8);
        r1.close();
        return r4;
    L10:
        com.android.volley.l.e("Error occurred when closing InputStream", new Object[0]);
    L13:
        th = th;
    L17:
        if (r5 != null) goto L23;
    L21:
        r7.b(r8);
        r1.close();
        throw th;
    L23:
        r5.close();     // Catch: IOException -> L20
    L20:
        com.android.volley.l.e("Error occurred when closing InputStream", new Object[0]);
    L15:
        th = th;
        r8 = null;
        goto L17
    }

    static void d(long r3, Request<?> r5, byte[] r6, int r7) {
        if (com.android.volley.l.b == false) goto L5;
    L6:
        Object[] r0 = new Object[5];
        r0[0] = r5;
        r0[1] = Long.valueOf(r3);
        if (r6 == null) goto L9;
        Object r4 = Integer.valueOf(r6.length);
    L10:
        r0[2] = r4;
        r0[3] = Integer.valueOf(r7);
        r0[4] = Integer.valueOf(r5.getRetryPolicy().a());
        com.android.volley.l.b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", r0);
        return;
    L9:
        r4 = "null";
        goto L10
    L5:
        if (r3 > 3000) goto L6;
    }

    static b e(Request<?> r9, IOException r10, long r11, @Nullable f r13, @Nullable byte[] r14) throws VolleyError {
        a r1 = null;
        if ((r10 instanceof SocketTimeoutException) == false) goto L7;
        return new b("socket", new TimeoutError(), r1);
    L7:
        if ((r10 instanceof MalformedURLException) == true) goto L44;
        if (r13 == null) goto L38;
        int r12 = r13.d();
        com.android.volley.l.c("Unexpected response code %d for %s", new Object[]{Integer.valueOf(r12), r9.getUrl()});
        if (r14 == null) goto L36;
        com.android.volley.h r15 = new com.android.volley.h(r12, r14, false, SystemClock.elapsedRealtime() - r11, r13.c());
        if (r12 == 401) goto L34;
        if (r12 == 403) goto L34;
        if (r12 < 400) goto L24;
        if (r12 > 499) goto L24;
        throw new ClientError(r15);
    L24:
        if (r12 < 500) goto L32;
        if (r12 > 599) goto L32;
        if (r9.shouldRetryServerErrors() == false) goto L32;
        return new b("server", new ServerError(r15), r1);
    L32:
        throw new ServerError(r15);
    L34:
        return new b("auth", new AuthFailureError(r15), r1);
    L36:
        return new b("network", new NetworkError(), r1);
    L38:
        if (r9.shouldRetryConnectionErrors() == false) goto L42;
        return new b("connection", new NoConnectionError(), r1);
    L42:
        throw new NoConnectionError(r10);
    L44:
        throw new RuntimeException("Bad URL " + r9.getUrl(), r10);
    }
}
