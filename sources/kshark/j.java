package kshark;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class j {

    @NotNull
    private final i a;

    @NotNull
    private final c0 b;

    public j(@NotNull i r2, @NotNull c0 r3) {
        Intrinsics.checkNotNullParameter(r2, "graph");
        Intrinsics.checkNotNullParameter(r3, "holder");
        this.a = r2;
        this.b = r3;
    }

    @Nullable
    public final Boolean a() {
        c0 r0 = this.b;
        if ((r0 instanceof c0.a) == true) goto L7;
        return null;
    L7:
        return Boolean.valueOf(((c0.a) r0).a());
    }

    @Nullable
    public final Integer b() {
        c0 r0 = this.b;
        if ((r0 instanceof c0.g) == true) goto L7;
        return null;
    L7:
        return Integer.valueOf(((c0.g) r0).a());
    }

    @Nullable
    public final Long c() {
        c0 r0 = this.b;
        if ((r0 instanceof c0.h) == true) goto L7;
        return null;
    L7:
        return Long.valueOf(((c0.h) r0).a());
    }

    @Nullable
    public final Long d() {
        c0 r0 = this.b;
        if ((r0 instanceof c0.i) == true) goto L5;
    L7:
        return null;
    L5:
        if (((c0.i) r0).b() == true) goto L7;
        return Long.valueOf(((c0.i) this.b).a());
    }

    @Nullable
    public final HeapObject e() {
        c0 r0 = this.b;
        if ((r0 instanceof c0.i) == true) goto L5;
        return null;
    L5:
        if (((c0.i) r0).b() == false) goto L7;
        return null;
    L7:
        return this.a.j(((c0.i) this.b).a());
    }

    @NotNull
    public final c0 f() {
        return this.b;
    }

    public final boolean g() {
        c0 r0 = this.b;
        if ((r0 instanceof c0.i) == true) goto L5;
    L7:
        return false;
    L5:
        if (((c0.i) r0).b() == true) goto L7;
        return true;
    }

    public final boolean h() {
        c0 r0 = this.b;
        if ((r0 instanceof c0.i) == true) goto L5;
    L7:
        return false;
    L5:
        if (((c0.i) r0).b() == false) goto L7;
        return true;
    }

    @Nullable
    public final String i() {
        c0 r0 = this.b;
        if ((r0 instanceof c0.i) == true) goto L5;
        return null;
    L5:
        if (((c0.i) r0).b() == true) goto L13;
        HeapObject r1 = this.a.h(((c0.i) this.b).a());
        if (r1 == null) goto L14;
        HeapObject.HeapInstance r2 = r1.c();
        if (r2 != null) goto L11;
        return null;
    L11:
        return r2.w();
    L14:
        return null;
    L13:
        return null;
    }
}
