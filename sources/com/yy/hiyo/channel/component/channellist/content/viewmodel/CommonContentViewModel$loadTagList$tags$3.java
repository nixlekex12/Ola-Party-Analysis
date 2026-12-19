package com.yy.hiyo.channel.component.channellist.content.viewmodel;

import com.yy.appbase.extension.a;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class CommonContentViewModel$loadTagList$tags$3 extends Lambda implements Function1<ChannelTagItem, Boolean> {
    public static final CommonContentViewModel$loadTagList$tags$3 INSTANCE = null;

    static {
        INSTANCE = new CommonContentViewModel$loadTagList$tags$3();
    }

    CommonContentViewModel$loadTagList$tags$3() {
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Boolean invoke2(@NotNull ChannelTagItem r5) {
        Intrinsics.checkNotNullParameter(r5, "it");
        String r0 = r5.getTagId();
        Boolean r1 = null;
        boolean r2 = true;
        if (r0 != null) goto L5;
        Boolean r3 = null;
    L11:
        if (a.a(r3) == false) goto L22;
        String r6 = r5.getName();
        if (r6 == null) goto L20;
        if (r6.length() != 0) goto L17;
        boolean r7 = true;
    L18:
        r1 = Boolean.valueOf(r7);
        goto L20
    L17:
        r7 = false;
    L20:
        if (a.a(r1) == false) goto L22;
    L24:
        return Boolean.valueOf(r2);
    L22:
        r2 = false;
        goto L24
    L5:
        if (r0.length() <= 0) goto L7;
        boolean r4 = true;
    L8:
        r3 = Boolean.valueOf(r4);
        goto L11
    L7:
        r4 = false;
        goto L8
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(ChannelTagItem r1) {
        return invoke2(r1);
    }
}
