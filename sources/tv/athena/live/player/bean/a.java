package tv.athena.live.player.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a {

    @NotNull
    private final String a;

    @NotNull
    private final c b;
    private final int c;

    public a(@NotNull String r2, @NotNull c r3, int r4) {
        Intrinsics.g(r2, "uid");
        Intrinsics.g(r3, "info");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L5;
    L17:
        return true;
    L5:
        if ((r5 instanceof a) == false) goto L16;
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == false) goto L16;
        if (Intrinsics.c(this.b, r6.b) == false) goto L16;
        if (this.c != r6.c) goto L13;
        boolean r7 = true;
    L14:
        if (r7 == false) goto L16;
    L13:
        r7 = false;
    L16:
        return false;
    }

    public int hashCode() {
        String r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        c r4 = this.b;
        if (r4 == null) goto L10;
        r1 = r4.hashCode();
    L10:
        return ((r3 + r1) * 31) + this.c;
    L5:
        r2 = 0;
        goto L6
    }

    @NotNull
    public String toString() {
        return "ATHLiveMixVideoInfo(uid=" + this.a + ", info=" + this.b + ", frameContentTYpe=" + this.c + ")";
    }
}
