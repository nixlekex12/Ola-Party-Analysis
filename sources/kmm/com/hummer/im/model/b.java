package kmm.com.hummer.im.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b {
    private final int a;

    @NotNull
    private final String b;
    private final long c;

    @NotNull
    private final String d;
    private final long e;

    public b(int r2, @NotNull String r3, long r4, @NotNull String r6, long r7) {
        Intrinsics.checkNotNullParameter(r3, "region");
        Intrinsics.checkNotNullParameter(r6, "topic");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.e = r7;
    }

    public final long a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public final long d() {
        return this.e;
    }

    @NotNull
    public final String e() {
        return this.d;
    }
}
