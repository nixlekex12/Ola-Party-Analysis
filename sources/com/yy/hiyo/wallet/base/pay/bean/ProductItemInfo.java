package com.yy.hiyo.wallet.base.pay.bean;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ProductItemInfo {
    public double chargeRate;
    public int cid;
    public CouponBean couponBean;
    public CouponDiscountBean couponDiscountBean;
    public long destAmount;
    public String expand;
    public long firstRushAmount;
    public boolean hasAct;
    public boolean hasCurrencyAct;
    public boolean hasDestCurrencyAct;
    public boolean hasFirstRush;
    public boolean hasOtherCurrencyAct;
    public boolean hasPropsAct;
    public int level;

    @SerializedName("offers_currency_name")
    public String mOffersCurrencyName;

    @SerializedName("offers_currency_same")
    public boolean mOffersCurrencySame;

    @SerializedName("offers_currency_type")
    public int mOffersCurrencyType;
    private com.yy.hiyo.wallet.base.pay.bean.b mProductItemExpand;
    public String name;
    public int offersRate;
    public String offersTips;
    public int offersType;
    public List<a> otherCurrencies;
    public int otherCurrenciesSum;
    public String payChannel;
    public String productId;
    public int productType;
    public List<b> props;
    public int propsSum;
    public long spAmount;
    public long spSumAmount;
    public double srcAmount;
    public String srcCurrencySymbol;

    public static class a {

        @SerializedName("offers_currency_type")
        public int a;

        @SerializedName("offers_currency_amount")
        public long b;

        @SerializedName("offers_currency_name")
        public String c;

        public a() {
        }

        public String toString() {
            return "CurrencyInfo{mOffersCurrencyType=" + this.a + ", mOffersCurrencyAmount=" + this.b + ", mOffersCurrencyName='" + this.c + "'}";
        }
    }

    public static class b {
        public int a;
        public int b;
        public int c;

        public b() {
        }

        public String toString() {
            return "PropsInfo{propid=" + this.a + ", count=" + this.b + ", type=" + this.c + '}';
        }
    }

    public ProductItemInfo() {
        this.otherCurrencies = new ArrayList();
        this.props = new ArrayList();
        this.productType = 0;
    }

    public boolean getIsRearDisplayCurrency() {
        com.yy.hiyo.wallet.base.pay.bean.b r0 = this.mProductItemExpand;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.d();
    }

    public int getLevel() {
        return this.level;
    }

    public String getPayChannel() {
        return this.payChannel;
    }

    public String getProductId() {
        CouponDiscountBean r0 = this.couponDiscountBean;
        if (r0 == null) goto L11;
        if (r0.couponEnabled == false) goto L11;
        if (TextUtils.isEmpty(r0.discountProductId) == true) goto L11;
        return this.couponDiscountBean.discountProductId;
    L11:
        return this.productId;
    }

    @Nullable
    public com.yy.hiyo.wallet.base.pay.bean.b getProductItemExpand() {
        return this.mProductItemExpand;
    }

    public double getSrcAmount() {
        CouponDiscountBean r0 = this.couponDiscountBean;
        if (r0 != null) goto L5;
    L8:
        com.yy.hiyo.wallet.base.pay.bean.b r1 = this.mProductItemExpand;
        if (r1 == null) goto L15;
        if (r1.f() <= 0.0d) goto L15;
        return this.mProductItemExpand.f();
    L15:
        return this.srcAmount;
    L5:
        if (r0.couponEnabled == false) goto L8;
        return r0.discountAmount;
    }

    public String getSrcCurrencySymbol() {
        CouponDiscountBean r0 = this.couponDiscountBean;
        if (r0 != null) goto L5;
    L8:
        com.yy.hiyo.wallet.base.pay.bean.b r1 = this.mProductItemExpand;
        if (r1 == null) goto L15;
        if (TextUtils.isEmpty(r1.g()) == true) goto L15;
        return this.mProductItemExpand.g();
    L15:
        return this.srcCurrencySymbol;
    L5:
        if (r0.couponEnabled == false) goto L8;
        return r0.srcCurrencySymbol;
    }

    public boolean isCurrencyCodeEnable() {
        com.yy.hiyo.wallet.base.pay.bean.b r0 = this.mProductItemExpand;
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.i() == true) goto L8;
        return false;
    }

    public boolean isFilter() {
        com.yy.hiyo.wallet.base.pay.bean.b r0 = this.mProductItemExpand;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.a() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    public void parseProductItemExpand() {
        if (this.mProductItemExpand == null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(this.expand) == true) goto L18;
        JSONObject r1 = com.yy.base.utils.json.a.f(this.expand);     // Catch: JSONException -> L12
        com.yy.hiyo.wallet.base.pay.bean.b.C2457b r2 = com.yy.hiyo.wallet.base.pay.bean.b.j().q(r1.optString("flatCornerIcon", "")).m(r1.optBoolean("couponMutex", false)).x(r1.optString("slashCornerIcon", "")).r(r1.optString("iconText", "")).p(r1.optInt("currentMode", 0));     // Catch: JSONException -> L12
        boolean r5 = true;
        if (r1.optInt("currencyCodeDisable", 0) != 1) goto L10;
        r5 = false;
    L10:
        this.mProductItemExpand = r2.n(r5).t(r1.optString("localCurrencyDisplay", "")).o(r1.optInt("currencyUnitDisplay", 0)).w(r1.optInt("relatedCid", 0)).s(r1.optBoolean("isRearDisplayCurrency", false)).l();     // Catch: JSONException -> L12
        return;
    L12:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    public int relatedCid() {
        com.yy.hiyo.wallet.base.pay.bean.b r0 = this.mProductItemExpand;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.e();
    }

    public String toString() {
        return "ProductItemInfo{cid=" + this.cid + ", offersTips='" + this.offersTips + "', name='" + this.name + "', level=" + this.level + ", srcAmount=" + this.srcAmount + ", srcCurrencySymbol='" + this.srcCurrencySymbol + "', destAmount=" + this.destAmount + ", offersType=" + this.offersType + ", offersRate=" + this.offersRate + ", mOffersCurrencySame=" + this.mOffersCurrencySame + ", mOffersCurrencyType=" + this.mOffersCurrencyType + ", mOffersCurrencyName='" + this.mOffersCurrencyName + "', hasAct=" + this.hasAct + ", hasCurrencyAct=" + this.hasCurrencyAct + ", hasDestCurrencyAct=" + this.hasDestCurrencyAct + ", spAmount=" + this.spAmount + ", spSumAmount=" + this.spSumAmount + ", hasOtherCurrencyAct=" + this.hasOtherCurrencyAct + ", otherCurrenciesSum=" + this.otherCurrenciesSum + ", otherCurrencies=" + this.otherCurrencies + ", hasFirstRush=" + this.hasFirstRush + ", firstRushAmount=" + this.firstRushAmount + ", hasPropsAct=" + this.hasPropsAct + ", propsSum=" + this.propsSum + ", props=" + this.props + ", chargeRate=" + this.chargeRate + ", productId='" + this.productId + "'}";
    }
}
