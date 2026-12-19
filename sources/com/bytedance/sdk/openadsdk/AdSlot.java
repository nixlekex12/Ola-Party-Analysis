package com.bytedance.sdk.openadsdk;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.component.video.api.sUS.icD;
import com.bytedance.sdk.component.utils.Ju;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AdSlot {
    private Map<String, Object> CvL;
    private boolean IP;
    private float Jd;
    private boolean Ju;
    private int Mxy;
    private float NB;
    private int OT;
    private String Wyp;
    private JSONArray ZhG;
    private String bNS;
    private String cR;
    private String dX;
    private Bundle dyT;
    private int icD;
    private int kj;
    private String mnm;
    private int ny;
    private String pvs;
    private String qh;
    private int rCZ;
    private int sUS;
    private String so;
    private int uc;
    private String vA;
    private int vG;
    private boolean yiw;
    private String zM;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AdSlot$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        private String IP;
        private final boolean Jd;
        private boolean Ju;
        private String Mxy;
        private int NB;
        private String OT;
        private int Wyp;
        private String bNS;
        private String cR;
        private int icD;
        private float kj;
        private String mnm;
        private int ny;
        private String pvs;
        private float qh;
        private Bundle rCZ;
        private final String sUS;
        private String so;
        private Map<String, Object> uc;
        private String vA;
        private int vG;
        private final int yiw;
        private boolean zM;

        public Builder() {
            this.icD = 640;
            this.vG = 320;
            this.Jd = true;
            this.NB = 1;
            this.sUS = "";
            this.Mxy = "defaultUser";
            this.zM = true;
        }

        public AdSlot build() {
            AdSlot r0 = new AdSlot(null);
            AdSlot.pvs(r0, this.pvs);
            AdSlot.pvs(r0, this.NB);
            AdSlot.pvs(r0, true);
            AdSlot.icD(r0, this.icD);
            AdSlot.vG(r0, this.vG);
            float r1 = this.qh;
            if (r1 > 0.0f) goto L5;
            AdSlot.pvs(r0, this.icD);
            float r2 = this.vG;
        L6:
            AdSlot.icD(r0, r2);
            AdSlot.icD(r0, "");
            AdSlot.Jd(r0, 0);
            AdSlot.vG(r0, this.so);
            AdSlot.Jd(r0, this.Mxy);
            AdSlot.NB(r0, this.Wyp);
            AdSlot.icD(r0, this.zM);
            AdSlot.vG(r0, this.Ju);
            AdSlot.NB(r0, this.IP);
            AdSlot.sUS(r0, this.bNS);
            AdSlot.yiw(r0, this.mnm);
            AdSlot.so(r0, this.vA);
            AdSlot.Mxy(r0, this.cR);
            AdSlot.pvs(r0, this.uc);
            AdSlot.Wyp(r0, this.OT);
            AdSlot.sUS(r0, this.ny);
            return r0;
        L5:
            AdSlot.pvs(r0, r1);
            r2 = this.kj;
            goto L6
        }

        public Builder isExpressAd(boolean r1) {
            this.Ju = r1;
            return this;
        }

        public Builder setAdCount(int r2) {
            if (r2 > 0) goto L5;
            r2 = 1;
        L5:
            if (r2 <= 20) goto L7;
            r2 = 20;
        L7:
            this.NB = r2;
            return this;
        }

        public Builder setAdId(String r1) {
            this.bNS = r1;
            return this;
        }

        public Builder setCodeId(String r1) {
            this.pvs = r1;
            return this;
        }

        public Builder setCreativeId(String r1) {
            this.mnm = r1;
            return this;
        }

        public Builder setDurationSlotType(int r1) {
            this.ny = r1;
            return this;
        }

        public Builder setExpressViewAcceptedSize(float r1, float r2) {
            this.qh = r1;
            this.kj = r2;
            return this;
        }

        public Builder setExt(String r1) {
            this.vA = r1;
            return this;
        }

        public Builder setImageAcceptedSize(int r1, int r2) {
            this.icD = r1;
            this.vG = r2;
            return this;
        }

        public Builder setIsAutoPlay(boolean r1) {
            this.zM = r1;
            return this;
        }

        public Builder setLinkId(String r1) {
            this.OT = r1;
            return this;
        }

        public Builder setMediaExtra(String r1) {
            this.so = r1;
            return this;
        }

        public Builder setNativeAdType(int r1) {
            this.Wyp = r1;
            return this;
        }

        public Builder setNetworkExtrasBundle(Bundle r1) {
            this.rCZ = r1;
            return this;
        }

        public Builder setRequestExtraMap(Map<String, Object> r1) {
            this.uc = r1;
            return this;
        }

        @Deprecated
        public Builder setRewardAmount(int r1) {
            return this;
        }

        @Deprecated
        public Builder setRewardName(String r1) {
            return this;
        }

        @Deprecated
        public Builder setSupportDeepLink(boolean r1) {
            return this;
        }

        public Builder setUserData(String r1) {
            this.cR = r1;
            return this;
        }

        public Builder setUserID(String r1) {
            this.Mxy = r1;
            return this;
        }

        public Builder withBid(String r2) {
            if (TextUtils.isEmpty(r2) == false) goto L6;
            return this;
        L6:
            if (Ju.Jd() == false) goto L8;
            icD.pvs(r2);
        L8:
            this.IP = r2;
            return this;
        }
    }

    private AdSlot() {
        this.Ju = true;
    }

    /* synthetic */ AdSlot(AnonymousClass1 r1) {
        this();
    }

    static /* synthetic */ int Jd(AdSlot r0, int r1) {
        r0.Mxy = r1;
        return r1;
    }

    static /* synthetic */ String Jd(AdSlot r0, String r1) {
        r0.qh = r1;
        return r1;
    }

    static /* synthetic */ String Mxy(AdSlot r0, String r1) {
        r0.zM = r1;
        return r1;
    }

    static /* synthetic */ int NB(AdSlot r0, int r1) {
        r0.kj = r1;
        return r1;
    }

    static /* synthetic */ String NB(AdSlot r0, String r1) {
        r0.bNS = r1;
        return r1;
    }

    static /* synthetic */ String Wyp(AdSlot r0, String r1) {
        r0.dX = r1;
        return r1;
    }

    public static int getPosition(int r2) {
        if (r2 != 1) goto L5;
        return 2;
    L5:
        if (r2 != 2) goto L7;
        return 4;
    L7:
        if (r2 == 3) goto L14;
        if (r2 != 4) goto L10;
        return 5;
    L10:
        if (r2 != 7) goto L12;
        return 5;
    L12:
        if (r2 == 8) goto L20;
        return 3;
    L20:
        return 5;
    L14:
        return 5;
    }

    public static AdSlot getSlot(JSONObject r11) {
        if (r11 != null) goto L5;
        return null;
    L5:
        Builder r2 = new Builder();
        int r3 = r11.optInt("mImgAcceptedWidth", 640);     // Catch: Exception -> L9
        int r4 = r11.optInt("mImgAcceptedHeight", 320);     // Catch: Exception -> L9
        double r8 = r11.optDouble("mExpressViewAcceptedWidth", 0.0d);     // Catch: Exception -> L9
        double r5 = r11.optDouble("mExpressViewAcceptedHeight", 0.0d);     // Catch: Exception -> L9
        r2.setCodeId(r11.optString("mCodeId", null));     // Catch: Exception -> L9
        r2.setAdCount(r11.optInt("mAdCount", 1));     // Catch: Exception -> L9
        r2.setIsAutoPlay(r11.optBoolean("mIsAutoPlay"));     // Catch: Exception -> L9
        r2.setImageAcceptedSize(r3, r4);     // Catch: Exception -> L9
        r2.setExpressViewAcceptedSize(Double.valueOf(r8).floatValue(), Double.valueOf(r5).floatValue());     // Catch: Exception -> L9
        r2.setSupportDeepLink(r11.optBoolean("mSupportDeepLink", false));     // Catch: Exception -> L9
        r2.setRewardName(r11.optString("mRewardName", null));     // Catch: Exception -> L9
        r2.setRewardAmount(r11.optInt("mRewardAmount"));     // Catch: Exception -> L9
        r2.setMediaExtra(r11.optString("mMediaExtra", null));     // Catch: Exception -> L9
        r2.setUserID(r11.optString("mUserID", null));     // Catch: Exception -> L9
        r2.setNativeAdType(r11.optInt("mNativeAdType"));     // Catch: Exception -> L9
        r2.isExpressAd(r11.optBoolean("mIsExpressAd"));     // Catch: Exception -> L9
        r2.withBid(r11.optString("mBidAdm"));     // Catch: Exception -> L9
        r2.setAdId(r11.optString("mAdId"));     // Catch: Exception -> L9
        r2.setCreativeId(r11.optString("mCreativeId"));     // Catch: Exception -> L9
        r2.setExt(r11.optString("mExt"));     // Catch: Exception -> L9
        r2.setMediaExtra(r11.optString("mMediaExtra"));     // Catch: Exception -> L9
    L7:
        AdSlot r0 = r2.build();
        r0.setDurationSlotType(r11.optInt("mDurationSlotType"));
        return r0;
    }

    static /* synthetic */ float icD(AdSlot r0, float r1) {
        r0.NB = r1;
        return r1;
    }

    static /* synthetic */ int icD(AdSlot r0, int r1) {
        r0.icD = r1;
        return r1;
    }

    static /* synthetic */ String icD(AdSlot r0, String r1) {
        r0.so = r1;
        return r1;
    }

    static /* synthetic */ boolean icD(AdSlot r0, boolean r1) {
        r0.Ju = r1;
        return r1;
    }

    static /* synthetic */ float pvs(AdSlot r0, float r1) {
        r0.Jd = r1;
        return r1;
    }

    static /* synthetic */ int pvs(AdSlot r0, int r1) {
        r0.sUS = r1;
        return r1;
    }

    static /* synthetic */ String pvs(AdSlot r0, String r1) {
        r0.pvs = r1;
        return r1;
    }

    static /* synthetic */ Map pvs(AdSlot r0, Map r1) {
        r0.CvL = r1;
        return r1;
    }

    static /* synthetic */ boolean pvs(AdSlot r0, boolean r1) {
        r0.yiw = r1;
        return r1;
    }

    static /* synthetic */ int sUS(AdSlot r0, int r1) {
        r0.ny = r1;
        return r1;
    }

    static /* synthetic */ String sUS(AdSlot r0, String r1) {
        r0.mnm = r1;
        return r1;
    }

    static /* synthetic */ String so(AdSlot r0, String r1) {
        r0.cR = r1;
        return r1;
    }

    static /* synthetic */ int vG(AdSlot r0, int r1) {
        r0.vG = r1;
        return r1;
    }

    static /* synthetic */ String vG(AdSlot r0, String r1) {
        r0.Wyp = r1;
        return r1;
    }

    static /* synthetic */ boolean vG(AdSlot r0, boolean r1) {
        r0.IP = r1;
        return r1;
    }

    static /* synthetic */ String yiw(AdSlot r0, String r1) {
        r0.vA = r1;
        return r1;
    }

    public int getAdCount() {
        return this.sUS;
    }

    public String getAdId() {
        return this.mnm;
    }

    public String getBidAdm() {
        return this.bNS;
    }

    public JSONArray getBiddingTokens() {
        return this.ZhG;
    }

    public String getCodeId() {
        return this.pvs;
    }

    public String getCreativeId() {
        return this.vA;
    }

    public int getDurationSlotType() {
        return this.ny;
    }

    public float getExpressViewAcceptedHeight() {
        return this.NB;
    }

    public float getExpressViewAcceptedWidth() {
        return this.Jd;
    }

    public String getExt() {
        return this.cR;
    }

    public int getImgAcceptedHeight() {
        return this.vG;
    }

    public int getImgAcceptedWidth() {
        return this.icD;
    }

    public int getIsRotateBanner() {
        return this.uc;
    }

    public String getLinkId() {
        return this.dX;
    }

    public String getMediaExtra() {
        return this.Wyp;
    }

    public int getNativeAdType() {
        return this.kj;
    }

    public Bundle getNetworkExtrasBundle() {
        return this.dyT;
    }

    @Nullable
    public Map<String, Object> getRequestExtraMap() {
        return this.CvL;
    }

    @Deprecated
    public int getRewardAmount() {
        return this.Mxy;
    }

    @Deprecated
    public String getRewardName() {
        return this.so;
    }

    public int getRotateOrder() {
        return this.OT;
    }

    public int getRotateTime() {
        return this.rCZ;
    }

    public String getUserData() {
        return this.zM;
    }

    public String getUserID() {
        return this.qh;
    }

    public boolean isAutoPlay() {
        return this.Ju;
    }

    public boolean isExpressAd() {
        return this.IP;
    }

    public boolean isSupportDeepLink() {
        return this.yiw;
    }

    public void setAdCount(int r1) {
        this.sUS = r1;
    }

    public void setBiddingTokens(JSONArray r1) {
        this.ZhG = r1;
    }

    public void setDurationSlotType(int r1) {
        this.ny = r1;
    }

    public void setIsRotateBanner(int r1) {
        this.uc = r1;
    }

    public void setNativeAdType(int r1) {
        this.kj = r1;
    }

    public void setRotateOrder(int r1) {
        this.OT = r1;
    }

    public void setRotateTime(int r1) {
        this.rCZ = r1;
    }

    public void setUserData(String r1) {
        this.zM = r1;
    }

    public JSONObject toJsonObj() {
        JSONObject r0 = new JSONObject();
        r0.put("mCodeId", this.pvs);     // Catch: Exception -> L5
        r0.put("mAdCount", this.sUS);     // Catch: Exception -> L5
        r0.put("mIsAutoPlay", this.Ju);     // Catch: Exception -> L5
        r0.put("mImgAcceptedWidth", this.icD);     // Catch: Exception -> L5
        r0.put("mImgAcceptedHeight", this.vG);     // Catch: Exception -> L5
        r0.put("mExpressViewAcceptedWidth", this.Jd);     // Catch: Exception -> L5
        r0.put("mExpressViewAcceptedHeight", this.NB);     // Catch: Exception -> L5
        r0.put("mSupportDeepLink", this.yiw);     // Catch: Exception -> L5
        r0.put("mRewardName", this.so);     // Catch: Exception -> L5
        r0.put("mRewardAmount", this.Mxy);     // Catch: Exception -> L5
        r0.put("mMediaExtra", this.Wyp);     // Catch: Exception -> L5
        r0.put("mUserID", this.qh);     // Catch: Exception -> L5
        r0.put("mNativeAdType", this.kj);     // Catch: Exception -> L5
        r0.put("mIsExpressAd", this.IP);     // Catch: Exception -> L5
        r0.put("mAdId", this.mnm);     // Catch: Exception -> L5
        r0.put("mCreativeId", this.vA);     // Catch: Exception -> L5
        r0.put("mExt", this.cR);     // Catch: Exception -> L5
        r0.put("mBidAdm", this.bNS);     // Catch: Exception -> L5
        r0.put("mUserData", this.zM);     // Catch: Exception -> L5
        r0.put("mDurationSlotType", this.ny);     // Catch: Exception -> L5
    L4:
        return r0;
    }

    public String toString() {
        return super.toString();
    }
}
