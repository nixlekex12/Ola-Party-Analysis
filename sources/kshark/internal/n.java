package kshark.internal;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class n {

    @JvmField
    @NotNull
    public static final Charset a = null;

    static {
        Charset r0 = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(r0, "forName(\"UTF-8\")");
        a = r0;
    }

    private static final String a(String r4, String r5) {
        MessageDigest r0 = MessageDigest.getInstance(r5);     // Catch: NoSuchAlgorithmException -> L7
        r0.update(c(r4));     // Catch: NoSuchAlgorithmException -> L7
        byte[] r6 = r0.digest();     // Catch: NoSuchAlgorithmException -> L7
        StringBuilder r1 = new StringBuilder();     // Catch: NoSuchAlgorithmException -> L7
        Intrinsics.checkNotNullExpressionValue(r6, "messageDigest");     // Catch: NoSuchAlgorithmException -> L7
        int r2 = 0;
        int r3 = r6.length;     // Catch: NoSuchAlgorithmException -> L7
    L3:
        if (r2 >= r3) goto L5;
        r1.append(Integer.toHexString(r6[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));     // Catch: NoSuchAlgorithmException -> L7
        r2 = r2 + 1;     // Catch: NoSuchAlgorithmException -> L7
        goto L3
    L5:
        String r7 = r1.toString();     // Catch: NoSuchAlgorithmException -> L7
        Intrinsics.checkNotNullExpressionValue(r7, "hexString.toString()");     // Catch: NoSuchAlgorithmException -> L7
        return r7;
    L8:
        throw new AssertionError("Unable to construct MessageDigest for " + r5);
    }

    @NotNull
    public static final String b(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return a(r1, "SHA-1");
    }

    @NotNull
    public static final byte[] c(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        byte[] r2 = r1.getBytes(a);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).getBytes(charset)");
        return r2;
    }

    @NotNull
    public static final String d(@NotNull String r7, char r8) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        int r9 = kotlin.text.h.m0(r7, r8, 0, false, 6, null);
        if (r9 == (-1)) goto L7;
        String r10 = r7.substring(r9 + 1);
        Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String).substring(startIndex)");
        return r10;
    L7:
        return r7;
    }
}
