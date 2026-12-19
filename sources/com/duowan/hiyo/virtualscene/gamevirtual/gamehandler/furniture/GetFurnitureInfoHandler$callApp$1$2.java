package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.furniture;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class GetFurnitureInfoHandler$callApp$1$2 extends Lambda implements Function2<Integer, String, Unit> {
    final /* synthetic */ IComGameCallAppCallBack $callback;

    GetFurnitureInfoHandler$callApp$1$2(IComGameCallAppCallBack r1) {
        this.$callback = r1;
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer r1, String r2) {
        invoke(r1.intValue(), r2);
        return Unit.a;
    }

    public final void invoke(int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        this.$callback.callGame(JsonParam.Companion.b(r3, r4));
    }
}
