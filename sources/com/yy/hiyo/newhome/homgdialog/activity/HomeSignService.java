package com.yy.hiyo.newhome.homgdialog.activity;

import android.content.Context;
import android.view.View;
import com.hiyo.hgimage.api.ImageData;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.o;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.framework.core.m;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.ui.q;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.newhome.v5.HomeData;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.newhome.v5.NaviItemV5;
import com.yy.hiyo.proto.r;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.RelativePos;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.base.api.entry.Bubble;
import net.ihago.base.api.entry.EEntryLoc;
import net.ihago.base.api.entry.EPopupType;
import net.ihago.base.api.entry.ExposeItem;
import net.ihago.base.api.entry.ExposeReq;
import net.ihago.base.api.entry.GetReq;
import net.ihago.base.api.entry.IconEntry;
import net.ihago.base.api.entry.Popup;
import net.ihago.base.api.entry.Show;
import net.ihago.seventday.api.benefits.BenefitsNotifyUri;
import net.ihago.seventday.api.benefits.NotifyMsg;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class HomeSignService implements com.yy.hiyo.newhome.v5.b, t, com.yy.base.callback.a<com.yy.hiyo.wallet.base.b> {

    @NotNull
    public static final a A = null;

    @NotNull
    private final m a;

    @NotNull
    private final j b;

    @Nullable
    private com.yy.hiyo.newhome.homgdialog.activity.a c;

    @Nullable
    private RecycleImageView d;

    @NotNull
    private HomeNaviType f;

    @Nullable
    private IconEntry g;

    @Nullable
    private IconEntry h;

    @Nullable
    private Popup i;

    @Nullable
    private Popup j;

    @NotNull
    private final Map<Integer, Popup> k;

    @Nullable
    private com.yy.hiyo.newhome.v5.dialog.b l;

    @Nullable
    private com.yy.weight.bubble.g m;
    private YYTextView n;
    private CircleImageView o;
    private boolean p;
    private long q;

    @NotNull
    private String r;
    private long s;
    private long t;
    private boolean u;

    @NotNull
    private final com.yy.base.event.kvo.helper.a v;

    @NotNull
    private final j w;

    @NotNull
    private final j x;

    @NotNull
    private final d y;

    @NotNull
    private final e z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[HomeNaviType.values().length];
            r0[HomeNaviType.CHANNEL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[HomeNaviType.GAME.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[HomeNaviType.ME.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public static final class c implements DefaultWindow.a {
        final /* synthetic */ HomeSignService a;

        c(HomeSignService r1) {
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
            q.i(this, r4);
            HomeSignService r0 = this.a;
            String r1 = null;
            if (r4 == null) goto L5;
            String r2 = r4.getName();
        L6:
            if (r2 != null) goto L8;
            r2 = "";
        L8:
            HomeSignService.E(r0, r2);
            if (r4 == null) goto L12;
            r1 = r4.getName();
        L12:
            if (Intrinsics.c(r1, "HomePageNew") == true) goto L14;
            HomeSignService.z(this.a);
            return;
        L14:
            HomeSignService.y(this.a);
            return;
        L5:
            r2 = null;
            goto L6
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
        public void n(@Nullable DefaultWindow r2) {
            q.d(this, r2);
            if (r2 == null) goto L5;
            String r3 = r2.getName();
        L7:
            if (Intrinsics.c(r3, "Web") == false) goto L10;
            HomeSignService.T(this.a, false);
            return;
        L10:
            return;
        L5:
            r3 = null;
            goto L7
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

    public static final class d implements com.yy.hiyo.proto.callback.f<NotifyMsg> {
        final /* synthetic */ HomeSignService a;

        d(HomeSignService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull NotifyMsg r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            com.yy.base.logger.m.l("HomeSignService", "notify uri : " + r4.uri, new Object[0]);
            if (r4.uri != BenefitsNotifyUri.kUriEnterGuideNotify) goto L6;
            HomeSignService r0 = this.a;
            Integer r1 = r4.enter.reward_type;
            Intrinsics.checkNotNullExpressionValue(r1, "notify.enter.reward_type");
            int r2 = r1.intValue();
            String r5 = r4.enter.guide_url;
            Intrinsics.checkNotNullExpressionValue(r5, "notify.enter.guide_url");
            HomeSignService.f(r0, r2, r5);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.seventday.api.benefits";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((NotifyMsg) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class e implements Runnable {
        private boolean a;
        final /* synthetic */ HomeSignService b;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[HomeNaviType.values().length];
                r0[HomeNaviType.CHANNEL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
            L9:
                r0[HomeNaviType.GAME.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
            L5:
                a = r0;
            }
        }

        e(HomeSignService r1) {
            this.b = r1;
        }

        public void a(boolean r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (HomeSignService.x(this.b, this.a) == false) goto L7;
            HomeSignService.X(this.b);
            return;
        L7:
            if (HomeSignService.v(this.b) == true) goto L9;
            return;
        L9:
            HomeNaviType r0 = HomeSignService.u(this.b);
            int r1 = a.a[r0.ordinal()];
            if (r1 != 1) goto L12;
            IconEntry r2 = HomeSignService.n(this.b);
            if (r2 == null) goto L28;
            Bubble r3 = r2.bubble;
            if (r3 == null) goto L29;
            HomeSignService r4 = this.b;
            HomeSignService.W(r4, r3, HomeSignService.p(r4));
            String r5 = r3.id;
            Intrinsics.checkNotNullExpressionValue(r5, "it.id");
            EEntryLoc r6 = EEntryLoc.EEL_MULTI_ICON_PARTY;
        L24:
            HomeSignService.C(r4, r5, r6.getValue());
            return;
        L29:
            return;
        L28:
            return;
        L12:
            if (r1 != 2) goto L30;
            IconEntry r7 = HomeSignService.h(this.b);
            if (r7 == null) goto L26;
            Bubble r8 = r7.bubble;
            if (r8 == null) goto L27;
            r4 = this.b;
            HomeSignService.W(r4, r8, HomeSignService.i(r4));
            r5 = r8.id;
            Intrinsics.checkNotNullExpressionValue(r5, "it.id");
            r6 = EEntryLoc.EEL_ICON_GAME;
            goto L24
        L27:
            return;
        L26:
            return;
        }
    }

    public static final class f implements com.yy.hiyo.newhome.v5.dialog.b {
        final /* synthetic */ HomeSignService a;
        final /* synthetic */ Bubble b;
        final /* synthetic */ View c;

        f(HomeSignService r1, Bubble r2, View r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.newhome.v5.dialog.b
        public void dismiss() {
            HomeSignService.D(this.a, null);
        }

        @Override // com.yy.hiyo.newhome.v5.dialog.b
        @NotNull
        public com.yy.hiyo.newhome.v5.dialog.a getPriority() {
            return com.yy.hiyo.newhome.v5.dialog.a.c.b;
        }

        @Override // com.yy.hiyo.newhome.v5.dialog.b
        public void show() {
            HomeSignService.A(this.a, this.b, this.c);
        }
    }

    @SourceDebugExtension
    public static final class g implements Runnable {
        final /* synthetic */ HomeSignService a;

        public g(HomeSignService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            HomeSignService.s(this.a).d(((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).M());
        }
    }

    static {
        A = new a(null);
    }

    public HomeSignService(@NotNull m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        this.a = r3;
        this.b = k.b(HomeSignService$rpcService$2.INSTANCE);
        this.f = HomeNaviType.CHANNEL;
        this.k = new LinkedHashMap();
        com.yy.framework.core.ui.f r4 = r3.k2();
        if (r4 == null) goto L7;
        AbstractWindow r5 = r4.f();
        if (r5 == null) goto L7;
        String r6 = r5.getName();
    L8:
        if (r6 != null) goto L10;
        r6 = "";
    L10:
        this.r = r6;
        this.t = 180000;
        this.u = true;
        this.v = new com.yy.base.event.kvo.helper.a(this);
        this.w = k.b(HomeSignService$mDialogLinkManager$2.INSTANCE);
        this.x = k.b(HomeSignService$showEdActivityHelper$2.INSTANCE);
        z.i().p(com.yy.framework.core.e.i, this);
        z.i().p(com.yy.framework.core.e.s, this);
        z.i().p(com.yy.framework.core.e.r, this);
        Z();
        com.yy.hiyo.newhome.homgdialog.activity.g.d(this);
        u.X(new g(this), 0);
        this.y = new d(this);
        this.z = new e(this);
        return;
    L7:
        r6 = null;
        goto L8
    }

    public static final /* synthetic */ void A(HomeSignService r0, Bubble r1, View r2) {
        r0.w0(r1, r2);
    }

    private final void A0(final String r5, final int r6) {
        ArrayList r0 = new ArrayList();
        r0.add(new ExposeItem(r5, Integer.valueOf(r6)));
        i0().a(new ExposeReq(r0, "")).a().a(new HomeSignService$reportShow$1(r5, r6));
    }

    public static final /* synthetic */ void C(HomeSignService r0, String r1, int r2) {
        r0.A0(r1, r2);
    }

    private final void C0() {
        c0 r1 = ServiceManagerProxy.d();
        if (r1 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        com.yy.hiyo.wallet.base.b.a.a((com.yy.hiyo.wallet.base.b) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.b.class), false, 1, null);
        return;
    L10:
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L15;
        r3.d(com.yy.hiyo.wallet.base.b.class, this);
        return;
    L15:
        return;
    L5:
        if (r1.b(com.yy.hiyo.wallet.base.b.class) != true) goto L7;
        r2 = true;
        goto L8
    }

    public static final /* synthetic */ void D(HomeSignService r0, com.yy.hiyo.newhome.v5.dialog.b r1) {
        r0.l = r1;
    }

    private final void D0(boolean r12) {
        com.yy.base.logger.m.l("HomeSignService", "reqData autoShow=" + r12, new Object[0]);
        long r3 = System.currentTimeMillis();
        if (com.yy.appbase.account.b.n() > 0) goto L5;
    L9:
        com.yy.base.logger.m.l("HomeSignService", "reqData return login isRefresh " + com.yy.appbase.account.b.n() + " lastRefreshTime " + this.s, new Object[0]);
        return;
    L5:
        if ((r3 - this.s) < (this.t * ((long) 1000))) goto L9;
        r.o().B(this.y);
        this.s = r3;
        ArrayList r13 = new ArrayList();
        r13.add(Integer.valueOf(EEntryLoc.EEL_ICON_GAME.getValue()));
        r13.add(Integer.valueOf(EEntryLoc.EEL_MULTI_ICON_PARTY.getValue()));
        r13.add(Integer.valueOf(EEntryLoc.EEL_POP_GAME.getValue()));
        r13.add(Integer.valueOf(EEntryLoc.EEL_POP_PARTY.getValue()));
        i0().b(new GetReq(r13)).a().a(new HomeSignService$reqData$1(this)).a(new HomeSignService$reqData$2(this));
    }

    public static final /* synthetic */ void E(HomeSignService r0, String r1) {
        r0.r = r1;
    }

    static /* synthetic */ void E0(HomeSignService r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.D0(r1);
    }

    private final void F0() {
        IconEntry r0 = this.g;
        if (r0 == null) goto L10;
        com.yy.hiyo.newhome.homgdialog.activity.a r1 = this.c;
        if (r1 == null) goto L7;
        Intrinsics.e(r0);
        r1.setData(r0);
        IconEntry r2 = this.g;
        Intrinsics.e(r2);
        O0(r2, this.c, "1");
    L7:
        com.yy.hiyo.newhome.homgdialog.activity.a r3 = this.c;
        if (r3 == null) goto L13;
        com.yy.weight.extensions.k.Y(r3);
    L13:
        IconEntry r4 = this.h;
        if (r4 == null) goto L24;
        RecycleImageView r5 = this.d;
        if (r5 == null) goto L21;
        if (r4 == null) goto L19;
        String r6 = r4.icon;
    L20:
        ImageData.c r7 = com.yy.base.imageloader.g.s0(r5, r6);
        float r8 = 28;
        r7.y(o.s(w0.d(r8), true), o.s(w0.d(r8), true)).m();
        IconEntry r9 = this.h;
        Intrinsics.e(r9);
        O0(r9, this.d, "2");
        goto L21
    L19:
        r6 = null;
    L21:
        RecycleImageView r10 = this.d;
        if (r10 == null) goto L28;
        com.yy.weight.extensions.k.Y(r10);
        return;
    L28:
        return;
    L24:
        RecycleImageView r11 = this.d;
        if (r11 == null) goto L30;
        com.yy.weight.extensions.k.E(r11);
        return;
    L30:
        return;
    L10:
        com.yy.hiyo.newhome.homgdialog.activity.a r12 = this.c;
        if (r12 == null) goto L13;
        com.yy.weight.extensions.k.E(r12);
        goto L13
    }

    private final void G0(Bubble r7, View r8) {
        if (r8 != null) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.n() <= 0) goto L16;
        com.yy.weight.bubble.g r0 = this.m;
        boolean r1 = true;
        if (r0 != null) goto L9;
    L11:
        r1 = false;
    L12:
        if (r1 == true) goto L16;
        this.l = new f(this, r7, r8);
        ((com.yy.hiyo.newhome.v5.dialog.c) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.dialog.c.class)).xA(this.l);
        return;
    L9:
        if (r0.isShowing() != true) goto L11;
    L16:
        StringBuilder r9 = new StringBuilder();
        r9.append("showBubbleWindow return isShowing ");
        com.yy.weight.bubble.g r10 = this.m;
        if (r10 == null) goto L19;
        Boolean r11 = Boolean.valueOf(r10.isShowing());
    L20:
        r9.append(r11);
        com.yy.base.logger.m.l("HomeSignService", r9.toString(), new Object[0]);
        return;
    L19:
        r11 = null;
        goto L20
    }

    public static final /* synthetic */ void H(HomeSignService r0) {
        r0.F0();
    }

    public static final /* synthetic */ void J(HomeSignService r0, IconEntry r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void K(HomeSignService r0, Popup r1) {
        r0.j = r1;
    }

    private final void L0() {
        Popup r0 = h0();
        if (n0() == false) goto L10;
        StringBuilder r1 = new StringBuilder();
        r1.append("resetLudoCheck: ludoPopup=");
        if (r0 == null) goto L7;
        String r4 = com.yy.hiyo.newhome.homgdialog.activity.f.a(r0);
    L8:
        r1.append(r4);
        com.yy.base.logger.m.l("HomeSignService", r1.toString(), new Object[0]);
        com.yy.hiyo.newhome.homgdialog.activity.g.g(this);
        goto L10
    L7:
        r4 = null;
    L10:
        if (this.f != HomeNaviType.CHANNEL) goto L12;
        EEntryLoc r2 = EEntryLoc.EEL_POP_PARTY;
    L13:
        int r3 = r2.getValue();
        if (r0 != null) goto L16;
        return;
    L16:
        com.yy.base.logger.m.l("HomeSignService", "showPop: data=" + com.yy.hiyo.newhome.homgdialog.activity.f.a(r0), new Object[0]);
        this.p = true;
        d1.x("key_pop_sign_times" + com.yy.appbase.account.b.n() + r0.id + this.f, d1.n("key_pop_sign_times" + com.yy.appbase.account.b.n() + r0.id + this.f, 0) + 1);
        d1.x("key_pop_sign_total_times" + com.yy.appbase.account.b.n() + r0.id + this.f, d1.n("key_pop_sign_total_times" + com.yy.appbase.account.b.n() + r0.id + this.f, 0) + 1);
        String r5 = r0.id;
        Intrinsics.checkNotNullExpressionValue(r5, "data.id");
        A0(r5, r3);
        ((i0) ServiceManagerProxy.getService(i0.class)).oe(r0.h5_url, Boolean.TRUE);
        return;
    L12:
        r2 = EEntryLoc.EEL_POP_GAME;
        goto L13
    }

    private final void M0(HomeNaviType r5) {
        if (r5 != this.f) goto L5;
        return;
    L5:
        this.f = r5;
        com.yy.base.logger.m.l("HomeSignService", "tabModuleOf " + r5, new Object[0]);
        u.Z(this.z);
        int r6 = b.a[r5.ordinal()];
        if (r6 != 1) goto L8;
    L13:
        v0();
        E0(this, false, 1, null);
        return;
    L8:
        if (r6 == 2) goto L13;
        if (r6 == 3) goto L12;
        pause();
        return;
    L12:
        C0();
    }

    public static final /* synthetic */ void N(HomeSignService r0, IconEntry r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void O(HomeSignService r0, Popup r1) {
        r0.i = r1;
    }

    private final void O0(final IconEntry r2, View r3, final String r4) {
        Intrinsics.e(r3);
        r3.setOnClickListener(new com.yy.hiyo.newhome.homgdialog.activity.d(this, r2, r4));
    }

    private static final void P0(HomeSignService r6, IconEntry r7, String r8, View r9) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$data");
        Intrinsics.checkNotNullParameter(r8, "$fromSource");
        long r0 = System.currentTimeMillis();
        if ((r0 - r6.q) <= 1000) goto L15;
        r6.p = true;
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r7.url);
        com.yy.hiyo.newhome.hiido.a.a.f(r8);
        r6.q = r0;
        Popup r10 = r6.h0();
        if (r10 == null) goto L10;
        Long r1 = r7.bubble.show.daily_num;
        Intrinsics.checkNotNullExpressionValue(r1, "data.bubble.show.daily_num");
        if (r1.longValue() <= 0) goto L10;
        String r11 = "key_bubble_sign_times" + com.yy.appbase.account.b.n() + r10.id + r6.f;
        Long r12 = r7.bubble.show.daily_num;
        Intrinsics.checkNotNullExpressionValue(r12, "data.bubble.show.daily_num");
        d1.x(r11, r12.longValue());
    L10:
        if (Intrinsics.c(r8, "1") == true) goto L12;
        return;
    L12:
        if (CommonExtensionsKt.k(r7.multi_icon) == false) goto L17;
        com.yy.appbase.account.a.a().putString("key_home_last_click_icon", r7.multi_icon);
        return;
    L17:
        return;
    }

    public static final /* synthetic */ void R(HomeSignService r0, long r1) {
        r0.s = r1;
    }

    public static final /* synthetic */ void S(HomeSignService r0, long r1) {
        r0.t = r1;
    }

    public static final /* synthetic */ void T(HomeSignService r0, boolean r1) {
        r0.p = r1;
    }

    public static final /* synthetic */ void W(HomeSignService r0, Bubble r1, View r2) {
        r0.G0(r1, r2);
    }

    public static final /* synthetic */ void X(HomeSignService r0) {
        r0.L0();
    }

    private final void Y(int r3, String r4) {
        if (k0().c(String.valueOf(r3)) == true) goto L6;
        k0().a(String.valueOf(r3));
        com.yy.appbase.account.a.a().putString("key_benefits_guide_url", r4);
        return;
    }

    private final void Z() {
        DefaultWindow.addGlobalMonitor(new c(this));
    }

    public static /* synthetic */ void b(HomeSignService r0, View r1, RelativePos r2) {
        x0(r0, r1, r2);
    }

    public static /* synthetic */ void c(Bubble r0, View r1) {
        m0(r0, r1);
    }

    public static /* synthetic */ void d(HomeSignService r0, IconEntry r1, String r2, View r3) {
        P0(r0, r1, r2, r3);
    }

    private final void d0() {
        com.yy.base.logger.m.l("HomeSignService", "cleanData", new Object[0]);
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k.clear();
        this.s = 0;
        this.t = 180000;
        r.o().S(this.y);
        u.Z(this.z);
        com.yy.weight.bubble.g r0 = this.m;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    public static /* synthetic */ void e(HomeSignService r0) {
        z0(r0);
    }

    public static final /* synthetic */ void f(HomeSignService r0, int r1, String r2) {
        r0.Y(r1, r2);
    }

    private final h g0() {
        return (h) this.w.getValue();
    }

    public static final /* synthetic */ IconEntry h(HomeSignService r0) {
        return r0.h;
    }

    private final Popup h0() {
        HomeNaviType r0 = this.f;
        HomeNaviType r1 = HomeNaviType.CHANNEL;
        if (r0 != r1) goto L5;
        EEntryLoc r2 = EEntryLoc.EEL_POP_PARTY;
    L6:
        int r3 = r2.getValue();
        if (com.yy.hiyo.newhome.homgdialog.activity.g.e(this) == true) goto L9;
    L13:
        Popup r4 = null;
    L14:
        if (r4 == null) goto L17;
        com.yy.base.logger.m.l("HomeSignService", "getPopup: hasPlayLudoGame", new Object[0]);
        return r4;
    L17:
        if (this.f != r1) goto L20;
        return this.i;
    L20:
        return this.j;
    L9:
        if ((!this.k.isEmpty()) == false) goto L13;
        if (this.k.get(Integer.valueOf(r3)) == null) goto L13;
        r4 = this.k.get(Integer.valueOf(r3));
        goto L14
    L5:
        r2 = EEntryLoc.EEL_POP_GAME;
        goto L6
    }

    public static final /* synthetic */ RecycleImageView i(HomeSignService r0) {
        return r0.d;
    }

    private final net.ihago.base.api.entry.a i0() {
        return (net.ihago.base.api.entry.a) this.b.getValue();
    }

    private final com.yy.hiyo.channel.common.a k0() {
        return (com.yy.hiyo.channel.common.a) this.x.getValue();
    }

    public static final /* synthetic */ Popup l(HomeSignService r0) {
        return r0.j;
    }

    private final void l0(View r5, final Bubble r6) {
        View r7 = View.inflate(r5.getContext(), R.layout.home_act_top_pop, null);
        View r0 = r7.findViewById(R.id.tv_tip);
        Intrinsics.checkNotNullExpressionValue(r0, "contentView.findViewById(R.id.tv_tip)");
        this.n = (YYTextView) r0;
        View r1 = r7.findViewById(R.id.leftIcon);
        Intrinsics.checkNotNullExpressionValue(r1, "contentView.findViewById(R.id.leftIcon)");
        this.o = (CircleImageView) r1;
        View r2 = r7.findViewById(R.id.pop_container);
        Intrinsics.checkNotNullExpressionValue(r2, "contentView.findViewById(R.id.pop_container)");
        BubbleLinearLayout r3 = (BubbleLinearLayout) r2;
        r3.setFillColor(-1);
        r3.setCornerRadius(w0.d(3.0f));
        com.yy.weight.bubble.g r4 = new com.yy.weight.bubble.g(r7, r3);
        this.m = r4;
        r4.k(5000);
        r7.setOnClickListener(new com.yy.hiyo.newhome.homgdialog.activity.e(r6));
    }

    private static final void m0(Bubble r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$bubble");
        com.yy.hiyo.newhome.hiido.a r3 = com.yy.hiyo.newhome.hiido.a.a;
        String r4 = r1.txt;
        Intrinsics.checkNotNullExpressionValue(r4, "bubble.txt");
        r3.d(r4);
    }

    public static final /* synthetic */ IconEntry n(HomeSignService r0) {
        return r0.g;
    }

    private final boolean n0() {
        if (this.f != HomeNaviType.CHANNEL) goto L5;
        EEntryLoc r0 = EEntryLoc.EEL_POP_PARTY;
    L6:
        int r1 = r0.getValue();
        if (com.yy.hiyo.newhome.homgdialog.activity.g.e(this) == true) goto L9;
    L13:
        Popup r2 = null;
    L14:
        if (r2 != null) goto L18;
        return false;
    L18:
        return true;
    L9:
        if ((!this.k.isEmpty()) == false) goto L13;
        if (this.k.get(Integer.valueOf(r1)) == null) goto L13;
        r2 = this.k.get(Integer.valueOf(r1));
        goto L14
    L5:
        r0 = EEntryLoc.EEL_POP_GAME;
        goto L6
    }

    @KvoMethodAnnotation(name = "selectedItem", sourceClass = HomeData.class, thread = 1)
    private final void onTabSelected(com.yy.base.event.kvo.b r1) {
        NaviItemV5 r2 = (NaviItemV5) r1.o();
        if (r2 == null) goto L6;
        M0(r2.getType());
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.newhome.homgdialog.activity.a p(HomeSignService r0) {
        return r0.c;
    }

    private final void pause() {
        u.Z(this.z);
        com.yy.weight.bubble.g r0 = this.m;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    public static final /* synthetic */ Popup q(HomeSignService r0) {
        return r0.i;
    }

    private final boolean q0() {
        HomeNaviType r1 = this.f;
        HomeNaviType r2 = HomeNaviType.CHANNEL;
        if (r1 == r2) goto L8;
        if (r1 == HomeNaviType.GAME) goto L8;
        return false;
    L8:
        if (r1 != r2) goto L21;
        com.yy.hiyo.newhome.homgdialog.activity.a r3 = this.c;
        if (r3 != null) goto L12;
    L17:
        boolean r4 = false;
    L18:
        if (r4 == true) goto L20;
        return false;
    L20:
        IconEntry r5 = this.g;
    L33:
        Boolean r6 = null;
        if (r5 == null) goto L36;
        Bubble r7 = r5.bubble;
    L37:
        if (r7 == null) goto L86;
        String r8 = r5.bubble.txt;
        if (r8 != null) goto L41;
    L44:
        boolean r9 = true;
    L45:
        if (r9 == true) goto L86;
        if (Intrinsics.c(this.r, "HomePageNew") == true) goto L51;
        return false;
    L51:
        if (this.m == null) goto L53;
        return false;
    L53:
        Object r10 = v.r().i(com.yy.framework.core.d.IS_SHOW_MESSAGE_TOAST);
        if ((r10 instanceof Boolean) == false) goto L57;
        r6 = (Boolean) r10;
    L57:
        if (Intrinsics.c(r6, Boolean.TRUE) == false) goto L60;
        com.yy.base.logger.m.l("HomeSignService", "isShowBubble return! message toast is showing", new Object[0]);
        return false;
    L60:
        boolean r11 = com.yy.base.utils.m.s(Calendar.getInstance(), d1.n("key_bubble_sign_last_show" + com.yy.appbase.account.b.n(), 0));
        if (r11 == true) goto L63;
        d1.x("key_bubble_sign_last_show" + com.yy.appbase.account.b.n(), System.currentTimeMillis());
        d1.x("key_bubble_sign_times" + com.yy.appbase.account.b.n() + r5.bubble.id + this.f, 0);
    L63:
        long r12 = d1.n("key_bubble_sign_total_times" + com.yy.appbase.account.b.n() + r5.bubble.id + this.f, 0);
        StringBuilder r13 = new StringBuilder();
        r13.append("isShowBubble totalShowTime ");
        r13.append(r12);
        r13.append(", ");
        Show r14 = r5.bubble.show;
        Intrinsics.checkNotNullExpressionValue(r14, "data.bubble.show");
        r13.append(com.yy.hiyo.newhome.homgdialog.activity.f.b(r14));
        com.yy.base.logger.m.l("HomeSignService", r13.toString(), new Object[0]);
        Long r15 = r5.bubble.show.total;
        if (r15 != null) goto L67;
    L68:
        Long r16 = r5.bubble.show.total;
        Intrinsics.checkNotNullExpressionValue(r16, "data.bubble.show.total");
        long r17 = r16.longValue();
        if (1 <= r17) goto L71;
    L73:
        boolean r18 = false;
    L74:
        if (r18 == true) goto L85;
        long r19 = d1.n("key_bubble_sign_times" + com.yy.appbase.account.b.n() + r5.bubble.id + this.f, 0);
        com.yy.base.logger.m.l("HomeSignService", "isShowBubble isToday : " + r11 + "  showTime " + r19 + ", id " + r5.bubble.id + ", daily_num:" + r5.bubble.show.daily_num, new Object[0]);
        Long r20 = r5.bubble.show.daily_num;
        Intrinsics.checkNotNullExpressionValue(r20, "data.bubble.show.daily_num");
        long r110 = r20.longValue();
        Long r21 = r5.bubble.show.daily_num;
        Intrinsics.checkNotNullExpressionValue(r21, "data.bubble.show.daily_num");
        if (r110 <= 0) goto L82;
        if (r19 >= r21.longValue()) goto L87;
    L83:
        return true;
    L87:
        return false;
    L82:
        if (r21.longValue() < 0) goto L83;
        return false;
    L85:
        StringBuilder r22 = new StringBuilder();
        r22.append("isShowBubble return : totalShowTime ");
        r22.append(r12);
        r22.append(", ");
        Show r23 = r5.bubble.show;
        Intrinsics.checkNotNullExpressionValue(r23, "data.bubble.show");
        r22.append(com.yy.hiyo.newhome.homgdialog.activity.f.b(r23));
        com.yy.base.logger.m.l("HomeSignService", r22.toString(), new Object[0]);
        goto L86
    L71:
        if (r17 > r12) goto L73;
        r18 = true;
        goto L74
    L67:
        if (r15.longValue() == 0) goto L85;
    L41:
        if (r8.length() == 0) goto L44;
        r9 = false;
    L86:
        return false;
    L36:
        r7 = null;
        goto L37
    L12:
        if (r3.getVisibility() != 0) goto L14;
        boolean r24 = true;
    L15:
        if (r24 != true) goto L17;
        r4 = true;
        goto L18
    L14:
        r24 = false;
        goto L15
    L21:
        RecycleImageView r25 = this.d;
        if (r25 != null) goto L24;
    L29:
        boolean r26 = false;
    L30:
        if (r26 == true) goto L32;
        return false;
    L32:
        r5 = this.h;
        goto L33
    L24:
        if (r25.getVisibility() != 0) goto L26;
        boolean r27 = true;
    L27:
        if (r27 != true) goto L29;
        r26 = true;
        goto L30
    L26:
        r27 = false;
        goto L27
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a s(HomeSignService r0) {
        return r0.v;
    }

    public static final /* synthetic */ Map t(HomeSignService r0) {
        return r0.k;
    }

    private final boolean t0(boolean r19) {
        HomeNaviType r1 = this.f;
        if (r1 == HomeNaviType.CHANNEL) goto L8;
        if (r1 == HomeNaviType.GAME) goto L8;
        return false;
    L8:
        if (Intrinsics.c(this.r, "HomePageNew") == true) goto L10;
        return false;
    L10:
        Popup r2 = h0();
        if (r2 == null) goto L13;
        String r3 = r2.h5_url;
    L14:
        if (r3 == null) goto L53;
        Integer r4 = r2.t;
        int r5 = EPopupType.EPT_H5.getValue();
        if (r4 == null) goto L53;
        if (r4.intValue() != r5) goto L53;
        if (g0().m() == false) goto L25;
        com.yy.base.logger.m.l("HomeSignService", "isShowPopUrl return: other dialog is showing", new Object[0]);
        return false;
    L25:
        if (r19 == false) goto L27;
        return false;
    L27:
        boolean r6 = com.yy.base.utils.m.s(Calendar.getInstance(), d1.n("key_pop_sign_last_show" + com.yy.appbase.account.b.n(), 0));
        if (r6 == true) goto L30;
        d1.x("key_pop_sign_last_show" + com.yy.appbase.account.b.n(), System.currentTimeMillis());
        d1.x("key_pop_sign_times" + com.yy.appbase.account.b.n() + r2.id + this.f, 0);
    L30:
        long r9 = d1.n("key_pop_sign_total_times" + com.yy.appbase.account.b.n() + r2.id + this.f, 0);
        Long r7 = r2.show.total;
        if (r7 != null) goto L34;
    L35:
        Long r8 = r2.show.total;
        Intrinsics.checkNotNullExpressionValue(r8, "data.show.total");
        long r13 = r8.longValue();
        if (1 <= r13) goto L38;
    L40:
        boolean r14 = false;
    L41:
        if (r14 == true) goto L52;
        long r10 = d1.n("key_pop_sign_times" + com.yy.appbase.account.b.n() + r2.id + this.f, 0);
        StringBuilder r11 = new StringBuilder();
        r11.append("showPopUrl isToday : ");
        r11.append(r6);
        r11.append("  showTime");
        r11.append(r10);
        r11.append(" id,");
        r11.append(r2.id);
        r11.append(", ");
        Show r12 = r2.show;
        Intrinsics.checkNotNullExpressionValue(r12, "data.show");
        r11.append(com.yy.hiyo.newhome.homgdialog.activity.f.b(r12));
        com.yy.base.logger.m.l("HomeSignService", r11.toString(), new Object[0]);
        Long r15 = r2.show.daily_num;
        Intrinsics.checkNotNullExpressionValue(r15, "data.show.daily_num");
        long r16 = r15.longValue();
        Long r17 = r2.show.daily_num;
        Intrinsics.checkNotNullExpressionValue(r17, "data.show.daily_num");
        if (r16 <= 0) goto L49;
        if (r10 >= r17.longValue()) goto L54;
    L50:
        return true;
    L54:
        return false;
    L49:
        if (r17.longValue() < 0) goto L50;
        return false;
    L52:
        StringBuilder r18 = new StringBuilder();
        r18.append("showPopUrl return : totalShowTime ");
        r18.append(r9);
        r18.append(", ");
        Show r20 = r2.show;
        Intrinsics.checkNotNullExpressionValue(r20, "data.show");
        r18.append(com.yy.hiyo.newhome.homgdialog.activity.f.b(r20));
        com.yy.base.logger.m.l("HomeSignService", r18.toString(), new Object[0]);
        goto L53
    L38:
        if (r13 > r9) goto L40;
        r14 = true;
        goto L41
    L34:
        if (r7.longValue() == 0) goto L52;
    L53:
        return false;
    L13:
        r3 = null;
        goto L14
    }

    public static final /* synthetic */ HomeNaviType u(HomeSignService r0) {
        return r0.f;
    }

    public static final /* synthetic */ boolean v(HomeSignService r0) {
        return r0.q0();
    }

    private final void v0() {
        HomeNaviType r0 = this.f;
        HomeNaviType r1 = HomeNaviType.CHANNEL;
        if (r0 != r1) goto L5;
    L6:
        com.yy.hiyo.newhome.homgdialog.activity.a r2 = this.c;
        boolean r3 = true;
        if (r2 != null) goto L9;
    L14:
        boolean r4 = false;
    L15:
        if (r4 == true) goto L26;
        RecycleImageView r5 = this.d;
        if (r5 != null) goto L19;
    L24:
        r3 = false;
    L25:
        if (r3 == true) goto L26;
    L31:
        this.z.a(this.p);
        u.Z(this.z);
        u.X(this.z, 1000);
        return;
    L19:
        if (r5.getVisibility() != 0) goto L21;
        boolean r6 = true;
    L22:
        if (r6 != true) goto L24;
    L21:
        r6 = false;
    L26:
        com.yy.hiyo.newhome.hiido.a r7 = com.yy.hiyo.newhome.hiido.a.a;
        if (this.f != r1) goto L29;
        String r8 = "1";
    L30:
        r7.g(r8);
        goto L31
    L29:
        r8 = "2";
        goto L30
    L9:
        if (r2.getVisibility() != 0) goto L11;
        boolean r9 = true;
    L12:
        if (r9 != true) goto L14;
        r4 = true;
        goto L15
    L11:
        r9 = false;
        goto L12
    L5:
        if (r0 == HomeNaviType.GAME) goto L6;
    }

    private final void w0(Bubble r10, final View r11) {
        l0(r11, r10);
        com.yy.base.logger.m.l("HomeSignService", "showBubbleWindow", new Object[0]);
        final RelativePos r1 = new RelativePos(0, 2);
        YYTextView r0 = this.n;
        CircleImageView r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("bubbleTextView");
        r0 = null;
    L5:
        r0.setText(r10.txt);
        CircleImageView r3 = this.o;
        if (r3 != null) goto L8;
        Intrinsics.x("bubbleImg");
    L9:
        ImageData.c r4 = com.yy.base.imageloader.g.s0(r2, r10.icon);
        float r5 = 28;
        r4.y(o.s(w0.d(r5), true), o.s(w0.d(r5), true)).m();
        r11.post(new com.yy.hiyo.newhome.homgdialog.activity.b(this, r11, r1));
        com.yy.weight.bubble.g r12 = this.m;
        if (r12 == null) goto L12;
        r12.setOnDismissListener(new com.yy.hiyo.newhome.homgdialog.activity.c(this));
    L12:
        d1.x("key_bubble_sign_times" + com.yy.appbase.account.b.n() + r10.id + this.f, d1.n("key_bubble_sign_times" + com.yy.appbase.account.b.n() + r10.id + this.f, 0) + 1);
        long r6 = d1.n("key_bubble_sign_total_times" + com.yy.appbase.account.b.n() + r10.id + this.f, 0) + 1;
        com.yy.hiyo.newhome.hiido.a r13 = com.yy.hiyo.newhome.hiido.a.a;
        String r7 = r10.txt;
        Intrinsics.checkNotNullExpressionValue(r7, "bubble.txt");
        r13.e(r7);
        d1.x("key_bubble_sign_total_times" + com.yy.appbase.account.b.n() + r10.id + this.f, r6);
        return;
    L8:
        r2 = r3;
        goto L9
    }

    public static final /* synthetic */ boolean x(HomeSignService r0, boolean r1) {
        return r0.t0(r1);
    }

    private static final void x0(HomeSignService r1, View r2, RelativePos r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$view");
        Intrinsics.checkNotNullParameter(r3, "$relativePos");
        com.yy.weight.bubble.g r4 = r1.m;
        if (r4 == null) goto L6;
        r4.s(r2, r3, 0, 0);
        return;
    }

    public static final /* synthetic */ void y(HomeSignService r0) {
        r0.v0();
    }

    public static final /* synthetic */ void z(HomeSignService r0) {
        r0.pause();
    }

    private static final void z0(HomeSignService r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.m = null;
        com.yy.hiyo.newhome.v5.dialog.c.a.a((com.yy.hiyo.newhome.v5.dialog.c) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.dialog.c.class), r4.l, false, 2, null);
    }

    @Override // com.yy.hiyo.newhome.v5.b
    public boolean D6() {
        return this.u;
    }

    @Override // com.yy.hiyo.newhome.v5.b
    public void Eh() {
        com.yy.base.logger.m.l("HomeSignService", "releaseHomePlaceView", new Object[0]);
        this.c = null;
    }

    @Override // com.yy.hiyo.newhome.v5.b
    public void IB(@NotNull YYPlaceHolderView r4) {
        Intrinsics.checkNotNullParameter(r4, "view");
        Context r1 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "view.context");
        com.yy.hiyo.newhome.homgdialog.activity.a r0 = new com.yy.hiyo.newhome.homgdialog.activity.a(r1);
        this.c = r0;
        Intrinsics.e(r0);
        r4.c(r0);
        F0();
    }

    @Override // com.yy.hiyo.newhome.v5.b
    public boolean J5() {
        return t0(this.p);
    }

    @Override // com.yy.hiyo.newhome.v5.b
    public void Ls() {
        com.yy.weight.bubble.g r0 = this.m;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    @Override // com.yy.hiyo.newhome.v5.b
    public void YI(@NotNull YYPlaceHolderView r3) {
        Intrinsics.checkNotNullParameter(r3, "view");
        RecycleImageView r0 = new RecycleImageView(r3.getContext());
        this.d = r0;
        Intrinsics.e(r0);
        r3.c(r0);
        F0();
    }

    @Override // com.yy.hiyo.newhome.v5.b
    public void iA() {
        com.yy.base.logger.m.l("HomeSignService", "releaseGamePlaceView", new Object[0]);
        this.d = null;
    }

    @Override // com.yy.hiyo.newhome.v5.b
    public void lK(boolean r4) {
        com.yy.base.logger.m.l("HomeSignService", "setAdDialogEnable " + r4, new Object[0]);
        this.u = r4;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L18;
        if (r5 != null) goto L11;
    L13:
        r0 = false;
    L14:
        if (r0 == true) goto L18;
        d0();
        pause();
        return;
    L11:
        if (r5.a != com.yy.framework.core.e.s) goto L13;
    L18:
        if (r5.a != com.yy.framework.core.e.s) goto L20;
        d0();
    L20:
        D0(false);
        C0();
        return;
    L5:
        if (r5.a != com.yy.framework.core.e.i) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.base.callback.a
    public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.wallet.base.b r1) {
        u0(r1);
    }

    public void u0(@Nullable com.yy.hiyo.wallet.base.b r4) {
        if (r4 == null) goto L5;
        com.yy.hiyo.wallet.base.b.a.a(r4, false, 1, null);
        return;
    }
}
