package com.yy.im.module.room.utils;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class NoSocialGuideHandler$findFocusGameInfoList$1$onResponse$1 extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ String $gameId;
    final /* synthetic */ long $opposite;
    final /* synthetic */ NoSocialGuideHandler this$0;

    NoSocialGuideHandler$findFocusGameInfoList$1$onResponse$1(NoSocialGuideHandler r1, String r2, long r3) {
        this.this$0 = r1;
        this.$gameId = r2;
        this.$opposite = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "recommend");
        NoSocialGuideHandler.b r0 = NoSocialGuideHandler.f(this.this$0);
        if (r0 == null) goto L6;
        r0.b(this.$gameId, this.$opposite, r5);
        return;
    }
}
