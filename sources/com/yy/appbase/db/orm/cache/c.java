package com.yy.appbase.db.orm.cache;

import android.util.Log;
import androidx.annotation.NonNull;
import com.yy.appbase.db.orm.bean.KvoDbBean;
import com.yy.appbase.db.orm.f;
import com.yy.base.cache.e;
import com.yy.base.cache.g;
import com.yy.base.cache.h;
import com.yy.base.cache.i;
import com.yy.base.logger.m;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class c<T extends KvoDbBean> extends f<T> {
    private final String k;
    private final e<T> l;

    class a extends e.c<T> {
        final /* synthetic */ g.a a;
        final /* synthetic */ c b;

        a(c r1, g.a r2) {
            this.b = r1;
            this.a = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.base.cache.e.c
        public /* bridge */ /* synthetic */ boolean a(h r1, Object r2) {
            return d(r1, (KvoDbBean) r2);
        }

        @Override // com.yy.base.cache.e.c
        public /* bridge */ /* synthetic */ Object b(@NonNull h r1) {
            return e(r1);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.yy.base.cache.e.c
        public void c(@NonNull h r2, @NonNull i<T> r3) {
            this.a.b.c(r2, r3);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public boolean d(h r2, T r3) {
            return this.a.b.a(r2, r3);
        }

        public T e(@NonNull h r3) {
            T r0 = (T) c.v(this.b, r3.b(0));
            if (r0 == null) goto L5;
            return r0;
        L5:
            return (T) this.a.b.b(r3);
        }
    }

    public c(@NonNull d<T> r3) {
        super(r3);
        this.k = "JCacheTableInfo_" + r3.b.getSimpleName();
        this.l = w(r3);
    }

    static /* synthetic */ KvoDbBean v(c r0, Object r1) {
        return super.m(r1);
    }

    private e<T> w(@NonNull d<T> r5) {
        g.a<T> r0 = r5.d;
        g.a r1 = new g.a().b(r5.b).c(r0.c).d(r0.d).a(new a(this, r0));
        if (com.yy.base.event.kvo.e.class.isAssignableFrom(r5.b) == false) goto L7;
        return new com.yy.base.cache.kvo.a(r1);
    L7:
        return new e(r1);
    }

    @Override // com.yy.appbase.db.orm.f
    @NonNull
    public T m(@NonNull Object r4) {
        return this.l.m(h.a(new Object[]{r4}));
    }

    @Override // com.yy.appbase.db.orm.f
    public com.yy.appbase.db.orm.wrapper.a<T> q() {
        return new com.yy.appbase.db.orm.cache.a(this.c, this);
    }

    public void x(@NonNull List<T> r7) {
        int r1 = 0;
    L12:
    L9:
        e = move-exception;
        m.d(this.k, "getAll error: " + Log.getStackTraceString(e), new Object[0]);
        return;
    L4:
        if (r1 >= r7.size()) goto L17;
        T r2 = r7.get(r1);     // Catch: IllegalAccessException -> L9
        T r3 = this.l.s(h.a(new Object[]{this.e.get(r2)}), r2);     // Catch: IllegalAccessException -> L9
        if (r3 == null) goto L8;
        r7.set(r1, r3);     // Catch: IllegalAccessException -> L9
    L8:
        r1 = r1 + 1;
        goto L12
    }
}
