package com.yy.hiyo.proto;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Add missing generic type declarations: [RES] */
/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(c = "com.yy.hiyo.proto.RealRpcCall$executeSync$1", f = "RpcService.Internal.kt", l = {56}, m = "invokeSuspend")
final class RealRpcCall$executeSync$1<RES> extends SuspendLambda implements Function2<kotlinx.coroutines.g0, kotlin.coroutines.c<? super i0<? extends RES>>, Object> {
    int label;
    final /* synthetic */ RealRpcCall<REQ, RES> this$0;

    RealRpcCall$executeSync$1(RealRpcCall<REQ, RES> r1, kotlin.coroutines.c<? super RealRpcCall$executeSync$1> r2) {
        this.this$0 = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r2, @NotNull kotlin.coroutines.c<?> r3) {
        return new RealRpcCall$executeSync$1(this.this$0, r3);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.g0 r1, Object r2) {
        return invoke(r1, (kotlin.coroutines.c) r2);
    }

    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.g0 r1, @Nullable kotlin.coroutines.c<? super i0<? extends RES>> r2) {
        return ((RealRpcCall$executeSync$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.c to com.yy.hiyo.proto.RealRpcCall$executeSync$1<RES> for r3v1 'this'  kotlin.coroutines.c
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r4) {
        java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = r3.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L6;
        kotlin.n.b(r4);
    L11:
        return r4;
    L6:
        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw r4;
    L8:
        kotlin.n.b(r4);
        com.yy.hiyo.proto.RealRpcCall<REQ, RES> r4 = r3.this$0;
        r3.label = 1;
        kotlin.coroutines.c r3 = (kotlin.coroutines.c<? super com.yy.hiyo.proto.i0<? extends RES>>) r3;
        r4 = r4.c(r3);
        if (r4 != r0) goto L11;
        return r0;
    }
}
