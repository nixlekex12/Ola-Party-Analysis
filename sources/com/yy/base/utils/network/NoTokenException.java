package com.yy.base.utils.network;

import androidx.annotation.RequiresApi;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class NoTokenException extends RuntimeException {
    public NoTokenException() {
    }

    public NoTokenException(@Nullable String r1) {
        super(r1);
    }

    public NoTokenException(@Nullable String r1, @Nullable Throwable r2) {
        super(r1, r2);
    }

    @RequiresApi
    public NoTokenException(@Nullable String r1, @Nullable Throwable r2, boolean r3, boolean r4) {
        super(r1, r2, r3, r4);
    }

    public NoTokenException(@Nullable Throwable r1) {
        super(r1);
    }
}
