package com.yy.hiyo.proto;

import com.squareup.wire.AndroidMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
/* synthetic */ class RealRpcCall$requestASync$1$notifyCallback$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ long $code;
    final /* synthetic */ n<RES> $innerDoOnSuccess;
    final /* synthetic */ String $msgTip;

    /* JADX INFO: Incorrect field signature: TRES; */
    final /* synthetic */ AndroidMessage $res;

    /* JADX WARN: Incorrect types in method signature: (JTRES;Lcom/yy/hiyo/proto/n<TRES;>;Ljava/lang/String;)V */
    RealRpcCall$requestASync$1$notifyCallback$1(long r7, AndroidMessage r9, n r10, String r11) {
        this.$code = r7;
        this.$res = r9;
        this.$innerDoOnSuccess = r10;
        this.$msgTip = r11;
        super(0, Intrinsics.a.class, "notify", "notifyCallback$notify(JLcom/squareup/wire/AndroidMessage;Lcom/yy/hiyo/proto/InnerDoOnSuccess;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        RealRpcCall$requestASync$1.m(this.$code, this.$res, this.$innerDoOnSuccess, this.$msgTip);
    }
}
