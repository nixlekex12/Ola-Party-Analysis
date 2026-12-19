package com.xiaomi.clientreport.data;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class PerfClientReport extends a {
    public int code;
    public long perfCounts;
    public long perfLatencies;

    public PerfClientReport() {
        this.perfCounts = -1;
        this.perfLatencies = -1;
    }

    public static PerfClientReport getBlankInstance() {
        return new PerfClientReport();
    }

    @Override // com.xiaomi.clientreport.data.a
    public JSONObject toJson() {
        return null;
    }

    @Override // com.xiaomi.clientreport.data.a
    public String toJsonString() {
        return super.toJsonString();
    }
}
