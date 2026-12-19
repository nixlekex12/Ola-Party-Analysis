package com.huawei.hms.hatool;

import android.os.Build;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class g1 extends p {
    public String f;
    public String g;
    public String h;

    public g1() {
    }

    @Override // com.huawei.hms.hatool.s
    public JSONObject a() {
        JSONObject r0 = new JSONObject();
        r0.put("_rom_ver", this.h);
        r0.put("_emui_ver", this.a);
        r0.put("_model", Build.MODEL);
        r0.put("_mcc", this.f);
        r0.put("_mnc", this.g);
        r0.put("_package_name", this.b);
        r0.put("_app_ver", this.c);
        r0.put("_lib_ver", "2.2.0.313");
        r0.put("_channel", this.d);
        r0.put("_lib_name", "hianalytics");
        r0.put("_oaid_tracking_flag", this.e);
        return r0;
    }

    public void f(String r1) {
        this.f = r1;
    }

    public void g(String r1) {
        this.g = r1;
    }

    public void h(String r1) {
        this.h = r1;
    }
}
