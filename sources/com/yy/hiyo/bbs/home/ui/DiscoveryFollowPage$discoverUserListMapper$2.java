package com.yy.hiyo.bbs.home.ui;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class DiscoveryFollowPage$discoverUserListMapper$2 extends Lambda implements Function0<com.yy.hiyo.bbs.home.mapper.a> {
    final /* synthetic */ DiscoveryFollowPage this$0;

    DiscoveryFollowPage$discoverUserListMapper$2(DiscoveryFollowPage r1) {
        this.this$0 = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.yy.hiyo.bbs.home.mapper.a invoke() {
        return new com.yy.hiyo.bbs.home.mapper.a(DiscoveryFollowPage.lc(this.this$0));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.hiyo.bbs.home.mapper.a invoke() {
        return invoke();
    }
}
