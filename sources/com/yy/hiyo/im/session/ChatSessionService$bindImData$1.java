package com.yy.hiyo.im.session;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes8.dex */
final class ChatSessionService$bindImData$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ChatSessionService this$0;

    ChatSessionService$bindImData$1(ChatSessionService r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(ChatSessionService r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(ChatSessionService r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ChatSessionService.b(r1);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        if (com.yy.appbase.kvomodule.e.o() == false) goto L5;
        ChatSessionService.b(this.this$0);
        return;
    L5:
        final ChatSessionService r0 = this.this$0;
        com.yy.appbase.kvomodule.e.a(new e(r0));
    }
}
