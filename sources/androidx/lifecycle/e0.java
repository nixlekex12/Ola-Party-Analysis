package androidx.lifecycle;

import androidx.lifecycle.d0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class e0<VM extends d0> implements kotlin.j<VM> {

    @NotNull
    private final kotlin.reflect.c<VM> a;

    @NotNull
    private final Function0<h0> b;

    @NotNull
    private final Function0<f0.b> c;

    @Nullable
    private VM d;

    /* JADX WARN: Multi-variable type inference failed */
    public e0(@NotNull kotlin.reflect.c<VM> r2, @NotNull Function0<? extends h0> r3, @NotNull Function0<? extends f0.b> r4) {
        Intrinsics.checkNotNullParameter(r2, "viewModelClass");
        Intrinsics.checkNotNullParameter(r3, "storeProducer");
        Intrinsics.checkNotNullParameter(r4, "factoryProducer");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public VM a() {
        VM r0 = this.d;
        if (r0 != null) goto L6;
        f0.b r1 = this.c.invoke();
        VM r2 = (VM) new f0(this.b.invoke(), r1).a(kotlin.jvm.a.a(this.a));
        this.d = r2;
        return r2;
    L6:
        return r0;
    }

    @Override // kotlin.j
    public /* bridge */ /* synthetic */ Object getValue() {
        return a();
    }

    @Override // kotlin.j
    public boolean isInitialized() {
        if (this.d == null) goto L5;
        return true;
    L5:
        return false;
    }
}
