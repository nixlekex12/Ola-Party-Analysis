package kotlinx.coroutines.internal;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class c {

    @NotNull
    private static final d0 a = null;

    static {
        a = new d0("CLOSED");
    }

    public static final /* synthetic */ d0 a() {
        return a;
    }

    @NotNull
    public static final <N extends d<N>> N b(@NotNull N r2) {
    L2:
        Object r0 = d.a(r2);
        if (r0 == a()) goto L4;
        d r1 = (d) r0;
        if (r1 == null) goto L8;
        r2 = (N) r1;
        goto L2
    L8:
        if (r2.j() == false) goto L2;
        return r2;
    L4:
        return r2;
    }

    @NotNull
    public static final <S extends a0<S>> Object c(@NotNull S r4, long r5, @NotNull Function2<? super Long, ? super S, ? extends S> r7) {
    L3:
        if (r4.c >= r5) goto L5;
    L9:
        Object r0 = d.a(r4);
        if (r0 == a()) goto L12;
        S r1 = (S) ((d) r0);
        if (r1 != null) goto L15;
        r1 = r7.invoke(Long.valueOf(r4.c + 1), r4);
        if (r4.l(r1) == false) goto L3;
        if (r4.h() == false) goto L15;
        r4.k();
    L15:
        r4 = (Object) r1;
        goto L3
    L12:
        return b0.a(a);
    L5:
        if (r4.h() == true) goto L9;
        return b0.a(r4);
    }
}
