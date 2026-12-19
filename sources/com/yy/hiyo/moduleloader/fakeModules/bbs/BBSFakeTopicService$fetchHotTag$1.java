package com.yy.hiyo.moduleloader.fakeModules.bbs;

import com.yy.hiyo.bbs.base.bean.TagBean;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes8.dex */
final class BBSFakeTopicService$fetchHotTag$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<List<TagBean>, Unit> $callback;

    /* JADX WARN: Multi-variable type inference failed */
    BBSFakeTopicService$fetchHotTag$1(Function1<? super List<TagBean>, Unit> r1) {
        this.$callback = r1;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$callback.invoke(r.m());
    }
}
