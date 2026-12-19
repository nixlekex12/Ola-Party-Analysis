package com.yy.hiyo.channel.module.recommend.v5;

import com.yy.base.taskexecutor.u;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class PartyPageDelegate$partyPage$2 extends Lambda implements Function0<PartyPage> {
    final /* synthetic */ PartyPageDelegate this$0;

    PartyPageDelegate$partyPage$2(PartyPageDelegate r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(long r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(long r2) {
        com.yy.yylite.commonbase.hiido.i.I("channel/initPartyPage", r2, "0");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final PartyPage invoke() {
        long r0 = System.currentTimeMillis();
        Object r2 = PartyPageDelegate.d(this.this$0).yr().get("tab_type");
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlin.Int");
        int r3 = ((Integer) r2).intValue();
        PartyPage r4 = new PartyPage(PartyPageDelegate.d(this.this$0).getContext(), PartyPageDelegate.d(this.this$0), r3);
        final long r5 = System.currentTimeMillis() - r0;
        u.X(new g(r5), 3000);
        return r4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ PartyPage invoke() {
        return invoke();
    }
}
