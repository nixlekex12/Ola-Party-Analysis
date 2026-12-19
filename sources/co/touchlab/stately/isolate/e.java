package co.touchlab.stately.isolate;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class e<T> {

    @NotNull
    private final f a;

    @NotNull
    private final T b;

    @NotNull
    private AtomicBoolean c;

    @NotNull
    private final co.touchlab.stately.concurrency.a d;

    public e(@NotNull T r2, @NotNull f r3) {
        Intrinsics.checkNotNullParameter(r2, "t");
        Intrinsics.checkNotNullParameter(r3, "stateRunner");
        this.a = r3;
        this.b = r2;
        this.c = new AtomicBoolean(false);
        this.d = new co.touchlab.stately.concurrency.a();
    }

    public final void a() {
        this.c.set(true);
    }

    @NotNull
    public final T b() {
        return this.b;
    }

    public final boolean c() {
        return this.d.a();
    }

    @NotNull
    public final f d() {
        return this.a;
    }
}
