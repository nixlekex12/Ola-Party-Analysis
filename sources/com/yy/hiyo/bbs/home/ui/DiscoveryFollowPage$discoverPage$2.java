package com.yy.hiyo.bbs.home.ui;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class DiscoveryFollowPage$discoverPage$2 extends Lambda implements Function0<FollowTabDiscoverPeoplePage> {
    final /* synthetic */ Context $context;

    DiscoveryFollowPage$discoverPage$2(Context r1) {
        this.$context = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final FollowTabDiscoverPeoplePage invoke() {
        return new FollowTabDiscoverPeoplePage(this.$context);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ FollowTabDiscoverPeoplePage invoke() {
        return invoke();
    }
}
