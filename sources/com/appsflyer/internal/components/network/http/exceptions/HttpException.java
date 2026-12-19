package com.appsflyer.internal.components.network.http.exceptions;

import androidx.annotation.NonNull;
import com.appsflyer.internal.AFc1mSDK;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class HttpException extends IOException {
    private final AFc1mSDK valueOf;

    public HttpException(@NonNull Throwable r2, @NonNull AFc1mSDK r3) {
        super(r2.getMessage(), r2);
        this.valueOf = r3;
    }

    @NonNull
    public AFc1mSDK getMetrics() {
        return this.valueOf;
    }
}
