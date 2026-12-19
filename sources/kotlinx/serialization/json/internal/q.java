package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@SuppressAnimalSniffer
public final class q extends j {
    private final boolean c;

    public q(@NotNull h0 r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "writer");
        super(r2);
        this.c = r3;
    }

    @Override // kotlinx.serialization.json.internal.j
    public void d(byte r2) {
        boolean r0 = this.c;
        String r3 = kotlin.p.e(kotlin.p.b(r2));
        if (r0 == false) goto L5;
        m(r3);
        return;
    L5:
        j(r3);
    }

    @Override // kotlinx.serialization.json.internal.j
    public void h(int r2) {
        boolean r0 = this.c;
        int r3 = kotlin.r.b(r2);
        if (r0 == false) goto L5;
        m(m.a(r3));
        return;
    L5:
        j(n.a(r3));
    }

    @Override // kotlinx.serialization.json.internal.j
    public void i(long r2) {
        boolean r0 = this.c;
        long r3 = kotlin.t.b(r2);
        if (r0 == false) goto L5;
        m(k.a(r3));
        return;
    L5:
        j(l.a(r3));
    }

    @Override // kotlinx.serialization.json.internal.j
    public void k(short r2) {
        boolean r0 = this.c;
        String r3 = kotlin.w.e(kotlin.w.b(r2));
        if (r0 == false) goto L5;
        m(r3);
        return;
    L5:
        j(r3);
    }
}
