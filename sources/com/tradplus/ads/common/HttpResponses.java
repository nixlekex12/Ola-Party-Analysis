package com.tradplus.ads.common;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes4.dex */
public final class HttpResponses {
    private HttpResponses() {
    }

    public static Bitmap asBitmap(DownloadResponse r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        byte[] r3 = r2.getByteArray();
        return BitmapFactory.decodeByteArray(r3, 0, r3.length);
    }

    public static JSONObject asJsonObject(DownloadResponse r2) {
        if (r2 != null) goto L8;
        return null;
    L8:
        return new JSONObject(new JSONTokener(asResponseString(r2)));
    L7:
        return null;
    }

    public static String asResponseString(DownloadResponse r3) {
        if (r3 != null) goto L8;
        return null;
    L8:
        return new String(r3.getByteArray(), "UTF-8");
    L7:
        return null;
    }
}
