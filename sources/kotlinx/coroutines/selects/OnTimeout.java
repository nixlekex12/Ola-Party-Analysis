package kotlinx.coroutines.selects;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final class OnTimeout {
    private final long a;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ k a;
        final /* synthetic */ OnTimeout b;

        public a(k r1, OnTimeout r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.e(this.b, Unit.a);
        }
    }

    public OnTimeout(long r1) {
        this.a = r1;
    }

    public static final /* synthetic */ void a(OnTimeout r0, k r1, Object r2) {
        r0.c(r1, r2);
    }

    private final void c(k<?> r5, Object r6) {
        if (this.a > 0) goto L6;
        r5.c(Unit.a);
        return;
    L6:
        a r7 = new a(r5, this);
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        SelectImplementation r0 = (SelectImplementation) r5;
        CoroutineContext r1 = r5.getContext();
        r5.d(DelayKt.c(r1).O(this.a, r7, r1));
    }

    @NotNull
    public final d b() {
        OnTimeout$selectClause$1 r0 = OnTimeout$selectClause$1.INSTANCE;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        return new e(this, (kotlin.jvm.functions.n) e0.f(r0, 3), null, 4, null);
    }
}
