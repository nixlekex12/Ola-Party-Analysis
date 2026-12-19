package com.yy.im.module.room.refactor.game;

import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class IMGameVM$mIMGameInvitePresenter$2 extends Lambda implements Function0<com.yy.im.module.room.h> {
    final /* synthetic */ IMGameVM this$0;

    IMGameVM$mIMGameInvitePresenter$2(IMGameVM r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(IMGameVM r0, GameInfo r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(IMGameVM r7, GameInfo r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        if (r8 == null) goto L6;
        r8.setImGameInviteSource(3);
        IMGameVM.gg(r7, r8, null, null, 4, null);
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.yy.im.module.room.h invoke() {
        final IMGameVM r1 = this.this$0;
        return new com.yy.im.module.room.h(new h(r1));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.im.module.room.h invoke() {
        return invoke();
    }
}
