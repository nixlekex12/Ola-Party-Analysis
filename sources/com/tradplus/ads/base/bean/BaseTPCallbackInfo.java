package com.tradplus.ads.base.bean;

import android.text.TextUtils;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.config.ConfigLoadManager;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.serialization.JSON;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class BaseTPCallbackInfo {
    private String adsource_placement_id;
    private String bucket_id;
    private String channel;
    private String device_gaid;
    private String device_oaid;
    private String device_os;
    private String extra;
    private String fire_adid;
    private String ilrd;
    private String package_name;
    private String scene_id;
    private String segment_id;
    private String subchannel;
    private String trans_id;
    private String ts;
    private String unit_id;
    private String user_id;

    public BaseTPCallbackInfo(String r5, TPBaseAdapter r6, TPAdInfo r7) {
        TPDataManager r0 = TPDataManager.getInstance();
        if (r7 == null) goto L5;
        this.ilrd = JSON.toJSONString(r7);
    L5:
        this.unit_id = r5;
        this.device_oaid = r0.getOaidValue();
        String r1 = r0.getGaidValue();
        this.device_gaid = r1;
        if (TextUtils.isEmpty(r1) == false) goto L8;
        this.fire_adid = r0.getAmazonAdId();
    L8:
        this.ts = System.currentTimeMillis() + "";
        this.trans_id = UUID.randomUUID().toString();
        ConfigResponse.WaterfallBean r2 = r6.getWaterfallBean();
        ConfigResponse r8 = ConfigLoadManager.getInstance().getLocalConfigResponse(r5);
        if (r8 == null) goto L11;
        this.bucket_id = r8.getBucket_id();
        this.segment_id = r8.getSegment_id();
    L11:
        setScene_id(r6.getShowSceneId());
        if (r2 == null) goto L14;
        setAdsource_placement_id(r2.getAdsource_placement_id());
    L14:
        this.device_os = "1";
        this.package_name = r0.getAppPackageName();
        this.channel = r7.channel;
        this.subchannel = r7.subChannel;
    }

    public String getAdsource_placement_id() {
        return this.adsource_placement_id;
    }

    public String getBucket_id() {
        return this.bucket_id;
    }

    public String getChannel() {
        return this.channel;
    }

    public String getDevice_gaid() {
        return this.device_gaid;
    }

    public String getDevice_oaid() {
        return this.device_oaid;
    }

    public String getDevice_os() {
        return this.device_os;
    }

    public String getExtra() {
        return this.extra;
    }

    public String getFire_adid() {
        return this.fire_adid;
    }

    public String getIlrd() {
        return this.ilrd;
    }

    public String getPackage_name() {
        return this.package_name;
    }

    public String getScene_id() {
        return this.scene_id;
    }

    public String getSegment_id() {
        return this.segment_id;
    }

    public String getSubchannel() {
        return this.subchannel;
    }

    public String getTrans_id() {
        return this.trans_id;
    }

    public String getTs() {
        return this.ts;
    }

    public String getUnit_id() {
        return this.unit_id;
    }

    public String getUser_id() {
        return this.user_id;
    }

    public void setAdsource_placement_id(String r1) {
        this.adsource_placement_id = r1;
    }

    public void setBucket_id(String r1) {
        this.bucket_id = r1;
    }

    public void setChannel(String r1) {
        this.channel = r1;
    }

    public void setDevice_gaid(String r1) {
        this.device_gaid = r1;
    }

    public void setDevice_oaid(String r1) {
        this.device_oaid = r1;
    }

    public void setDevice_os(String r1) {
        this.device_os = r1;
    }

    public void setExtra(String r1) {
        this.extra = r1;
    }

    public void setFire_adid(String r1) {
        this.fire_adid = r1;
    }

    public void setIlrd(String r1) {
        this.ilrd = r1;
    }

    public void setPackage_name(String r1) {
        this.package_name = r1;
    }

    public void setScene_id(String r1) {
        this.scene_id = r1;
    }

    public void setSegment_id(String r1) {
        this.segment_id = r1;
    }

    public void setSubchannel(String r1) {
        this.subchannel = r1;
    }

    public void setTrans_id(String r1) {
        this.trans_id = r1;
    }

    public void setTs(String r1) {
        this.ts = r1;
    }

    public void setUnit_id(String r1) {
        this.unit_id = r1;
    }

    public void setUser_id(String r1) {
        this.user_id = r1;
    }
}
