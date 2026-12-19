package com.yy.hiyo.channel.component.channellist.content.viewmodel;

import com.yy.appbase.extension.a;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class CommonContentViewModel$loadTagList$tags$1 extends Lambda implements Function1<ChannelDetailInfo, Boolean> {
    public static final CommonContentViewModel$loadTagList$tags$1 INSTANCE = null;

    static {
        INSTANCE = new CommonContentViewModel$loadTagList$tags$1();
    }

    CommonContentViewModel$loadTagList$tags$1() {
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Boolean invoke2(ChannelDetailInfo r1) {
        ArrayList<ChannelTagItem> r2 = r1.baseInfo.tag.getTags();
        if (r2 == null) goto L5;
        Boolean r3 = Boolean.valueOf(!r2.isEmpty());
    L7:
        return Boolean.valueOf(a.a(r3));
    L5:
        r3 = null;
        goto L7
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(ChannelDetailInfo r1) {
        return invoke2(r1);
    }
}
