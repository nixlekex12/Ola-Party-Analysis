package com.applovin.impl;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class kh extends Exception implements m2 {
    public static final m2.a c = null;
    public final int a;
    public final long b;

    static {
        c = new oz();
    }

    protected kh(Bundle r8) {
        this(r8.getString(b(2)), a(r8), r8.getInt(b(0), 1000), r8.getLong(b(1), SystemClock.elapsedRealtime()));
    }

    protected kh(String r1, Throwable r2, int r3, long r4) {
        super(r1, r2);
        this.a = r3;
        this.b = r4;
    }

    private static RemoteException a(String r1) {
        return new RemoteException(r1);
    }

    public static String a(int r1) {
        if (r1 != 5001) goto L5;
        return "ERROR_CODE_AUDIO_TRACK_INIT_FAILED";
    L5:
        if (r1 == 5002) goto L81;
        switch(r1) {
            case 1000: goto L23;
            case 1001: goto L21;
            case 1002: goto L19;
            case 1003: goto L17;
            case 1004: goto L15;
            default: goto L7;
        };
    L7:
        switch(r1) {
            case 2000: goto L41;
            case 2001: goto L39;
            case 2002: goto L37;
            case 2003: goto L35;
            case 2004: goto L33;
            case 2005: goto L31;
            case 2006: goto L29;
            case 2007: goto L27;
            case 2008: goto L25;
            default: goto L8;
        };
    L8:
        switch(r1) {
            case 3001: goto L49;
            case 3002: goto L47;
            case 3003: goto L45;
            case 3004: goto L43;
            default: goto L9;
        };
    L9:
        switch(r1) {
            case 4001: goto L59;
            case 4002: goto L57;
            case 4003: goto L55;
            case 4004: goto L53;
            case 4005: goto L51;
            default: goto L10;
        };
    L10:
        switch(r1) {
            case 6000: goto L77;
            case 6001: goto L75;
            case 6002: goto L73;
            case 6003: goto L71;
            case 6004: goto L69;
            case 6005: goto L67;
            case 6006: goto L65;
            case 6007: goto L63;
            case 6008: goto L61;
            default: goto L12;
        };
    L61:
        return "ERROR_CODE_DRM_LICENSE_EXPIRED";
    L63:
        return "ERROR_CODE_DRM_DEVICE_REVOKED";
    L65:
        return "ERROR_CODE_DRM_SYSTEM_ERROR";
    L67:
        return "ERROR_CODE_DRM_DISALLOWED_OPERATION";
    L69:
        return "ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED";
    L71:
        return "ERROR_CODE_DRM_CONTENT_ERROR";
    L73:
        return "ERROR_CODE_DRM_PROVISIONING_FAILED";
    L75:
        return "ERROR_CODE_DRM_SCHEME_UNSUPPORTED";
    L77:
        return "ERROR_CODE_DRM_UNSPECIFIED";
    L12:
        if (r1 < 1000000) goto L79;
        return "custom error code";
    L79:
        return "invalid error code";
    L51:
        return "ERROR_CODE_DECODING_FORMAT_UNSUPPORTED";
    L53:
        return "ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES";
    L55:
        return "ERROR_CODE_DECODING_FAILED";
    L57:
        return "ERROR_CODE_DECODER_QUERY_FAILED";
    L59:
        return "ERROR_CODE_DECODER_INIT_FAILED";
    L43:
        return "ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED";
    L45:
        return "ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED";
    L47:
        return "ERROR_CODE_PARSING_MANIFEST_MALFORMED";
    L49:
        return "ERROR_CODE_PARSING_CONTAINER_MALFORMED";
    L25:
        return "ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE";
    L27:
        return "ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED";
    L29:
        return "ERROR_CODE_IO_NO_PERMISSION";
    L31:
        return "ERROR_CODE_IO_FILE_NOT_FOUND";
    L33:
        return "ERROR_CODE_IO_BAD_HTTP_STATUS";
    L35:
        return "ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE";
    L37:
        return "ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT";
    L39:
        return "ERROR_CODE_IO_NETWORK_CONNECTION_FAILED";
    L41:
        return "ERROR_CODE_IO_UNSPECIFIED";
    L15:
        return "ERROR_CODE_FAILED_RUNTIME_CHECK";
    L17:
        return "ERROR_CODE_TIMEOUT";
    L19:
        return "ERROR_CODE_BEHIND_LIVE_WINDOW";
    L21:
        return "ERROR_CODE_REMOTE_ERROR";
    L23:
        return "ERROR_CODE_UNSPECIFIED";
    L81:
        return "ERROR_CODE_AUDIO_TRACK_WRITE_FAILED";
    }

    private static Throwable a(Bundle r4) {
        String r0 = r4.getString(b(3));
        String r5 = r4.getString(b(4));
        Throwable r2 = null;
        if (TextUtils.isEmpty(r0) == false) goto L13;
        return null;
    L13:
        Class<?> r1 = Class.forName(r0, true, kh.class.getClassLoader());     // Catch: Throwable -> L12
        if (Throwable.class.isAssignableFrom(r1) == false) goto L9;
        r2 = a(r1, r5);     // Catch: Throwable -> L12
    L9:
        if (r2 == null) goto L11;
        return r2;
    L11:
        return a(r5);
    }

    private static Throwable a(Class r4, String r5) {
        return (Throwable) r4.getConstructor(new Class[]{String.class}).newInstance(new Object[]{r5});
    }

    protected static String b(int r1) {
        return Integer.toString(r1, 36);
    }

    public final String a() {
        return a(this.a);
    }
}
