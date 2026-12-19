package com.yy.abtest.core;

import com.yy.abtest.g;
import com.yy.abtest.h;
import com.yy.abtest.http.c;
import com.yy.abtest.utils.d;

/* JADX INFO: loaded from: classes5.dex */
public class b implements g {
    private a a;

    public b(a r1) {
        this.a = r1;
    }

    @Override // com.yy.abtest.g
    public g a(h r1) {
        d.d(r1);
        return this;
    }

    @Override // com.yy.abtest.g
    public void apply() {
        this.a.p();
    }

    @Override // com.yy.abtest.g
    public g b(c r2) {
        this.a.B(r2);
        return this;
    }

    @Override // com.yy.abtest.g
    public g c(boolean r2) {
        this.a.G(r2);
        return this;
    }

    @Override // com.yy.abtest.g
    public g d(long r2) {
        this.a.D(r2);
        return this;
    }

    @Override // com.yy.abtest.g
    public g e(String r2) {
        this.a.z(r2);
        return this;
    }

    @Override // com.yy.abtest.g
    public g f(int r2) {
        this.a.y(r2);
        return this;
    }

    @Override // com.yy.abtest.g
    public g g(boolean r2) {
        this.a.F(r2);
        return this;
    }

    @Override // com.yy.abtest.g
    public g setAreaCode(String r2) {
        this.a.A(r2);
        return this;
    }

    @Override // com.yy.abtest.g
    public g setUrl(String r2) {
        this.a.E(r2);
        return this;
    }
}
