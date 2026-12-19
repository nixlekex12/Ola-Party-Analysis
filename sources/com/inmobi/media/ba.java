package com.inmobi.media;

import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class ba {

    @NotNull
    public static final ba a = null;

    static {
        a = new ba();
        Intrinsics.checkNotNullExpressionValue(ba.class.getSimpleName(), "NetworkClient::class.java.simpleName");
    }

    public ba() {
    }

    public final <T> gc<T> a(cc<T> r5, HttpURLConnection r6) {
        gc<T> r0 = new gc();
        int r1 = r6.getResponseCode();
        r0.d = Integer.valueOf(r1);
        r0.b = r6.getHeaderFields();
        r0.e = r6.getContentLength();
        if (r5.k == false) goto L6;
        return r0;
    L6:
        if (r1 != 200) goto L8;
        InputStream r7 = r6.getInputStream();
        Intrinsics.checkNotNullExpressionValue(r7, "httpURLConnection.inputStream");
        a(r0, r7);
    L29:
        return r0;
    L8:
        g4.a r2 = g4.b;
        if (400 <= r1) goto L11;
    L13:
        if (200 < r1) goto L15;
    L17:
        g4 r8 = g4.c.get(r1);
        if (r8 != null) goto L21;
        r8 = g4.e;
    L21:
        if (r8 != g4.k) goto L27;
        InputStream r9 = r6.getErrorStream();
        Intrinsics.checkNotNullExpressionValue(r9, "httpURLConnection.errorStream");
        a(r0, r9);
        String r3 = null;
        JSONObject r4 = new JSONObject(da.a(r0.c));     // Catch: JSONException -> L30
        if (r4.has("errorMessage") == false) goto L26;
        r3 = r4.getString("errorMessage");     // Catch: JSONException -> L30
    L26:
        ca r10 = new ca(r8, r3);
    L28:
        r0.a = r10;
        goto L29
    L27:
        r10 = new ca(r8, Intrinsics.o("HTTP:", Integer.valueOf(r1)));
        goto L28
    L15:
        if (300 <= r1) goto L17;
        r8 = g4.m;
        goto L21
    L11:
        if (500 <= r1) goto L13;
        r8 = g4.k;
        goto L21
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.inmobi.media.ha] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @WorkerThread
    @NotNull
    public final <T> gc<T> a(@NotNull cc<T> r10, @Nullable Function2<? super cc<?>, ? super Long, Unit> r11) {
        Intrinsics.checkNotNullParameter(r10, "request");
        String r0 = "REQUEST START, Attempt:" + (r10.m + 1) + ", Time:" + System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(r10, "<this>");
        Intrinsics.checkNotNullParameter(r0, RemoteMessageConst.MessageBody.MSG);
        r10.toString();
        ha r1 = ha.a;
        g4 r4 = r1.a();
        ?? r5 = 0;
        g4 r6 = null;
        if (r4 == null) goto L113;
        gc<T> r7 = new gc();
        r7.a = new ca(r4, "Network not reachable currently. Please try again.");
    L45:
        Intrinsics.checkNotNullParameter(r10, "<this>");
        Intrinsics.checkNotNullParameter("RESPONSE RECEIVED", RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r7, "response");
        r10.toString();
        r7.toString();
        Integer r2 = r7.d;
        boolean r3 = false;
        if (r2 != null) goto L49;
    L51:
        boolean r8 = false;
    L52:
        if (r8 == false) goto L54;
        return r7;
    L54:
        Integer r9 = r7.d;
        if (r9 == null) goto L61;
        if (r9.intValue() != 401) goto L61;
    L65:
        boolean r12 = true;
    L67:
        if (r12 == true) goto L90;
        IntRange r13 = new IntRange(500, 599);
        if (r9 != null) goto L72;
    L74:
        boolean r14 = false;
    L75:
        if (r14 == true) goto L90;
        ca r15 = r7.a;
        if (r15 != null) goto L80;
        g4 r16 = null;
    L82:
        if (r16 == g4.E) goto L90;
        List r17 = kotlin.collections.r.p(new g4[]{g4.f, g4.C, g4.D, g4.y});
        ca r18 = r7.a;
        if (r18 == null) goto L89;
        r6 = r18.a;
    L89:
        if (kotlin.collections.r.Y(r17, r6) == true) goto L90;
        boolean r19 = false;
    L92:
        if (r19 == true) goto L94;
        return r7;
    L94:
        int r20 = r10.m;
        cc.d r21 = r10.h;
        if (r21 != null) goto L98;
    L101:
        if (r3 == true) goto L103;
        return r7;
    L103:
        if (r21 == null) goto L108;
        if (r11 == null) goto L108;
        r11.invoke(r10, Long.valueOf((long) (((double) r21.b) * Math.pow(r21.c, r20))));
    L108:
        r10.m++;
        r7.a = new ca(g4.o, "Retry Attempted");
        return r7;
    L98:
        if (r20 >= r21.a) goto L101;
        r3 = true;
        goto L101
    L80:
        r16 = r15.a;
        goto L82
    L72:
        if (r13.i(r9.intValue()) == false) goto L74;
        r14 = true;
    L90:
        r19 = true;
    L61:
        if (r9 != null) goto L64;
    L66:
        r12 = false;
        goto L67
    L64:
        if (r9.intValue() != 403) goto L66;
    L49:
        if (r2.intValue() != 200) goto L51;
        r8 = true;
        goto L52
    L113:
        HttpURLConnection r22 = a(r10, da.a(r10.d, r10.a));     // Catch: Throwable -> L20 Error -> L22 Exception -> L26 OutOfMemoryError -> L29 IOException -> L32 SocketTimeoutException -> L35
        r22.setInstanceFollowRedirects(r10.g);     // Catch: Error -> L10 Exception -> L12 OutOfMemoryError -> L14 IOException -> L16 SocketTimeoutException -> L18 Throwable -> L40
        if (r10.b != cc.b.b) goto L8;
        a(r10.e, r22, da.a(r10));     // Catch: Error -> L10 Exception -> L12 OutOfMemoryError -> L14 IOException -> L16 SocketTimeoutException -> L18 Throwable -> L40
    L8:
        r7 = a(r10, r22);     // Catch: Error -> L10 Exception -> L12 OutOfMemoryError -> L14 IOException -> L16 SocketTimeoutException -> L18 Throwable -> L40
    L9:
        r1.a(r22);
        goto L45
    L14:
        e = e;
    L31:
        r7 = new gc();     // Catch: Throwable -> L40
        ca r23 = new ca(g4.g, e.getLocalizedMessage());     // Catch: Throwable -> L40
    L25:
        r7.a = r23;     // Catch: Throwable -> L40
        r1 = ha.a;
    L18:
        e = e;
    L37:
        r7 = new gc();     // Catch: Throwable -> L40
        r23 = new ca(g4.E, e.getLocalizedMessage());     // Catch: Throwable -> L40
    L16:
        e = e;
    L34:
        r7 = new gc();     // Catch: Throwable -> L40
        r23 = new ca(g4.f, e.getLocalizedMessage());     // Catch: Throwable -> L40
    L10:
        e = e;
    L24:
        r7 = new gc();     // Catch: Throwable -> L40
        r23 = new ca(g4.e, e.getLocalizedMessage());     // Catch: Throwable -> L40
    L12:
        e = e;
    L28:
        r7 = new gc();     // Catch: Throwable -> L40
        r23 = new ca(g4.e, e.getLocalizedMessage());     // Catch: Throwable -> L40
        goto L25
    L29:
        e = e;
        r22 = null;
    L22:
        e = e;
        r22 = null;
    L35:
        e = e;
        r22 = null;
    L32:
        e = e;
        r22 = null;
    L26:
        e = e;
        r22 = null;
    L20:
        th = th;
    L42:
        ha.a.a(r5);
        throw th;
    L40:
        th = th;
        r5 = r4;
        goto L42
    }

    public final <T> HttpURLConnection a(cc<T> r4, String r5) throws IOException {
        URLConnection r6 = new URL(r5).openConnection();
        if (r6 == null) goto L16;
        HttpURLConnection r7 = (HttpURLConnection) r6;
        r7.setConnectTimeout(r4.i);
        r7.setReadTimeout(r4.j);
        r7.setUseCaches(false);
        Map<String, String> r0 = r4.c;
        if (r0 == null) goto L11;
        Iterator<Map.Entry<String, String>> r1 = r0.entrySet().iterator();
    L9:
        if (r1.hasNext() == false) goto L11;
        Map.Entry<String, String> r2 = r1.next();
        r7.setRequestProperty(r2.getKey(), r2.getValue());
    L11:
        r7.setRequestMethod(r4.b.name());
        if (cc.b.a == r4.b) goto L14;
        r7.setDoOutput(true);
        r7.setDoInput(true);
    L14:
        return r7;
    L16:
        throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
    }

    public final <T> void a(gc<T> r6, InputStream r7) throws IOException {
        ha r0 = ha.a;
        byte[] r1 = r0.a(r7);
        ha.a(r7);
        boolean r2 = true;
        if (r1 != null) goto L6;
    L12:
        r2 = false;
    L13:
        if (r2 == false) goto L29;
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Map<String, ? extends List<String>> r3 = r6.b;
        String r4 = null;
        if (r3 != null) goto L17;
        List<String> r5 = null;
    L18:
        if (r5 == null) goto L22;
        r4 = r5.get(0);
    L22:
        if (Intrinsics.c(r4, "gzip") == false) goto L26;
        r1 = r0.a(r1);
        if (r1 != null) goto L26;
        r6.a = new ca(g4.j, "Failed to uncompress gzip response");
    L26:
        if (r1 == null) goto L30;
        r6.c = r1;
        return;
    L30:
        return;
    L17:
        r5 = r3.get("Content-Encoding");
        goto L18
    L29:
        return;
    L6:
        if (r1.length != 0) goto L8;
        boolean r8 = true;
    L10:
        if ((!r8) != true) goto L12;
    L8:
        r8 = false;
        goto L10
    }

    public final void a(String r3, HttpURLConnection r4, boolean r5) throws IOException, SecurityException {
        if (r5 == false) goto L5;
        OutputStream r6 = new GZIPOutputStream(r4.getOutputStream(), 4096);     // Catch: Throwable -> L13
    L6:
        OutputStream r0 = r6;
        Charset r7 = kotlin.text.b.b;     // Catch: Throwable -> L13
        if (r3 == null) goto L12;
        byte[] r8 = r3.getBytes(r7);     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r8, "(this as java.lang.String).getBytes(charset)");     // Catch: Throwable -> L13
        r0.write(r8);     // Catch: Throwable -> L13
        r0.flush();     // Catch: Throwable -> L13
        ha.a(r0);
        return;
    L12:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Throwable -> L13
    L5:
        r6 = new BufferedOutputStream(r4.getOutputStream());     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        ha.a(null);
        throw th;
    }
}
