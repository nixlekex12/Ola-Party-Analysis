package kshark;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class s {

    @NotNull
    private final HeapObject a;

    @NotNull
    private final LinkedHashSet<String> b;

    @NotNull
    private final Set<String> c;

    @NotNull
    private final Set<String> d;

    public s(@NotNull HeapObject r2) {
        Intrinsics.checkNotNullParameter(r2, "heapObject");
        this.a = r2;
        this.b = new LinkedHashSet();
        this.c = new LinkedHashSet();
        this.d = new LinkedHashSet();
    }

    @NotNull
    public final HeapObject a() {
        return this.a;
    }

    @NotNull
    public final LinkedHashSet<String> b() {
        return this.b;
    }

    @NotNull
    public final Set<String> c() {
        return this.c;
    }

    @NotNull
    public final Set<String> d() {
        return this.d;
    }

    public final void e(@NotNull String r3, @NotNull Function2<? super s, ? super HeapObject.HeapInstance, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "expectedClassName");
        Intrinsics.checkNotNullParameter(r4, "block");
        HeapObject r0 = this.a;
        if ((r0 instanceof HeapObject.HeapInstance) == true) goto L5;
        return;
    L5:
        if (((HeapObject.HeapInstance) r0).t(r3) == false) goto L9;
        r4.invoke(this, r0);
        return;
    }

    public final void f(@NotNull kotlin.reflect.c<? extends Object> r2, @NotNull Function2<? super s, ? super HeapObject.HeapInstance, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "expectedClass");
        Intrinsics.checkNotNullParameter(r3, "block");
        String r4 = kotlin.jvm.a.a(r2).getName();
        Intrinsics.checkNotNullExpressionValue(r4, "expectedClass.java.name");
        e(r4, r3);
    }
}
