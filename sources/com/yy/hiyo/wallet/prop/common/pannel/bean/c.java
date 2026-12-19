package com.yy.hiyo.wallet.prop.common.pannel.bean;

import com.yy.base.utils.p1;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftDynamicExpandInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.prop.common.pannel.adapter.GiftItemViewType;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class c {

    @NotNull
    private final GiftItemInfo a;

    @NotNull
    private final String b;

    @NotNull
    private GiftItemViewType c;
    private int d;
    private int e;
    private int f;
    private boolean g;

    @NotNull
    private final GiftDynamicExpandInfo h;

    public c(@NotNull GiftItemInfo r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "giftInfo");
        Intrinsics.checkNotNullParameter(r3, "realTabId");
        this.a = r2;
        this.b = r3;
        if (Intrinsics.c("packet", r3) == false) goto L5;
        GiftItemViewType r4 = GiftItemViewType.PACKAGE_ITEM;
    L6:
        this.c = r4;
        this.g = true;
        this.h = new GiftDynamicExpandInfo();
        return;
    L5:
        r4 = GiftItemViewType.GIFT_ITEM;
        goto L6
    }

    @Nullable
    public final JSONObject a() {
        return this.a.expand;
    }

    public final boolean b() {
        return this.g;
    }

    @Nullable
    public final Double c() {
        return this.a.getCornerValidDays();
    }

    public final int d() {
        return this.a.getCount();
    }

    @NotNull
    public final GiftDynamicExpandInfo e() {
        return this.h;
    }

    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof c) == false) goto L16;
        c r4 = (c) r3;
        if (Intrinsics.c(r4.a, this.a) == true) goto L7;
    L13:
        return false;
    L7:
        if (r4.o() != o()) goto L13;
        if (r4.g() != g()) goto L13;
        if (p1.k(r4.b, this.b) == false) goto L13;
        return true;
    L16:
        return super.equals(r3);
    }

    @NotNull
    public final GiftItemInfo f() {
        return this.a;
    }

    public final int g() {
        return this.a.getGiftLevel();
    }

    @Nullable
    public final String h(@Nullable String r2) {
        return this.a.getGradeIcon(r2);
    }

    @Nullable
    public final String i() {
        return this.a.getLeftCornerMark();
    }

    public final int j() {
        return this.e;
    }

    @Nullable
    public final String k() {
        return this.a.getName();
    }

    @Nullable
    public final ArrayList<GiftItemInfo.Number> l() {
        return this.a.getNumberLists();
    }

    public final int m() {
        return this.f;
    }

    @Nullable
    public final String n() {
        return this.a.getPreviewSvga();
    }

    public final int o() {
        return this.a.getPropsId();
    }

    @NotNull
    public final String p() {
        return this.b;
    }

    @Nullable
    public final String q() {
        return this.a.getRightCornerMark();
    }

    public final int r() {
        return this.d;
    }

    @Nullable
    public final String s() {
        return this.a.getStaticIcon();
    }

    public final int t() {
        return this.a.getType();
    }

    @NotNull
    public String toString() {
        return "GiftPanelItemInfo(id=" + o() + ')';
    }

    public final int u() {
        return this.a.getUnitAward();
    }

    @NotNull
    public GiftItemViewType v() {
        return this.c;
    }

    public final void w(boolean r1) {
        this.g = r1;
    }

    public final void x(int r1, int r2) {
        this.f = r1;
        this.d = r2;
    }

    public final void y(int r1) {
        this.e = r1;
    }
}
