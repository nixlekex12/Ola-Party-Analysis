package com.duowan.hiyo.dress.innner.service;

import com.live.party.R;
import com.yy.base.utils.x0;
import commodity.CommodityType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements g {

    @NotNull
    private final c a;

    @NotNull
    private String b;

    public b(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        this.a = r2;
        this.b = "";
    }

    @Override // com.duowan.hiyo.dress.innner.service.g
    @NotNull
    public c getKey() {
        return this.a;
    }

    @Override // com.duowan.hiyo.dress.innner.service.g
    @NotNull
    public String getName() {
        if (this.b.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L20;
        int r1 = getKey().a();
        if (r1 != CommodityType.CommodityTypePersonalDecorate.getValue()) goto L12;
        String r2 = x0.k(R.string.dress_category_persional);
        String r3 = "{\n                      …al)\n                    }";
    L10:
        Intrinsics.checkNotNullExpressionValue(r2, r3);
        return r2;
    L12:
        if (r1 != CommodityType.CommodityTypeMakeUp.getValue()) goto L15;
        r2 = x0.k(R.string.dress_category_makeup);
        r3 = "{\n                      …up)\n                    }";
        goto L10
    L15:
        if (r1 != CommodityType.CommodityTypeMount.getValue()) goto L17;
        r2 = x0.k(R.string.dress_category_mount);
        r3 = "{\n                      …nt)\n                    }";
        goto L10
    L17:
        return "";
    L20:
        return this.b;
    L5:
        r0 = false;
        goto L6
    }
}
