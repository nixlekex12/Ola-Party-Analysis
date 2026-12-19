package kshark;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class h {

    @NotNull
    private final HeapObject.HeapClass a;

    @NotNull
    private final String b;

    @NotNull
    private final j c;

    public h(@NotNull HeapObject.HeapClass r2, @NotNull String r3, @NotNull j r4) {
        Intrinsics.checkNotNullParameter(r2, "declaringClass");
        Intrinsics.checkNotNullParameter(r3, "name");
        Intrinsics.checkNotNullParameter(r4, "value");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final HeapObject.HeapClass a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    @NotNull
    public final j c() {
        return this.c;
    }

    @Nullable
    public final HeapObject.HeapInstance d() {
        HeapObject r0 = this.c.e();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.c();
    }

    @Nullable
    public final HeapObject.HeapObjectArray e() {
        HeapObject r0 = this.c.e();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.d();
    }

    @Nullable
    public final HeapObject.b f() {
        HeapObject r0 = this.c.e();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.e();
    }
}
