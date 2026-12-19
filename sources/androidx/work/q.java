package androidx.work;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    @NonNull
    private UUID a;

    @NonNull
    private androidx.work.impl.model.p b;

    @NonNull
    private Set<String> c;

    public static abstract class a<B extends a<?, ?>, W extends q> {
        boolean a;
        UUID b;
        androidx.work.impl.model.p c;
        Set<String> d;
        Class<? extends ListenableWorker> e;

        a(@NonNull Class<? extends ListenableWorker> r4) {
            this.d = new HashSet();
            this.b = UUID.randomUUID();
            this.e = r4;
            this.c = new androidx.work.impl.model.p(this.b.toString(), r4.getName());
            a(r4.getName());
        }

        @NonNull
        public final B a(@NonNull String r2) {
            this.d.add(r2);
            return (B) d();
        }

        @NonNull
        public final W b() {
            W r0 = (W) c();
            b r1 = this.c.j;
            int r2 = Build.VERSION.SDK_INT;
            if (r2 < 24) goto L7;
            if (r1.e() == false) goto L7;
        L16:
            boolean r3 = true;
        L18:
            if (this.c.q == false) goto L23;
            if (r3 == false) goto L23;
            throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
        L23:
            this.b = UUID.randomUUID();
            androidx.work.impl.model.p r4 = new androidx.work.impl.model.p(this.c);
            this.c = r4;
            r4.a = this.b.toString();
            return r0;
        L7:
            if (r1.f() == true) goto L16;
            if (r1.g() == true) goto L16;
            if (r2 >= 23) goto L13;
        L15:
            r3 = false;
            goto L18
        L13:
            if (r1.h() == false) goto L15;
            goto L15
        }

        @NonNull
        abstract W c();

        @NonNull
        abstract B d();

        @NonNull
        public final B e(@NonNull b r2) {
            this.c.j = r2;
            return (B) d();
        }

        @NonNull
        public final B f(@NonNull d r2) {
            this.c.e = r2;
            return (B) d();
        }
    }

    @RestrictTo
    protected q(@NonNull UUID r1, @NonNull androidx.work.impl.model.p r2, @NonNull Set<String> r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    @RestrictTo
    public String a() {
        return this.a.toString();
    }

    @NonNull
    @RestrictTo
    public Set<String> b() {
        return this.c;
    }

    @NonNull
    @RestrictTo
    public androidx.work.impl.model.p c() {
        return this.b;
    }
}
