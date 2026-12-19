package kotlin.coroutines.jvm.internal;

import kotlin.SinceKotlin;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@SourceDebugExtension
public abstract class ContinuationImpl extends BaseContinuationImpl {

    @Nullable
    private final CoroutineContext _context;

    @Nullable
    private transient kotlin.coroutines.c<Object> intercepted;

    public ContinuationImpl(@Nullable kotlin.coroutines.c<Object> r2) {
        if (r2 == null) goto L4;
        CoroutineContext r0 = r2.getContext();
    L5:
        this(r2, r0);
        return;
    L4:
        r0 = null;
        goto L5
    }

    public ContinuationImpl(@Nullable kotlin.coroutines.c<Object> r1, @Nullable CoroutineContext r2) {
        super(r1);
        this._context = r2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, kotlin.coroutines.c
    @NotNull
    public CoroutineContext getContext() {
        CoroutineContext r0 = this._context;
        Intrinsics.e(r0);
        return r0;
    }

    @NotNull
    public final kotlin.coroutines.c<Object> intercepted() {
        kotlin.coroutines.c<Object> r0 = this.intercepted;
        if (r0 != null) goto L10;
        kotlin.coroutines.d r1 = (kotlin.coroutines.d) getContext().get(kotlin.coroutines.d.b8);
        if (r1 == null) goto L8;
        r0 = r1.B(this);
        if (r0 == null) goto L8;
    L9:
        this.intercepted = r0;
    L8:
        r0 = this;
    L10:
        return r0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    protected void releaseIntercepted() {
        kotlin.coroutines.c<?> r0 = this.intercepted;
        if (r0 == null) goto L6;
        if (r0 == this) goto L6;
        CoroutineContext.Element r1 = getContext().get(kotlin.coroutines.d.b8);
        Intrinsics.e(r1);
        ((kotlin.coroutines.d) r1).c(r0);
    L6:
        this.intercepted = b.a;
    }
}
