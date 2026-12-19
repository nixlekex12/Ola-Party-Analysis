package com.snapchat.kit.sdk.creative.media;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class SnapLensLaunchData {
    private String a;

    /* JADX INFO: renamed from: com.snapchat.kit.sdk.creative.media.SnapLensLaunchData$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        private Map<String, Object> a;

        public Builder() {
            this.a = new HashMap();
        }

        public Builder addNumberArrayKeyPair(@NonNull String r2, @NonNull Number[] r3) {
            this.a.put(r2, r3);
            return this;
        }

        public Builder addNumberKeyPair(@NonNull String r2, @NonNull Number r3) {
            this.a.put(r2, r3);
            return this;
        }

        public Builder addStringArrayKeyPair(@NonNull String r2, @NonNull String[] r3) {
            this.a.put(r2, r3);
            return this;
        }

        public Builder addStringKeyPair(@NonNull String r2, @NonNull String r3) {
            this.a.put(r2, r3);
            return this;
        }

        @Nullable
        public SnapLensLaunchData build() {
            JSONObject r0 = new JSONObject();
            AnonymousClass1 r1 = null;
            Iterator<Map.Entry<String, Object>> r2 = this.a.entrySet().iterator();     // Catch: JSONException -> L16
        L4:
            if (r2.hasNext() == false) goto L15;
            Map.Entry<String, Object> r3 = r2.next();     // Catch: JSONException -> L16
            Object r4 = r3.getValue();     // Catch: JSONException -> L16
            if (r4 == null) goto L4;
            if (r4.getClass().isArray() == true) goto L11;
            r0.put(r3.getKey(), r4);     // Catch: JSONException -> L16
            goto L4
        L11:
            r0.put(r3.getKey(), new JSONArray(r4));     // Catch: JSONException -> L16
            goto L4
        L15:
            return new SnapLensLaunchData(Base64.encodeToString(r0.toString().getBytes(), 2), r1);
        L16:
            return null;
        }
    }

    private SnapLensLaunchData(String r1) {
        this.a = r1;
    }

    /* synthetic */ SnapLensLaunchData(String r1, AnonymousClass1 r2) {
        this(r1);
    }

    public String getLensLaunchData() {
        return this.a;
    }
}
