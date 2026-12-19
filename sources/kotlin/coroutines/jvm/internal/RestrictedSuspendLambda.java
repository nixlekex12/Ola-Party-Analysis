package kotlin.coroutines.jvm.internal;

import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
public abstract class RestrictedSuspendLambda extends RestrictedContinuationImpl implements t<Object> {
    private final int arity;

    public RestrictedSuspendLambda(int r2) {
        this(r2, null);
    }

    public RestrictedSuspendLambda(int r1, @Nullable kotlin.coroutines.c<Object> r2) {
        super(r2);
        this.arity = r1;
    }

    @Override // kotlin.jvm.internal.t
    public int getArity() {
        return this.arity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public String toString() {
        if (getCompletion() != null) goto L6;
        String r0 = z.k(this);
        Intrinsics.checkNotNullExpressionValue(r0, "renderLambdaToString(this)");
        return r0;
    L6:
        return super.toString();
    }
}
