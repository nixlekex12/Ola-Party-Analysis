package com.yy.hiyo.app.deeplink;

import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class GoogleDeeplinkFetcher$fetchDeeplink$1$1$onResponse$1 extends Lambda implements Function1<GoogleDeeplinkFetcher.Result, Unit> {
    final /* synthetic */ kotlin.jvm.functions.n<String, Uri, String, Unit> $callback;
    final /* synthetic */ String $dpId;
    final /* synthetic */ long $time;
    final /* synthetic */ GoogleDeeplinkFetcher this$0;

    /* JADX WARN: Multi-variable type inference failed */
    GoogleDeeplinkFetcher$fetchDeeplink$1$1$onResponse$1(GoogleDeeplinkFetcher r1, String r2, long r3, kotlin.jvm.functions.n<? super String, ? super Uri, ? super String, Unit> r5) {
        this.this$0 = r1;
        this.$dpId = r2;
        this.$time = r3;
        this.$callback = r5;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(GoogleDeeplinkFetcher.Result r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable GoogleDeeplinkFetcher.Result r6) {
        GoogleDeeplinkFetcher r0 = this.this$0;
        String r2 = this.$dpId;
        String r3 = null;
        if (r6 == null) goto L5;
        String r4 = r6.getDeeplink();
    L6:
        if (r6 == null) goto L8;
        r3 = r6.getType();
    L8:
        GoogleDeeplinkFetcher.f(r0, new GoogleDeeplinkFetcher.Result(r2, r4, r3), this.$time, this.$callback);
        return;
    L5:
        r4 = null;
        goto L6
    }
}
