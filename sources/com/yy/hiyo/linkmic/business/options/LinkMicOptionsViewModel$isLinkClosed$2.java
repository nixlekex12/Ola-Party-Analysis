package com.yy.hiyo.linkmic.business.options;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import net.ihago.channel.srv.mgr.JoinMicStatus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class LinkMicOptionsViewModel$isLinkClosed$2 extends Lambda implements Function0<LiveData<Boolean>> {
    final /* synthetic */ LinkMicOptionsViewModel this$0;

    LinkMicOptionsViewModel$isLinkClosed$2(LinkMicOptionsViewModel r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ Boolean a(com.yy.hiyo.linkmic.data.entity.e r0) {
        return invoke$lambda$0(r0);
    }

    private static final Boolean invoke$lambda$0(com.yy.hiyo.linkmic.data.entity.e r3) {
        boolean r1 = false;
        if (r3 == null) goto L8;
        if (r3.h() != JoinMicStatus.JOIN_MIC_GOING.getValue()) goto L8;
        r1 = true;
    L8:
        return Boolean.valueOf(!r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final LiveData<Boolean> invoke() {
        return c0.a(this.this$0.getMvpContext().h().c(), new q());
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ LiveData<Boolean> invoke() {
        return invoke();
    }
}
