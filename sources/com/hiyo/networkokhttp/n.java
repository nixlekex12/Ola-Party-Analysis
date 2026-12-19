package com.hiyo.networkokhttp;

import com.hiyo.grace.exception.GraceCodeException;
import com.hiyo.grace.h0;
import com.hiyo.grace.v0;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;
import org.apache.http.conn.ConnectTimeoutException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class n implements h0 {

    @NotNull
    public static final n a = null;

    static {
        a = new n();
    }

    private n() {
    }

    @Override // com.hiyo.grace.h0
    public int a(@Nullable Object r9) {
        if ((r9 instanceof Throwable) == false) goto L67;
        String r0 = ((Throwable) r9).getMessage();
        if ((r9 instanceof GraceCodeException) == false) goto L8;
        return (int) ((GraceCodeException) r9).getCode();
    L8:
        if (com.hiyo.grace.bridge.d.g() == true) goto L11;
        return 250;
    L11:
        if ((r9 instanceof StreamResetException) == false) goto L13;
        return -372;
    L13:
        boolean r4 = true;
        if ((r9 instanceof SocketTimeoutException) == false) goto L26;
        if (r0 != null) goto L18;
    L21:
        if (r4 == false) goto L23;
        return 99;
    L23:
        if (kotlin.text.h.U(r0, "No route to ", false, 2, null) == false) goto L73;
    L24:
        return -109;
    L73:
        return 99;
    L18:
        if (r0.length() == 0) goto L21;
        r4 = false;
        goto L21
    L26:
        if ((r9 instanceof UnknownServiceException) == false) goto L29;
        return -113;
    L29:
        if ((r9 instanceof ProtocolException) == false) goto L32;
        return -356;
    L32:
        if ((r9 instanceof UnknownHostException) == false) goto L35;
        return -105;
    L35:
        if ((r9 instanceof ConnectTimeoutException) == false) goto L38;
        return -118;
    L38:
        if ((r9 instanceof ConnectException) == false) goto L41;
        return -102;
    L41:
        if ((r9 instanceof NoRouteToHostException) == true) goto L24;
        if ((r9 instanceof SocketException) == false) goto L47;
        return -9;
    L47:
        if ((r9 instanceof SSLPeerUnverifiedException) == false) goto L50;
        return -148;
    L50:
        if ((r9 instanceof SSLHandshakeException) == false) goto L53;
        return -148;
    L53:
        if ((r9 instanceof ConnectionShutdownException) == false) goto L55;
        return -100;
    L55:
        if (r0 != null) goto L57;
    L60:
        if (r4 == true) goto L67;
        if (kotlin.text.h.U(r0, "stream closed", false, 2, null) == false) goto L65;
        return -376;
    L65:
        if (kotlin.text.h.U(r0, "Canceled", false, 2, null) == false) goto L67;
        return 32;
    L57:
        if (r0.length() == 0) goto L60;
        r4 = false;
    L67:
        return 31;
    }

    @Override // com.hiyo.grace.h0
    @Nullable
    public Boolean b(@Nullable Object r4) {
        if (v0.d(v0.a, null, 1, null) == true) goto L7;
        return Boolean.FALSE;
    L7:
        if ((r4 instanceof GraceCodeException) == false) goto L10;
        return Boolean.valueOf(((GraceCodeException) r4).getCanRetry());
    L10:
        if ((r4 instanceof SocketTimeoutException) == false) goto L13;
    L16:
        return Boolean.TRUE;
    L13:
        if ((r4 instanceof SSLHandshakeException) == true) goto L16;
        return null;
    }
}
