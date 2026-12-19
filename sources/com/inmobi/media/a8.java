package com.inmobi.media;

import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class a8 {

    @NotNull
    public static final a8 a = null;

    static {
        a = new a8();
    }

    public a8() {
    }

    public final int a(JSONObject r2, String r3) {
        if (r3 != null) goto L4;
    L6:
        r3 = "default";
    L8:
        return r2.getInt(r3);
    L4:
        if (r2.has(r3) == false) goto L6;
        goto L6
    }
}
