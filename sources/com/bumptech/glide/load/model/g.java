package com.bumptech.glide.load.model;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g implements com.bumptech.glide.load.c {
    private final h b;

    @Nullable
    private final URL c;

    @Nullable
    private final String d;

    @Nullable
    private String e;

    @Nullable
    private URL f;

    @Nullable
    private volatile byte[] g;
    private int h;

    public g(String r2) {
        this(r2, h.b);
    }

    public g(String r1, h r2) {
        this.d = com.bumptech.glide.util.l.b(r1);
        this.b = (h) com.bumptech.glide.util.l.d(r2);
    }

    public g(URL r2) {
        this(r2, h.b);
    }

    public g(URL r1, h r2) {
        this.c = (URL) com.bumptech.glide.util.l.d(r1);
        this.d = null;
        this.b = (h) com.bumptech.glide.util.l.d(r2);
    }

    private byte[] d() {
        if (this.g != null) goto L6;
        this.g = c().getBytes(com.bumptech.glide.load.c.a);
    L6:
        return this.g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.e) == false) goto L9;
        String r0 = this.d;
        if (TextUtils.isEmpty(r0) == false) goto L7;
        r0 = ((URL) com.bumptech.glide.util.l.d(this.c)).toString();
    L7:
        this.e = Uri.encode(r0, "@#&=*+-_.,:!?()/~'%;$");
    L9:
        return this.e;
    }

    private URL g() throws MalformedURLException {
        if (this.f != null) goto L6;
        this.f = new URL(f());
    L6:
        return this.f;
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NonNull MessageDigest r2) {
        r2.update(d());
    }

    public String c() {
        String r0 = this.d;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return ((URL) com.bumptech.glide.util.l.d(this.c)).toString();
    }

    public Map<String, String> e() {
        return this.b.getHeaders();
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object r4) {
        if ((r4 instanceof g) == false) goto L10;
        g r5 = (g) r4;
        if (c().equals(r5.c()) == true) goto L7;
        return false;
    L7:
        if (this.b.equals(r5.b) == false) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    public String h() {
        return f();
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        if (this.h != 0) goto L6;
        int r0 = c().hashCode();
        this.h = r0;
        this.h = (r0 * 31) + this.b.hashCode();
    L6:
        return this.h;
    }

    public URL i() throws MalformedURLException {
        return g();
    }

    public String toString() {
        return c();
    }
}
