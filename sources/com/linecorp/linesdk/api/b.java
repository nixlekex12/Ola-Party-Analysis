package com.linecorp.linesdk.api;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.linecorp.linesdk.a.a.d;
import com.linecorp.linesdk.a.c;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    @NonNull
    private final Context a;

    @NonNull
    private final String b;

    @NonNull
    private Uri c;
    private boolean d;
    private boolean e;

    public b(@NonNull Context r2, @NonNull String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L7;
        this.a = r2.getApplicationContext();
        this.b = r3;
        this.c = Uri.parse("https://access.line.me/v2");
        return;
    L7:
        throw new IllegalArgumentException("channel id is empty");
    }

    @NonNull
    public a a() {
        if (this.e == true) goto L5;
        c.b(this.a);
    L5:
        com.linecorp.linesdk.api.a.b r0 = new com.linecorp.linesdk.api.a.b(this.b, new com.linecorp.linesdk.a.a.b(this.a, this.c), new d(this.a, this.c), new com.linecorp.linesdk.a.a(this.a, this.b));
        if (this.d == false) goto L9;
        return r0;
    L9:
        return (a) Proxy.newProxyInstance(com.linecorp.linesdk.api.a.b.class.getClassLoader(), new Class[]{a.class}, new com.linecorp.linesdk.api.a.a(r0, (byte) 0));
    }
}
