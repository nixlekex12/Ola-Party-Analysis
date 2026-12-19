package com.yy.hiyo.gamelist.home.data.parse;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.ItemBanner;
import net.ihago.rec.srv.home.TabStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e extends a {
    public e(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
    }

    public final void e(@NotNull AGameItemData r2, @Nullable TabStatic r3, @Nullable ItemBanner r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if (r3 == null) goto L8;
        if (r4 == null) goto L9;
        String r5 = r4.BDesc;
        Intrinsics.checkNotNullExpressionValue(r5, "banner.BDesc");
        r2.desc = r5;
        String r6 = r4.URL;
        r2.squareCover = r6;
        r2.rectangleCover = r6;
        r2.bgColor = com.yy.base.utils.i.b(r4.BColor);
        r2.title = r4.Title;
        r2.dataType = 3;
        r2.jumpUri = r4.JumpUri;
        r2.gameSvgaUrl = r4.ActSVGA;
        return;
    L9:
        return;
    }
}
