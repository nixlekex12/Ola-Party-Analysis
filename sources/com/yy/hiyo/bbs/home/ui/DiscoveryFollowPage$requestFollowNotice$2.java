package com.yy.hiyo.bbs.home.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class DiscoveryFollowPage$requestFollowNotice$2 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $action;
    final /* synthetic */ DiscoveryFollowPage this$0;

    /* JADX WARN: Multi-variable type inference failed */
    DiscoveryFollowPage$requestFollowNotice$2(DiscoveryFollowPage r1, Function1<? super Boolean, Unit> r2) {
        this.this$0 = r1;
        this.$action = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(final boolean r4) {
        final DiscoveryFollowPage r0 = this.this$0;
        final Function1<Boolean, Unit> r2 = this.$action;
        com.yy.weight.extensions.k.w(r0, new AnonymousClass1(r4, r0, r2));
    }
}
