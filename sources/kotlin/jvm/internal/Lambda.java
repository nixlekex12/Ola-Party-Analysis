package kotlin.jvm.internal;

import java.io.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class Lambda<R> implements t<R>, Serializable {
    private final int arity;

    public Lambda(int r1) {
        this.arity = r1;
    }

    @Override // kotlin.jvm.internal.t
    public int getArity() {
        return this.arity;
    }

    @NotNull
    public String toString() {
        String r0 = z.l(this);
        Intrinsics.checkNotNullExpressionValue(r0, "renderLambdaToString(this)");
        return r0;
    }
}
