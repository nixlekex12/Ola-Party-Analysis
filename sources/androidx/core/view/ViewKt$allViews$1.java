package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
@DebugMetadata(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", l = {414, 416}, m = "invokeSuspend")
final class ViewKt$allViews$1 extends RestrictedSuspendLambda implements Function2<kotlin.sequences.j<? super View>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ View $this_allViews;
    private /* synthetic */ Object L$0;
    int label;

    ViewKt$allViews$1(View r1, kotlin.coroutines.c<? super ViewKt$allViews$1> r2) {
        this.$this_allViews = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        ViewKt$allViews$1 r0 = new ViewKt$allViews$1(this.$this_allViews, r4);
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
        return ((ViewKt$allViews$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r5) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L9;
        if (r1 != 2) goto L8;
        kotlin.n.b(r5);
    L19:
        return Unit.a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        kotlin.sequences.j r2 = (kotlin.sequences.j) this.L$0;
        kotlin.n.b(r5);
    L13:
        View r6 = this.$this_allViews;
        if ((r6 instanceof ViewGroup) == false) goto L19;
        Sequence<View> r7 = ViewGroupKt.a((ViewGroup) r6);
        this.L$0 = null;
        this.label = 2;
        if (r2.e(r7, this) != r0) goto L19;
        return r0;
    L10:
        kotlin.n.b(r5);
        r2 = (kotlin.sequences.j) this.L$0;
        View r8 = this.$this_allViews;
        this.L$0 = r2;
        this.label = 1;
        if (r2.b(r8, this) != r0) goto L13;
        return r0;
    }
}
