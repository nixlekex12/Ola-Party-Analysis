package com.yy.hiyo.channel.plugins.party3d.level;

import com.yy.base.taskexecutor.i;
import com.yy.base.taskexecutor.u;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
final class RoomLevelUpgradeDialog$countDownTask$2 extends Lambda implements Function0<i> {
    final /* synthetic */ RoomLevelUpgradeDialog this$0;

    RoomLevelUpgradeDialog$countDownTask$2(RoomLevelUpgradeDialog r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(RoomLevelUpgradeDialog r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(RoomLevelUpgradeDialog r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        RoomLevelUpgradeDialog.e(r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final i invoke() {
        final RoomLevelUpgradeDialog r0 = this.this$0;
        return u.j(new g(r0), 1000, true);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ i invoke() {
        return invoke();
    }
}
