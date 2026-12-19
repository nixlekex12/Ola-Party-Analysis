package com.duowan.hiyo.soloshow;

import android.content.Context;
import android.os.Message;
import android.view.ViewGroup;
import com.duowan.hiyo.soloshow.base.SoloShowType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.k;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.y;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class SoloShowController extends k {

    @NotNull
    public static final a g = null;

    @NotNull
    private final kotlin.j a;

    @Nullable
    private SoloShowWindow b;
    private boolean c;

    @NotNull
    private String d;

    @NotNull
    private final kotlin.j f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.duowan.hiyo.soloshow.base.d {
        final /* synthetic */ SoloShowController a;

        b(SoloShowController r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.soloshow.base.d
        public void d() {
            m.l("SoloShowController", "SoloShowPage onBackClick:" + SoloShowController.uO(this.a), new Object[0]);
            SoloShowController.vO(this.a);
        }
    }

    static {
        g = new a(null);
    }

    public SoloShowController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = kotlin.k.b(SoloShowController$soloShowService$2.INSTANCE);
        this.d = "";
        this.f = kotlin.k.b(SoloShowController$deviceMap$2.INSTANCE);
    }

    private static final void AO(com.duowan.hiyo.soloshow.base.c r1, SoloShowController r2, Ref$BooleanRef r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$startSuccess");
        if (r1 == null) goto L5;
        r1.a();
    L5:
        r2.CO();
        r3.element = false;
    }

    private final void CO() {
        m.l("SoloShowController", "popWindowInner:" + this.b, new Object[0]);
        SoloShowWindow r0 = this.b;
        if (r0 == null) goto L6;
        xO().kz(this.d, null);
        this.c = true;
        this.mWindowMgr.p(true, r0);
        this.b = null;
        return;
    }

    public static /* synthetic */ void tO(com.duowan.hiyo.soloshow.base.c r0, SoloShowController r1, Ref$BooleanRef r2) {
        AO(r0, r1, r2);
    }

    public static final /* synthetic */ String uO(SoloShowController r0) {
        return r0.d;
    }

    public static final /* synthetic */ void vO(SoloShowController r0) {
        r0.yO();
    }

    private final Map<String, String> wO() {
        return (Map) this.f.getValue();
    }

    private final com.duowan.hiyo.soloshow.base.e xO() {
        return (com.duowan.hiyo.soloshow.base.e) this.a.getValue();
    }

    private final void yO() {
        boolean r0 = false;
        m.l("SoloShowController", "onBackWindow", new Object[0]);
        if (this.b != null) goto L5;
    L13:
        com.yy.yylite.commonbase.hiido.i.J("soloshow/window", 0, "1", wO());
        CO();
        return;
    L5:
        if ((!kotlin.text.h.C(this.d)) == false) goto L13;
        SoloShowWindow r1 = this.b;
        if (r1 != null) goto L9;
    L11:
        if (r0 == false) goto L13;
        xO().hc(this.d);
        return;
    L9:
        if (r1.getGameInterceptBackKey() != true) goto L11;
        r0 = true;
        goto L11
    }

    private final void zO(com.duowan.hiyo.soloshow.base.g r7) {
        if (this.b != null) goto L9;
        final Ref$BooleanRef r0 = new Ref$BooleanRef();
        r0.element = true;
        final com.duowan.hiyo.soloshow.base.c r2 = r7.c();
        r7.t(new com.duowan.hiyo.soloshow.b(r2, this, r0));
        r7.B(true);
        this.c = false;
        Context r4 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r4, "mContext");
        this.b = new SoloShowWindow(r7, r4, this);
        if (r0.element == true) goto L7;
        this.b = null;
        m.l("SoloShowController", "启动游戏失败", new Object[0]);
        ToastUtils.l(com.yy.base.g.b, R.string.error_status_tips);
        return;
    L7:
        m.l("SoloShowController", "push window " + this.b, new Object[0]);
        this.mWindowMgr.r(this.b, true);
        return;
    L9:
        if (r7.g() == null) goto L19;
        com.duowan.hiyo.dress.base.b r1 = (com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class);
        SoloShowType r3 = r7.m();
        SoloShowType r5 = SoloShowType.OpenDressPvp;
        if (r3 != r5) goto L14;
        r1.uf();
        xO().Dg(r5, this.d);
        return;
    L14:
        if (r1.Yc() == false) goto L21;
        com.duowan.hiyo.dress.base.bean.g.a r6 = com.duowan.hiyo.dress.base.bean.g.n;
        Map<String, Object> r8 = r7.g();
        Intrinsics.e(r8);
        r1.s0(r6.a(r8));
        return;
    L21:
        return;
    }

    public final void BO(@NotNull com.duowan.hiyo.soloshow.base.g r6, @Nullable ViewGroup r7, @NotNull e0 r8) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r8, "panelLayer");
        com.yy.yylite.commonbase.hiido.i.J("soloshow/window", 0, "0", wO());
        this.d = r6.i();
        xO().jt(r6, r7, r8, new b(this));
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        int r0 = r5.what;
        if (r0 != com.yy.appbase.a.q.a) goto L8;
        Object r6 = r5.obj;
        if ((r6 instanceof com.duowan.hiyo.soloshow.base.g) == false) goto L21;
        Intrinsics.f(r6, "null cannot be cast to non-null type com.duowan.hiyo.soloshow.base.OpenSoloShowParam");
        zO((com.duowan.hiyo.soloshow.base.g) r6);
        return;
    L21:
        return;
    L8:
        if (r0 != com.yy.appbase.a.q.d) goto L15;
        Object r7 = r5.obj;
        if ((r7 instanceof Boolean) == false) goto L23;
        SoloShowWindow r1 = this.b;
        if (r1 == null) goto L24;
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Boolean");
        r1.setGameInterceptBackKey(((Boolean) r7).booleanValue());
        return;
    L24:
        return;
    L23:
        return;
    L15:
        if (r0 != com.yy.appbase.a.q.c) goto L18;
        com.yy.yylite.commonbase.hiido.i.J("soloshow/window", 0, "1", wO());
        CO();
        return;
    L18:
        if (r0 != com.yy.appbase.a.q.b) goto L27;
        xO().zp(this.d);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        super.notify(r3);
        if (r3 != null) goto L5;
    L7:
        boolean r4 = false;
    L8:
        if (r4 == false) goto L17;
        SoloShowWindow r5 = this.b;
        if (r5 == null) goto L12;
        Boolean r6 = Boolean.valueOf(r5.isAttachToWindow());
    L14:
        if (com.yy.appbase.extension.a.a(r6) == false) goto L18;
        m.l("SoloShowController", "onChannelWindowShow", new Object[0]);
        yO();
        return;
    L18:
        return;
    L12:
        r6 = null;
        goto L14
    L17:
        return;
    L5:
        if (r3.a != com.yy.appbase.notify.a.c0) goto L7;
        r4 = true;
        goto L8
    }

    @Override // com.yy.framework.core.b
    public boolean onWindowBackKeyEvent() {
        m.l("SoloShowController", "onWindowBackKeyEvent", new Object[0]);
        yO();
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r3) {
        super.onWindowDetach(r3);
        SoloShowWindow r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (Intrinsics.c(r0, r3) == false) goto L9;
        m.l("SoloShowController", "onWindowDetach:" + this.b, new Object[0]);
        this.b = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@Nullable AbstractWindow r9) {
        super.onWindowHidden(r9);
        m.l("SoloShowController", "onWindowHidden", new Object[0]);
        if (com.yy.hiyo.game.framework.engine.d.h(((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).kO()) != 1) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L27;
        AbstractWindow r5 = getCurrentWindow();
        String r6 = null;
        if (r5 == null) goto L10;
        String r7 = r5.getName();
    L12:
        if (Intrinsics.c(r7, "Ablum") == true) goto L28;
        AbstractWindow r8 = getCurrentWindow();
        if (r8 == null) goto L17;
        r6 = r8.getName();
    L17:
        if (Intrinsics.c(r6, "DiySelectWindow") == true) goto L29;
        if (r2 == true) goto L20;
        return;
    L20:
        if (this.c == false) goto L22;
        return;
    L22:
        if (com.yy.hiyo.game.framework.engine.d.h(((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).kO()) != 1) goto L32;
        m.l("SoloShowController", "useUnity single process onBackWindow", new Object[0]);
        if (Intrinsics.c(r9, this.b) == false) goto L33;
        yO();
        return;
    L33:
        return;
    L32:
        return;
    L29:
        return;
    L28:
        return;
    L10:
        r7 = null;
        goto L12
    L27:
        return;
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r3) {
        super.onWindowShown(r3);
        m.l("SoloShowController", "onWindowShown", new Object[0]);
    }
}
