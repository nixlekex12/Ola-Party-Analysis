package com.tradplus.ads.pushcenter.reqeust;

import android.content.Context;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class VideoCloseRequest extends VideoRequest {
    private String PID;
    private String adsource;
    private String as;
    private String asu;
    private String ic;
    private String pr;
    private String pt;
    private String requestId;
    private String scid;
    private String tt;

    public VideoCloseRequest(Context r1, String r2) {
        super(r1, r2);
        setSuuid(UUID.randomUUID().toString());
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.VideoRequest
    public String getAdsource() {
        return this.adsource;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.VideoRequest
    public String getAs() {
        return this.as;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.VideoRequest
    public String getAsu() {
        return this.asu;
    }

    public String getIc() {
        return this.ic;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.VideoRequest
    public String getPID() {
        return this.PID;
    }

    public String getPr() {
        return this.pr;
    }

    public String getPt() {
        return this.pt;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.VideoRequest
    public String getRequestId() {
        return this.requestId;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.VideoRequest
    public String getScid() {
        return this.scid;
    }

    public String getTt() {
        return this.tt;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.VideoRequest
    public void setAdsource(String r1) {
        this.adsource = r1;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.VideoRequest
    public void setAs(String r1) {
        this.as = r1;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.VideoRequest
    public void setAsu(String r1) {
        this.asu = r1;
    }

    public void setIc(String r1) {
        this.ic = r1;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.VideoRequest
    public void setPID(String r1) {
        this.PID = r1;
    }

    public void setPr(String r1) {
        this.pr = r1;
    }

    public void setPt(String r1) {
        this.pt = r1;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.VideoRequest
    public void setRequestId(String r1) {
        this.requestId = r1;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.VideoRequest
    public void setScid(String r1) {
        this.scid = r1;
    }

    public void setTt(String r1) {
        this.tt = r1;
    }
}
