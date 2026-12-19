package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class kr {
    private final ec a;
    private final yf b;
    private final List c;

    public kr(JSONObject r6, MaxAdFormat r7, fe r8, com.applovin.impl.sdk.k r9) {
        JSONObject r10 = JsonUtils.getJSONObject(r6, "bidder_placement", null);
        if (r10 == null) goto L5;
        this.b = new yf(r10, r9);
    L6:
        String r2 = JsonUtils.getString(r6, "name", "");
        String r3 = JsonUtils.getString(r6, "display_name", "");
        int r4 = 0;
        if (r10 == null) goto L9;
        boolean r11 = true;
    L10:
        this.a = new ec(r2, r3, r11, r8);
        JSONArray r12 = JsonUtils.getJSONArray(r6, "placements", new JSONArray());
        this.c = new ArrayList(r12.length());
    L12:
        if (r4 >= r12.length()) goto L17;
        JSONObject r13 = JsonUtils.getJSONObject(r12, r4, null);
        if (r13 == null) goto L16;
        this.c.add(new yf(r13, r9));
    L16:
        r4 = r4 + 1;
        goto L12
    L17:
        return;
    L9:
        r11 = false;
        goto L10
    L5:
        this.b = null;
        goto L6
    }

    public yf a() {
        return this.b;
    }

    public ec b() {
        return this.a;
    }

    public List c() {
        return this.c;
    }

    public boolean d() {
        if (this.b == null) goto L5;
        return true;
    L5:
        return false;
    }
}
