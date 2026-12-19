package com.tradplus.ads.pushcenter.reqeust;

import android.content.Context;
import android.text.TextUtils;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.util.SegmentUtils;
import com.tradplus.ads.pushcenter.event.utils.SegmentIds;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class BaseRequest implements Serializable {
    private String appId;
    private String app_ver;
    private String bucket_id;
    private String channel;
    private long createtime;
    private String ct;
    private String custom_data;
    private String ddid;
    private String device_aaid;
    private String device_contype;
    private String device_gaid;
    private String device_make;
    private String device_oaid;
    private String device_osv;
    private String device_ram;
    private String device_type;
    private String did;
    private String eid;
    private String fire_adid;
    private String iso;
    private String luid;
    private String os;
    private String p;
    private String segment_id;
    private String sub_channel;
    private String suuid;
    private int time;
    private String tpguid;
    private String user_age;
    private String user_gender;
    private String user_id;
    private String uva_ecpm_range;
    private String v;

    public BaseRequest() {
    }

    public BaseRequest(Context r1, String r2) {
        initBaseRequest(r1, r2);
    }

    private void setCustomMap() {
        HashMap r0 = new HashMap();
        Map<String, String> r1 = SegmentUtils.customMap;
        if (r1 == null) goto L5;
        r0.putAll(r1);
    L5:
        int r2 = 0;
    L6:
        String[] r3 = SegmentUtils.fieldProtection;
        if (r2 >= r3.length) goto L12;
        if (r0.get(r3[r2]) == null) goto L11;
        r0.remove(SegmentUtils.fieldProtection[r2]);
    L11:
        r2 = r2 + 1;
        goto L6
    L12:
        setUser_id((String) r0.get("user_id"));
        setUser_age((String) r0.get("user_age"));
        setUser_gender((String) r0.get("user_gender"));
        setChannel((String) r0.get("channel"));
        setSub_channel((String) r0.get("sub_channel"));
        setCustom_data((String) r0.get("custom_data"));
    }

    private void setCustomPlacementMap() {
        HashMap r0 = new HashMap();
        Map<String, String> r1 = SegmentUtils.customMap;
        if (r1 == null) goto L6;
        r0.putAll(r1);
    L6:
        if (TextUtils.isEmpty(this.luid) == true) goto L12;
        Map<String, Map<String, String>> r2 = SegmentUtils.customPlacementMap;
        if (r2 == null) goto L12;
        if (r2.get(this.luid) == null) goto L12;
        r0.putAll(SegmentUtils.customPlacementMap.get(this.luid));
    L12:
        int r3 = 0;
    L13:
        String[] r4 = SegmentUtils.fieldProtection;
        if (r3 >= r4.length) goto L19;
        if (r0.get(r4[r3]) == null) goto L18;
        r0.remove(SegmentUtils.fieldProtection[r3]);
    L18:
        r3 = r3 + 1;
        goto L13
    L19:
        setUser_id((String) r0.get("user_id"));
        setUser_age((String) r0.get("user_age"));
        setUser_gender((String) r0.get("user_gender"));
        setChannel((String) r0.get("channel"));
        setSub_channel((String) r0.get("sub_channel"));
        if (r0.get("custom_data") == null) goto L26;
        setCustom_data((String) r0.get("custom_data"));
        return;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getApp_ver() {
        return this.app_ver;
    }

    public String getBucket_id() {
        return this.bucket_id;
    }

    public String getChannel() {
        return this.channel;
    }

    public long getCreateTime() {
        return this.createtime;
    }

    public String getCt() {
        return this.ct;
    }

    public String getCustom_data() {
        return this.custom_data;
    }

    public String getDdid() {
        return this.ddid;
    }

    public String getDevice_aaid() {
        return this.device_aaid;
    }

    public String getDevice_contype() {
        return this.device_contype;
    }

    public String getDevice_gaid() {
        return this.device_gaid;
    }

    public String getDevice_make() {
        return this.device_make;
    }

    public String getDevice_oaid() {
        return this.device_oaid;
    }

    public String getDevice_osv() {
        return this.device_osv;
    }

    public String getDevice_ram() {
        return this.device_ram;
    }

    public String getDevice_type() {
        return this.device_type;
    }

    public String getDid() {
        return this.did;
    }

    public String getEid() {
        return this.eid;
    }

    public String getFire_adid() {
        return this.fire_adid;
    }

    public String getIso() {
        return this.iso;
    }

    public String getLuid() {
        return this.luid;
    }

    public String getOs() {
        return this.os;
    }

    public String getP() {
        return this.p;
    }

    public String getSegment_id() {
        return this.segment_id;
    }

    public String getSub_channel() {
        return this.sub_channel;
    }

    public String getSuuid() {
        return this.suuid;
    }

    public int getTime() {
        return this.time;
    }

    public String getTpguid() {
        return this.tpguid;
    }

    public String getUser_age() {
        return this.user_age;
    }

    public String getUser_gender() {
        return this.user_gender;
    }

    public String getUser_id() {
        return this.user_id;
    }

    public String getUva_ecpm_range() {
        return this.uva_ecpm_range;
    }

    public String getV() {
        return this.v;
    }

    protected void initBaseRequest(Context r5, String r6) {
        TPDataManager r7 = TPDataManager.getInstance();
        this.did = r7.getUuId();
        if (r6.equals("100") == false) goto L5;
    L10:
        this.ddid = "";
    L11:
        this.eid = r6;
        this.iso = r7.getIsoCountryCode();
        this.p = r7.getAppPackageName();
        this.v = r7.getSdkVersion();
        this.suuid = UUID.randomUUID().toString();
        this.os = "1";
        this.appId = TradPlus.getAppId();
        long r2 = System.currentTimeMillis();
        this.createtime = r2;
        this.ct = String.valueOf(r2);
        setApp_ver(r7.getAppVersion());
        setDevice_osv(r7.getDeviceOsVersion());
        setDevice_type(r7.getDeviceType());
        setDevice_make(TPDataManager.getInstance().getBrand());
        setDevice_contype(r7.getDeviceCounByType() + "");
        setDevice_ram(r7.getRam());
        setTpguid(r7.getTpGuid());
        setCustomMap();
        return;
    L5:
        if (r6.equals("200") == true) goto L10;
        this.ddid = r7.getGaidValue();
        this.device_aaid = r7.getGaidValue();
        this.device_oaid = r7.getOaidValue();
        this.device_gaid = r7.getGaidValue();
        if (TextUtils.isEmpty(this.device_aaid) == false) goto L11;
        this.fire_adid = r7.getAmazonAdId();
        goto L11
    }

    public void setAppId(String r1) {
        this.appId = r1;
    }

    public void setApp_ver(String r1) {
        this.app_ver = r1;
    }

    public void setBucket_id(String r1) {
        this.bucket_id = r1;
    }

    public void setChannel(String r1) {
        this.channel = r1;
    }

    public void setCreateTime(long r1) {
        this.createtime = r1;
    }

    public void setCt(String r1) {
        this.ct = r1;
    }

    public void setCustom_data(String r1) {
        this.custom_data = r1;
    }

    public void setDdid(String r1) {
        this.ddid = r1;
    }

    public void setDevice_aaid(String r1) {
        this.device_aaid = r1;
    }

    public void setDevice_contype(String r1) {
        this.device_contype = r1;
    }

    public void setDevice_gaid(String r1) {
        this.device_gaid = r1;
    }

    public void setDevice_make(String r1) {
        this.device_make = r1;
    }

    public void setDevice_oaid(String r1) {
        this.device_oaid = r1;
    }

    public void setDevice_osv(String r1) {
        this.device_osv = r1;
    }

    public void setDevice_ram(String r1) {
        this.device_ram = r1;
    }

    public void setDevice_type(String r1) {
        this.device_type = r1;
    }

    public void setDid(String r1) {
        this.did = r1;
    }

    public void setEid(String r1) {
        this.eid = r1;
    }

    public void setFire_adid(String r1) {
        this.fire_adid = r1;
    }

    public void setIso(String r1) {
        this.iso = r1;
    }

    public void setLuid(String r3) {
        SegmentIds r0 = TPDataManager.getInstance().getSegmentIds(r3);
        if (r0 == null) goto L5;
        setBucket_id(r0.getBucket_id());
        setSegment_id(r0.getSegment_id());
    L5:
        this.luid = r3;
        setCustomPlacementMap();
    }

    public void setOs(String r1) {
        this.os = r1;
    }

    public void setP(String r1) {
        this.p = r1;
    }

    public void setSegment_id(String r1) {
        this.segment_id = r1;
    }

    public void setSub_channel(String r1) {
        this.sub_channel = r1;
    }

    public void setSuuid(String r1) {
        this.suuid = r1;
    }

    public void setTime(int r1) {
        this.time = r1;
    }

    public void setTpguid(String r1) {
        this.tpguid = r1;
    }

    public void setUser_age(String r1) {
        this.user_age = r1;
    }

    public void setUser_gender(String r1) {
        this.user_gender = r1;
    }

    public void setUser_id(String r1) {
        this.user_id = r1;
    }

    public void setUva_ecpm_range(String r1) {
        this.uva_ecpm_range = r1;
    }

    public void setV(String r1) {
        this.v = r1;
    }
}
