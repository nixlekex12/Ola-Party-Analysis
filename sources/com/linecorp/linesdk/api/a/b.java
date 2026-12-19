package com.linecorp.linesdk.api.a;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.linecorp.linesdk.LineAccessToken;
import com.linecorp.linesdk.LineApiError;
import com.linecorp.linesdk.LineApiResponseCode;
import com.linecorp.linesdk.a.a.d;
import com.linecorp.linesdk.a.g;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements com.linecorp.linesdk.api.a {

    @NonNull
    private final String a;

    @NonNull
    private final com.linecorp.linesdk.a.a.b b;

    @NonNull
    private final d c;

    @NonNull
    private final com.linecorp.linesdk.a.a d;

    public b(@NonNull String r1, @NonNull com.linecorp.linesdk.a.a.b r2, @NonNull d r3, @NonNull com.linecorp.linesdk.a.a r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @Override // com.linecorp.linesdk.api.a
    @NonNull
    public final com.linecorp.linesdk.a<?> a() {
        com.linecorp.linesdk.a.d r0 = this.d.e();
        if (r0 == null) goto L5;
        com.linecorp.linesdk.a.a.b r1 = this.b;
        Uri r2 = r1.a.buildUpon().appendPath("oauth").appendPath("revoke").build();
        Map<String, String> r3 = Collections.singletonMap("refresh_token", r0.d);
        com.linecorp.linesdk.a<?> r4 = r1.b.a(r2, Collections.emptyMap(), r3, com.linecorp.linesdk.a.a.b.g);
        if (r4.g() == false) goto L9;
        this.d.c();
    L9:
        return r4;
    L5:
        return com.linecorp.linesdk.a.a(LineApiResponseCode.INTERNAL_ERROR, new LineApiError("access token is null"));
    }

    @Override // com.linecorp.linesdk.api.a
    @NonNull
    public final com.linecorp.linesdk.a<LineAccessToken> b() {
        com.linecorp.linesdk.a.d r0 = this.d.e();
        if (r0 == null) goto L18;
        if (TextUtils.isEmpty(r0.d) == true) goto L18;
        com.linecorp.linesdk.a.a.b r1 = this.b;
        String r2 = this.a;
        Uri r3 = r1.a.buildUpon().appendPath("oauth").appendPath("accessToken").build();
        HashMap r4 = new HashMap(3);
        r4.put("grant_type", "refresh_token");
        r4.put("refresh_token", r0.d);
        r4.put("client_id", r2);
        com.linecorp.linesdk.a r5 = r1.b.a(r3, Collections.emptyMap(), r4, com.linecorp.linesdk.a.a.b.f);
        if (r5.g() == false) goto L10;
        g r6 = (g) r5.e();
        if (TextUtils.isEmpty(r6.c) == false) goto L14;
        String r7 = r0.d;
    L15:
        String r8 = r6.a;
        long r9 = r6.b;
        long r10 = System.currentTimeMillis();
        com.linecorp.linesdk.a.d r11 = new com.linecorp.linesdk.a.d(r8, r9, r10, r7);
        this.d.d(r11);
        return com.linecorp.linesdk.a.b(new LineAccessToken(r11.a, r11.b, r11.c));
    L14:
        r7 = r6.c;
        goto L15
    L10:
        return com.linecorp.linesdk.a.a(r5.d(), r5.c());
    L18:
        return com.linecorp.linesdk.a.a(LineApiResponseCode.INTERNAL_ERROR, new LineApiError("access token or refresh token is not found."));
    }
}
