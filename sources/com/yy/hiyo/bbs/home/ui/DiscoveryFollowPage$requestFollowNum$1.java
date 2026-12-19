package com.yy.hiyo.bbs.home.ui;

import com.yy.hiyo.relation.base.RelationNumInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class DiscoveryFollowPage$requestFollowNum$1 extends Lambda implements Function1<com.yy.hiyo.relation.base.a, Unit> {
    final /* synthetic */ DiscoveryFollowPage this$0;

    DiscoveryFollowPage$requestFollowNum$1(DiscoveryFollowPage r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(com.yy.hiyo.relation.base.a r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull com.yy.hiyo.relation.base.a r6) {
        Intrinsics.checkNotNullParameter(r6, "$this$observeService");
        long r0 = com.yy.appbase.account.b.n();
        final DiscoveryFollowPage r3 = this.this$0;
        Function1<RelationNumInfo, Unit> r2 = new AnonymousClass1(r3);
        final DiscoveryFollowPage r4 = this.this$0;
        r6.lC(r0, r2, new AnonymousClass2(r4));
        RelationNumInfo r7 = r6.Eq(com.yy.appbase.account.b.n());
        DiscoveryFollowPage.gc(this.this$0).d(r7);
    }
}
