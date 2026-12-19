package com.appsflyer.internal.components.network.http.exceptions;

import androidx.annotation.NonNull;
import com.appsflyer.internal.AFc1fSDK;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ParsingException extends IOException {

    @NonNull
    private final AFc1fSDK<String> AFKeystoreWrapper;

    public ParsingException(String r1, Throwable r2, @NonNull AFc1fSDK<String> r3) {
        super(r1, r2);
        this.AFKeystoreWrapper = r3;
    }

    @NonNull
    public AFc1fSDK<String> getRawResponse() {
        return this.AFKeystoreWrapper;
    }
}
