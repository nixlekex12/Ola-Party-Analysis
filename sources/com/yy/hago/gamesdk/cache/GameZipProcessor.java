package com.yy.hago.gamesdk.cache;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hago.gamesdk.interfaces.e;
import com.yy.hago.gamesdk.interfaces.f;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.io.g;
import kotlin.jvm.functions.q;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public final class GameZipProcessor {

    @NotNull
    private static final Map<String, Stack<b>> n = null;
    public static final a o = null;

    @NotNull
    private final String a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private int f;
    private final Object g;
    private final HashMap<String, com.yy.hago.gamesdk.bean.a> h;
    private final HashMap<String, com.yy.hago.gamesdk.bean.a> i;
    private final HashSet<com.yy.hago.gamesdk.callback.b> j;
    private int k;
    private int l;
    private final String m;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final Map<String, Stack<b>> a() {
            return GameZipProcessor.c();
        }
    }

    @Metadata
    public static final class b {

        @Nullable
        private q<? super Context, ? super String, ? super String, ? super Integer, ? super com.yy.hago.gamesdk.interfaces.a<String>, ? super Boolean, Unit> a;

        @NotNull
        private final Context b;

        @NotNull
        private final String c;

        @NotNull
        private final String d;
        private final int e;

        @NotNull
        private final com.yy.hago.gamesdk.interfaces.a<String> f;
        private final boolean g;

        @Metadata
        public static final class a implements com.yy.hago.gamesdk.interfaces.a<String> {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            public void a(@NotNull String r5) {
                Intrinsics.g(r5, RemoteMessageConst.DATA);
                a r0 = GameZipProcessor.o;
                Map<String, Stack<b>> r1 = r0.a();
                monitor-enter(r1);
                Stack<b> r2 = r0.a().get(this.a.b());     // Catch: Throwable -> L22
                if (r2 == null) goto L7;
                b r3 = r2.pop();     // Catch: Throwable -> L22
            L7:
                Stack<b> r4 = r0.a().get(this.a.b());     // Catch: Throwable -> L22
                if (r4 == null) goto L10;
                int r6 = r4.size();     // Catch: Throwable -> L22
            L11:
                b r7 = null;
                if (r6 <= 0) goto L16;
                Stack<b> r8 = r0.a().get(this.a.b());     // Catch: Throwable -> L22
                if (r8 == null) goto L16;
                r7 = r8.peek();     // Catch: Throwable -> L22
            L16:
                Unit r9 = Unit.a;     // Catch: Throwable -> L22
                monitor-exit(r1);
                if (r7 == null) goto L20;
                r7.c();
            L20:
                this.a.a().onSuccess(r5);
                return;
            L10:
                r6 = 0;
            L22:
                th = move-exception;
                throw th;
            }

            @Override // com.yy.hago.gamesdk.interfaces.a
            public void onError(int r5, @Nullable String r6) {
                a r0 = GameZipProcessor.o;
                Map<String, Stack<b>> r1 = r0.a();
                monitor-enter(r1);
                Stack<b> r2 = r0.a().get(this.a.b());     // Catch: Throwable -> L22
                if (r2 == null) goto L7;
                b r3 = r2.pop();     // Catch: Throwable -> L22
            L7:
                Stack<b> r4 = r0.a().get(this.a.b());     // Catch: Throwable -> L22
                if (r4 == null) goto L10;
                int r7 = r4.size();     // Catch: Throwable -> L22
            L11:
                b r8 = null;
                if (r7 <= 0) goto L16;
                Stack<b> r9 = r0.a().get(this.a.b());     // Catch: Throwable -> L22
                if (r9 == null) goto L16;
                r8 = r9.peek();     // Catch: Throwable -> L22
            L16:
                Unit r10 = Unit.a;     // Catch: Throwable -> L22
                monitor-exit(r1);
                if (r8 == null) goto L20;
                r8.c();
            L20:
                this.a.a().onError(r5, r6);
                return;
            L10:
                r7 = 0;
            L22:
                th = move-exception;
                throw th;
            }

            @Override // com.yy.hago.gamesdk.interfaces.a
            public /* bridge */ /* synthetic */ void onSuccess(String r1) {
                a(r1);
            }
        }

        public b(@NotNull Context r2, @NotNull String r3, @NotNull String r4, int r5, @NotNull com.yy.hago.gamesdk.interfaces.a<String> r6, boolean r7) {
            Intrinsics.g(r2, "ctx");
            Intrinsics.g(r3, "path");
            Intrinsics.g(r4, "gameId");
            Intrinsics.g(r6, "finishCallback");
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
        }

        @NotNull
        public final com.yy.hago.gamesdk.interfaces.a<String> a() {
            return this.f;
        }

        @NotNull
        public final String b() {
            return this.d;
        }

        public final void c() {
            q<? super Context, ? super String, ? super String, ? super Integer, ? super com.yy.hago.gamesdk.interfaces.a<String>, ? super Boolean, Unit> r0 = this.a;
            if (r0 == null) goto L6;
            Unit r1 = r0.invoke(this.b, this.c, this.d, Integer.valueOf(this.e), new a(this), Boolean.valueOf(this.g));
            return;
        }

        public final void d(@Nullable q<? super Context, ? super String, ? super String, ? super Integer, ? super com.yy.hago.gamesdk.interfaces.a<String>, ? super Boolean, Unit> r1) {
            this.a = r1;
        }
    }

    @Metadata
    static final class c implements Runnable {
        final /* synthetic */ GameZipProcessor a;
        final /* synthetic */ Context b;
        final /* synthetic */ String c;
        final /* synthetic */ com.yy.hago.gamesdk.interfaces.a d;
        final /* synthetic */ String f;
        final /* synthetic */ int g;
        final /* synthetic */ boolean h;
        final /* synthetic */ String i;
        final /* synthetic */ String j;

        @Metadata
        public static final class a implements com.yy.hago.gamesdk.interfaces.a<JSONArray> {
            final /* synthetic */ c a;

            /* JADX INFO: renamed from: com.yy.hago.gamesdk.cache.GameZipProcessor$c$a$a, reason: collision with other inner class name */
            @Metadata
            static final class RunnableC1004a implements Runnable {
                final /* synthetic */ a a;

                RunnableC1004a(a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    c r0 = this.a.a;
                    GameZipProcessor.j(r0.a, r0.b, r0.c, r0.g);
                    GameZipProcessor.a(this.a.a.a);
                }
            }

            a(c r1) {
                this.a = r1;
            }

            public void a(@NotNull JSONArray r2) {
                Intrinsics.g(r2, RemoteMessageConst.DATA);
                com.yy.hago.gamesdk.interfaces.b r3 = com.yy.hago.gamesdk.a.b();
                if (r3 == null) goto L6;
                r3.a(new RunnableC1004a(this));
                return;
            }

            @Override // com.yy.hago.gamesdk.interfaces.a
            public void onError(int r1, @Nullable String r2) {
                GameZipProcessor r3 = this.a.a;
                GameZipProcessor.g(r3, GameZipProcessor.d(r3));
            }

            @Override // com.yy.hago.gamesdk.interfaces.a
            public /* bridge */ /* synthetic */ void onSuccess(JSONArray r1) {
                a(r1);
            }
        }

        c(GameZipProcessor r1, Context r2, String r3, com.yy.hago.gamesdk.interfaces.a r4, String r5, int r6, boolean r7, String r8, String r9) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
            this.h = r7;
            this.i = r8;
            this.j = r9;
        }

        @Override // java.lang.Runnable
        public final void run() {
            e r0 = com.yy.hago.gamesdk.a.d();
            if (r0 == null) goto L6;
            r0.i(this.a.o(), "start processZip file");
        L6:
            if (TextUtils.isEmpty(com.yy.hago.gamesdk.cache.a.g(this.b, this.c)) == false) goto L12;
            e r1 = com.yy.hago.gamesdk.a.d();
            if (r1 == null) goto L10;
            r1.e(this.a.o(), "processZip end, root dir is empty");
        L10:
            GameZipProcessor r2 = this.a;
            GameZipProcessor.g(r2, GameZipProcessor.d(r2));
            this.d.onError(0, "game root path not valid");
            return;
        L12:
            File r3 = new File(com.yy.hago.gamesdk.cache.a.l(this.b, this.c));
            if (r3.exists() == false) goto L25;
            String r4 = new String(g.g(r3), kotlin.text.b.b);
            e r5 = com.yy.hago.gamesdk.a.d();
            if (r5 == null) goto L18;
            r5.d(this.a.o(), "version content :" + r4);
        L18:
            if (TextUtils.isEmpty(r4) == false) goto L84;
        L28:
            int r6 = 0;
        L29:
            File r7 = new File(com.yy.hago.gamesdk.cache.a.i(this.b, this.c));
            if (this.f == null) goto L32;
            File r8 = new File(this.f);
        L37:
            if (r6 == this.g) goto L39;
        L63:
            a r9 = new a(this);
            com.yy.hago.gamesdk.utils.a.a(r8);
            if (com.yy.hago.gamesdk.utils.a.b(this.j, this.i, false) == false) goto L79;
            GameZipProcessor.i(this.a, r6);
            GameZipProcessor.h(this.a, this.g);
            e r10 = com.yy.hago.gamesdk.a.d();
            if (r10 == null) goto L69;
            r10.i(this.a.o(), "unzip file success!!!, path:" + this.j + ", tempZipDir:" + this.i + ", files:" + GameZipProcessor.b(this.a, this.i));
        L69:
            if (this.h == false) goto L71;
            String r11 = this.i;
        L72:
            if (r11 != null) goto L74;
            this.d.onError(1, "unzip file fail:" + r11);
            return;
        L74:
            if (this.h == true) goto L76;
            GameZipProcessor.f(this.a, this.b, this.c, null, r9);
        L77:
            this.d.onSuccess(r11);
            return;
        L76:
            GameZipProcessor r12 = this.a;
            GameZipProcessor.g(r12, GameZipProcessor.e(r12));
            r9.a(new JSONArray());
            goto L77
        L71:
            r11 = com.yy.hago.gamesdk.cache.a.k(this.b, this.c);
            goto L72
        L79:
            e r13 = com.yy.hago.gamesdk.a.d();
            if (r13 == null) goto L82;
            r13.e(this.a.o(), "unzip file fail!! zipfile:" + this.j + ",dest:" + this.i);
        L82:
            GameZipProcessor r14 = this.a;
            GameZipProcessor.g(r14, GameZipProcessor.d(r14));
            this.d.onError(1, "unzip file fail:" + this.j);
            return;
        L39:
            if (this.h == false) goto L48;
            e r15 = com.yy.hago.gamesdk.a.d();
            if (r15 == null) goto L43;
            r15.i(this.a.o(), "currentVersion " + r6 + ", input: " + this.g + ", return!, files:" + GameZipProcessor.b(this.a, this.i));
        L43:
            com.yy.hago.gamesdk.interfaces.a r16 = this.d;
            String r17 = this.f;
            if (r17 != null) goto L46;
            Intrinsics.r();
        L46:
            r16.onSuccess(r17);
            GameZipProcessor r18 = this.a;
            GameZipProcessor.g(r18, GameZipProcessor.e(r18));
            return;
        L48:
            if (r8 == null) goto L63;
            if (r8.exists() != true) goto L63;
            if (r3.exists() == false) goto L63;
            if (r7.exists() == false) goto L63;
            e r19 = com.yy.hago.gamesdk.a.d();
            if (r19 == null) goto L58;
            r19.i(this.a.o(), "currentVersion " + r6 + ", input: " + this.g + ", return!, files:" + GameZipProcessor.b(this.a, this.i));
        L58:
            com.yy.hago.gamesdk.interfaces.a r20 = this.d;
            String r21 = this.f;
            if (r21 != null) goto L61;
            Intrinsics.r();
        L61:
            r20.onSuccess(r21);
            GameZipProcessor.f(this.a, this.b, this.c, r7, null);
            return;
        L32:
            e r22 = com.yy.hago.gamesdk.a.d();
            if (r22 == null) goto L35;
            r22.e(this.a.o(), "pkgfile is not a pkg!!!");
        L35:
            r8 = null;
            goto L37
        L84:
            r6 = new JSONObject(r4).optInt("version");     // Catch: Exception -> L21
        L21:
            e = move-exception;
            e r23 = com.yy.hago.gamesdk.a.d();
            if (r23 == null) goto L28;
            r23.e(this.a.o(), "parse version config exception " + e);
            goto L28
        L25:
            e r24 = com.yy.hago.gamesdk.a.d();
            if (r24 == null) goto L28;
            r24.i(this.a.o(), "version file not exist");
            goto L28
        }
    }

    static {
        o = new a(null);
        n = new LinkedHashMap();
    }

    public GameZipProcessor() {
        this.a = "GameZipProcessor";
        this.b = 1;
        this.c = 1 << 1;
        this.d = 1 << 2;
        this.e = 1 << 3;
        this.f = 1;
        this.g = new Object();
        this.h = new HashMap();
        this.i = new HashMap();
        this.j = new HashSet();
        this.m = "yymanifest.json";
    }

    public static final /* synthetic */ void a(GameZipProcessor r0) {
        r0.l();
    }

    @NotNull
    public static final /* synthetic */ String b(GameZipProcessor r0, @NotNull String r1) {
        return r0.n(r1);
    }

    @NotNull
    public static final /* synthetic */ Map c() {
        return n;
    }

    public static final /* synthetic */ int d(GameZipProcessor r0) {
        return r0.d;
    }

    public static final /* synthetic */ int e(GameZipProcessor r0) {
        return r0.e;
    }

    public static final /* synthetic */ void f(GameZipProcessor r0, @NotNull Context r1, @NotNull String r2, @Nullable File r3, @Nullable com.yy.hago.gamesdk.interfaces.a r4) {
        r0.r(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void g(GameZipProcessor r0, int r1) {
        r0.v(r1);
    }

    public static final /* synthetic */ void h(GameZipProcessor r0, int r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void i(GameZipProcessor r0, int r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void j(GameZipProcessor r0, @NotNull Context r1, @NotNull String r2, int r3) {
        r0.w(r1, r2, r3);
    }

    private final void l() {
        if (this.i.size() > 0) goto L5;
    L34:
        e r0 = com.yy.hago.gamesdk.a.d();
        if (r0 == null) goto L50;
        r0.e(this.a, "some file is empty!!!old:" + this.i.size() + ", new:" + this.h.size() + ' ');
        return;
    L50:
        return;
    L5:
        if (this.h.size() <= 0) goto L34;
        ArrayList r1 = new ArrayList();
        Iterator<Map.Entry<String, com.yy.hago.gamesdk.bean.a>> r2 = this.i.entrySet().iterator();
    L8:
        if (r2.hasNext() == false) goto L16;
        Map.Entry<String, com.yy.hago.gamesdk.bean.a> r3 = r2.next();
        com.yy.hago.gamesdk.bean.a r4 = this.h.get(r3.getKey());
        if (r4 == null) goto L15;
        if ((!Intrinsics.c(r4.c(), r3.getValue().c())) == true) goto L15;
        if (r4.a() == r3.getValue().a()) goto L8;
    L15:
        r1.add(r3.getKey());
        goto L8
    L16:
        e r5 = com.yy.hago.gamesdk.a.d();
        if (r5 == null) goto L19;
        r5.i(this.a, "delete old file size:" + r1.size());
    L19:
        this.i.clear();
        if (r1.size() < 50) goto L24;
        f r6 = com.yy.hago.gamesdk.a.e();
        if (r6 == null) goto L24;
        r6.a("lianyun_file/largedelete/" + this.k + "-" + this.l, System.currentTimeMillis(), String.valueOf(r1.size()), null);
    L24:
        Iterator r7 = r1.iterator();
    L26:
        if (r7.hasNext() == false) goto L31;
        String r8 = (String) r7.next();
        e r9 = com.yy.hago.gamesdk.a.d();
        if (r9 == null) goto L30;
        r9.i(this.a, "delete old file:" + r8);
    L30:
        com.yy.hago.gamesdk.utils.a.a(new File(com.yy.hago.gamesdk.cache.a.d(r8)));
        goto L26
    L31:
        e r10 = com.yy.hago.gamesdk.a.d();
        if (r10 == null) goto L48;
        r10.i(this.a, "delete old file finish!!!");
        return;
    }

    private final String n(String r6) {
        File r0 = new File(r6);
        String r1 = "";
        if (r0.exists() == false) goto L7;
        String[] r7 = r0.list();
        Intrinsics.d(r7, "files.list()");
        int r2 = r7.length;
        int r3 = 0;
    L5:
        if (r3 >= r2) goto L7;
        r1 = r1 + r7[r3] + "\n";
        r3 = r3 + 1;
    L7:
        return r1;
    }

    private final HashMap<String, com.yy.hago.gamesdk.bean.a> q(JSONArray r10) {
        HashMap<String, com.yy.hago.gamesdk.bean.a> r0 = new HashMap();
        if (r10.length() <= 0) goto L12;
        int r1 = r10.length();
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L12;
        JSONObject r3 = r10.getJSONObject(r2);
        Intrinsics.d(r3, "manifest.getJSONObject(i)");
        String r5 = r3.optString("path");
        String r7 = r3.optString("md5");
        int r4 = r3.optInt("fileType");
        if (TextUtils.isEmpty(r5) == true) goto L11;
        if (TextUtils.isEmpty(r7) == true) goto L11;
        Intrinsics.d(r5, "path");
        Intrinsics.d(r7, "md5");
        r0.put(r5, new com.yy.hago.gamesdk.bean.a(r5, r7, r4));
    L11:
        r2 = r2 + 1;
    L12:
        return r0;
    }

    private final void r(Context r4, String r5, File r6, com.yy.hago.gamesdk.interfaces.a<JSONArray> r7) {
        e r0 = com.yy.hago.gamesdk.a.d();
        if (r0 == null) goto L5;
        r0.d(this.a, "start processManifestFile");
    L5:
        if (r6 != null) goto L23;
        String r8 = com.yy.hago.gamesdk.cache.a.i(r4, r5);
        if (TextUtils.isEmpty(r8) == false) goto L14;
        e r9 = com.yy.hago.gamesdk.a.d();
        if (r9 == null) goto L11;
        r9.e(this.a, "processManifestFile fail, manifest Path:" + r8);
    L11:
        if (r7 == null) goto L38;
        r7.onError(0, "path empty");
        return;
    L38:
        return;
    L14:
        File r10 = new File(r8);
        if (r10.exists() == true) goto L22;
        e r11 = com.yy.hago.gamesdk.a.d();
        if (r11 == null) goto L19;
        r11.e(this.a, "processManifestFile fail, manifest file not exist:" + r8);
    L19:
        if (r7 == null) goto L39;
        r7.onError(0, "manifest file not exist");
        return;
    L39:
        return;
    L22:
        r6 = r10;
    L23:
        String r12 = new String(g.g(r6), kotlin.text.b.b);
        JSONArray r13 = new JSONArray(r12);     // Catch: Exception -> L30
        this.h.putAll(q(r13));     // Catch: Exception -> L30
        v(this.e);     // Catch: Exception -> L30
        e r14 = com.yy.hago.gamesdk.a.d();     // Catch: Exception -> L30
        if (r14 == null) goto L27;
        r14.d(this.a, "end processManifestFile");     // Catch: Exception -> L30
    L27:
        if (r7 == null) goto L40;
        r7.onSuccess(r13);     // Catch: Exception -> L30
        return;
    L40:
        return;
    L30:
        e r15 = com.yy.hago.gamesdk.a.d();
        if (r15 == null) goto L33;
        r15.e(this.a, "parse manifest json exception:" + r12);
    L33:
        if (r7 == null) goto L41;
        r7.onError(1, "parse manifest json exception:" + r12);
        return;
    }

    private final void v(int r4) {
        this.f = r4;
        if (r4 != this.e) goto L5;
    L6:
        Object r0 = this.g;
        monitor-enter(r0);
        Iterator<com.yy.hago.gamesdk.callback.b> r1 = this.j.iterator();     // Catch: Throwable -> L15
    L10:
        if (r1.hasNext() == false) goto L12;
        r1.next().a(r4);     // Catch: Throwable -> L15
        goto L10
    L12:
        this.j.clear();     // Catch: Throwable -> L15
        Unit r5 = Unit.a;     // Catch: Throwable -> L15
        monitor-exit(r0);
        return;
    L15:
        th = move-exception;
        throw th;
    L5:
        if (r4 == this.d) goto L6;
    }

    private final void w(Context r3, String r4, int r5) {
        String r6 = new JSONObject().put("version", r5).toString();
        Intrinsics.d(r6, "JSONObject().put(\"versio…urrentVersion).toString()");
        Charset r0 = kotlin.text.b.b;
        if (r6 == null) goto L7;
        byte[] r7 = r6.getBytes(r0);
        Intrinsics.d(r7, "(this as java.lang.String).getBytes(charset)");
        com.yy.hago.gamesdk.utils.a.c(new File(com.yy.hago.gamesdk.cache.a.l(r3, r4)), r7, false, false);
        return;
    L7:
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    public final void k(@NotNull String r4) {
        Intrinsics.g(r4, "relativePath");
        com.yy.hago.gamesdk.bean.a r0 = new com.yy.hago.gamesdk.bean.a(r4, "null", com.yy.hago.gamesdk.bean.b.b());
        r0.d(true);
        this.h.put(r4, r0);
    }

    public final void m(@NotNull String r9, @NotNull String r10, int r11, @NotNull com.yy.hago.gamesdk.callback.a r12) {
        Intrinsics.g(r9, "relatePath");
        Intrinsics.g(r10, "gameId");
        Intrinsics.g(r12, "callback");
        if (TextUtils.isEmpty(r9) == false) goto L6;
        r12.c(r11);
        return;
    L6:
        com.yy.hago.gamesdk.bean.a r0 = this.h.get(r9);
        if (r0 != null) goto L9;
        r12.c(r11);
        return;
    L9:
        String r3 = com.yy.hago.gamesdk.cache.a.j(r9, r10, r0.c());
        if (r0.a() != com.yy.hago.gamesdk.bean.b.a()) goto L15;
        e r13 = com.yy.hago.gamesdk.a.d();
        if (r13 == null) goto L14;
        r13.d(this.a, "file in pkg " + r9 + ", md5:" + r0.c() + ", tag:" + r11);
    L14:
        r12.a(r3, r9, r11, false);
        return;
    L15:
        String r5 = com.yy.hago.gamesdk.cache.a.d(r9);
        if (r0.b() == false) goto L22;
        e r14 = com.yy.hago.gamesdk.a.d();
        if (r14 == null) goto L20;
        r14.d(this.a, "file Exist And Valid " + r9 + ", md5:" + r0.c() + ", tag:" + r11);
    L20:
        r12.d(r3, r9, r5, r11);
        return;
    L22:
        File r15 = new File(r5);
        if (r15.exists() == false) goto L36;
        String r1 = com.yy.hago.gamesdk.utils.b.c(r15);
        if (TextUtils.isEmpty(r1) == false) goto L27;
    L32:
        e r2 = com.yy.hago.gamesdk.a.d();
        if (r2 == null) goto L35;
        r2.e(this.a, "md5 not match !! relatePath:" + r9 + ", file:" + r1 + " ,manifest:" + r0.c());
    L35:
        com.yy.hago.gamesdk.utils.a.a(r15);
        int r6 = 0;
    L40:
        r12.b(r3, r9, r5, r6, r11);
        return;
    L27:
        if (Intrinsics.c(r1, r0.c()) == false) goto L32;
        r0.d(true);
        e r16 = com.yy.hago.gamesdk.a.d();
        if (r16 == null) goto L31;
        r16.d(this.a, "file Exist And check valid " + r9 + ", md5:" + r0.c() + ", tag:" + r11);
    L31:
        r12.d(r3, r9, r5, r11);
        return;
    L36:
        e r17 = com.yy.hago.gamesdk.a.d();
        if (r17 == null) goto L39;
        r17.i(this.a, "file in mainfest but not Exist url:" + r9 + ", md5:" + r0.c() + ", tag:" + r11);
    L39:
        r6 = 1;
        goto L40
    }

    @NotNull
    public final String o() {
        return this.a;
    }

    public final boolean p() {
        int r0 = this.f;
        if (r0 != this.d) goto L5;
    L8:
        return true;
    L5:
        if (r0 == this.e) goto L8;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s(@NotNull final Context r17, @NotNull final String r18, @NotNull final String r19, final int r20, @NotNull final com.yy.hago.gamesdk.interfaces.a<String> r21, final boolean r22) {
        Intrinsics.g(r17, "ctx");
        Intrinsics.g(r18, "path");
        Intrinsics.g(r19, "gameId");
        Intrinsics.g(r21, "finishCallback");
        final Ref$ObjectRef r11 = new Ref$ObjectRef();
        T r12 = 0;
        r11.element = null;
        Map<String, Stack<b>> r13 = n;
        monitor-enter(r13);
        Stack<b> r1 = r13.get(r19);     // Catch: Throwable -> L23
        if (r1 != null) goto L7;
        r1 = new Stack();     // Catch: Throwable -> L23
        r13.put(r19, r1);     // Catch: Throwable -> L23
    L7:
        b r15 = new b(r17, r18, r19, r20, r21, r22);     // Catch: Throwable -> L23
        r15.d(new GameZipProcessor$processZip$$inlined$synchronized$lambda$1(this, r19, r17, r18, r20, r21, r22, r11));     // Catch: Throwable -> L23
        r1.push(r15);     // Catch: Throwable -> L23
        Stack<b> r2 = r13.get(r19);     // Catch: Throwable -> L23
        if (r2 == null) goto L10;
        int r3 = r2.size();     // Catch: Throwable -> L23
    L12:
        if (r3 != 1) goto L17;
        Stack<b> r0 = r13.get(r19);     // Catch: Throwable -> L23
        if (r0 == null) goto L16;
        r12 = r0.peek();     // Catch: Throwable -> L23
    L16:
        r11.element = r12;     // Catch: Throwable -> L23
    L17:
        Unit r4 = Unit.a;     // Catch: Throwable -> L23
        monitor-exit(r13);
        b r5 = (b) r11.element;
        if (r5 == null) goto L28;
        r5.c();
        return;
    L28:
        return;
    L10:
        r3 = 0;
    L23:
        th = move-exception;
        throw th;
    }

    public final void t(@NotNull Context r14, @NotNull String r15, @NotNull String r16, int r17, @NotNull com.yy.hago.gamesdk.interfaces.a<String> r18, boolean r19) {
        Intrinsics.g(r14, "ctx");
        Intrinsics.g(r15, "path");
        Intrinsics.g(r16, "gameId");
        Intrinsics.g(r18, "finishCallback");
        String r8 = com.yy.hago.gamesdk.cache.a.h(r14, r16);
        if (r19 == false) goto L5;
        String r5 = r8;
    L6:
        int r0 = this.f;
        if (r0 != this.e) goto L15;
        e r1 = com.yy.hago.gamesdk.a.d();
        if (r1 == null) goto L11;
        r1.i(this.a, "processZip success");
    L11:
        if (r5 != null) goto L13;
        Intrinsics.r();
    L13:
        r18.onSuccess(r5);
        return;
    L15:
        int r2 = this.c;
        if (r0 != r2) goto L21;
        e r3 = com.yy.hago.gamesdk.a.d();
        if (r3 == null) goto L25;
        r3.i(this.a, "processZip is running");
        return;
    L25:
        return;
    L21:
        v(r2);
        com.yy.hago.gamesdk.interfaces.b r11 = com.yy.hago.gamesdk.a.b();
        if (r11 == null) goto L26;
        r11.a(new c(this, r14, r16, r18, r5, r17, r19, r8, r15));
        return;
    L26:
        return;
    L5:
        r5 = com.yy.hago.gamesdk.cache.a.k(r14, r16);
        goto L6
    }

    public final void u(@NotNull com.yy.hago.gamesdk.callback.b r3) {
        Intrinsics.g(r3, "listener");
        Object r0 = this.g;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (p() == false) goto L10;
        r3.a(this.f);     // Catch: Throwable -> L15
        monitor-exit(r0);
        return;
    L10:
        if (this.j.contains(r3) == true) goto L12;
        this.j.add(r3);     // Catch: Throwable -> L15
    L12:
        Unit r4 = Unit.a;     // Catch: Throwable -> L15
        monitor-exit(r0);
    }
}
