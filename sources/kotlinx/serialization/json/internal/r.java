package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class r extends j {

    @NotNull
    private final kotlinx.serialization.json.a c;
    private int d;

    public r(@NotNull h0 r2, @NotNull kotlinx.serialization.json.a r3) {
        Intrinsics.checkNotNullParameter(r2, "writer");
        Intrinsics.checkNotNullParameter(r3, "json");
        super(r2);
        this.c = r3;
    }

    @Override // kotlinx.serialization.json.internal.j
    public void b() {
        n(true);
        this.d++;
    }

    @Override // kotlinx.serialization.json.internal.j
    public void c() {
        int r0 = 0;
        n(false);
        j("\n");
        int r1 = this.d;
    L3:
        if (r0 >= r1) goto L5;
        j(this.c.g().i());
        r0 = r0 + 1;
        goto L3
    }

    @Override // kotlinx.serialization.json.internal.j
    public void o() {
        e(' ');
    }

    @Override // kotlinx.serialization.json.internal.j
    public void p() {
        this.d--;
    }
}
