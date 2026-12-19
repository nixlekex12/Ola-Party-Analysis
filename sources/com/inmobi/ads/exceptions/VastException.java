package com.inmobi.ads.exceptions;

import androidx.annotation.Keep;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
public final class VastException extends Exception {
    private final int mVastErrorCode;
    private short telemetryErrorCode;

    public VastException(int r1) {
        this.mVastErrorCode = r1;
    }

    private final void convertVastErrorToTelemetryErrorCode() {
        int r0 = this.mVastErrorCode;
        if (r0 != 100) goto L5;
        short r1 = 59;
    L40:
        this.telemetryErrorCode = r1;
        return;
    L5:
        if (r0 != 101) goto L7;
        r1 = 69;
        goto L40
    L7:
        if (r0 != 201) goto L9;
        r1 = 71;
        goto L40
    L9:
        if (r0 != 405) goto L11;
        r1 = 66;
        goto L40
    L11:
        if (r0 != 900) goto L13;
        r1 = 70;
        goto L40
    L13:
        if (r0 != 600) goto L15;
        r1 = 61;
        goto L40
    L15:
        if (r0 != 601) goto L17;
        r1 = 23;
        goto L40
    L17:
        if (r0 != 603) goto L19;
        r1 = 60;
        goto L40
    L19:
        if (r0 == 604) goto L31;
        switch(r0) {
            case 300: goto L30;
            case 301: goto L29;
            case 302: goto L28;
            case 303: goto L27;
            default: goto L21;
        };
    L21:
        switch(r0) {
            case 400: goto L26;
            case 401: goto L25;
            case 402: goto L24;
            case 403: goto L23;
            default: goto L22;
        };
    L22:
        r1 = 0;
        goto L40
    L23:
        r1 = 68;
        goto L40
    L24:
        r1 = 65;
        goto L40
    L25:
        r1 = 64;
        goto L40
    L26:
        r1 = 62;
        goto L40
    L27:
        r1 = 74;
        goto L40
    L28:
        r1 = 73;
        goto L40
    L29:
        r1 = 72;
        goto L40
    L30:
        r1 = 63;
        goto L40
    L31:
        r1 = 67;
        goto L40
    }

    public static /* synthetic */ void getTelemetryErrorCode$annotations() {
    }

    public final short getTelemetryErrorCode() {
        convertVastErrorToTelemetryErrorCode();
        return this.telemetryErrorCode;
    }
}
