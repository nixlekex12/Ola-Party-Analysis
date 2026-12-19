package com.duowan.hiyo.virtualmall.resource;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.x0;
import commodity.CommodityType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.globalmetadata.Commodity;
import net.ihago.money.api.globalmetadata.Resource;
import net.ihago.money.api.globalmetadata.UGCInfo;
import net.ihago.money.api.globalmetadata.UGCResource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class CommodityItem extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    /* JADX INFO: renamed from: commodity, reason: collision with root package name */
    @KvoFieldAnnotation(name = "commodity")
    @Nullable
    private Commodity f840commodity;

    @KvoFieldAnnotation(name = RemoteMessageConst.Notification.ICON)
    @NotNull
    private String icon;

    @NotNull
    private final com.duowan.hiyo.virtualmall.resource.a idKey;

    @KvoFieldAnnotation(name = "kvo_label")
    @Nullable
    private CommodityLabel label;

    @KvoFieldAnnotation(name = "makeupList")
    @NotNull
    private List<c> makeupExtendList;

    @KvoFieldAnnotation(name = "name")
    @NotNull
    private String name;

    @NotNull
    private final CommodityPalette palette;

    @KvoFieldAnnotation(name = "resourceUrl")
    @NotNull
    private String resourceUrl;

    @KvoFieldAnnotation(name = "kvo_ugcResourceUrl")
    @NotNull
    private String ugcResourceUrl;

    @KvoFieldAnnotation(name = "unityResourceUrl")
    @NotNull
    private String unityResourceUrl;

    @KvoFieldAnnotation(name = "updateTime")
    private long updateTime;

    @KvoFieldAnnotation(name = "version")
    private long version;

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

    public CommodityItem(@NotNull com.duowan.hiyo.virtualmall.resource.a r4) {
        Intrinsics.checkNotNullParameter(r4, "idKey");
        this.idKey = r4;
        this.name = "";
        this.icon = "";
        this.resourceUrl = "";
        this.unityResourceUrl = "";
        this.ugcResourceUrl = "";
        if (r4.a() != CommodityType.CommodityTypeLabel.getValue()) goto L5;
        this.label = new CommodityLabel(r4.b());
    L5:
        this.palette = new CommodityPalette(r4.b());
        this.makeupExtendList = new ArrayList();
    }

    private final void updateMakeupPaint(Commodity r8) {
        ArrayList r0 = new ArrayList();
        Long r1 = r8.commodity_extend.makeup_extend.all_color_palette_id;
        Intrinsics.checkNotNullExpressionValue(r1, "from.commodity_extend.ma…tend.all_color_palette_id");
        if (r1.longValue() <= 0) goto L5;
        Long r2 = r8.commodity_extend.makeup_extend.all_color_palette_id;
        Intrinsics.checkNotNullExpressionValue(r2, "from.commodity_extend.ma…tend.all_color_palette_id");
        long r3 = r2.longValue();
        String r4 = x0.k(R.string.all);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.all)");
        updateMakeupPaint$updateMakeUp("all", r0, r3, r4);
    L5:
        Long r5 = r8.commodity_extend.makeup_extend.rec_color_palette_id;
        Intrinsics.checkNotNullExpressionValue(r5, "from.commodity_extend.ma…tend.rec_color_palette_id");
        if (r5.longValue() <= 0) goto L8;
        Long r9 = r8.commodity_extend.makeup_extend.rec_color_palette_id;
        Intrinsics.checkNotNullExpressionValue(r9, "from.commodity_extend.ma…tend.rec_color_palette_id");
        long r6 = r9.longValue();
        String r10 = x0.k(R.string.recommend);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.recommend)");
        updateMakeupPaint$updateMakeUp("recommond", r0, r6, r10);
    L8:
        this.makeupExtendList = r0;
    }

    private static final void updateMakeupPaint$updateMakeUp(String r3, List<c> r4, long r5, String r7) {
        c r0 = new c(r3, new com.duowan.hiyo.virtualmall.resource.a(r5, CommodityType.CommodityTypePalette));
        r0.d(r7);
        if (Intrinsics.c(r3, "recommond") == false) goto L5;
        r4.add(0, r0);
        return;
    L5:
        r4.add(r0);
    }

    @Nullable
    public final Commodity getCommodity() {
        return this.f840commodity;
    }

    @NotNull
    public final String getCommodityName() {
        if (CommonExtensionsKt.k(this.name) == false) goto L8;
        String r0 = this.name;
        if (r0 != null) goto L13;
        return "";
    L13:
        return r0;
    L8:
        Commodity r1 = this.f840commodity;
        if (r1 == null) goto L11;
        r0 = r1.name;
    L12:
        if (r0 != null) goto L13;
        return "";
    L11:
        r0 = null;
        goto L12
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final com.duowan.hiyo.virtualmall.resource.a getIdKey() {
        return this.idKey;
    }

    @Nullable
    public final CommodityLabel getLabel() {
        return this.label;
    }

    @NotNull
    public final List<c> getMakeupExtendList() {
        return this.makeupExtendList;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final CommodityPalette getPalette() {
        return this.palette;
    }

    @NotNull
    public final String getResourceUrl() {
        return this.resourceUrl;
    }

    @NotNull
    public final String getUgcResourceUrl() {
        return this.ugcResourceUrl;
    }

    @NotNull
    public final String getUnityResourceUrl() {
        return this.unityResourceUrl;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final long getVersion() {
        return this.version;
    }

    public final void setCommodity(@Nullable Commodity r2) {
        setValue("commodity", r2);
    }

    public final void setIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue(RemoteMessageConst.Notification.ICON, r2);
    }

    public final void setLabel(@Nullable CommodityLabel r1) {
        this.label = r1;
    }

    public final void setMakeupExtendList(@NotNull List<c> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.makeupExtendList = r2;
    }

    public final void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("name", r2);
    }

    public final void setResourceUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("resourceUrl", r2);
    }

    public final void setUgcResourceUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_ugcResourceUrl", r2);
    }

    public final void setUnityResourceUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("unityResourceUrl", r2);
    }

    public final void setUpdateTime(long r1) {
        setValue("updateTime", Long.valueOf(r1));
    }

    public final void setVersion(long r1) {
        setValue("version", Long.valueOf(r1));
    }

    public final void update(@NotNull Commodity r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.FROM);
        Long r0 = r6.commodity_id;
        long r1 = this.idKey.b();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.longValue() == r1) goto L8;
        return;
    L8:
        if (r6.commodity_type.getValue() != this.idKey.a()) goto L31;
        setCommodity(r6);
        Map<String, String> r2 = r6.languages;
        Intrinsics.checkNotNullExpressionValue(r2, "from.languages");
        String r3 = null;
        setName(e.b(r2, null, 1, null));
        String r4 = r6.icon.resource_url;
        Intrinsics.checkNotNullExpressionValue(r4, "from.icon.resource_url");
        setIcon(r4);
        String r5 = r6.resource.resource_url;
        Intrinsics.checkNotNullExpressionValue(r5, "from.resource.resource_url");
        setResourceUrl(r5);
        String r7 = r6.unity_resource.f1031android.resource_url;
        Intrinsics.checkNotNullExpressionValue(r7, "from.unity_resource.android.resource_url");
        setUnityResourceUrl(r7);
        Boolean r8 = r6.is_ugc;
        Intrinsics.checkNotNullExpressionValue(r8, "from.is_ugc");
        String r9 = "";
        if (r8.booleanValue() == false) goto L24;
        UGCInfo r10 = r6.ugc_info;
        if (r10 == null) goto L21;
        List<UGCResource> r11 = r10.resources;
        if (r11 == null) goto L21;
        UGCResource r12 = (UGCResource) r.j0(r11);
        if (r12 == null) goto L21;
        Resource r13 = r12.resource;
        if (r13 == null) goto L21;
        r3 = r13.resource_url;
    L21:
        if (r3 == null) goto L24;
        r9 = r3;
    L24:
        setUgcResourceUrl(r9);
        Long r14 = r6.update_time;
        Intrinsics.checkNotNullExpressionValue(r14, "from.update_time");
        setUpdateTime(r14.longValue());
        Long r15 = r6.version;
        Intrinsics.checkNotNullExpressionValue(r15, "from.version");
        setVersion(r15.longValue());
        CommodityLabel r16 = this.label;
        if (r16 == null) goto L27;
        r16.update(r6);
    L27:
        this.palette.update(r6);
        updateMakeupPaint(r6);
        return;
    }

    public final boolean valid() {
        return CommonExtensionsKt.k(this.icon);
    }
}
