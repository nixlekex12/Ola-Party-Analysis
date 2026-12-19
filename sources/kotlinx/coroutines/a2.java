package kotlinx.coroutines;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final class a2<T> extends q1 {

    @NotNull
    private final m<T> f;

    /* JADX WARN: Multi-variable type inference failed */
    public a2(@NotNull m<? super T> r1) {
        this.f = r1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable r1) {
        q(r1);
        return Unit.a;
    }

    @Override // kotlinx.coroutines.z
    public void q(@Nullable Throwable r3) {
        Object r4 = r().p0();
        if ((r4 instanceof x) == false) goto L5;
        m<T> r0 = this.f;
        Result.a r1 = Result.Companion;
        Object r5 = kotlin.n.a(((x) r4).a);
    L6:
        r0.resumeWith(Result.m826constructorimpl(r5));
        return;
    L5:
        r0 = this.f;
        Result.a r2 = Result.Companion;
        r5 = s1.h(r4);
        goto L6
    }
}
