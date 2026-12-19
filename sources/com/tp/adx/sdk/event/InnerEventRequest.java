package com.tp.adx.sdk.event;

import android.content.Context;
import com.tp.adx.sdk.bean.TPPayloadInfo;

/* JADX INFO: loaded from: classes4.dex */
public class InnerEventRequest extends BaseInnerEventRequest {
    private String ecpm;
    private int error_code;
    private int intercept_tag;
    private int is_ad_ready;
    private long load_time;
    private String modid;
    private String pageid;
    private float touchx;
    private float touchy;
    private String xcode;
    private String ycode;

    public InnerEventRequest(Context r1, String r2, String r3, String r4, TPPayloadInfo.Ext.Tp r5, TPPayloadInfo r6) {
        super(r1, r2, r3, r4, r5, r6);
    }

    public String getEcpm() {
        return this.ecpm;
    }

    public int getError_code() {
        return this.error_code;
    }

    public int getIntercept_tag() {
        return this.intercept_tag;
    }

    public int getIs_ad_ready() {
        return this.is_ad_ready;
    }

    public long getLoad_time() {
        return this.load_time;
    }

    public String getModid() {
        return this.modid;
    }

    public String getPageid() {
        return this.pageid;
    }

    public float getTouchx() {
        return this.touchx;
    }

    public float getTouchy() {
        return this.touchy;
    }

    public String getXcode() {
        return this.xcode;
    }

    public String getYcode() {
        return this.ycode;
    }

    public void setEcpm(String r1) {
        this.ecpm = r1;
    }

    public void setError_code(int r1) {
        this.error_code = r1;
    }

    public void setIntercept_tag(int r1) {
        this.intercept_tag = r1;
    }

    public void setIs_ad_ready(int r1) {
        this.is_ad_ready = r1;
    }

    public void setLoad_time(long r1) {
        this.load_time = r1;
    }

    public void setModid(String r1) {
        this.modid = r1;
    }

    public void setPageid(String r1) {
        this.pageid = r1;
    }

    public void setTouchx(float r1) {
        this.touchx = r1;
    }

    public void setTouchy(float r1) {
        this.touchy = r1;
    }

    public void setXcode(String r1) {
        this.xcode = r1;
    }

    public void setYcode(String r1) {
        this.ycode = r1;
    }
}
