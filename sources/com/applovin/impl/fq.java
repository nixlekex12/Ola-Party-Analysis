package com.applovin.impl;

import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class fq {
    private static final List f = null;
    private final com.applovin.impl.sdk.k a;
    protected List b;
    private final JSONObject c;
    private final JSONObject d;
    private final long e;

    static {
        f = Arrays.asList(new String[]{"video/mp4", "video/webm", "video/3gpp", "video/x-matroska"});
    }

    public fq(JSONObject r1, JSONObject r2, com.applovin.impl.sdk.k r3) {
        this.a = r3;
        this.c = r1;
        this.d = r2;
        this.b = new ArrayList();
        this.e = System.currentTimeMillis();
    }

    public List a() {
        return this.b;
    }

    public JSONObject b() {
        return this.c;
    }

    public long c() {
        return this.e;
    }

    public int d() {
        return this.b.size();
    }

    public JSONObject e() {
        return this.d;
    }

    public List f() {
        List<String> r0 = CollectionUtils.explode(JsonUtils.getString(this.c, "vast_preferred_video_types", null));
        if (r0.isEmpty() == true) goto L6;
        return r0;
    L6:
        return f;
    }

    public int g() {
        return zp.a(JsonUtils.getInt(this.c, "video_completion_percent", -1));
    }
}
