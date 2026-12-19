package com.yy.hiyo.game.framework.loader;

import android.os.Handler;
import com.hiyo.grace.Request;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.k0;
import com.hiyo.grace.r1;
import com.hiyo.grace.s1;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.utils.n0;
import com.yy.hago.gamesdk.GameSDK;
import com.yy.hago.gamesdk.remotedebug.RemoteGameDebugService;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class i {

    @NotNull
    private final String a;

    @Nullable
    private GameSDK b;

    @Nullable
    private GameInfo c;

    @NotNull
    private String d;
    private long e;
    private long f;
    private int g;
    private int h;
    private long i;
    private long j;
    private int k;

    @NotNull
    private String l;

    @NotNull
    private Handler m;

    @NotNull
    private String n;

    @Nullable
    private List<String> o;

    public static final class a implements com.hiyo.grace.h<s1> {
        final /* synthetic */ i a;

        a(i r1) {
            this.a = r1;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(@Nullable com.hiyo.grace.g<s1> r3, @Nullable Throwable r4) {
            com.yy.base.logger.m.c(this.a.e(), "reportCDNFile error", r4, new Object[0]);
        }

        @Override // com.hiyo.grace.h
        public void onResponse(@Nullable com.hiyo.grace.g<s1> r1, @Nullable r1<s1> r2) {
            if (r2 == null) goto L7;
            s1 r3 = r2.c();
            if (r3 == null) goto L8;
            r3.close();
            return;
        L8:
            return;
        }
    }

    public static final class b extends Request.a<s1> {
        b() {
        }
    }

    public static final class c implements com.hiyo.grace.h<s1> {
        final /* synthetic */ i a;

        c(i r1) {
            this.a = r1;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(@Nullable com.hiyo.grace.g<s1> r3, @Nullable Throwable r4) {
            com.yy.base.logger.m.c(this.a.e(), "reportFrontSeqfiles error", r4, new Object[0]);
        }

        @Override // com.hiyo.grace.h
        public void onResponse(@Nullable com.hiyo.grace.g<s1> r1, @Nullable r1<s1> r2) {
            if (r2 == null) goto L7;
            s1 r3 = r2.c();
            if (r3 == null) goto L8;
            r3.close();
            return;
        L8:
            return;
        }
    }

    public static final class d extends Request.a<s1> {
        d() {
        }
    }

    public i() {
        this.a = "WebGameLoadReporter";
        this.d = "";
        this.g = -1;
        this.h = -1;
        this.k = -1;
        this.l = "";
        this.m = new Handler();
        this.n = "";
    }

    public static /* synthetic */ void a(i r0, List r1) {
        h(r0, r1);
    }

    private final String b(long r6, long r8) {
        long r0 = r8 - r6;
        long r2 = 0;
        if (r8 != 0) goto L5;
    L6:
        r0 = 0;
    L8:
        if (r0 < 0) goto L12;
        r2 = r0;
    L12:
        return String.valueOf(r2);
    L5:
        if (r6 != 0) goto L8;
        goto L6
    }

    private final String g(String r10, String r11) {
        String r1 = null;
        r1 = null;
        ArrayList r2 = null;
        r2 = null;
        r1 = null;
        r1 = null;
        if (RemoteGameDebugService.k.f(this.d) == false) goto L5;
        return null;
    L5:
        StatisContent r0 = new StatisContent();
        long r4 = 1000;
        r0.g(CrashHianalyticsData.TIME, System.currentTimeMillis() / r4);
        String r3 = n0.g("hagogameloaddata" + (System.currentTimeMillis() / r4) + "HiidoYYSystem");
        Intrinsics.checkNotNullExpressionValue(r3, "key");
        String r5 = r3.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).toLowerCase()");
        r0.h("key", r5);
        r0.h("stage", r10);
        r0.h("stage_process", r11);
        r0.h("gameid", this.d);
        r0.h("token_load_time", b(this.e, this.f));
        r0.h("engine_load_time", b(this.f, this.i));
        r0.h("game_load_time", b(this.f, this.j));
        r0.h("token_load_status", String.valueOf(this.g));
        r0.h("engine_load_status", String.valueOf(this.h));
        r0.h("game_load_status", String.valueOf(this.k));
        r0.h("token_load_status", String.valueOf(this.g));
        GameSDK r12 = this.b;
        if (r12 == null) goto L8;
        com.yy.hago.gamesdk.statics.a r13 = r12.s();
    L10:
        if (r13 == null) goto L90;
        GameSDK r14 = this.b;
        if (r14 == null) goto L14;
        com.yy.hago.gamesdk.statics.a r15 = r14.s();
    L15:
        if (r15 == null) goto L17;
        Integer r6 = Integer.valueOf(r15.a());
    L18:
        r0.h("down_file_count", String.valueOf(r6));
        if (r15 == null) goto L21;
        Integer r7 = Integer.valueOf(r15.g());
    L22:
        r0.h("is_first_load", String.valueOf(r7));
        if (r15 == null) goto L25;
        Integer r8 = Integer.valueOf(r15.c());
    L26:
        r0.h("down_success_file_count", String.valueOf(r8));
        if (r15 == null) goto L29;
        Long r9 = Long.valueOf(r15.b());
    L30:
        r0.h("down_file_size", String.valueOf(r9));
        if (r15 == null) goto L33;
        Integer r16 = Integer.valueOf(r15.e());
    L34:
        r0.h("file_in_pkg_count", String.valueOf(r16));
        if (r15 == null) goto L37;
        Integer r17 = Integer.valueOf(r15.f());
    L38:
        r0.h("load_file_total", String.valueOf(r17));
        if (r15 == null) goto L41;
        Integer r18 = Integer.valueOf(r15.d());
    L42:
        r0.h("nonMainPkg_file_count", String.valueOf(r18));
        if (com.yy.base.utils.g.e() == false) goto L60;
        if (Intrinsics.c("game_load", r10) == false) goto L60;
        if (this.k != 0) goto L53;
        GameSDK r19 = this.b;
        if (r19 == null) goto L53;
        List<String> r110 = r19.r();
        if (r110 == null) goto L53;
        j(this.d, r110);
    L53:
        long r20 = this.j - this.f;
        if (this.i > 0) goto L57;
        r1 = "hg.gameLoadResult调用应该在游戏加载进度条读完时, 文档地址 https://open.ihago.net/resourceCenter?page=intermodalGames&path=zh%2Flife%2FgameLoadResult.html";
        goto L90
    L57:
        if (r20 <= 15000) goto L90;
        r1 = "游戏加载速度太慢>15s 或未调用hg.gameLoadResult\ngame load too slow please fix " + r20 + "ms";
    L60:
        if (com.yy.base.utils.g.e() == false) goto L90;
        if (Intrinsics.c("engine_load", r10) == false) goto L90;
        GameSDK r111 = this.b;
        if (r111 == null) goto L68;
        List<String> r112 = r111.u();
        if (r112 == null) goto L68;
        final List r113 = r.U0(r112);
    L69:
        int r21 = 0;
        if (r113 != null) goto L72;
    L74:
        boolean r22 = false;
    L75:
        if (r22 == true) goto L82;
        String r23 = "游戏下载的cdn文件列表,需要调整首包:\n";
        if (r113 == null) goto L83;
        int r24 = r113.size();
    L79:
        if (r21 >= r24) goto L81;
        r23 = r23 + r21 + ':' + ((String) r113.get(r21)) + '\n';
        r21 = r21 + 1;
        goto L79
    L81:
        this.m.post(new h(this, r113));
    L83:
        GameSDK r114 = this.b;
        if (r114 == null) goto L88;
        List<String> r115 = r114.r();
        if (r115 == null) goto L88;
        r2 = new ArrayList(r115);
    L88:
        this.o = r2;
        r1 = r23;
        goto L90
    L82:
        r23 = null;
        goto L83
    L72:
        if (r113.size() != 0) goto L74;
        r22 = true;
    L68:
        r113 = null;
        goto L69
    L41:
        r18 = null;
        goto L42
    L37:
        r17 = null;
        goto L38
    L33:
        r16 = null;
        goto L34
    L29:
        r9 = null;
        goto L30
    L25:
        r8 = null;
        goto L26
    L21:
        r7 = null;
        goto L22
    L17:
        r6 = null;
        goto L18
    L14:
        r15 = null;
    L90:
        if (Intrinsics.c("engine_load", r10) == false) goto L92;
        com.yy.hiyo.game.framework.report.h.n(r0);
    L92:
        return r1;
    L8:
        r13 = null;
        goto L10
    }

    private static final void h(i r2, List r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$it");
        r2.i(r2.d, r2.n, r3);
    }

    private final void i(String r3, String r4, List<String> r5) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("gameName", r3);
        r0.put("packId", Integer.parseInt(r4));
        r0.put("cdnFileList", new JSONArray(r5));
        Request.a<s1> r6 = new b().url(this.l + "/api/v1/frontPackages/reportCDNFile");
        com.hiyo.grace.d.a r7 = com.hiyo.grace.d.a;
        k0 r8 = k0.e.b("application/json; charset=utf-8");
        String r1 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "postJson.toString()");
        com.yy.base.okhttp.g.r().S(r6.post(r7.c(r8, r1)).addHeader(j0.e(new Pair("X-Hago-Token", "type=client;expireAt=4729478900;user=9000119;secret=1;sign=b62f36bf970b42dd3b0408859010e0508a02f5a7"))).group(BizScenc.HTTP_SERVICE).build()).enqueue(new a(this));
    }

    private final void j(String r7, List<String> r8) {
        if (this.o != null) goto L5;
    L17:
        com.yy.base.logger.m.d(this.a, "reportFrontSeqfiles engineFileList is null", new Object[0]);
        return;
    L5:
        if (this.c == null) goto L17;
        k0.e.b("application/json; charset=utf-8");
        JSONObject r0 = com.yy.base.utils.json.a.e();
        JSONObject r3 = com.yy.base.utils.json.a.e();
        r3.put("kind", "FrontSeqfile");
        r3.put("apiVersion", "api/v1");
        r3.put("spec", r0);
        r0.put("gameName", r7);
        r0.put("sourceType", 1);
        GameInfo r9 = this.c;
        if (r9 == null) goto L10;
        r0.put("language", com.yy.hiyo.game.framework.engine.b.d(r9));
    L10:
        r0.put("countryCode", com.yy.appbase.account.b.w());
        r0.put("fileList", new JSONArray(r8));     // Catch: ConcurrentModificationException -> L13
    L15:
        r0.put("engineFileList", new JSONArray(this.o));
        Request.a<s1> r10 = new d().url(this.l + "/api/v1/frontSeqfiles");
        com.hiyo.grace.d.a r11 = com.hiyo.grace.d.a;
        k0 r1 = k0.e.b("application/json; charset=utf-8");
        String r2 = r3.toString();
        Intrinsics.checkNotNullExpressionValue(r2, "allJson.toString()");
        com.yy.base.okhttp.g.r().S(r10.post(r11.c(r1, r2)).addHeader(j0.e(new Pair("X-Hago-Token", "type=client;expireAt=4729478900;user=9000119;secret=1;sign=b62f36bf970b42dd3b0408859010e0508a02f5a7"))).group(BizScenc.HTTP_SERVICE).build()).enqueue(new c(this));
        return;
    L13:
        e = move-exception;
        com.yy.base.logger.m.d(this.a, e.toString(), new Object[0]);
        goto L15
    }

    public final void c(int r3) {
        this.i = System.currentTimeMillis();
        this.h = r3;
        g("engine_load", "end");
    }

    @Nullable
    public final String d(int r3) {
        this.j = System.currentTimeMillis();
        this.k = r3;
        return g("game_load", "end");
    }

    @NotNull
    public final String e() {
        return this.a;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "resourceHost");
        this.l = r2;
    }

    public final void k(@Nullable GameInfo r1) {
        this.c = r1;
    }

    public final void l(@Nullable GameSDK r1) {
        this.b = r1;
    }

    public final void m(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        Intrinsics.checkNotNullParameter(r4, "version");
        this.e = System.currentTimeMillis();
        this.d = r3;
        this.n = r4;
    }

    public final void n(int r3) {
        this.f = System.currentTimeMillis();
        this.g = r3;
    }
}
