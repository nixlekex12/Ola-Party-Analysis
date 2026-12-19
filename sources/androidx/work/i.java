package androidx.work;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    class a extends i {
        a() {
        }

        @Override // androidx.work.i
        @Nullable
        public h a(@NonNull String r1) {
            return null;
        }
    }

    public i() {
    }

    @NonNull
    @RestrictTo
    public static i c() {
        return new a();
    }

    @Nullable
    public abstract h a(@NonNull String r1);

    @Nullable
    @RestrictTo
    public final h b(@NonNull String r2) {
        h r0 = a(r2);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return h.a(r2);
    }
}
