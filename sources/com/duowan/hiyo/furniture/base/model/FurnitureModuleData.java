package com.duowan.hiyo.furniture.base.model;

import com.duowan.hiyo.dress.base.bean.FurnitureInfo;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class FurnitureModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_cur_score")
    private long curScore;

    @KvoFieldAnnotation(name = "kvo_furniture_info_list")
    @NotNull
    private List<FurnitureInfo> furnitureList;

    @KvoFieldAnnotation(name = "kvo_furniture_notify")
    @Nullable
    private com.duowan.hiyo.furniture.base.model.bean.a furnitureNotify;

    @KvoFieldAnnotation(name = "kvo_furniture_ticket_buy_available_num")
    private long furnitureTicketBuyLeft;

    @KvoFieldAnnotation(name = "kvo_furniture_ticket_buy_limit")
    private long furnitureTicketBuyLimit;

    @KvoFieldAnnotation(name = "kvo_furniture_ticket_num")
    private long furnitureTicketNum;

    @KvoFieldAnnotation(name = "kvo_furniture_ticket_unit_price")
    private long furnitureTicketUnitPrice;

    @KvoFieldAnnotation(name = "kvo_target_score")
    private long targetScore;

    @KvoFieldAnnotation(name = "kvo_total_level")
    private int totalLevel;

    @KvoFieldAnnotation(name = "kvo_upgraded_level")
    private int upgradedLevel;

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

    public FurnitureModuleData() {
        this.furnitureList = new ArrayList();
    }

    public final void clear() {
        setFurnitureNotify(null);
        this.furnitureList.clear();
    }

    public final long getCurScore() {
        return this.curScore;
    }

    @NotNull
    public final List<FurnitureInfo> getFurnitureList() {
        return this.furnitureList;
    }

    @Nullable
    public final com.duowan.hiyo.furniture.base.model.bean.a getFurnitureNotify() {
        return this.furnitureNotify;
    }

    public final long getFurnitureTicketBuyLeft() {
        return this.furnitureTicketBuyLeft;
    }

    public final long getFurnitureTicketBuyLimit() {
        return this.furnitureTicketBuyLimit;
    }

    public final long getFurnitureTicketNum() {
        return this.furnitureTicketNum;
    }

    public final long getFurnitureTicketUnitPrice() {
        return this.furnitureTicketUnitPrice;
    }

    public final long getTargetScore() {
        return this.targetScore;
    }

    public final int getTotalLevel() {
        return this.totalLevel;
    }

    public final int getUpgradedLevel() {
        return this.upgradedLevel;
    }

    public final void setCurScore(long r1) {
        setValue("kvo_cur_score", Long.valueOf(r1));
    }

    public final void setFurnitureList(@NotNull List<FurnitureInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.furnitureList = r2;
        notifyKvoEvent("kvo_furniture_info_list");
    }

    public final void setFurnitureNotify(@Nullable com.duowan.hiyo.furniture.base.model.bean.a r2) {
        setValue("kvo_furniture_notify", r2);
    }

    public final void setFurnitureTicketBuyLeft(long r1) {
        setValue("kvo_furniture_ticket_buy_available_num", Long.valueOf(r1));
    }

    public final void setFurnitureTicketBuyLimit(long r1) {
        setValue("kvo_furniture_ticket_buy_limit", Long.valueOf(r1));
    }

    public final void setFurnitureTicketNum(long r1) {
        setValue("kvo_furniture_ticket_num", Long.valueOf(r1));
    }

    public final void setFurnitureTicketUnitPrice(long r1) {
        setValue("kvo_furniture_ticket_unit_price", Long.valueOf(r1));
    }

    public final void setTargetScore(long r1) {
        setValue("kvo_target_score", Long.valueOf(r1));
    }

    public final void setTotalLevel(int r2) {
        setValue("kvo_total_level", Integer.valueOf(r2));
    }

    public final void setUpgradedLevel(int r2) {
        setValue("kvo_upgraded_level", Integer.valueOf(r2));
    }

    @NotNull
    public String toString() {
        return "FurnitureModuleData{furnitureTicketNum=" + this.furnitureTicketNum + ",furnitureTicketBuyLeft=" + this.furnitureTicketBuyLeft + "furnitureTicketBuyLimit=" + this.furnitureTicketBuyLimit + ",furnitureTicketUnitPrice=" + this.furnitureTicketUnitPrice + "upgradedLevel=" + this.upgradedLevel + ",totalLevel=" + this.totalLevel + ",curScore=" + this.curScore + ",targetScore=" + this.targetScore + '}';
    }
}
