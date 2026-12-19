package com.yy.hiyo.channel.component.channellist.content.viewmodel;

import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class CommonContentViewModel$loadTagList$tags$2 extends Lambda implements Function1<ChannelDetailInfo, ChannelTagItem> {
    public static final CommonContentViewModel$loadTagList$tags$2 INSTANCE = null;

    static {
        INSTANCE = new CommonContentViewModel$loadTagList$tags$2();
    }

    CommonContentViewModel$loadTagList$tags$2() {
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final ChannelTagItem invoke2(ChannelDetailInfo r1) {
        return r1.baseInfo.tag.getFirstTag();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ ChannelTagItem invoke(ChannelDetailInfo r1) {
        return invoke2(r1);
    }
}
