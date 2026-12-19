package tv.athena.live.player.vodplayer;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.transvod.player.VodPlayer;
import com.yy.transvod.preference.OnPlayerStatistics;
import com.yy.transvod.preference.Preference;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.annotation.ServiceRegister;
import tv.athena.live.player.IAthLivePlayerEngine;
import tv.athena.live.player.IAthLivePlayerStatisticsService;
import tv.athena.live.player.statistics.StatisticsReport;
import tv.athena.live.utils.i;
import tv.athena.live.utils.n;
import tv.athena.live.utils.v;

/* JADX INFO: loaded from: classes12.dex */
@ServiceRegister(serviceInterface = IAthLivePlayerStatisticsService.class)
@Metadata
public final class b implements IAthLivePlayerStatisticsService {
    public static final a e = null;
    private Handler a;
    private String b;
    private Context c;
    private ConcurrentHashMap<Integer, tv.athena.live.player.bean.b> d;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: tv.athena.live.player.vodplayer.b$b, reason: collision with other inner class name */
    @Metadata
    static final class RunnableC2878b implements Runnable {
        final /* synthetic */ tv.athena.live.player.bean.b a;
        final /* synthetic */ b b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;

        RunnableC2878b(tv.athena.live.player.bean.b r1, b r2, String r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r0 = new tv.athena.live.player.statistics.hiido.fpflow.b.C2874b().b(new tv.athena.live.player.statistics.hiido.b.a().b("lpfautoadaptiveswitch").a()).c(Long.parseLong(tv.athena.live.player.statistics.common.a.d.a()));
            tv.athena.live.player.bean.e r1 = this.a.n();
            int r2 = -1;
            if (r1 == null) goto L5;
            int r3 = r1.i();
        L6:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r4 = r0.t(r3);
            tv.athena.live.player.bean.e r5 = this.a.n();
            String r6 = "-1";
            if (r5 == null) goto L11;
            String r7 = r5.d();
            if (r7 == null) goto L11;
        L12:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r8 = r4.i(r7).w(this.a.q()).v(this.a.p());
            String r9 = b.e(this.b);
            if (r9 != null) goto L16;
            r9 = "-1";
        L16:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r10 = r8.r(r9);
            tv.athena.live.player.bean.e r11 = this.a.n();
            if (r11 == null) goto L21;
            String r12 = r11.e();
            if (r12 == null) goto L21;
        L22:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r13 = r10.k(r12);
            tv.athena.live.player.bean.e r14 = this.a.n();
            if (r14 == null) goto L27;
            String r15 = r14.f();
            if (r15 == null) goto L27;
        L28:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r16 = r13.l(r15);
            tv.athena.live.utils.d.a r17 = tv.athena.live.utils.d.b;
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r18 = r16.j(r17.c(b.d(this.b))).q(r17.a());
            tv.athena.live.player.bean.e r19 = this.a.n();
            if (r19 == null) goto L33;
            String r20 = r19.b();
            if (r20 == null) goto L33;
        L34:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r21 = r18.e(r20);
            tv.athena.live.player.bean.d r22 = this.a.m();
            if (r22 == null) goto L37;
            int r23 = r22.e();
        L38:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r24 = r21.o(r23);
            tv.athena.live.player.bean.d r25 = this.a.m();
            if (r25 == null) goto L41;
            r2 = r25.c();
        L41:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r26 = r24.p(r2);
            tv.athena.live.player.bean.e r27 = this.a.n();
            if (r27 == null) goto L46;
            String r28 = r27.h();
            if (r28 == null) goto L46;
        L47:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r29 = r26.m(r28);
            tv.athena.live.player.bean.e r30 = this.a.n();
            if (r30 == null) goto L52;
            String r31 = r30.c();
            if (r31 == null) goto L52;
        L53:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r32 = r29.f(r31);
            tv.athena.live.player.bean.e r33 = this.a.n();
            if (r33 == null) goto L58;
            String r34 = r33.a();
            if (r34 == null) goto L58;
            r6 = r34;
        L58:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r35 = r32.d(r6);
            String r36 = VodPlayer.getVersion();
            Intrinsics.d(r36, "VodPlayer.getVersion()");
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r37 = r35.x(r36).n(r17.b()).h(2);
            tv.athena.live.basesdk.liveroom.b r38 = tv.athena.live.basesdk.liveroom.b.k();
            Intrinsics.d(r38, "LivePlatformSdk.getInstance()");
            if (r38.v() == false) goto L61;
            String r39 = "custom";
        L62:
            tv.athena.live.player.statistics.hiido.fpflow.b r40 = r37.u(r39).a();
            int r41 = (int) (System.currentTimeMillis() - this.a.g());
            if (r41 >= 0) goto L66;
            r41 = 1;
        L66:
            if (this.a.e() != 0) goto L68;
            this.a.u((int) System.currentTimeMillis());
            int r42 = r41;
        L69:
            StringBuilder r43 = this.a.f();
            Context r44 = null;
            if (r43 == null) goto L72;
            String r45 = r43.toString();
        L73:
            Intrinsics.d(r45, "it.mAnchorUid?.toString()");
            if (TextUtils.isEmpty(r45) == false) goto L76;
        L78:
            tv.athena.live.player.statistics.hiido.fpflow.a.C2873a r46 = new tv.athena.live.player.statistics.hiido.fpflow.a.C2873a();
            IAthLivePlayerEngine r47 = (IAthLivePlayerEngine) tv.athena.core.axis.a.a.a(IAthLivePlayerEngine.class);
            if (r47 == null) goto L81;
            r44 = r47.getApplicationContext();
        L81:
            tv.athena.live.player.statistics.hiido.fpflow.a r48 = r46.e(i.d(r44)).g(r42).f(r41).c(r45).b(r40).a();
            String r49 = b.g(this.b, this.c, this.d, false);
            tv.athena.live.utils.a.a("VodAthLivePlayerStatisticsServiceImpl", "doAdaptiveBitRateReport urlEncoderPlayerStatis = " + r49);
            String r50 = r48.a() + r49;
            tv.athena.live.utils.a.a("VodAthLivePlayerStatisticsServiceImpl", "doAdaptiveBitRateReport result = " + r50);
            StatisticsReport.e.a().e(r50);
            return;
        L76:
            if (h.P(r45, ",", false, 2, null) == false) goto L78;
            r45 = h.L(r45, ",", "", false, 4, null);
            goto L78
        L72:
            r45 = null;
            goto L73
        L68:
            int r51 = (int) System.currentTimeMillis();
            r42 = r51 - this.a.e();
            this.a.u(r51);
            goto L69
        L61:
            r39 = "yyservice";
        L52:
            r31 = "-1";
        L46:
            r28 = "-1";
            goto L47
        L37:
            r23 = -1;
        L33:
            r20 = "-1";
        L27:
            r15 = "-1";
        L21:
            r12 = "-1";
        L11:
            r7 = "-1";
            goto L12
        L5:
            r3 = -1;
            goto L6
        }
    }

    @Metadata
    static final class c implements Runnable {
        final /* synthetic */ tv.athena.live.player.bean.b a;
        final /* synthetic */ b b;

        c(tv.athena.live.player.bean.b r1, b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            tv.athena.live.player.statistics.hiido.b r0 = new tv.athena.live.player.statistics.hiido.b.a().b("lpfplayerbusinessflow").a();
            String r2 = "-1";
            if (TextUtils.isEmpty(this.a.d()) == false) goto L5;
            String r1 = "-1";
        L6:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r3 = new tv.athena.live.player.statistics.hiido.fpflow.b.C2874b().b(r0).c(Long.parseLong(tv.athena.live.player.statistics.common.a.d.a()));
            tv.athena.live.player.bean.e r4 = this.a.n();
            if (r4 == null) goto L9;
            int r5 = r4.i();
        L10:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r6 = r3.t(r5);
            tv.athena.live.player.bean.e r7 = this.a.n();
            if (r7 == null) goto L15;
            String r8 = r7.d();
            if (r8 == null) goto L15;
        L16:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r9 = r6.i(r8).w(this.a.q());
            tv.athena.live.player.bean.e r10 = this.a.n();
            if (r10 == null) goto L21;
            String r11 = r10.c();
            if (r11 == null) goto L21;
        L22:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r12 = r9.f(r11);
            tv.athena.live.player.bean.e r13 = this.a.n();
            if (r13 == null) goto L27;
            String r14 = r13.a();
            if (r14 == null) goto L27;
        L28:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r15 = r12.d(r14).v(this.a.p());
            String r16 = b.e(this.b);
            if (r16 != null) goto L32;
            r16 = "-1";
        L32:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r17 = r15.r(r16).s(r1);
            tv.athena.live.player.bean.e r18 = this.a.n();
            if (r18 == null) goto L37;
            String r19 = r18.e();
            if (r19 == null) goto L37;
        L38:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r20 = r17.k(r19);
            tv.athena.live.player.bean.e r21 = this.a.n();
            if (r21 == null) goto L43;
            String r22 = r21.f();
            if (r22 == null) goto L43;
        L44:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r23 = r20.l(r22);
            tv.athena.live.utils.d.a r24 = tv.athena.live.utils.d.b;
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r25 = r23.j(r24.c(b.d(this.b))).q(r24.a());
            tv.athena.live.player.bean.e r26 = this.a.n();
            if (r26 == null) goto L49;
            String r27 = r26.h();
            if (r27 == null) goto L49;
            r2 = r27;
        L49:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r28 = r25.m(r2);
            String r29 = VodPlayer.getVersion();
            Intrinsics.d(r29, "VodPlayer.getVersion()");
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r30 = r28.x(r29).n(r24.b()).h(2);
            tv.athena.live.basesdk.liveroom.b r31 = tv.athena.live.basesdk.liveroom.b.k();
            Intrinsics.d(r31, "LivePlatformSdk.getInstance()");
            if (r31.v() == false) goto L52;
            String r32 = "custom";
        L53:
            tv.athena.live.player.statistics.hiido.fpflow.b r33 = r30.u(r32).a();
            StringBuilder r34 = this.a.f();
            Context r35 = null;
            if (r34 == null) goto L56;
            String r36 = r34.toString();
        L57:
            Intrinsics.d(r36, "it.mAnchorUid?.toString()");
            if (TextUtils.isEmpty(r36) == false) goto L60;
        L62:
            tv.athena.live.player.statistics.hiido.regularly.b.C2876b r37 = new tv.athena.live.player.statistics.hiido.regularly.b.C2876b().c(r33);
            String r38 = tv.athena.live.player.vodplayer.utils.b.i();
            Intrinsics.d(r38, "SystemUtil.getOs()");
            tv.athena.live.player.statistics.hiido.regularly.b r39 = r37.d(r38).b(r36).a();
            int r40 = (int) (System.currentTimeMillis() - this.a.g());
            if (this.a.k() != 0) goto L65;
            this.a.x((int) System.currentTimeMillis());
            int r41 = r40;
        L66:
            tv.athena.live.player.statistics.hiido.regularly.a.b r42 = new tv.athena.live.player.statistics.hiido.regularly.a.b().b(r39);
            IAthLivePlayerEngine r43 = (IAthLivePlayerEngine) tv.athena.core.axis.a.a.a(IAthLivePlayerEngine.class);
            if (r43 == null) goto L69;
            r35 = r43.getApplicationContext();
        L69:
            String r44 = r42.c(i.d(r35)).e(r41).d(r40).a().a();
            tv.athena.live.utils.a.a("VodAthLivePlayerStatisticsServiceImpl", "doBusinessFlow result = " + r44);
            StatisticsReport.e.a().e(r44);
            return;
        L65:
            int r45 = (int) System.currentTimeMillis();
            r41 = r45 - this.a.k();
            this.a.x(r45);
            goto L66
        L60:
            if (h.P(r36, ",", false, 2, null) == false) goto L62;
            r36 = h.L(r36, ",", "", false, 4, null);
            goto L62
        L56:
            r36 = null;
            goto L57
        L52:
            r32 = "yyservice";
        L43:
            r22 = "-1";
        L37:
            r19 = "-1";
        L27:
            r14 = "-1";
        L21:
            r11 = "-1";
        L15:
            r8 = "-1";
            goto L16
        L9:
            r5 = -1;
            goto L10
        L5:
            r1 = this.a.d();
            goto L6
        }
    }

    @Metadata
    static final class d implements Runnable {
        final /* synthetic */ tv.athena.live.player.bean.b a;
        final /* synthetic */ b b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ int f;

        d(tv.athena.live.player.bean.b r1, b r2, int r3, String r4, int r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            tv.athena.live.player.statistics.hiido.b r0 = new tv.athena.live.player.statistics.hiido.b.a().b("lpfplayerfirstaccess").a();
            String r2 = "-1";
            if (TextUtils.isEmpty(this.a.d()) == false) goto L5;
            String r1 = "-1";
        L6:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r3 = new tv.athena.live.player.statistics.hiido.fpflow.b.C2874b().b(r0).c(Long.parseLong(tv.athena.live.player.statistics.common.a.d.a()));
            tv.athena.live.player.bean.e r4 = this.a.n();
            int r5 = -1;
            if (r4 == null) goto L9;
            int r6 = r4.i();
        L10:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r7 = r3.t(r6);
            tv.athena.live.player.bean.e r8 = this.a.n();
            if (r8 == null) goto L15;
            String r9 = r8.d();
            if (r9 == null) goto L15;
        L16:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r10 = r7.i(r9).w(this.a.q()).v(this.a.p());
            String r11 = b.e(this.b);
            if (r11 != null) goto L20;
            r11 = "-1";
        L20:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r12 = r10.r(r11).s(r1);
            tv.athena.live.player.bean.e r13 = this.a.n();
            if (r13 == null) goto L25;
            String r14 = r13.e();
            if (r14 == null) goto L25;
        L26:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r15 = r12.k(r14);
            tv.athena.live.player.bean.e r16 = this.a.n();
            if (r16 == null) goto L31;
            String r17 = r16.f();
            if (r17 == null) goto L31;
        L32:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r18 = r15.l(r17);
            tv.athena.live.utils.d.a r19 = tv.athena.live.utils.d.b;
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r20 = r18.j(r19.c(b.d(this.b))).q(r19.a());
            tv.athena.live.player.bean.e r21 = this.a.n();
            if (r21 == null) goto L37;
            String r22 = r21.b();
            if (r22 == null) goto L37;
        L38:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r23 = r20.e(r22);
            tv.athena.live.player.bean.d r24 = this.a.m();
            if (r24 == null) goto L41;
            int r25 = r24.e();
        L42:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r26 = r23.o(r25);
            tv.athena.live.player.bean.d r27 = this.a.m();
            if (r27 == null) goto L45;
            int r28 = r27.c();
        L46:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r29 = r26.p(r28);
            tv.athena.live.player.bean.e r30 = this.a.n();
            if (r30 == null) goto L51;
            String r31 = r30.h();
            if (r31 == null) goto L51;
        L52:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r32 = r29.m(r31);
            tv.athena.live.player.bean.e r33 = this.a.n();
            if (r33 == null) goto L57;
            String r34 = r33.c();
            if (r34 == null) goto L57;
        L58:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r35 = r32.f(r34);
            tv.athena.live.player.bean.e r36 = this.a.n();
            if (r36 == null) goto L63;
            String r37 = r36.a();
            if (r37 == null) goto L63;
            r2 = r37;
        L63:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r38 = r35.d(r2);
            String r39 = VodPlayer.getVersion();
            Intrinsics.d(r39, "VodPlayer.getVersion()");
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r40 = r38.x(r39).n(r19.b()).h(2);
            tv.athena.live.basesdk.liveroom.b r41 = tv.athena.live.basesdk.liveroom.b.k();
            Intrinsics.d(r41, "LivePlatformSdk.getInstance()");
            if (r41.v() == false) goto L66;
            String r42 = "custom";
        L67:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r43 = r40.u(r42);
            tv.athena.live.player.bean.d r44 = this.a.m();
            if (r44 == null) goto L70;
            int r45 = r44.a();
        L71:
            tv.athena.live.player.statistics.hiido.fpflow.b r46 = r43.g(r45).a();
            int r47 = (int) (System.currentTimeMillis() - this.a.g());
            if (this.c != (-2)) goto L75;
            r47 = r47 - 5000;
        L75:
            if (r47 >= 0) goto L77;
            r47 = 1;
        L77:
            tv.athena.live.player.statistics.hiido.fpflow.a.C2873a r48 = new tv.athena.live.player.statistics.hiido.fpflow.a.C2873a();
            IAthLivePlayerEngine r49 = (IAthLivePlayerEngine) tv.athena.core.axis.a.a.a(IAthLivePlayerEngine.class);
            String r50 = null;
            if (r49 == null) goto L80;
            Context r51 = r49.getApplicationContext();
        L81:
            tv.athena.live.player.statistics.hiido.fpflow.a r52 = r48.e(i.d(r51)).g(r47).d(this.c).b(r46).a();
            HashMap<String, Integer> r53 = this.a.i();
            if (r53 == null) goto L86;
            Integer r54 = r53.get(this.a.q());
            if (r54 == null) goto L86;
            Intrinsics.d(r54, "it");
            r5 = r54.intValue();
        L86:
            tv.athena.live.player.statistics.hiido.fpflow.c r55 = new tv.athena.live.player.statistics.hiido.fpflow.c.b().b(r52).c(r5).d(this.a.j()).a();
            String r56 = b.g(this.b, this.d, this.f, true);
            tv.athena.live.player.bean.e r57 = this.a.n();
            if (r57 == null) goto L89;
            String r58 = r57.g();
        L91:
            if (TextUtils.isEmpty(r58) == true) goto L96;
            StringBuilder r59 = new StringBuilder();
            r59.append(r56);
            r59.append('&');
            tv.athena.live.player.bean.e r60 = this.a.n();
            if (r60 == null) goto L95;
            r50 = r60.g();
        L95:
            r59.append(r50);
            r56 = r59.toString();
        L96:
            tv.athena.live.utils.a.a("VodAthLivePlayerStatisticsServiceImpl", "doLiveingFirstAccess urlEncoderPlayerStatis = " + r56);
            String r61 = r55.a() + r56;
            tv.athena.live.utils.a.a("VodAthLivePlayerStatisticsServiceImpl", "doLiveingFirstAccess result = " + r61);
            StatisticsReport.e.a().e(r61);
            return;
        L89:
            r58 = null;
            goto L91
        L80:
            r51 = null;
            goto L81
        L70:
            r45 = -1;
            goto L71
        L66:
            r42 = "yyservice";
        L57:
            r34 = "-1";
        L51:
            r31 = "-1";
            goto L52
        L45:
            r28 = -1;
            goto L46
        L41:
            r25 = -1;
        L37:
            r22 = "-1";
        L31:
            r17 = "-1";
        L25:
            r14 = "-1";
        L15:
            r9 = "-1";
            goto L16
        L9:
            r6 = -1;
            goto L10
        L5:
            r1 = this.a.d();
            goto L6
        }
    }

    @Metadata
    static final class e implements Runnable {
        final /* synthetic */ tv.athena.live.player.bean.b a;
        final /* synthetic */ b b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;

        e(tv.athena.live.player.bean.b r1, b r2, String r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.c == null) goto L5;
            tv.athena.live.utils.a.a("VodAthLivePlayerStatisticsServiceImpl", "doLivingLoop playerStatis = " + this.c);
        L5:
            tv.athena.live.player.statistics.hiido.b r1 = new tv.athena.live.player.statistics.hiido.b.a().b("lpfplayerdownload").a();
            String r4 = "-1";
            if (TextUtils.isEmpty(this.a.d()) == false) goto L8;
            String r3 = "-1";
        L9:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r2 = new tv.athena.live.player.statistics.hiido.fpflow.b.C2874b().b(r1).c(Long.parseLong(tv.athena.live.player.statistics.common.a.d.a()));
            tv.athena.live.player.bean.e r5 = this.a.n();
            int r6 = -1;
            if (r5 == null) goto L12;
            int r7 = r5.i();
        L13:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r8 = r2.t(r7);
            tv.athena.live.player.bean.e r9 = this.a.n();
            if (r9 == null) goto L18;
            String r10 = r9.d();
            if (r10 == null) goto L18;
        L19:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r11 = r8.i(r10).w(this.a.q());
            tv.athena.live.player.bean.e r12 = this.a.n();
            if (r12 == null) goto L24;
            String r13 = r12.c();
            if (r13 == null) goto L24;
        L25:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r14 = r11.f(r13);
            tv.athena.live.player.bean.e r15 = this.a.n();
            if (r15 == null) goto L30;
            String r16 = r15.a();
            if (r16 == null) goto L30;
        L31:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r17 = r14.d(r16).v(this.a.p());
            String r18 = b.e(this.b);
            if (r18 != null) goto L35;
            r18 = "-1";
        L35:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r19 = r17.r(r18).s(r3);
            tv.athena.live.player.bean.e r20 = this.a.n();
            if (r20 == null) goto L40;
            String r21 = r20.b();
            if (r21 == null) goto L40;
        L41:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r22 = r19.e(r21);
            tv.athena.live.player.bean.d r23 = this.a.m();
            if (r23 == null) goto L44;
            int r24 = r23.e();
        L45:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r25 = r22.o(r24);
            tv.athena.live.player.bean.d r26 = this.a.m();
            if (r26 == null) goto L48;
            int r27 = r26.c();
        L49:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r28 = r25.p(r27);
            tv.athena.live.player.bean.e r29 = this.a.n();
            if (r29 == null) goto L54;
            String r30 = r29.e();
            if (r30 == null) goto L54;
        L55:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r31 = r28.k(r30);
            tv.athena.live.player.bean.e r32 = this.a.n();
            if (r32 == null) goto L60;
            String r33 = r32.f();
            if (r33 == null) goto L60;
        L61:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r34 = r31.l(r33);
            tv.athena.live.utils.d.a r35 = tv.athena.live.utils.d.b;
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r36 = r34.j(r35.c(b.d(this.b))).q(r35.a());
            tv.athena.live.player.bean.e r37 = this.a.n();
            if (r37 == null) goto L66;
            String r38 = r37.h();
            if (r38 == null) goto L66;
            r4 = r38;
        L66:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r39 = r36.m(r4);
            String r40 = VodPlayer.getVersion();
            Intrinsics.d(r40, "VodPlayer.getVersion()");
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r41 = r39.x(r40).n(r35.b()).h(2);
            tv.athena.live.basesdk.liveroom.b r42 = tv.athena.live.basesdk.liveroom.b.k();
            Intrinsics.d(r42, "LivePlatformSdk.getInstance()");
            if (r42.v() == false) goto L69;
            String r43 = "custom";
        L70:
            tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r44 = r41.u(r43);
            tv.athena.live.player.bean.d r45 = this.a.m();
            if (r45 == null) goto L73;
            int r46 = r45.a();
        L74:
            tv.athena.live.player.statistics.hiido.fpflow.b r47 = r44.g(r46).a();
            StringBuilder r48 = this.a.f();
            Context r49 = null;
            if (r48 == null) goto L77;
            String r50 = r48.toString();
        L78:
            Intrinsics.d(r50, "it.mAnchorUid?.toString()");
            if (TextUtils.isEmpty(r50) == false) goto L81;
        L83:
            tv.athena.live.player.statistics.hiido.regularly.b.C2876b r51 = new tv.athena.live.player.statistics.hiido.regularly.b.C2876b().c(r47);
            String r52 = tv.athena.live.player.vodplayer.utils.b.i();
            Intrinsics.d(r52, "SystemUtil.getOs()");
            tv.athena.live.player.statistics.hiido.regularly.b r53 = r51.d(r52).b(r50).a();
            int r54 = (int) (System.currentTimeMillis() - this.a.g());
            if (this.a.l() != 0) goto L86;
            this.a.y((int) System.currentTimeMillis());
            int r55 = r54;
        L87:
            tv.athena.live.player.statistics.hiido.regularly.a.b r56 = new tv.athena.live.player.statistics.hiido.regularly.a.b().b(r53);
            IAthLivePlayerEngine r57 = (IAthLivePlayerEngine) tv.athena.core.axis.a.a.a(IAthLivePlayerEngine.class);
            if (r57 == null) goto L90;
            Context r58 = r57.getApplicationContext();
        L91:
            tv.athena.live.player.statistics.hiido.regularly.a r59 = r56.c(i.d(r58)).e(r55).d(r54).a();
            int r60 = this.a.o().size();
            if (r60 <= 0) goto L98;
            long r61 = 0;
            Iterator<T> r62 = this.a.o().iterator();
        L95:
            if (r62.hasNext() == false) goto L97;
            Long r63 = (Long) r62.next();
            Intrinsics.d(r63, "it");
            r61 = r61 + r63.longValue();
            goto L95
        L97:
            r6 = (int) (r61 / ((long) r60));
            this.a.o().clear();
        L98:
            String r64 = this.a.c();
            if (r64 != null) goto L102;
            r64 = "";
        L102:
            int[] r65 = tv.athena.live.player.vodplayer.utils.b.f();
            tv.athena.live.player.statistics.hiido.regularly.c.b r66 = new tv.athena.live.player.statistics.hiido.regularly.c.b().d(r59).e(tv.athena.live.player.vodplayer.utils.b.h()).f(r65[1]).g(r65[0]);
            tv.athena.core.axis.a.C2840a r67 = tv.athena.core.axis.a.a;
            IAthLivePlayerEngine r68 = (IAthLivePlayerEngine) r67.a(IAthLivePlayerEngine.class);
            if (r68 == null) goto L105;
            Context r69 = r68.getApplicationContext();
        L106:
            tv.athena.live.player.statistics.hiido.regularly.c.b r70 = r66.h(tv.athena.live.player.vodplayer.utils.b.l(r69));
            IAthLivePlayerEngine r0 = (IAthLivePlayerEngine) r67.a(IAthLivePlayerEngine.class);
            if (r0 == null) goto L109;
            r49 = r0.getApplicationContext();
        L109:
            tv.athena.live.player.statistics.hiido.regularly.c r71 = r70.i(tv.athena.live.player.vodplayer.utils.b.b(r49)).j((int) tv.athena.live.player.vodplayer.utils.b.k()).c(r6).b(r64).a();
            String r72 = b.m(this.b, this.c, this.d, false, 4, null);
            tv.athena.live.utils.a.a("VodAthLivePlayerStatisticsServiceImpl", "doLivingLoop urlEncoderPlayerStatis = " + r72);
            String r73 = r71.a() + r72;
            tv.athena.live.utils.a.a("VodAthLivePlayerStatisticsServiceImpl", "doLivingLoop result = " + r73);
            StatisticsReport.e.a().e(r73);
            return;
        L105:
            r69 = null;
            goto L106
        L90:
            r58 = null;
            goto L91
        L86:
            int r74 = (int) System.currentTimeMillis();
            r55 = r74 - this.a.l();
            this.a.y(r74);
            goto L87
        L81:
            if (h.P(r50, ",", false, 2, null) == false) goto L83;
            r50 = h.L(r50, ",", "", false, 4, null);
            goto L83
        L77:
            r50 = null;
            goto L78
        L73:
            r46 = -1;
            goto L74
        L69:
            r43 = "yyservice";
        L60:
            r33 = "-1";
        L54:
            r30 = "-1";
            goto L55
        L48:
            r27 = -1;
            goto L49
        L44:
            r24 = -1;
        L40:
            r21 = "-1";
        L30:
            r16 = "-1";
        L24:
            r13 = "-1";
        L18:
            r10 = "-1";
            goto L19
        L12:
            r7 = -1;
            goto L13
        L8:
            r3 = this.a.d();
            goto L9
        }
    }

    @Metadata
    static final class f implements OnPlayerStatistics {
        final /* synthetic */ b a;

        f(b r1) {
            this.a = r1;
        }

        @Override // com.yy.transvod.preference.OnPlayerStatistics
        public final void onStatistics(int r3, int r4, String r5) {
            tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "onStatistics taskId=" + r3 + ",type = " + r4 + ",text = " + r5);
            if (r4 != 1) goto L5;
            this.a.doLiveingFirstAccess(r3, 0, r5);
            return;
        L5:
            if (r4 != 2) goto L7;
            b.c(this.a, r3, r5);
            b.b(this.a, r3);
            return;
        L7:
            if (r4 != 3) goto L15;
            b.a(this.a, r3, r5);
            return;
        }
    }

    @Metadata
    static final class g implements Runnable {
        final /* synthetic */ b a;
        final /* synthetic */ Ref$ObjectRef b;
        final /* synthetic */ int c;

        g(b r1, Ref$ObjectRef r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            if (((tv.athena.live.player.bean.b) this.b.element).h() == true) goto L5;
            this.a.doLiveingFirstAccess(this.c, -2, "");
        L5:
            b.f(this.a, this.c);
        }
    }

    static {
        e = new a(null);
    }

    public b() {
        this.a = new Handler(Looper.getMainLooper());
        this.b = "-1";
        this.d = new ConcurrentHashMap();
    }

    public static final /* synthetic */ void a(b r0, int r1, String r2) {
        r0.h(r1, r2);
    }

    public static final /* synthetic */ void b(b r0, int r1) {
        r0.i(r1);
    }

    public static final /* synthetic */ void c(b r0, int r1, String r2) {
        r0.j(r1, r2);
    }

    public static final /* synthetic */ Context d(b r0) {
        return r0.c;
    }

    public static final /* synthetic */ String e(b r0) {
        return r0.b;
    }

    public static final /* synthetic */ void f(b r0, int r1) {
        r0.k(r1);
    }

    public static final /* synthetic */ String g(b r0, String r1, int r2, boolean r3) {
        return r0.l(r1, r2, r3);
    }

    private final void h(int r4, String r5) {
        tv.athena.live.player.bean.b r0 = this.d.get(Integer.valueOf(r4));
        if (r0 != null) goto L6;
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "doAdaptiveBitRateReport playerStatistics == null");
        return;
    L6:
        StatisticsReport.e.a().c(new RunnableC2878b(r0, this, r5, r4));
    }

    private final void i(int r3) {
        tv.athena.live.player.bean.b r4 = this.d.get(Integer.valueOf(r3));
        if (r4 != null) goto L7;
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "doBusinessFlow playerStatistics == null");
        return;
    L7:
        if (r4.r() == false) goto L10;
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "doBusinessFlow playerStatistics isMultiCannel = true");
        return;
    L10:
        StatisticsReport.e.a().c(new c(r4, this));
    }

    private final void j(int r4, String r5) {
        tv.athena.live.player.bean.b r0 = this.d.get(Integer.valueOf(r4));
        if (r0 != null) goto L7;
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "doLivingLoop playerStatistics == null");
        return;
    L7:
        if (r0.r() == false) goto L10;
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "doLivingLoop playerStatistics isMultiCannel = true");
        return;
    L10:
        StatisticsReport.e.a().c(new e(r0, this, r5, r4));
    }

    private final void k(int r5) {
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "removePlayerUid " + r5);
        tv.athena.live.player.bean.b r0 = this.d.get(Integer.valueOf(r5));
        if (r0 != null) goto L7;
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "removePlayerUid playerStatistics == null");
        return;
    L7:
        if (r0.h() == false) goto L10;
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "leave " + r0.h());
        this.d.remove(Integer.valueOf(r5));
        return;
    }

    private final String l(String r23, int r24, boolean r25) {
        tv.athena.live.utils.a.a("VodAthLivePlayerStatisticsServiceImpl", "urlEncodePlayerStatis playerStatis =" + r23);
        if (TextUtils.isEmpty(r23) == false) goto L72;
        return r23;
    L72:
        StringBuilder r10 = new StringBuilder();     // Catch: Exception -> L69
        if (r23 == null) goto L68;
        List r1 = h.J0(r23, new String[]{ContainerUtils.FIELD_DELIMITER}, false, 0, 6, null);     // Catch: Exception -> L69
        int r3 = 0;
        if (r1 == null) goto L15;
        Object[] r2 = r1.toArray(new String[0]);     // Catch: Exception -> L69
        if (r2 == null) goto L14;
        String[] r4 = (String[]) r2;     // Catch: Exception -> L69
    L16:
        if (r4 != null) goto L18;
    L66:
        return r23;
    L18:
        if (r4.length != 0) goto L20;
        boolean r5 = true;
    L21:
        if (r5 == true) goto L66;
        String r6 = "-1";
        int r7 = r4.length;     // Catch: Exception -> L69
        int r11 = 0;
        boolean r12 = false;
    L26:
        if (r11 >= r7) goto L61;
        String r16 = r4[r11];     // Catch: Exception -> L69
        if (TextUtils.isEmpty(r16) == true) goto L59;
        List r8 = h.J0(r16, new String[]{ContainerUtils.KEY_VALUE_DELIMITER}, false, 0, 6, null);     // Catch: Exception -> L69
        String[] r17 = r4;
        Object[] r9 = r8.toArray(new String[r3]);     // Catch: Exception -> L69
        if (r9 == null) goto L58;
        String[] r13 = (String[]) r9;     // Catch: Exception -> L69
        if (r13.length != 2) goto L56;
        r10.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Exception -> L69
        r10.append(r13[0]);     // Catch: Exception -> L69
        r10.append(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Exception -> L69
        r10.append(URLEncoder.encode(r13[1], "UTF-8"));     // Catch: Exception -> L69
        if (r25 == false) goto L45;
        if (TextUtils.equals(r13[0], "httpcode") == false) goto L39;
        n.N(r24, r13[1]);     // Catch: Exception -> L69
    L39:
        if (TextUtils.equals(r13[0], "dspeed") == false) goto L42;
        n.L(r24, r13[1]);     // Catch: Exception -> L69
    L42:
        if (TextUtils.equals(r13[0], "dlsize") == false) goto L56;
        n.M(r24, r13[1]);     // Catch: Exception -> L69
        goto L56
    L45:
        if (TextUtils.equals(r13[0], "chpi") == true) goto L47;
    L49:
        r3 = 0;
    L51:
        if (TextUtils.equals(r13[r3], "cdn_ip") == false) goto L60;
        if (TextUtils.isEmpty(r13[1]) == true) goto L60;
        r6 = r13[1];     // Catch: Exception -> L69
    L60:
        r11 = r11 + 1;     // Catch: Exception -> L69
        r4 = r17;
        goto L26
    L47:
        if (TextUtils.isEmpty(r13[1]) == true) goto L49;
        r3 = 0;
        r12 = true;
    L56:
        r3 = 0;
        goto L60
    L58:
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");     // Catch: Exception -> L69
    L59:
        r17 = r4;
        goto L60
    L61:
        if (r25 == true) goto L68;
        if (r12 == true) goto L68;
        if (TextUtils.isEmpty(r6) == true) goto L68;
        r10.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Exception -> L69
        r10.append("chpi");     // Catch: Exception -> L69
        r10.append(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Exception -> L69
        r10.append(URLEncoder.encode(r6, "UTF-8"));     // Catch: Exception -> L69
        goto L68
    L20:
        r5 = false;
        goto L21
    L14:
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");     // Catch: Exception -> L69
    L15:
        r4 = null;
    L68:
        return r10.toString();
    L69:
        e = move-exception;
        tv.athena.live.utils.a.d("VodAthLivePlayerStatisticsServiceImpl", "urlEncodePlayerStatis", e);
        return r23;
    }

    static /* synthetic */ String m(b r0, String r1, int r2, boolean r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L6;
        r3 = false;
    L6:
        return r0.l(r1, r2, r3);
    }

    @Override // tv.athena.live.player.IAthLivePlayerStatisticsService
    public void addATHLivePlayerStatistics(int r2, @Nullable tv.athena.live.player.bean.b r3) {
        if (r3 == null) goto L7;
        ConcurrentHashMap<Integer, tv.athena.live.player.bean.b> r0 = this.d;
        if (r0 == null) goto L8;
        tv.athena.live.player.bean.b r4 = r0.put(Integer.valueOf(r2), r3);
        return;
    L8:
        return;
    }

    @Override // tv.athena.live.player.IAthLivePlayerStatisticsService
    public void addAnchorUid(int r2, @Nullable String r3) {
        tv.athena.live.player.bean.b r4 = this.d.get(Integer.valueOf(r2));
        if (r4 == null) goto L6;
        r4.a(r3);
        return;
    }

    @Override // tv.athena.live.player.IAthLivePlayerStatisticsService
    public void doLiveingFirstAccess(int r9, int r10, @Nullable String r11) {
        tv.athena.live.player.bean.b r2 = this.d.get(Integer.valueOf(r9));
        if (r2 != null) goto L7;
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "doLiveingFirstAccess playerStatistics == null");
        return;
    L7:
        if (r2.r() == false) goto L11;
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "doLiveingFirstAccess playerStatistics isMultiCannel = true");
        return;
    L11:
        if (r2.h() == false) goto L14;
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "doLiveingFirstAccess " + r2.h());
        return;
    L14:
        r2.v(true);
        StatisticsReport.e.a().c(new d(r2, this, r10, r11, r9));
    }

    @Override // tv.athena.live.player.IAthLivePlayerStatisticsService
    @Nullable
    public tv.athena.live.player.bean.b getATHLivePlayerStatistics(int r2) {
        ConcurrentHashMap<Integer, tv.athena.live.player.bean.b> r0 = this.d;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get(Integer.valueOf(r2));
    }

    @Override // tv.athena.live.player.IAthLivePlayerStatisticsService
    public void init(@Nullable String r2, @NotNull Context r3) {
        Intrinsics.g(r3, "context");
        this.b = r2;
        this.c = r3;
        Preference.setStatisticsCallback(new f(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, tv.athena.live.player.bean.b] */
    @Override // tv.athena.live.player.IAthLivePlayerStatisticsService
    public void leave(int r6) {
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "leave " + r6);
        Ref$ObjectRef r0 = new Ref$ObjectRef();
        tv.athena.live.player.bean.b r2 = this.d.get(Integer.valueOf(r6));
        r0.element = r2;
        if (r2 != 0) goto L8;
        String r7 = "leave playerStatistics == null";
    L5:
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", r7);
        return;
    L8:
        if (r2.r() == false) goto L10;
        k(r6);
        r7 = "leave isMultiCannel == " + ((tv.athena.live.player.bean.b) r0.element).r();
        goto L5
    L10:
        i(r6);
        Handler r1 = this.a;
        if (r1 == null) goto L14;
        r1.postDelayed(new g(this, r0, r6), 5000);
        return;
    }

    @Override // tv.athena.live.player.IAthLivePlayerStatisticsService
    public void setGslbTime(int r3, int r4) {
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "setGslbTime " + r3 + ' ' + r4);
        tv.athena.live.player.bean.b r5 = this.d.get(Integer.valueOf(r3));
        if (r5 != null) goto L6;
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "setGslbTime playerStatistics == null");
        return;
    L6:
        HashMap<String, Integer> r0 = r5.i();
        if (r0 == null) goto L10;
        r0.put(r5.q(), Integer.valueOf(r4));
        return;
    }

    @Override // tv.athena.live.player.IAthLivePlayerStatisticsService
    public void setIsSupportQuic(int r3, boolean r4) {
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "setIsSupportQuic " + r3 + ' ' + r4);
        tv.athena.live.player.bean.b r5 = this.d.get(Integer.valueOf(r3));
        if (r5 != null) goto L6;
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "setIsSupportQuic playerStatistics == null");
        return;
    L6:
        r5.w(r4);
    }

    @Override // tv.athena.live.player.IAthLivePlayerStatisticsService
    public void setPlayerStatisticsInfo(int r2, @NotNull tv.athena.live.player.bean.e r3, @NotNull tv.athena.live.player.bean.d r4) {
        Intrinsics.g(r3, "playerStatisticsInfo");
        Intrinsics.g(r4, "playerStatisticsExtraInfo");
        tv.athena.live.player.bean.b r5 = this.d.get(Integer.valueOf(r2));
        if (r5 != null) goto L6;
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "doLiveingFirstAccess playerStatistics == null");
        return;
    L6:
        r5.A(r3);
        r5.z(r4);
    }

    @Override // tv.athena.live.player.IAthLivePlayerStatisticsService
    public void setPlayerUrl(int r4, @NotNull String r5) {
        Intrinsics.g(r5, RemoteMessageConst.Notification.URL);
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "setPlayerUrl " + r4 + ' ' + r5);
        tv.athena.live.player.bean.b r0 = this.d.get(Integer.valueOf(r4));
        if (r0 != null) goto L6;
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "setPlayerUrl playerStatistics == null " + r4);
        return;
    L6:
        r0.C(r5);
        String r6 = v.a();
        Intrinsics.d(r6, "UUidUtil.getUUID32()");
        r0.B(r6);
    }

    @Override // tv.athena.live.player.IAthLivePlayerStatisticsService
    public void setSceneId(int r3, long r4) {
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "setSceneId " + r3 + ' ' + r4);
        tv.athena.live.player.bean.b r5 = this.d.get(Integer.valueOf(r3));
        if (r5 != null) goto L6;
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "setSceneId playerStatistics == null");
        return;
    L6:
        tv.athena.live.player.bean.e r6 = r5.n();
        if (r6 == null) goto L10;
        r6.j((int) r4);
        return;
    }

    @Override // tv.athena.live.player.IAthLivePlayerStatisticsService
    public void setTimeDelay(int r2, long r3, @Nullable String r5) {
        tv.athena.live.player.bean.b r4 = this.d.get(Integer.valueOf(r2));
        if (r4 == null) goto L7;
        ConcurrentLinkedQueue<Long> r0 = r4.o();
        if (r0 == null) goto L7;
        r0.add(Long.valueOf(r3));
    L7:
        if (r4 == null) goto L10;
        r4.s(r5);
        return;
    }

    @Override // tv.athena.live.player.IAthLivePlayerStatisticsService
    public void updateCannelType(int r3, boolean r4) {
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "updateCannelType " + r3 + ' ' + r4);
        tv.athena.live.player.bean.b r5 = this.d.get(Integer.valueOf(r3));
        if (r5 != null) goto L6;
        tv.athena.live.utils.a.f("VodAthLivePlayerStatisticsServiceImpl", "updateCannelType playerStatistics == null");
        return;
    L6:
        r5.D(r4);
    }

    @Override // tv.athena.live.player.IAthLivePlayerStatisticsService
    public void updateQxd(int r2, @NotNull String r3) {
        Intrinsics.g(r3, "qxd");
        tv.athena.live.player.bean.b r4 = this.d.get(Integer.valueOf(r2));
        if (r4 == null) goto L6;
        r4.t(r3);
        return;
    }
}
