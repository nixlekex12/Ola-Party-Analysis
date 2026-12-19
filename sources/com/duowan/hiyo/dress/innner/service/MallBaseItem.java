package com.duowan.hiyo.dress.innner.service;

import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.globalmetadata.Commodity;
import net.ihago.money.api.globalmetadata.CommodityLabel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public class MallBaseItem extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = RemoteMessageConst.Notification.COLOR)
    @NotNull
    private String color;

    @KvoFieldAnnotation(name = "commodityItem")
    @Nullable
    private CommodityItem commodityItem;

    @KvoFieldAnnotation(name = RemoteMessageConst.Notification.ICON)
    @NotNull
    private String icon;

    @KvoFieldAnnotation(name = "iconType")
    private int iconType;

    @KvoFieldAnnotation(name = "isBuyed")
    private boolean isBuyed;

    @NotNull
    private final c key;

    @KvoFieldAnnotation(name = "labels")
    @NotNull
    private List<Long> labels;

    @KvoFieldAnnotation(name = "name")
    @NotNull
    private String name;

    @KvoFieldAnnotation(name = "parentTab")
    @Nullable
    private SubMallTab parentTab;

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

    public MallBaseItem(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        this.key = r2;
        this.icon = "";
        this.labels = r.m();
        this.name = "";
        this.color = "";
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    @Nullable
    public final CommodityItem getCommodityItem() {
        return this.commodityItem;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    public final int getIconType() {
        return this.iconType;
    }

    @NotNull
    public c getKey() {
        return this.key;
    }

    @NotNull
    public final List<Long> getLabels() {
        return this.labels;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public SubMallTab getParentTab() {
        return this.parentTab;
    }

    public final boolean isBuyed() {
        return this.isBuyed;
    }

    public final void setBuyed(boolean r2) {
        setValue("isBuyed", Boolean.valueOf(r2));
    }

    public final void setColor(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue(RemoteMessageConst.Notification.COLOR, r2);
    }

    public final void setCommodityItem(@Nullable CommodityItem r4) {
        if (r4 == null) goto L4;
    L8:
        setValue("commodityItem", r4);
        List<CommodityLabel> r0 = null;
        if (r4 == null) goto L11;
        String r1 = r4.getIcon();
    L12:
        String r2 = "";
        if (r1 != null) goto L15;
        r1 = "";
    L15:
        setIcon(r1);
        if (r4 == null) goto L18;
        String r3 = r4.getName();
    L19:
        if (r3 == null) goto L22;
        r2 = r3;
    L22:
        setName(r2);
        if (r4 == null) goto L27;
        Commodity r5 = r4.getCommodity();
        if (r5 == null) goto L27;
        r0 = r5.labels;
    L27:
        if (r0 != null) goto L29;
        r0 = r.m();
    L29:
        ArrayList r6 = new ArrayList(r.w(r0, 10));
        Iterator<T> r7 = r0.iterator();
    L31:
        if (r7.hasNext() == false) goto L33;
        r6.add(((CommodityLabel) r7.next()).label_id);
        goto L31
    L33:
        setLabels(r.A0(this.labels, r6));
        return;
    L18:
        r3 = null;
        goto L19
    L11:
        r1 = null;
        goto L12
    L4:
        if (com.yy.base.utils.g.e() == false) goto L6;
    L7:
        com.yy.base.logger.m.e("MallBaseItem", new RuntimeException("id " + getKey() + ", CommodityItem null"));
        goto L8
    L6:
        if (com.yy.base.env.l.F() == false) goto L8;
        goto L7
    }

    public final void setIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue(RemoteMessageConst.Notification.ICON, r2);
    }

    public final void setIconType(int r2) {
        setValue("iconType", Integer.valueOf(r2));
    }

    public final void setLabels(@NotNull List<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("labels", r2);
    }

    public final void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("name", r2);
    }

    public void setParentTab(@Nullable SubMallTab r1) {
        this.parentTab = r1;
    }

    @NotNull
    public String toString() {
        return "(id=" + getKey() + ')';
    }
}
