package com.hiyo.grace.bridge;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.hago.kmmbase.LocalStorage;
import com.hiyo.grace.Request;
import com.hiyo.grace.e0;
import com.hiyo.grace.s1;
import com.hiyo.grace.v0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class d {
    @Nullable
    public static final String a(@Nullable String r3, @Nullable Map<String, String> r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r4 != null) goto L7;
    L10:
        boolean r0 = true;
    L11:
        if (r0 == false) goto L22;
        return r3;
    L22:
        Uri.Builder r1 = Uri.parse(r3).buildUpon();     // Catch: Exception -> L19
        Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();     // Catch: Exception -> L19
    L15:
        if (r5.hasNext() == false) goto L17;
        Map.Entry<String, String> r2 = r5.next();     // Catch: Exception -> L19
        r1.appendQueryParameter(r2.getKey(), r2.getValue());     // Catch: Exception -> L19
        goto L15
    L17:
        return r1.build().toString();
    L19:
        e = move-exception;
        e.printStackTrace();
        return r3;
    L7:
        if (r4.isEmpty() == true) goto L10;
        r0 = false;
        goto L11
    }

    @NotNull
    public static final String b(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.URL);
        String r2 = Uri.encode(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "encode(url)");
        return r2;
    }

    @Nullable
    public static final String c() {
        Context r0 = com.hiyo.grace.b.a.a();
        if (r0 == null) goto L7;
        File r1 = r0.getCacheDir();
        if (r1 == null) goto L7;
        return r1.getAbsolutePath();
    L7:
        return null;
    }

    @Nullable
    public static final String d(@Nullable String r0) {
        return Uri.parse(r0).getHost();
    L4:
        return null;
    }

    @Nullable
    public static final LocalStorage e() {
        return i.a.a();
    }

    public static final <T> boolean f(@NotNull Request<T> r1) {
        Intrinsics.checkNotNullParameter(r1, "request");
        return !Intrinsics.c(e0.a.h(r1.getClass()), s1.class);
    }

    public static final boolean g() {
        return v0.d(v0.a, null, 1, null);
    }

    @NotNull
    public static final List<String> h(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "hostname");
        List<InetAddress> r0 = e0.a.n(r4);     // Catch: NullPointerException -> L13
        if (r0 == null) goto L12;
        ArrayList r1 = new ArrayList();     // Catch: NullPointerException -> L13
        Iterator<T> r2 = r0.iterator();     // Catch: NullPointerException -> L13
    L7:
        if (r2.hasNext() == false) goto L22;
        String r3 = ((InetAddress) r2.next()).getHostAddress();     // Catch: NullPointerException -> L13
        if (r3 == null) goto L7;
        r1.add(r3);     // Catch: NullPointerException -> L13
        goto L7
    L22:
        return r1;
    L12:
        return r.m();
    L13:
        e = move-exception;
        UnknownHostException r5 = new UnknownHostException("Broken system behaviour for dns lookup of " + r4);
        r5.initCause(e);
        throw r5;
    }

    @Nullable
    public static final String i(@Nullable String r7, @Nullable String r8) {
        if (TextUtils.isEmpty(r7) == false) goto L5;
        return r7;
    L5:
        if (TextUtils.isEmpty(r8) == true) goto L31;
        URL r0 = new URL(r7);     // Catch: MalformedURLException -> L27
        Intrinsics.e(r8);     // Catch: MalformedURLException -> L27
        boolean r2 = true;
        if (kotlin.text.h.z(r8, r0.getHost(), true) == false) goto L10;
        return r7;
    L10:
        int r3 = -1;
        if (kotlin.text.h.U(r8, ":", false, 2, null) == false) goto L13;
        URL r1 = new URL("http://" + r8);     // Catch: MalformedURLException -> L27
        r8 = r1.getHost();     // Catch: MalformedURLException -> L27
        int r4 = r1.getPort();     // Catch: MalformedURLException -> L27
    L14:
        boolean r5 = Intrinsics.c(r0.getProtocol(), "https");     // Catch: MalformedURLException -> L27
        if (r4 != 443) goto L18;
        if (r5 == false) goto L18;
    L22:
        if (r2 == true) goto L25;
        r3 = r4;
    L25:
        return new URL(r0.getProtocol(), r8, r3, r0.getFile()).toString();
    L18:
        if (r4 != 80) goto L21;
        if (r5 == false) goto L22;
    L21:
        r2 = false;
        goto L22
    L13:
        r4 = -1;
    L32:
        return r7;
    L31:
        return r7;
    }

    @NotNull
    public static final byte[] j(@NotNull String r1, @NotNull a r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "charset");
        Charset r3 = Charset.forName(r2.a());
        Intrinsics.checkNotNullExpressionValue(r3, "forName(charset.name)");
        byte[] r4 = r1.getBytes(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).getBytes(charset)");
        return r4;
    }

    @NotNull
    public static final String k(@NotNull byte[] r1, @NotNull a r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "charset");
        Charset r3 = Charset.forName(r2.a());
        Intrinsics.checkNotNullExpressionValue(r3, "forName(charset.name)");
        return new String(r1, r3);
    }
}
