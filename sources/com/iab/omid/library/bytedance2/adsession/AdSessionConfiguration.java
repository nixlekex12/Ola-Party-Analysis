package com.iab.omid.library.bytedance2.adsession;

import com.iab.omid.library.bytedance2.utils.c;
import com.iab.omid.library.bytedance2.utils.g;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class AdSessionConfiguration {
    private final CreativeType creativeType;
    private final Owner impressionOwner;
    private final ImpressionType impressionType;
    private final boolean isolateVerificationScripts;
    private final Owner mediaEventsOwner;

    private AdSessionConfiguration(CreativeType r1, ImpressionType r2, Owner r3, Owner r4, boolean r5) {
        this.creativeType = r1;
        this.impressionType = r2;
        this.impressionOwner = r3;
        if (r4 != null) goto L5;
        this.mediaEventsOwner = Owner.NONE;
    L6:
        this.isolateVerificationScripts = r5;
        return;
    L5:
        this.mediaEventsOwner = r4;
        goto L6
    }

    public static AdSessionConfiguration createAdSessionConfiguration(CreativeType r7, ImpressionType r8, Owner r9, Owner r10, boolean r11) {
        g.a(r7, "CreativeType is null");
        g.a(r8, "ImpressionType is null");
        g.a(r9, "Impression owner is null");
        g.a(r9, r7, r8);
        return new AdSessionConfiguration(r7, r8, r9, r10, r11);
    }

    public boolean isNativeImpressionOwner() {
        if (Owner.NATIVE != this.impressionOwner) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isNativeMediaEventsOwner() {
        if (Owner.NATIVE != this.mediaEventsOwner) goto L6;
        return true;
    L6:
        return false;
    }

    public JSONObject toJsonObject() {
        JSONObject r0 = new JSONObject();
        c.a(r0, "impressionOwner", this.impressionOwner);
        c.a(r0, "mediaEventsOwner", this.mediaEventsOwner);
        c.a(r0, "creativeType", this.creativeType);
        c.a(r0, "impressionType", this.impressionType);
        c.a(r0, "isolateVerificationScripts", Boolean.valueOf(this.isolateVerificationScripts));
        return r0;
    }
}
