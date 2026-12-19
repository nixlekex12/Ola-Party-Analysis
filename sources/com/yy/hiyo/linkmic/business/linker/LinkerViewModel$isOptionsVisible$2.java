package com.yy.hiyo.linkmic.business.linker;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import net.ihago.channel.srv.mgr.JoinMicStatus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class LinkerViewModel$isOptionsVisible$2 extends Lambda implements Function0<LiveData<Boolean>> {
    final /* synthetic */ LinkerViewModel this$0;

    LinkerViewModel$isOptionsVisible$2(LinkerViewModel r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ Boolean a(com.yy.hiyo.linkmic.data.entity.e r0) {
        return invoke$lambda$0(r0);
    }

    private static final Boolean invoke$lambda$0(com.yy.hiyo.linkmic.data.entity.e r5) {
        if (r5.h() != JoinMicStatus.JOIN_MIC_GOING.getValue()) goto L15;
        Long r0 = r5.c();
        long r1 = com.yy.appbase.account.b.n();
        if (r0 != null) goto L8;
    L9:
        Long r6 = r5.f();
        long r2 = com.yy.appbase.account.b.n();
        if (r6 == null) goto L15;
        if (r6.longValue() != r2) goto L15;
    L14:
        boolean r7 = true;
    L17:
        return Boolean.valueOf(r7);
    L8:
        if (r0.longValue() == r1) goto L14;
    L15:
        r7 = false;
        goto L17
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final LiveData<Boolean> invoke() {
        return c0.a(this.this$0.getMvpContext().h().c(), new u());
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ LiveData<Boolean> invoke() {
        return invoke();
    }
}
