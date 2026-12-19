package com.yy.hiyo.module.splash;

import android.util.Log;
import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.w1;
import com.yy.hiyo.proto.RPCManagerWrapper;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r0;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.r;
import kotlin.collections.s0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.splash.GetUserSplashListReq;
import net.ihago.base.srv.splash.GetUserSplashListRes;
import net.ihago.base.srv.splash.SplashRankInfo;
import net.ihago.base.srv.splash.SplashRankUserInfo;
import net.ihago.base.srv.splash.UserPreloadSplashInfo;
import net.ihago.base.srv.splash.UserSplashConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class SplashModel {

    @NotNull
    public static final SplashModel a = null;

    @NotNull
    private static final String b = null;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.module.splash.SplashModel$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C2158a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C2158a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.game.service.i.class, new C2158a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("SplashModel", "run timer task", new Object[0]);
            SplashModel.a.f();
            u.r(this, 600000);
        }
    }

    static {
        SplashModel r0 = new SplashModel();
        a = r0;
        String r1 = w1.H().getAbsolutePath() + "/splash/sconfig_v2.txt";
        b = r1;
        com.yy.base.logger.m.l("SplashModel", "configSavePath: " + r1, new Object[0]);
        r0.g();
        r0.c();
    }

    private SplashModel() {
    }

    private final String a() {
        String r2 = d1.p("key_dl_campaign_for_splash", null);
        StringBuilder r0 = new StringBuilder();
        r0.append("settingFlags : ");
        if (r2 != null) goto L5;
        String r3 = "null";
    L6:
        r0.append(r3);
        com.yy.base.logger.m.l("SplashModel", r0.toString(), new Object[0]);
        if (r2 != null) goto L9;
    L12:
        boolean r4 = true;
    L13:
        if (r4 == false) goto L28;
        return null;
    L28:
        Intrinsics.checkNotNullExpressionValue(r2, "settingFlags");     // Catch: Exception -> L25
        List r5 = kotlin.text.h.J0(r2, new String[]{"`"}, false, 0, 6, null);     // Catch: Exception -> L25
        com.yy.base.logger.m.l("SplashModel", "settingArr size: " + r5.size(), new Object[0]);     // Catch: Exception -> L25
        if (r5.size() != 2) goto L30;
        long r6 = Long.parseLong((String) r5.get(1));     // Catch: Exception -> L25
        if (r6 > 0) goto L20;
        return null;
    L20:
        if (r6 < System.currentTimeMillis()) goto L22;
        return null;
    L22:
        if ((r6 + ((long) 172800000)) <= System.currentTimeMillis()) goto L33;
        return (String) r5.get(0);
    L33:
        return null;
    L30:
        return null;
    L25:
        e = move-exception;
        com.yy.base.logger.m.d("SplashModel", "getSaveCampaign error: " + Log.getStackTraceString(e), new Object[0]);
        return null;
    L9:
        if (kotlin.text.h.C(r2) == true) goto L12;
        r4 = false;
        goto L13
    L5:
        r3 = r2;
        goto L6
    }

    private final void b(GetUserSplashListRes r13) {
        if (ServiceManagerProxy.e() == true) goto L6;
        com.yy.base.logger.m.d("SplashModel", "preloadGame service not init", new Object[0]);
        return;
    L6:
        HashSet r0 = new HashSet();
        List<UserSplashConfig> r3 = r13.splashes;
        Intrinsics.checkNotNullExpressionValue(r3, "data.splashes");
        Iterator<T> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L14;
        String r5 = ((UserSplashConfig) r4.next()).game_id;
        if (r5 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue(r5, "game_id");
        if ((!kotlin.text.h.C(kotlin.text.h.f1(r5).toString())) == false) goto L8;
        r0.add(kotlin.text.h.f1(r5).toString());
        goto L8
    L14:
        List<UserPreloadSplashInfo> r14 = r13.preload_splashes;
        if (r14 == null) goto L26;
        Iterator<T> r15 = r14.iterator();
    L18:
        if (r15.hasNext() == false) goto L26;
        UserPreloadSplashInfo r6 = (UserPreloadSplashInfo) r15.next();
        if (r6 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue(r6, "preloadData");
        String r7 = r6.game_id;
        if (r7 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue(r7, "game_id");
        if ((!kotlin.text.h.C(kotlin.text.h.f1(r7).toString())) == false) goto L18;
        r0.add(kotlin.text.h.f1(r7).toString());
    L26:
        com.yy.base.logger.m.l("SplashModel", "preloadGame games: " + r.r0(r0, ",", null, null, 0, null, null, 62, null), new Object[0]);
    L31:
        e = move-exception;
        com.yy.base.logger.m.d("SplashModel", "preloadGame inner error: " + Log.getStackTraceString(e), new Object[0]);
        return;
    L28:
        if ((!r0.isEmpty()) == false) goto L52;
        ServiceManagerProxy.b(new a(new SplashModel$preloadGame$3(r0)));     // Catch: Exception -> L31
        return;
    }

    private final void c() {
        ResPersistUtils.o(ResPersistUtils.Dir.SPLASH, s0.f(new String[]{"https://o-static.ihago.net/ikxd/2ac209e978caf58fff3b33358c1d6e99/zuoyou.mp4", "https://o-static.ihago.net/ikxd/d796f1c5da6168ba0e8490c744bc1050/fangdasuoxiao.mp4", "https://o-static.ihago.net/ikxd/bb4ed935da1d619e574513a9ee703d13/fangxiangpan.mp4"}));
    }

    private final void d(GetUserSplashListRes r12) {
        LinkedHashSet r9 = new LinkedHashSet();
        List<UserPreloadSplashInfo> r0 = r12.preload_splashes;
        Intrinsics.checkNotNullExpressionValue(r0, "res.preload_splashes");
        Iterator<T> r1 = r0.iterator();
    L3:
        boolean r2 = true;
        if (r1.hasNext() == false) goto L22;
        UserPreloadSplashInfo r3 = (UserPreloadSplashInfo) r1.next();
        String r4 = r3.resource_url;
        if (r4 != null) goto L8;
    L11:
        boolean r5 = true;
    L12:
        if (r5 == true) goto L3;
        String r6 = r3.resource_url;
        Intrinsics.checkNotNullExpressionValue(r6, "preloadData.resource_url");
        r9.add(r6);
        List<String> r7 = r3.rank_user_images;
        if (r7 != null) goto L17;
    L20:
        if (r2 == true) goto L3;
        List<String> r8 = r3.rank_user_images;
        Intrinsics.checkNotNullExpressionValue(r8, "preloadData.rank_user_images");
        r9.addAll(r8);
        goto L3
    L17:
        if (r7.isEmpty() == true) goto L20;
        r2 = false;
        goto L20
    L8:
        if (kotlin.text.h.C(r4) == true) goto L11;
        r5 = false;
        goto L12
    L22:
        List<UserSplashConfig> r13 = r12.splashes;
        if (r13 == null) goto L62;
        Iterator<T> r14 = r13.iterator();
    L26:
        if (r14.hasNext() == false) goto L62;
        UserSplashConfig r10 = (UserSplashConfig) r14.next();
        if (r10 == null) goto L26;
        Intrinsics.checkNotNullExpressionValue(r10, RemoteMessageConst.DATA);
        String r11 = r10.resource_url;
        if (r11 != null) goto L32;
    L35:
        boolean r15 = true;
    L36:
        if (r15 == true) goto L38;
        String r16 = r10.resource_url;
        Intrinsics.checkNotNullExpressionValue(r16, "it.resource_url");
        r9.add(r16);
    L38:
        SplashRankInfo r17 = r10.rank_info;
        if (r17 == null) goto L26;
        Intrinsics.checkNotNullExpressionValue(r17, "rank_info");
        List<SplashRankUserInfo> r18 = r17.users;
        if (r18 != null) goto L43;
    L46:
        boolean r19 = true;
    L47:
        if (r19 == true) goto L26;
        List<SplashRankUserInfo> r20 = r17.users;
        Intrinsics.checkNotNullExpressionValue(r20, "splashRankInfo.users");
        Iterator<T> r21 = r20.iterator();
    L50:
        if (r21.hasNext() == false) goto L26;
        SplashRankUserInfo r22 = (SplashRankUserInfo) r21.next();
        if (r22 == null) goto L50;
        String r23 = r22.image;
        if (r23 != null) goto L56;
    L59:
        boolean r24 = true;
    L60:
        if (r24 == true) goto L50;
        String r25 = r22.image;
        Intrinsics.checkNotNullExpressionValue(r25, "splashRankUserInfo.image");
        r9.add(r25);
        goto L50
    L56:
        if (kotlin.text.h.C(r23) == true) goto L59;
        r24 = false;
        goto L60
    L43:
        if (r18.isEmpty() == true) goto L46;
        r19 = false;
        goto L47
    L32:
        if (kotlin.text.h.C(r11) == true) goto L35;
        r15 = false;
    L62:
        com.yy.base.logger.m.l("SplashModel", "preloadResource to preload urls: " + r.r0(r9, ",", null, null, 0, null, null, 62, null), new Object[0]);
        ResPersistUtils.o(ResPersistUtils.Dir.SPLASH, r9);
    }

    private final void g() {
        u.r(new b(), 600000);
    }

    private final synchronized void h(GetUserSplashListRes r4) {
        monitor-enter(this);
        String r1 = b;     // Catch: Throwable -> L5 Exception -> L7
        new File(r1).createNewFile();     // Catch: Throwable -> L5 Exception -> L7
        w1.E0(r4.encode(), r1);     // Catch: Throwable -> L5 Exception -> L7
    L9:
        monitor-exit(this);
        return;
    L5:
        th = move-exception;
        throw th;
    L7:
        e = move-exception;
        com.yy.base.logger.m.d("SplashModel", "writeConfig error: " + Log.getStackTraceString(e), new Object[0]);     // Catch: Throwable -> L5
        goto L9
    }

    @Nullable
    public final synchronized GetUserSplashListRes e() {
        monitor-enter(this);
        GetUserSplashListRes r0 = null;
        String r2 = b;     // Catch: Throwable -> L19 Exception -> L21
        if (w1.l0(r2) == true) goto L7;
        com.yy.base.logger.m.d("SplashModel", "readConfig path is not exist: %s", new Object[]{r2});     // Catch: Throwable -> L19 Exception -> L21
    L23:
        monitor-exit(this);
        return null;
    L7:
        byte[] r3 = w1.q0(r2);     // Catch: Throwable -> L19 Exception -> L21
        if (r3 != null) goto L10;
    L17:
        monitor-exit(this);
        return r0;
    L10:
        if (r3.length != 0) goto L12;
        boolean r4 = true;
    L14:
        if ((!r4) == false) goto L17;
        r0 = GetUserSplashListRes.ADAPTER.decode(r3);     // Catch: Throwable -> L19 Exception -> L21
        goto L17
    L12:
        r4 = false;
    L19:
        th = move-exception;
        throw th;
    L21:
        e = move-exception;
        com.yy.base.logger.m.d("SplashModel", "readConfig error: " + Log.getStackTraceString(e), new Object[0]);     // Catch: Throwable -> L19
        goto L23
    }

    @WorkerThread
    @Nullable
    public final GetUserSplashListRes f() {
        com.yy.base.logger.m.l("SplashModel", "requestSplashAndSaveSync uid: " + com.yy.appbase.account.b.n(), new Object[0]);
        String r0 = RPCManagerWrapper.W();
        boolean r2 = true;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        if (r1 == true) goto L33;
        String r3 = RPCManagerWrapper.b0();
        if (r3 != null) goto L14;
    L17:
        if (r2 == true) goto L33;
        if (com.yy.appbase.account.b.n() <= 0) goto L33;
        GetUserSplashListReq.Builder r4 = new GetUserSplashListReq.Builder();
        String r5 = a();
        if (r5 != null) goto L24;
        r5 = "";
    L24:
        GetUserSplashListReq r6 = r4.campaign(r5).uid(Long.valueOf(com.yy.appbase.account.b.n())).build();
        p0.a r7 = p0.a;
        Object r8 = net.ihago.base.srv.splash.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r8, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r6, HiAnalyticsConstant.Direction.REQUEST);
        Object r9 = ((net.ihago.base.srv.splash.a) ((com.yy.hiyo.proto.l) r8)).a(r6).e();
        com.yy.base.logger.m.l("SplashModel", "requestSplashAndSaveSync result " + r9, new Object[0]);
        if ((r9 instanceof r0) == false) goto L28;
        r0 r10 = (r0) r9;
        Object r11 = r10.f();
        Intrinsics.e(r11);
        d((GetUserSplashListRes) r11);
        Object r12 = r10.f();
        Intrinsics.e(r12);
        b((GetUserSplashListRes) r12);
        Object r13 = r10.f();
        Intrinsics.e(r13);
        h((GetUserSplashListRes) r13);
        return (GetUserSplashListRes) r10.f();
    L28:
        if ((r9 instanceof com.yy.hiyo.proto.g) == false) goto L32;
        com.yy.base.logger.m.d("SplashModel", "requestSplash fail " + r9, new Object[0]);
        return null;
    L32:
        throw new NoWhenBranchMatchedException();
    L14:
        if (r3.length() == 0) goto L17;
        r2 = false;
    L33:
        com.yy.base.logger.m.d("SplashModel", "requestSplashAndSaveSync failed, prepareUrl: " + RPCManagerWrapper.W() + ", token: " + RPCManagerWrapper.b0() + ", uid: " + com.yy.appbase.account.b.n(), new Object[0]);
        return null;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L10
    }
}
