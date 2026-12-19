package com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs;

import android.content.Context;
import com.bytedance.sdk.component.sUS.pvs.so;

/* JADX INFO: loaded from: classes.dex */
public class sUS extends yiw {
    public sUS(Context r1, com.bytedance.sdk.component.sUS.pvs.Jd.icD.pvs r2) {
        super(r1, r2);
    }

    public static String pvs(String r2) {
        return "CREATE TABLE IF NOT EXISTS " + r2 + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.yiw, com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.vG
    public String icD() {
        return so.yiw().Jd().NB();
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.yiw
    public byte pvs() {
        return 1;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.yiw
    public byte vG() {
        return 3;
    }
}
