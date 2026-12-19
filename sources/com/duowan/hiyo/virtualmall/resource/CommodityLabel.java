package com.duowan.hiyo.virtualmall.resource;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import commodity.LabelType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.globalmetadata.Commodity;
import net.ihago.money.api.globalmetadata.CommodityExtend;
import net.ihago.money.api.globalmetadata.CommodityLabelExtend;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class CommodityLabel extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = RemoteMessageConst.Notification.ICON)
    @NotNull
    private String icon;
    private final long id;

    @KvoFieldAnnotation(name = "name")
    @NotNull
    private String name;

    @KvoFieldAnnotation(name = "type")
    @NotNull
    private LabelType type;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public CommodityLabel(long r1) {
        this.id = r1;
        this.type = LabelType.LabelTypeNone;
        this.icon = "";
        this.name = "";
    }

    public static /* synthetic */ CommodityLabel copy$default(CommodityLabel r0, long r1, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.id;
    L6:
        return r0.copy(r1);
    }

    public final long component1() {
        return this.id;
    }

    @NotNull
    public final CommodityLabel copy(long r2) {
        return new CommodityLabel(r2);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof CommodityLabel) == true) goto L9;
        return false;
    L9:
        if (this.id == ((CommodityLabel) r8).id) goto L11;
        return false;
    L11:
        return true;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final LabelType getType() {
        return this.type;
    }

    public int hashCode() {
        return androidx.privacysandbox.ads.adservices.adselection.b.a(this.id);
    }

    public final void setIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue(RemoteMessageConst.Notification.ICON, r2);
    }

    public final void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("name", r2);
    }

    public final void setType(@NotNull LabelType r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.type = r2;
    }

    @NotNull
    public String toString() {
        return "CommodityLabel(id=" + this.id + ')';
    }

    public final void update(@NotNull Commodity r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.FROM);
        String r0 = r3.name;
        Intrinsics.checkNotNullExpressionValue(r0, "from.name");
        setName(r0);
        String r1 = r3.icon.resource_url;
        Intrinsics.checkNotNullExpressionValue(r1, "from.icon.resource_url");
        setIcon(r1);
        CommodityExtend r4 = r3.commodity_extend;
        if (r4 == null) goto L7;
        CommodityLabelExtend r5 = r4.label_extend;
        if (r5 == null) goto L7;
        LabelType r6 = r5.label_type;
    L8:
        if (r6 != null) goto L10;
        r6 = LabelType.LabelTypeNone;
    L10:
        this.type = r6;
        return;
    L7:
        r6 = null;
        goto L8
    }
}
