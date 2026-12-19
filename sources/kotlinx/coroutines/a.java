package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@InternalCoroutinesApi
public abstract class a<T> extends r1 implements kotlin.coroutines.c<T>, g0 {

    @NotNull
    private final CoroutineContext c;

    public a(@NotNull CoroutineContext r1, boolean r2, boolean r3) {
        super(r3);
        if (r2 == false) goto L5;
        s0((l1) r1.get(l1.d8));
    L5:
        this.c = r1.plus(this);
    }

    @Override // kotlinx.coroutines.g0
    @NotNull
    public CoroutineContext F() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.r1
    protected final void G0(@Nullable Object r2) {
        if ((r2 instanceof x) == false) goto L5;
        x r3 = (x) r2;
        Y0(r3.a, r3.a());
        return;
    L5:
        Z0(r2);
    }

    protected void X0(@Nullable Object r1) {
        P(r1);
    }

    protected void Y0(@NotNull Throwable r1, boolean r2) {
    }

    protected void Z0(T r1) {
    }

    @Override // kotlinx.coroutines.r1, kotlinx.coroutines.l1
    public boolean a() {
        return super.a();
    }

    public final <R> void a1(@NotNull CoroutineStart r1, R r2, @NotNull Function2<? super R, ? super kotlin.coroutines.c<? super T>, ? extends Object> r3) {
        r1.invoke(r3, r2, this);
    }

    @Override // kotlinx.coroutines.r1
    @NotNull
    protected String b0() {
        return i0.a(this) + " was cancelled";
    }

    @Override // kotlin.coroutines.c
    @NotNull
    public final CoroutineContext getContext() {
        return this.c;
    }

    @Override // kotlinx.coroutines.r1
    public final void r0(@NotNull Throwable r2) {
        d0.a(this.c, r2);
    }

    @Override // kotlin.coroutines.c
    public final void resumeWith(@NotNull Object r3) {
        Object r4 = x0(a0.d(r3, null, 1, null));
        if (r4 != s1.b) goto L5;
        return;
    L5:
        X0(r4);
    }

    @Override // kotlinx.coroutines.r1
    @NotNull
    public String z0() {
        String r0 = CoroutineContextKt.b(this.c);
        if (r0 != null) goto L7;
        return super.z0();
    L7:
        return '\"' + r0 + "\":" + super.z0();
    }
}
