package com.tradplus.ads.pushcenter.reqeust;

import android.content.Context;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class ShowRequest extends ShowStartRequest {
    private String PID;
    private String adsource;
    private int apid;
    private String as;
    private String asu;
    private String ec;
    private String ecpm;
    private String ecpmCny;
    private String emsg;
    private String requestId;
    private String scid;

    public ShowRequest(Context r1, String r2) {
        super(r1, r2);
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.ShowStartRequest
    public String getAdsource() {
        return this.adsource;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.ShowStartRequest
    public int getApid() {
        return this.apid;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.ShowStartRequest
    public String getAs() {
        return this.as;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.ShowStartRequest
    public String getAsu() {
        return this.asu;
    }

    public String getEc() {
        return this.ec;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.ShowStartRequest
    public String getEcpm() {
        return this.ecpm;
    }

    public String getEcpmCny() {
        return this.ecpmCny;
    }

    public String getEmsg() {
        return this.emsg;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.ShowStartRequest
    public String getPID() {
        return this.PID;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.ShowStartRequest
    public String getRequestId() {
        return this.requestId;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.ShowStartRequest
    public String getScid() {
        return this.scid;
    }

    public void resetUUID() {
        setSuuid(UUID.randomUUID().toString());
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.ShowStartRequest
    public void setAdsource(String r1) {
        this.adsource = r1;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.ShowStartRequest
    public void setApid(int r1) {
        this.apid = r1;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.ShowStartRequest
    public void setAs(String r1) {
        this.as = r1;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.ShowStartRequest
    public void setAsu(String r1) {
        this.asu = r1;
    }

    public void setEc(String r1) {
        this.ec = r1;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.ShowStartRequest
    public void setEcpm(String r1) {
        this.ecpm = r1;
    }

    public void setEcpmCny(String r1) {
        this.ecpmCny = r1;
    }

    public void setEmsg(String r1) {
        this.emsg = r1;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.ShowStartRequest
    public void setPID(String r1) {
        this.PID = r1;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.ShowStartRequest
    public void setRequestId(String r1) {
        this.requestId = r1;
    }

    @Override // com.tradplus.ads.pushcenter.reqeust.ShowStartRequest
    public void setScid(String r1) {
        this.scid = r1;
    }
}
