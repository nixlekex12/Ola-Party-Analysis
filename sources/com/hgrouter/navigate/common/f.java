package com.hgrouter.navigate.common;

import androidx.annotation.NonNull;
import com.hgrouter.generated.m1;

/* JADX INFO: loaded from: classes3.dex */
public class f extends g {
    public static final String f = null;
    private final com.hgrouter.utils.a e;

    class a extends com.hgrouter.utils.a {
        final /* synthetic */ f d;

        a(f r1, String r2) {
            this.d = r1;
            super(r2);
        }

        @Override // com.hgrouter.utils.a
        protected void a() {
            this.d.l();
        }
    }

    static {
        f = com.hgrouter.navigate.utils.e.c("hg_router", "page");
    }

    public f() {
        this.e = new a(this, "PageAnnotationHandler");
        a(d.a);
        k(e.b);
    }

    @Override // com.hgrouter.navigate.core.f
    public void c(@NonNull com.hgrouter.navigate.core.h r2, @NonNull com.hgrouter.navigate.core.e r3) {
        this.e.b();
        super.c(r2, r3);
    }

    @Override // com.hgrouter.navigate.common.g, com.hgrouter.navigate.core.f
    protected boolean e(@NonNull com.hgrouter.navigate.core.h r2) {
        return f.matches(r2.o());
    }

    protected void l() {
        m1.b();
    }

    public void m() {
        this.e.c();
    }

    @Override // com.hgrouter.navigate.core.f
    public String toString() {
        return "PageAnnotationHandler";
    }
}
