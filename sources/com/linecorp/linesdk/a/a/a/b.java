package com.linecorp.linesdk.a.a.a;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements c<JSONObject> {

    @NonNull
    private final d a;

    public b() {
        this.a = new d();
    }

    @Override // com.linecorp.linesdk.a.a.a.c
    @NonNull
    public final /* synthetic */ JSONObject a(@NonNull InputStream r1) {
        return b(r1);
    }

    @NonNull
    public final JSONObject b(@NonNull InputStream r3) {
        return new JSONObject(this.a.b(r3));
    L4:
        e = move-exception;
        throw new IOException(e);
    }
}
