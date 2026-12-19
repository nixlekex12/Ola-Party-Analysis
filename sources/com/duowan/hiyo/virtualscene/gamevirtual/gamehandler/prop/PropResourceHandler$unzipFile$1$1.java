package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop;

import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
final class PropResourceHandler$unzipFile$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ IComGameCallAppCallBack $callback;
    final /* synthetic */ File $unzipDir;
    final /* synthetic */ String $url;
    final /* synthetic */ PropResourceHandler this$0;

    PropResourceHandler$unzipFile$1$1(PropResourceHandler r1, String r2, File r3, IComGameCallAppCallBack r4) {
        this.this$0 = r1;
        this.$url = r2;
        this.$unzipDir = r3;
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
        PropResourceHandler r0 = this.this$0;
        String r1 = this.$url;
        String r2 = this.$unzipDir.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r2, "unzipDir.absolutePath");
        PropResourceHandler.c(r0, r1, r2, this.$callback);
    }
}
