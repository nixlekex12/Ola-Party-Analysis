package com.hgrouter.navigate.regex;

import androidx.annotation.NonNull;
import com.hgrouter.generated.m1;
import com.hgrouter.navigate.core.e;
import com.hgrouter.navigate.core.h;

/* JADX INFO: loaded from: classes3.dex */
public class a extends com.hgrouter.navigate.core.a {
    private final com.hgrouter.utils.a c;

    /* JADX INFO: renamed from: com.hgrouter.navigate.regex.a$a, reason: collision with other inner class name */
    class C0477a extends com.hgrouter.utils.a {
        final /* synthetic */ a d;

        C0477a(a r1, String r2) {
            this.d = r1;
            super(r2);
        }

        @Override // com.hgrouter.utils.a
        protected void a() {
            this.d.i();
        }
    }

    public a() {
        this.c = new C0477a(this, "RegexAnnotationHandler");
    }

    @Override // com.hgrouter.navigate.core.f
    public void c(@NonNull h r2, @NonNull e r3) {
        this.c.b();
        super.c(r2, r3);
    }

    protected void i() {
        m1.c();
    }

    public void j() {
        this.c.c();
    }

    @Override // com.hgrouter.navigate.core.f
    public String toString() {
        return "RegexAnnotationHandler";
    }
}
