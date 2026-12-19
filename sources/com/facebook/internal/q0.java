package com.facebook.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.login.DefaultAudience;
import com.facebook.login.LoginTargetApp;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class q0 {

    @NotNull
    public static final q0 a = null;
    private static final String b = null;

    @NotNull
    private static final List<e> c = null;

    @NotNull
    private static final List<e> d = null;

    @NotNull
    private static final Map<String, List<e>> e = null;

    @NotNull
    private static final AtomicBoolean f = null;

    @NotNull
    private static final Integer[] g = null;

    @Metadata
    private static final class a extends e {
        public a() {
        }

        @Override // com.facebook.internal.q0.e
        public /* bridge */ /* synthetic */ String c() {
            return (String) g();
        }

        @Override // com.facebook.internal.q0.e
        @NotNull
        public String d() {
            return "com.facebook.arstudio.player";
        }

        @Nullable
        public Void g() {
            return null;
        }
    }

    @Metadata
    private static final class b extends e {
        public b() {
        }

        @Override // com.facebook.internal.q0.e
        @NotNull
        public String c() {
            return "com.instagram.platform.AppAuthorizeActivity";
        }

        @Override // com.facebook.internal.q0.e
        @NotNull
        public String d() {
            return "com.instagram.android";
        }

        @Override // com.facebook.internal.q0.e
        @NotNull
        public String e() {
            return "token,signed_request,graph_domain,granted_scopes";
        }
    }

    @Metadata
    private static final class c extends e {
        public c() {
        }

        private final boolean g() {
            if (com.facebook.w.l().getApplicationInfo().targetSdkVersion < 30) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.facebook.internal.q0.e
        @NotNull
        public String c() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // com.facebook.internal.q0.e
        @NotNull
        public String d() {
            return "com.facebook.katana";
        }

        @Override // com.facebook.internal.q0.e
        public void f() {
            if (g() == false) goto L6;
            Log.w(q0.c(), "Apps that target Android API 30+ (Android 11+) cannot call Facebook native apps unless the package visibility needs are declared. Please follow https://developers.facebook.com/docs/android/troubleshooting/#faq_267321845055988 to make the declaration.");
            return;
        }
    }

    @Metadata
    private static final class d extends e {
        public d() {
        }

        @Override // com.facebook.internal.q0.e
        public /* bridge */ /* synthetic */ String c() {
            return (String) g();
        }

        @Override // com.facebook.internal.q0.e
        @NotNull
        public String d() {
            return "com.facebook.orca";
        }

        @Nullable
        public Void g() {
            return null;
        }
    }

    @Metadata
    public static abstract class e {

        @Nullable
        private TreeSet<Integer> a;

        public e() {
        }

        public final synchronized void a(boolean r2) {
            monitor-enter(this);
            if (r2 == false) goto L26;
        L11:
            this.a = q0.b(q0.a, this);     // Catch: Throwable -> L23
        L12:
            TreeSet<Integer> r3 = this.a;     // Catch: Throwable -> L23
            if (r3 != null) goto L15;
        L18:
            boolean r4 = true;
        L19:
            if (r4 == false) goto L21;
            f();     // Catch: Throwable -> L23
        L23:
            th = move-exception;
            throw th;
        L21:
            monitor-exit(this);
            return;
        L15:
            if (r3.isEmpty() == true) goto L18;
            r4 = false;
            goto L19
        L26:
            TreeSet<Integer> r5 = this.a;     // Catch: Throwable -> L23
            if (r5 == null) goto L11;
            if (r5 != null) goto L8;
            Boolean r6 = null;
        L10:
            if (Intrinsics.c(r6, Boolean.FALSE) == true) goto L12;
        L8:
            r6 = Boolean.valueOf(r5.isEmpty());     // Catch: Throwable -> L23
            goto L10
        }

        @Nullable
        public final TreeSet<Integer> b() {
            TreeSet<Integer> r0 = this.a;
            if (r0 == null) goto L9;
            if (r0 != null) goto L6;
            Boolean r1 = null;
        L8:
            if (Intrinsics.c(r1, Boolean.FALSE) == false) goto L9;
        L11:
            return this.a;
        L6:
            r1 = Boolean.valueOf(r0.isEmpty());
        L9:
            a(false);
            goto L11
        }

        @Nullable
        public abstract String c();

        @NotNull
        public abstract String d();

        @NotNull
        public String e() {
            return "id_token,token,signed_request,graph_domain";
        }

        public void f() {
        }
    }

    @Metadata
    public static final class f {

        @NotNull
        public static final a c = null;

        @Nullable
        private e a;
        private int b;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            @JvmStatic
            @NotNull
            public final f a(@Nullable e r3, int r4) {
                f r0 = new f(null);
                f.a(r0, r3);
                f.b(r0, r4);
                return r0;
            }

            @JvmStatic
            @NotNull
            public final f b() {
                f r0 = new f(null);
                f.b(r0, -1);
                return r0;
            }
        }

        static {
            c = new a(null);
        }

        private f() {
        }

        public /* synthetic */ f(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void a(f r0, e r1) {
            r0.a = r1;
        }

        public static final /* synthetic */ void b(f r0, int r1) {
            r0.b = r1;
        }

        @Nullable
        public final e c() {
            return this.a;
        }

        public final int d() {
            return this.b;
        }
    }

    @Metadata
    private static final class g extends e {
        public g() {
        }

        @Override // com.facebook.internal.q0.e
        @NotNull
        public String c() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // com.facebook.internal.q0.e
        @NotNull
        public String d() {
            return "com.facebook.wakizashi";
        }
    }

    static {
        q0 r0 = new q0();
        a = r0;
        b = q0.class.getName();
        c = r0.f();
        d = r0.e();
        e = r0.d();
        f = new AtomicBoolean(false);
        g = new Integer[]{20210906, 20171115, 20170417, 20170411, 20170213, 20161017, 20160327, 20150702, 20150401, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140313, 20140204, 20131107, 20131024, 20130618, 20130502, 20121101};
    }

    private q0() {
    }

    @JvmStatic
    @Nullable
    public static final Bundle A(@NotNull Intent r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L14;
        return null;
    L14:
        Intrinsics.checkNotNullParameter(r3, "resultIntent");     // Catch: Throwable -> L11
        int r1 = z(r3);     // Catch: Throwable -> L11
        Bundle r4 = r3.getExtras();     // Catch: Throwable -> L11
        if (C(r1) == false) goto L16;
        if (r4 == null) goto L17;
        return r4.getBundle("com.facebook.platform.protocol.RESULT_ARGS");
    L17:
        return r4;
    L16:
        return r4;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return null;
    }

    @JvmStatic
    public static final boolean B(@NotNull Intent r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L16;
        return false;
    L16:
        Intrinsics.checkNotNullParameter(r4, "resultIntent");     // Catch: Throwable -> L13
        Bundle r1 = q(r4);     // Catch: Throwable -> L13
        if (r1 != null) goto L8;
        Boolean r2 = null;
    L9:
        if (r2 != null) goto L12;
        return r4.hasExtra("com.facebook.platform.status.ERROR_TYPE");
    L12:
        return r2.booleanValue();
    L8:
        r2 = Boolean.valueOf(r1.containsKey("error"));     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return false;
    }

    @JvmStatic
    public static final boolean C(int r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L14;
        return false;
    L14:
        if (kotlin.collections.j.B(g, Integer.valueOf(r4)) == true) goto L8;
        return false;
    L8:
        if (r4 < 20140701) goto L17;
        return true;
    L17:
        return false;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return false;
    }

    @JvmStatic
    public static final void D(@NotNull Intent r5, @Nullable String r6, @Nullable String r7, int r8, @Nullable Bundle r9) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L20;
        return;
    L20:
        Intrinsics.checkNotNullParameter(r5, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);     // Catch: Throwable -> L17
        String r1 = com.facebook.w.m();     // Catch: Throwable -> L17
        String r2 = com.facebook.w.n();     // Catch: Throwable -> L17
        r5.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", r8).putExtra("com.facebook.platform.protocol.PROTOCOL_ACTION", r7).putExtra("com.facebook.platform.extra.APPLICATION_ID", r1);     // Catch: Throwable -> L17
        if (C(r8) == false) goto L11;
        Bundle r10 = new Bundle();     // Catch: Throwable -> L17
        r10.putString("action_id", r6);     // Catch: Throwable -> L17
        z0.s0(r10, "app_name", r2);     // Catch: Throwable -> L17
        r5.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", r10);     // Catch: Throwable -> L17
        if (r9 != null) goto L10;
        r9 = new Bundle();     // Catch: Throwable -> L17
    L10:
        r5.putExtra("com.facebook.platform.protocol.METHOD_ARGS", r9);     // Catch: Throwable -> L17
        return;
    L11:
        r5.putExtra("com.facebook.platform.protocol.CALL_ID", r6);     // Catch: Throwable -> L17
        if (z0.e0(r2) == true) goto L14;
        r5.putExtra("com.facebook.platform.extra.APPLICATION_NAME", r2);     // Catch: Throwable -> L17
    L14:
        if (r9 == null) goto L22;
        r5.putExtras(r9);     // Catch: Throwable -> L17
        return;
    L22:
        return;
    L17:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
    }

    @JvmStatic
    public static final void E() {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L13;
        return;
    L13:
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return;
    L6:
        if (f.compareAndSet(false, true) == true) goto L8;
        return;
    L8:
        com.facebook.w.u().execute(new p0());     // Catch: Throwable -> L10
    }

    private static final void F() {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L19;
        return;
    L19:
        Iterator<e> r2 = c.iterator();     // Catch: Throwable -> L13
    L8:
        if (r2.hasNext() == false) goto L11;
        r2.next().a(true);     // Catch: Throwable -> L13
    L11:
        f.set(false);     // Catch: Throwable -> L16
        return;
    L13:
        th = move-exception;
        f.set(false);     // Catch: Throwable -> L16
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
    }

    @JvmStatic
    @Nullable
    public static final Intent G(@NotNull Context r3, @Nullable Intent r4, @Nullable e r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L18;
        return null;
    L18:
        Intrinsics.checkNotNullParameter(r3, "context");     // Catch: Throwable -> L15
        if (r4 != null) goto L8;
        return null;
    L8:
        ResolveInfo r0 = r3.getPackageManager().resolveActivity(r4, 0);     // Catch: Throwable -> L15
        if (r0 != null) goto L11;
        return null;
    L11:
        n r2 = n.a;     // Catch: Throwable -> L15
        String r1 = r0.activityInfo.packageName;     // Catch: Throwable -> L15
        Intrinsics.checkNotNullExpressionValue(r1, "resolveInfo.activityInfo.packageName");     // Catch: Throwable -> L15
        if (n.a(r3, r1) == false) goto L14;
        return r4;
    L14:
        return null;
    L15:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Intent H(@NotNull Context r3, @Nullable Intent r4, @Nullable e r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L18;
        return null;
    L18:
        Intrinsics.checkNotNullParameter(r3, "context");     // Catch: Throwable -> L15
        if (r4 != null) goto L8;
        return null;
    L8:
        ResolveInfo r0 = r3.getPackageManager().resolveService(r4, 0);     // Catch: Throwable -> L15
        if (r0 != null) goto L11;
        return null;
    L11:
        n r2 = n.a;     // Catch: Throwable -> L15
        String r1 = r0.serviceInfo.packageName;     // Catch: Throwable -> L15
        Intrinsics.checkNotNullExpressionValue(r1, "resolveInfo.serviceInfo.packageName");     // Catch: Throwable -> L15
        if (n.a(r3, r1) == false) goto L14;
        return r4;
    L14:
        return null;
    L15:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return null;
    }

    public static /* synthetic */ void a() {
        F();
    }

    public static final /* synthetic */ TreeSet b(q0 r3, e r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L10;
        return null;
    L10:
        return r3.p(r4);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return null;
    }

    public static final /* synthetic */ String c() {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L10;
        return null;
    L10:
        return b;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return null;
    }

    private final Map<String, List<e>> d() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return null;
    L10:
        HashMap r0 = new HashMap();     // Catch: Throwable -> L7
        ArrayList r2 = new ArrayList();     // Catch: Throwable -> L7
        r2.add(new d());     // Catch: Throwable -> L7
        List<e> r4 = c;     // Catch: Throwable -> L7
        r0.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", r4);     // Catch: Throwable -> L7
        r0.put("com.facebook.platform.action.request.FEED_DIALOG", r4);     // Catch: Throwable -> L7
        r0.put("com.facebook.platform.action.request.LIKE_DIALOG", r4);     // Catch: Throwable -> L7
        r0.put("com.facebook.platform.action.request.APPINVITES_DIALOG", r4);     // Catch: Throwable -> L7
        r0.put("com.facebook.platform.action.request.MESSAGE_DIALOG", r2);     // Catch: Throwable -> L7
        r0.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", r2);     // Catch: Throwable -> L7
        r0.put("com.facebook.platform.action.request.CAMERA_EFFECT", d);     // Catch: Throwable -> L7
        r0.put("com.facebook.platform.action.request.SHARE_STORY", r4);     // Catch: Throwable -> L7
        return r0;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final List<e> e() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L11;
        return null;
    L11:
        ArrayList r0 = kotlin.collections.r.g(new e[]{new a()});     // Catch: Throwable -> L8
        r0.addAll(f());     // Catch: Throwable -> L8
        return r0;
    L8:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final List<e> f() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L11;
        return null;
    L11:
        return kotlin.collections.r.g(new e[]{new c(), new g()});
    L8:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final Uri g(e r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return null;
    L10:
        Uri r5 = Uri.parse("content://" + r4.d() + ".provider.PlatformProvider/versions");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullExpressionValue(r5, "parse(CONTENT_SCHEME + appInfo.getPackage() + PLATFORM_PROVIDER_VERSIONS)");     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @JvmStatic
    public static final int h(@Nullable TreeSet<Integer> r8, int r9, @NotNull int[] r10) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L27;
        return 0;
    L27:
        Intrinsics.checkNotNullParameter(r10, "versionSpec");     // Catch: Throwable -> L24
        if (r8 != null) goto L8;
        return -1;
    L8:
        int r3 = r10.length - 1;     // Catch: Throwable -> L24
        Iterator<Integer> r11 = r8.descendingIterator();     // Catch: Throwable -> L24
        int r4 = -1;
    L10:
        if (r11.hasNext() == false) goto L36;
        Integer r5 = r11.next();     // Catch: Throwable -> L24
        Intrinsics.checkNotNullExpressionValue(r5, "fbAppVersion");     // Catch: Throwable -> L24
        r4 = Math.max(r4, r5.intValue());     // Catch: Throwable -> L24
    L12:
        if (r3 < 0) goto L16;
        if (r10[r3] <= r5.intValue()) goto L16;
        r3 = r3 - 1;     // Catch: Throwable -> L24
    L16:
        if (r3 < 0) goto L17;
        if (r10[r3] != r5.intValue()) goto L10;
        if ((r3 % 2) != 0) goto L35;
        return Math.min(r4, r9);
    L35:
        return -1;
    L17:
        return -1;
    L36:
        return -1;
    L24:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return 0;
    }

    @JvmStatic
    @Nullable
    public static final Bundle i(@Nullable FacebookException r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L5;
        return null;
    L5:
        if (r5 != null) goto L14;
        return null;
    L14:
        Bundle r1 = new Bundle();     // Catch: Throwable -> L11
        r1.putString("error_description", r5.toString());     // Catch: Throwable -> L11
        if ((r5 instanceof FacebookOperationCanceledException) == false) goto L10;
        r1.putString("error_type", "UserCanceled");     // Catch: Throwable -> L11
    L10:
        return r1;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Intent j(@NotNull Context r22, @NotNull String r23, @NotNull Collection<String> r24, @NotNull String r25, boolean r26, boolean r27, @NotNull DefaultAudience r28, @NotNull String r29, @NotNull String r30, @Nullable String r31, boolean r32, boolean r33, boolean r34) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L10;
        return null;
    L10:
        Intrinsics.checkNotNullParameter(r22, "context");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r23, "applicationId");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r24, "permissions");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r25, "e2e");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r28, "defaultAudience");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r29, "clientState");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r30, "authType");     // Catch: Throwable -> L7
        b r2 = new b();     // Catch: Throwable -> L7
        return G(r22, a.k(r2, r23, r24, r25, r27, r28, r29, r30, false, r31, r32, LoginTargetApp.INSTAGRAM, r33, r34, "", null, null), r2);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return null;
    }

    private final Intent k(e r6, String r7, Collection<String> r8, String r9, boolean r10, DefaultAudience r11, String r12, String r13, boolean r14, String r15, boolean r16, LoginTargetApp r17, boolean r18, boolean r19, String r20, String r21, String r22) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L29;
        return null;
    L29:
        String r0 = r6.c();     // Catch: Throwable -> L26
        if (r0 != null) goto L8;
        return null;
    L8:
        Intent r1 = new Intent().setClassName(r6.d(), r0).putExtra("client_id", r7);     // Catch: Throwable -> L26
        Intrinsics.checkNotNullExpressionValue(r1, "Intent()\n            .setClassName(appInfo.getPackage(), activityName)\n            .putExtra(FACEBOOK_PROXY_AUTH_APP_ID_KEY, applicationId)");     // Catch: Throwable -> L26
        r1.putExtra("facebook_sdk_version", com.facebook.w.C());     // Catch: Throwable -> L26
        if (z0.f0(r8) == true) goto L12;
        r1.putExtra("scope", TextUtils.join(",", r8));     // Catch: Throwable -> L26
    L12:
        if (z0.e0(r9) == true) goto L14;
        r1.putExtra("e2e", r9);     // Catch: Throwable -> L26
    L14:
        r1.putExtra("state", r12);     // Catch: Throwable -> L26
        r1.putExtra("response_type", r6.e());     // Catch: Throwable -> L26
        r1.putExtra("nonce", r20);     // Catch: Throwable -> L26
        r1.putExtra("return_scopes", "true");     // Catch: Throwable -> L26
        if (r10 == false) goto L17;
        r1.putExtra("default_audience", r11.getNativeProtocolAudience());     // Catch: Throwable -> L26
    L17:
        r1.putExtra("legacy_override", com.facebook.w.x());     // Catch: Throwable -> L26
        r1.putExtra("auth_type", r13);     // Catch: Throwable -> L26
        if (r14 == false) goto L20;
        r1.putExtra("fail_on_logged_out", true);     // Catch: Throwable -> L26
    L20:
        r1.putExtra("messenger_page_id", r15);     // Catch: Throwable -> L26
        r1.putExtra("reset_messenger_state", r16);     // Catch: Throwable -> L26
        if (r18 == false) goto L23;
        r1.putExtra("fx_app", r17.toString());     // Catch: Throwable -> L26
    L23:
        if (r19 == false) goto L25;
        r1.putExtra("skip_dedupe", true);     // Catch: Throwable -> L26
    L25:
        return r1;
    L26:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Intent l(@NotNull Context r5, @Nullable String r6, @Nullable String r7, @Nullable f r8, @Nullable Bundle r9) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L19;
        return null;
    L19:
        Intrinsics.checkNotNullParameter(r5, "context");     // Catch: Throwable -> L16
        if (r8 != null) goto L8;
        return null;
    L8:
        e r1 = r8.c();     // Catch: Throwable -> L16
        if (r1 != null) goto L11;
        return null;
    L11:
        Intent r10 = G(r5, new Intent().setAction("com.facebook.platform.PLATFORM_ACTIVITY").setPackage(r1.d()).addCategory("android.intent.category.DEFAULT"), r1);     // Catch: Throwable -> L16
        if (r10 != null) goto L14;
        return null;
    L14:
        D(r10, r6, r7, r8.d(), r9);     // Catch: Throwable -> L16
        return r10;
    L16:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Intent m(@NotNull Context r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L15;
        return null;
    L15:
        Intrinsics.checkNotNullParameter(r6, "context");     // Catch: Throwable -> L12
        Iterator<e> r1 = c.iterator();     // Catch: Throwable -> L12
    L7:
        if (r1.hasNext() == false) goto L11;
        e r3 = r1.next();     // Catch: Throwable -> L12
        Intent r4 = H(r6, new Intent("com.facebook.platform.PLATFORM_SERVICE").setPackage(r3.d()).addCategory("android.intent.category.DEFAULT"), r3);     // Catch: Throwable -> L12
        if (r4 == null) goto L7;
        return r4;
    L11:
        return null;
    L12:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Intent n(@NotNull Intent r5, @Nullable Bundle r6, @Nullable FacebookException r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L18;
        return null;
    L18:
        Intrinsics.checkNotNullParameter(r5, "requestIntent");     // Catch: Throwable -> L15
        UUID r1 = r(r5);     // Catch: Throwable -> L15
        if (r1 != null) goto L8;
        return null;
    L8:
        Intent r3 = new Intent();     // Catch: Throwable -> L15
        r3.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", z(r5));     // Catch: Throwable -> L15
        Bundle r8 = new Bundle();     // Catch: Throwable -> L15
        r8.putString("action_id", r1.toString());     // Catch: Throwable -> L15
        if (r7 == null) goto L11;
        r8.putBundle("error", i(r7));     // Catch: Throwable -> L15
    L11:
        r3.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", r8);     // Catch: Throwable -> L15
        if (r6 == null) goto L14;
        r3.putExtra("com.facebook.platform.protocol.RESULT_ARGS", r6);     // Catch: Throwable -> L15
    L14:
        return r3;
    L15:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final List<Intent> o(@Nullable Context r21, @NotNull String r22, @NotNull Collection<String> r23, @NotNull String r24, boolean r25, boolean r26, @NotNull DefaultAudience r27, @NotNull String r28, @NotNull String r29, boolean r30, @Nullable String r31, boolean r32, boolean r33, boolean r34, @Nullable String r35, @Nullable String r36, @Nullable String r37) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L17;
        return null;
    L17:
        Intrinsics.checkNotNullParameter(r22, "applicationId");     // Catch: Throwable -> L14
        Intrinsics.checkNotNullParameter(r23, "permissions");     // Catch: Throwable -> L14
        Intrinsics.checkNotNullParameter(r24, "e2e");     // Catch: Throwable -> L14
        Intrinsics.checkNotNullParameter(r27, "defaultAudience");     // Catch: Throwable -> L14
        Intrinsics.checkNotNullParameter(r28, "clientState");     // Catch: Throwable -> L14
        Intrinsics.checkNotNullParameter(r29, "authType");     // Catch: Throwable -> L14
        List<e> r0 = c;     // Catch: Throwable -> L14
        ArrayList r9 = new ArrayList();     // Catch: Throwable -> L14
        Iterator<T> r1 = r0.iterator();     // Catch: Throwable -> L14
    L7:
        if (r1.hasNext() == false) goto L13;
        e r4 = (e) r1.next();     // Catch: Throwable -> L14
        ArrayList r2 = r9;
        Intent r3 = a.k(r4, r22, r23, r24, r26, r27, r28, r29, r30, r31, r32, LoginTargetApp.FACEBOOK, r33, r34, r35, r36, r37);     // Catch: Throwable -> L14
        if (r3 == null) goto L11;
        r2.add(r3);     // Catch: Throwable -> L14
    L11:
        r9 = r2;
        goto L7
    L13:
        return r9;
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return null;
    }

    private final TreeSet<Integer> p(e r13) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L44;
        return null;
    L44:
        TreeSet<Integer> r2 = new TreeSet();     // Catch: Throwable -> L41
        ContentResolver r5 = com.facebook.w.l().getContentResolver();     // Catch: Throwable -> L41
        String[] r7 = {"version"};     // Catch: Throwable -> L41
        Uri r6 = g(r13);     // Catch: Throwable -> L41
    L35:
        th = th;
        Cursor r0 = null;
    L37:
        if (r0 == null) goto L40;
        r0.close();     // Catch: Throwable -> L41
    L40:
        throw th;     // Catch: Throwable -> L41
    L46:
        ProviderInfo r14 = com.facebook.w.l().getPackageManager().resolveContentProvider(Intrinsics.o(r13.d(), ".provider.PlatformProvider"), 0);     // Catch: RuntimeException -> L10 Throwable -> L35
    L13:
        if (r14 != null) goto L50;
        Cursor r15 = null;
    L31:
        if (r15 == null) goto L34;
        r15.close();     // Catch: Throwable -> L41
    L34:
        return r2;
    L50:
        r15 = r5.query(r6, r7, null, null, null);     // Catch: IllegalArgumentException -> L17 SecurityException -> L18 NullPointerException -> L20 Throwable -> L35
    L23:
        if (r15 == null) goto L31;
    L48:
    L28:
        th = move-exception;
        r0 = r15;
        th = th;
        goto L37
    L25:
        if (r15.moveToNext() == false) goto L31;
        r2.add(Integer.valueOf(r15.getInt(r15.getColumnIndex("version"))));     // Catch: Throwable -> L28
        goto L48
    L17:
        String r16 = b;     // Catch: Throwable -> L35
    L19:
        Log.e(r16, "Failed to query content resolver.");     // Catch: Throwable -> L35
        r15 = null;
    L20:
        r16 = b;     // Catch: Throwable -> L35
    L18:
        r16 = b;     // Catch: Throwable -> L35
        goto L19
    L10:
        e = move-exception;
        Log.e(b, "Failed to query content resolver.", e);     // Catch: Throwable -> L35
        r14 = null;
    L41:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final Bundle q(@NotNull Intent r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L13;
        return null;
    L13:
        Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);     // Catch: Throwable -> L10
        if (C(z(r3)) == false) goto L15;
        return r3.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
    L15:
        return null;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final UUID r(@Nullable Intent r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L5;
        return null;
    L5:
        if (r3 != null) goto L23;
        return null;
    L23:
    L17:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return null;
    L8:
        if (C(z(r3)) == false) goto L13;
        Bundle r4 = r3.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");     // Catch: Throwable -> L17
        if (r4 == null) goto L12;
        String r5 = r4.getString("action_id");     // Catch: Throwable -> L17
    L14:
        if (r5 == null) goto L24;
        return UUID.fromString(r5);
    L25:
        return null;
    L24:
        return null;
    L12:
        r5 = null;
        goto L14
    L13:
        r5 = r3.getStringExtra("com.facebook.platform.protocol.CALL_ID");     // Catch: Throwable -> L17
        goto L14
    }

    @JvmStatic
    @Nullable
    public static final Bundle s(@NotNull Intent r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L16;
        return null;
    L16:
        Intrinsics.checkNotNullParameter(r3, "resultIntent");     // Catch: Throwable -> L13
        if (B(r3) == true) goto L8;
        return null;
    L8:
        Bundle r1 = q(r3);     // Catch: Throwable -> L13
        if (r1 == null) goto L12;
        return r1.getBundle("error");
    L12:
        return r3.getExtras();
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final FacebookException t(@Nullable Bundle r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L5;
        return null;
    L5:
        if (r5 != null) goto L22;
        return null;
    L22:
        String r1 = r5.getString("error_type");     // Catch: Throwable -> L19
        if (r1 != null) goto L10;
        r1 = r5.getString("com.facebook.platform.status.ERROR_TYPE");     // Catch: Throwable -> L19
    L10:
        String r3 = r5.getString("error_description");     // Catch: Throwable -> L19
        if (r3 != null) goto L13;
        r3 = r5.getString("com.facebook.platform.status.ERROR_DESCRIPTION");     // Catch: Throwable -> L19
    L13:
        if (r1 == null) goto L18;
        if (kotlin.text.h.z(r1, "UserCanceled", true) == false) goto L18;
        return new FacebookOperationCanceledException(r3);
    L18:
        return new FacebookException(r3);
    L19:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final f u(@NotNull String r3, @NotNull int[] r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L13;
        return null;
    L13:
        Intrinsics.checkNotNullParameter(r3, "action");     // Catch: Throwable -> L10
        Intrinsics.checkNotNullParameter(r4, "versionSpec");     // Catch: Throwable -> L10
        List<e> r5 = e.get(r3);     // Catch: Throwable -> L10
        if (r5 != null) goto L8;
        r5 = kotlin.collections.r.m();     // Catch: Throwable -> L10
    L8:
        return a.v(r5, r4);
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return null;
    }

    private final f v(List<? extends e> r5, int[] r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L21;
        return null;
    L21:
        E();     // Catch: Throwable -> L18
        if (r5 == null) goto L8;
        Iterator<? extends e> r7 = r5.iterator();     // Catch: Throwable -> L18
    L11:
        if (r7.hasNext() == false) goto L17;
        e r0 = r7.next();     // Catch: Throwable -> L18
        int r2 = h(r0.b(), x(), r6);     // Catch: Throwable -> L18
        if (r2 == (-1)) goto L11;
        return f.c.a(r0, r2);
    L17:
        return f.c.b();
    L8:
        return f.c.b();
    L18:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @JvmStatic
    public static final int w(int r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L10;
        return 0;
    L10:
        return a.v(c, new int[]{r5}).d();
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return 0;
    }

    @JvmStatic
    public static final int x() {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L10;
        return 0;
    L10:
        return g[0].intValue();
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return 0;
    }

    @JvmStatic
    @Nullable
    public static final Bundle y(@NotNull Intent r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L13;
        return null;
    L13:
        Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);     // Catch: Throwable -> L10
        if (C(z(r3)) == true) goto L9;
        return r3.getExtras();
    L9:
        return r3.getBundleExtra("com.facebook.platform.protocol.METHOD_ARGS");
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return null;
    }

    @JvmStatic
    public static final int z(@NotNull Intent r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(q0.class) == false) goto L10;
        return 0;
    L10:
        Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);     // Catch: Throwable -> L7
        return r3.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, q0.class);
        return 0;
    }
}
