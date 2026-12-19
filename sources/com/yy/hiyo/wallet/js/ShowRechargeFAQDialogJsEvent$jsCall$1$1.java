package com.yy.hiyo.wallet.js;

import android.content.Context;
import com.yy.base.logger.m;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
final class ShowRechargeFAQDialogJsEvent$jsCall$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ IJsEventCallback $callback;
    final /* synthetic */ ShowRechargeFAQDialogJsEvent.Param $json;
    final /* synthetic */ IWebBusinessHandler $webHandler;
    final /* synthetic */ ShowRechargeFAQDialogJsEvent this$0;

    ShowRechargeFAQDialogJsEvent$jsCall$1$1(IWebBusinessHandler r1, ShowRechargeFAQDialogJsEvent r2, ShowRechargeFAQDialogJsEvent.Param r3, IJsEventCallback r4) {
        this.$webHandler = r1;
        this.this$0 = r2;
        this.$json = r3;
        this.$callback = r4;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Context r0 = this.$webHandler.getContext();
        if (r0 == null) goto L9;
        ShowRechargeFAQDialogJsEvent r1 = this.this$0;
        ShowRechargeFAQDialogJsEvent.Param r2 = this.$json;
        IJsEventCallback r3 = this.$callback;
        ShowRechargeFAQDialogJsEvent.d(r1, r0, r2);
        if (r3 == null) goto L7;
        r3.callJs(BaseJsParam.successParam("success!"));
        Unit r4 = Unit.a;
    L8:
        if (r4 == null) goto L9;
        return;
    L7:
        r4 = null;
    L9:
        IJsEventCallback r5 = this.$callback;
        m.d("ShowRechargeFAQDialogJsEvent", "jsCall dialog is showing", new Object[0]);
        if (r5 == null) goto L14;
        r5.callJs(BaseJsParam.errorParam(-1, "context is null"));
        Unit r6 = Unit.a;
        return;
    }
}
