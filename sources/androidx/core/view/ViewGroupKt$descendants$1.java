package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
@DebugMetadata(c = "androidx.core.view.ViewGroupKt$descendants$1", f = "ViewGroup.kt", l = {119, 121}, m = "invokeSuspend")
final class ViewGroupKt$descendants$1 extends RestrictedSuspendLambda implements Function2<kotlin.sequences.j<? super View>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ ViewGroup $this_descendants;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    ViewGroupKt$descendants$1(ViewGroup r1, kotlin.coroutines.c<? super ViewGroupKt$descendants$1> r2) {
        this.$this_descendants = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        ViewGroupKt$descendants$1 r0 = new ViewGroupKt$descendants$1(this.$this_descendants, r4);
        r0.L$0 = r3;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlin.sequences.j<? super View> r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull kotlin.sequences.j<? super View> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((ViewGroupKt$descendants$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x008e -> B:22:0x0090). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0097 -> B:24:0x009b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r12) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L9;
        if (r1 != 2) goto L8;
        int r2 = this.I$1;
        int r4 = this.I$0;
        ViewGroup r5 = (ViewGroup) this.L$1;
        kotlin.sequences.j r6 = (kotlin.sequences.j) this.L$0;
        kotlin.n.b(r12);
        ViewGroupKt$descendants$1 r13 = this;
    L22:
        kotlin.sequences.j r9 = r6;
        ViewGroupKt$descendants$1 r7 = r13;
        kotlin.sequences.j r14 = r9;
        ViewGroup r10 = r5;
        int r8 = r2;
        ViewGroup r3 = r10;
    L24:
        r4 = r4 + 1;
    L11:
        if (r4 >= r8) goto L26;
        View r11 = r3.getChildAt(r4);
        Intrinsics.checkNotNullExpressionValue(r11, "getChildAt(index)");
        r7.L$0 = r14;
        r7.L$1 = r3;
        r7.L$2 = r11;
        r7.I$0 = r4;
        r7.I$1 = r8;
        r7.label = 1;
        if (r14.b(r11, r7) != r0) goto L15;
        return r0;
    L15:
        kotlin.sequences.j r15 = r14;
        r13 = r7;
        ViewGroup r16 = r3;
        r2 = r8;
        View r17 = r11;
    L17:
        if ((r17 instanceof ViewGroup) == false) goto L23;
        Sequence<View> r18 = ViewGroupKt.a((ViewGroup) r17);
        r13.L$0 = r15;
        r13.L$1 = r16;
        r13.L$2 = null;
        r13.I$0 = r4;
        r13.I$1 = r2;
        r13.label = 2;
        if (r15.e(r18, r13) != r0) goto L21;
        return r0;
    L21:
        r5 = r16;
        r6 = r15;
        goto L22
    L23:
        r8 = r2;
        r3 = r16;
        r7 = r13;
        r14 = r15;
        goto L24
    L26:
        return Unit.a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        r2 = this.I$1;
        r4 = this.I$0;
        r17 = (View) this.L$2;
        r16 = (ViewGroup) this.L$1;
        r15 = (kotlin.sequences.j) this.L$0;
        kotlin.n.b(r12);
        r13 = this;
        goto L17
    L10:
        kotlin.n.b(r12);
        r14 = (kotlin.sequences.j) this.L$0;
        r3 = this.$this_descendants;
        r4 = 0;
        r8 = r3.getChildCount();
        r7 = this;
        goto L11
    }
}
