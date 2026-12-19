package com.yy.hiyo.linkmic.business.options;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class LinkMicOptionsViewModel$isAnchor$2 extends Lambda implements Function0<LiveData<Boolean>> {
    final /* synthetic */ LinkMicOptionsViewModel this$0;

    LinkMicOptionsViewModel$isAnchor$2(LinkMicOptionsViewModel r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ Boolean a(com.yy.hiyo.linkmic.data.entity.e r0) {
        return invoke$lambda$0(r0);
    }

    private static final Boolean invoke$lambda$0(com.yy.hiyo.linkmic.data.entity.e r5) {
        boolean r0 = false;
        if (r5 == null) goto L11;
        Long r6 = r5.c();
        long r1 = com.yy.appbase.account.b.n();
        if (r6 == null) goto L11;
        if (r6.longValue() != r1) goto L11;
        r0 = true;
    L11:
        return Boolean.valueOf(r0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final LiveData<Boolean> invoke() {
        return c0.a(this.this$0.getMvpContext().h().c(), new p());
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ LiveData<Boolean> invoke() {
        return invoke();
    }
}
