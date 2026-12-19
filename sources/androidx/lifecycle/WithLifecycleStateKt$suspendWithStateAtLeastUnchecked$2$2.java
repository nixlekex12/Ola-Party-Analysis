package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ CoroutineDispatcher $lifecycleDispatcher;
    final /* synthetic */ WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 $observer;
    final /* synthetic */ Lifecycle $this_suspendWithStateAtLeastUnchecked;

    @Metadata
    static final class a implements Runnable {
        final /* synthetic */ Lifecycle a;
        final /* synthetic */ WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 b;

        a(Lifecycle r1, WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.c(this.b);
        }
    }

    WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2(CoroutineDispatcher r1, Lifecycle r2, WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 r3) {
        this.$lifecycleDispatcher = r1;
        this.$this_suspendWithStateAtLeastUnchecked = r2;
        this.$observer = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable Throwable r5) {
        CoroutineDispatcher r6 = this.$lifecycleDispatcher;
        EmptyCoroutineContext r0 = EmptyCoroutineContext.INSTANCE;
        if (r6.d0(r0) == false) goto L5;
        this.$lifecycleDispatcher.b0(r0, new a(this.$this_suspendWithStateAtLeastUnchecked, this.$observer));
        return;
    L5:
        this.$this_suspendWithStateAtLeastUnchecked.c(this.$observer);
    }
}
