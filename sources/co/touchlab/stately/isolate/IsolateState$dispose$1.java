package co.touchlab.stately.isolate;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata
final class IsolateState$dispose$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ IsolateState<Object> this$0;

    IsolateState$dispose$1(IsolateState<Object> r1) {
        this.this$0 = r1;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        IsolateState.d(this.this$0).a();
    }
}
