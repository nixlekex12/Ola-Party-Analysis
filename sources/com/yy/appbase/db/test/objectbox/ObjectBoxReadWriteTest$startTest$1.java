package com.yy.appbase.db.test.objectbox;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(c = "com.yy.appbase.db.test.objectbox.ObjectBoxReadWriteTest$startTest$1", f = "ObjectBoxReadWriteTest.kt", l = {45, 51}, m = "invokeSuspend")
@SourceDebugExtension
final class ObjectBoxReadWriteTest$startTest$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ b this$0;

    ObjectBoxReadWriteTest$startTest$1(b r1, kotlin.coroutines.c<? super ObjectBoxReadWriteTest$startTest$1> r2) {
        this.this$0 = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r2, @NotNull kotlin.coroutines.c<?> r3) {
        return new ObjectBoxReadWriteTest$startTest$1(this.this$0, r3);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((ObjectBoxReadWriteTest$startTest$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Type inference failed for: r14v0, types: [T, com.yy.appbase.db.test.objectbox.ReadWriteTest, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00f3 -> B:20:0x00f8). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r19) {
        Object r1 = kotlin.coroutines.intrinsics.a.d();
        int r2 = this.label;
        if (r2 == 0) goto L10;
        if (r2 == 1) goto L9;
        if (r2 != 2) goto L8;
        int r3 = this.I$1;
        int r6 = this.I$0;
        b r7 = (b) this.L$3;
        Ref$ObjectRef r8 = (Ref$ObjectRef) this.L$2;
        List r9 = (List) this.L$1;
        c r10 = (c) this.L$0;
        n.b(r19);
        ObjectBoxReadWriteTest$startTest$1 r11 = this;
        b r12 = r7;
        List r13 = r9;
    L20:
        c r16 = r10;
        int r14 = r3 + 1;
        c r4 = r16;
    L11:
        if (r14 >= r6) goto L21;
        r4.b(b.c(r12), "start one test ......");
        long r15 = System.currentTimeMillis();
        ?? r17 = new ReadWriteTest(b.c(r12), b.a(r12), r4);
        r8.element = r17;
        Intrinsics.e(r17);
        r11.L$0 = r4;
        r11.L$1 = r13;
        r11.L$2 = r8;
        r11.L$3 = r12;
        r11.I$0 = r6;
        r11.I$1 = r14;
        r11.J$0 = r15;
        r11.label = 1;
        if (r17.t(r11) != r1) goto L15;
        return r1;
    L15:
        ObjectBoxReadWriteTest$startTest$1 r5 = r11;
        List r18 = r13;
        c r110 = r4;
        r3 = r14;
        Ref$ObjectRef r111 = r8;
        int r20 = r6;
        long r21 = r15;
    L16:
        long r112 = System.currentTimeMillis() - r21;
        r110.b(b.c(r12), "one test duration: " + r112);
        r110.b(b.c(r12), "end one test ......");
        r110.c();
        r18.add(kotlin.coroutines.jvm.internal.a.c(r112));
        r5.L$0 = r110;
        r5.L$1 = r18;
        r5.L$2 = r111;
        r5.L$3 = r12;
        r5.I$0 = r20;
        r5.I$1 = r3;
        r5.label = 2;
        if (DelayKt.b(1000, r5) != r1) goto L19;
        return r1;
    L19:
        r6 = r20;
        r8 = r111;
        r13 = r18;
        r10 = r110;
        r11 = r5;
        goto L20
    L21:
        r4.b(b.c(r11.this$0), r6 + " times average value: " + r.X(r13));
        r4.c();
        r4.a();
        b.b().set(false);
        return Unit.a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        r21 = this.J$0;
        r3 = this.I$1;
        r20 = this.I$0;
        r12 = (b) this.L$3;
        r111 = (Ref$ObjectRef) this.L$2;
        r18 = (List) this.L$1;
        r110 = (c) this.L$0;
        n.b(r19);
        r5 = this;
        goto L16
    L10:
        n.b(r19);
        r4 = new c();
        r6 = 10;
        r13 = new ArrayList();
        r8 = new Ref$ObjectRef();
        r12 = this.this$0;
        r11 = this;
        r14 = 0;
        goto L11
    }
}
