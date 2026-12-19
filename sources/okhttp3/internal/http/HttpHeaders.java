package okhttp3.internal.http;

import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@JvmName
public final class HttpHeaders {

    @NotNull
    private static final ByteString QUOTED_STRING_DELIMITERS = null;

    @NotNull
    private static final ByteString TOKEN_DELIMITERS = null;

    static {
        ByteString.Companion r0 = ByteString.Companion;
        QUOTED_STRING_DELIMITERS = r0.encodeUtf8("\"\\");
        TOKEN_DELIMITERS = r0.encodeUtf8("\t ,=");
    }

    @Deprecated
    public static final boolean hasBody(@NotNull Response r1) {
        Intrinsics.checkNotNullParameter(r1, "response");
        return promisesBody(r1);
    }

    @NotNull
    public static final List<Challenge> parseChallenges(@NotNull Headers r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "headerName");
        ArrayList r0 = new ArrayList();
        int r1 = r7.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L12;
        int r3 = r2 + 1;
        if (h.z(r8, r7.name(r2), true) == false) goto L11;
        readChallengeHeader(new Buffer().writeUtf8(r7.value(r2)), r0);     // Catch: EOFException -> L9
    L9:
        e = move-exception;
        Platform.Companion.get().log("Unable to parse challenge", 5, e);
    L11:
        r2 = r3;
        goto L3
    L12:
        return r0;
    }

    public static final boolean promisesBody(@NotNull Response r8) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        if (Intrinsics.c(r8.request().method(), "HEAD") == false) goto L5;
        return false;
    L5:
        int r0 = r8.code();
        if (r0 < 100) goto L10;
        if (r0 >= 200) goto L10;
    L15:
        if (Util.headersContentLength(r8) == (-1)) goto L17;
    L20:
        return true;
    L17:
        if (h.z("chunked", Response.header$default(r8, "Transfer-Encoding", null, 2, null), true) == true) goto L20;
        return false;
    L10:
        if (r0 == 204) goto L15;
        if (r0 == 304) goto L15;
        return true;
    }

    private static final void readChallengeHeader(Buffer r7, List<Challenge> r8) throws EOFException {
    L3:
        String r1 = null;
    L4:
        if (r1 != null) goto L8;
        skipCommasAndWhitespace(r7);
        r1 = readToken(r7);
        if (r1 != null) goto L8;
        return;
    L8:
        boolean r2 = skipCommasAndWhitespace(r7);
        String r3 = readToken(r7);
        if (r3 == null) goto L11;
        int r5 = Util.skipAll(r7, (byte) 61);
        boolean r6 = skipCommasAndWhitespace(r7);
        if (r2 == true) goto L21;
        if (r6 == true) goto L20;
        if (r7.exhausted() == false) goto L21;
    L20:
        Map r4 = Collections.singletonMap(null, Intrinsics.o(r3, h.F(ContainerUtils.KEY_VALUE_DELIMITER, r5)));
        Intrinsics.checkNotNullExpressionValue(r4, "singletonMap<String, Str…ek + \"=\".repeat(eqCount))");
        r8.add(new Challenge(r1, r4));
    L21:
        LinkedHashMap r9 = new LinkedHashMap();
        int r10 = r5 + Util.skipAll(r7, (byte) 61);
    L22:
        if (r3 != null) goto L27;
        r3 = readToken(r7);
        if (skipCommasAndWhitespace(r7) == true) goto L28;
        r10 = Util.skipAll(r7, (byte) 61);
    L28:
        r8.add(new Challenge(r1, r9));
        r1 = r3;
    L27:
        if (r10 == 0) goto L28;
        if (r10 > 1) goto L31;
        if (skipCommasAndWhitespace(r7) == true) goto L34;
        if (startsWith(r7, (byte) 34) == false) goto L38;
        String r11 = readQuotedString(r7);
    L39:
        if (r11 == null) goto L40;
        if (((String) r9.put(r3, r11)) != null) goto L43;
        if (skipCommasAndWhitespace(r7) == true) goto L49;
        if (r7.exhausted() == true) goto L49;
        return;
    L49:
        r3 = null;
        goto L22
    L43:
        return;
    L40:
        return;
    L38:
        r11 = readToken(r7);
        goto L39
    L34:
        return;
    L31:
        return;
    L11:
        if (r7.exhausted() == true) goto L13;
        return;
    L13:
        r8.add(new Challenge(r1, j0.h()));
    }

    private static final String readQuotedString(Buffer r12) throws EOFException {
        if (r12.readByte() != 34) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L20;
        Buffer r1 = new Buffer();
    L8:
        long r2 = r12.indexOfElement(QUOTED_STRING_DELIMITERS);
        if (r2 == (-1)) goto L10;
        if (r12.getByte(r2) == 34) goto L13;
        if (r12.size() == (r2 + 1)) goto L17;
        r1.write(r12, r2);
        r12.readByte();
        r1.write(r12, 1);
        goto L8
    L17:
        return null;
    L13:
        r1.write(r12, r2);
        r12.readByte();
        return r1.readUtf8();
    L10:
        return null;
    L20:
        throw new IllegalArgumentException("Failed requirement.".toString());
    L5:
        r0 = false;
        goto L6
    }

    private static final String readToken(Buffer r5) {
        long r0 = r5.indexOfElement(TOKEN_DELIMITERS);
        if (r0 != (-1)) goto L6;
        r0 = r5.size();
    L6:
        if (r0 != 0) goto L10;
        return null;
    L10:
        return r5.readUtf8(r0);
    }

    public static final void receiveHeaders(@NotNull CookieJar r1, @NotNull HttpUrl r2, @NotNull Headers r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "headers");
        if (r1 != CookieJar.NO_COOKIES) goto L5;
        return;
    L5:
        List<Cookie> r4 = Cookie.Companion.parseAll(r2, r3);
        if (r4.isEmpty() == false) goto L8;
        return;
    L8:
        r1.saveFromResponse(r2, r4);
    }

    private static final boolean skipCommasAndWhitespace(Buffer r5) {
        boolean r2 = false;
    L4:
        if (r5.exhausted() == true) goto L17;
        byte r3 = r5.getByte(0);
        if (r3 == 44) goto L7;
        if (r3 != 32) goto L12;
    L10:
        boolean r4 = true;
    L15:
        if (r4 == false) goto L17;
        r5.readByte();
        goto L4
    L12:
        if (r3 == 9) goto L10;
        r4 = false;
        goto L15
    L7:
        r5.readByte();
        r2 = true;
    L17:
        return r2;
    }

    private static final boolean startsWith(Buffer r2, byte r3) {
        if (r2.exhausted() == false) goto L5;
    L7:
        return false;
    L5:
        if (r2.getByte(0) != r3) goto L7;
        return true;
    }
}
