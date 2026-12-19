package com.hiyo.grace.dns;

import com.hago.kmmbase.LocalStorage;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
final class RedirectHostResolver$clear$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ RedirectHostResolver this$0;

    RedirectHostResolver$clear$1(RedirectHostResolver r1) {
        this.this$0 = r1;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Iterator r0 = RedirectHostResolver.c(this.this$0).entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Map.Entry r1 = (Map.Entry) r0.next();
        String r2 = (String) r1.getKey();
        RedirectHostResolver.b r3 = (RedirectHostResolver.b) r1.getValue();
        LocalStorage r4 = com.hiyo.grace.bridge.d.e();
        if (r4 == null) goto L4;
        r4.d("dns_redirect_" + r2);
        goto L4
    L8:
        RedirectHostResolver.c(this.this$0).clear();
        this.this$0.a().d("RedirectHostResolver", "clear all cache");
    }
}
