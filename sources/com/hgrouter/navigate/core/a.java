package com.hgrouter.navigate.core;

import androidx.annotation.NonNull;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class a extends f {
    private final com.hgrouter.navigate.utils.b<f> b;

    /* JADX INFO: renamed from: com.hgrouter.navigate.core.a$a, reason: collision with other inner class name */
    class C0476a implements e {
        final /* synthetic */ Iterator a;
        final /* synthetic */ h b;
        final /* synthetic */ e c;
        final /* synthetic */ a d;

        C0476a(a r1, Iterator r2, h r3, e r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.hgrouter.navigate.core.e
        public void onComplete(int r2) {
            this.c.onComplete(r2);
        }

        @Override // com.hgrouter.navigate.core.e
        public void z() {
            a.f(this.d, this.a, this.b, this.c);
        }
    }

    public a() {
        this.b = new com.hgrouter.navigate.utils.b();
    }

    static /* bridge */ /* synthetic */ void f(a r0, Iterator r1, h r2, e r3) {
        r0.h(r1, r2, r3);
    }

    private void h(@NonNull Iterator<f> r3, @NonNull h r4, @NonNull e r5) {
        if (r3.hasNext() == false) goto L5;
        r3.next().c(r4, new C0476a(this, r3, r4, r5));
        return;
    L5:
        r5.z();
    }

    @Override // com.hgrouter.navigate.core.f
    protected void d(@NonNull h r2, @NonNull e r3) {
        h(this.b.iterator(), r2, r3);
    }

    @Override // com.hgrouter.navigate.core.f
    protected boolean e(@NonNull h r1) {
        return !this.b.isEmpty();
    }

    public a g(@NonNull f r2, int r3) {
        this.b.b(r2, r3);
        return this;
    }
}
