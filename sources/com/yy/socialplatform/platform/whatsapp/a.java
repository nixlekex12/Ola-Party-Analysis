package com.yy.socialplatform.platform.whatsapp;

import android.content.Context;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.callback.k;
import com.yy.socialplatformbase.data.ShareData;

/* JADX INFO: loaded from: classes10.dex */
public class a extends com.yy.socialplatformbase.a {
    private b d;

    public a(Context r1, int r2) {
        super(r1, r2);
        this.d = new b();
    }

    @Override // com.yy.socialplatformbase.a
    public void A(ShareData r2, k r3) {
        super.A(r2, r3);
        r2.systemSharePkgName = g();
        this.d.a(this.b, r2);
    }

    @Override // com.yy.socialplatformbase.a
    public String f() {
        return "WhatsApp";
    }

    @Override // com.yy.socialplatformbase.a
    public String g() {
        return "com.whatsapp";
    }

    @Override // com.yy.socialplatformbase.a
    public void p(i r1) {
    }

    @Override // com.yy.socialplatformbase.a
    public void q() {
    }
}
