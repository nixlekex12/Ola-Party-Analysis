package com.yy.hiyo.newhome.homgdialog.ad;

import com.yy.hiyo.proto.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class HomeAdRankService$rpcService$2 extends Lambda implements Function0<net.ihago.money.api.adsleaderboard.a> {
    public static final HomeAdRankService$rpcService$2 INSTANCE = null;

    static {
        INSTANCE = new HomeAdRankService$rpcService$2();
    }

    HomeAdRankService$rpcService$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ net.ihago.money.api.adsleaderboard.a invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final net.ihago.money.api.adsleaderboard.a invoke2() {
        p0.a r0 = p0.a;
        Object r1 = net.ihago.money.api.adsleaderboard.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        return (net.ihago.money.api.adsleaderboard.a) ((com.yy.hiyo.proto.l) r1);
    }
}
