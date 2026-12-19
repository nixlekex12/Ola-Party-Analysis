package com.yy.hiyo.channel.plugins.party3d.profile;

import com.yy.base.taskexecutor.u;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
final class Party3DProfileCardManager$checkShowSendDressGuide$1 extends Lambda implements kotlin.jvm.functions.n<Integer, String, com.duowan.hiyo.dress.base.bean.c, Unit> {
    final /* synthetic */ Party3DProfileCardManager this$0;

    Party3DProfileCardManager$checkShowSendDressGuide$1(Party3DProfileCardManager r1) {
        this.this$0 = r1;
        super(3);
    }

    public static /* synthetic */ void a(Party3DProfileCardManager r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(Party3DProfileCardManager r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Party3DProfileCardManager.W0(r1);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Unit invoke(Integer r1, String r2, com.duowan.hiyo.dress.base.bean.c r3) {
        invoke(r1.intValue(), r2, r3);
        return Unit.a;
    }

    public final void invoke(int r3, @Nullable String r4, @NotNull com.duowan.hiyo.dress.base.bean.c r5) {
        Intrinsics.checkNotNullParameter(r5, "res");
        if (r3 == 0) goto L5;
        return;
    L5:
        if (r5.c() == false) goto L9;
        final Party3DProfileCardManager r6 = this.this$0;
        u.X(new l(r6), 1000);
        return;
    }
}
