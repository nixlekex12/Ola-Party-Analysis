package com.duowan.hiyo.dress.innner.business.history;

import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import net.ihago.money.api.dressup.DressLog;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    @Nullable
    private DressLog a;

    @Nullable
    private CommodityItem b;

    public a() {
    }

    @Nullable
    public final DressLog a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        DressLog r0 = this.a;
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.name;
    L6:
        if (r2 != null) goto L14;
        CommodityItem r3 = this.b;
        if (r3 == null) goto L10;
        r1 = r3.getCommodityName();
    L10:
        if (r1 != null) goto L13;
        return "";
    L13:
        return r1;
    L14:
        return r2;
    L5:
        r2 = null;
        goto L6
    }

    @Nullable
    public final CommodityItem c() {
        return this.b;
    }

    public final void d(@Nullable DressLog r1) {
        this.a = r1;
    }

    public final void e(@Nullable CommodityItem r1) {
        this.b = r1;
    }
}
