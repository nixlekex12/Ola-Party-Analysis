package com.bytedance.sdk.openadsdk.multipro.icD;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    public boolean Jd;
    public long NB;
    public boolean icD;
    public boolean pvs;
    public long sUS;
    public boolean vG;
    public long yiw;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.icD.pvs$pvs, reason: collision with other inner class name */
    public interface InterfaceC0256pvs {
        pvs sUS();
    }

    public pvs() {
    }

    public static pvs pvs(JSONObject r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        pvs r0 = new pvs();
        r0.icD(r3.optBoolean("isCompleted"));
        r0.vG(r3.optBoolean("isFromVideoDetailPage"));
        r0.Jd(r3.optBoolean("isFromDetailPage"));
        r0.pvs(r3.optLong("duration"));
        r0.icD(r3.optLong("totalPlayDuration"));
        r0.vG(r3.optLong("currentPlayPosition"));
        r0.pvs(r3.optBoolean("isAutoPlay"));
        return r0;
    }

    public pvs Jd(boolean r1) {
        this.vG = r1;
        return this;
    }

    public pvs icD(long r1) {
        this.sUS = r1;
        return this;
    }

    public pvs icD(boolean r1) {
        this.pvs = r1;
        return this;
    }

    public pvs pvs(long r1) {
        this.NB = r1;
        return this;
    }

    public pvs pvs(boolean r1) {
        this.Jd = r1;
        return this;
    }

    public JSONObject pvs() {
        JSONObject r0 = new JSONObject();
        r0.put("isCompleted", this.pvs);     // Catch: Exception -> L5
        r0.put("isFromVideoDetailPage", this.icD);     // Catch: Exception -> L5
        r0.put("isFromDetailPage", this.vG);     // Catch: Exception -> L5
        r0.put("duration", this.NB);     // Catch: Exception -> L5
        r0.put("totalPlayDuration", this.sUS);     // Catch: Exception -> L5
        r0.put("currentPlayPosition", this.yiw);     // Catch: Exception -> L5
        r0.put("isAutoPlay", this.Jd);     // Catch: Exception -> L5
    L4:
        return r0;
    }

    public pvs vG(long r1) {
        this.yiw = r1;
        return this;
    }

    public pvs vG(boolean r1) {
        this.icD = r1;
        return this;
    }
}
