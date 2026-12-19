package com.yy.appbase.permission;

import androidx.annotation.NonNull;
import com.yy.appbase.permission.checker.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class c implements g {
    private static final com.yy.appbase.permission.checker.j e = null;
    private com.yy.appbase.permission.source.b a;
    private String[] b;
    private a c;
    private a d;

    static {
        e = new v();
    }

    c(com.yy.appbase.permission.source.b r1) {
        this.a = r1;
    }

    private void b(@NonNull List<String> r2) {
        a r0 = this.d;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    private void g() {
        if (this.c == null) goto L13;
        List<String> r0 = Arrays.asList(this.b);
        this.c.a(r0);     // Catch: Exception -> L7
        return;
    L7:
        a r1 = this.d;
        if (r1 == null) goto L14;
        r1.a(r0);
        return;
    L14:
        return;
    }

    private static List<String> h(@NonNull com.yy.appbase.permission.source.b r9, @NonNull String... r10) {
        ArrayList r0 = new ArrayList(1);
        int r2 = r10.length;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L8;
        String r5 = r10[r4];
        if (e.a(r9.a(), new String[]{r5}) == true) goto L7;
        r0.add(r5);
    L7:
        r4 = r4 + 1;
        goto L3
    L8:
        return r0;
    }

    @Override // com.yy.appbase.permission.g
    @NonNull
    public g a(a r1) {
        this.c = r1;
        return this;
    }

    @Override // com.yy.appbase.permission.g
    @NonNull
    public g c(a r1) {
        this.d = r1;
        return this;
    }

    @Override // com.yy.appbase.permission.g
    public List<String> d() {
        return h(this.a, this.b);
    }

    @Override // com.yy.appbase.permission.g
    @NonNull
    public g e(String... r1) {
        this.b = r1;
        return this;
    }

    @Override // com.yy.appbase.permission.g
    public List<String> f() {
        return h(this.a, this.b);
    }

    @Override // com.yy.appbase.permission.g
    public void start() {
        List<String> r0 = h(this.a, this.b);
        if (r0.isEmpty() == false) goto L5;
        g();
        return;
    L5:
        b(r0);
    }
}
