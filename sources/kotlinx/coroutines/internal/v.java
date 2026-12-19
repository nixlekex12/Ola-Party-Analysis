package kotlinx.coroutines.internal;

import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t0;
import kotlinx.coroutines.v1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final class v extends v1 implements n0 {

    @Nullable
    private final Throwable c;

    @Nullable
    private final String d;

    public v(@Nullable Throwable r1, @Nullable String r2) {
        this.c = r1;
        this.d = r2;
    }

    private final Void i0() {
        if (this.c == null) goto L11;
        StringBuilder r0 = new StringBuilder();
        r0.append("Module with the Main dispatcher had failed to initialize");
        String r1 = this.d;
        if (r1 == null) goto L8;
        String r2 = ". " + r1;
        if (r2 == null) goto L8;
    L9:
        r0.append(r2);
        throw new IllegalStateException(r0.toString(), this.c);
    L8:
        r2 = "";
        goto L9
    L11:
        u.d();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.n0
    @NotNull
    public t0 O(long r1, @NotNull Runnable r3, @NotNull CoroutineContext r4) {
        i0();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public /* bridge */ /* synthetic */ void b0(CoroutineContext r1, Runnable r2) {
        h0(r1, r2);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public boolean d0(@NotNull CoroutineContext r1) {
        i0();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.v1
    @NotNull
    public v1 f0() {
        return this;
    }

    @NotNull
    public Void h0(@NotNull CoroutineContext r1, @NotNull Runnable r2) {
        i0();
        throw new KotlinNothingValueException();
    }

    @NotNull
    public Void j0(long r1, @NotNull kotlinx.coroutines.l<? super Unit> r3) {
        i0();
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.v1, kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("Dispatchers.Main[missing");
        if (this.c == null) goto L5;
        String r1 = ", cause=" + this.c;
    L6:
        r0.append(r1);
        r0.append(']');
        return r0.toString();
    L5:
        r1 = "";
        goto L6
    }

    @Override // kotlinx.coroutines.n0
    public /* bridge */ /* synthetic */ void v(long r1, kotlinx.coroutines.l r3) {
        j0(r1, r3);
    }
}
