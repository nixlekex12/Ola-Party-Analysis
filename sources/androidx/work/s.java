package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    private static final String a = null;

    class a extends s {
        a() {
        }

        @Override // androidx.work.s
        @Nullable
        public ListenableWorker a(@NonNull Context r1, @NonNull String r2, @NonNull WorkerParameters r3) {
            return null;
        }
    }

    static {
        a = j.f("WorkerFactory");
    }

    public s() {
    }

    @NonNull
    @RestrictTo
    public static s c() {
        return new a();
    }

    @Nullable
    public abstract ListenableWorker a(@NonNull Context r1, @NonNull String r2, @NonNull WorkerParameters r3);

    @Nullable
    @RestrictTo
    public final ListenableWorker b(@NonNull Context r11, @NonNull String r12, @NonNull WorkerParameters r13) {
        ListenableWorker r0 = a(r11, r12, r13);
        if (r0 != null) goto L14;
        Class r4 = null;
        r4 = Class.forName(r12).asSubclass(ListenableWorker.class);     // Catch: Throwable -> L7
    L9:
        if (r4 == null) goto L14;
        r0 = (ListenableWorker) r4.getDeclaredConstructor(new Class[]{Context.class, WorkerParameters.class}).newInstance(new Object[]{r11, r13});     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        j.c().b(a, "Could not instantiate " + r12, new Throwable[]{th});
    L7:
        th = move-exception;
        j.c().b(a, "Invalid class: " + r12, new Throwable[]{th});
    L14:
        if (r0 != null) goto L16;
    L20:
        return r0;
    L16:
        if (r0.isUsed() == false) goto L20;
        throw new IllegalStateException(String.format("WorkerFactory (%s) returned an instance of a ListenableWorker (%s) which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.", new Object[]{getClass().getName(), r12}));
    }
}
