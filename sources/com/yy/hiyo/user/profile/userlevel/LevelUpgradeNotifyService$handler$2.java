package com.yy.hiyo.user.profile.userlevel;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class LevelUpgradeNotifyService$handler$2 extends Lambda implements Function0<Handler> {
    final /* synthetic */ LevelUpgradeNotifyService this$0;

    LevelUpgradeNotifyService$handler$2(LevelUpgradeNotifyService r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ boolean a(LevelUpgradeNotifyService r0, Message r1) {
        return invoke$lambda$0(r0, r1);
    }

    private static final boolean invoke$lambda$0(LevelUpgradeNotifyService r1, Message r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        LevelUpgradeNotifyService.e(r1);
        return true;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final Handler invoke() {
        Looper r1 = Looper.getMainLooper();
        final LevelUpgradeNotifyService r2 = this.this$0;
        return new Handler(r1, new b(r2));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Handler invoke() {
        return invoke();
    }
}
