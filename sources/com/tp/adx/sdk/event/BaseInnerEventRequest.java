package com.tp.adx.sdk.event;

import android.content.Context;
import android.text.TextUtils;
import com.tp.adx.common.m;
import com.tp.adx.sdk.bean.TPPayloadInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class BaseInnerEventRequest implements Serializable {
    private String adid;
    private int adseat_id;
    private int app_id;
    private int asp_id;
    private String bidid;
    private int bucket_id;
    private String cid;
    private long create_time;
    private String crid;
    private String device_aaid;
    private String device_id;
    private String device_oaid;
    private String device_os;
    private int dsp_account_id;
    private String event_id;
    private String instance_id;
    private String iso;
    private String pkg_name;
    private String req_id;
    private String sdk_version;
    private int segment_id;
    private String suuid;
    private String time;

    public BaseInnerEventRequest(Context r1, String r2, TPPayloadInfo.Ext.Tp r3) {
        initBaseRequest(r1, r2);
        setTpExt(r3);
    }

    public BaseInnerEventRequest(Context r1, String r2, String r3, String r4, TPPayloadInfo.Ext.Tp r5, TPPayloadInfo r6) {
        initBaseRequest(r1, r2);
        this.req_id = r3;
        this.instance_id = r4;
        setTpExt(r5);
        if (r6 == null) goto L19;
        this.bidid = r6.getBidid();
        ArrayList<TPPayloadInfo.SeatBid> r7 = r6.getSeatBid();
        if (r7 != null) goto L7;
        return;
    L7:
        if (r7.size() <= 0) goto L21;
        TPPayloadInfo.SeatBid r8 = r7.get(0);
        if (r8 == null) goto L22;
        ArrayList<TPPayloadInfo.SeatBid.Bid> r9 = r8.getBid();
        if (r9 != null) goto L13;
    L15:
        TPPayloadInfo.SeatBid.BidCn r10 = r8.getBidcn();
        if (r10 == null) goto L23;
        this.adid = r10.getAdid();
        this.cid = r10.getCid();
        return;
    L23:
        return;
    L13:
        if (r9.size() <= 0) goto L15;
        TPPayloadInfo.SeatBid.Bid r11 = r9.get(0);
        this.adid = r11.getAdid();
        this.crid = r11.getCrid();
        this.cid = r11.getCid();
        goto L15
    L22:
        return;
    L21:
        return;
    }

    private void setTpExt(TPPayloadInfo.Ext.Tp r2) {
        if (r2 == null) goto L5;
        this.app_id = r2.getApp_id();
        this.adseat_id = r2.getAdseat_id();
        this.bucket_id = r2.getBucket_id();
        this.segment_id = r2.getSegment_id();
        this.asp_id = r2.getAsp_id();
        this.dsp_account_id = r2.getDsp_account_id();
        return;
    }

    public String getAdid() {
        return this.adid;
    }

    public int getAdseat_id() {
        return this.adseat_id;
    }

    public int getApp_id() {
        return this.app_id;
    }

    public int getAsp_id() {
        return this.asp_id;
    }

    public String getBidid() {
        return this.bidid;
    }

    public int getBucket_id() {
        return this.bucket_id;
    }

    public String getCid() {
        return this.cid;
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public String getCrid() {
        return this.crid;
    }

    public String getDevice_aaid() {
        return this.device_aaid;
    }

    public String getDevice_id() {
        return this.device_id;
    }

    public String getDevice_oaid() {
        return this.device_oaid;
    }

    public String getDevice_os() {
        return this.device_os;
    }

    public int getDsp_account_id() {
        return this.dsp_account_id;
    }

    public String getEvent_id() {
        return this.event_id;
    }

    public String getInstance_id() {
        return this.instance_id;
    }

    public String getIso() {
        return this.iso;
    }

    public String getPkg_name() {
        return this.pkg_name;
    }

    public String getReq_id() {
        return this.req_id;
    }

    public String getSdk_version() {
        return this.sdk_version;
    }

    public int getSegment_id() {
        return this.segment_id;
    }

    public String getSuuid() {
        return this.suuid;
    }

    public String getTime() {
        return this.time;
    }

    public void initBaseRequest(Context r4, String r5) {
        m r6 = m.c();
        this.device_id = r6.k;
        HashMap<String, Boolean> r0 = r6.l;
        String r2 = "";
        if (r0 != null) goto L5;
    L7:
        HashMap<String, Boolean> r1 = r6.l;
        if (r1 == null) goto L13;
        if (r1.containsKey("gaid") == false) goto L13;
    L6:
        String r3 = "";
    L18:
        this.device_aaid = r3;
        HashMap<String, Boolean> r7 = r6.l;
        if (r7 == null) goto L24;
        if (r7.containsKey("device_oaid") == false) goto L24;
    L28:
        this.device_oaid = r2;
        this.event_id = r5;
        this.iso = r6.b;
        this.pkg_name = r6.c;
        this.sdk_version = r6.d;
        this.suuid = UUID.randomUUID().toString();
        this.device_os = "1";
        long r8 = System.currentTimeMillis();
        this.create_time = r8;
        this.time = String.valueOf(r8);
        return;
    L24:
        if (r6.h == true) goto L28;
        if (TextUtils.isEmpty(r6.f) == true) goto L28;
        r2 = r6.f;
    L13:
        if (r6.i == true) goto L15;
        r3 = "";
    L17:
        if (TextUtils.isEmpty(r3) == true) goto L6;
    L15:
        r3 = r6.e;
        goto L17
    L5:
        if (r0.containsKey("gaid") == false) goto L7;
        goto L6
    }

    public void setAdid(String r1) {
        this.adid = r1;
    }

    public void setAdseat_id(int r1) {
        this.adseat_id = r1;
    }

    public void setApp_id(int r1) {
        this.app_id = r1;
    }

    public void setAsp_id(int r1) {
        this.asp_id = r1;
    }

    public void setBidid(String r1) {
        this.bidid = r1;
    }

    public void setBucket_id(int r1) {
        this.bucket_id = r1;
    }

    public void setCid(String r1) {
        this.cid = r1;
    }

    public void setCreate_time(long r1) {
        this.create_time = r1;
    }

    public void setCrid(String r1) {
        this.crid = r1;
    }

    public void setDevice_aaid(String r1) {
        this.device_aaid = r1;
    }

    public void setDevice_id(String r1) {
        this.device_id = r1;
    }

    public void setDevice_oaid(String r1) {
        this.device_oaid = r1;
    }

    public void setDevice_os(String r1) {
        this.device_os = r1;
    }

    public void setDsp_account_id(int r1) {
        this.dsp_account_id = r1;
    }

    public void setEvent_id(String r1) {
        this.event_id = r1;
    }

    public void setInstance_id(String r1) {
        this.instance_id = r1;
    }

    public void setIso(String r1) {
        this.iso = r1;
    }

    public void setPkg_name(String r1) {
        this.pkg_name = r1;
    }

    public void setReq_id(String r1) {
        this.req_id = r1;
    }

    public void setSdk_version(String r1) {
        this.sdk_version = r1;
    }

    public void setSegment_id(int r1) {
        this.segment_id = r1;
    }

    public void setSuuid(String r1) {
        this.suuid = r1;
    }

    public void setTime(String r1) {
        this.time = r1;
    }
}
