package kotlinx.coroutines.selects;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class SelectKt {

    @NotNull
    private static final kotlin.jvm.functions.n<Object, Object, Object, Object> a = null;

    @NotNull
    private static final d0 b = null;

    @NotNull
    private static final d0 c = null;

    @NotNull
    private static final d0 d = null;

    @NotNull
    private static final d0 e = null;

    @NotNull
    private static final d0 f = null;

    static {
        a = SelectKt$DUMMY_PROCESS_RESULT_FUNCTION$1.INSTANCE;
        b = new d0("STATE_REG");
        c = new d0("STATE_COMPLETED");
        d = new d0("STATE_CANCELLED");
        e = new d0("NO_RESULT");
        f = new d0("PARAM_CLAUSE_0");
    }

    private static final TrySelectDetailedResult a(int r3) {
        if (r3 == 0) goto L15;
        if (r3 == 1) goto L18;
        if (r3 == 2) goto L17;
        if (r3 != 3) goto L11;
        return TrySelectDetailedResult.ALREADY_SELECTED;
    L11:
        throw new IllegalStateException(("Unexpected internal result: " + r3).toString());
    L17:
        return TrySelectDetailedResult.CANCELLED;
    L18:
        return TrySelectDetailedResult.REREGISTER;
    L15:
        return TrySelectDetailedResult.SUCCESSFUL;
    }

    public static final /* synthetic */ TrySelectDetailedResult b(int r0) {
        return a(r0);
    }

    public static final /* synthetic */ kotlin.jvm.functions.n c() {
        return a;
    }

    public static final /* synthetic */ d0 d() {
        return e;
    }

    public static final /* synthetic */ d0 e() {
        return d;
    }

    public static final /* synthetic */ d0 f() {
        return c;
    }

    public static final /* synthetic */ d0 g() {
        return b;
    }

    public static final /* synthetic */ boolean h(kotlinx.coroutines.l r0, Function1 r1) {
        return j(r0, r1);
    }

    @NotNull
    public static final d0 i() {
        return f;
    }

    private static final boolean j(kotlinx.coroutines.l<? super Unit> r2, Function1<? super Throwable, Unit> r3) {
        Object r4 = r2.A(Unit.a, null, r3);
        if (r4 != null) goto L6;
        return false;
    L6:
        r2.x(r4);
        return true;
    }
}
