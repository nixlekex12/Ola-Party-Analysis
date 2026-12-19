package com.duowan.hiyo.virtualscene.dfm;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
final class VirtualDFMChecker$readCppLibPathFromFile$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<String, Unit> $finish;
    final /* synthetic */ String $path;

    /* JADX WARN: Multi-variable type inference failed */
    VirtualDFMChecker$readCppLibPathFromFile$1$1(Function1<? super String, Unit> r1, String r2) {
        this.$finish = r1;
        this.$path = r2;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$finish.invoke(this.$path);
    }
}
