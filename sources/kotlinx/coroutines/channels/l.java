package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class l<E> extends e<E> implements m<E> {
    public l(@NotNull CoroutineContext r2, @NotNull d<E> r3) {
        super(r2, r3, true, true);
    }

    @Override // kotlinx.coroutines.a
    protected void Y0(@NotNull Throwable r2, boolean r3) {
        if (c1().E(r2) == true) goto L7;
        if (r3 == true) goto L8;
        d0.a(getContext(), r2);
        return;
    L8:
        return;
    }

    @Override // kotlinx.coroutines.a
    public /* bridge */ /* synthetic */ void Z0(Unit r1) {
        d1(r1);
    }

    @Override // kotlinx.coroutines.a, kotlinx.coroutines.r1, kotlinx.coroutines.l1
    public boolean a() {
        return super.a();
    }

    protected void d1(@NotNull Unit r3) {
        o.a.a(c1(), null, 1, null);
    }

    @Override // kotlinx.coroutines.channels.m
    public /* bridge */ /* synthetic */ o getChannel() {
        return b1();
    }
}
