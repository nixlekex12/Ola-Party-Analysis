package com.hiyo.webviewx.internal.error;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum HttpErrorCode extends Enum<HttpErrorCode> {
    private static final /* synthetic */ HttpErrorCode[] $VALUES = null;
    public static final HttpErrorCode IO_EXCEPTION = null;
    private final int value;

    private static final /* synthetic */ HttpErrorCode[] $values() {
        return new HttpErrorCode[]{IO_EXCEPTION};
    }

    static {
        IO_EXCEPTION = new HttpErrorCode("IO_EXCEPTION", 0, 999);
        $VALUES = $values();
    }

    private HttpErrorCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static HttpErrorCode valueOf(String r1) {
        return (HttpErrorCode) Enum.valueOf(HttpErrorCode.class, r1);
    }

    public static HttpErrorCode[] values() {
        return (HttpErrorCode[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
