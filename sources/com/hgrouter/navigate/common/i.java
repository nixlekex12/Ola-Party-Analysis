package com.hgrouter.navigate.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hgrouter.generated.m1;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class i extends com.hgrouter.navigate.core.f {
    private final Map<String, g> b;
    private final String c;
    private final String d;
    private final com.hgrouter.utils.a e;

    class a extends com.hgrouter.utils.a {
        final /* synthetic */ i d;

        a(i r1, String r2) {
            this.d = r1;
            super(r2);
        }

        @Override // com.hgrouter.utils.a
        protected void a() {
            this.d.g();
        }
    }

    static {
    }

    public i(@Nullable String r3, @Nullable String r4) {
        this.b = new HashMap();
        this.e = new a(this, "UriAnnotationHandler");
        this.c = com.hgrouter.navigate.utils.e.e(r3);
        this.d = com.hgrouter.navigate.utils.e.e(r4);
    }

    private g f(@NonNull com.hgrouter.navigate.core.h r2) {
        return this.b.get(r2.o());
    }

    @Override // com.hgrouter.navigate.core.f
    public void c(@NonNull com.hgrouter.navigate.core.h r2, @NonNull com.hgrouter.navigate.core.e r3) {
        this.e.b();
        super.c(r2, r3);
    }

    @Override // com.hgrouter.navigate.core.f
    protected void d(@NonNull com.hgrouter.navigate.core.h r2, @NonNull com.hgrouter.navigate.core.e r3) {
        g r0 = f(r2);
        if (r0 == null) goto L5;
        r0.c(r2, r3);
        return;
    L5:
        r3.z();
    }

    @Override // com.hgrouter.navigate.core.f
    protected boolean e(@NonNull com.hgrouter.navigate.core.h r1) {
        if (f(r1) == null) goto L5;
        return true;
    L5:
        return false;
    }

    protected void g() {
        m1.e();
    }

    public void h() {
        this.e.c();
    }

    @Override // com.hgrouter.navigate.core.f
    public String toString() {
        return "UriAnnotationHandler";
    }
}
