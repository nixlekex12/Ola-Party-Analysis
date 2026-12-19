package com.yy.hiyo.match_game;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import biz.SourceEntry;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.ac;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.x1;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.match_game.base.bean.MatchGameItemBean;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class MatchGameWindow extends LifecycleWindow2 implements com.yy.appbase.room.b {

    @NotNull
    public static final a L = null;
    private int A;
    private boolean B;

    @Nullable
    private MatchGameItemBean C;

    @NotNull
    private Map<String, String> D;
    private final long E;

    @NotNull
    private final kotlin.j F;

    @NotNull
    private final Runnable G;

    @NotNull
    private final Runnable H;

    @NotNull
    private final c I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NotNull
    private final d f990J;

    @NotNull
    private final b K;

    @Nullable
    private final String f;

    @NotNull
    private final List<MatchGameItemBean> g;

    @NotNull
    private final com.yy.hiyo.match_game.e h;
    private final int i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final kotlin.j k;

    @Nullable
    private ViewGroup l;

    @Nullable
    private YYImageView m;

    @Nullable
    private SVGAImageView n;

    @Nullable
    private Group o;

    @Nullable
    private Group p;

    @Nullable
    private Group q;

    @Nullable
    private YYImageView r;

    @Nullable
    private YYTextView s;

    @Nullable
    private YYTextView t;

    @Nullable
    private YYImageView u;

    @Nullable
    private YYTextView v;

    @Nullable
    private YYTextView w;

    @Nullable
    private YYTextView x;

    @Nullable
    private String y;

    @Nullable
    private String z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements EnterParam.d {
        final /* synthetic */ MatchGameWindow a;

        b(MatchGameWindow r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(MatchGameWindow r0) {
            b(r0);
        }

        private static final void b(MatchGameWindow r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            MatchGameWindow.gd(r1).onBack();
        }

        @Override // com.yy.hiyo.channel.base.EnterParam.d
        public void onError(int r1, @Nullable String r2) {
        }

        @Override // com.yy.hiyo.channel.base.EnterParam.d
        public void onSuccess() {
            final MatchGameWindow r0 = this.a;
            com.yy.base.taskexecutor.u.X(new k(r0), 1500);
        }
    }

    public static final class c implements com.yy.hiyo.match_game.base.service.c {
        final /* synthetic */ MatchGameWindow a;

        c(MatchGameWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.match_game.base.service.c
        public void a(@NotNull MatchGameItemBean r3, @NotNull Map<String, String> r4) {
            Intrinsics.checkNotNullParameter(r3, "gameInfo");
            Intrinsics.checkNotNullParameter(r4, "params");
            MatchGameWindow.pd(this.a, null);
            MatchGameWindow.id(this.a, r3);
            MatchGameWindow.kd(this.a, r4);
            d1.y("key_last_match_game_id", r3.getGid());
            MatchGameWindow.qd(this.a, r3, r4);
        }

        @Override // com.yy.hiyo.match_game.base.service.c
        public void g() {
            if (MatchGameWindow.Mc(this.a) != null) goto L5;
        L13:
            MatchGameWindow.gd(this.a).onBack();
            return;
        L5:
            if (MatchGameWindow.hd(this.a) == true) goto L13;
            if (MatchGameWindow.Vc(this.a) == true) goto L15;
            MatchGameWindow r0 = this.a;
            MatchGameItemBean r1 = MatchGameWindow.Mc(r0);
            Intrinsics.e(r1);
            Map r2 = MatchGameWindow.Nc(this.a);
            if (r2 != null) goto L12;
            r2 = j0.h();
        L12:
            MatchGameWindow.qd(r0, r1, r2);
            return;
        }

        @Override // com.yy.hiyo.match_game.base.service.c
        public void h() {
        }
    }

    public static final class d implements com.yy.hiyo.channel.secretcall.c {
        final /* synthetic */ MatchGameWindow a;
        final /* synthetic */ Context b;

        d(MatchGameWindow r1, Context r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.secretcall.c
        public void a() {
            if (MatchGameWindow.Vc(this.a) == false) goto L28;
            com.yy.base.taskexecutor.u.Y(MatchGameWindow.Sc(this.a));
            Group r0 = MatchGameWindow.ad(this.a);
            if (r0 == null) goto L7;
            com.yy.weight.extensions.k.E(r0);
        L7:
            Group r1 = MatchGameWindow.Yc(this.a);
            if (r1 == null) goto L10;
            com.yy.weight.extensions.k.E(r1);
        L10:
            Group r2 = MatchGameWindow.Tc(this.a);
            if (r2 == null) goto L13;
            com.yy.weight.extensions.k.Y(r2);
        L13:
            YYImageView r3 = MatchGameWindow.Oc(this.a);
            if (r3 == null) goto L16;
            r3.setImageResource(R.drawable.bg_match_game_success);
        L16:
            YYTextView r4 = MatchGameWindow.cd(this.a);
            if (r4 == null) goto L20;
            r4.setText("- " + this.b.getString(R.string.title_match_success) + " -");
        L20:
            YYTextView r5 = MatchGameWindow.dd(this.a);
            if (r5 == null) goto L23;
            r5.setText(R.string.tips_match_success);
        L23:
            YYTextView r6 = MatchGameWindow.ed(this.a);
            if (r6 == null) goto L26;
            com.yy.weight.extensions.k.E(r6);
        L26:
            MatchGameWindow.bd(this.a).start();
            MatchGameWindow.Uc(this.a).wn();
            MatchGameWindow.gd(this.a).onBack();
            return;
        }
    }

    public static final class e implements com.yy.hiyo.match_game.base.service.b {
        final /* synthetic */ MatchGameWindow a;

        e(MatchGameWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.match_game.base.service.b
        public void onFailed(int r1, @Nullable String r2) {
            MatchGameWindow.od(this.a, r1);
        }

        @Override // com.yy.hiyo.match_game.base.service.b
        public void onSuccess(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "cid");
            MatchGameWindow.pd(this.a, r2);
        }
    }

    static {
        L = new a(null);
    }

    public MatchGameWindow(@NotNull final Context r3, @Nullable String r4, @NotNull List<MatchGameItemBean> r5, @NotNull com.yy.hiyo.match_game.e r6, int r7) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r5, "games");
        Intrinsics.checkNotNullParameter(r6, "uiCallBack");
        super(r3, r6, "MatchGameWindow");
        this.f = r4;
        this.g = r5;
        this.h = r6;
        this.i = r7;
        LazyThreadSafetyMode r8 = LazyThreadSafetyMode.NONE;
        this.j = kotlin.k.a(r8, new MatchGameWindow$matchPanel$2(this, r3));
        this.k = kotlin.k.a(r8, MatchGameWindow$matchService$2.INSTANCE);
        this.D = j0.h();
        this.E = ac.b.b();
        this.F = kotlin.k.a(r8, new MatchGameWindow$matchingResultAnimation$2(this));
        this.G = new f(this);
        this.H = new g(this, r3);
        c r9 = new c(this);
        this.I = r9;
        this.f990J = new d(this, r3);
        LayoutInflater.from(r3).inflate(R.layout.window_match_game, getBaseLayer(), true);
        this.l = (ViewGroup) findViewById(R.id.container);
        this.m = (YYImageView) findViewById(R.id.iv_back);
        this.n = (SVGAImageView) findViewById(R.id.iv_svga);
        this.o = (Group) findViewById(R.id.matching_group);
        this.q = (Group) findViewById(R.id.matching_game_group);
        this.p = (Group) findViewById(R.id.match_result_group);
        this.r = (YYImageView) findViewById(R.id.iv_game_cover);
        this.s = (YYTextView) findViewById(R.id.tv_matching_game);
        this.u = (YYImageView) findViewById(R.id.iv_match_result);
        this.v = (YYTextView) findViewById(R.id.tv_match_result);
        this.w = (YYTextView) findViewById(R.id.tv_match_result_tips);
        this.t = (YYTextView) findViewById(R.id.matching_tips);
        this.x = (YYTextView) findViewById(R.id.tv_retry);
        YYImageView r10 = this.m;
        if (r10 == null) goto L5;
        r10.setOnClickListener(new h(this));
    L5:
        YYTextView r11 = this.x;
        if (r11 == null) goto L8;
        r11.setOnClickListener(new i(this));
    L8:
        YYTextView r12 = this.s;
        if (r12 == null) goto L11;
        r12.setOnClickListener(new j(this));
    L11:
        getMatchPanel().setCallback$match_game_release(r9);
        if (CommonExtensionsKt.k(r4) == true) goto L14;
    L38:
        getMatchPanel().q0(this);
    L39:
        this.K = new b(this);
        return;
    L14:
        if (Intrinsics.c(r4, "secretcall") == true) goto L38;
        Iterator<T> r13 = r5.iterator();
    L17:
        if (r13.hasNext() == false) goto L21;
        Object r14 = r13.next();
        if (Intrinsics.c(((MatchGameItemBean) r14).getGid(), this.f) == false) goto L17;
    L22:
        MatchGameItemBean r15 = (MatchGameItemBean) r14;
        this.C = r15;
        if (r15 == null) goto L38;
        if (r15 == null) goto L27;
        r15.setSelected(true);
    L27:
        GameInfo r16 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getVoiceRoomGameInfoByGid(this.f);
        if (r16 == null) goto L37;
        MatchGameItemBean r17 = this.C;
        if (r17 == null) goto L33;
        r17.setName(r16.getGname());
    L33:
        MatchGameItemBean r18 = this.C;
        if (r18 == null) goto L37;
        r18.setCoverUrl(r16.getIconUrl());
    L37:
        MatchGameItemBean r19 = this.C;
        Intrinsics.e(r19);
        xd(r19, j0.h());
        goto L39
    L21:
        r14 = null;
        goto L22
    }

    public static /* synthetic */ void Ac(MatchGameWindow r0, Context r1) {
        vd(r0, r1);
    }

    public static /* synthetic */ void Bc(MatchGameWindow r0, View r1) {
        Jc(r0, r1);
    }

    private final void Bd() {
        String r0 = this.z;
        if (r0 == null) goto L6;
        getMatchService().zL(r0, this.f990J);
        this.z = null;
        return;
    }

    public static /* synthetic */ void Cc(MatchGameWindow r0, View r1) {
        Ic(r0, r1);
    }

    public static /* synthetic */ void Ec(MatchGameWindow r0) {
        sd(r0);
    }

    private static final void Fc(MatchGameWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.h.onBack();
    }

    private static final void Ic(MatchGameWindow r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        MatchGameItemBean r3 = r1.C;
        if (r3 == null) goto L5;
        Intrinsics.e(r3);
        r1.xd(r3, r1.D);
    L5:
        YYTextView r4 = r1.x;
        if (r4 == null) goto L9;
        com.yy.weight.extensions.k.E(r4);
        return;
    }

    private static final void Jc(MatchGameWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Bd();
        r0.B = false;
        r0.getMatchPanel().q0(r0);
        SVGAImageView r2 = r0.n;
        if (r2 == null) goto L5;
        r2.I();
    L5:
        com.yy.base.taskexecutor.u.Y(r0.H);
        com.yy.base.taskexecutor.u.Y(r0.G);
        MatchGameItemBean r3 = r0.C;
        if (r3 == null) goto L11;
        String r4 = r3.getGid();
        if (r4 == null) goto L12;
        com.yy.hiyo.match_game.d.a.d(r4);
        return;
    L12:
        return;
    }

    public static final /* synthetic */ ViewGroup Kc(MatchGameWindow r0) {
        return r0.l;
    }

    public static final /* synthetic */ MatchGameItemBean Mc(MatchGameWindow r0) {
        return r0.C;
    }

    public static final /* synthetic */ Map Nc(MatchGameWindow r0) {
        return r0.D;
    }

    public static final /* synthetic */ YYImageView Oc(MatchGameWindow r0) {
        return r0.u;
    }

    public static final /* synthetic */ Runnable Sc(MatchGameWindow r0) {
        return r0.H;
    }

    public static final /* synthetic */ Group Tc(MatchGameWindow r0) {
        return r0.p;
    }

    public static final /* synthetic */ com.yy.hiyo.match_game.base.service.a Uc(MatchGameWindow r0) {
        return r0.getMatchService();
    }

    public static final /* synthetic */ boolean Vc(MatchGameWindow r0) {
        return r0.B;
    }

    public static final /* synthetic */ Group Yc(MatchGameWindow r0) {
        return r0.q;
    }

    public static final /* synthetic */ Group ad(MatchGameWindow r0) {
        return r0.o;
    }

    public static final /* synthetic */ ValueAnimator bd(MatchGameWindow r0) {
        return r0.getMatchingResultAnimation();
    }

    public static final /* synthetic */ YYTextView cd(MatchGameWindow r0) {
        return r0.v;
    }

    public static final /* synthetic */ YYTextView dd(MatchGameWindow r0) {
        return r0.w;
    }

    public static final /* synthetic */ YYTextView ed(MatchGameWindow r0) {
        return r0.x;
    }

    public static final /* synthetic */ com.yy.hiyo.match_game.e gd(MatchGameWindow r0) {
        return r0.h;
    }

    private final PlayMatchPanel getMatchPanel() {
        return (PlayMatchPanel) this.j.getValue();
    }

    private final com.yy.hiyo.match_game.base.service.a getMatchService() {
        return (com.yy.hiyo.match_game.base.service.a) this.k.getValue();
    }

    private final ValueAnimator getMatchingResultAnimation() {
        return (ValueAnimator) this.F.getValue();
    }

    public static final /* synthetic */ boolean hd(MatchGameWindow r0) {
        return r0.wd();
    }

    public static final /* synthetic */ void id(MatchGameWindow r0, MatchGameItemBean r1) {
        r0.C = r1;
    }

    public static final /* synthetic */ void kd(MatchGameWindow r0, Map r1) {
        r0.D = r1;
    }

    public static final /* synthetic */ void od(MatchGameWindow r0, int r1) {
        r0.A = r1;
    }

    public static final /* synthetic */ void pd(MatchGameWindow r0, String r1) {
        r0.y = r1;
    }

    public static final /* synthetic */ void qd(MatchGameWindow r0, MatchGameItemBean r1, Map r2) {
        r0.xd(r1, r2);
    }

    private final void rd(String r17) {
        boolean r1 = Intrinsics.c(this.D.get("get_seat"), "1");
        if (this.i != 2) goto L5;
        EntryInfo r2 = new EntryInfo(FirstEntType.INSIDE_CHANNEL, "16", null, 4, null);
    L6:
        EnterParam.b r3 = EnterParam.of(r17);
        if (r1 == false) goto L9;
        SourceEntry r4 = SourceEntry.SE_MATCH_ONE_KEY_MIC;
    L10:
        EnterParam r5 = r3.Z(r4.getValue()).a0(r2).W(this.K).V();
        Message r6 = Message.obtain();
        r6.what = com.yy.appbase.a.d.f;
        r6.obj = r5;
        com.yy.framework.core.v.r().v(r6);
        return;
    L9:
        r4 = SourceEntry.SOURCE_ENTRY_NONE;
        goto L10
    L5:
        r2 = new EntryInfo(FirstEntType.MATCH_GAME, null, null, 6, null);
        goto L6
    }

    private static final void sd(MatchGameWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        String r0 = r1.y;
        if (r0 == null) goto L6;
        r1.rd(r0);
        return;
    }

    private static final void vd(MatchGameWindow r11, Context r12) {
        Intrinsics.checkNotNullParameter(r11, "this$0");
        Intrinsics.checkNotNullParameter(r12, "$context");
        if (r11.B == false) goto L101;
        Group r0 = r11.o;
        if (r0 == null) goto L7;
        com.yy.weight.extensions.k.E(r0);
    L7:
        Group r1 = r11.q;
        if (r1 == null) goto L10;
        com.yy.weight.extensions.k.E(r1);
    L10:
        Group r2 = r11.p;
        if (r2 == null) goto L13;
        com.yy.weight.extensions.k.Y(r2);
    L13:
        boolean r3 = r11.wd();
        String r4 = "2";
        int r5 = R.string.tips_match_fail;
        if (r3 == false) goto L36;
        r11.Bd();
        YYImageView r6 = r11.u;
        if (r6 == null) goto L18;
        r6.setImageResource(R.drawable.bg_match_fail);
    L18:
        YYTextView r7 = r11.v;
        if (r7 == null) goto L22;
        r7.setText("- " + r12.getString(R.string.title_match_fail) + " -");
    L22:
        YYTextView r13 = r11.w;
        if (r13 != null) goto L25;
    L29:
        com.yy.hiyo.match_game.d r14 = com.yy.hiyo.match_game.d.a;
        if (r11.A == 0) goto L33;
        r4 = "3";
    L33:
        r14.f(r4, r11.i);
        YYTextView r15 = r11.x;
        if (r15 == null) goto L100;
        com.yy.weight.extensions.k.Y(r15);
    L100:
        r11.getMatchingResultAnimation().start();
        goto L101
    L25:
        if (r11.A == 0) goto L28;
        r5 = R.string.tips_match_error;
    L28:
        r13.setText(r5);
        goto L29
    L36:
        String r8 = r11.y;
        boolean r10 = true;
        if (r8 != null) goto L39;
    L42:
        boolean r9 = true;
    L43:
        if (r9 == false) goto L86;
        YYImageView r16 = r11.u;
        if (r16 == null) goto L47;
        r16.setImageResource(R.drawable.bg_match_fail);
    L47:
        YYTextView r17 = r11.v;
        if (r17 == null) goto L51;
        r17.setText("- " + r12.getString(R.string.title_match_fail) + " -");
    L51:
        YYTextView r18 = r11.w;
        if (r18 != null) goto L54;
    L68:
        YYTextView r19 = r11.x;
        if (r19 == null) goto L71;
        com.yy.weight.extensions.k.Y(r19);
    L71:
        com.yy.hiyo.match_game.d r110 = com.yy.hiyo.match_game.d.a;
        if (r11.A == 8) goto L85;
        String r20 = r11.y;
        if (r20 != null) goto L76;
    L81:
        r10 = false;
    L82:
        if (r10 == true) goto L85;
        r4 = "3";
        goto L85
    L76:
        if (r20.length() != 0) goto L78;
        boolean r21 = true;
    L79:
        if (r21 != true) goto L81;
    L78:
        r21 = false;
    L85:
        r110.f(r4, r11.i);
        goto L100
    L54:
        if (r11.A == 8) goto L67;
        String r22 = r11.y;
        if (r22 != null) goto L58;
    L63:
        boolean r23 = false;
    L64:
        if (r23 == true) goto L67;
        r5 = R.string.tips_match_error;
        goto L67
    L58:
        if (r22.length() != 0) goto L60;
        boolean r24 = true;
    L61:
        if (r24 != true) goto L63;
        r23 = true;
        goto L64
    L60:
        r24 = false;
    L67:
        r18.setText(r5);
        goto L68
    L86:
        YYImageView r25 = r11.u;
        if (r25 == null) goto L89;
        r25.setImageResource(R.drawable.bg_match_game_success);
    L89:
        YYTextView r26 = r11.v;
        if (r26 == null) goto L93;
        r26.setText("- " + r12.getString(R.string.title_match_success) + " -");
    L93:
        YYTextView r111 = r11.w;
        if (r111 == null) goto L96;
        r111.setText(R.string.tips_match_success);
    L96:
        YYTextView r112 = r11.x;
        if (r112 == null) goto L99;
        com.yy.weight.extensions.k.E(r112);
    L99:
        com.yy.hiyo.match_game.d.a.f("1", r11.i);
        com.yy.base.taskexecutor.u.X(r11.G, 1500);
        goto L100
    L39:
        if (r8.length() == 0) goto L42;
        r9 = false;
    L101:
        r11.B = false;
        SVGAImageView r113 = r11.n;
        if (r113 == null) goto L105;
        r113.I();
        return;
    }

    private final boolean wd() {
        MatchGameItemBean r0 = this.C;
        if (r0 == null) goto L5;
        String r1 = r0.getGid();
    L7:
        return Intrinsics.c(r1, "secretcall");
    L5:
        r1 = null;
        goto L7
    }

    public static /* synthetic */ void xc(MatchGameWindow r0, View r1) {
        Fc(r0, r1);
    }

    private final void xd(MatchGameItemBean r8, Map<String, String> r9) {
        com.yy.base.logger.m.l("MatchGameWindow", "start match " + r8.getGid(), new Object[0]);
        if (wd() == false) goto L6;
        zd();
        this.h.onBack();
        return;
    L6:
        YYTextView r0 = this.t;
        if (r0 == null) goto L10;
        r0.setText(getContext().getString(R.string.tips_matching, new Object[]{r8.getName()}));
    L10:
        this.B = true;
        Group r1 = this.q;
        if (r1 == null) goto L13;
        com.yy.weight.extensions.k.Y(r1);
    L13:
        String r2 = r8.getGid();
        if (r2 == null) goto L16;
        com.yy.hiyo.match_game.d.a.e(r2);
    L16:
        d1.u("key_match_game_has_matched", true);
        Group r3 = this.o;
        if (r3 == null) goto L19;
        com.yy.weight.extensions.k.Y(r3);
    L19:
        com.yy.hiyo.match_game.d.a.c();
        Group r4 = this.p;
        if (r4 == null) goto L22;
        com.yy.weight.extensions.k.E(r4);
    L22:
        com.yy.base.taskexecutor.u.Y(this.H);
        com.yy.base.taskexecutor.u.Y(this.G);
        com.yy.base.taskexecutor.u.X(this.H, this.E);
        com.yy.base.imageloader.g.R(this.r, r8.getCoverUrl() + x1.s(75), R.drawable.icon_img1_default);
        YYTextView r5 = this.s;
        if (r5 == null) goto L26;
        r5.setText(r8.getName());
    L26:
        yd(r8, r9);
        DyResLoader r10 = DyResLoader.a;
        SVGAImageView r11 = this.n;
        com.yy.hiyo.dyres.inner.d r6 = com.yy.hiyo.match_game.a.a;
        Intrinsics.checkNotNullExpressionValue(r6, "bg_matching");
        r10.m(r11, r6, true);
    }

    private final void yd(MatchGameItemBean r3, Map<String, String> r4) {
        String r0 = this.y;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        this.A = 0;
        com.yy.hiyo.match_game.base.service.a r2 = getMatchService();
        String r5 = r3.getGid();
        Intrinsics.e(r5);
        r2.Pl(r5, r4, new e(this));
        return;
    L12:
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    private final void zd() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.p.a;
        com.yy.framework.core.v.r().v(r0);
        y r1 = y.a(a0.f0);
        r1.b = "secretcall";
        z.i().l(r1);
    }

    @Nullable
    public final String getDefaultGid() {
        return this.f;
    }

    public final int getFrom() {
        return this.i;
    }

    @NotNull
    public final List<MatchGameItemBean> getGames() {
        return this.g;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onDestroy() {
        super.onDestroy();
        com.yy.base.taskexecutor.u.Y(this.H);
        com.yy.base.taskexecutor.u.Y(this.G);
        Bd();
    }

    @Override // com.yy.appbase.room.b
    public boolean s7() {
        return true;
    }
}
