package com.linecorp.linesdk.a.a;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
abstract class a<T> implements com.linecorp.linesdk.a.a.a.c<T> {

    @NonNull
    private final com.linecorp.linesdk.a.a.a.b a;

    a() {
        this(new com.linecorp.linesdk.a.a.a.b());
    }

    @VisibleForTesting
    private a(@NonNull com.linecorp.linesdk.a.a.a.b r1) {
        this.a = r1;
    }

    @Override // com.linecorp.linesdk.a.a.a.c
    @NonNull
    public final T a(@NonNull InputStream r2) {
        return b(this.a.b(r2));
    L4:
        e = move-exception;
        throw new IOException(e);
    }

    @NonNull
    abstract T b(@NonNull JSONObject r1);
}
