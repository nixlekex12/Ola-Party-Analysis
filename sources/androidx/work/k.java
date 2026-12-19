package androidx.work;

import android.os.Build;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class k extends q {

    public static final class a extends q.a<a, k> {
        public a(@NonNull Class<? extends ListenableWorker> r2) {
            super(r2);
            androidx.work.impl.model.p r3 = this.c;
            r3.d = OverwritingInputMerger.class.getName();
        }

        @Override // androidx.work.q.a
        @NonNull
        /* bridge */ /* synthetic */ q c() {
            return g();
        }

        @Override // androidx.work.q.a
        @NonNull
        /* bridge */ /* synthetic */ q.a d() {
            return h();
        }

        @NonNull
        k g() {
            if (this.a == false) goto L12;
            if (Build.VERSION.SDK_INT < 23) goto L12;
            if (this.c.j.h() == false) goto L12;
            throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
        L12:
            return new k(this);
        }

        @NonNull
        a h() {
            return this;
        }
    }

    k(a r3) {
        super(r3.b, r3.c, r3.d);
    }

    @NonNull
    public static k d(@NonNull Class<? extends ListenableWorker> r1) {
        return new a(r1).b();
    }
}
