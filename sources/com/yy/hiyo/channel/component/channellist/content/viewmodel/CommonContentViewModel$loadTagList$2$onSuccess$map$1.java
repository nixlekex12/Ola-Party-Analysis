package com.yy.hiyo.channel.component.channellist.content.viewmodel;

import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class CommonContentViewModel$loadTagList$2$onSuccess$map$1 extends Lambda implements Function1<ChannelTagItem, Pair<? extends String, ? extends ChannelTagItem>> {
    public static final CommonContentViewModel$loadTagList$2$onSuccess$map$1 INSTANCE = null;

    static {
        INSTANCE = new CommonContentViewModel$loadTagList$2$onSuccess$map$1();
    }

    CommonContentViewModel$loadTagList$2$onSuccess$map$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Pair<? extends String, ? extends ChannelTagItem> invoke(ChannelTagItem r1) {
        return invoke2(r1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Pair<String, ChannelTagItem> invoke2(@NotNull ChannelTagItem r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        return o.a(r2.getTagId(), r2);
    }
}
