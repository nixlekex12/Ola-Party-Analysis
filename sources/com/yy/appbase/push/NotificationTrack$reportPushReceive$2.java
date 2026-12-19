package com.yy.appbase.push;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class NotificationTrack$reportPushReceive$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ t $pushDataParam;

    NotificationTrack$reportPushReceive$2(Context r1, t r2) {
        this.$context = r1;
        this.$pushDataParam = r2;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        NotificationTrack.y(this.$context, this.$pushDataParam.a());
    }
}
