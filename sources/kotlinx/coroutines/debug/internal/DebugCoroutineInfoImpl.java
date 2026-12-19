package kotlinx.coroutines.debug.internal;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlin.sequences.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class DebugCoroutineInfoImpl {

    @Nullable
    private volatile WeakReference<kotlin.coroutines.jvm.internal.c> _lastObservedFrame;

    @NotNull
    private volatile String _state;

    @JvmField
    public final long a;

    @NotNull
    private final WeakReference<CoroutineContext> b;

    @JvmField
    @Nullable
    public volatile Thread lastObservedThread;

    public static final /* synthetic */ Object a(DebugCoroutineInfoImpl r0, j r1, kotlin.coroutines.jvm.internal.c r2, kotlin.coroutines.c r3) {
        return r0.i(r1, r2, r3);
    }

    private final List<StackTraceElement> b() {
        return r.m();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004a -> B:25:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005b -> B:24:0x005e). Please report as a decompilation issue!!! */
    private final Object i(j<? super StackTraceElement> r6, kotlin.coroutines.jvm.internal.c r7, kotlin.coroutines.c<? super Unit> r8) {
        if ((r8 instanceof DebugCoroutineInfoImpl$yieldFrames$1) == false) goto L7;
        DebugCoroutineInfoImpl$yieldFrames$1 r0 = (DebugCoroutineInfoImpl$yieldFrames$1) r8;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        kotlin.coroutines.jvm.internal.c r10 = (kotlin.coroutines.jvm.internal.c) r0.L$2;
        j<? super StackTraceElement> r11 = (j) r0.L$1;
        DebugCoroutineInfoImpl r4 = (DebugCoroutineInfoImpl) r0.L$0;
        n.b(r9);
    L24:
        j<? super StackTraceElement> r5 = r11;
        r7 = r10;
        r6 = r5;
    L25:
        r7 = r7.getCallerFrame();
        if (r7 == null) goto L29;
    L15:
        if (r7 == null) goto L17;
        StackTraceElement r12 = r7.getStackTraceElement();
        if (r12 == null) goto L25;
        r0.L$0 = r4;
        r0.L$1 = r6;
        r0.L$2 = r7;
        r0.label = 1;
        if (r6.b(r12, r0) != r2) goto L23;
        return r2;
    L23:
        kotlin.coroutines.jvm.internal.c r13 = r7;
        r11 = r6;
        r10 = r13;
        goto L24
    L17:
        return Unit.a;
    L29:
        return Unit.a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        n.b(r9);
        r4 = this;
    L7:
        r0 = new DebugCoroutineInfoImpl$yieldFrames$1(this, r8);
        goto L8
    }

    @Nullable
    public final CoroutineContext c() {
        return this.b.get();
    }

    @Nullable
    public final f d() {
        return null;
    }

    @NotNull
    public final List<StackTraceElement> e() {
        return b();
    }

    @Nullable
    public final kotlin.coroutines.jvm.internal.c f() {
        WeakReference<kotlin.coroutines.jvm.internal.c> r0 = this._lastObservedFrame;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    @NotNull
    public final String g() {
        return this._state;
    }

    @NotNull
    public final List<StackTraceElement> h() {
        kotlin.coroutines.jvm.internal.c r0 = f();
        if (r0 == null) goto L5;
        ArrayList r1 = new ArrayList();
    L7:
        if (r0 == null) goto L12;
        StackTraceElement r2 = r0.getStackTraceElement();
        if (r2 == null) goto L11;
        r1.add(r2);
    L11:
        r0 = r0.getCallerFrame();
        goto L7
    L12:
        return r1;
    L5:
        return r.m();
    }

    @NotNull
    public String toString() {
        return "DebugCoroutineInfo(state=" + g() + ",context=" + c() + ')';
    }
}
