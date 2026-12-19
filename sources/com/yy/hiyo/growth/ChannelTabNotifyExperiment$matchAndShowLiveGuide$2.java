package com.yy.hiyo.growth;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes8.dex */
final class ChannelTabNotifyExperiment$matchAndShowLiveGuide$2 extends Lambda implements Function0<Unit> {
    public static final ChannelTabNotifyExperiment$matchAndShowLiveGuide$2 INSTANCE = null;

    static {
        INSTANCE = new ChannelTabNotifyExperiment$matchAndShowLiveGuide$2();
    }

    ChannelTabNotifyExperiment$matchAndShowLiveGuide$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        com.yy.appbase.account.a.a().putLong("GROWTH_PARTY_LIVE_GUIDE_LAST_SHOW_TIME", System.currentTimeMillis());
    }
}
