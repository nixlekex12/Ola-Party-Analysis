package com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs;

import android.content.Context;
import com.bytedance.sdk.component.sUS.pvs.so;

/* JADX INFO: loaded from: classes.dex */
public class Jd extends pvs {
    public Jd(Context r1, com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r2) {
        super(r1, r2);
    }

    public static String vG(String r2) {
        return "CREATE TABLE IF NOT EXISTS " + r2 + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.pvs
    public byte Jd() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.pvs, com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.vG
    public String icD() {
        com.bytedance.sdk.component.sUS.pvs.pvs.NB r0 = so.yiw().Jd();
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.pvs();
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.pvs
    public byte vG() {
        return 1;
    }
}
