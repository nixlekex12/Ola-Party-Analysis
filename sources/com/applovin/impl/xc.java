package com.applovin.impl;

import android.graphics.Color;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class xc {
    private final JSONObject a;

    public xc(JSONObject r1) {
        if (r1 != null) goto L6;
        r1 = new JSONObject();
    L6:
        this.a = r1;
    }

    public int a() {
        String r0 = JsonUtils.getString(this.a, "background_color", null);
        if (r0 != null) goto L7;
        return -16777216;
    L7:
        return Color.parseColor(r0);
    }

    public long b() {
        return JsonUtils.getLong(this.a, "close_button_delay_ms", 3000);
    }

    public int c() {
        return JsonUtils.getInt(this.a, "close_button_extended_touch_area_size", 10);
    }

    public int d() {
        return JsonUtils.getInt(this.a, "close_button_h_margin", 5);
    }

    public int e() {
        return JsonUtils.getInt(this.a, "close_button_size", 30);
    }

    public int f() {
        return JsonUtils.getInt(this.a, "close_button_top_margin", 20);
    }
}
