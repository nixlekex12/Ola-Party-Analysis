package kotlinx.coroutines;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final enum CoroutineStart extends Enum<CoroutineStart> {
    private static final /* synthetic */ CoroutineStart[] $VALUES = null;

    @ExperimentalCoroutinesApi
    public static final CoroutineStart ATOMIC = null;
    public static final CoroutineStart DEFAULT = null;
    public static final CoroutineStart LAZY = null;
    public static final CoroutineStart UNDISPATCHED = null;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[CoroutineStart.values().length];
            r0[CoroutineStart.DEFAULT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[CoroutineStart.ATOMIC.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[CoroutineStart.UNDISPATCHED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[CoroutineStart.LAZY.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    private static final /* synthetic */ CoroutineStart[] $values() {
        return new CoroutineStart[]{DEFAULT, LAZY, ATOMIC, UNDISPATCHED};
    }

    static {
        DEFAULT = new CoroutineStart("DEFAULT", 0);
        LAZY = new CoroutineStart("LAZY", 1);
        ATOMIC = new CoroutineStart("ATOMIC", 2);
        UNDISPATCHED = new CoroutineStart("UNDISPATCHED", 3);
        $VALUES = $values();
    }

    private CoroutineStart(String r1, int r2) {
        super(r1, r2);
    }

    @InternalCoroutinesApi
    public static /* synthetic */ void isLazy$annotations() {
    }

    public static CoroutineStart valueOf(String r1) {
        return (CoroutineStart) Enum.valueOf(CoroutineStart.class, r1);
    }

    public static CoroutineStart[] values() {
        return (CoroutineStart[]) $VALUES.clone();
    }

    @InternalCoroutinesApi
    public final <T> void invoke(@NotNull Function1<? super kotlin.coroutines.c<? super T>, ? extends Object> r3, @NotNull kotlin.coroutines.c<? super T> r4) {
        int r0 = a.a[ordinal()];
        if (r0 != 1) goto L5;
        kotlinx.coroutines.intrinsics.a.c(r3, r4);
        return;
    L5:
        if (r0 != 2) goto L7;
        kotlin.coroutines.e.a(r3, r4);
        return;
    L7:
        if (r0 != 3) goto L9;
        kotlinx.coroutines.intrinsics.b.a(r3, r4);
        return;
    L9:
        if (r0 != 4) goto L12;
        return;
    L12:
        throw new NoWhenBranchMatchedException();
    }

    @InternalCoroutinesApi
    public final <R, T> void invoke(@NotNull Function2<? super R, ? super kotlin.coroutines.c<? super T>, ? extends Object> r7, R r8, @NotNull kotlin.coroutines.c<? super T> r9) {
        int r0 = a.a[ordinal()];
        if (r0 != 1) goto L5;
        kotlinx.coroutines.intrinsics.a.e(r7, r8, r9, null, 4, null);
        return;
    L5:
        if (r0 != 2) goto L7;
        kotlin.coroutines.e.b(r7, r8, r9);
        return;
    L7:
        if (r0 != 3) goto L9;
        kotlinx.coroutines.intrinsics.b.b(r7, r8, r9);
        return;
    L9:
        if (r0 != 4) goto L12;
        return;
    L12:
        throw new NoWhenBranchMatchedException();
    }

    public final boolean isLazy() {
        if (this != LAZY) goto L5;
        return true;
    L5:
        return false;
    }
}
