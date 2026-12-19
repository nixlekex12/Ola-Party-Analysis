package com.yy.socialplatform.platform.google.login;

import android.content.Intent;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.data.LoginErrorResult;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class b extends com.yy.socialplatform.platform.google.login.a {
    private com.yy.socialplatform.platform.google.login.a b;
    private com.yy.socialplatform.platform.google.login.a c;
    private com.yy.socialplatform.platform.google.login.a d;

    class a implements i {
        final /* synthetic */ i a;
        final /* synthetic */ b b;

        a(b r1, i r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void a(@NotNull LoginErrorResult r3) {
            int r0 = r3.a;
            if (r0 != 12501) goto L5;
        L16:
            i r1 = this.a;
            if (r1 == null) goto L22;
            r1.a(r3);
            return;
        L22:
            return;
        L5:
            if (r0 == 16) goto L16;
            if (r0 == 13) goto L16;
            if (b.k(this.b) == null) goto L12;
            b r4 = this.b;
            b.l(r4, b.k(r4));
            b.k(this.b).h(this.a);
            return;
        L12:
            i r2 = this.a;
            if (r2 == null) goto L21;
            r2.a(r3);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void b(@NotNull com.yy.socialplatformbase.data.c r2) {
            i r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r2);
            return;
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void onCancel() {
            i r0 = this.a;
            if (r0 == null) goto L6;
            r0.onCancel();
            return;
        }
    }

    public b(com.yy.socialplatform.platform.google.login.a r1, com.yy.socialplatform.platform.google.login.a r2) {
        this.b = r1;
        this.c = r2;
    }

    static /* synthetic */ com.yy.socialplatform.platform.google.login.a k(b r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.socialplatform.platform.google.login.a l(b r0, com.yy.socialplatform.platform.google.login.a r1) {
        r0.d = r1;
        return r1;
    }

    @Override // com.yy.socialplatform.platform.google.login.a
    public com.yy.socialplatformbase.data.b a() {
        com.yy.socialplatform.platform.google.login.a r0 = this.d;
        if (r0 == null) goto L7;
        return r0.a();
    L7:
        return super.a();
    }

    @Override // com.yy.socialplatform.platform.google.login.a
    public String b() {
        com.yy.socialplatform.platform.google.login.a r0 = this.d;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.b();
    }

    @Override // com.yy.socialplatform.platform.google.login.a
    public String e() {
        com.yy.socialplatform.platform.google.login.a r0 = this.d;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.e();
    }

    @Override // com.yy.socialplatform.platform.google.login.a
    public void h(i r3) {
        com.yy.socialplatform.platform.google.login.a r0 = this.b;
        if (r0 == null) goto L5;
        this.d = r0;
        r0.h(new a(this, r3));
        return;
    L5:
        com.yy.socialplatform.platform.google.login.a r1 = this.c;
        if (r1 == null) goto L10;
        this.d = r1;
        r1.h(r3);
        return;
    L10:
        throw new RuntimeException("must has loginer!");
    }

    @Override // com.yy.socialplatform.platform.google.login.a
    public void i() {
        com.yy.socialplatform.platform.google.login.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.i();
        return;
    }

    @Override // com.yy.socialplatform.platform.google.login.a
    public void j(int r2, int r3, Intent r4) {
        com.yy.socialplatform.platform.google.login.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.j(r2, r3, r4);
        return;
    }
}
