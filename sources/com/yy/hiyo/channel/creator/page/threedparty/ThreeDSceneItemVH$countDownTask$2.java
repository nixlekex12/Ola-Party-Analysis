package com.yy.hiyo.channel.creator.page.threedparty;

import com.yy.base.taskexecutor.u;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
final class ThreeDSceneItemVH$countDownTask$2 extends Lambda implements Function0<com.yy.base.taskexecutor.i> {
    final /* synthetic */ ThreeDSceneItemVH this$0;

    ThreeDSceneItemVH$countDownTask$2(ThreeDSceneItemVH r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(ThreeDSceneItemVH r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(ThreeDSceneItemVH r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ThreeDSceneItemVH.z(r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final com.yy.base.taskexecutor.i invoke() {
        final ThreeDSceneItemVH r0 = this.this$0;
        com.yy.base.taskexecutor.i r1 = u.j(new o(r0), 1000, true);
        r1.c(ThreeDSceneItemVH.y(this.this$0).b());
        return r1;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.base.taskexecutor.i invoke() {
        return invoke();
    }
}
