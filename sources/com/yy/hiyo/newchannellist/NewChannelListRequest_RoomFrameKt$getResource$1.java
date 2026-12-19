package com.yy.hiyo.newchannellist;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(c = "com.yy.hiyo.newchannellist.NewChannelListRequest_RoomFrameKt", f = "NewChannelListRequest.RoomFrame.kt", l = {82}, m = "getResource")
final class NewChannelListRequest_RoomFrameKt$getResource$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    NewChannelListRequest_RoomFrameKt$getResource$1(kotlin.coroutines.c<? super NewChannelListRequest_RoomFrameKt$getResource$1> r1) {
        super(r1);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r2) {
        this.result = r2;
        this.label |= Integer.MIN_VALUE;
        return NewChannelListRequest_RoomFrameKt.b(null, this);
    }
}
