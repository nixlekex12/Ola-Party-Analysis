package com.huawei.hms.hatool;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class f1 extends o {
    public String g;

    public f1() {
        this.g = "";
    }

    @Override // com.huawei.hms.hatool.s
    public JSONObject a() {
        JSONObject r0 = new JSONObject();
        r0.put("protocol_version", "1");
        r0.put("compress_mode", "1");
        r0.put("serviceid", this.d);
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, this.a);
        r0.put("hmac", this.g);
        r0.put("chifer", this.f);
        r0.put("timestamp", this.b);
        r0.put("servicetag", this.c);
        r0.put("requestid", this.e);
        return r0;
    }

    public void g(String r1) {
        this.g = r1;
    }
}
