package com.duowan.hiyo.dress.innner.business.page.entrancedialog.ddl;

import com.duowan.hiyo.dress.base.bean.DressUpItem;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.dressup.MallItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    @NotNull
    public static final DressUpItem a(@NotNull MallItem r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Long r1 = r4.id;
        Intrinsics.checkNotNullExpressionValue(r1, "id");
        long r2 = r1.longValue();
        Integer r5 = r4.category;
        Intrinsics.checkNotNullExpressionValue(r5, "category");
        return new DressUpItem(r2, r5.intValue(), "");
    }
}
