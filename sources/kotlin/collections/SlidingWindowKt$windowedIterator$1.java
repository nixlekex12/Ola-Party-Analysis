package kotlin.collections;

import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlin.collections.SlidingWindowKt$windowedIterator$1", f = "SlidingWindow.kt", l = {34, BuildConfig.VERSION_CODE, 49, 55, 58}, m = "invokeSuspend")
final class SlidingWindowKt$windowedIterator$1 extends RestrictedSuspendLambda implements Function2<kotlin.sequences.j<? super List<Object>>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Iterator<Object> $iterator;
    final /* synthetic */ boolean $partialWindows;
    final /* synthetic */ boolean $reuseBuffer;
    final /* synthetic */ int $size;
    final /* synthetic */ int $step;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    SlidingWindowKt$windowedIterator$1(int r1, int r2, Iterator<Object> r3, boolean r4, boolean r5, kotlin.coroutines.c<? super SlidingWindowKt$windowedIterator$1> r6) {
        this.$size = r1;
        this.$step = r2;
        this.$iterator = r3;
        this.$reuseBuffer = r4;
        this.$partialWindows = r5;
        super(2, r6);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r9, @NotNull kotlin.coroutines.c<?> r10) {
        SlidingWindowKt$windowedIterator$1 r7 = new SlidingWindowKt$windowedIterator$1(this.$size, this.$step, this.$iterator, this.$reuseBuffer, this.$partialWindows, r10);
        r7.L$0 = r9;
        return r7;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlin.sequences.j<? super List<Object>> r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull kotlin.sequences.j<? super List<Object>> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((SlidingWindowKt$windowedIterator$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00a5 -> B:29:0x00a8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x011c -> B:58:0x011f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x014a -> B:71:0x014d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r13) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L16;
        if (r1 == 1) goto L15;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L13;
        if (r1 == 4) goto L12;
        if (r1 == 5) goto L14;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        r0 r2 = (r0) this.L$1;
        kotlin.sequences.j r4 = (kotlin.sequences.j) this.L$0;
        kotlin.n.b(r13);
        SlidingWindowKt$windowedIterator$1 r14 = this;
    L71:
        r2.h(r14.$step);
    L63:
        if (r2.size() <= r14.$step) goto L73;
        if (r14.$reuseBuffer == false) goto L67;
        RandomAccess r5 = r2;
    L68:
        r14.L$0 = r4;
        r14.L$1 = r2;
        r14.L$2 = null;
        r14.label = 4;
        if (r4.b(r5, r14) != r0) goto L71;
        return r0;
    L67:
        r5 = new ArrayList(r2);
        goto L68
    L73:
        if ((!r2.isEmpty()) == false) goto L78;
        r14.L$0 = null;
        r14.L$1 = null;
        r14.L$2 = null;
        r14.label = 5;
        if (r4.b(r2, r14) != r0) goto L78;
        return r0;
    L78:
        return Unit.a;
    L13:
        Iterator<Object> r3 = (Iterator) this.L$2;
        r0 r6 = (r0) this.L$1;
        kotlin.sequences.j r8 = (kotlin.sequences.j) this.L$0;
        kotlin.n.b(r13);
        r14 = this;
    L58:
        r6.h(r14.$step);
    L45:
        if (r3.hasNext() == false) goto L60;
        r6.e(r3.next());
        if (r6.g() == false) goto L45;
        int r9 = r6.size();
        int r10 = r14.$size;
        if (r9 >= r10) goto L52;
        r6 = r6.f(r10);
        goto L45
    L52:
        if (r14.$reuseBuffer == false) goto L54;
        RandomAccess r11 = r6;
    L55:
        r14.L$0 = r8;
        r14.L$1 = r6;
        r14.L$2 = r3;
        r14.label = 3;
        if (r8.b(r11, r14) != r0) goto L58;
        return r0;
    L54:
        r11 = new ArrayList(r6);
        goto L55
    L60:
        if (r14.$partialWindows == false) goto L78;
        r2 = r6;
        r4 = r8;
    L14:
        kotlin.n.b(r13);
        goto L78
    L15:
        int r7 = this.I$0;
        Iterator<Object> r12 = (Iterator) this.L$2;
        ArrayList r15 = (ArrayList) this.L$1;
        kotlin.sequences.j r16 = (kotlin.sequences.j) this.L$0;
        kotlin.n.b(r13);
        SlidingWindowKt$windowedIterator$1 r17 = this;
        int r18 = r7;
    L30:
        if (r17.$reuseBuffer == false) goto L32;
        r15.clear();
    L33:
        int r19 = r18;
    L20:
        if (r12.hasNext() == false) goto L35;
        Object r20 = r12.next();
        if (r19 > 0) goto L23;
        r15.add(r20);
        if (r15.size() != r17.$size) goto L20;
        r17.L$0 = r16;
        r17.L$1 = r15;
        r17.L$2 = r12;
        r17.I$0 = r18;
        r17.label = 1;
        if (r16.b(r15, r17) != r0) goto L30;
        return r0;
    L23:
        r19 = r19 - 1;
        goto L20
    L35:
        if ((!r15.isEmpty()) == false) goto L78;
        if (r17.$partialWindows == false) goto L39;
    L40:
        r17.L$0 = null;
        r17.L$1 = null;
        r17.L$2 = null;
        r17.label = 2;
        if (r16.b(r15, r17) != r0) goto L78;
        return r0;
    L39:
        if (r15.size() != r17.$size) goto L78;
    L32:
        r15 = new ArrayList(r17.$size);
        goto L33
    L16:
        kotlin.n.b(r13);
        kotlin.sequences.j r110 = (kotlin.sequences.j) this.L$0;
        int r21 = kotlin.ranges.l.f(this.$size, Segment.SHARE_MINIMUM);
        r18 = this.$step - this.$size;
        if (r18 < 0) goto L43;
        ArrayList r22 = new ArrayList(r21);
        r19 = 0;
        r16 = r110;
        r17 = this;
        r15 = r22;
        r12 = this.$iterator;
        goto L20
    L43:
        r6 = new r0(r21);
        r3 = this.$iterator;
        r8 = r110;
        r14 = this;
        goto L45
    }
}
