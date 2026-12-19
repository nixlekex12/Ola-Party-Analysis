package com.yy.hiyo.module.guide;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.hiyo.grace.r1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.deeplink.data.DeepLinkBundle;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.userguide.UserGuideModuleData;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ba;
import com.yy.appbase.unifyconfig.config.tc;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class UserGuideService implements com.yy.appbase.service.userguide.a, t {

    @NotNull
    public static final a j = null;

    @NotNull
    private final ConcurrentHashMap<String, Boolean> a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final d c;
    private boolean d;
    private boolean f;
    private int g;
    private int h;
    private boolean i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ UserGuideService a;
        final /* synthetic */ tc b;

        public b(UserGuideService r1, tc r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            UserGuideService r0 = this.a;
            tc r1 = this.b;
            if (r1 != null) goto L5;
            String r2 = "";
        L6:
            UserGuideService.t(r0, r2);
            UserGuideService.s(this.a);
            return;
        L5:
            r2 = r1.a();
            goto L6
        }
    }

    public static final class c implements com.hiyo.grace.h<File> {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ UserGuideService c;
        final /* synthetic */ File d;

        c(int r1, String r2, UserGuideService r3, File r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void c(UserGuideService r0, String r1, File r2, int r3) {
            d(r0, r1, r2, r3);
        }

        private static final void d(UserGuideService r5, String r6, File r7, int r8) {
            Intrinsics.checkNotNullParameter(r5, "this$0");
            Intrinsics.checkNotNullParameter(r6, "$url");
            Intrinsics.checkNotNullParameter(r7, "$tempFile");
            File r2 = new File(UserGuideService.p(r5, r6));     // Catch: Exception -> L8
            if (r2.exists() == false) goto L6;
            com.yy.base.logger.m.l("UserGuideService", "doDownloadFile url: " + r6 + " finalFile exists", new Object[0]);     // Catch: Exception -> L8
            r2.delete();     // Catch: Exception -> L8
        L6:
            r7.renameTo(r2);     // Catch: Exception -> L8
            UserGuideService.q(r5).remove(r6);     // Catch: Exception -> L8
            UserGuideService.s(r5);     // Catch: Exception -> L8
            return;
        L8:
            e = move-exception;
            com.yy.base.logger.m.d("UserGuideService", "doDownloadFile onResponse tryCount:" + r8 + ", url: " + r6 + ", e: " + Log.getStackTraceString(e), new Object[0]);
            r7.delete();     // Catch: Exception -> L12
        L15:
            if (r8 < 3) goto L17;
        L19:
            UserGuideService.q(r5).remove(r6);
            return;
        L17:
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L19;
            UserGuideService.n(r5, r6, r8 + 1);
            return;
        L12:
            e = move-exception;
            com.yy.base.logger.m.d("UserGuideService", "doDownloadFile onResponse error: " + Log.getStackTraceString(e), new Object[0]);
            goto L15
        }

        @Override // com.hiyo.grace.h
        public void onFailure(@Nullable com.hiyo.grace.g<File> r4, @Nullable Throwable r5) {
            com.yy.base.logger.m.d("UserGuideService", "doDownloadFile onFailure tryCount:" + this.a + ", url: " + this.b + " failed, e: " + Log.getStackTraceString(r5), new Object[0]);     // Catch: Exception -> L5
            this.d.delete();     // Catch: Exception -> L5
        L8:
            if (this.a < 3) goto L10;
        L12:
            UserGuideService.q(this.c).remove(this.b);
            return;
        L10:
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L12;
            UserGuideService.n(this.c, this.b, this.a + 1);
            return;
        L5:
            e = move-exception;
            com.yy.base.logger.m.d("UserGuideService", "doDownloadFile onFailure error: " + Log.getStackTraceString(e), new Object[0]);
            goto L8
        }

        @Override // com.hiyo.grace.h
        public void onResponse(@Nullable com.hiyo.grace.g<File> r4, @Nullable r1<File> r5) {
            com.yy.base.logger.m.l("UserGuideService", "doDownloadFile tryCount:" + this.a + ", url: " + this.b + " success", new Object[0]);
            final UserGuideService r6 = this.c;
            final String r7 = this.b;
            final File r0 = this.d;
            final int r1 = this.a;
            com.yy.base.thread.c.e(2, new p(r6, r7, r0, r1));
        }
    }

    static {
        j = new a(null);
    }

    public UserGuideService() {
        this.a = new ConcurrentHashMap();
        this.b = kotlin.k.b(UserGuideService$mData$2.INSTANCE);
        d r0 = new d();
        this.c = r0;
        J().setLocalSkipTextColor("#666666");
        J().setLocalSkipStrokeColor("#e9ecf1");
        UnifyConfig.INSTANCE.registerListener(BssCode.USER_GUIDE_CONFIG, new k(this));
        z.i().p(com.yy.framework.core.e.p, this);
        z.i().p(com.yy.framework.core.e.q, this);
        z.i().p(com.yy.appbase.notify.a.H, this);
        z.i().p(a0.y, this);
        r0.q();
    }

    private static final void A() {
        v.r().a(com.yy.framework.core.d.OPEN_USER_GUIDE_PAGE);
    }

    private final void C(String r6, int r7) {
        this.a.put(r6, Boolean.TRUE);     // Catch: Exception -> L8
        File r2 = new File(X(r6));     // Catch: Exception -> L8
        com.yy.base.logger.m.l("UserGuideService", "doDownloadFile tryCount:" + r7 + ", url: " + r6 + ", tempFile: " + r2.getAbsolutePath(), new Object[0]);     // Catch: Exception -> L8
        if (r2.exists() == false) goto L6;
        com.yy.base.logger.m.l("UserGuideService", "doDownloadFile url: " + r6 + " tempFile exists", new Object[0]);     // Catch: Exception -> L8
        r2.delete();     // Catch: Exception -> L8
    L6:
        HttpUtil.downloadFile(r6, X(r6), new c(r7, r6, this, r2));     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.d("UserGuideService", "doDownloadFile error: " + Log.getStackTraceString(e), new Object[0]);
    }

    private final String D(String r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append(com.yy.base.utils.filestorage.b.l().j());
        String r1 = File.separator;
        r0.append(r1);
        r0.append("user_guide");
        r0.append(r1);
        r0.append(r4.hashCode());
        return r0.toString();
    }

    private final tc E() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.USER_GUIDE_CONFIG);
        if ((r0 instanceof tc) == false) goto L5;
        tc r1 = (tc) r0;
    L6:
        if (r1 == null) goto L8;
        return r1;
    L8:
        com.yy.base.logger.m.l("UserGuideService", "getConfig from unify config is null", new Object[0]);
        String r2 = H();
        if (r2 != null) goto L11;
    L14:
        boolean r4 = true;
    L15:
        if (r4 == false) goto L18;
        com.yy.base.logger.m.l("UserGuideService", "getConfig from local is null", new Object[0]);
        return null;
    L18:
        com.yy.base.logger.m.l("UserGuideService", "getConfig from local not null", new Object[0]);
        tc r5 = new tc();     // Catch: Exception -> L21
        r5.parseConfig(r2);     // Catch: Exception -> L21
        return r5;
    L21:
        e = move-exception;
        com.yy.base.logger.m.d("UserGuideService", "getConfig error: " + Log.getStackTraceString(e), new Object[0]);
        return null;
    L11:
        if (r2.length() == 0) goto L14;
        r4 = false;
        goto L15
    L5:
        r1 = null;
        goto L6
    }

    private final String H() {
        BufferedReader r2 = null;
    L25:
        e = e;
        BufferedReader r5 = null;
    L44:
        com.yy.base.logger.m.d("UserGuideService", "getLocalConfigContent error: " + Log.getStackTraceString(e), new Object[0]);     // Catch: Throwable -> L34
        if (r5 != null) goto L48;
    L33:
        return null;
    L48:
        r5.close();     // Catch: Exception -> L31
    L31:
        e = move-exception;
        com.yy.base.logger.m.d("UserGuideService", "getLocalConfigContent finally error: " + Log.getStackTraceString(e), new Object[0]);
    L34:
        th = th;
        r2 = r5;
    L36:
        if (r2 != null) goto L46;
    L41:
        throw th;
    L46:
        r2.close();     // Catch: Exception -> L39
    L39:
        e = move-exception;
        com.yy.base.logger.m.d("UserGuideService", "getLocalConfigContent finally error: " + Log.getStackTraceString(e), new Object[0]);
    L23:
        th = th;
        goto L36
    L4:
        if (new File(S()).exists() == true) goto L7;
        com.yy.base.logger.m.l("UserGuideService", "getLocalConfigContent file not exist", new Object[0]);     // Catch: Throwable -> L23 Exception -> L25
        return null;
    L7:
        BufferedReader r4 = new BufferedReader(new FileReader(S()), 4096);     // Catch: Throwable -> L23 Exception -> L25
        StringBuilder r6 = new StringBuilder();     // Catch: Throwable -> L19 Exception -> L21
    L9:
        String r7 = r4.readLine();     // Catch: Throwable -> L19 Exception -> L21
        if (r7 == null) goto L11;
        r6.append(r7);     // Catch: Throwable -> L19 Exception -> L21
        r6.append("\n");     // Catch: Throwable -> L19 Exception -> L21
        goto L9
    L11:
        String r3 = r6.toString();     // Catch: Throwable -> L19 Exception -> L21
        r4.close();     // Catch: Exception -> L14
    L16:
        return r3;
    L14:
        e = move-exception;
        com.yy.base.logger.m.d("UserGuideService", "getLocalConfigContent finally error: " + Log.getStackTraceString(e), new Object[0]);
        goto L16
    L21:
        e = move-exception;
        r5 = r4;
        e = e;
    L19:
        th = move-exception;
        th = th;
        r2 = r4;
        goto L36
    }

    private final UserGuideModuleData J() {
        return (UserGuideModuleData) this.b.getValue();
    }

    private final void K() {
        com.yy.base.thread.c.e(2, new j(this));
    }

    private static final void N(final UserGuideService r15) {
        Intrinsics.checkNotNullParameter(r15, "this$0");
        tc r0 = r15.E();
        if (r0 != null) goto L7;
        com.yy.base.logger.m.l("UserGuideService", "handleData config data is null", new Object[0]);
        return;
    L7:
        if (r0.c() == true) goto L9;
    L41:
        u.W(new l(r15));
        return;
    L9:
        if (r0.d() == false) goto L41;
        List<ba> r3 = r0.b();
        if (r3 != null) goto L13;
    L16:
        boolean r4 = true;
    L17:
        if (r4 == true) goto L41;
        List<ba> r1 = r0.b();
        if (r1 == null) goto L54;
        Iterator<T> r2 = r1.iterator();
    L22:
        if (r2.hasNext() == false) goto L55;
        ba r5 = (ba) r2.next();
        File r6 = new File(r15.D(r5.a()));
        if (r6.exists() == true) goto L31;
        com.yy.base.logger.m.l("UserGuideService", "handleData bg url: " + r5.a() + ", file: " + r6.getAbsolutePath() + " not exists", new Object[0]);
        if (Intrinsics.c(r15.a.get(r5.a()), Boolean.TRUE) == true) goto L30;
        com.yy.base.logger.m.l("UserGuideService", "handleData bg url: " + r5.a() + " is not downloading", new Object[0]);
        boolean r7 = com.yy.base.utils.network.g.N(com.yy.base.g.b);
        com.yy.base.logger.m.l("UserGuideService", "handleData bg network available:" + r7, new Object[0]);
        if (r7 == false) goto L32;
        r15.C(r5.a(), 1);
    L32:
        File r8 = new File(r15.D(r5.e()));
        if (r8.exists() == false) goto L34;
        com.yy.base.logger.m.l("UserGuideService", "handleData fore url: " + r5.e() + ", file: " + r8.getAbsolutePath() + " exists", new Object[0]);
        goto L22
    L34:
        com.yy.base.logger.m.l("UserGuideService", "handleData fore url: " + r5.e() + ", file: " + r8.getAbsolutePath() + " not exists", new Object[0]);
        if (Intrinsics.c(r15.a.get(r5.e()), Boolean.TRUE) == false) goto L36;
        com.yy.base.logger.m.l("UserGuideService", "handleData fore url: " + r5.e() + " is downloading", new Object[0]);
        goto L22
    L36:
        com.yy.base.logger.m.l("UserGuideService", "handleData fore url: " + r5.e() + " is not downloading", new Object[0]);
        boolean r9 = com.yy.base.utils.network.g.N(com.yy.base.g.b);
        com.yy.base.logger.m.l("UserGuideService", "handleData bg network available:" + r9, new Object[0]);
        if (r9 == false) goto L22;
        r15.C(r5.e(), 1);
        goto L22
    L30:
        com.yy.base.logger.m.l("UserGuideService", "handleData bg url: " + r5.a() + " is downloading", new Object[0]);
        goto L32
    L31:
        com.yy.base.logger.m.l("UserGuideService", "handleData bg url: " + r5.a() + ", file: " + r6.getAbsolutePath() + " exists", new Object[0]);
        goto L32
    L55:
        return;
    L54:
        return;
    L13:
        if (r3.isEmpty() == true) goto L16;
        r4 = false;
        goto L17
    }

    private static final void O(UserGuideService r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.J().getRemoteImages().clear();
        r2.J().setRemoteSkipTextColor(null);
        r2.J().setRemoteSkipStrokeColor(null);
    }

    private final String R() {
        return com.yy.base.utils.filestorage.b.l().j() + File.separator + "user_guide";
    }

    private final String S() {
        return R() + File.separator + "new_cached_user_guide_config";
    }

    private final void T() {
        com.yy.base.logger.m.l("UserGuideService", "onDeferredDeepLinkFinish mHasDeferredDeepLinkFinish: " + this.f + ", uid: " + com.yy.appbase.account.b.n(), new Object[0]);
        if (this.f == false) goto L5;
        return;
    L5:
        this.f = true;
        z();
    }

    private final void W(String r10) {
        BufferedWriter r3 = null;
        File r4 = new File(S());     // Catch: Throwable -> L19 Exception -> L21
        if (r4.exists() == false) goto L6;
        com.yy.base.logger.m.l("UserGuideService", "saveConfigContentToLocal file exist", new Object[0]);     // Catch: Throwable -> L19 Exception -> L21
        r4.delete();     // Catch: Throwable -> L19 Exception -> L21
    L6:
        File r5 = new File(R());     // Catch: Throwable -> L19 Exception -> L21
        if (r5.exists() == true) goto L9;
        com.yy.base.logger.m.l("UserGuideService", "saveConfigContentToLocal folder not exist", new Object[0]);     // Catch: Throwable -> L19 Exception -> L21
        r5.mkdirs();     // Catch: Throwable -> L19 Exception -> L21
    L9:
        r4.createNewFile();     // Catch: Throwable -> L19 Exception -> L21
        BufferedWriter r6 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(r4, true)));     // Catch: Throwable -> L19 Exception -> L21
        r6.write(r10);     // Catch: Throwable -> L15 Exception -> L17
        r6.close();     // Catch: Exception -> L13
        return;
    L13:
        e = move-exception;
        com.yy.base.logger.m.d("UserGuideService", "saveConfigContentToLocal finally error: " + Log.getStackTraceString(e), new Object[0]);
        return;
    L17:
        e = e;
        r3 = r6;
    L22:
        com.yy.base.logger.m.d("UserGuideService", "saveConfigContentToLocal error: " + Log.getStackTraceString(e), new Object[0]);     // Catch: Throwable -> L19
        if (r3 == null) goto L46;
        r3.close();     // Catch: Exception -> L26
        return;
    L26:
        e = move-exception;
        com.yy.base.logger.m.d("UserGuideService", "saveConfigContentToLocal finally error: " + Log.getStackTraceString(e), new Object[0]);
        return;
    L46:
        return;
    L15:
        th = th;
        r3 = r6;
    L29:
        if (r3 != null) goto L38;
    L34:
        throw th;
    L38:
        r3.close();     // Catch: Exception -> L32
    L32:
        e = move-exception;
        com.yy.base.logger.m.d("UserGuideService", "saveConfigContentToLocal finally error: " + Log.getStackTraceString(e), new Object[0]);
    L19:
        th = th;
    L21:
        e = e;
        goto L22
    }

    private final String X(String r2) {
        return D(r2) + "_temp";
    }

    public static /* synthetic */ void b() {
        A();
    }

    public static /* synthetic */ void c(UserGuideService r0) {
        v(r0);
    }

    public static /* synthetic */ void d(UserGuideService r0) {
        x(r0);
    }

    public static /* synthetic */ void e(UserGuideService r0, tc r1) {
        l(r0, r1);
    }

    public static /* synthetic */ void f(UserGuideService r0) {
        N(r0);
    }

    public static /* synthetic */ void h(UserGuideService r0, List r1) {
        y(r0, r1);
    }

    public static /* synthetic */ void i(UserGuideService r0) {
        O(r0);
    }

    private static final void l(UserGuideService r3, tc r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        StringBuilder r0 = new StringBuilder();
        r0.append("config USER_GUIDE_CONFIG ");
        if (r4 != null) goto L5;
        String r1 = "null";
    L6:
        r0.append(r1);
        com.yy.base.logger.m.l("UserGuideService", r0.toString(), new Object[0]);
        if (u.O() == false) goto L9;
        u.S(new b(r3, r4));
        return;
    L9:
        if (r4 != null) goto L11;
        String r5 = "";
    L12:
        t(r3, r5);
        s(r3);
        return;
    L11:
        r5 = r4.a();
        goto L12
    L5:
        r1 = "not null";
        goto L6
    }

    public static final /* synthetic */ void n(UserGuideService r0, String r1, int r2) {
        r0.C(r1, r2);
    }

    public static final /* synthetic */ String p(UserGuideService r0, String r1) {
        return r0.D(r1);
    }

    public static final /* synthetic */ ConcurrentHashMap q(UserGuideService r0) {
        return r0.a;
    }

    public static final /* synthetic */ void s(UserGuideService r0) {
        r0.K();
    }

    public static final /* synthetic */ void t(UserGuideService r0, String r1) {
        r0.W(r1);
    }

    private final boolean u() {
        boolean r0 = d1.g("remote_user_guide_show", false);
        com.yy.base.logger.m.l("UserGuideService", "hasRemoteShow : " + r0, new Object[0]);
        if (r0 == false) goto L5;
        return false;
    L5:
        boolean r1 = d1.g("has_enter_3d_room", false);
        com.yy.base.logger.m.l("UserGuideService", "hasEnter3dRoom : " + r1, new Object[0]);
        if (r1 == true) goto L43;
        tc r2 = E();
        if (r2 != null) goto L11;
        com.yy.base.thread.c.b(1, new m(this));
        com.yy.base.logger.m.l("UserGuideService", "canShowUserGuide config data is null", new Object[0]);
        goto L43
    L11:
        if (r2.c() == true) goto L13;
    L42:
        com.yy.base.thread.c.b(1, new o(this));
        goto L43
    L13:
        if (r2.d() == false) goto L42;
        List<ba> r3 = r2.b();
        if (r3 != null) goto L17;
    L20:
        boolean r4 = true;
    L21:
        if (r4 == true) goto L42;
        List<ba> r5 = r2.b();
        if (r5 == null) goto L35;
        Iterator<T> r6 = r5.iterator();
        boolean r7 = false;
    L26:
        if (r6.hasNext() == false) goto L36;
        ba r8 = (ba) r6.next();
        File r9 = new File(D(r8.a()));
        File r10 = new File(D(r8.e()));
        if (r9.exists() == false) goto L29;
        if (r10.exists() == false) goto L33;
        com.yy.base.logger.m.l("UserGuideService", "canShowUserGuide bg url: " + r8.a() + ", file: " + r9.getAbsolutePath() + " exists, fore url: " + r8.e() + ", file: " + r10.getAbsolutePath() + " exists", new Object[0]);
        goto L26
    L33:
        com.yy.base.logger.m.l("UserGuideService", "canShowUserGuide fore url: " + r8.e() + ", file: " + r10.getAbsolutePath() + " not exists", new Object[0]);
    L30:
        r7 = true;
        goto L26
    L29:
        com.yy.base.logger.m.l("UserGuideService", "canShowUserGuide bg url: " + r8.a() + ", file: " + r9.getAbsolutePath() + " not exists", new Object[0]);
    L36:
        if (r7 == true) goto L43;
        final List<ba> r11 = r2.b();
        if (r11 == null) goto L40;
        com.yy.base.thread.c.b(1, new n(this, r11));
    L40:
        J().setRemoteSkipTextColor(r2.f());
        J().setRemoteSkipStrokeColor(r2.e());
        return true;
    L35:
        r7 = false;
        goto L36
    L17:
        if (r3.isEmpty() == true) goto L20;
        r4 = false;
    L43:
        return false;
    }

    private static final void v(UserGuideService r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.J().getRemoteImages().clear();
        r2.J().setRemoteSkipTextColor(null);
        r2.J().setRemoteSkipStrokeColor(null);
    }

    private static final void x(UserGuideService r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.J().getRemoteImages().clear();
        r2.J().setRemoteSkipTextColor(null);
        r2.J().setRemoteSkipStrokeColor(null);
    }

    private static final void y(UserGuideService r14, List r15) {
        Intrinsics.checkNotNullParameter(r14, "this$0");
        Intrinsics.checkNotNullParameter(r15, "$it");
        com.yy.base.event.kvo.list.a<ba> r0 = r14.J().getRemoteImages();
        ArrayList r1 = new ArrayList(r.w(r15, 10));
        Iterator r16 = r15.iterator();
    L4:
        if (r16.hasNext() == false) goto L6;
        ba r2 = (ba) r16.next();
        r1.add(new ba(r14.D(r2.a()), r14.D(r2.e()), r2.i(), r2.h(), r2.g(), r2.f(), r2.c(), r2.d(), r2.b()));
        goto L4
    L6:
        r0.d(r1);
    }

    private final void z() {
        if (this.d == true) goto L5;
        return;
    L5:
        int r0 = this.h;
        if (r0 == 1) goto L10;
        if (r0 == 2) goto L10;
        return;
    L10:
        if (this.f == true) goto L12;
        return;
    L12:
        if (this.g != 3) goto L14;
        return;
    L14:
        if (u() == false) goto L20;
        xp(true);
        u.X(new i(), 450);
        return;
    }

    @Override // com.yy.appbase.service.userguide.a
    public void Ba() {
        com.yy.base.logger.m.l("UserGuideService", "checkUserGuideWhenInit", new Object[0]);
        K();
    }

    @Override // com.yy.appbase.service.userguide.a
    public boolean Ff() {
        return this.i;
    }

    @Override // com.yy.appbase.service.userguide.a
    public void LG() {
        com.yy.base.logger.m.l("UserGuideService", "onEnterHome mHasEnterHome: " + this.d + ", uid: " + com.yy.appbase.account.b.n(), new Object[0]);
        if (this.d == false) goto L5;
        return;
    L5:
        this.d = true;
        z();
    }

    @Override // com.yy.appbase.service.userguide.a
    public void T6(@Nullable Intent r7) {
        com.yy.base.logger.m.l("UserGuideService", "onHandleIntent mHasHandleIntent: " + this.h + ", uid: " + com.yy.appbase.account.b.n(), new Object[0]);
        if (this.h == 0) goto L6;
        return;
    L6:
        if (r7 != null) goto L9;
        com.yy.base.logger.m.l("UserGuideService", "onHandleIntent intent is null", new Object[0]);
    L8:
        this.h = 1;
    L29:
        z();
        return;
    L9:
        Uri r8 = r7.getData();
        if (r8 != null) goto L12;
        com.yy.base.logger.m.l("UserGuideService", "onHandleIntent data is null", new Object[0]);
        goto L8
    L12:
        String r9 = r8.toString();
        Intrinsics.checkNotNullExpressionValue(r9, "data.toString()");
        com.yy.base.logger.m.l("UserGuideService", "onHandleIntent uri: " + r9, new Object[0]);
        if (r9.length() != 0) goto L15;
        boolean r2 = true;
    L16:
        if (r2 == true) goto L8;
        if (kotlin.text.h.P(r9, com.yy.base.env.a.a() + "home/", false, 2, null) == false) goto L21;
    L28:
        this.h = 2;
        goto L29
    L21:
        if (kotlin.text.h.P(r9, com.yy.base.env.a.a() + "homePage", false, 2, null) == true) goto L28;
        if (kotlin.text.h.P(r9, com.yy.base.env.a.a() + "dp_hago/homePage", false, 2, null) == true) goto L28;
        if (kotlin.text.h.P(r9, com.yy.base.env.a.a() + "dp_hago/home", false, 2, null) == true) goto L28;
        this.h = 3;
        d1.u("local_user_guide_show", true);
        goto L29
    L15:
        r2 = false;
        goto L16
    }

    @Override // com.yy.appbase.service.userguide.a
    public void V6(@NotNull String r2, @NotNull com.yy.appbase.service.userguide.a.InterfaceC0769a r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.c.k(r2, r3);
    }

    @Override // com.yy.appbase.service.userguide.a
    @NotNull
    public UserGuideModuleData a() {
        return J();
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        int r0 = r5.a;
        if (r0 != a0.y) goto L8;
        com.yy.base.logger.m.l("UserGuideService", "notify N_DEEPLINK_COLLECT_FINISH", new Object[0]);
        T();
        return;
    L8:
        if (r0 != com.yy.framework.core.e.p) goto L12;
        com.yy.base.logger.m.l("UserGuideService", "notify N_NETWORK_STATE_CHANGE", new Object[0]);
    L10:
        K();
        return;
    L12:
        if (r0 != com.yy.framework.core.e.q) goto L15;
        com.yy.base.logger.m.l("UserGuideService", "notify N_LOGIN_SUCCESS", new Object[0]);
        goto L10
    L15:
        if (r0 != com.yy.appbase.notify.a.H) goto L29;
        com.yy.base.logger.m.l("UserGuideService", "notify CHANNEL_ENTERED", new Object[0]);
        Object r6 = r5.b;
        if ((r6 instanceof String) == false) goto L30;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.String");
        String r7 = (String) r6;
        com.yy.base.logger.m.l("UserGuideService", "channelId: " + r7, new Object[0]);
        if (com.yy.base.utils.r.e(r7) == false) goto L21;
        return;
    L21:
        ChannelPluginData r8 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r7).R2().yf();
        if (r8 == null) goto L31;
        com.yy.base.logger.m.l("UserGuideService", "plugin mode: " + r8.mode, new Object[0]);
        if (r8.mode != 19) goto L32;
        d1.u("has_enter_3d_room", true);
        return;
    L32:
        return;
    L31:
        return;
    L30:
        return;
    }

    @Override // com.yy.appbase.service.userguide.a
    public void wJ(@Nullable DeepLinkBundle r7) {
        com.yy.base.logger.m.l("UserGuideService", "onDeferredDeepLink mHasDeferredDeeplink: " + this.g + ", uid: " + com.yy.appbase.account.b.n(), new Object[0]);
        if (this.g == 0) goto L6;
        return;
    L6:
        if (r7 != null) goto L9;
        com.yy.base.logger.m.l("UserGuideService", "onDeferredDeepLink bundle is null", new Object[0]);
    L8:
        this.g = 1;
    L26:
        z();
        return;
    L9:
        String r8 = r7.getUri().toString();
        Intrinsics.checkNotNullExpressionValue(r8, "bundle.uri.toString()");
        com.yy.base.logger.m.l("UserGuideService", "onDeferredDeepLink uri: " + r8, new Object[0]);
        if (r8.length() != 0) goto L12;
        boolean r2 = true;
    L13:
        if (r2 == true) goto L8;
        if (kotlin.text.h.P(r8, com.yy.base.env.a.a() + "home/", false, 2, null) == false) goto L18;
    L25:
        this.g = 2;
        goto L26
    L18:
        if (kotlin.text.h.P(r8, com.yy.base.env.a.a() + "homePage", false, 2, null) == true) goto L25;
        if (kotlin.text.h.P(r8, com.yy.base.env.a.a() + "dp_hago/homePage", false, 2, null) == true) goto L25;
        if (kotlin.text.h.P(r8, com.yy.base.env.a.a() + "dp_hago/home", false, 2, null) == true) goto L25;
        this.g = 3;
        d1.u("local_user_guide_show", true);
        goto L26
    L12:
        r2 = false;
        goto L13
    }

    @Override // com.yy.appbase.service.userguide.a
    public void xp(boolean r3) {
        boolean r0 = this.i;
        this.i = r3;
        if (r0 == false) goto L7;
        if (r0 == r3) goto L8;
        z.i().l(new y(com.yy.appbase.notify.a.W0));
        return;
    L8:
        return;
    }
}
