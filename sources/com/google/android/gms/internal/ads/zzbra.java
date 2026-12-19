package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbra {
    public zzbra() {
    }

    @Nullable
    public static final List zza(JSONObject r2, String r3) throws JSONException {
        JSONArray r4 = r2.optJSONArray(r3);
        if (r4 == null) goto L10;
        ArrayList r5 = new ArrayList(r4.length());
        int r0 = 0;
    L6:
        if (r0 >= r4.length()) goto L9;
        r5.add(r4.getString(r0));
        r0 = r0 + 1;
        goto L6
    L9:
        return Collections.unmodifiableList(r5);
    L10:
        return null;
    }
}
