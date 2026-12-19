package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.furniture;

import com.duowan.hiyo.dress.base.bean.FurnitureInfo;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class GetFurnitureInfoHandler$callApp$1$1 extends Lambda implements Function1<List<? extends FurnitureInfo>, Unit> {
    final /* synthetic */ IComGameCallAppCallBack $callback;

    GetFurnitureInfoHandler$callApp$1$1(IComGameCallAppCallBack r1) {
        this.$callback = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends FurnitureInfo> r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull List<? extends FurnitureInfo> r3) {
        Intrinsics.checkNotNullParameter(r3, "it");
        this.$callback.callGame(JsonParam.Companion.c(r3));
    }
}
