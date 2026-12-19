package com.yy.hiyo.channel.component.channellist.content.viewmodel;

import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class CommonContentViewModel$loadTagList$1 extends Lambda implements Function1<ChannelTagItem, String> {
    public static final CommonContentViewModel$loadTagList$1 INSTANCE = null;

    static {
        INSTANCE = new CommonContentViewModel$loadTagList$1();
    }

    CommonContentViewModel$loadTagList$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ String invoke(ChannelTagItem r1) {
        return invoke2(r1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final String invoke2(@NotNull ChannelTagItem r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        String r3 = r2.getTagId();
        if (r3 != null) goto L6;
        return "";
    L6:
        return r3;
    }
}
