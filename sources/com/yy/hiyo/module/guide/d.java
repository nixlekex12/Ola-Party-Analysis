package com.yy.hiyo.module.guide;

import android.util.Log;
import com.hiyo.grace.r1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d {

    @NotNull
    public static final a d = null;

    @NotNull
    private static final List<String> e = null;

    @NotNull
    private final Map<String, Boolean> a;

    @NotNull
    private final Map<String, List<com.yy.appbase.service.userguide.a.InterfaceC0769a>> b;

    @NotNull
    private final Object c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.hiyo.grace.h<File> {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ d c;
        final /* synthetic */ File d;

        b(int r1, String r2, d r3, File r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void c(d r0, int r1, String r2, File r3) {
            d(r0, r1, r2, r3);
        }

        private static final void d(d r6, int r7, String r8, File r9) {
            Intrinsics.checkNotNullParameter(r6, "this$0");
            Intrinsics.checkNotNullParameter(r8, "$url");
            Intrinsics.checkNotNullParameter(r9, "$tempFile");
            Object r1 = d.f(r6);     // Catch: Exception -> L14
            monitor-enter(r1);     // Catch: Exception -> L14
            File r2 = new File(d.e(r6, r8));     // Catch: Throwable -> L11
            if (r2.exists() == false) goto L8;
            com.yy.base.logger.m.l("PvpPreloadManager", "doDownloadFile url: " + r8 + " finalFile exists", new Object[0]);     // Catch: Throwable -> L11
            r2.delete();     // Catch: Throwable -> L11
        L8:
            r9.renameTo(r2);     // Catch: Throwable -> L11
            String r3 = r2.getAbsolutePath();     // Catch: Throwable -> L11
            Intrinsics.checkNotNullExpressionValue(r3, "finalFile.absolutePath");     // Catch: Throwable -> L11
            d.h(r6, r8, r3);     // Catch: Throwable -> L11
            Unit r4 = Unit.a;     // Catch: Throwable -> L11
            monitor-exit(r1);     // Catch: Exception -> L14
            return;
        L11:
            th = move-exception;
            throw th;     // Catch: Exception -> L14
        L14:
            e = move-exception;
            com.yy.base.logger.m.d("PvpPreloadManager", "doDownloadFile onResponse tryCount:" + r7 + ", url: " + r8 + ", e: " + Log.getStackTraceString(e), new Object[0]);
            r9.delete();     // Catch: Exception -> L18
        L21:
            if (r7 < 5) goto L23;
        L25:
            d.g(r6, r8);
            return;
        L23:
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L25;
            d.d(r6, r8, r7 + 1);
            return;
        L18:
            e = move-exception;
            com.yy.base.logger.m.d("PvpPreloadManager", "doDownloadFile onResponse error: " + Log.getStackTraceString(e), new Object[0]);
            goto L21
        }

        @Override // com.hiyo.grace.h
        public void onFailure(@Nullable com.hiyo.grace.g<File> r4, @Nullable Throwable r5) {
            com.yy.base.logger.m.d("PvpPreloadManager", "doDownloadFile onFailure tryCount:" + this.a + ", url: " + this.b + " failed, e: " + Log.getStackTraceString(r5), new Object[0]);     // Catch: Exception -> L5
            this.d.delete();     // Catch: Exception -> L5
        L8:
            if (this.a < 5) goto L10;
        L12:
            d.g(this.c, this.b);
            return;
        L10:
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L12;
            d.d(this.c, this.b, this.a + 1);
            return;
        L5:
            e = move-exception;
            com.yy.base.logger.m.d("PvpPreloadManager", "doDownloadFile onFailure error: " + Log.getStackTraceString(e), new Object[0]);
            goto L8
        }

        @Override // com.hiyo.grace.h
        public void onResponse(@Nullable com.hiyo.grace.g<File> r4, @Nullable r1<File> r5) {
            com.yy.base.logger.m.l("PvpPreloadManager", "doDownloadFile tryCount:" + this.a + ", url: " + this.b + " success", new Object[0]);
            final d r6 = this.c;
            final int r7 = this.a;
            final String r0 = this.b;
            final File r1 = this.d;
            com.yy.base.thread.c.e(2, new e(r6, r7, r0, r1));
        }
    }

    static {
        d = new a(null);
        e = r.p(new String[]{"https://o-static.ihago.net/hgx/6573b404d5fd991540f923d3fd8c99b2/zuo-shou-zhi-yin-dao.svga", "https://o-static.ihago.net/hgx/52fcf6db2359f562316c5f349f0f1248/you-shou-zhi-yin-dao.svga", "https://o-static.ihago.net/hgx/1316cd8fea7200e53c18b140b88587e5/shi-yong-dao-ju-i-c-o-n-xiao-guo.svga", "https://o-static.ihago.net/hgx/cba6ae4446a36b359bbcf0133f13914a/v-s-dong-xiao.svga", "https://o-static.ihago.net/hgx/a0d219c6f8655ce60bde866063b79114/sheng-li-dong-xiao.svga", "https://o-static.ihago.net/hgx/6e6eeaad5a5bc1c98272ce23075badd5/shi-bai-dong-xiao.svga", "https://o-static.ihago.net/hgx/7c0cef0559793df75a9c478d5e86e5fd/s-s-s-jie-guo-biao-ti.svga", "https://o-static.ihago.net/hgx/c2ddd287653e33303bf8d1dc3a5eff1c/s-s-jie-guo-biao-ti.svga", "https://o-static.ihago.net/hgx/bc47be09be6df4a9967ac51fc7ecc9c4/s-jie-guo-biao-ti.svga", "https://o-static.ihago.net/hgx/bbcf6cf42869a77972d99bae99fa3ae3/a-jie-guo-biao-ti.svga", "https://o-static.ihago.net/hgx/21be9454c5f96937723f62ac43bf3c28/b-jie-guo-biao-ti.svga"});
    }

    public d() {
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
        this.c = new Object();
    }

    public static /* synthetic */ void a(d r0) {
        s(r0);
    }

    public static /* synthetic */ void b(d r0, String r1, com.yy.appbase.service.userguide.a.InterfaceC0769a r2) {
        l(r0, r1, r2);
    }

    public static /* synthetic */ void c(d r0) {
        u(r0);
    }

    public static final /* synthetic */ void d(d r0, String r1, int r2) {
        r0.j(r1, r2);
    }

    public static final /* synthetic */ String e(d r0, String r1) {
        return r0.n(r1);
    }

    public static final /* synthetic */ Object f(d r0) {
        return r0.c;
    }

    public static final /* synthetic */ void g(d r0, String r1) {
        r0.o(r1);
    }

    public static final /* synthetic */ void h(d r0, String r1, String r2) {
        r0.p(r1, r2);
    }

    private final void i(String r3, com.yy.appbase.service.userguide.a.InterfaceC0769a r4) {
        if (r4 == null) goto L8;
        List<com.yy.appbase.service.userguide.a.InterfaceC0769a> r0 = this.b.get(r3);
        if (r0 != null) goto L6;
        r0 = new ArrayList();
        this.b.put(r3, r0);
    L6:
        r0.add(r4);
        return;
    }

    private final void j(String r6, int r7) {
        File r2 = new File(v(r6));     // Catch: Exception -> L8
        com.yy.base.logger.m.l("PvpPreloadManager", "doDownloadFile tryCount:" + r7 + ", url: " + r6 + ", tempFile: " + r2.getAbsolutePath(), new Object[0]);     // Catch: Exception -> L8
        if (r2.exists() == false) goto L6;
        com.yy.base.logger.m.l("PvpPreloadManager", "doDownloadFile url: " + r6 + " tempFile exists", new Object[0]);     // Catch: Exception -> L8
        r2.delete();     // Catch: Exception -> L8
    L6:
        HttpUtil.downloadFile(r6, v(r6), new b(r7, r6, this, r2));     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.d("PvpPreloadManager", "doDownloadFile error: " + Log.getStackTraceString(e), new Object[0]);
        o(r6);
    }

    private static final void l(d r1, String r2, com.yy.appbase.service.userguide.a.InterfaceC0769a r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$url");
        r1.m(r2, r3);
    }

    private final void m(String r8, com.yy.appbase.service.userguide.a.InterfaceC0769a r9) {
        File r0 = new File(n(r8));
        Object r1 = this.c;
        monitor-enter(r1);
    L21:
        th = move-exception;
        throw th;
    L5:
        if (r0.exists() == true) goto L15;
        com.yy.base.logger.m.l("PvpPreloadManager", "downloadFile url: " + r8 + ", file: " + r0.getAbsolutePath() + " not exists", new Object[0]);     // Catch: Throwable -> L21
        Boolean r2 = this.a.get(r8);     // Catch: Throwable -> L21
        Boolean r3 = Boolean.TRUE;     // Catch: Throwable -> L21
        if (Intrinsics.c(r2, r3) == true) goto L14;
        com.yy.base.logger.m.l("PvpPreloadManager", "downloadFile url: " + r8 + " is not downloading", new Object[0]);     // Catch: Throwable -> L21
        boolean r4 = com.yy.base.utils.network.g.N(com.yy.base.g.b);     // Catch: Throwable -> L21
        com.yy.base.logger.m.l("PvpPreloadManager", "downloadFile network available:" + r4, new Object[0]);     // Catch: Throwable -> L21
        if (r4 == false) goto L12;
        this.a.put(r8, r3);     // Catch: Throwable -> L21
        i(r8, r9);     // Catch: Throwable -> L21
        j(r8, 1);     // Catch: Throwable -> L21
    L11:
        Unit r10 = Unit.a;     // Catch: Throwable -> L21
    L19:
        monitor-exit(r1);
        return;
    L12:
        if (r9 == null) goto L19;
        JSONObject r11 = com.yy.base.utils.json.a.e();     // Catch: Throwable -> L21
        r11.put("filePath", "");     // Catch: Throwable -> L21
        r11.put("code", -1);     // Catch: Throwable -> L21
        r11.put(RemoteMessageConst.MessageBody.MSG, "");     // Catch: Throwable -> L21
        String r12 = r11.toString();     // Catch: Throwable -> L21
        Intrinsics.checkNotNullExpressionValue(r12, "obtainJSONObject().apply…             }.toString()");     // Catch: Throwable -> L21
        r9.a(r12);     // Catch: Throwable -> L21
        goto L11
    L14:
        i(r8, r9);     // Catch: Throwable -> L21
        com.yy.base.logger.m.l("PvpPreloadManager", "downloadFile url: " + r8 + " is downloading", new Object[0]);     // Catch: Throwable -> L21
        goto L11
    L15:
        if (r9 == null) goto L17;
        JSONObject r5 = com.yy.base.utils.json.a.e();     // Catch: Throwable -> L21
        r5.put("filePath", r0.getAbsolutePath());     // Catch: Throwable -> L21
        r5.put("code", 0);     // Catch: Throwable -> L21
        r5.put(RemoteMessageConst.MessageBody.MSG, "");     // Catch: Throwable -> L21
        String r6 = r5.toString();     // Catch: Throwable -> L21
        Intrinsics.checkNotNullExpressionValue(r6, "obtainJSONObject().apply…             }.toString()");     // Catch: Throwable -> L21
        r9.a(r6);     // Catch: Throwable -> L21
    L17:
        com.yy.base.logger.m.l("PvpPreloadManager", "downloadFile url: " + r8 + ", file: " + r0.getAbsolutePath() + " exists", new Object[0]);     // Catch: Throwable -> L21
        goto L11
    }

    private final String n(String r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append(com.yy.base.utils.filestorage.b.l().j());
        String r1 = File.separator;
        r0.append(r1);
        r0.append("pvp_preload");
        r0.append(r1);
        r0.append(r4.hashCode());
        return r0.toString();
    }

    private final void o(String r7) {
        Object r0 = this.c;
        monitor-enter(r0);
        this.a.remove(r7);     // Catch: Throwable -> L14
        List<com.yy.appbase.service.userguide.a.InterfaceC0769a> r1 = this.b.get(r7);     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        Iterator<T> r2 = r1.iterator();     // Catch: Throwable -> L14
    L8:
        if (r2.hasNext() == false) goto L10;
        com.yy.appbase.service.userguide.a.InterfaceC0769a r3 = (com.yy.appbase.service.userguide.a.InterfaceC0769a) r2.next();     // Catch: Throwable -> L14
        JSONObject r4 = com.yy.base.utils.json.a.e();     // Catch: Throwable -> L14
        r4.put("filePath", "");     // Catch: Throwable -> L14
        r4.put("code", -1);     // Catch: Throwable -> L14
        r4.put(RemoteMessageConst.MessageBody.MSG, "");     // Catch: Throwable -> L14
        String r5 = r4.toString();     // Catch: Throwable -> L14
        Intrinsics.checkNotNullExpressionValue(r5, "obtainJSONObject().apply…             }.toString()");     // Catch: Throwable -> L14
        r3.a(r5);     // Catch: Throwable -> L14
        goto L8
    L10:
        this.b.remove(r7);     // Catch: Throwable -> L14
    L11:
        Unit r8 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(r0);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    private final void p(String r7, String r8) {
        Object r0 = this.c;
        monitor-enter(r0);
        this.a.remove(r7);     // Catch: Throwable -> L14
        List<com.yy.appbase.service.userguide.a.InterfaceC0769a> r1 = this.b.get(r7);     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        Iterator<T> r2 = r1.iterator();     // Catch: Throwable -> L14
    L8:
        if (r2.hasNext() == false) goto L10;
        com.yy.appbase.service.userguide.a.InterfaceC0769a r3 = (com.yy.appbase.service.userguide.a.InterfaceC0769a) r2.next();     // Catch: Throwable -> L14
        JSONObject r4 = com.yy.base.utils.json.a.e();     // Catch: Throwable -> L14
        r4.put("filePath", r8);     // Catch: Throwable -> L14
        r4.put("code", 0);     // Catch: Throwable -> L14
        r4.put(RemoteMessageConst.MessageBody.MSG, "");     // Catch: Throwable -> L14
        String r5 = r4.toString();     // Catch: Throwable -> L14
        Intrinsics.checkNotNullExpressionValue(r5, "obtainJSONObject().apply…             }.toString()");     // Catch: Throwable -> L14
        r3.a(r5);     // Catch: Throwable -> L14
        goto L8
    L10:
        this.b.remove(r7);     // Catch: Throwable -> L14
    L11:
        Unit r9 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(r0);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    private final void r() {
        u.r(new com.yy.hiyo.module.guide.a(this), 3000);
    }

    private static final void s(d r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r0 == null) goto L24;
        GameInfo r1 = r0.get3DSceneGameInfoByGid("cafe");
        if (r1 == null) goto L7;
        String r2 = r1.getBgPicUrl();
    L8:
        if (r2 != null) goto L10;
        r2 = "https://o-static.ihago.net/ikxd/f1c364a3ed09c209a6421a40e3eff9d0/cafebg.png";
    L10:
        r3.m(r2, null);
        GameInfo r4 = r0.get3DSceneGameInfoByGid("ktv_3d");
        if (r4 == null) goto L13;
        String r5 = r4.getBgPicUrl();
    L14:
        if (r5 != null) goto L16;
        r5 = "https://o-static.ihago.net/hgx/4ab08beea3cd4c7a73dbff3508df478e/ktv_bg.png";
    L16:
        r3.m(r5, null);
        GameInfo r6 = r0.get3DSceneGameInfoByGid("camp_unity_3d");
        if (r6 == null) goto L19;
        String r7 = r6.getBgPicUrl();
    L20:
        if (r7 != null) goto L22;
        r7 = "https://o-static.ihago.net/hgx/42c1bb3db3aac4046b9b7f45eb4b1e3a/camp_unity_3d_log.png";
    L22:
        r3.m(r7, null);
        return;
    L19:
        r7 = null;
        goto L20
    L13:
        r5 = null;
        goto L14
    L7:
        r2 = null;
        goto L8
    }

    private final void t() {
        u.r(new com.yy.hiyo.module.guide.b(this), 5000);
    }

    private static final void u(d r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Iterator<T> r0 = e.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r3.m((String) r0.next(), null);
        goto L4
    }

    private final String v(String r2) {
        return n(r2) + "_temp";
    }

    public final void k(@NotNull final String r2, @Nullable final com.yy.appbase.service.userguide.a.InterfaceC0769a r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        u.q(new c(this, r2, r3));
    }

    public final void q() {
        r();
        t();
    }
}
