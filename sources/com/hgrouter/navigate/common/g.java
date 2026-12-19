package com.hgrouter.navigate.common;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class g extends com.hgrouter.navigate.core.f {

    @NonNull
    private final com.hgrouter.navigate.utils.a<com.hgrouter.navigate.core.f> b;

    @Nullable
    private String c;

    @Nullable
    private com.hgrouter.navigate.core.f d;

    class a implements com.hgrouter.navigate.core.e {
        final /* synthetic */ com.hgrouter.navigate.core.h a;
        final /* synthetic */ com.hgrouter.navigate.core.e b;
        final /* synthetic */ g c;

        a(g r1, com.hgrouter.navigate.core.h r2, com.hgrouter.navigate.core.e r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.hgrouter.navigate.core.e
        public void onComplete(int r2) {
            this.b.onComplete(r2);
        }

        @Override // com.hgrouter.navigate.core.e
        public void z() {
            g.f(this.c, this.a, this.b);
        }
    }

    public g() {
        this.b = new com.hgrouter.navigate.utils.a();
        this.d = null;
    }

    static /* bridge */ /* synthetic */ void f(g r0, com.hgrouter.navigate.core.h r1, com.hgrouter.navigate.core.e r2) {
        r0.h(r1, r2);
    }

    private com.hgrouter.navigate.core.f g(@NonNull com.hgrouter.navigate.core.h r3) {
        String r4 = r3.i().getPath();
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return null;
    L5:
        String r5 = com.hgrouter.navigate.utils.e.a(r4);
        if (TextUtils.isEmpty(this.c) == false) goto L11;
        com.hgrouter.navigate.utils.a<com.hgrouter.navigate.core.f> r0 = this.b;
    L9:
        return r0.a(r5);
    L11:
        if (r5.startsWith(this.c) == false) goto L13;
        r0 = this.b;
        r5 = r5.substring(this.c.length());
        goto L9
    L13:
        return null;
    }

    private void h(@NonNull com.hgrouter.navigate.core.h r2, @NonNull com.hgrouter.navigate.core.e r3) {
        com.hgrouter.navigate.core.f r0 = this.d;
        if (r0 == null) goto L5;
        r0.c(r2, r3);
        return;
    L5:
        r3.z();
    }

    @Override // com.hgrouter.navigate.core.f
    protected void d(@NonNull com.hgrouter.navigate.core.h r3, @NonNull com.hgrouter.navigate.core.e r4) {
        com.hgrouter.navigate.core.f r0 = g(r3);
        if (r0 == null) goto L5;
        r0.c(r3, new a(this, r3, r4));
        return;
    L5:
        h(r3, r4);
    }

    @Override // com.hgrouter.navigate.core.f
    protected boolean e(@NonNull com.hgrouter.navigate.core.h r2) {
        if (this.d == null) goto L5;
    L8:
        return true;
    L5:
        if (g(r2) != null) goto L8;
        return false;
    }

    public void i(String r3, Object r4, boolean r5, com.hgrouter.navigate.core.g... r6) {
        if (TextUtils.isEmpty(r3) == true) goto L8;
        String r7 = com.hgrouter.navigate.utils.e.a(r3);
        com.hgrouter.navigate.core.f r8 = com.hgrouter.navigate.components.h.b(r4, r5, r6);
        com.hgrouter.navigate.core.f r9 = this.b.c(r7, r8);
        if (r9 == null) goto L9;
        com.yy.base.a.g("PathHandler", "[%s] 重复注册path='%s'的UriHandler: %s, %s", null, new Object[]{this, r7, r9, r8});
        return;
    L9:
        return;
    }

    public void j(String r2, Object r3, com.hgrouter.navigate.core.g... r4) {
        i(r2, r3, false, r4);
    }

    public g k(@NonNull com.hgrouter.navigate.core.f r1) {
        this.d = r1;
        return this;
    }
}
