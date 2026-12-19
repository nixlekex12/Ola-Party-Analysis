package com.snapchat.kit.sdk;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.snapchat.kit.sdk.core.models.AuthorizationRequest;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class b {
    private static String a = "AuthRequestFactory";
    private static int b = 32;
    private static int c = 32;

    static {
    }

    static AuthorizationRequest a(String r2, String r3, List<String> r4) {
        String r0 = a(c);
        return a(r2, r3, r4, a(b), r0);
    }

    static AuthorizationRequest a(String r3, String r4, List<String> r5, String r6, String r7) {
        String r0 = a(r7);
        return new AuthorizationRequest().withResponseType("code").withClientId(r3).withScope(TextUtils.join(" ", r5)).withRedirectUri(r4).withCodeChallengeMethod("S256").withCodeVerifier(r7).withCodeChallenge(r0).withState(r6);
    }

    private static String a(int r1) {
        byte[] r2 = new byte[r1];
        new SecureRandom().nextBytes(r2);
        return Base64.encodeToString(r2, 11);
    }

    private static String a(@NonNull String r2) {
        MessageDigest r0 = MessageDigest.getInstance("SHA-256");     // Catch: Exception -> L4
        r0.update(r2.getBytes("US-ASCII"));     // Catch: Exception -> L4
        return Base64.encodeToString(r0.digest(), 11);
    L7:
        return r2;
    }
}
