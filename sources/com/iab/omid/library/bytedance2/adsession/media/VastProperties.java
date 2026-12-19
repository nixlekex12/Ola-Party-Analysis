package com.iab.omid.library.bytedance2.adsession.media;

import com.iab.omid.library.bytedance2.utils.d;
import com.iab.omid.library.bytedance2.utils.g;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class VastProperties {
    private final boolean a;
    private final Float b;
    private final boolean c;
    private final Position d;

    private VastProperties(boolean r1, Float r2, boolean r3, Position r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean r3, Position r4) {
        g.a(r4, "Position is null");
        return new VastProperties(false, null, r3, r4);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float r2, boolean r3, Position r4) {
        g.a(r4, "Position is null");
        return new VastProperties(true, Float.valueOf(r2), r3, r4);
    }

    public JSONObject a() {
        JSONObject r0 = new JSONObject();
        r0.put("skippable", this.a);     // Catch: JSONException -> L12
        if (this.a == false) goto L8;
        r0.put("skipOffset", this.b);     // Catch: JSONException -> L12
    L8:
        r0.put("autoPlay", this.c);     // Catch: JSONException -> L12
        r0.put("position", this.d);     // Catch: JSONException -> L12
    L14:
        return r0;
    L12:
        e = move-exception;
        d.a("VastProperties: JSON error", e);
        goto L14
    }

    public Position getPosition() {
        return this.d;
    }

    public Float getSkipOffset() {
        return this.b;
    }

    public boolean isAutoPlay() {
        return this.c;
    }

    public boolean isSkippable() {
        return this.a;
    }
}
