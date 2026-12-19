package com.inmobi.media;

import android.net.Uri;
import android.os.SystemClock;
import android.webkit.URLUtil;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    @NotNull
    public static final a b = null;

    @NotNull
    public final b1 a;

    public static final class a {
        public a() {
        }

        @NotNull
        public final String a(@NotNull f r8, @NotNull File r9, long r10, long r12) {
            Intrinsics.checkNotNullParameter(r8, "asset");
            Intrinsics.checkNotNullParameter(r9, "file");
            JSONObject r0 = new JSONObject();
            r0.put(RemoteMessageConst.Notification.URL, r8.b);     // Catch: JSONException -> L5
            r0.put("saved_url", Uri.fromFile(r9));     // Catch: JSONException -> L5
            r0.put("size_in_bytes", r9.length());     // Catch: JSONException -> L5
            r0.put("download_started_at", r10);     // Catch: JSONException -> L5
            r0.put("download_ended_at", r12);     // Catch: JSONException -> L5
        L7:
            String r1 = r0.toString();
            Intrinsics.checkNotNullExpressionValue(r1, "obj.toString()");
            return kotlin.text.h.J(r1, "\"", "\\\"", false, 4, null);
        L5:
            e = move-exception;
            a r11 = h.b;
            w5.a.a(new g2(e));
            goto L7
        }
    }

    static {
        b = new a();
    }

    public h(@NotNull b1 r2) {
        Intrinsics.checkNotNullParameter(r2, "mResultListener");
        this.a = r2;
    }

    public final void a(@NotNull f r20, long r21, @NotNull List<String> r23) {
        Intrinsics.checkNotNullParameter(r20, "asset");
        Intrinsics.checkNotNullParameter(r23, "allowedContentType");
        Intrinsics.checkNotNullExpressionValue("h", "TAG");
        if (ha.a.a() == null) goto L5;
        r20.a((byte) 5);
        this.a.a(r20);
        return;
    L5:
        if (Intrinsics.c(r20.a(), "") == false) goto L7;
    L123:
        r20.a((byte) 1);
        this.a.a(r20);
        return;
    L7:
        if (URLUtil.isValidUrl(r20.a()) == false) goto L123;
        Object[] r2 = r23.toArray(new String[0]);
        if (r2 == null) goto L122;
        String[] r3 = (String[]) r2;
        BufferedOutputStream r4 = null;
        long r15 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        URLConnection r5 = new URL(r20.a()).openConnection();     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        if (r5 == null) goto L97;
        HttpURLConnection r6 = (HttpURLConnection) r5;     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        r6.setRequestMethod("GET");     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        r6.setConnectTimeout(60000);     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        r6.setReadTimeout(60000);     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        int r7 = r6.getResponseCode();     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        Intrinsics.checkNotNullExpressionValue("h", "TAG");     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        Intrinsics.o("Response code: ", Integer.valueOf(r7));     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        if (r7 >= 400) goto L29;
        String r8 = r6.getContentType();     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        Intrinsics.checkNotNullExpressionValue("h", "TAG");     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        Intrinsics.o("Content Type: ", r8);     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        Ref$BooleanRef r9 = new Ref$BooleanRef();     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        int r10 = r3.length;     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        int r11 = 0;
    L17:
        if (r11 >= r10) goto L25;
        String r14 = r3[r11];     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        Intrinsics.checkNotNullExpressionValue("h", "TAG");     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        Intrinsics.o("Allowed Type: ", r14);     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        if (r8 == null) goto L23;
        if (kotlin.text.h.z(r14, r8, true) == false) goto L23;
        r9.element = true;     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
    L23:
        r11 = r11 + 1;     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
    L25:
        if (r9.element == true) goto L29;
        r20.a((byte) 3);     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        r20.a(0);     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        this.a.a(r20);     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        ha.a(null);
        ha.a(null);
        return;
    L29:
        long r12 = r6.getContentLength();     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        long r13 = 0;
        if (r12 < 0) goto L36;
        Intrinsics.checkNotNullExpressionValue("h", "TAG");     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        if (r12 <= r21) goto L36;
        r20.a((byte) 4);     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        r20.a(0);     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        this.a.a(r20);     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        ha.a(null);
        ha.a(null);
        return;
    L36:
        r6.connect();     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        File r16 = vc.a.a(r20.a());     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        if (r16.exists() == true) goto L39;
    L41:
        InputStream r17 = r6.getInputStream();     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        BufferedOutputStream r18 = new BufferedOutputStream(new FileOutputStream(r16));     // Catch: Throwable -> L88 Exception -> L90 IOException -> L91 ProtocolException -> L92 MalformedURLException -> L93 FileNotFoundException -> L94 SocketTimeoutException -> L95
    L139:
        byte[] r19 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L73 Exception -> L76 IOException -> L78 ProtocolException -> L80 MalformedURLException -> L82 FileNotFoundException -> L84 SocketTimeoutException -> L86
        Ref$IntRef r22 = new Ref$IntRef();     // Catch: Throwable -> L73 Exception -> L76 IOException -> L78 ProtocolException -> L80 MalformedURLException -> L82 FileNotFoundException -> L84 SocketTimeoutException -> L86
    L45:
        int r110 = r17.read(r19);     // Catch: Throwable -> L73 Exception -> L76 IOException -> L78 ProtocolException -> L80 MalformedURLException -> L82 FileNotFoundException -> L84 SocketTimeoutException -> L86
        r22.element = r110;     // Catch: Throwable -> L73 Exception -> L76 IOException -> L78 ProtocolException -> L80 MalformedURLException -> L82 FileNotFoundException -> L84 SocketTimeoutException -> L86
        if (r110 <= 0) goto L57;
        InputStream r111 = r17;
        r13 = r13 + ((long) r110);
        if (r13 > r21) goto L49;
        r18.write(r19, 0, r110);     // Catch: Throwable -> L52 Exception -> L67 IOException -> L68 ProtocolException -> L69 MalformedURLException -> L70 FileNotFoundException -> L71 SocketTimeoutException -> L72
        r17 = r111;
    L52:
        th = th;
        r4 = r18;
        r17 = r111;
    L119:
        ha.a(r17);
        ha.a(r4);
        throw th;
    L71:
        BufferedOutputStream r112 = r18;
    L85:
        r17 = r111;
        r4 = r112;
    L113:
        Intrinsics.checkNotNullExpressionValue("h", "TAG");     // Catch: Throwable -> L104
        r20.a((byte) 2);     // Catch: Throwable -> L104
        b1 r24 = this.a;     // Catch: Throwable -> L104
    L103:
        r24.a(r20);     // Catch: Throwable -> L104
        BufferedOutputStream r25 = r4;
    L117:
        ha.a(r17);
        ha.a(r25);
        return;
    L70:
        r112 = r18;
    L83:
        r17 = r111;
        r4 = r112;
    L111:
        Intrinsics.checkNotNullExpressionValue("h", "TAG");     // Catch: Throwable -> L104
        r20.a((byte) 1);     // Catch: Throwable -> L104
        r24 = this.a;     // Catch: Throwable -> L104
    L69:
        r112 = r18;
    L81:
        r17 = r111;
        r4 = r112;
    L109:
        Intrinsics.checkNotNullExpressionValue("h", "TAG");     // Catch: Throwable -> L104
        r20.a((byte) 5);     // Catch: Throwable -> L104
        r24 = this.a;     // Catch: Throwable -> L104
    L72:
        r112 = r18;
    L87:
        r17 = r111;
        r4 = r112;
    L115:
        Intrinsics.checkNotNullExpressionValue("h", "TAG");     // Catch: Throwable -> L104
        r20.a((byte) 2);     // Catch: Throwable -> L104
        r24 = this.a;     // Catch: Throwable -> L104
    L68:
        r112 = r18;
    L79:
        r17 = r111;
        r4 = r112;
    L107:
        Intrinsics.checkNotNullExpressionValue("h", "TAG");     // Catch: Throwable -> L104
        r20.a((byte) 5);     // Catch: Throwable -> L104
        r24 = this.a;     // Catch: Throwable -> L104
    L67:
        r112 = r18;
    L77:
        r17 = r111;
        r4 = r112;
    L102:
        r20.a((byte) 0);     // Catch: Throwable -> L104
        r24 = this.a;     // Catch: Throwable -> L104
        goto L103
    L49:
        r20.a((byte) 4);     // Catch: Throwable -> L52 Exception -> L67 IOException -> L68 ProtocolException -> L69 MalformedURLException -> L70 FileNotFoundException -> L71 SocketTimeoutException -> L72
        r20.a(0);     // Catch: Throwable -> L52 Exception -> L67 IOException -> L68 ProtocolException -> L69 MalformedURLException -> L70 FileNotFoundException -> L71 SocketTimeoutException -> L72
        a(r16, r6, r18);     // Catch: Throwable -> L52 Exception -> L67 IOException -> L68 ProtocolException -> L69 MalformedURLException -> L70 FileNotFoundException -> L71 SocketTimeoutException -> L72
        this.a.a(r20);     // Catch: Throwable -> L52 Exception -> L67 IOException -> L68 ProtocolException -> L69 MalformedURLException -> L70 FileNotFoundException -> L71 SocketTimeoutException -> L72
        ha.a(r111);
        ha.a(r18);
        return;
    L57:
        r111 = r17;
        r18.flush();     // Catch: Throwable -> L64 Exception -> L67 IOException -> L68 ProtocolException -> L69 MalformedURLException -> L70 FileNotFoundException -> L71 SocketTimeoutException -> L72
        r6.disconnect();     // Catch: Throwable -> L64 Exception -> L67 IOException -> L68 ProtocolException -> L69 MalformedURLException -> L70 FileNotFoundException -> L71 SocketTimeoutException -> L72
        long r113 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L64 Exception -> L67 IOException -> L68 ProtocolException -> L69 MalformedURLException -> L70 FileNotFoundException -> L71 SocketTimeoutException -> L72
        fa r114 = new fa();     // Catch: Throwable -> L64 Exception -> L67 IOException -> L68 ProtocolException -> L69 MalformedURLException -> L70 FileNotFoundException -> L71 SocketTimeoutException -> L72
        r114.a(r6.getHeaderFields());     // Catch: Throwable -> L64 Exception -> L67 IOException -> L68 ProtocolException -> L69 MalformedURLException -> L70 FileNotFoundException -> L71 SocketTimeoutException -> L72
        r112 = r18;
        r20.a(b.a(r20, r16, r15, r113));     // Catch: Throwable -> L62 Exception -> L127 IOException -> L128 ProtocolException -> L129 MalformedURLException -> L130 FileNotFoundException -> L131 SocketTimeoutException -> L132
        r20.a(r113 - r15);     // Catch: Throwable -> L62 Exception -> L127 IOException -> L128 ProtocolException -> L129 MalformedURLException -> L130 FileNotFoundException -> L131 SocketTimeoutException -> L132
        b1 r26 = this.a;     // Catch: Throwable -> L62 Exception -> L127 IOException -> L128 ProtocolException -> L129 MalformedURLException -> L130 FileNotFoundException -> L131 SocketTimeoutException -> L132
        String r27 = r16.getAbsolutePath();     // Catch: Throwable -> L62 Exception -> L127 IOException -> L128 ProtocolException -> L129 MalformedURLException -> L130 FileNotFoundException -> L131 SocketTimeoutException -> L132
        Intrinsics.checkNotNullExpressionValue(r27, "file.absolutePath");     // Catch: Throwable -> L62 Exception -> L127 IOException -> L128 ProtocolException -> L129 MalformedURLException -> L130 FileNotFoundException -> L131 SocketTimeoutException -> L132
        r26.a(r114, r27, r20);     // Catch: Throwable -> L62 Exception -> L127 IOException -> L128 ProtocolException -> L129 MalformedURLException -> L130 FileNotFoundException -> L131 SocketTimeoutException -> L132
        r17 = r111;
        r25 = r112;
        goto L117
    L62:
        th = th;
    L66:
        r17 = r111;
    L75:
        r4 = r112;
    L64:
        th = th;
        r112 = r18;
        goto L66
    L84:
        r112 = r18;
        r111 = r17;
    L82:
        r112 = r18;
        r111 = r17;
    L80:
        r112 = r18;
        r111 = r17;
    L86:
        r112 = r18;
        r111 = r17;
    L78:
        r112 = r18;
        r111 = r17;
    L76:
        r112 = r18;
        r111 = r17;
    L73:
        th = th;
        r112 = r18;
    L94:
        r17 = r17;
    L93:
        r17 = r17;
    L92:
        r17 = r17;
    L95:
        r17 = r17;
    L91:
        r17 = r17;
    L90:
        r17 = r17;
    L88:
        th = th;
        goto L119
    L39:
        if (r16.delete() == false) goto L41;
        Intrinsics.checkNotNullExpressionValue("h", "TAG");     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
        goto L41
    L97:
        throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");     // Catch: Throwable -> L98 Exception -> L100 IOException -> L106 ProtocolException -> L108 MalformedURLException -> L110 FileNotFoundException -> L112 SocketTimeoutException -> L114
    L104:
        th = th;
    L112:
        r17 = null;
    L110:
        r17 = null;
    L108:
        r17 = null;
    L114:
        r17 = null;
    L106:
        r17 = null;
    L100:
        r17 = null;
    L98:
        th = th;
        r17 = null;
        goto L119
    L122:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final void a(File r3, HttpURLConnection r4, BufferedOutputStream r5) {
    L7:
        e = move-exception;
        w5.a.a(new g2(e));
        return;
    L3:
        if (r3.exists() == false) goto L5;
        boolean r6 = r3.delete();     // Catch: Exception -> L7
        Intrinsics.checkNotNullExpressionValue("h", "TAG");     // Catch: Exception -> L7
        Intrinsics.o("Deleted file: ", Boolean.valueOf(r6));     // Catch: Exception -> L7
    L5:
        r4.disconnect();     // Catch: Exception -> L7
        ha.a(r5);     // Catch: Exception -> L7
    }
}
