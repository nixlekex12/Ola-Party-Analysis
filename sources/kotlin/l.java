package kotlin;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class l {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LazyThreadSafetyMode.values().length];
            r0[LazyThreadSafetyMode.SYNCHRONIZED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[LazyThreadSafetyMode.PUBLICATION.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[LazyThreadSafetyMode.NONE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public l() {
    }

    @NotNull
    public static <T> j<T> a(@NotNull LazyThreadSafetyMode r2, @NotNull Function0<? extends T> r3) {
        Intrinsics.checkNotNullParameter(r2, "mode");
        Intrinsics.checkNotNullParameter(r3, "initializer");
        int r4 = a.a[r2.ordinal()];
        int r1 = 2;
        if (r4 == 1) goto L11;
        if (r4 == 2) goto L14;
        if (r4 != 3) goto L9;
        return new UnsafeLazyImpl(r3);
    L9:
        throw new NoWhenBranchMatchedException();
    L14:
        return new SafePublicationLazyImpl(r3);
    L11:
        DefaultConstructorMarker r0 = null;
        return new SynchronizedLazyImpl(r3, r0, r1, r0);
    }

    @NotNull
    public static <T> j<T> b(@NotNull Function0<? extends T> r3) {
        Intrinsics.checkNotNullParameter(r3, "initializer");
        DefaultConstructorMarker r1 = null;
        return new SynchronizedLazyImpl(r3, r1, 2, r1);
    }
}
