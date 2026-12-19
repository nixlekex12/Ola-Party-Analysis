package tv.athena.live.player.vodplayer;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a implements tv.athena.core.sly.c {

    @NotNull
    private final String a;
    private final int b;

    public a(@NotNull String r2, int r3) {
        Intrinsics.g(r2, "host");
        this.a = r2;
        this.b = r3;
    }

    public final int a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L5;
    L15:
        return true;
    L5:
        if ((r5 instanceof a) == false) goto L14;
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == false) goto L14;
        if (this.b != r6.b) goto L11;
        boolean r7 = true;
    L12:
        if (r7 == false) goto L14;
    L11:
        r7 = false;
    L14:
        return false;
    }

    public int hashCode() {
        String r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.hashCode();
    L7:
        return (r1 * 31) + this.b;
    L5:
        r1 = 0;
        goto L7
    }

    @NotNull
    public String toString() {
        return "GslbStatusEvent(host=" + this.a + ", gslbTime=" + this.b + ")";
    }
}
