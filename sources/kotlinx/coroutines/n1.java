package kotlinx.coroutines;

import kotlin.PublishedApi;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@PublishedApi
public class n1 extends r1 implements v {
    private final boolean c;

    public n1(@Nullable l1 r2) {
        super(true);
        s0(r2);
        this.c = X0();
    }

    private final boolean X0() {
        r r0 = o0();
        if ((r0 instanceof s) == false) goto L5;
        s r1 = (s) r0;
    L7:
        if (r1 == null) goto L22;
        r1 r2 = r1.r();
        if (r2 == null) goto L22;
    L12:
        if (r2.l0() == true) goto L13;
        r r3 = r2.o0();
        if ((r3 instanceof s) == false) goto L18;
        s r4 = (s) r3;
    L19:
        if (r4 == null) goto L22;
        r2 = r4.r();
        if (r2 != null) goto L12;
    L18:
        r4 = null;
        goto L19
    L13:
        return true;
    L22:
        return false;
    L5:
        r1 = null;
        goto L7
    }

    @Override // kotlinx.coroutines.r1
    public boolean l0() {
        return this.c;
    }

    @Override // kotlinx.coroutines.r1
    public boolean m0() {
        return true;
    }
}
