package com.yy.hiyo.matchlistbase.card;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class MatchAuthTime extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_match_card_module_about_to_expire_times")
    private int aboutToExpireTimes;

    @KvoFieldAnnotation(name = "kvo_match_card_module_all_free_times")
    private int allFreeTimes;

    @KvoFieldAnnotation(name = "kvo_match_card_module_free_times")
    private int freeTime;

    @KvoFieldAnnotation(name = "kvo_match_card_module_next_pay")
    private int nextPay;

    @KvoFieldAnnotation(name = "kvo_match_card_module_package_times")
    private int packageTimes;

    @KvoFieldAnnotation(name = "kvo_match_card_module_price")
    private int price;

    @KvoFieldAnnotation(name = "kvo_match_card_module_price_icon")
    @NotNull
    private String priceIcon;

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

    public MatchAuthTime() {
        this.priceIcon = "";
    }

    public final int getAboutToExpireTimes() {
        return this.aboutToExpireTimes;
    }

    public final int getAllFreeTimes() {
        return this.allFreeTimes;
    }

    public final int getFreeTime() {
        return this.freeTime;
    }

    public final int getNextPay() {
        return this.nextPay;
    }

    public final int getPackageTimes() {
        return this.packageTimes;
    }

    public final int getPrice() {
        return this.price;
    }

    @NotNull
    public final String getPriceIcon() {
        return this.priceIcon;
    }

    public final void resetData() {
        setFreeTime(0);
        setAllFreeTimes(0);
        setPackageTimes(0);
        setAboutToExpireTimes(0);
        setNextPay(0);
    }

    public final void setAboutToExpireTimes(int r2) {
        setValue("kvo_match_card_module_about_to_expire_times", Integer.valueOf(r2));
    }

    public final void setAllFreeTimes(int r2) {
        setValue("kvo_match_card_module_all_free_times", Integer.valueOf(r2));
    }

    public final void setFreeTime(int r2) {
        setValue("kvo_match_card_module_free_times", Integer.valueOf(r2));
    }

    public final void setNextPay(int r2) {
        setValue("kvo_match_card_module_next_pay", Integer.valueOf(r2));
    }

    public final void setPackageTimes(int r2) {
        setValue("kvo_match_card_module_package_times", Integer.valueOf(r2));
    }

    public final void setPrice(int r2) {
        setValue("kvo_match_card_module_price", Integer.valueOf(r2));
    }

    public final void setPriceIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_match_card_module_price_icon", r2);
    }
}
