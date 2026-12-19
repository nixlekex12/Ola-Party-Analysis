package com.tradplus.ads.pushcenter.event;

import android.content.Context;
import android.text.TextUtils;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.pushcenter.event.utils.CPIds;
import java.io.Serializable;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class EventBaseRequest implements Serializable {
    private String ad_id;
    private String asu_id;
    private String campaign_id;
    private String click_id;
    private long createtime;
    private String ct;
    private String ddevice_id;
    private String device_aaid;
    private String device_contype;
    private String device_id;
    private String device_make;
    private String device_model;
    private String device_oaid;
    private String device_os;
    private String device_osv;
    private String device_type;
    private String event_id;
    private String fire_adid;
    private String impression_id;
    private String ip;
    private String iso;
    private String pkg_name;
    private String request_id;
    private String sdk_version;
    private String suuid;
    private int time;

    public EventBaseRequest(Context r1, String r2) {
        initBaseRequest(r1, r2);
    }

    public EventBaseRequest(Context r1, String r2, String r3, String r4, String r5) {
        initIp(r1, r3, r4, r5);
        initBaseRequest(r1, r2);
    }

    public String getAd_id() {
        return this.ad_id;
    }

    public String getAsu_id() {
        return this.asu_id;
    }

    public String getCampaign_id() {
        return this.campaign_id;
    }

    public String getClick_id() {
        return this.click_id;
    }

    public long getCreateTime() {
        return this.createtime;
    }

    public long getCreatetime() {
        return this.createtime;
    }

    public String getCt() {
        return this.ct;
    }

    public String getDdevice_id() {
        return this.ddevice_id;
    }

    public String getDevice_aaid() {
        return this.device_aaid;
    }

    public String getDevice_contype() {
        return this.device_contype;
    }

    public String getDevice_id() {
        return this.device_id;
    }

    public String getDevice_make() {
        return this.device_make;
    }

    public String getDevice_model() {
        return this.device_model;
    }

    public String getDevice_oaid() {
        return this.device_oaid;
    }

    public String getDevice_os() {
        return this.device_os;
    }

    public String getDevice_osv() {
        return this.device_osv;
    }

    public String getDevice_type() {
        return this.device_type;
    }

    public String getEvent_id() {
        return this.event_id;
    }

    public String getFire_adid() {
        return this.fire_adid;
    }

    public String getImpression_id() {
        return this.impression_id;
    }

    public String getIp() {
        return this.ip;
    }

    public String getIso() {
        return this.iso;
    }

    public String getPkg_name() {
        return this.pkg_name;
    }

    public String getRequest_id() {
        return this.request_id;
    }

    public String getSdk_version() {
        return this.sdk_version;
    }

    public String getSuuid() {
        return this.suuid;
    }

    public int getTime() {
        return this.time;
    }

    protected void initBaseRequest(Context r2, String r3) {
        TPDataManager r4 = TPDataManager.getInstance();
        this.device_id = r4.getUuId();
        this.ddevice_id = r4.getGaidValue();
        this.device_aaid = r4.getGaidValue();
        this.device_oaid = r4.getOaidValue();
        if (TextUtils.isEmpty(this.device_aaid) == false) goto L5;
        this.fire_adid = r4.getAmazonAdId();
    L5:
        this.event_id = r3;
        this.ip = r4.getIp();
        this.iso = r4.getIsoCountryCode();
        this.pkg_name = r4.getAppPackageName();
        this.sdk_version = r4.getSdkVersion();
        this.suuid = UUID.randomUUID().toString();
        this.device_os = "1";
        this.device_contype = String.valueOf(r4.getDeviceCounByType());
        this.device_make = r4.getBrand();
        this.device_model = r4.getModel();
        this.device_osv = r4.getDeviceOsVersion();
        this.device_type = r4.getDeviceType();
        long r5 = System.currentTimeMillis();
        this.createtime = r5;
        this.ct = String.valueOf(r5);
    }

    protected void initIp(Context r1, String r2, String r3, String r4) {
        TPDataManager.getInstance().setIp(r2);
        TPDataManager.getInstance().setIso(r4);
        this.asu_id = r3;
    }

    public void setAd_id(String r1) {
        this.ad_id = r1;
    }

    public void setAsu_id(String r1) {
        this.asu_id = r1;
        setIds();
    }

    public void setCampaign_id(String r1) {
        this.campaign_id = r1;
    }

    public void setClick_id(String r1) {
        this.click_id = r1;
    }

    public void setCreateTime(long r1) {
        this.createtime = r1;
    }

    public void setCreatetime(long r1) {
        this.createtime = r1;
    }

    public void setCt(String r1) {
        this.ct = r1;
    }

    public void setDdevice_id(String r1) {
        this.ddevice_id = r1;
    }

    public void setDevice_aaid(String r1) {
        this.device_aaid = r1;
    }

    public void setDevice_contype(String r1) {
        this.device_contype = r1;
    }

    public void setDevice_id(String r1) {
        this.device_id = r1;
    }

    public void setDevice_make(String r1) {
        this.device_make = r1;
    }

    public void setDevice_model(String r1) {
        this.device_model = r1;
    }

    public void setDevice_oaid(String r1) {
        this.device_oaid = r1;
    }

    public void setDevice_os(String r1) {
        this.device_os = r1;
    }

    public void setDevice_osv(String r1) {
        this.device_osv = r1;
    }

    public void setDevice_type(String r1) {
        this.device_type = r1;
    }

    public void setEvent_id(String r1) {
        this.event_id = this.event_id;
    }

    public void setFire_adid(String r1) {
        this.fire_adid = r1;
    }

    public void setIds() {
        CPIds r0 = TPDataManager.getInstance().getIds(this.asu_id);
        if (r0 == null) goto L6;
        this.request_id = r0.getRequest_id();
        this.impression_id = r0.getImpression_id();
        this.click_id = r0.getClick_id();
        return;
    }

    public void setImpression_id(String r1) {
        this.impression_id = r1;
    }

    public void setIp(String r1) {
        this.ip = r1;
    }

    public void setIso(String r1) {
        this.iso = r1;
    }

    public void setPkg_name(String r1) {
        this.pkg_name = r1;
    }

    public void setRequest_id(String r1) {
        this.request_id = r1;
    }

    public void setSdk_version(String r1) {
        this.sdk_version = r1;
    }

    public void setSuuid(String r1) {
        this.suuid = r1;
    }

    public void setTime(int r1) {
        this.time = r1;
    }
}
