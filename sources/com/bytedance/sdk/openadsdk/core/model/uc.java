package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.utils.gA;
import com.bytedance.sdk.openadsdk.utils.jlb;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class uc {
    public int Jd;
    public final gA Mxy;
    public JSONArray NB;
    public ny Wyp;
    public int icD;
    public final String pvs;
    public boolean sUS;

    @NetExtParams.RenderType
    public int so;
    public int vG;
    public JSONObject yiw;

    public uc() {
        this.pvs = jlb.Jd();
        this.icD = -1;
        this.vG = -1;
        this.Jd = -1;
        this.NB = null;
        this.yiw = null;
        this.so = 1;
        this.Mxy = gA.pvs();
    }
}
