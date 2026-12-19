package com.facebook.login;

import android.os.Bundle;
import android.util.Base64;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class w {

    @NotNull
    public static final w a = null;

    static {
        a = new w();
    }

    private w() {
    }

    @JvmStatic
    @NotNull
    public static final GraphRequest a(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "authorizationCode");
        Intrinsics.checkNotNullParameter(r3, "redirectUri");
        Intrinsics.checkNotNullParameter(r4, "codeVerifier");
        Bundle r0 = new Bundle();
        r0.putString("code", r2);
        r0.putString("client_id", com.facebook.w.m());
        r0.putString("redirect_uri", r3);
        r0.putString("code_verifier", r4);
        GraphRequest r5 = GraphRequest.n.x(null, "oauth/access_token", null);
        r5.I(HttpMethod.GET);
        r5.J(r0);
        return r5;
    }

    @JvmStatic
    @NotNull
    public static final String b(@NotNull String r2, @NotNull CodeChallengeMethod r3) throws FacebookException {
        Intrinsics.checkNotNullParameter(r2, "codeVerifier");
        Intrinsics.checkNotNullParameter(r3, "codeChallengeMethod");
        if (d(r2) == false) goto L13;
        if (r3 != CodeChallengeMethod.PLAIN) goto L14;
        return r2;
    L14:
        byte[] r4 = r2.getBytes(kotlin.text.b.f);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r4, "(this as java.lang.String).getBytes(charset)");     // Catch: Exception -> L9
        MessageDigest r5 = MessageDigest.getInstance("SHA-256");     // Catch: Exception -> L9
        r5.update(r4, 0, r4.length);     // Catch: Exception -> L9
        String r6 = Base64.encodeToString(r5.digest(), 11);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r6, "{\n      // try to generate challenge with S256\n      val bytes: ByteArray = codeVerifier.toByteArray(Charsets.US_ASCII)\n      val messageDigest = MessageDigest.getInstance(\"SHA-256\")\n      messageDigest.update(bytes, 0, bytes.size)\n      val digest = messageDigest.digest()\n\n      Base64.encodeToString(digest, Base64.URL_SAFE or Base64.NO_PADDING or Base64.NO_WRAP)\n    }");     // Catch: Exception -> L9
        return r6;
    L9:
        e = move-exception;
        throw new FacebookException(e);
    L13:
        throw new FacebookException("Invalid Code Verifier.");
    }

    @JvmStatic
    @NotNull
    public static final String c() {
        int r0 = kotlin.ranges.l.l(new IntRange(43, TJ.FLAG_FORCESSE3), Random.Default);
        List r1 = kotlin.collections.r.B0(kotlin.collections.r.B0(kotlin.collections.r.B0(kotlin.collections.r.B0(kotlin.collections.r.A0(kotlin.collections.r.z0(new kotlin.ranges.c('a', 'z'), new kotlin.ranges.c('A', 'Z')), new kotlin.ranges.c('0', '9')), '-'), '.'), '_'), '~');
        ArrayList r2 = new ArrayList(r0);
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L6;
        r2.add(Character.valueOf(((Character) kotlin.collections.r.C0(r1, Random.Default)).charValue()));
        r3 = r3 + 1;
        goto L3
    L6:
        return kotlin.collections.r.r0(r2, "", null, null, 0, null, null, 62, null);
    }

    @JvmStatic
    public static final boolean d(@Nullable String r3) {
        if (r3 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
    L17:
        return false;
    L11:
        if (r3.length() < 43) goto L17;
        if (r3.length() > 128) goto L17;
        return new Regex("^[-._~A-Za-z0-9]+$").matches(r3);
    L5:
        if (r3.length() == 0) goto L8;
        r1 = false;
        goto L9
    }
}
