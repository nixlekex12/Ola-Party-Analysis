package okhttp3;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Challenge {

    @NotNull
    private final Map<String, String> authParams;

    @NotNull
    private final String scheme;

    public Challenge(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "scheme");
        Intrinsics.checkNotNullParameter(r3, "realm");
        Map r4 = Collections.singletonMap("realm", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "singletonMap(\"realm\", realm)");
        this(r2, r4);
    }

    public Challenge(@NotNull String r5, @NotNull Map<String, String> r6) {
        Intrinsics.checkNotNullParameter(r5, "scheme");
        Intrinsics.checkNotNullParameter(r6, "authParams");
        this.scheme = r5;
        LinkedHashMap r7 = new LinkedHashMap();
        Iterator<Map.Entry<String, String>> r8 = r6.entrySet().iterator();
    L4:
        if (r8.hasNext() == false) goto L10;
        Map.Entry<String, String> r0 = r8.next();
        String r1 = r0.getKey();
        String r2 = r0.getValue();
        if (r1 != null) goto L8;
        String r3 = null;
    L9:
        r7.put(r3, r2);
        goto L4
    L8:
        Locale r4 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r4, "US");
        r3 = r1.toLowerCase(r4);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).toLowerCase(locale)");
        goto L9
    L10:
        Map<String, String> r9 = Collections.unmodifiableMap(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "unmodifiableMap<String?, String>(newAuthParams)");
        this.authParams = r9;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_authParams, reason: not valid java name */
    public final Map<String, String> m863deprecated_authParams() {
        return this.authParams;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_charset, reason: not valid java name */
    public final Charset m864deprecated_charset() {
        return charset();
    }

    @Deprecated
    @JvmName
    @Nullable
    /* JADX INFO: renamed from: -deprecated_realm, reason: not valid java name */
    public final String m865deprecated_realm() {
        return realm();
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_scheme, reason: not valid java name */
    public final String m866deprecated_scheme() {
        return this.scheme;
    }

    @JvmName
    @NotNull
    public final Map<String, String> authParams() {
        return this.authParams;
    }

    @JvmName
    @NotNull
    public final Charset charset() {
        String r0 = this.authParams.get("charset");
        if (r0 != null) goto L9;
    L6:
        Charset r1 = StandardCharsets.ISO_8859_1;
        Intrinsics.checkNotNullExpressionValue(r1, "ISO_8859_1");
        return r1;
    L9:
        Charset r2 = Charset.forName(r0);     // Catch: Exception -> L8
        Intrinsics.checkNotNullExpressionValue(r2, "forName(charset)");     // Catch: Exception -> L8
        return r2;
    }

    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof Challenge) == false) goto L9;
        Challenge r4 = (Challenge) r3;
        if (Intrinsics.c(r4.scheme, this.scheme) == false) goto L9;
        if (Intrinsics.c(r4.authParams, this.authParams) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public int hashCode() {
        return ((899 + this.scheme.hashCode()) * 31) + this.authParams.hashCode();
    }

    @JvmName
    @Nullable
    public final String realm() {
        return this.authParams.get("realm");
    }

    @JvmName
    @NotNull
    public final String scheme() {
        return this.scheme;
    }

    @NotNull
    public String toString() {
        return this.scheme + " authParams=" + this.authParams;
    }

    @NotNull
    public final Challenge withCharset(@NotNull Charset r4) {
        Intrinsics.checkNotNullParameter(r4, "charset");
        Map r1 = j0.A(this.authParams);
        String r5 = r4.name();
        Intrinsics.checkNotNullExpressionValue(r5, "charset.name()");
        r1.put("charset", r5);
        return new Challenge(this.scheme, r1);
    }
}
