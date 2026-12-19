package com.google.android.datatransport.cct.internal;

import android.util.JsonReader;
import android.util.JsonToken;
import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class LogResponse {
    public LogResponse() {
    }

    static LogResponse create(long r1) {
        return new AutoValue_LogResponse(r1);
    }

    @NonNull
    public static LogResponse fromJson(@NonNull Reader r3) throws IOException {
        JsonReader r0 = new JsonReader(r3);
        r0.beginObject();     // Catch: Throwable -> L19
    L5:
        if (r0.hasNext() == false) goto L18;
        if (r0.nextName().equals("nextRequestWaitMillis") == true) goto L9;
        r0.skipValue();     // Catch: Throwable -> L19
        goto L5
    L9:
        if (r0.peek() != JsonToken.STRING) goto L13;
        LogResponse r4 = create(Long.parseLong(r0.nextString()));     // Catch: Throwable -> L19
        r0.close();
        return r4;
    L13:
        LogResponse r5 = create(r0.nextLong());     // Catch: Throwable -> L19
        r0.close();
        return r5;
    L18:
        throw new IOException("Response is missing nextRequestWaitMillis field.");     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        r0.close();
        throw th;
    }

    public abstract long getNextRequestWaitMillis();
}
