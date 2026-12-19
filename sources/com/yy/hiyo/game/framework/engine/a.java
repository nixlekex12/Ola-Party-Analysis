package com.yy.hiyo.game.framework.engine;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.CoCosSdkConfig;
import com.yy.appbase.unifyconfig.config.CoCosSdkConfigData;
import com.yy.appbase.unifyconfig.config.xd;
import com.yy.base.utils.d1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    @NotNull
    public static final C1830a y = null;

    @NotNull
    private String a;

    @NotNull
    private String b;

    @NotNull
    private String c;

    @NotNull
    private String[] d;

    @NotNull
    private String e;
    private int f;
    private int g;

    @NotNull
    private String h;

    @NotNull
    private String i;

    @NotNull
    private String j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private int r;
    private boolean s;

    @NotNull
    private String t;
    private int u;
    private boolean v;
    private boolean w;
    private boolean x;

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.engine.a$a, reason: collision with other inner class name */
    public static final class C1830a {
        private C1830a() {
        }

        public /* synthetic */ C1830a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        y = new C1830a(null);
    }

    public a() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = new String[0];
        this.e = "";
        this.f = 1;
        this.g = 1;
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = true;
        this.p = true;
        this.t = "luaEngine";
        this.u = 3;
    }

    public final void A(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void B(boolean r1) {
        this.m = r1;
    }

    public final void C(boolean r1) {
        this.p = r1;
    }

    public final void D(boolean r1) {
        this.k = r1;
    }

    public final void E(boolean r1) {
        this.o = r1;
    }

    public final void F(boolean r1) {
        this.s = r1;
    }

    @NotNull
    public final Map<String, Object> a() {
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put("gamePath", this.b);
        r0.put("pkgList", this.d);
        return r0;
    }

    public final int b() {
        return this.f;
    }

    @NotNull
    public final String c() {
        return this.t;
    }

    public final int d() {
        return this.g;
    }

    @NotNull
    public final String e() {
        return this.a;
    }

    @NotNull
    public final Map<String, Object> f() {
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put("gameUrl", this.c);
        r0.put("pkgList", this.d);
        r0.put("gameName", this.a);
        r0.put("language", this.e);
        r0.put("sharedWritableDir", this.h);
        r0.put("gameWritablePath", this.i);
        r0.put("gameCacheDir", this.j);
        r0.put("appName", "olaparty");
        r0.put("useTextureView", Boolean.valueOf(this.o));
        r0.put("engineType", this.t);
        r0.put("logLevel", Integer.valueOf(this.r));
        r0.put("transparentGLSurfaceView", Boolean.valueOf(this.m));
        Object r2 = null;
        if (Intrinsics.c(this.t, "unityEngine") == false) goto L14;
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.UNITY_RUNTIME_CONFIG);
        if (r1 == null) goto L7;
        r2 = r1.mConfigContent;
    L7:
        if (r2 != null) goto L9;
        r2 = "{}";
    L9:
        r0.put("runtimeConfig", r2);
        r0.put("svZOrderOnTop", Boolean.valueOf(this.v));
        r0.put("svZOrderOverlay", Boolean.valueOf(this.w));
        r0.put("useGlobalGameView", Boolean.valueOf(d1.g("unity_use_global_game_view", false)));
        r0.put("prefStatisticEnable", Boolean.valueOf(d1.g("unity_fps_statistic_switch", false)));
        r0.put("remove_texture_switch", Boolean.valueOf(d1.g("remove_texture_when_pause", false)));
        if (com.yy.base.utils.g.e() == true) goto L12;
    L45:
        r0.put("auto_restart", Boolean.valueOf(d1.g("game_process_auto_restart", false)));
        return r0;
    L12:
        if (d1.g("key_3dgame_editor_proxy_switch", false) == false) goto L45;
        Object r3 = d1.o("key_3dgame_editor_proxy_port");
        Intrinsics.checkNotNullExpressionValue(r3, "getStringValue(SettingFl…3DGAME_EDITOR_PROXY_PORT)");
        String r4 = "UnityEditorProxyPort";
    L44:
        r0.put(r4, r3);
        goto L45
    L14:
        r0.put("useAudioFocus", Boolean.valueOf(this.p));
        r0.put("fixLuaWebSocket", Boolean.valueOf(this.k));
        r0.put("horizontalScreen", Boolean.valueOf(this.l));
        r0.put("gameMode", Integer.valueOf(this.f));
        r0.put("isWaitInWork", Boolean.valueOf(d1.g("yyrt_is_wait_in_work", false)));
        r0.put("useWebAudio", Boolean.valueOf(d1.g("key_game_web_audio_debug", false)));
        r0.put("separateThread", Boolean.valueOf(this.n));
        r0.put("hideVirtualButtonWhenOnResume", Boolean.FALSE);
        com.yy.appbase.unifyconfig.config.a r5 = UnifyConfig.INSTANCE.getConfigData(BssCode.COCOS_SDK);
        if ((r5 instanceof CoCosSdkConfig) == false) goto L17;
        CoCosSdkConfig r6 = (CoCosSdkConfig) r5;
    L18:
        if (r6 == null) goto L20;
        CoCosSdkConfigData r7 = r6.getConfigData();
    L21:
        int r8 = 60;
        if (r7 == null) goto L43;
        List<xd> r9 = r7.getGamePrefConfigItems();
        if (r9 == null) goto L33;
        Iterator<T> r10 = r9.iterator();
    L27:
        if (r10.hasNext() == false) goto L31;
        Object r11 = r10.next();
        if (Intrinsics.c(((xd) r11).d(), this.a) == false) goto L27;
        r2 = r11;
    L31:
        xd r12 = (xd) r2;
        if (r12 == null) goto L33;
    L34:
        if (r12 == null) goto L43;
        if (com.yy.base.g.a() != 1) goto L40;
        int r13 = r12.b();
    L38:
        r8 = r13;
        goto L43
    L40:
        if (com.yy.base.g.a() != 2) goto L42;
        r13 = r12.c();
        goto L38
    L42:
        r13 = r12.a();
    L33:
        r12 = r7.getDefaultPrefConfig();
    L43:
        r0.put("fpsLimit", Integer.valueOf(r8));
        r3 = Boolean.valueOf(d1.g("key_game_fix_file_hash_conflict", true));
        r4 = "fixFileHashConflict";
        goto L44
    L20:
        r7 = null;
        goto L21
    L17:
        r6 = null;
        goto L18
    }

    public final boolean g() {
        return this.k;
    }

    public final boolean h() {
        return this.v;
    }

    public final void i(boolean r1) {
        this.x = r1;
    }

    public final void j(int r1) {
        this.f = r1;
    }

    public final void k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.t = r2;
    }

    public final void l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    public final void m(int r1) {
        this.g = r1;
    }

    public final void n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void o(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void p(int r1) {
        this.u = r1;
    }

    public final void q(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void r(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void s(boolean r1) {
        this.q = r1;
    }

    public final void t(boolean r1) {
        this.l = r1;
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("进入游戏参数(gameName='");
        r0.append(this.a);
        r0.append("'\ngamePath='");
        r0.append(this.b);
        r0.append("'\n, gameUrl='");
        r0.append(this.c);
        r0.append("'\n, pkgList=");
        String r1 = Arrays.toString(this.d);
        Intrinsics.checkNotNullExpressionValue(r1, "toString(this)");
        r0.append(r1);
        r0.append(",\n lang='");
        r0.append(this.e);
        r0.append("',\n gameType=");
        r0.append(this.u);
        r0.append(", \n gameMode=");
        r0.append(this.f);
        r0.append(",\n sharedWritableDir='");
        r0.append(this.h);
        r0.append("', \ngameWritablePath='");
        r0.append(this.i);
        r0.append("', \ngameCacheDir='");
        r0.append(this.j);
        r0.append("', \nuseFixLuaWebSocket=");
        r0.append(this.k);
        r0.append(", \nhorizontalScreen=");
        r0.append(this.l);
        r0.append(", \nisTrans=");
        r0.append(this.m);
        r0.append(", \nisSeparateThread=");
        r0.append(this.n);
        r0.append(",\nisUseTextureView=");
        r0.append(this.o);
        r0.append(", \nisUseAudioFocus=");
        r0.append(this.p);
        r0.append(",\nhideVirtualButton=");
        r0.append(this.q);
        r0.append(",\nmLogLevel=");
        r0.append(this.r);
        r0.append(", \nisUserWebAudio=");
        r0.append(this.s);
        r0.append(")\n");
        return r0.toString();
    }

    public final void u(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public final void v(int r1) {
        this.r = r1;
    }

    public final void w(boolean r1) {
        this.w = r1;
    }

    public final void x(boolean r1) {
        this.v = r1;
    }

    public final void y(@NotNull String[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void z(boolean r1) {
        this.n = r1;
    }
}
