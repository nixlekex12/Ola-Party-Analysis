package com.yy.hiyo.channel.theme.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.privilegemall.Price;
import net.ihago.money.api.privilegemall.RoomBackgroundDynamicType;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class BackgroundGoodsInfo extends e {
    private long availableExpire;

    @KvoFieldAnnotation(name = "kvp_theme_background_detail")
    @Nullable
    private ThemeItemBean detailsInfo;
    private int goodsDynamicType;

    @NotNull
    private String goodsId;
    private final int id;

    @KvoFieldAnnotation(name = "kvp_theme_background_available")
    private boolean isAvailable;

    @NotNull
    private final String name;

    @Nullable
    private List<Price> price;

    @NotNull
    private final String proto;

    @Nullable
    private List<Reward> rewards;

    @NotNull
    private String version;

    public BackgroundGoodsInfo(int r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "name");
        Intrinsics.checkNotNullParameter(r4, "proto");
        this.id = r2;
        this.name = r3;
        this.proto = r4;
        this.goodsId = "";
        this.version = "";
        this.goodsDynamicType = RoomBackgroundDynamicType.RBDT_STATIC.getValue();
    }

    public final void copyGoodsInfo(@NotNull BackgroundGoodsInfo r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        setAvailable(r3.isAvailable);
        this.rewards = r3.rewards;
        this.price = r3.price;
        this.goodsId = r3.goodsId;
        this.version = r3.version;
        this.availableExpire = r3.availableExpire;
    }

    public final long getAvailableExpire() {
        return this.availableExpire;
    }

    @Nullable
    public final ThemeItemBean getDetailsInfo() {
        return this.detailsInfo;
    }

    public final int getGoodsDynamicType() {
        return this.goodsDynamicType;
    }

    @NotNull
    public final String getGoodsId() {
        return this.goodsId;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final List<Price> getPrice() {
        return this.price;
    }

    @NotNull
    public final String getProto() {
        return this.proto;
    }

    @Nullable
    public final List<Reward> getRewards() {
        return this.rewards;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final boolean isDynamic() {
        if (this.goodsDynamicType != RoomBackgroundDynamicType.RBDT_SVGA.getValue()) goto L5;
    L8:
        return true;
    L5:
        if (this.goodsDynamicType == RoomBackgroundDynamicType.RBDT_MP4.getValue()) goto L8;
        return false;
    }

    public final void setAvailable(boolean r2) {
        setValue("kvp_theme_background_available", Boolean.valueOf(r2));
    }

    public final void setAvailableExpire(long r1) {
        this.availableExpire = r1;
    }

    public final void setDetailsInfo(@Nullable ThemeItemBean r2) {
        setValue("kvp_theme_background_detail", r2);
    }

    public final void setGoodsDynamicType(int r1) {
        this.goodsDynamicType = r1;
    }

    public final void setGoodsId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.goodsId = r2;
    }

    public final void setPrice(@Nullable List<Price> r1) {
        this.price = r1;
    }

    public final void setRewards(@Nullable List<Reward> r1) {
        this.rewards = r1;
    }

    public final void setVersion(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.version = r2;
    }

    @NotNull
    public String toString() {
        return "{id=" + this.id + ", goodsId=" + this.goodsId + ", name=" + this.name + ", proto=" + this.proto + ", isAvailable=" + this.isAvailable + ", version=" + this.version + ",availableExpire=" + this.availableExpire + ", detailsInfo=" + this.detailsInfo + ",}";
    }
}
