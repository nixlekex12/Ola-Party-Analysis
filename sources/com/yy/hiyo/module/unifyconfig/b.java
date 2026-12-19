package com.yy.hiyo.module.unifyconfig;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.SimpleNetStringRespCallback;
import com.yy.appbase.http.tags.IgnorePCIDTag;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ARBeautyFilterConfig;
import com.yy.appbase.unifyconfig.config.AabDfmConfig;
import com.yy.appbase.unifyconfig.config.AgeRestrainConfig;
import com.yy.appbase.unifyconfig.config.BackupHostConfig;
import com.yy.appbase.unifyconfig.config.BbsAggTagPageConfig;
import com.yy.appbase.unifyconfig.config.BossDelayParseConfig;
import com.yy.appbase.unifyconfig.config.CIMSdkConfig;
import com.yy.appbase.unifyconfig.config.ChannelDelayNotifyInterceptorConfig;
import com.yy.appbase.unifyconfig.config.ChannelNotifyInterceptorConfig;
import com.yy.appbase.unifyconfig.config.ChannelPushConfig;
import com.yy.appbase.unifyconfig.config.ChannelShareConfig;
import com.yy.appbase.unifyconfig.config.ChannelSwipeAdConfig;
import com.yy.appbase.unifyconfig.config.ChannelTabConfig;
import com.yy.appbase.unifyconfig.config.CoCosSdkConfig;
import com.yy.appbase.unifyconfig.config.CrashSdkConfig;
import com.yy.appbase.unifyconfig.config.DeleteAccountConfig;
import com.yy.appbase.unifyconfig.config.ExternalPackConfig;
import com.yy.appbase.unifyconfig.config.FeedbackConfig;
import com.yy.appbase.unifyconfig.config.GameLoadingTipsConfig;
import com.yy.appbase.unifyconfig.config.GrowthConfig;
import com.yy.appbase.unifyconfig.config.HiidoSdkConfig;
import com.yy.appbase.unifyconfig.config.HomePushViewConfig;
import com.yy.appbase.unifyconfig.config.HomeTownConfig;
import com.yy.appbase.unifyconfig.config.LaunchPositionTabConfig;
import com.yy.appbase.unifyconfig.config.LoginTypeConfigData;
import com.yy.appbase.unifyconfig.config.MediaRoomConfig;
import com.yy.appbase.unifyconfig.config.RechargeRiskTipsConfig;
import com.yy.appbase.unifyconfig.config.RecommendGameConfig;
import com.yy.appbase.unifyconfig.config.RevenueSdkConfig;
import com.yy.appbase.unifyconfig.config.RiskSdkConfig;
import com.yy.appbase.unifyconfig.config.RoomListQucikJoinConfig;
import com.yy.appbase.unifyconfig.config.RoomRolePermissionConfig;
import com.yy.appbase.unifyconfig.config.ShareConfig;
import com.yy.appbase.unifyconfig.config.StatisticsSampleConfig;
import com.yy.appbase.unifyconfig.config.TeamMatchGameGroupThemeConfig;
import com.yy.appbase.unifyconfig.config.TeamMultiGameConfigData;
import com.yy.appbase.unifyconfig.config.TextureConfig;
import com.yy.appbase.unifyconfig.config.TryCatchSwitchConfig;
import com.yy.appbase.unifyconfig.config.VoiceFilterConfig;
import com.yy.appbase.unifyconfig.config.WebViewLayerConfig;
import com.yy.appbase.unifyconfig.config.WebViewXSdkConfig;
import com.yy.appbase.unifyconfig.config.a2;
import com.yy.appbase.unifyconfig.config.a3;
import com.yy.appbase.unifyconfig.config.a4;
import com.yy.appbase.unifyconfig.config.a5;
import com.yy.appbase.unifyconfig.config.a6;
import com.yy.appbase.unifyconfig.config.a9;
import com.yy.appbase.unifyconfig.config.aa;
import com.yy.appbase.unifyconfig.config.ab;
import com.yy.appbase.unifyconfig.config.ac;
import com.yy.appbase.unifyconfig.config.ad;
import com.yy.appbase.unifyconfig.config.b0;
import com.yy.appbase.unifyconfig.config.b1;
import com.yy.appbase.unifyconfig.config.b3;
import com.yy.appbase.unifyconfig.config.b4;
import com.yy.appbase.unifyconfig.config.b5;
import com.yy.appbase.unifyconfig.config.b6;
import com.yy.appbase.unifyconfig.config.b9;
import com.yy.appbase.unifyconfig.config.bb;
import com.yy.appbase.unifyconfig.config.c1;
import com.yy.appbase.unifyconfig.config.c2;
import com.yy.appbase.unifyconfig.config.c3;
import com.yy.appbase.unifyconfig.config.c5;
import com.yy.appbase.unifyconfig.config.c7;
import com.yy.appbase.unifyconfig.config.c8;
import com.yy.appbase.unifyconfig.config.c9;
import com.yy.appbase.unifyconfig.config.ca;
import com.yy.appbase.unifyconfig.config.cb;
import com.yy.appbase.unifyconfig.config.cc;
import com.yy.appbase.unifyconfig.config.d0;
import com.yy.appbase.unifyconfig.config.d1;
import com.yy.appbase.unifyconfig.config.d4;
import com.yy.appbase.unifyconfig.config.d5;
import com.yy.appbase.unifyconfig.config.d6;
import com.yy.appbase.unifyconfig.config.d8;
import com.yy.appbase.unifyconfig.config.d9;
import com.yy.appbase.unifyconfig.config.da;
import com.yy.appbase.unifyconfig.config.data.AfAndFirebaseStatConfig;
import com.yy.appbase.unifyconfig.config.db;
import com.yy.appbase.unifyconfig.config.dd;
import com.yy.appbase.unifyconfig.config.e1;
import com.yy.appbase.unifyconfig.config.e2;
import com.yy.appbase.unifyconfig.config.e3;
import com.yy.appbase.unifyconfig.config.e4;
import com.yy.appbase.unifyconfig.config.e5;
import com.yy.appbase.unifyconfig.config.e6;
import com.yy.appbase.unifyconfig.config.e7;
import com.yy.appbase.unifyconfig.config.e8;
import com.yy.appbase.unifyconfig.config.e9;
import com.yy.appbase.unifyconfig.config.eb;
import com.yy.appbase.unifyconfig.config.ec;
import com.yy.appbase.unifyconfig.config.ed;
import com.yy.appbase.unifyconfig.config.f0;
import com.yy.appbase.unifyconfig.config.f1;
import com.yy.appbase.unifyconfig.config.f3;
import com.yy.appbase.unifyconfig.config.f4;
import com.yy.appbase.unifyconfig.config.f5;
import com.yy.appbase.unifyconfig.config.f6;
import com.yy.appbase.unifyconfig.config.f9;
import com.yy.appbase.unifyconfig.config.fd;
import com.yy.appbase.unifyconfig.config.g0;
import com.yy.appbase.unifyconfig.config.g4;
import com.yy.appbase.unifyconfig.config.g5;
import com.yy.appbase.unifyconfig.config.g6;
import com.yy.appbase.unifyconfig.config.g9;
import com.yy.appbase.unifyconfig.config.ga;
import com.yy.appbase.unifyconfig.config.gb;
import com.yy.appbase.unifyconfig.config.gc;
import com.yy.appbase.unifyconfig.config.h0;
import com.yy.appbase.unifyconfig.config.h1;
import com.yy.appbase.unifyconfig.config.h2;
import com.yy.appbase.unifyconfig.config.h3;
import com.yy.appbase.unifyconfig.config.h4;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.appbase.unifyconfig.config.h6;
import com.yy.appbase.unifyconfig.config.h8;
import com.yy.appbase.unifyconfig.config.h9;
import com.yy.appbase.unifyconfig.config.ha;
import com.yy.appbase.unifyconfig.config.hb;
import com.yy.appbase.unifyconfig.config.i1;
import com.yy.appbase.unifyconfig.config.i2;
import com.yy.appbase.unifyconfig.config.i5;
import com.yy.appbase.unifyconfig.config.i6;
import com.yy.appbase.unifyconfig.config.i7;
import com.yy.appbase.unifyconfig.config.i8;
import com.yy.appbase.unifyconfig.config.i9;
import com.yy.appbase.unifyconfig.config.ib;
import com.yy.appbase.unifyconfig.config.ic;
import com.yy.appbase.unifyconfig.config.id;
import com.yy.appbase.unifyconfig.config.j3;
import com.yy.appbase.unifyconfig.config.j4;
import com.yy.appbase.unifyconfig.config.j5;
import com.yy.appbase.unifyconfig.config.j6;
import com.yy.appbase.unifyconfig.config.j9;
import com.yy.appbase.unifyconfig.config.ja;
import com.yy.appbase.unifyconfig.config.jb;
import com.yy.appbase.unifyconfig.config.jc;
import com.yy.appbase.unifyconfig.config.k1;
import com.yy.appbase.unifyconfig.config.k2;
import com.yy.appbase.unifyconfig.config.k4;
import com.yy.appbase.unifyconfig.config.k5;
import com.yy.appbase.unifyconfig.config.k6;
import com.yy.appbase.unifyconfig.config.k7;
import com.yy.appbase.unifyconfig.config.k8;
import com.yy.appbase.unifyconfig.config.k9;
import com.yy.appbase.unifyconfig.config.kb;
import com.yy.appbase.unifyconfig.config.kd;
import com.yy.appbase.unifyconfig.config.l0;
import com.yy.appbase.unifyconfig.config.l3;
import com.yy.appbase.unifyconfig.config.l5;
import com.yy.appbase.unifyconfig.config.l6;
import com.yy.appbase.unifyconfig.config.l7;
import com.yy.appbase.unifyconfig.config.l8;
import com.yy.appbase.unifyconfig.config.l9;
import com.yy.appbase.unifyconfig.config.la;
import com.yy.appbase.unifyconfig.config.lb;
import com.yy.appbase.unifyconfig.config.lc;
import com.yy.appbase.unifyconfig.config.m1;
import com.yy.appbase.unifyconfig.config.m6;
import com.yy.appbase.unifyconfig.config.m7;
import com.yy.appbase.unifyconfig.config.m8;
import com.yy.appbase.unifyconfig.config.mc;
import com.yy.appbase.unifyconfig.config.md;
import com.yy.appbase.unifyconfig.config.n;
import com.yy.appbase.unifyconfig.config.n0;
import com.yy.appbase.unifyconfig.config.n1;
import com.yy.appbase.unifyconfig.config.n2;
import com.yy.appbase.unifyconfig.config.n4;
import com.yy.appbase.unifyconfig.config.n5;
import com.yy.appbase.unifyconfig.config.n7;
import com.yy.appbase.unifyconfig.config.n8;
import com.yy.appbase.unifyconfig.config.n9;
import com.yy.appbase.unifyconfig.config.na;
import com.yy.appbase.unifyconfig.config.nc;
import com.yy.appbase.unifyconfig.config.nd;
import com.yy.appbase.unifyconfig.config.o0;
import com.yy.appbase.unifyconfig.config.o2;
import com.yy.appbase.unifyconfig.config.o4;
import com.yy.appbase.unifyconfig.config.o5;
import com.yy.appbase.unifyconfig.config.o8;
import com.yy.appbase.unifyconfig.config.o9;
import com.yy.appbase.unifyconfig.config.ob;
import com.yy.appbase.unifyconfig.config.oc;
import com.yy.appbase.unifyconfig.config.od;
import com.yy.appbase.unifyconfig.config.opt.thread.ThreadProxyConfig;
import com.yy.appbase.unifyconfig.config.p;
import com.yy.appbase.unifyconfig.config.p2;
import com.yy.appbase.unifyconfig.config.p3;
import com.yy.appbase.unifyconfig.config.p6;
import com.yy.appbase.unifyconfig.config.p7;
import com.yy.appbase.unifyconfig.config.p8;
import com.yy.appbase.unifyconfig.config.p9;
import com.yy.appbase.unifyconfig.config.pb;
import com.yy.appbase.unifyconfig.config.pc;
import com.yy.appbase.unifyconfig.config.pd;
import com.yy.appbase.unifyconfig.config.q;
import com.yy.appbase.unifyconfig.config.q0;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.q3;
import com.yy.appbase.unifyconfig.config.q4;
import com.yy.appbase.unifyconfig.config.q5;
import com.yy.appbase.unifyconfig.config.q6;
import com.yy.appbase.unifyconfig.config.q8;
import com.yy.appbase.unifyconfig.config.q9;
import com.yy.appbase.unifyconfig.config.qa;
import com.yy.appbase.unifyconfig.config.qb;
import com.yy.appbase.unifyconfig.config.r1;
import com.yy.appbase.unifyconfig.config.r3;
import com.yy.appbase.unifyconfig.config.r4;
import com.yy.appbase.unifyconfig.config.r5;
import com.yy.appbase.unifyconfig.config.r8;
import com.yy.appbase.unifyconfig.config.rc;
import com.yy.appbase.unifyconfig.config.rd;
import com.yy.appbase.unifyconfig.config.s;
import com.yy.appbase.unifyconfig.config.s0;
import com.yy.appbase.unifyconfig.config.s2;
import com.yy.appbase.unifyconfig.config.s5;
import com.yy.appbase.unifyconfig.config.s7;
import com.yy.appbase.unifyconfig.config.s8;
import com.yy.appbase.unifyconfig.config.s9;
import com.yy.appbase.unifyconfig.config.sa;
import com.yy.appbase.unifyconfig.config.sb;
import com.yy.appbase.unifyconfig.config.sd;
import com.yy.appbase.unifyconfig.config.t0;
import com.yy.appbase.unifyconfig.config.t1;
import com.yy.appbase.unifyconfig.config.t2;
import com.yy.appbase.unifyconfig.config.t3;
import com.yy.appbase.unifyconfig.config.t4;
import com.yy.appbase.unifyconfig.config.t6;
import com.yy.appbase.unifyconfig.config.t9;
import com.yy.appbase.unifyconfig.config.tb;
import com.yy.appbase.unifyconfig.config.tc;
import com.yy.appbase.unifyconfig.config.td;
import com.yy.appbase.unifyconfig.config.u0;
import com.yy.appbase.unifyconfig.config.u2;
import com.yy.appbase.unifyconfig.config.u4;
import com.yy.appbase.unifyconfig.config.u5;
import com.yy.appbase.unifyconfig.config.u6;
import com.yy.appbase.unifyconfig.config.u7;
import com.yy.appbase.unifyconfig.config.ua;
import com.yy.appbase.unifyconfig.config.uc;
import com.yy.appbase.unifyconfig.config.v;
import com.yy.appbase.unifyconfig.config.v0;
import com.yy.appbase.unifyconfig.config.v1;
import com.yy.appbase.unifyconfig.config.v2;
import com.yy.appbase.unifyconfig.config.v3;
import com.yy.appbase.unifyconfig.config.v4;
import com.yy.appbase.unifyconfig.config.v5;
import com.yy.appbase.unifyconfig.config.v7;
import com.yy.appbase.unifyconfig.config.v8;
import com.yy.appbase.unifyconfig.config.va;
import com.yy.appbase.unifyconfig.config.vb;
import com.yy.appbase.unifyconfig.config.vd;
import com.yy.appbase.unifyconfig.config.w;
import com.yy.appbase.unifyconfig.config.w0;
import com.yy.appbase.unifyconfig.config.w3;
import com.yy.appbase.unifyconfig.config.w4;
import com.yy.appbase.unifyconfig.config.w5;
import com.yy.appbase.unifyconfig.config.w6;
import com.yy.appbase.unifyconfig.config.w9;
import com.yy.appbase.unifyconfig.config.wb;
import com.yy.appbase.unifyconfig.config.wd;
import com.yy.appbase.unifyconfig.config.x0;
import com.yy.appbase.unifyconfig.config.x2;
import com.yy.appbase.unifyconfig.config.x3;
import com.yy.appbase.unifyconfig.config.x4;
import com.yy.appbase.unifyconfig.config.x8;
import com.yy.appbase.unifyconfig.config.xa;
import com.yy.appbase.unifyconfig.config.y;
import com.yy.appbase.unifyconfig.config.y0;
import com.yy.appbase.unifyconfig.config.y1;
import com.yy.appbase.unifyconfig.config.y2;
import com.yy.appbase.unifyconfig.config.y3;
import com.yy.appbase.unifyconfig.config.y4;
import com.yy.appbase.unifyconfig.config.y5;
import com.yy.appbase.unifyconfig.config.y7;
import com.yy.appbase.unifyconfig.config.y9;
import com.yy.appbase.unifyconfig.config.yb;
import com.yy.appbase.unifyconfig.config.yd;
import com.yy.appbase.unifyconfig.config.z;
import com.yy.appbase.unifyconfig.config.z0;
import com.yy.appbase.unifyconfig.config.z5;
import com.yy.appbase.unifyconfig.config.z8;
import com.yy.appbase.unifyconfig.config.zb;
import com.yy.appbase.unifyconfig.config.zc;
import com.yy.base.logger.m;
import com.yy.base.metric.StatReporter;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.framework.core.k;
import com.yy.hiyo.channel.base.bean.c0;
import com.yy.hiyo.channel.base.bean.f2;
import com.yy.hiyo.channel.base.bean.k0;
import com.yy.hiyo.channel.base.bean.l;
import com.yy.hiyo.channel.base.bean.m0;
import com.yy.hiyo.game.base.config.FavorGameConfig;
import com.yy.hiyo.game.base.config.GameCommonConfig;
import com.yy.hiyo.game.base.config.GameCrashBlackConfig;
import com.yy.hiyo.game.base.config.GameEmojiConfig;
import com.yy.hiyo.game.base.config.GamePublicConfig;
import com.yy.hiyo.game.base.config.GameShareConfig;
import com.yy.hiyo.game.base.config.GameShortCutConfig;
import com.yy.hiyo.game.base.config.GameWebSockectConfig;
import com.yy.hiyo.game.base.config.GangupInviteConfig;
import com.yy.hiyo.game.base.config.NotchBlackConfig;
import com.yy.hiyo.game.base.config.TranslucentBarBlackConfig;
import com.yy.hiyo.game.base.config.WebPreloadConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b extends k implements com.yy.appbase.unifyconfig.f, com.yy.base.metric.e {
    private static final Object l = null;
    private static final Map<BssCode, Class<? extends com.yy.appbase.unifyconfig.config.a>> m = null;
    private final ConcurrentHashMap<String, com.yy.appbase.unifyconfig.config.a> a;
    private final ConcurrentHashMap<String, List<com.yy.appbase.unifyconfig.e<? extends com.yy.appbase.unifyconfig.config.a>>> b;
    private final AtomicBoolean c;
    private final AtomicBoolean d;
    private final AtomicBoolean f;
    private int g;
    private String h;
    private final Map<String, Integer> i;
    private final com.yy.base.taskexecutor.j j;
    private final CountDownLatch k;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ b b;

        a(b r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = b.xO(this.b);     // Catch: Exception -> L11
            Object r1 = b.yO();     // Catch: Exception -> L11
            monitor-enter(r1);     // Catch: Exception -> L11
            w1.R0(w1.z(r0, false), this.a.getBytes(), false);     // Catch: Throwable -> L8
            monitor-exit(r1);     // Catch: Throwable -> L8
        L17:
            return;
        L8:
            th = move-exception;
            throw th;     // Catch: Exception -> L11
        L11:
            e = move-exception;
            m.e("UnifyConfigController", e);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.module.unifyconfig.b$b, reason: collision with other inner class name */
    class RunnableC2161b implements Runnable {
        final /* synthetic */ b a;

        RunnableC2161b(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.uO(this.a);
        }
    }

    class c implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ boolean b;
        final /* synthetic */ b c;

        c(b r1, List r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.vO(this.c, this.a, this.b);
        }
    }

    class d extends SimpleNetStringRespCallback {
        final /* synthetic */ boolean a;
        final /* synthetic */ List b;
        final /* synthetic */ long c;
        final /* synthetic */ List d;
        final /* synthetic */ b e;

        class a implements Runnable {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.uO(this.a.e);
            }
        }

        d(b r1, String r2, boolean r3, List r4, long r5, List r7) {
            this.e = r1;
            this.a = r3;
            this.b = r4;
            this.c = r5;
            this.d = r7;
            super(r2);
        }

        @Override // com.yy.appbase.http.SimpleNetStringRespCallback, com.yy.appbase.http.INetRespCallback
        public boolean needToken() {
            return false;
        }

        @Override // com.yy.appbase.http.SimpleNetStringRespCallback, com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r5, Exception r6, int r7) {
            super.onError(r5, r6, r7);
            m.d("UnifyConfigController", "requestConfigDataInner onError, toRequestAll=%b, mRequesting=%s", new Object[]{Boolean.valueOf(this.a), Boolean.valueOf(b.zO(this.e).get())});
            if (this.a == false) goto L7;
            b.AO(this.e).set(false);
            b.zO(this.e).set(false);
            b.DO(this.e);
            if (b.BO(this.e) > 3) goto L7;
            u.X(new a(this), 500);
        L7:
            Iterator r8 = this.b.iterator();
        L9:
            if (r8.hasNext() == false) goto L11;
            com.yy.yylite.commonbase.hiido.i.I("bossconfig/" + ((String) r8.next()), SystemClock.uptimeMillis() - this.c, "" + com.yy.base.utils.network.g.s(r6));
            goto L9
        }

        @Override // com.yy.appbase.http.SimpleNetStringRespCallback, com.yy.appbase.http.INetRespCallback
        public void onResponse(String r5, BaseResponseBean<String> r6, int r7) {
            super.onResponse(r5, r6, r7);
            m.l("UnifyConfigController", "requestConfigDataInner onResponse, toRequestAll=%b, mRequesting=%s", new Object[]{Boolean.valueOf(this.a), Boolean.valueOf(b.zO(this.e).get())});
            if (this.a == false) goto L5;
            b.AO(this.e).set(true);
            b.zO(this.e).set(false);
            b.CO(this.e, 0);
        L5:
            b.EO(this.e, r6.data, this.d);
            Iterator r8 = this.b.iterator();
        L7:
            if (r8.hasNext() == false) goto L9;
            com.yy.yylite.commonbase.hiido.i.I("bossconfig/" + ((String) r8.next()), SystemClock.uptimeMillis() - this.c, "0");
            goto L7
        }
    }

    class e implements IgnorePCIDTag {
        final /* synthetic */ b a;

        e(b r1) {
            this.a = r1;
        }
    }

    class f implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ String b;
        final /* synthetic */ b c;

        f(b r1, List r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Collection r0 = this.a;     // Catch: Exception -> L13
            if (r0 != null) goto L5;
        L6:
            r0 = b.FO().keySet();     // Catch: Exception -> L13
        L7:
            String r1 = b.GO(this.c);     // Catch: Exception -> L13
            String r2 = b.HO(this.c, r1, this.b, r0, null);     // Catch: Exception -> L13
            if (r2 != null) goto L10;
            return;
        L10:
            if (p1.k(r1, r2) == true) goto L19;
            b.IO(this.c, r2);     // Catch: Exception -> L13
            return;
        L19:
            return;
        L5:
            if (r0.size() != 0) goto L7;
        L13:
            e = move-exception;
            m.c("UnifyConfigController", "parseConfig", e, new Object[0]);
        }
    }

    class g implements Runnable {
        final /* synthetic */ com.yy.appbase.unifyconfig.config.a a;
        final /* synthetic */ String b;
        final /* synthetic */ BssCode c;
        final /* synthetic */ b d;

        g(b r1, com.yy.appbase.unifyconfig.config.a r2, String r3, BssCode r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.parseConfig(this.b);
            if (this.a.recycleAfterParse() == false) goto L5;
            this.a.recycle();
        L5:
            b.wO(this.d, this.a, this.c);
        }
    }

    class h implements Runnable {
        final /* synthetic */ b a;

        h(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.uO(this.a);
        }
    }

    class i implements Runnable {
        final /* synthetic */ com.yy.appbase.unifyconfig.e a;
        final /* synthetic */ com.yy.appbase.unifyconfig.config.a b;
        final /* synthetic */ b c;

        i(b r1, com.yy.appbase.unifyconfig.e r2, com.yy.appbase.unifyconfig.config.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.le(this.b);
        }
    }

    class j implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ com.yy.appbase.unifyconfig.config.a b;
        final /* synthetic */ b c;

        j(b r1, List r2, com.yy.appbase.unifyconfig.config.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        @SuppressLint({"LoopUsage"})
        public void run() {
            Iterator r0 = this.a.iterator();
        L4:
            if (r0.hasNext() == false) goto L12;
            com.yy.appbase.unifyconfig.e r1 = (com.yy.appbase.unifyconfig.e) r0.next();
            if (com.yy.base.g.f == true) goto L11;
            r1.le(this.b);     // Catch: Exception -> L9
        L9:
            e = move-exception;
            m.e("UnifyConfigController", e);
            goto L4
        L11:
            r1.le(this.b);
            goto L4
        }
    }

    static {
        l = new Object();
        LinkedHashMap r2 = new LinkedHashMap();
        m = r2;
        long r3 = System.currentTimeMillis();
        m.l("UnifyConfigController", "bss set init", new Object[0]);
        r2.put(BssCode.GROWTH, GrowthConfig.class);
        r2.put(BssCode.GROWTH_BUSINESS, h5.class);
        r2.put(BssCode.AB_TEST_CONFIG, com.yy.appbase.unifyconfig.config.e.class);
        r2.put(BssCode.APP_POLICY_CONFIG, s.class);
        r2.put(BssCode.PERFORMANCE_CONFIG, x8.class);
        r2.put(BssCode.LANGUAGE, x0.class);
        r2.put(BssCode.I18N_STRING_COMMON_CONFIG, y5.class);
        r2.put(BssCode.COMMON_CONFIG, q2.class);
        r2.put(BssCode.NETWORK, d8.class);
        r2.put(BssCode.NETLIB, c8.class);
        if (com.yy.base.env.a.c() == false) goto L5;
        BssCode r6 = BssCode.HAGO_APP_BACKUP_HOST;
    L6:
        r2.put(r6, BackupHostConfig.class);
        r2.put(BssCode.HOST_REPLACE_CONFIG, v5.class);
        r2.put(BssCode.STATISTICS_SAMPLE_CONFIG, StatisticsSampleConfig.class);
        r2.put(BssCode.GRACE_UNIQUE_REQUEST, b5.class);
        r2.put(BssCode.CAMPAIGN_DP, a3.class);
        r2.put(BssCode.PACKAGE_CHANNEL_DEEP_LINK, q8.class);
        r2.put(BssCode.DP_JUMP_OPT_CONFIG, y2.class);
        r2.put(BssCode.DEFAULT_IP_CONFIG, e3.class);
        r2.put(BssCode.LOGIN_TYPE_CONFIG, LoginTypeConfigData.class);
        r2.put(BssCode.HIIDO_EVENT_FILTER, n5.class);
        r2.put(BssCode.WEB_PRELOAD_CONFIG, WebPreloadConfig.class);
        r2.put(BssCode.OSS_MATCH, n8.class);
        r2.put(BssCode.NET_PREVENTDUPLICATE, com.yy.appbase.unifyconfig.config.opt.net.prevent.a.class);
        r2.put(BssCode.MEM_RECYCLE_CONFIG, com.yy.appbase.unifyconfig.config.opt.crash.a.class);
        r2.put(BssCode.BUSSINESS_LOGIC_OPT_CONFIG, y0.class);
        r2.put(BssCode.ANI_OPT_CONFIG, com.yy.appbase.unifyconfig.config.opt.ani.a.class);
        r2.put(BssCode.GENERAL_MONITOR_CONFIG, com.yy.appbase.unifyconfig.config.opt.general.monitor.a.class);
        r2.put(BssCode.AF_FIREBASE_STAT_CONFIG, AfAndFirebaseStatConfig.class);
        r2.put(BssCode.PUSH_CLEAR_CONFIG, n9.class);
        r2.put(BssCode.UNITY_RUNTIME_CONFIG, oc.class);
        r2.put(BssCode.AUDIO_RECORD_CONFIG, f0.class);
        r2.put(BssCode.GAME_SHARE_CONFIG, GameShareConfig.class);
        r2.put(BssCode.TEAM_GAME_CONFIG, pb.class);
        r2.put(BssCode.FAVOR_GAME, FavorGameConfig.class);
        r2.put(BssCode.SHARE_CHANNEL_CONFIG, bb.class);
        r2.put(BssCode.GAME_EMOJIS, GameEmojiConfig.class);
        r2.put(BssCode.ONLINE_FRIENDS_NUM, m8.class);
        r2.put(BssCode.SHARE_CONFIG, ShareConfig.class);
        r2.put(BssCode.TEAM_GAME_MULTI_CONFIG, TeamMultiGameConfigData.class);
        r2.put(BssCode.GAME_WEBSOCKET_CONFIG, GameWebSockectConfig.class);
        r2.put(BssCode.TEAM_GAME_MATCH_MSGS, qb.class);
        r2.put(BssCode.HOME_PUSH_VIEW_CONFIG, HomePushViewConfig.class);
        r2.put(BssCode.RECOMMEND_GAMES, RecommendGameConfig.class);
        r2.put(BssCode.REVENUE_DOMAIN_ROUTE, ha.class);
        r2.put(BssCode.VOICE_ROOM_TAGS, sd.class);
        r2.put(BssCode.VOICE_ROOM_PUBLIC_SCREEN_TIPS, l9.class);
        r2.put(BssCode.VOICE_ROOM_CALCULATOR_INSTRUCTION, nd.class);
        r2.put(BssCode.UID_BELONG_SERVICE, nc.class);
        r2.put(BssCode.VOICE_ROOM_SHARE, pd.class);
        r2.put(BssCode.ROOM_LIST_QUICK_JOIN, RoomListQucikJoinConfig.class);
        r2.put(BssCode.CHARM_VALUE_JUMP, i2.class);
        r2.put(BssCode.RAMADAN, t9.class);
        r2.put(BssCode.CONTRIBUTION_CHARSMA_JUMP, s2.class);
        r2.put(BssCode.CRASH_PROTECT, com.yy.appbase.unifyconfig.config.opt.crash.protect.a.class);
        r2.put(BssCode.VOICE_ROOM_FOLLOW, od.class);
        r2.put(BssCode.CUSTOMER_SERVICE_DOMAIN, x2.class);
        r2.put(BssCode.ROOM_ROLE_PERMISSION, RoomRolePermissionConfig.class);
        r2.put(BssCode.GANGUP_INVITE_INFO, GangupInviteConfig.class);
        r2.put(BssCode.ACCOUNT_ASYNC_TIME, com.yy.appbase.unifyconfig.config.f.class);
        r2.put(BssCode.HAGO_ALBUM_BLACK_LIST, com.yy.appbase.unifyconfig.config.album.a.class);
        r2.put(BssCode.FEEDBACK_ENTRY_SWITCH, x3.class);
        r2.put(BssCode.AI_DENOISE, com.yy.appbase.unifyconfig.config.b.class);
        r2.put(BssCode.PK_PUNISH_TEXT, a9.class);
        r2.put(BssCode.CATCH_SWITCH, TryCatchSwitchConfig.class);
        r2.put(BssCode.EMOTICON_CONFIG, q3.class);
        r2.put(BssCode.RISK_TIPS_CONFIG, ja.class);
        r2.put(BssCode.GAME_PUBLIC, GamePublicConfig.class);
        r2.put(BssCode.HOME_PLAN, r5.class);
        r2.put(BssCode.BIRTHDAY_REG, v0.class);
        r2.put(BssCode.GAME_SHORT_CUT, GameShortCutConfig.class);
        r2.put(BssCode.GAME_COMMON_CONFIG, GameCommonConfig.class);
        r2.put(BssCode.AD_CONFIG, com.yy.appbase.unifyconfig.config.g.class);
        r2.put(BssCode.V3_LOCAL_AD_CONFIG, zc.class);
        r2.put(BssCode.VOICE_FILTER_CONFIG, VoiceFilterConfig.class);
        r2.put(BssCode.VIETNAM_INVITE_FRIEND, ed.class);
        r2.put(BssCode.GAME_CRASH_BLACK, GameCrashBlackConfig.class);
        r2.put(BssCode.IM_COMMON_PUSH, h6.class);
        r2.put(BssCode.IM_GAME_CONTENT_LIST, i6.class);
        r2.put(BssCode.BEAUTY_FILTER, t0.class);
        r2.put(BssCode.USER_NATION_FLAG, uc.class);
        r2.put(BssCode.ANCHOR_LEVEL, n.class);
        r2.put(BssCode.RANDOM_GAME_CONFIG, com.yy.hiyo.home.base.randomgame.a.class);
        r2.put(BssCode.RECHARGE_RISK_TIPS, RechargeRiskTipsConfig.class);
        r2.put(BssCode.WEB_INTENT_FILTER, p6.class);
        r2.put(BssCode.PRE_RESOLVE_HOSTS, e9.class);
        r2.put(BssCode.IM_RECOM_CHANNEL_CONFIG, l6.class);
        r2.put(BssCode.HOME_SCROLL_TOP, s5.class);
        r2.put(BssCode.RANDOM_AVATAR_LIST, w9.class);
        r2.put(BssCode.IM_INVITE_CONFIG, a6.class);
        r2.put(BssCode.CHANNEL_FOLLOW_GUIDE_CONFIG, e1.class);
        r2.put(BssCode.ASSIST_GAME_JOIN_INVITE_CONFIG, b0.class);
        r2.put(BssCode.ASSIST_GAME_FOLLOW_MSG_CONFIG, z.class);
        r2.put(BssCode.ASSIST_GAME_BTN_CONFIG, y.class);
        r2.put(BssCode.ASSIST_GAME_AUTO_DOWNLOAD_CONFIG, w.class);
        r2.put(BssCode.END_PAGE_CONFIG, r3.class);
        r2.put(BssCode.CROSS_REGION_CONFIG, v2.class);
        r2.put(BssCode.GLOBAL_NATION_CONFIG, a5.class);
        r2.put(BssCode.BBS_CONFIG, w0.class);
        r2.put(BssCode.NO_POST_BTN_CONFIG, i8.class);
        r2.put(BssCode.AT_FANS_COUNT, d0.class);
        r2.put(BssCode.RADIO_LIVE_CONFIG, q9.class);
        r2.put(BssCode.TEXTURE_CONFIG, TextureConfig.class);
        r2.put(BssCode.IM_CHAT_SESSION_RECOMMEND_CONFIG, g6.class);
        r2.put(BssCode.PAGE_CHANGE_REPORT, r8.class);
        r2.put(BssCode.BEAUTY_INTENSITY_CONFIG, u0.class);
        r2.put(BssCode.AR_BEAUTY_FILTER, ARBeautyFilterConfig.class);
        r2.put(BssCode.CHANNEL_LIST_TOP_TAB_CONFIG, k1.class);
        r2.put(BssCode.IM_MORE_OPTION, k6.class);
        r2.put(BssCode.HYPER_LINK_INTERCEPT_CONFIG, w5.class);
        r2.put(BssCode.NOSOCIAL_GUIDE_CONFIG, k8.class);
        r2.put(BssCode.CHANNEL_DELETE_SHOW, d1.class);
        r2.put(BssCode.GROUP_OPT_COMPAT_GUIDE, e5.class);
        r2.put(BssCode.GROUP_CHAT_CLASSIFICATION, c5.class);
        r2.put(BssCode.GAME_GROUP_THEME_MAP, j4.class);
        r2.put(BssCode.MULTI_VIDEO_DIALOG_CONTROL, y7.class);
        r2.put(BssCode.BBS_POST_CONFIG, o0.class);
        r2.put(BssCode.PROFILE_LABEL, h9.class);
        r2.put(BssCode.RADIO_ENABLE_CONFIG, o9.class);
        r2.put(BssCode.CRAWLER_GROUP_THEME_DEFAULT, t2.class);
        r2.put(BssCode.IM_REVOKE_CONFIG, d6.class);
        r2.put(BssCode.TRANSLUCENT_BAR_BLACK, TranslucentBarBlackConfig.class);
        r2.put(BssCode.DEFAULT_AVATAR_LIST, b3.class);
        r2.put(BssCode.VIDEO_COVER_SUPPORT_BLACK, com.yy.hiyo.channel.base.config.b.class);
        r2.put(BssCode.NOTCH_BLACK, NotchBlackConfig.class);
        r2.put(BssCode.MULTIVIDEO_CHANNEL_LIGHT, v7.class);
        r2.put(BssCode.MULTIVIDEO_ENABLE_BUFFER_DEVICES_CONFIG, s7.class);
        r2.put(BssCode.CHANNEL_OF_CRASH_DEVICES_CONFIG, com.yy.appbase.unifyconfig.config.p1.class);
        r2.put(BssCode.CHANNEL_RADIO_CATON_CODE_RATE_CONFIG, t1.class);
        r2.put(BssCode.CHANNEL_NO_CUSTOM_CAMERA_CPU_CONFIG, n1.class);
        r2.put(BssCode.THREAD_PROXY_CONFIG, ThreadProxyConfig.class);
        r2.put(BssCode.ROOM_GAME_MATCH_FLOAT_BUTTON_ENABLE_LINE, la.class);
        r2.put(BssCode.PROFILE_CARD_GIFT_ENTRY_SWITCH, f9.class);
        r2.put(BssCode.KTV_WORKS_SAVE_ENTRANCE, w6.class);
        r2.put(BssCode.FAMILY_CHAT_BG_CONFIG, v3.class);
        r2.put(BssCode.YOUTUBE_SHARE, yd.class);
        r2.put(BssCode.BBS_SHARE_CONFIG, q0.class);
        r2.put(BssCode.PROFILE_PERSON_SIGN_LINES, i9.class);
        r2.put(BssCode.GROUP_VIDEO_MSG, g5.class);
        r2.put(BssCode.GROUP_TOOLS_PLUG_IN, f5.class);
        r2.put(BssCode.RECHARGE_TIPS_SWITCH, y9.class);
        r2.put(BssCode.CHANNEL_COMMON, l.class);
        r2.put(BssCode.CHANNEL_TITLE_BG, e2.class);
        r2.put(BssCode.VOICE_ROOM_BILLBOARD_TIP, md.class);
        r2.put(BssCode.VOICE_ROOM_SHARE_STRATEGY_TIP, rd.class);
        r2.put(BssCode.CHANNEL_ZOMBIE_ACCOUNT, h2.class);
        r2.put(BssCode.SOCIAL_MATCH, kb.class);
        r2.put(BssCode.PEOPLE_ENTER_ROOM_TIP, v8.class);
        r2.put(BssCode.CHANNEL_NEARBY_PEOPLE_MSG, m1.class);
        r2.put(BssCode.RPC_RELATED_CONFIG, qa.class);
        r2.put(BssCode.MULTI_VIDEO_GUIDE, u7.class);
        r2.put(BssCode.REMINDER_GUIDE, aa.class);
        r2.put(BssCode.VIDEO_PK_CONFIG, dd.class);
        r2.put(BssCode.GAME_LOADING_TIPS, GameLoadingTipsConfig.class);
        r2.put(BssCode.CHANNEL_ALPHA_VIDEO_CONFIG, b1.class);
        r2.put(BssCode.FLAG_SWITCH_CONFIG, y3.class);
        r2.put(BssCode.AGE_RESTRAIN_CONFIG, AgeRestrainConfig.class);
        r2.put(BssCode.AUTO_INVITE_TRIGGER_TIME, g0.class);
        r2.put(BssCode.MINE_PAGE_FAMILY_ENTRY, p7.class);
        r2.put(BssCode.SHARE_GUIDE_TIME, cb.class);
        r2.put(BssCode.VOICE_ROOM_PK_CONFIG, f2.class);
        r2.put(BssCode.LOG_OPTIMIZATION_CONFIG, e7.class);
        r2.put(BssCode.USER_REMAIN_ACTIVE_NOTIFY, a4.class);
        r2.put(BssCode.PUBLICSCREEN_TRANSLATE_GUIDE_CONFIG, mc.class);
        r2.put(BssCode.RADIO_GUIDE_BLACK_DEVICES_CONFIG, p9.class);
        r2.put(BssCode.POST_TAG_WARING, c9.class);
        r2.put(BssCode.GUEST_LOGIN_CONFIG, i5.class);
        r2.put(BssCode.RADIO_SHOW_END_PAGE_CONFIG, s9.class);
        r2.put(BssCode.POST_VIDEO_DETAIL_CONFIG, b9.class);
        r2.put(BssCode.AMONG_US_CONFIG, com.yy.appbase.unifyconfig.config.m.class);
        r2.put(BssCode.KTV_GIFT_CONFIG, t6.class);
        r2.put(BssCode.KTV_AUDIO_EFFECT_CONFIG, q6.class);
        r2.put(BssCode.KTV_VIDEO_CODERATE_CONFIG, u6.class);
        r2.put(BssCode.NOTIFY_FREQUENCY_CONFIG, com.yy.appbase.unifyconfig.config.opt.net.notify.a.class);
        r2.put(BssCode.SCENE_PERFORMANCE_OPT_CONFIG, sa.class);
        r2.put(BssCode.ROOM_THEME_CONFIG, na.class);
        r2.put(BssCode.PK_POINT_LUCK_BAG, z8.class);
        r2.put(BssCode.PARTY_GAME_CONFIG, com.yy.appbase.unifyconfig.config.data.e.class);
        r2.put(BssCode.CHANNEL_JUMP_BACK_CONFIG, h1.class);
        r2.put(BssCode.ENTER_ROOM_SOURCE_CONFIG, t3.class);
        r2.put(BssCode.FOLLOW_SOURCE_CONFIG, d4.class);
        r2.put(BssCode.DIRECT_RENDER_TO_SURFACE_BLACK, h3.class);
        r2.put(BssCode.WEBVIEW_LAYER_CONFIG, WebViewLayerConfig.class);
        r2.put(BssCode.BBS_ADD_TAG_PAGE_CONFIG, BbsAggTagPageConfig.class);
        r2.put(BssCode.BOOS_DELAY_PARSE, BossDelayParseConfig.class);
        r2.put(BssCode.TASK_OPT_CONFIG, com.yy.appbase.unifyconfig.config.opt.task.a.class);
        r2.put(BssCode.LOOP_MIC_LABEL, m7.class);
        r2.put(BssCode.LOOP_MIC_FOLLOW_ROOM, l7.class);
        r2.put(BssCode.HOME_TOWN_CONFIG, HomeTownConfig.class);
        r2.put(BssCode.HAGO_CDN_LIST, k5.class);
        r2.put(BssCode.BASE_ROOM_STATUS_CONFIG, l0.class);
        r2.put(BssCode.HOME_CONFIG, q5.class);
        r2.put(BssCode.PRE_CONNECT, u5.class);
        r2.put(BssCode.CHANNEL_TEAM_UP_GAME_AUTHORITY_METHOD, a2.class);
        r2.put(BssCode.CHANNEL_TEAM_UP_GAME_FLOAT_WIN_SWITCH, c2.class);
        r2.put(BssCode.TEAM_UP_DDL_CONFIG, y1.class);
        r2.put(BssCode.TEAM_UP_SHARE_CONFIG, eb.class);
        r2.put(BssCode.TEAM_UP_MATCH_CONFIG, ac.class);
        r2.put(BssCode.TEAM_UP_LIST_MATCH_WIN_CONFIG, cc.class);
        r2.put(BssCode.TEAM_UP_GAME_ROOM_ELEMENT_CONFIG, yb.class);
        r2.put(BssCode.TEAM_UP_GAME_SHOW_FOLLOW_TIME_CONFIG, vb.class);
        r2.put(BssCode.VOICE_ROOM_BG_CROP_CONFIG, kd.class);
        r2.put(BssCode.SECRET_CALL_ENTRANCE_CONFIG, va.class);
        r2.put(BssCode.CHANNEL_RTC_TRANS_CONFIG, v1.class);
        r2.put(BssCode.INNER_PK_CONFIG, m0.class);
        r2.put(BssCode.GROUP_INVITE_ENTRANCE_CONFIG, d5.class);
        r2.put(BssCode.GAME_TOP_VIDEO_CONFIG, v4.class);
        r2.put(BssCode.TODAY_LIST_DATA_CONFIG, lc.class);
        r2.put(BssCode.BASIC_GROUP_ENTER_CONFIG, n0.class);
        r2.put(BssCode.CHANNEL_TOOLS_CONFIG, com.yy.appbase.unifyconfig.config.f2.class);
        r2.put(BssCode.TEAM_MATCH_ROOM_GAME_GROUP_THEME, TeamMatchGameGroupThemeConfig.class);
        r2.put(BssCode.SWORD_CONFIG, ob.class);
        r2.put(BssCode.NOTIFY_POST_CONFIG, l8.class);
        r2.put(BssCode.PROFILE_INFO_PAGE_CONFIG, g9.class);
        r2.put(BssCode.CHANNEL_TAB_CONFIG, ChannelTabConfig.class);
        r2.put(BssCode.AV_SYNC_CONFIG, com.yy.appbase.unifyconfig.config.c.class);
        r2.put(BssCode.IM_SOCIAL_ROOM_RECOMMEND_GANG_UP_ICON, e6.class);
        r2.put(BssCode.PUBLIC_SCREEN_SCROLL_TEST, k9.class);
        r2.put(BssCode.IM_DRAG_GUIDE_CONFIG, b6.class);
        r2.put(BssCode.CHANNEL_PUSH_CONFIG, ChannelPushConfig.class);
        r2.put(BssCode.CHAT_SWIPE_CONFIG, k2.class);
        r2.put(BssCode.CHANNEL_CATEGORY_SETTING_GUIDE, c1.class);
        r2.put(BssCode.TEAM_UP_TOOLS_CONFIG, ic.class);
        r2.put(BssCode.SHARE_ROOM_TO_POST, db.class);
        r2.put(BssCode.SHOW_DISCOVER_NEARBY_CONFIG, gb.class);
        r2.put(BssCode.USER_GUIDE_CONFIG, tc.class);
        r2.put(BssCode.DEFAULT_GENDER_DRESS, c3.class);
        r2.put(BssCode.SHOW_SQUARE_NEARBY_CONFIG, jb.class);
        r2.put(BssCode.SEX_MODIFY_WHITELIST_CONFIG, ab.class);
        r2.put(BssCode.SEARCH_TAB_ORDER, ua.class);
        r2.put(BssCode.SHOW_IP_LOCATION_DIALOG_CONFIG, hb.class);
        r2.put(BssCode.SHOW_IP_LOCATION_DIALOG_SETTING_CONFIG, ib.class);
        r2.put(BssCode.GENDER_MODIFY_COUNT_CONFIG, w4.class);
        r2.put(BssCode.WANGGUOJIZHAN_DEFAULT_GIFT, vd.class);
        r2.put(BssCode.CLOUD_GAME_DEFAULT_GIFT_CONFIG, o2.class);
        r2.put(BssCode.CLOUD_GAME_INTRO_CONFIG, p2.class);
        r2.put(BssCode.GAME_AD_CONFIG, e4.class);
        r2.put(BssCode.CHANNEL_SHARE_CONFIG, ChannelShareConfig.class);
        r2.put(BssCode.BACKFLOW_ENTRANCE_CONFIG, h0.class);
        r2.put(BssCode.GAME_RANK_CONFIG, t4.class);
        r2.put(BssCode.SHOW_IM_CHANNEL_DOUBLE_CLICK_GUIDE_AFTER_ENTER_TIMES, z5.class);
        r2.put(BssCode.WELFARE_CENTER_CONFIG, wd.class);
        r2.put(BssCode.GIFT_SVGA_INTERVAL_CONFIG, com.yy.hiyo.channel.base.bean.f0.class);
        r2.put(BssCode.GAME_AVATAR_SWITCH_CONFIG, c0.class);
        r2.put(BssCode.SECRET_CALL_NET_QUALITY_CONFIG, xa.class);
        r2.put(BssCode.GAME_LIST_COLLECT_GUIDE, k4.class);
        r2.put(BssCode.TEAM_UP_GAME_CARD_SHOW_INFO_CONFIG, tb.class);
        r2.put(BssCode.TEAM_UP_GAME_PKG_CONFIG, wb.class);
        r2.put(BssCode.TEAM_UP_RANDOM_TITLE_CONFIG, gc.class);
        r2.put(BssCode.TEAM_UP_COMMON_CONFIG, sb.class);
        r2.put(BssCode.WAIT_MIC_COMMON_CONFIG, td.class);
        r2.put(BssCode.APP_LIST_READ_REMIND_CONFIG, p.class);
        r2.put(BssCode.COUNT_OF_ARCHIVING_STRANGER_SESSION, v.class);
        r2.put(BssCode.IM_BOTTOM_RECOMMEND_CONFIG, f6.class);
        r2.put(BssCode.IM_COMMON_CONFIG, k0.class);
        r2.put(BssCode.TEAMUP_PERF_CONFIG, ec.class);
        r2.put(BssCode.PUBLIC_SCREEN_REPLY_CONFIG, j9.class);
        r2.put(BssCode.CHANNEL_LEVEL_CONFIG, i1.class);
        r2.put(BssCode.GUIDING_USER_TO_OTHER_TEAM_ROOM_CONFIG, j5.class);
        r2.put(BssCode.ENTER_ROOM_TIPS, com.yy.appbase.unifyconfig.d.class);
        r2.put(BssCode.TEAM_UP_LIST_RELEVANCE_CONFIG, zb.class);
        r2.put(BssCode.LAUNCH_POSITION_TAB_CONFIG, LaunchPositionTabConfig.class);
        r2.put(BssCode.MEDIA_ROOM_CONFIG, MediaRoomConfig.class);
        r2.put(BssCode.CREATE_CHANNEL_CONFIG, u2.class);
        r2.put(BssCode.CHANNEL_PARTY_3D_PLUGIN_SWITCH_CONFIG, r1.class);
        r2.put(BssCode.CALCULATOR_ITEM_SWITCH, z0.class);
        r2.put(BssCode.CHANNEL_NOTIFY_INTERCEPTOR, ChannelNotifyInterceptorConfig.class);
        r2.put(BssCode.RES_PRE_DOWNLOAD_PAUSE, ga.class);
        r2.put(BssCode.VOICE_ROOM_BEAUTIFUL_VOICE, s0.class);
        r2.put(BssCode.EXTERNAL_PACKAGE, ExternalPackConfig.class);
        r2.put(BssCode.RES_PERSIST_CONFIG, da.class);
        r2.put(BssCode.DRESS_RES_CONFIG, p3.class);
        r2.put(BssCode.GAME_GROUP_HANDLER_CONFIG, h4.class);
        r2.put(BssCode.PARTY_3D_CONFIG, s8.class);
        r2.put(BssCode.CHANNEL_DELAY_NOTIFY_INTERCEPTOR, ChannelDelayNotifyInterceptorConfig.class);
        r2.put(BssCode.SOLO_SHOW_CONFIG, lb.class);
        r2.put(BssCode.HIGH_POTENTIAL_CONFIG, l5.class);
        r2.put(BssCode.ACCOUNT_SECURITY, com.yy.hiyo.login.security.setting.a.class);
        r2.put(BssCode.DIY_GIFT_CONTENT, l3.class);
        r2.put(BssCode.LOGIN_COMMON, k7.class);
        r2.put(BssCode.VIRTUAL_ACTION_CONFIG, fd.class);
        r2.put(BssCode.GAME_PROCESS_CONFIG, q4.class);
        r2.put(BssCode.UPDATE_GAME_BRIEF_CONFIG, pc.class);
        r2.put(BssCode.GAME_PROCESS_CRASH_PROTECT, r4.class);
        r2.put(BssCode.GAMERESULT_AD, u4.class);
        r2.put(BssCode.GAME_MATCH_AD, o4.class);
        r2.put(BssCode.GAME_EXIT_DIALOG_AD, f4.class);
        r2.put(BssCode.LOADING_GAME_RETRY_CONFIG, c7.class);
        r2.put(BssCode.POTENTIAL_TAB_TIP, d9.class);
        r2.put(BssCode.APP_OPEN_AD, q.class);
        r2.put(BssCode.VENUS_SDK_USED_CONFIG, ad.class);
        r2.put(BssCode.AGREEMENT_DIALOG_CONFIG, com.yy.appbase.unifyconfig.config.k.class);
        r2.put(BssCode.VIRTUAL_GAME_MUSIC_RES, id.class);
        r2.put(BssCode.WEBVIEWX_SDK, WebViewXSdkConfig.class);
        r2.put(BssCode.DEVICE_BLACK_LIST_CONFIG, f3.class);
        r2.put(BssCode.IM_SHARE_SMALL_CARD_CONFIG, m6.class);
        r2.put(BssCode.IM_NOT_FRIEND_SEND_IMAGE, j6.class);
        r2.put(BssCode.FAMILY_FLOAT_GUIDE, w3.class);
        r2.put(BssCode.CIM_AI_SEND_LIMIT, n2.class);
        r2.put(BssCode.LOGIN_BG, i7.class);
        r2.put(BssCode.FOLLOW_RECOMMEND_CONFIG, b4.class);
        r2.put(BssCode.PK_RECOMMEND_CONFIG, p8.class);
        r2.put(BssCode.GAME_EXIT_RECOMMEND_CONFIG, g4.class);
        r2.put(BssCode.HOME_USER_EXPECTATION_CONFIG, rc.class);
        r2.put(BssCode.HOME_CHANNEL_COVER_CONFIG, o5.class);
        r2.put(BssCode.DISCOVER_MATCH_CONFIG, j3.class);
        r2.put(BssCode.GAME_LOADING_NATIVE_AD, n4.class);
        r2.put(BssCode.GENDER_MODIFY_INTERVAL_CONFIG, x4.class);
        r2.put(BssCode.THUNDER_COMMON_CONFIG, jc.class);
        r2.put(BssCode.THREAD_POOL_CONFIG, com.yy.appbase.unifyconfig.config.opt.thread.b.class);
        r2.put(BssCode.RISK_SDK, RiskSdkConfig.class);
        r2.put(BssCode.CRASH_SDK, CrashSdkConfig.class);
        r2.put(BssCode.MATCH_MASK_IM_INPUT_CONFIG, n7.class);
        r2.put(BssCode.REVENUE_SDK, RevenueSdkConfig.class);
        r2.put(BssCode.REPORT_COMMON_CONFIG, ca.class);
        r2.put(BssCode.NEW_COMER_MSG_CONFIG, e8.class);
        r2.put(BssCode.PK_GAME_TOOLS, o8.class);
        r2.put(BssCode.COCOS_SDK, CoCosSdkConfig.class);
        r2.put(BssCode.CIM_SDK, CIMSdkConfig.class);
        r2.put(BssCode.HIIDO_SDK, HiidoSdkConfig.class);
        r2.put(BssCode.DEL_ACCOUNT_CONFIG, DeleteAccountConfig.class);
        r2.put(BssCode.FEEDBACK_CONFIG, FeedbackConfig.class);
        r2.put(BssCode.AAB_DFM_CONFIG, AabDfmConfig.class);
        r2.put(BssCode.NEW_SVGA_CONFIG, h8.class);
        r2.put(BssCode.HAGO_SWIPE_CHANNEL_AD_CONFIG, ChannelSwipeAdConfig.class);
        r2.put(BssCode.BOTTOM_TAB_CLICK_AD, com.yy.appbase.unifyconfig.config.bottomad.a.class);
        r2.put(BssCode.GIFT_Ad_CONFIG, y4.class);
        r2.put(BssCode.CHANNEL_HEART_BEAT, f1.class);
        r2.put(BssCode.BOTTOM_TAB_AD, com.yy.appbase.unifyconfig.config.bottomad.a.class);
        m.l("UnifyConfigController", "bss set init cost %d ms, size: %d", new Object[]{Long.valueOf(System.currentTimeMillis() - r3), Integer.valueOf(r2.size())});
        return;
    L5:
        r6 = BssCode.PARTY_APP_BACKUP_HOST;
        goto L6
    }

    public b(com.yy.framework.core.m r3) {
        super(r3);
        this.a = new ConcurrentHashMap();
        this.b = new ConcurrentHashMap();
        this.c = new AtomicBoolean(false);
        this.d = new AtomicBoolean(false);
        this.f = new AtomicBoolean(true);
        this.g = 0;
        this.h = null;
        this.i = new ConcurrentHashMap();
        this.j = u.k();
        this.k = new CountDownLatch(1);
        init();
    }

    static /* synthetic */ AtomicBoolean AO(b r0) {
        return r0.f;
    }

    static /* synthetic */ int BO(b r0) {
        return r0.g;
    }

    static /* synthetic */ int CO(b r0, int r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ int DO(b r2) {
        int r0 = r2.g;
        r2.g = r0 + 1;
        return r0;
    }

    static /* synthetic */ void EO(b r0, String r1, List r2) {
        r0.VO(r1, r2);
    }

    static /* synthetic */ Map FO() {
        return m;
    }

    static /* synthetic */ String GO(b r0) {
        return r0.WO();
    }

    static /* synthetic */ String HO(b r0, String r1, String r2, Collection r3, Map r4) throws Exception {
        return r0.SO(r1, r2, r3, r4);
    }

    static /* synthetic */ void IO(b r0, String r1) {
        r0.ZO(r1);
    }

    private void JO(@Nullable List<BssCode> r4, boolean r5) {
        if (com.yy.base.utils.network.g.N(this.mContext) == true) goto L8;
        m.d("UnifyConfigController", "checkCanRequestConfig fail, network is not available", new Object[0]);
        if (r5 == false) goto L10;
        this.f.set(false);
        return;
    L10:
        return;
    L8:
        u.q(new c(this, r4, r5));
    }

    private void KO(Map<String, Boolean> r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        BssCode r0 = BssCode.BOOS_DELAY_PARSE;
        String r1 = r0.code();
        Boolean r2 = r7.get(r1);
        if (r2 != null) goto L7;
    L8:
        String r3 = com.yy.hiyo.module.unifyconfig.d.d(r1);
        if (r0.hadDefault() == false) goto L11;
    L14:
        NO(r0, r3);
    L15:
        Iterator<BssCode> r4 = m.keySet().iterator();
    L17:
        if (r4.hasNext() == false) goto L31;
        BssCode r5 = r4.next();
        if (r5 == r0) goto L17;
        Boolean r6 = r7.get(r5.code());
        if (r6 == null) goto L24;
        if (r6.booleanValue() == true) goto L17;
    L24:
        String r8 = com.yy.hiyo.module.unifyconfig.d.d(r5.code());
        if (r5.hadDefault() == true) goto L30;
        if (p1.G(r8) == true) goto L30;
        aP(null, r5);
    L30:
        OO(r5, r8, true);
        goto L17
    L31:
        return;
    L11:
        if (p1.G(r3) == true) goto L14;
        aP(null, r0);
        goto L15
    L7:
        if (r2.booleanValue() == true) goto L15;
        goto L8
    }

    private void LO() {
        if (this.k.getCount() > 0) goto L6;
        m.w("UnifyConfigController", "has read local config", new Object[0]);
        return;
    L6:
        u.q(new com.yy.hiyo.module.unifyconfig.a(this));
    }

    private String MO() {
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Product) goto L7;
        StringBuilder r0 = new StringBuilder();
        r0.append(com.yy.base.utils.filestorage.b.l().h());
        String r1 = "/config/unifyconfig";
    L5:
        r0.append(r1);
        return r0.toString();
    L7:
        r0 = new StringBuilder();
        r0.append(com.yy.base.utils.filestorage.b.l().h());
        r1 = "/config/unifyconfig_dev";
        goto L5
    }

    private void NO(@NonNull BssCode r2, @Nullable String r3) {
        OO(r2, r3, false);
    }

    private void OO(@NonNull BssCode r8, @Nullable String r9, boolean r10) {
        Class<? extends com.yy.appbase.unifyconfig.config.a> r0 = m.get(r8);
        if (r0 == null) goto L15;
        com.yy.appbase.unifyconfig.config.a r1 = r0.newInstance();     // Catch: Exception -> L17
        if (p1.E(r9) == true) goto L7;
        g r2 = new g(this, r1, r9, r8);     // Catch: Exception -> L17
        if (r10 == false) goto L14;
        long r3 = BossDelayParseConfig.b.a(r8);     // Catch: Exception -> L17
        if (r3 <= 0) goto L14;
        this.j.execute(r2, r3);     // Catch: Exception -> L17
    L23:
        return;
    L14:
        r2.run();     // Catch: Exception -> L17
        goto L23
    L7:
        if (r1.parseDefault() == false) goto L23;
        aP(r1, r8);     // Catch: Exception -> L17
        goto L23
    L15:
        aP(null, r8);     // Catch: Exception -> L17
    L17:
        e = move-exception;
        m.d("UnifyConfigController", "parseConfig %s", new Object[]{r9, e});
        aP(null, r8);
        if (com.yy.base.utils.g.e() == true) goto L22;
        return;
    L22:
        throw new RuntimeException(e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List, java.util.List<com.yy.appbase.unifyconfig.BssCode>] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.Collection, java.util.Set] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.Collection] */
    private void PO(List<BssCode> r8, Map<String, String> r9, List<String> r10) {
        TO();
        this.k.await();     // Catch: Exception -> L5
    L7:
        String r0 = SystemUtils.g();
        if (p1.n(r0, this.h) == true) goto L17;
        m.l("UnifyConfigController", "requestRegion not equal, current: %s, last: %s", new Object[]{r0, this.h});
        monitor-enter(this);
        this.h = r0;     // Catch: Throwable -> L14
        com.yy.base.utils.d1.y("bss_code_request_region", r0);     // Catch: Throwable -> L14
        monitor-exit(this);     // Catch: Throwable -> L14
        this.i.clear();
    L14:
        th = move-exception;
        throw th;
    L17:
        if (r8 != 0) goto L19;
    L25:
        r8 = m.keySet();
        HashMap r1 = new HashMap(r8.size());
        r10.add("all");
    L26:
        Iterator r11 = r8.iterator();
    L28:
        if (r11.hasNext() == false) goto L33;
        BssCode r12 = (BssCode) r11.next();
        Integer r2 = this.i.get(r12.code());
        String r13 = r12.code();
        if (r2 != null) goto L32;
        r2 = -1;
    L32:
        r1.put(r13, r2);
        goto L28
    L33:
        r9.put("keys", com.yy.base.utils.json.a.o(r1));
        m.l("UnifyConfigController", "getBssRequestParam end size: %d", new Object[]{Integer.valueOf(r.u(r1))});
        return;
    L19:
        if (r8.size() == 0) goto L25;
        r1 = new HashMap(r8.size());
        Iterator r3 = r8.iterator();
    L23:
        if (r3.hasNext() == false) goto L26;
        r10.add(((BssCode) r3.next()).code());
    L5:
        e = move-exception;
        m.e("UnifyConfigController", e);
        goto L7
    }

    private String QO() {
        return UriProvider.v();
    }

    private Map<String, String> RO() {
        HashMap r0 = new HashMap(1);
        r0.put("app", "olaparty");
        r0.put("X-Country", SystemUtils.e());
        if (com.yy.base.env.l.J() == false) goto L5;
        r0.put("X-Last-Config-App-Ver", com.yy.base.env.l.t());
    L5:
        return r0;
    }

    private String SO(@Nullable String r11, @Nullable String r12, @NonNull Collection<BssCode> r13, @Nullable Map<String, Boolean> r14) throws Exception {
        if (p1.E(r12) == false) goto L5;
        return null;
    L5:
        JSONObject r15 = com.yy.base.utils.json.a.f(r12).optJSONObject(RemoteMessageConst.DATA);
        if (r15 != null) goto L9;
        return null;
    L9:
        if (p1.E(r11) == false) goto L11;
        r11 = "{}";
    L11:
        JSONObject r16 = com.yy.base.utils.json.a.f(r11);
        JSONObject r1 = r16.optJSONObject(RemoteMessageConst.DATA);
        if (r1 != null) goto L14;
        r1 = com.yy.base.utils.json.a.e();
        r16.put(RemoteMessageConst.DATA, r1);
    L14:
        BssCode r0 = BssCode.BOOS_DELAY_PARSE;
        String r2 = r0.code();
        JSONObject r3 = r15.optJSONObject(r2);
        if (r3 == null) goto L19;
        NO(r0, r3.optString("value", ""));
        if (r14 == null) goto L19;
        r14.put(r2, Boolean.TRUE);
    L19:
        Iterator<BssCode> r17 = r13.iterator();
    L21:
        if (r17.hasNext() == false) goto L29;
        BssCode r4 = r17.next();
        String r5 = r4.code();
        JSONObject r6 = r15.optJSONObject(r5);
        if (r6 == null) goto L21;
        String r7 = r6.optString("value", "");
        this.i.put(r5, Integer.valueOf(r6.optInt("version", -1)));
        r1.put(r5, r6);
        if (p1.k(r5, r2) == true) goto L27;
        OO(r4, r7, true);
    L27:
        if (r14 == null) goto L21;
        r14.put(r5, Boolean.TRUE);
        goto L21
    L29:
        m.l("UnifyConfigController", "handleParse end, configs size: " + this.a.size(), new Object[0]);
        return r16.toString();
    }

    private synchronized void TO() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.h != null) goto L6;
        this.h = com.yy.base.utils.d1.p("bss_code_request_region", "");     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    private /* synthetic */ void UO() {
        Set<BssCode> r0 = m.keySet();
        HashMap r1 = new HashMap(r0.size());
        SO(null, WO(), r0, r1);     // Catch: Throwable -> L5 Exception -> L7
    L4:
        KO(r1);
        this.k.countDown();
        return;
    L5:
        th = move-exception;
        KO(r1);
        this.k.countDown();
        throw th;
    L7:
        e = move-exception;
        m.c("UnifyConfigController", "checkReadLocalConfig", e, new Object[0]);     // Catch: Throwable -> L5
        goto L4
    }

    private void VO(@Nullable String r4, @Nullable List<BssCode> r5) {
        if (com.yy.base.g.f == false) goto L5;
        m.l("UnifyConfigController", "parseConfigResponse keys: %s, response: %s", new Object[]{r5, r4});
    L5:
        u.q(new f(this, r5, r4));
    }

    private String WO() {
        m.l("UnifyConfigController", "readLocalConfigString", new Object[0]);
        Object r0 = l;
        monitor-enter(r0);
        String r1 = MO();     // Catch: Throwable -> L11 Exception -> L13
        if (w1.l0(r1) == false) goto L9;
        String r2 = p1.a(w1.q0(r1));     // Catch: Throwable -> L11 Exception -> L13
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r2;
    L9:
        m.d("UnifyConfigController", "readLocalConfigString but path is not exist : %s", new Object[]{r1});     // Catch: Throwable -> L11 Exception -> L13
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return null;
    L13:
        e = move-exception;
        m.c("UnifyConfigController", "readLocalConfigString", e, new Object[0]);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    private void XO() {
        JO(UnifyConfig.INSTANCE.getRequestBssCode(), true);
    }

    private void YO(@Nullable List<BssCode> r16, boolean r17) {
        m.l("UnifyConfigController", "requestConfigDataInner toRequestAll=%b, mRequesting=%s", new Object[]{Boolean.valueOf(r17), Boolean.valueOf(this.d.get())});
        if (this.d.get() == false) goto L6;
        m.l("UnifyConfigController", "requestConfigDataInner ignore, is requesting", new Object[0]);
        return;
    L6:
        String r9 = QO();
        if (p1.E(r9) == false) goto L10;
        m.w("UnifyConfigController", "requestConfigData fail, url is null", new Object[0]);
        return;
    L10:
        if (r17 == false) goto L12;
        this.c.set(true);
        this.d.set(true);
    L12:
        ArrayList r5 = new ArrayList(1);
        HashMap r10 = new HashMap(1);
        PO(r16, r10, r5);
        m.l("UnifyConfigController", "requestConfigData url: %s, param: %s", new Object[]{r9, r10});
        HttpUtil.httpReq(r9, r10, 2, new d(this, "requestConfig", r17, r5, SystemClock.uptimeMillis(), r16), RO(), new e(this));
    }

    private void ZO(String r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        m.l("UnifyConfigController", "saveLocalConfigString", new Object[0]);
        u.A().execute(new a(this, r4));
    }

    private void aP(@Nullable com.yy.appbase.unifyconfig.config.a r3, @NonNull BssCode r4) {
        ConcurrentHashMap<String, com.yy.appbase.unifyconfig.config.a> r0 = this.a;
        String r1 = r4.code();
        if (r3 != null) goto L5;
        r0.remove(r1);
    L6:
        List<com.yy.appbase.unifyconfig.e<? extends com.yy.appbase.unifyconfig.config.a>> r5 = this.b.get(r4.code());
        if (r5 == null) goto L10;
        u.W(new j(this, r5, r3));
        return;
    L10:
        return;
    L5:
        r0.put(r1, r3);
        goto L6
    }

    private void init() {
        UnifyConfig r0 = UnifyConfig.INSTANCE;
        r0.initController(this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.r, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.p, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.j, this);
        StatReporter.l(this);
        LO();
        if (com.yy.appbase.account.b.n() > 0) goto L5;
    L6:
        List<BssCode> r1 = r0.getRequestBssCode();
        JO(r1, r.f(r1));
        return;
    L5:
        if (com.yy.base.env.l.Z == true) goto L6;
    }

    public static /* synthetic */ void tO(b r0) {
        r0.UO();
    }

    static /* synthetic */ void uO(b r0) {
        r0.XO();
    }

    static /* synthetic */ void vO(b r0, List r1, boolean r2) {
        r0.YO(r1, r2);
    }

    static /* synthetic */ void wO(b r0, com.yy.appbase.unifyconfig.config.a r1, BssCode r2) {
        r0.aP(r1, r2);
    }

    static /* synthetic */ String xO(b r0) {
        return r0.MO();
    }

    static /* synthetic */ Object yO() {
        return l;
    }

    static /* synthetic */ AtomicBoolean zO(b r0) {
        return r0.d;
    }

    @Override // com.yy.appbase.unifyconfig.f
    public Collection<BssCode> Hd() {
        return Collections.unmodifiableSet(m.keySet());
    }

    @Override // com.yy.appbase.unifyconfig.f
    public <D extends com.yy.appbase.unifyconfig.config.a> boolean Xg(BssCode r5, com.yy.appbase.unifyconfig.e<D> r6) {
        if (r5 == null) goto L16;
        if (r6 == null) goto L16;
        List<com.yy.appbase.unifyconfig.e<? extends com.yy.appbase.unifyconfig.config.a>> r1 = this.b.get(r5.code());
        if (r1 != null) goto L10;
        r1 = new CopyOnWriteArrayList();
        this.b.put(r5.code(), r1);
    L10:
        if (r1.contains(r6) == true) goto L12;
        r1.add(r6);
    L12:
        com.yy.appbase.unifyconfig.config.a r7 = ds(r5);
        if (r7 == null) goto L15;
        u.W(new i(this, r6, r7));
    L15:
        return true;
    L16:
        m.w("UnifyConfigController", "registerListener bssCode(%s) == null or listener(%s) == null", new Object[]{r5, r6});
        return false;
    }

    @Override // com.yy.base.metric.e
    @Nullable
    public com.yy.base.iboss.a a6(@NonNull com.yy.base.iboss.b r2) {
        BssCode r0 = BssCode.find(r2.b());
        if (r0 == null) goto L8;
        com.yy.appbase.unifyconfig.config.a r1 = ds(r0);
        if (r1 != null) goto L7;
        return null;
    L7:
        return r1.answer(r2);
    L8:
        return null;
    }

    @Override // com.yy.appbase.unifyconfig.f
    public com.yy.appbase.unifyconfig.config.a ds(BssCode r3) {
        com.yy.appbase.unifyconfig.config.a r0 = this.a.get(r3.code());
        if (r0 != null) goto L5;
        NO(r3, null);
        r0 = this.a.get(r3.code());
    L5:
        if (r0 == null) goto L7;
        r0.checkReportGet();
    L7:
        return r0;
    }

    @Override // com.yy.appbase.unifyconfig.f
    public void f2() {
        String r0 = SystemUtils.g();
        if (p1.G(this.h) == true) goto L5;
    L18:
        m.l("UnifyConfigController", "login success, request configData mRequesting: %b", new Object[]{Boolean.valueOf(this.d.get())});
        AtomicBoolean r1 = this.d;
        if (r1 != null) goto L21;
    L23:
        XO();
        return;
    L21:
        if (r1.get() == false) goto L23;
        u.r(new h(this), 1500);
        return;
    L5:
        if (p1.n(r0, this.h) == true) goto L18;
        m.l("UnifyConfigController", "requestRegion not equal, current: %s, last: %s", new Object[]{r0, this.h});
        ConcurrentHashMap<String, com.yy.appbase.unifyconfig.config.a> r2 = this.a;
        if (r2 == null) goto L18;
        if (r2.size() <= 0) goto L18;
        List<BssCode> r3 = UnifyConfig.INSTANCE.bssCodesNewCountryStrictMatch();
        if (r3 == null) goto L18;
        if (r3.size() <= 0) goto L18;
        Iterator<BssCode> r4 = r3.iterator();
    L16:
        if (r4.hasNext() == false) goto L18;
        this.a.remove(r4.next().code());
        goto L16
    }

    @Override // com.yy.appbase.unifyconfig.f
    public void g9(@NonNull BssCode r5) {
        m.l("UnifyConfigController", "request config: " + r5.code(), new Object[0]);
        JO(Collections.singletonList(r5), false);
    }

    @Override // com.yy.appbase.unifyconfig.f
    public String iD(BssCode r1) {
        return com.yy.hiyo.module.unifyconfig.d.d(r1.code());
    }

    @Override // com.yy.appbase.unifyconfig.f
    public <D extends com.yy.appbase.unifyconfig.config.a> void kf(BssCode r3, com.yy.appbase.unifyconfig.e<D> r4) {
        if (r3 == null) goto L9;
        if (r4 == null) goto L9;
        List<com.yy.appbase.unifyconfig.e<? extends com.yy.appbase.unifyconfig.config.a>> r5 = this.b.get(r3.code());
        if (r5 == null) goto L11;
        r5.remove(r4);
        return;
    L11:
        return;
    L9:
        m.w("UnifyConfigController", "unregisterListener bssCode(%s) == null or listener(%s) == null", new Object[]{r3, r4});
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r4) {
        int r5 = r4.a;
        if (r5 != com.yy.framework.core.e.r) goto L6;
        m.l("UnifyConfigController", "logout success", new Object[0]);
        return;
    L6:
        if (r5 != com.yy.framework.core.e.p) goto L13;
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L19;
        m.l("UnifyConfigController", "network available change", new Object[0]);
        if (this.f.get() == true) goto L20;
        this.g = 0;
        u.X(new RunnableC2161b(this), 500);
        return;
    L20:
        return;
    L19:
        return;
    L13:
        if (r5 != com.yy.framework.core.e.j) goto L22;
        m.l("UnifyConfigController", "start up finish after 3 seconds", new Object[0]);
        if (this.c.get() == true) goto L23;
        XO();
        return;
    L23:
        return;
    }
}
