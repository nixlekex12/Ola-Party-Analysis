package com.yy.hiyo.channel.module.recommend.v3.data;

import com.yy.hiyo.channel.module.recommend.v3.bean.TopBoardData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class LeaderBoardService$mData$2 extends Lambda implements Function0<TopBoardData> {
    public static final LeaderBoardService$mData$2 INSTANCE = null;

    static {
        INSTANCE = new LeaderBoardService$mData$2();
    }

    LeaderBoardService$mData$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final TopBoardData invoke() {
        return new TopBoardData();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ TopBoardData invoke() {
        return invoke();
    }
}
