package com.tradplus.ads.base.adapter.nativead;

import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPNativeAdView {
    private float AspectRatio;
    private String SponsoredLabel;
    private Object adChoiceView;
    private String advertiserName;
    private View appDownloadButton;
    private String appName;
    private AppNativeInfo appNativeInfo;
    private String authorName;
    private List<Object> dislikeReason;
    private String huaweiAdInfoKey;
    private Integer huaweiAdInfoSeq;
    private String huaweiAdInfoValue;
    private String lastUpdateTime;
    private Drawable mAdChoiceImage;
    private String mAdChoiceUrl;
    private String mAdSource;
    private String mCallToAction;
    private String mClickUrl;
    private Drawable mIconImage;
    private String mIconImageUrl;
    private View mIconView;
    private Drawable mMainImage;
    private String mMainImageUrl;
    private View mMediaView;
    private String mNativeAdSocialContext;
    private Double mStarRating;
    private String mSubTitle;
    private String mTitle;
    private String mVideoUrl;
    private Map<String, Object> networkhashMap;
    private long packageSizeBytes;
    private String permissionsUrl;
    private List<Object> picObject;
    private List<String> picUrls;
    private String privacyAgreement;
    private String versionName;

    public static class AppNativeInfo {
        String appDetailUrl;
        String appName;
        String appPermissionUrl;
        String appPrivacyUrl;
        String appVrsion;
        String authorName;

        public AppNativeInfo() {
        }

        public String getAppDetailUrl() {
            return this.appDetailUrl;
        }

        public String getAppName() {
            return this.appName;
        }

        public String getAppPermissionUrl() {
            return this.appPermissionUrl;
        }

        public String getAppPrivacyUrl() {
            return this.appPrivacyUrl;
        }

        public String getAppVrsion() {
            return this.appVrsion;
        }

        public String getAuthorName() {
            return this.authorName;
        }

        public void setAppDetailUrl(String r1) {
            this.appDetailUrl = r1;
        }

        public void setAppName(String r1) {
            this.appName = r1;
        }

        public void setAppPermissionUrl(String r1) {
            this.appPermissionUrl = r1;
        }

        public void setAppPrivacyUrl(String r1) {
            this.appPrivacyUrl = r1;
        }

        public void setAppVrsion(String r1) {
            this.appVrsion = r1;
        }

        public void setAuthorName(String r1) {
            this.authorName = r1;
        }

        public String toString() {
            return "AppNativeInfo{appName='" + this.appName + "', authorName='" + this.authorName + "', appVrsion='" + this.appVrsion + "', appPermissionUrl='" + this.appPermissionUrl + "', appPrivacyUrl='" + this.appPrivacyUrl + "', appDetailUrl='" + this.appDetailUrl + "'}";
        }
    }

    public TPNativeAdView() {
        this.mStarRating = Double.valueOf(0.0d);
    }

    public Drawable getAdChoiceImage() {
        return this.mAdChoiceImage;
    }

    public String getAdChoiceUrl() {
        return this.mAdChoiceUrl;
    }

    public Object getAdChoiceView() {
        return this.adChoiceView;
    }

    public String getAdSource() {
        return this.mAdSource;
    }

    public String getAdvertiserName() {
        return this.advertiserName;
    }

    public View getAppDownloadButton() {
        return this.appDownloadButton;
    }

    public String getAppName() {
        return this.appName;
    }

    public AppNativeInfo getAppNativeInfo() {
        return this.appNativeInfo;
    }

    public float getAspectRatio() {
        return this.AspectRatio;
    }

    public String getAuthorName() {
        return this.authorName;
    }

    public String getCallToAction() {
        return this.mCallToAction;
    }

    public String getClickUrl() {
        return this.mClickUrl;
    }

    public List<Object> getDislikeReason() {
        return this.dislikeReason;
    }

    public String getHuaweiAdInfoKey() {
        return this.huaweiAdInfoKey;
    }

    public Integer getHuaweiAdInfoSeq() {
        return this.huaweiAdInfoSeq;
    }

    public String getHuaweiAdInfoValue() {
        return this.huaweiAdInfoValue;
    }

    public Drawable getIconImage() {
        return this.mIconImage;
    }

    public String getIconImageUrl() {
        return this.mIconImageUrl;
    }

    public View getIconView() {
        return this.mIconView;
    }

    public String getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public Drawable getMainImage() {
        return this.mMainImage;
    }

    public String getMainImageUrl() {
        return this.mMainImageUrl;
    }

    public View getMediaView() {
        return this.mMediaView;
    }

    public String getNativeAdSocialContext() {
        return this.mNativeAdSocialContext;
    }

    public Map<String, Object> getNetworkhashMap() {
        return this.networkhashMap;
    }

    public long getPackageSizeBytes() {
        return this.packageSizeBytes;
    }

    public String getPermissionsUrl() {
        return this.permissionsUrl;
    }

    public List<Object> getPicObject() {
        return this.picObject;
    }

    public List<String> getPicUrls() {
        return this.picUrls;
    }

    public String getPrivacyAgreement() {
        return this.privacyAgreement;
    }

    public String getSponsoredLabel() {
        return this.SponsoredLabel;
    }

    public Double getStarRating() {
        return this.mStarRating;
    }

    public String getSubTitle() {
        return this.mSubTitle;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public String getVideoUrl() {
        return this.mVideoUrl;
    }

    public void setAdChoiceImage(Drawable r1) {
        this.mAdChoiceImage = r1;
    }

    public final void setAdChoiceUrl(String r1) {
        this.mAdChoiceUrl = r1;
    }

    public void setAdChoiceView(Object r1) {
        this.adChoiceView = r1;
    }

    public final void setAdSource(String r1) {
        this.mAdSource = r1;
    }

    public void setAdvertiserName(String r1) {
        this.advertiserName = r1;
    }

    public void setAppDownloadButton(View r1) {
        this.appDownloadButton = r1;
    }

    public void setAppName(String r1) {
        this.appName = r1;
    }

    public void setAppNativeInfo(AppNativeInfo r1) {
        this.appNativeInfo = r1;
    }

    public void setAspectRatio(float r1) {
        this.AspectRatio = r1;
    }

    public void setAuthorName(String r1) {
        this.authorName = r1;
    }

    public final void setCallToAction(String r1) {
        this.mCallToAction = r1;
    }

    public final void setClickUrl(String r1) {
        this.mClickUrl = r1;
    }

    public void setDislikeReason(List<Object> r1) {
        this.dislikeReason = r1;
    }

    public void setHuaweiAdInfoKey(String r1) {
        this.huaweiAdInfoKey = r1;
    }

    public void setHuaweiAdInfoSeq(Integer r1) {
        this.huaweiAdInfoSeq = r1;
    }

    public void setHuaweiAdInfoValue(String r1) {
        this.huaweiAdInfoValue = r1;
    }

    public void setIconImage(Drawable r1) {
        this.mIconImage = r1;
    }

    public final void setIconImageUrl(String r1) {
        this.mIconImageUrl = r1;
    }

    public void setIconView(View r1) {
        this.mIconView = r1;
    }

    public void setLastUpdateTime(String r1) {
        this.lastUpdateTime = r1;
    }

    public void setMainImage(Drawable r1) {
        this.mMainImage = r1;
    }

    public final void setMainImageUrl(String r1) {
        this.mMainImageUrl = r1;
    }

    public void setMediaView(View r1) {
        this.mMediaView = r1;
    }

    public void setNativeAdSocialContext(String r1) {
        this.mNativeAdSocialContext = r1;
    }

    public void setNetworkhashMap(Map<String, Object> r1) {
        this.networkhashMap = r1;
    }

    public void setPackageSizeBytes(long r1) {
        this.packageSizeBytes = r1;
    }

    public void setPermissionsUrl(String r1) {
        this.permissionsUrl = r1;
    }

    public void setPicObject(List<Object> r1) {
        this.picObject = r1;
    }

    public void setPicUrls(List<String> r1) {
        this.picUrls = r1;
    }

    public void setPrivacyAgreement(String r1) {
        this.privacyAgreement = r1;
    }

    public void setSponsoredLabel(String r1) {
        this.SponsoredLabel = r1;
    }

    public final void setStarRating(Double r1) {
        this.mStarRating = r1;
    }

    public final void setSubTitle(String r1) {
        this.mSubTitle = r1;
    }

    public final void setTitle(String r1) {
        this.mTitle = r1;
    }

    public void setVersionName(String r1) {
        this.versionName = r1;
    }

    public final void setVideoUrl(String r1) {
        this.mVideoUrl = r1;
    }
}
