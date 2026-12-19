package com.yy.socialplatform.platform.vk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.yy.base.g;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.callback.k;
import com.yy.socialplatformbase.callback.s;
import com.yy.socialplatformbase.data.ShareData;

/* JADX INFO: loaded from: classes10.dex */
public class c extends com.yy.socialplatformbase.a {
    private b d;
    private e e;
    private d f;
    private Context g;
    private com.yy.socialplatform.platform.vk.a h;

    class a implements com.yy.socialplatform.platform.vk.a {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatform.platform.vk.a
        public void a(i r2) {
            this.a.p(r2);
        }

        @Override // com.yy.socialplatform.platform.vk.a
        public boolean b() {
            return c.B(this.a).g();
        }
    }

    public c(Context r2, int r3) {
        super(r2, r3);
        this.h = new a(this);
        this.g = r2;
        com.yy.socialplatform.utils.c.c(g.b);
        this.d = new b((Activity) r2);
        this.e = new e(r2, this.h);
        this.d.d();
    }

    static /* synthetic */ b B(c r0) {
        return r0.d;
    }

    private d C() {
        if (this.f != null) goto L6;
        this.f = new d(this.g, this.h);
    L6:
        return this.f;
    }

    @Override // com.yy.socialplatformbase.a
    public void A(ShareData r2, k r3) {
        super.A(r2, r3);
        r2.systemSharePkgName = g();
        C().e(r2, r3);
    }

    @Override // com.yy.socialplatformbase.a
    public String f() {
        return "VK";
    }

    @Override // com.yy.socialplatformbase.a
    public String g() {
        return "com.vkontakte.android";
    }

    @Override // com.yy.socialplatformbase.a
    public void j(s r2) {
        this.e.d(r2);
    }

    @Override // com.yy.socialplatformbase.a
    public void p(i r2) {
        this.d.h(r2);
    }

    @Override // com.yy.socialplatformbase.a
    public void q() {
        this.d.i();
    }

    @Override // com.yy.socialplatformbase.a
    public void s(int r2, int r3, Intent r4) {
        super.s(r2, r3, r4);
        this.d.j(r2, r3, r4);
    }
}
