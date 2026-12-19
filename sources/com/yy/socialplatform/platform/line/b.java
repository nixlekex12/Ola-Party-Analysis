package com.yy.socialplatform.platform.line;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.callback.k;
import com.yy.socialplatformbase.data.ShareData;

/* JADX INFO: loaded from: classes10.dex */
public class b extends com.yy.socialplatformbase.a {
    private a d;
    private c e;

    public b(Context r1, int r2) {
        super(r1, r2);
        this.e = new c();
        this.d = new a((Activity) r1);
    }

    @Override // com.yy.socialplatformbase.a
    public void A(ShareData r2, k r3) {
        super.A(r2, r3);
        r2.systemSharePkgName = g();
        this.e.a(this.b, r2);
    }

    public String B() {
        return this.d.b();
    }

    public String C() {
        return this.d.c();
    }

    @Override // com.yy.socialplatformbase.a
    public String f() {
        return "LINE";
    }

    @Override // com.yy.socialplatformbase.a
    public String g() {
        return "jp.naver.line.android";
    }

    @Override // com.yy.socialplatformbase.a
    public Object k(Message r3) {
        int r0 = r3.what;
        if (r0 != com.yy.socialplatformbase.b.b) goto L7;
        return C();
    L7:
        if (r0 != com.yy.socialplatformbase.b.c) goto L11;
        return B();
    L11:
        return super.k(r3);
    }

    @Override // com.yy.socialplatformbase.a
    public void p(i r2) {
        this.d.g(r2);
    }

    @Override // com.yy.socialplatformbase.a
    public void q() {
        this.d.h();
    }

    @Override // com.yy.socialplatformbase.a
    public void s(int r2, int r3, Intent r4) {
        super.s(r2, r3, r4);
        this.d.i(r2, r3, r4);
    }
}
