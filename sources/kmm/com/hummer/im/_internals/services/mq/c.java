package kmm.com.hummer.im._internals.services.mq;

import java.util.List;
import kmm.com.hummer.im._internals.proto.ImProto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c {
    private final int a;

    @NotNull
    private final String b;
    private final long c;

    @NotNull
    private final String d;

    @NotNull
    private final List<ImProto.c> e;
    private final boolean f;

    @Nullable
    private final Long g;

    public c(int r2, @NotNull String r3, long r4, @NotNull String r6, @NotNull List<ImProto.c> r7, boolean r8, @Nullable Long r9) {
        Intrinsics.checkNotNullParameter(r3, "region");
        Intrinsics.checkNotNullParameter(r6, "topic");
        Intrinsics.checkNotNullParameter(r7, "messages");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
    }

    public final long a() {
        return this.c;
    }

    public final boolean b() {
        return this.f;
    }

    @Nullable
    public final Long c() {
        return this.g;
    }

    @NotNull
    public final List<ImProto.c> d() {
        return this.e;
    }

    public final int e() {
        return this.a;
    }

    @NotNull
    public final String f() {
        return this.b;
    }

    @NotNull
    public final String g() {
        return this.d;
    }
}
