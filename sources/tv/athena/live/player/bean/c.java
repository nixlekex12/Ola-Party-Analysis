package tv.athena.live.player.bean;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class c {

    @NotNull
    private final String a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final float g;

    public c(@NotNull String r2, int r3, int r4, int r5, int r6, int r7, float r8) {
        Intrinsics.g(r2, "uid");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r3) {
        String r0 = this.a;
        if (r3 == null) goto L20;
        c r4 = (c) r3;
        if (Intrinsics.c(r0, r4.a) == true) goto L7;
    L17:
        return false;
    L7:
        if (this.b != r4.b) goto L17;
        if (this.c != r4.c) goto L17;
        if (this.d != r4.d) goto L17;
        if (this.f != r4.f) goto L17;
        if (this.g != r4.g) goto L17;
        return true;
    L20:
        throw new TypeCastException("null cannot be cast to non-null type tv.athena.live.player.bean.ATHMixLayoutVideoInfo");
    }

    public int hashCode() {
        return ((((this.a.hashCode() + Integer.valueOf(this.b).hashCode()) + Integer.valueOf(this.c).hashCode()) + Integer.valueOf(this.d).hashCode()) + Integer.valueOf(this.f).hashCode()) + Float.valueOf(this.g).hashCode();
    }

    @NotNull
    public String toString() {
        return "ATHMixLayoutVideoInfo(uid=" + this.a + ", layoutX=" + this.b + ", layoutY=" + this.c + ", layoutW=" + this.d + ", layoutH=" + this.e + ", zOrder=" + this.f + ", alpha=" + this.g + ")";
    }
}
