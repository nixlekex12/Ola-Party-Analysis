package com.duowan.hiyo.dress.base.diy.bean;

import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class DiyModuleData extends com.yy.base.event.kvo.e {

    @KvoFieldAnnotation(name = "kvo_colorList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<String> colorList;

    @KvoFieldAnnotation(name = "kvo_rollback")
    @Nullable
    private h diyRollback;

    @KvoFieldAnnotation(name = "kvo_diy_dress_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<CommodityItem> dressList;

    @KvoFieldAnnotation(name = "kvo_materialList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<String> materialList;

    @KvoFieldAnnotation(name = "kvo_public_rules")
    @NotNull
    private final com.yy.base.event.kvo.list.a<String> publicRules;

    @KvoFieldAnnotation(name = "kvo_select_color")
    @NotNull
    private String selectColor;

    @KvoFieldAnnotation(name = "kvo_select_item")
    @Nullable
    private CommodityItem selectCommodityItem;

    @KvoFieldAnnotation(name = "kvo_sticker_limit")
    private int stickerLimit;

    @KvoFieldAnnotation(name = "kvo_upload_crystal")
    private long upLoadCrystal;

    public DiyModuleData() {
        this.materialList = new com.yy.base.event.kvo.list.a(this, "kvo_materialList");
        this.publicRules = new com.yy.base.event.kvo.list.a(this, "kvo_public_rules");
        this.colorList = new com.yy.base.event.kvo.list.a(this, "kvo_colorList");
        this.selectColor = "";
        this.dressList = new com.yy.base.event.kvo.list.a(this, "kvo_diy_dress_list");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<String> getColorList() {
        return this.colorList;
    }

    @Nullable
    public final h getDiyRollback() {
        return this.diyRollback;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<CommodityItem> getDressList() {
        return this.dressList;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<String> getMaterialList() {
        return this.materialList;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<String> getPublicRules() {
        return this.publicRules;
    }

    @NotNull
    public final String getSelectColor() {
        return this.selectColor;
    }

    @Nullable
    public final CommodityItem getSelectCommodityItem() {
        return this.selectCommodityItem;
    }

    public final int getStickerLimit() {
        return this.stickerLimit;
    }

    public final long getUpLoadCrystal() {
        return this.upLoadCrystal;
    }

    public final void reset() {
        setDiyRollback(null);
    }

    public final void setDiyRollback(@Nullable h r2) {
        setValue("kvo_rollback", r2);
    }

    public final void setSelectColor(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_select_color", r2);
    }

    public final void setSelectCommodityItem(@Nullable CommodityItem r2) {
        setValue("kvo_select_item", r2);
    }

    public final void setStickerLimit(int r2) {
        setValue("kvo_sticker_limit", Integer.valueOf(r2));
    }

    public final void setUpLoadCrystal(long r1) {
        setValue("kvo_upload_crystal", Long.valueOf(r1));
    }
}
