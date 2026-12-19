package com.linecorp.linesdk.a.a;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.linecorp.linesdk.LineProfile;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static final com.linecorp.linesdk.a.a.a.c<LineProfile> c = null;

    @NonNull
    private final Uri a;

    @NonNull
    private final com.linecorp.linesdk.a.a.a.a b;

    @VisibleForTesting
    static class a extends com.linecorp.linesdk.a.a.a<LineProfile> {
        a() {
        }

        @Override // com.linecorp.linesdk.a.a.a
        @NonNull
        final /* synthetic */ LineProfile b(@NonNull JSONObject r7) {
            String r0 = r7.optString("pictureUrl", null);
            String r3 = r7.getString("userId");
            String r4 = r7.getString("displayName");
            if (r0 != null) goto L5;
            Uri r1 = null;
        L7:
            return new LineProfile(r3, r4, r1, r7.optString("statusMessage", null));
        L5:
            r1 = Uri.parse(r0);
            goto L7
        }
    }

    static {
        c = new a();
    }

    public d(@NonNull Context r3, @NonNull Uri r4) {
        this(r4, new com.linecorp.linesdk.a.a.a.a(r3, "4.0.8"));
    }

    @VisibleForTesting
    private d(@NonNull Uri r1, @NonNull com.linecorp.linesdk.a.a.a.a r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public final com.linecorp.linesdk.a<LineProfile> a(@NonNull com.linecorp.linesdk.a.d r5) {
        Uri r0 = this.a.buildUpon().appendPath("profile").build();
        HashMap r1 = new HashMap(1);
        r1.put("Authorization", "Bearer " + r5.a);
        return this.b.f(r0, r1, Collections.emptyMap(), c);
    }
}
