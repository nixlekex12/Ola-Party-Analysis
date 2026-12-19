package com.yy.hiyo.gamelist.home.adapter.item.follower;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.v;
import com.yy.hiyo.gamelist.home.adapter.decoration.LinearModuleDecoration;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class FollowerOnlineModuleParser$mModuleData$2 extends Lambda implements Function0<FollowerOnlineModuleData> {
    final /* synthetic */ FollowerOnlineModuleParser this$0;

    FollowerOnlineModuleParser$mModuleData$2(FollowerOnlineModuleParser r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(FollowerOnlineModuleParser r0, com.yy.framework.service.d r1) {
        invoke$lambda$1$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$1$lambda$0(FollowerOnlineModuleParser r1, com.yy.framework.service.d r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        v.r().e(com.yy.hiyo.channel.module.recommend.base.b.e, FollowerOnlineModuleParser.e(r1));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final FollowerOnlineModuleData invoke() {
        FollowerOnlineModuleData r0 = new FollowerOnlineModuleData();
        final FollowerOnlineModuleParser r1 = this.this$0;
        r0.row = 1;
        r0.hasMore = true;
        r0.orientation = 0;
        r0.itemDecoration = new LinearModuleDecoration(r0);
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L5;
        r2.d(com.yy.framework.service.d.class, new c(r1));
    L5:
        return r0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ FollowerOnlineModuleData invoke() {
        return invoke();
    }
}
