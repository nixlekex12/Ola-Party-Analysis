package com.linecorp.linesdk.a.a.a;

import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements c<String> {

    @NonNull
    private final String a;

    public d() {
        this("UTF-8");
    }

    public d(@NonNull String r1) {
        this.a = r1;
    }

    @Override // com.linecorp.linesdk.a.a.a.c
    @NonNull
    public final /* synthetic */ String a(@NonNull InputStream r1) {
        return b(r1);
    }

    @NonNull
    public final String b(@NonNull InputStream r6) {
        StringBuilder r0 = new StringBuilder();
        BufferedReader r1 = null;
        BufferedReader r2 = new BufferedReader(new InputStreamReader(r6, this.a));     // Catch: Throwable -> L12
    L16:
        String r7 = r2.readLine();     // Catch: Throwable -> L10
        if (r7 == null) goto L8;
        r0.append(r7);     // Catch: Throwable -> L10
        goto L16
    L8:
        r2.close();
        return r0.toString();
    L10:
        th = th;
        r1 = r2;
    L13:
        if (r1 == null) goto L15;
        r1.close();
    L15:
        throw th;
    L12:
        th = th;
        goto L13
    }
}
