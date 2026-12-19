package com.tradplus.ads.pushcenter.event.request;

/* JADX INFO: loaded from: classes4.dex */
public class SimplifyUvaEvent extends SimplifyEvent {
    private String eid;
    private float uva_ecpm;

    public SimplifyUvaEvent() {
    }

    public SimplifyUvaEvent(String r1) {
        this.eid = r1;
        setCustomMap();
    }

    @Override // com.tradplus.ads.pushcenter.event.request.SimplifyEvent
    public String getEid() {
        return this.eid;
    }

    public float getUva_ecpm() {
        return this.uva_ecpm;
    }

    @Override // com.tradplus.ads.pushcenter.event.request.SimplifyEvent
    public void setEid(String r1) {
        this.eid = r1;
    }

    public void setUva_ecpm(float r1) {
        this.uva_ecpm = r1;
    }
}
