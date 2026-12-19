package com.hiyo.webviewx.internal.error;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum ErrorDomain extends Enum<ErrorDomain> {
    private static final /* synthetic */ ErrorDomain[] $VALUES = null;
    public static final ErrorDomain BUSINESS = null;
    public static final ErrorDomain HTTP = null;
    public static final ErrorDomain SUCCESS = null;
    public static final ErrorDomain WEBVIEW = null;

    @NotNull
    private final String value;

    private static final /* synthetic */ ErrorDomain[] $values() {
        return new ErrorDomain[]{SUCCESS, HTTP, WEBVIEW, BUSINESS};
    }

    static {
        SUCCESS = new ErrorDomain("SUCCESS", 0, "success");
        HTTP = new ErrorDomain("HTTP", 1, "http");
        WEBVIEW = new ErrorDomain("WEBVIEW", 2, "webview");
        BUSINESS = new ErrorDomain("BUSINESS", 3, "business");
        $VALUES = $values();
    }

    private ErrorDomain(String r1, int r2, String r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ErrorDomain valueOf(String r1) {
        return (ErrorDomain) Enum.valueOf(ErrorDomain.class, r1);
    }

    public static ErrorDomain[] values() {
        return (ErrorDomain[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
