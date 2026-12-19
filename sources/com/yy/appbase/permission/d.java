package com.yy.appbase.permission;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.yy.appbase.permission.checker.s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi
class d implements g, h, com.yy.appbase.permission.source.b.a {
    private static final com.yy.appbase.permission.checker.j g = null;
    private static final com.yy.appbase.permission.checker.j h = null;
    private com.yy.appbase.permission.source.b a;
    private String[] b;
    private f c;
    private a d;
    private a e;
    private String[] f;

    static {
        g = new s();
        h = new com.yy.appbase.permission.checker.h();
    }

    d(com.yy.appbase.permission.source.b r1) {
        this.a = r1;
    }

    private void g(@NonNull List<String> r2) {
        a r0 = this.e;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    private void h() {
        if (this.d == null) goto L13;
        List<String> r0 = Arrays.asList(this.b);
        this.d.a(r0);     // Catch: Exception -> L7
        return;
    L7:
        a r1 = this.e;
        if (r1 == null) goto L14;
        r1.a(r0);
        return;
    L14:
        return;
    }

    private static List<String> j(com.yy.appbase.permission.checker.j r8, @NonNull com.yy.appbase.permission.source.b r9, @NonNull String... r10) {
        ArrayList r0 = new ArrayList(1);
        int r2 = r10.length;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L8;
        String r5 = r10[r4];
        if (r8.a(r9.a(), new String[]{r5}) == true) goto L7;
        r0.add(r5);
    L7:
        r4 = r4 + 1;
        goto L3
    L8:
        return r0;
    }

    private static List<String> k(@NonNull com.yy.appbase.permission.source.b r5, @NonNull String... r6) {
        ArrayList r0 = new ArrayList(1);
        int r1 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        String r3 = r6[r2];
        if (r5.b(r3) == false) goto L7;
        r0.add(r3);
    L7:
        r2 = r2 + 1;
        goto L3
    L8:
        return r0;
    }

    @Override // com.yy.appbase.permission.g
    @NonNull
    public g a(a r1) {
        this.d = r1;
        return this;
    }

    @Override // com.yy.appbase.permission.source.b.a
    public void b(@NonNull String[] r3) {
        List<String> r4 = j(g, this.a, r3);
        if (r4.isEmpty() == false) goto L5;
        h();
        return;
    L5:
        g(r4);
    }

    @Override // com.yy.appbase.permission.g
    @NonNull
    public g c(a r1) {
        this.e = r1;
        return this;
    }

    @Override // com.yy.appbase.permission.g
    public List<String> d() {
        return j(g, this.a, this.b);
    }

    @Override // com.yy.appbase.permission.g
    @NonNull
    public g e(String... r1) {
        this.b = r1;
        return this;
    }

    @Override // com.yy.appbase.permission.g
    public List<String> f() {
        return j(h, this.a, this.b);
    }

    @RequiresApi
    public void i() {
        this.a.c(this.f, this);     // Catch: Exception -> L4
        return;
    L4:
        g(Arrays.asList(this.b));
    }

    @Override // com.yy.appbase.permission.g
    public void start() {
        List<String> r0 = j(g, this.a, this.b);
        String[] r1 = (String[]) r0.toArray(new String[r0.size()]);
        this.f = r1;
        if (r1.length <= 0) goto L10;
        List<String> r2 = k(this.a, r1);
        if (r2.size() <= 0) goto L9;
        f r3 = this.c;
        if (r3 == null) goto L9;
        r3.a(this.a.a(), r2, this);
        return;
    L9:
        i();
        return;
    L10:
        h();
    }
}
