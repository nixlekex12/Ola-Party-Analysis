package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop;

import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
final class PropResourceHandler$unzipFile$1$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ IComGameCallAppCallBack $callback;
    final /* synthetic */ PropResourceHandler this$0;

    PropResourceHandler$unzipFile$1$2(PropResourceHandler r1, IComGameCallAppCallBack r2) {
        this.this$0 = r1;
        this.$callback = r2;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        PropResourceHandler.b(this.this$0, -4, "unzipFile fail", this.$callback);
    }
}
