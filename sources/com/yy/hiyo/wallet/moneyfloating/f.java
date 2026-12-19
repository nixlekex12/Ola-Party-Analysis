package com.yy.hiyo.wallet.moneyfloating;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.q;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.floatplay.FloatPlayType;
import com.yy.hiyo.wallet.base.floatplay.PlayState;
import com.yy.hiyo.wallet.base.w;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.webwindow.IWebUi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import net.ihago.money.api.floatingwindow.CountDownItem;
import net.ihago.money.api.floatingwindow.EBodyType;
import net.ihago.money.api.floatingwindow.EOriginType;
import net.ihago.money.api.floatingwindow.FloatingWindowUri;
import net.ihago.money.api.floatingwindow.MoneyFloatingWindowNotify;
import net.ihago.money.api.floatingwindow.MsgItem;
import net.ihago.money.api.floatingwindow.MsgText;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class f extends k {

    @NotNull
    public static final a m = null;

    @Nullable
    private MoneyFloatingView a;

    @Nullable
    private MoneyFloatingViewNew b;

    @Nullable
    private MoneyMiniView c;

    @Nullable
    private com.yy.framework.core.ui.f d;

    @Nullable
    private com.yy.hiyo.wallet.moneyfloating.b f;

    @Nullable
    private DefaultWindow.a g;

    @Nullable
    private com.yy.hiyo.channel.base.bean.bean.b h;

    @NotNull
    private androidx.core.util.d<Integer, Integer> i;

    @NotNull
    private e j;

    @NotNull
    private final c k;

    @NotNull
    private final d l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final com.yy.hiyo.channel.base.bean.bean.a a(@Nullable CountDownItem r8) {
            if (r8 == null) goto L5;
            Integer r0 = r8.cur;
            Intrinsics.checkNotNullExpressionValue(r0, "cur");
            int r1 = r0.intValue();
            Integer r2 = r8.total;
            Intrinsics.checkNotNullExpressionValue(r2, "total");
            int r3 = r2.intValue();
            Integer r4 = r8.step_seconds;
            Intrinsics.checkNotNullExpressionValue(r4, "step_seconds");
            int r5 = r4.intValue();
            Integer r6 = r8.step_cnt;
            Intrinsics.checkNotNullExpressionValue(r6, "step_cnt");
            int r7 = r6.intValue();
            String r9 = r8.color;
            Intrinsics.checkNotNullExpressionValue(r9, RemoteMessageConst.Notification.COLOR);
            return new com.yy.hiyo.channel.base.bean.bean.a(r1, r3, r5, r7, r9);
        L5:
            return null;
        }

        @Nullable
        public final com.yy.hiyo.channel.base.bean.bean.b b(@Nullable MsgItem r17) {
            if (r17 == null) goto L6;
            String r1 = r17.bg_url;
            Intrinsics.checkNotNullExpressionValue(r1, "bg_url");
            int r2 = r17.body_type.getValue();
            String r3 = r17.body_url;
            Intrinsics.checkNotNullExpressionValue(r3, "body_url");
            String r4 = r17.jump_url;
            Intrinsics.checkNotNullExpressionValue(r4, "jump_url");
            a r5 = f.m;
            com.yy.hiyo.channel.base.bean.bean.a r6 = r5.a(r17.count_down);
            String r7 = r17.from_sname;
            Intrinsics.checkNotNullExpressionValue(r7, "from_sname");
            String r8 = r17.msg_id;
            Intrinsics.checkNotNullExpressionValue(r8, "msg_id");
            Integer r9 = r17.act_type;
            Intrinsics.checkNotNullExpressionValue(r9, "act_type");
            int r10 = r9.intValue();
            String r11 = r17.game_id;
            Intrinsics.checkNotNullExpressionValue(r11, "game_id");
            com.yy.hiyo.channel.base.bean.bean.c r12 = r5.c(r17.title);
            com.yy.hiyo.channel.base.bean.bean.c r13 = r5.c(r17.content);
            int r14 = r17.origin.getValue();
            String r15 = r17.room_msg;
            Intrinsics.checkNotNullExpressionValue(r15, "room_msg");
            return new com.yy.hiyo.channel.base.bean.bean.b(r1, r2, r3, r4, r6, r7, r8, r10, r11, r12, r13, r14, r15);
        L6:
            return null;
        }

        @Nullable
        public final com.yy.hiyo.channel.base.bean.bean.c c(@Nullable MsgText r4) {
            if (r4 == null) goto L6;
            String r1 = r4.text;
            Intrinsics.checkNotNullExpressionValue(r1, "text");
            String r5 = r4.color;
            Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.Notification.COLOR);
            new com.yy.hiyo.channel.base.bean.bean.c(r1, r5);
            return null;
        L6:
            return null;
        }
    }

    @SourceDebugExtension
    public static final class b implements DefaultWindow.a {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void b(AbstractWindow r1) {
            q.c(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            q.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            q.g(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void e(@Nullable DefaultWindow r4) {
            if (r4 == null) goto L31;
            f r1 = this.a;
            if (p1.k(r4.getName(), "Game") == true) goto L19;
            if (f.tO(r1, f.xO(r1)) == false) goto L19;
            if (f.uO(r1) != null) goto L12;
        L14:
            MoneyFloatingView r5 = f.vO(r1);
            if (r5 == null) goto L33;
            int r0 = 0;
        L29:
            r5.setVisibility(r0);
            return;
        L33:
            return;
        L12:
            if (f.wO(r1) == null) goto L14;
            ((com.yy.hiyo.mixmodule.base.minilist.b) r1.getServiceManager().U(com.yy.hiyo.mixmodule.base.minilist.b.class)).es(17, f.yO(r1));
            return;
        L19:
            if (f.uO(r1) != null) goto L21;
        L25:
            r5 = f.vO(r1);
            if (r5 == null) goto L34;
            r0 = 8;
            goto L29
        L34:
            return;
        L21:
            if (f.wO(r1) == null) goto L25;
            com.yy.hiyo.mixmodule.base.minilist.b r6 = (com.yy.hiyo.mixmodule.base.minilist.b) r1.getServiceManager().U(com.yy.hiyo.mixmodule.base.minilist.b.class);
            if (r6 == null) goto L25;
            r6.yJ(17);
            goto L25
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void f(DefaultWindow r1) {
            q.f(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            q.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            q.h(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void l(DefaultWindow r1) {
            q.k(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void n(DefaultWindow r1) {
            q.d(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void p(DefaultWindow r1) {
            q.b(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            q.j(this, r1);
        }
    }

    public static final class c implements com.yy.hiyo.wallet.moneyfloating.a {
        final /* synthetic */ f a;

        c(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.moneyfloating.a
        public void a(@NotNull com.yy.hiyo.channel.base.bean.bean.b r3) {
            Intrinsics.checkNotNullParameter(r3, "msgItem");
            if (r3.g() != EOriginType.EOriginTypeAct.getValue()) goto L6;
            f.CO(this.a, r3.j(), r3.a());
            return;
        L6:
            if (f.BO(this.a, r3.g()) == false) goto L10;
            f.FO(this.a, r3);
            return;
        }

        @Override // com.yy.hiyo.wallet.moneyfloating.a
        public void b(@NotNull com.yy.hiyo.channel.base.bean.bean.b r8) {
            Intrinsics.checkNotNullParameter(r8, "msgItem");
            f.EO(this.a);
            f.zO(this.a).b(r8.h(), r8.k(), r8.i(), r8.g(), r8.a());
            if (f.BO(this.a, r8.g()) == false) goto L6;
            f.JO(this.a, r8);
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.hiyo.mixmodule.base.minilist.a {
        final /* synthetic */ f a;

        d(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.mixmodule.base.minilist.a
        public void a() {
            com.yy.hiyo.channel.base.bean.bean.b r0 = f.xO(this.a);
            if (r0 == null) goto L5;
            f.zO(this.a).b(r0.h(), r0.k(), r0.i(), r0.g(), r0.a());
        L5:
            f.DO(this.a);
            f.GO(this.a, null);
            f.HO(this.a, null);
        }

        @Override // com.yy.hiyo.mixmodule.base.minilist.a
        @Nullable
        public View b() {
            return f.uO(this.a);
        }

        @Override // com.yy.hiyo.mixmodule.base.minilist.a
        @Nullable
        public View c() {
            return f.wO(this.a);
        }

        @Override // com.yy.hiyo.mixmodule.base.minilist.a
        public void onHidden() {
            f.IO(this.a);
            MoneyFloatingView r0 = f.vO(this.a);
            if (r0 == null) goto L7;
            r0.setVisibility(0);
            return;
        }

        @Override // com.yy.hiyo.mixmodule.base.minilist.a
        public void onShow() {
            f.AO(this.a);
        }
    }

    @SourceDebugExtension
    public static final class e implements com.yy.hiyo.proto.callback.f<MoneyFloatingWindowNotify> {
        final /* synthetic */ f a;

        e(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull MoneyFloatingWindowNotify r5) {
            Intrinsics.checkNotNullParameter(r5, "notify");
            FloatingWindowUri r0 = r5.uri;
            if (r0 != FloatingWindowUri.kUriReset) goto L8;
            m.l("MoneyFloatingWindowController", "kUriReset", new Object[0]);
            com.yy.hiyo.channel.base.bean.bean.b r6 = f.m.b(r5.reset_notify.item);
            if (r6 == null) goto L14;
            f.KO(this.a, r6);
            m.l("MoneyFloatingWindowController", "kUriReset %s", new Object[]{r6.toString()});
            return;
        L14:
            return;
        L8:
            if (r0 != FloatingWindowUri.kUriClose) goto L16;
            m.l("MoneyFloatingWindowController", "kUriClose", new Object[0]);
            com.yy.hiyo.channel.base.bean.bean.b r7 = f.xO(this.a);
            if (r7 == null) goto L12;
            f.JO(this.a, r7);
        L12:
            f.EO(this.a);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.floatingwindow";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((MoneyFloatingWindowNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        m = new a(null);
    }

    public f(@Nullable com.yy.framework.core.m r3) {
        super(r3);
        androidx.core.util.d<Integer, Integer> r0 = androidx.core.util.d.a(Integer.valueOf(g.a()), Integer.valueOf(g.b()));
        Intrinsics.checkNotNullExpressionValue(r0, "create(MAX_LEFT, MAX_TOP)");
        this.i = r0;
        this.j = new e(this);
        m();
        registerMessage(w.b);
        registerMessage(w.c);
        if (r3 == null) goto L5;
        com.yy.framework.core.ui.f r4 = r3.k2();
    L6:
        this.d = r4;
        LO();
        this.k = new c(this);
        this.l = new d(this);
        return;
    L5:
        r4 = null;
        goto L6
    }

    public static final /* synthetic */ void AO(f r0) {
        r0.RO();
    }

    public static final /* synthetic */ boolean BO(f r0, int r1) {
        return r0.SO(r1);
    }

    public static final /* synthetic */ void CO(f r0, String r1, int r2) {
        r0.VO(r1, r2);
    }

    public static final /* synthetic */ void DO(f r0) {
        r0.XO();
    }

    public static final /* synthetic */ void EO(f r0) {
        r0.YO();
    }

    public static final /* synthetic */ void FO(f r0, com.yy.hiyo.channel.base.bean.bean.b r1) {
        r0.ZO(r1);
    }

    public static final /* synthetic */ void GO(f r0, MoneyMiniView r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void HO(f r0, MoneyFloatingViewNew r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void IO(f r0) {
        r0.cP();
    }

    public static final /* synthetic */ void JO(f r0, com.yy.hiyo.channel.base.bean.bean.b r1) {
        r0.eP(r1);
    }

    public static final /* synthetic */ void KO(f r0, com.yy.hiyo.channel.base.bean.bean.b r1) {
        r0.fP(r1);
    }

    private final void LO() {
        b r0 = new b(this);
        this.g = r0;
        DefaultWindow.addGlobalMonitor(r0);
    }

    private final boolean MO(com.yy.hiyo.channel.base.bean.bean.b r5) {
        if (r5 != null) goto L6;
    L4:
        boolean r6 = false;
    L13:
        m.l("MoneyFloatingWindowController", "canShowFloatView show: %b", new Object[]{Boolean.valueOf(r6)});
        return r6;
    L6:
        if (r5.g() != EOriginType.EOriginTypeAct.getValue()) goto L11;
        AbstractWindow r7 = getCurrentWindow();
        Intrinsics.checkNotNullExpressionValue(r7, "currentWindow");
        if (NO(r7) == true) goto L4;
        r6 = true;
        goto L13
    L11:
        if (SO(r5.g()) == false) goto L4;
        r6 = TO(r5);
        goto L13
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean NO(AbstractWindow r6) {
        if ((r6 instanceof IWebUi) == false) goto L20;
        com.yy.hiyo.channel.base.bean.bean.b r0 = this.h;
        if (r0 == null) goto L20;
        IWebUi r7 = (IWebUi) r6;
        WebEnvSettings r2 = r7.getWebEnvSettings();
        if (r2 != null) goto L9;
    L11:
        boolean r3 = false;
    L12:
        if (r3 == true) goto L19;
        WebEnvSettings r8 = r7.getWebEnvSettings();
        if (r8 == null) goto L16;
        String r9 = r8.url;
    L18:
        if (Intrinsics.c(r9, r0.j()) == false) goto L20;
    L16:
        r9 = null;
    L19:
        return true;
    L9:
        if (r2.type != r0.a()) goto L11;
        r3 = true;
    L20:
        return false;
    }

    private final com.yy.hiyo.wallet.moneyfloating.b OO() {
        if (this.f != null) goto L5;
        this.f = new com.yy.hiyo.wallet.moneyfloating.b();
    L5:
        com.yy.hiyo.wallet.moneyfloating.b r0 = this.f;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.wallet.moneyfloating.MoneyFloatingModel");
        return r0;
    }

    private final String PO(com.yy.hiyo.channel.base.bean.bean.b r3) {
        if (r3.g() != EOriginType.EOriginTypeH5.getValue()) goto L6;
        return "" + r3.a();
    L6:
        return r3.i();
    }

    private final boolean QO() {
        c0 r0 = getServiceManager();
        if (r0 == null) goto L7;
        com.yy.hiyo.wallet.base.floatplay.c r1 = (com.yy.hiyo.wallet.base.floatplay.c) r0.U(com.yy.hiyo.wallet.base.floatplay.c.class);
        if (r1 == null) goto L7;
        return r1.W0();
    L7:
        return false;
    }

    private final void RO() {
        m.l("MoneyFloatingWindowController", "hideFloatingView", new Object[0]);
        MoneyFloatingView r0 = this.a;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
        return;
    }

    private final boolean SO(int r2) {
        if (r2 != EOriginType.EOriginTypeGame.getValue()) goto L5;
    L8:
        return true;
    L5:
        if (r2 == EOriginType.EOriginTypeH5.getValue()) goto L8;
        return false;
    }

    private final boolean TO(com.yy.hiyo.channel.base.bean.bean.b r3) {
        String r4 = PO(r3);
        c0 r0 = getServiceManager();
        if (r0 == null) goto L7;
        com.yy.hiyo.wallet.base.floatplay.c r1 = (com.yy.hiyo.wallet.base.floatplay.c) r0.U(com.yy.hiyo.wallet.base.floatplay.c.class);
        if (r1 == null) goto L7;
        PlayState r5 = r1.ev(r4);
    L9:
        if (r5 != PlayState.PAUSE) goto L11;
        return true;
    L11:
        return false;
    L7:
        r5 = null;
        goto L9
    }

    private final boolean UO(com.yy.hiyo.channel.base.bean.bean.b r7, com.yy.hiyo.channel.base.bean.bean.b r8) {
        if (r7.g() == r8.g()) goto L7;
        m.l("MoneyFloatingWindowController", "updateResetNotify item1.eOriginnType: %s, item2.eOriginnType: %s", new Object[]{Integer.valueOf(r7.g()), Integer.valueOf(r8.g())});
        return false;
    L7:
        if (r7.g() != EOriginType.EOriginTypeAct.getValue()) goto L9;
    L16:
        m.l("MoneyFloatingWindowController", "updateResetNotify item1.actType: %s, item2.actType: %s", new Object[]{Integer.valueOf(r7.a()), Integer.valueOf(r8.a())});
        if (r7.a() == r8.a()) goto L21;
        return false;
    L21:
        return true;
    L9:
        if (r7.g() == EOriginType.EOriginTypeH5.getValue()) goto L16;
        if (r7.g() != EOriginType.EOriginTypeGame.getValue()) goto L15;
        m.l("MoneyFloatingWindowController", "updateResetNotify item1.gameId: %s, item2.gameId: %s", new Object[]{r7.i(), r8.i()});
        return p1.k(r7.i(), r8.i());
    L15:
        return false;
    }

    private final void VO(String r5, int r6) {
        if (p1.E(r5) == false) goto L6;
        return;
    L6:
        if (h.P(r5, "http", false, 2, null) == false) goto L10;
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r5;
        r0.type = r6;
        h0 r7 = (h0) getServiceManager().U(h0.class);
        if (r7 == null) goto L14;
        r7.loadUrl(r0);
        return;
    L14:
        return;
    L10:
        i0 r8 = (i0) getServiceManager().U(i0.class);
        if (r8 == null) goto L16;
        r8.nO(r5);
        return;
    }

    private final void WO() {
        if (this.b != null) goto L5;
        return;
    L5:
        if (this.c == null) goto L9;
        m.l("MoneyFloatingWindowController", "removeNewFloatView", new Object[0]);
        ((com.yy.hiyo.mixmodule.base.minilist.b) getServiceManager().U(com.yy.hiyo.mixmodule.base.minilist.b.class)).yJ(17);
        this.c = null;
        this.b = null;
        return;
    }

    private final void XO() {
        if (this.a == null) goto L9;
        m.l("MoneyFloatingWindowController", "removeOldFloatView", new Object[0]);
        com.yy.framework.core.ui.f r0 = this.d;
        if (r0 == null) goto L7;
        r0.t(this.a);
    L7:
        this.a = null;
        return;
    }

    private final void YO() {
        WO();
        XO();
    }

    private final void ZO(com.yy.hiyo.channel.base.bean.bean.b r4) {
        m.l("MoneyFloatingWindowController", "resumePlay item eOriginnType: %d, gameId: %s, actType: %d", new Object[]{Integer.valueOf(r4.g()), r4.i(), Integer.valueOf(r4.a())});
        c0 r0 = getServiceManager();
        if (r0 == null) goto L8;
        com.yy.hiyo.wallet.base.floatplay.c r1 = (com.yy.hiyo.wallet.base.floatplay.c) r0.U(com.yy.hiyo.wallet.base.floatplay.c.class);
        if (r1 == null) goto L9;
        r1.rc(PO(r4));
        return;
    L9:
        return;
    }

    private final void aP(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        if (r0 == null) goto L13;
        j r1 = r0.T0();
        if (r1 == null) goto L14;
        v0 r2 = r1.u3();
        if (r2 == null) goto L15;
        r2.q0(r1.e(), r3);
        return;
    L15:
        return;
    L14:
        return;
    }

    private final void bP(com.yy.hiyo.wallet.base.floatplay.a r24) {
        boolean r1 = true;
        m.l("MoneyFloatingWindowController", "showFloatPlayView param: %s", new Object[]{r24});
        com.yy.hiyo.channel.base.bean.bean.b r5 = null;
        if (r24.l() != FloatPlayType.GAME) goto L22;
        int r19 = EOriginType.EOriginTypeGame.getValue();
        com.yy.hiyo.channel.base.bean.bean.b r4 = this.h;
        if (r4 == null) goto L21;
        if (r4.g() == r19) goto L10;
        r1 = false;
    L10:
        if (r1 == true) goto L13;
        r4 = null;
    L13:
        if (r4 == null) goto L21;
        if (Intrinsics.c(r4.i(), r24.i()) == true) goto L18;
        r4 = null;
    L18:
        if (r4 == null) goto L21;
        r5 = r4;
    L21:
        int r15 = 0;
    L42:
        if (r5 != null) goto L44;
        r5 = new com.yy.hiyo.channel.base.bean.bean.b(r24.e(), EBodyType.EBodyTypePic.getValue(), "", "", null, "", "", r15, r24.i(), null, new com.yy.hiyo.channel.base.bean.bean.c(r24.h(), ""), r19, null, 4096, null);
    L44:
        fP(r5);
        return;
    L22:
        int r2 = EOriginType.EOriginTypeH5.getValue();
        int r6 = p1.V(r24.i());
        com.yy.hiyo.channel.base.bean.bean.b r7 = this.h;
        if (r7 != null) goto L25;
    L41:
        r19 = r2;
        r15 = r6;
        goto L42
    L25:
        if (r7.g() != r2) goto L27;
        boolean r8 = true;
    L28:
        if (r8 == true) goto L31;
        r7 = null;
    L31:
        if (r7 == null) goto L41;
        if (r7.a() == r6) goto L36;
        r1 = false;
    L36:
        if (r1 == true) goto L39;
        r7 = null;
    L39:
        if (r7 == null) goto L41;
        r19 = r2;
        r15 = r6;
        r5 = r7;
        goto L42
    L27:
        r8 = false;
        goto L28
    }

    private final void cP() {
        m.l("MoneyFloatingWindowController", "showFloatingView", new Object[0]);
        if (this.a != null) goto L11;
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        MoneyFloatingView r0 = new MoneyFloatingView(r2, null, 0, 6, null);
        this.a = r0;
        r0.setFloatingWindowListener(this.k);
        MoneyFloatingView r1 = this.a;
        if (r1 == null) goto L7;
        Integer r3 = this.i.a;
        Intrinsics.e(r3);
        int r4 = r3.intValue();
        Integer r5 = this.i.b;
        Intrinsics.e(r5);
        r1.b1(r4, r5.intValue());
    L7:
        com.yy.framework.core.ui.f r6 = this.d;
        if (r6 == null) goto L12;
        r6.a(this.a);
        return;
    L12:
        return;
    }

    private final void dP() {
        m.l("MoneyFloatingWindowController", "showNewFloatingView", new Object[0]);
        if (this.b != null) goto L7;
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        this.b = new MoneyFloatingViewNew(r2, null, 0, 6, null);
        Context r9 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r9, "mContext");
        this.c = new MoneyMiniView(r9, null, 0, 6, null);
        MoneyFloatingViewNew r0 = this.b;
        if (r0 == null) goto L7;
        r0.setFloatingWindowListener(this.k);
    L7:
        ((com.yy.hiyo.mixmodule.base.minilist.b) getServiceManager().U(com.yy.hiyo.mixmodule.base.minilist.b.class)).es(17, this.l);
    }

    private final void eP(com.yy.hiyo.channel.base.bean.bean.b r4) {
        m.l("MoneyFloatingWindowController", "stopPlay item eOriginnType: %d, gameId: %s, actType: %d", new Object[]{Integer.valueOf(r4.g()), r4.i(), Integer.valueOf(r4.a())});
        c0 r0 = getServiceManager();
        if (r0 == null) goto L8;
        com.yy.hiyo.wallet.base.floatplay.c r1 = (com.yy.hiyo.wallet.base.floatplay.c) r0.U(com.yy.hiyo.wallet.base.floatplay.c.class);
        if (r1 == null) goto L9;
        r1.ID(PO(r4));
        return;
    L9:
        return;
    }

    private final void fP(com.yy.hiyo.channel.base.bean.bean.b r3) {
        com.yy.hiyo.channel.base.bean.bean.b r0 = this.h;
        if (r0 != null) goto L5;
    L14:
        this.h = r3;
        cP();
        dP();
        MoneyFloatingViewNew r1 = this.b;
        if (r1 == null) goto L17;
        r1.setData(r3);
    L17:
        MoneyMiniView r2 = this.c;
        if (r2 == null) goto L20;
        r2.setData(r3);
    L20:
        MoneyFloatingView r4 = this.a;
        if (r4 == null) goto L24;
        r4.setData(r3);
    L24:
        if (MO(r3) == false) goto L26;
    L33:
        aP(r3.l());
        r3.m("");
        com.yy.hiyo.wallet.moneyfloating.hiido.a.a.f(r3.h());
        return;
    L26:
        if (this.c != null) goto L28;
    L32:
        RO();
        goto L33
    L28:
        if (this.b == null) goto L32;
        com.yy.hiyo.mixmodule.base.minilist.b r5 = (com.yy.hiyo.mixmodule.base.minilist.b) getServiceManager().U(com.yy.hiyo.mixmodule.base.minilist.b.class);
        if (r5 == null) goto L32;
        r5.yJ(17);
        goto L32
    L5:
        if (UO(r0, r3) == true) goto L14;
        if (SO(r0.g()) == false) goto L14;
        if (QO() == false) goto L14;
        if (TO(r0) == false) goto L14;
        m.l("MoneyFloatingWindowController", "updateResetNotify 跟当前玩法不同，则直接丢掉", new Object[0]);
    }

    public static final /* synthetic */ boolean tO(f r0, com.yy.hiyo.channel.base.bean.bean.b r1) {
        return r0.MO(r1);
    }

    public static final /* synthetic */ MoneyMiniView uO(f r0) {
        return r0.c;
    }

    public static final /* synthetic */ MoneyFloatingView vO(f r0) {
        return r0.a;
    }

    public static final /* synthetic */ MoneyFloatingViewNew wO(f r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.bean.bean.b xO(f r0) {
        return r0.h;
    }

    public static final /* synthetic */ d yO(f r0) {
        return r0.l;
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.moneyfloating.b zO(f r0) {
        return r0.OO();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        if (r5 != null) goto L5;
        return;
    L5:
        int r0 = r5.what;
        if (r0 != w.a) goto L10;
        Object r6 = r5.obj;
        if ((r6 instanceof com.yy.hiyo.wallet.base.floatplay.a) == false) goto L40;
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.floatplay.CreatePlayHandlerParam");
        bP((com.yy.hiyo.wallet.base.floatplay.a) r6);
        return;
    L40:
        return;
    L10:
        String r3 = "";
        if (r0 != w.b) goto L29;
        if ((r5.obj instanceof com.yy.hiyo.wallet.base.floatplay.a) == false) goto L42;
        com.yy.hiyo.channel.base.bean.bean.b r1 = this.h;
        if (r1 == null) goto L18;
        Intrinsics.e(r1);
        r3 = PO(r1);
    L18:
        Object r7 = r5.obj;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.floatplay.CreatePlayHandlerParam");
        if (p1.k(((com.yy.hiyo.wallet.base.floatplay.a) r7).i(), r3) == true) goto L21;
        return;
    L21:
        if (this.c != null) goto L23;
    L27:
        RO();
        return;
    L23:
        if (this.b == null) goto L27;
        com.yy.hiyo.mixmodule.base.minilist.b r8 = (com.yy.hiyo.mixmodule.base.minilist.b) getServiceManager().U(com.yy.hiyo.mixmodule.base.minilist.b.class);
        if (r8 == null) goto L27;
        r8.yJ(17);
        goto L27
    L42:
        return;
    L29:
        if (r0 == w.c) goto L31;
        return;
    L31:
        if ((r5.obj instanceof com.yy.hiyo.wallet.base.floatplay.a) == false) goto L46;
        com.yy.hiyo.channel.base.bean.bean.b r2 = this.h;
        if (r2 == null) goto L36;
        Intrinsics.e(r2);
        r3 = PO(r2);
    L36:
        Object r9 = r5.obj;
        Intrinsics.f(r9, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.floatplay.CreatePlayHandlerParam");
        if (p1.k(((com.yy.hiyo.wallet.base.floatplay.a) r9).i(), r3) == false) goto L47;
        YO();
        this.h = null;
        return;
    L47:
        return;
    }

    public final void m() {
        r.o().B(this.j);
    }
}
