package com.linecorp.linesdk.a.a;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.linecorp.linesdk.a.e;
import com.linecorp.linesdk.a.f;
import com.linecorp.linesdk.a.g;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final com.linecorp.linesdk.a.a.a.c<f> c = null;
    public static final com.linecorp.linesdk.a.a.a.c<e> d = null;
    public static final com.linecorp.linesdk.a.a.a.c<com.linecorp.linesdk.a.b> e = null;
    public static final com.linecorp.linesdk.a.a.a.c<g> f = null;
    public static final com.linecorp.linesdk.a.a.a.c<?> g = null;

    @NonNull
    public final Uri a;

    @NonNull
    public final com.linecorp.linesdk.a.a.a.a b;

    private static class a extends com.linecorp.linesdk.a.a.a<e> {
        private a() {
        }

        /* synthetic */ a(byte r1) {
            this();
        }

        @Override // com.linecorp.linesdk.a.a.a
        @NonNull
        final /* synthetic */ e b(@NonNull JSONObject r11) {
            String r0 = r11.getString("token_type");
            if ("Bearer".equals(r0) == false) goto L11;
            String r1 = r11.optString("scope");
            com.linecorp.linesdk.a.d r9 = new com.linecorp.linesdk.a.d(r11.getString("access_token"), r11.getLong("expires_in") * 1000, System.currentTimeMillis(), r11.getString("refresh_token"));
            if (TextUtils.isEmpty(r1) == false) goto L7;
            List r12 = Collections.emptyList();
        L9:
            return new e(r9, r12);
        L7:
            r12 = Arrays.asList(r1.split(" "));
            goto L9
        L11:
            throw new JSONException("Illegal token type. token_type=" + r0);
        }
    }

    /* JADX INFO: renamed from: com.linecorp.linesdk.a.a.b$b, reason: collision with other inner class name */
    private static class C0593b extends com.linecorp.linesdk.a.a.a<f> {
        private C0593b() {
        }

        /* synthetic */ C0593b(byte r1) {
            this();
        }

        @Override // com.linecorp.linesdk.a.a.a
        @NonNull
        final /* synthetic */ f b(@NonNull JSONObject r4) {
            return new f(r4.getString("otpId"), r4.getString("otp"));
        }
    }

    private static class c extends com.linecorp.linesdk.a.a.a<g> {
        private c() {
        }

        /* synthetic */ c(byte r1) {
            this();
        }

        @Override // com.linecorp.linesdk.a.a.a
        @NonNull
        final /* synthetic */ g b(@NonNull JSONObject r7) {
            String r0 = r7.getString("token_type");
            if ("Bearer".equals(r0) == false) goto L7;
            return new g(r7.getString("access_token"), r7.getLong("expires_in") * 1000, r7.optString("refresh_token"));
        L7:
            throw new JSONException("Illegal token type. token_type=" + r0);
        }
    }

    private static class d extends com.linecorp.linesdk.a.a.a<com.linecorp.linesdk.a.b> {
        private d() {
        }

        /* synthetic */ d(byte r1) {
            this();
        }

        @Override // com.linecorp.linesdk.a.a.a
        @NonNull
        final /* synthetic */ com.linecorp.linesdk.a.b b(@NonNull JSONObject r8) {
            String r0 = r8.optString("scope");
            String r2 = r8.getString("client_id");
            long r3 = r8.getLong("expires_in") * 1000;
            if (TextUtils.isEmpty(r0) == false) goto L5;
            List r9 = Collections.emptyList();
        L7:
            return new com.linecorp.linesdk.a.b(r2, r3, r9);
        L5:
            r9 = Arrays.asList(r0.split(" "));
            goto L7
        }
    }

    static {
        byte r1 = 0;
        c = new C0593b(r1);
        d = new a(r1);
        e = new d(r1);
        f = new c(r1);
        g = new com.linecorp.linesdk.a.a.c();
    }

    public b(@NonNull Context r3, @NonNull Uri r4) {
        this(r4, new com.linecorp.linesdk.a.a.a.a(r3, "4.0.8"));
    }

    @VisibleForTesting
    private b(@NonNull Uri r1, @NonNull com.linecorp.linesdk.a.a.a.a r2) {
        this.a = r1;
        this.b = r2;
    }
}
