package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class LazyActorCoroutine<E> extends a<E> {

    @NotNull
    private kotlin.coroutines.c<? super Unit> f;

    public static final /* synthetic */ void d1(LazyActorCoroutine r0, kotlinx.coroutines.selects.k r1, Object r2) {
        r0.e1(r1, r2);
    }

    private final void e1(kotlinx.coroutines.selects.k<?> r2, Object r3) {
        H0();
        super.i().c().invoke(this, r2, r3);
    }

    @Override // kotlinx.coroutines.channels.e, kotlinx.coroutines.channels.o
    public boolean E(@Nullable Throwable r1) {
        boolean r2 = super.E(r1);
        start();
        return r2;
    }

    @Override // kotlinx.coroutines.channels.e, kotlinx.coroutines.channels.o
    @Nullable
    public Object G(E r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
        start();
        Object r3 = super.G(r1, r2);
        if (r3 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        return r3;
    L6:
        return Unit.a;
    }

    @Override // kotlinx.coroutines.r1
    protected void H0() {
        kotlinx.coroutines.intrinsics.a.b(this.f, this);
    }

    @Override // kotlinx.coroutines.channels.e, kotlinx.coroutines.channels.o
    @NotNull
    public kotlinx.coroutines.selects.h<E, o<E>> i() {
        LazyActorCoroutine$onSend$1 r0 = LazyActorCoroutine$onSend$1.INSTANCE;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        return new kotlinx.coroutines.selects.i(this, (kotlin.jvm.functions.n) e0.f(r0, 3), super.i().b(), null, 8, null);
    }

    @Override // kotlinx.coroutines.channels.e, kotlinx.coroutines.channels.o
    @NotNull
    public Object r(E r1) {
        start();
        return super.r(r1);
    }
}
