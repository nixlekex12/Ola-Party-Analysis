package com.yy.hiyo.channel.creator.window;

import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.p1;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.cbase.module.radio.beauty.f;
import com.yy.hiyo.channel.cbase.module.radio.beauty.h;
import com.yy.hiyo.channel.cbase.module.radio.mask.ChannelMode;
import com.yy.hiyo.channel.cbase.module.radio.mask.e;
import com.yy.hiyo.channel.creator.RoomCreatorController;
import com.yy.hiyo.channel.creator.page.y;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.inform.srv.mgr.PunishType;
import net.ihago.money.api.mask.ExpressionClassify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RoomCreateWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    public static final a n = null;

    @NotNull
    private static final String o = null;

    @NotNull
    private final FragmentActivity a;

    @NotNull
    private final y b;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.beauty.b c;

    @Nullable
    private h d;

    @Nullable
    private f f;
    private int g;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.mask.d h;

    @Nullable
    private e i;
    private boolean j;
    private boolean k;
    private boolean l;

    @NotNull
    private final j m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ RoomCreateWindow a;

        b(RoomCreateWindow r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(RoomCreateWindow r0) {
            c(r0);
        }

        private static final void c(RoomCreateWindow r3) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            com.yy.hiyo.channel.creator.adapter.a r0 = r3.getCurrentPage();
            boolean r1 = false;
            if (r0 != null) goto L5;
        L7:
            if (r1 == false) goto L13;
            f r2 = RoomCreateWindow.uc(r3);
            if (r2 == null) goto L11;
            r2.b0();
        L11:
            RoomCreateWindow.Ac(r3);
            return;
        L13:
            return;
        L5:
            if (r0.getType() != 3) goto L7;
            r1 = true;
            goto L7
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            b(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            m.l(RoomCreateWindow.wc(), "initBeautyService fail errCode:" + r3 + " msg:" + r4, new Object[0]);
        }

        public void b(@Nullable Boolean r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L5;
            m.l(RoomCreateWindow.wc(), "data==true initBeautyService connectOrangeFilter", new Object[0]);
            final RoomCreateWindow r5 = this.a;
            u.X(new com.yy.hiyo.channel.creator.window.a(r5), 500);
            return;
        L5:
            m.l(RoomCreateWindow.wc(), "initBeautyService fail data==false", new Object[0]);
        }
    }

    public static final class c implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ RoomCreateWindow a;

        c(RoomCreateWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            RoomCreateWindow.xc(this.a, true);
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.hiyo.channel.cbase.module.radio.mask.a {
        d() {
        }

        @Override // com.yy.hiyo.channel.cbase.module.radio.mask.a
        public void a() {
        }

        @Override // com.yy.hiyo.channel.cbase.module.radio.mask.a
        public void b(int r3, @NotNull ChannelMode r4) {
            Intrinsics.checkNotNullParameter(r4, "mode");
            m.l(RoomCreateWindow.wc(), "show video select mask:" + r3, new Object[0]);
            SharedPreferences.Editor r5 = com.yy.hiyo.voice.base.channelvoice.c.a.b().edit();
            Intrinsics.checkNotNullExpressionValue(r5, "editor");
            r5.putInt("radio_mask_id", r3);
            r5.apply();
        }

        @Override // com.yy.hiyo.channel.cbase.module.radio.mask.a
        public void d() {
        }
    }

    static {
        n = new a(null);
        o = "RoomCreatorWindow";
    }

    public RoomCreateWindow(@NotNull FragmentActivity r3, @NotNull RoomCreatorController r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "controller");
        super(r3, r4, "RoomCreateWindow");
        this.a = r3;
        this.g = -1;
        this.l = true;
        this.m = k.b(RoomCreateWindow$createService$2.INSTANCE);
        y r1 = new y(r3, r4);
        this.b = r1;
        getBaseLayer().addView(r1, -1, -1);
        if (p1.b.a() == true) goto L5;
        Fc();
    L5:
        this.mWindowInfo.Z(false);
    }

    public static final /* synthetic */ void Ac(RoomCreateWindow r0) {
        r0.Nc();
    }

    private final void Fc() {
        if (this.i != null) goto L5;
        this.i = new e(ChannelMode.NONE);
    L5:
        e r0 = this.i;
        if (r0 == null) goto L9;
        r0.j(ExpressionClassify.ClassifyNone.getValue());
        return;
    }

    private final void Ic() {
        if (this.k == false) goto L5;
        return;
    L5:
        com.yy.hiyo.videorecord.u r0 = (com.yy.hiyo.videorecord.u) ServiceManagerProxy.c().U(com.yy.hiyo.videorecord.u.class);
        if (r0 == null) goto L9;
        r0.fC(new c(this));
        return;
    }

    private final void Nc() {
        int r0 = com.yy.hiyo.voice.base.channelvoice.c.a.b().getInt("radio_mask_id", -1);
        m.l(o, "useMask mask id:" + r0, new Object[0]);
        if (r0 == (-1)) goto L6;
        Ic();
        com.hgrouter.service.b r1 = ServiceManagerProxy.getService(com.yy.hiyo.videoeffect.orangefilter.a.class);
        Intrinsics.checkNotNullExpressionValue(r1, "getService(IOrangeFilterService::class.java)");
        com.yy.hiyo.videoeffect.orangefilter.a.C2430a.a((com.yy.hiyo.videoeffect.orangefilter.a) r1, r0, null, 2, null);
        return;
    }

    private final com.yy.hiyo.channel.creator.service.c getCreateService() {
        return (com.yy.hiyo.channel.creator.service.c) this.m.getValue();
    }

    public static final /* synthetic */ f uc(RoomCreateWindow r0) {
        return r0.f;
    }

    public static final /* synthetic */ String wc() {
        return o;
    }

    public static final /* synthetic */ void xc(RoomCreateWindow r0, boolean r1) {
        r0.k = r1;
    }

    public final void Bc() {
        m.l(o, "destroyOrangeFilter", new Object[0]);
        f r0 = this.f;
        if (r0 == null) goto L5;
        r0.n1();
    L5:
        this.f = null;
    }

    @Nullable
    public final com.yy.hiyo.channel.creator.adapter.a Cc(int r2) {
        return this.b.qc(r2);
    }

    public final void Ec(int r5) {
        String r0 = o;
        m.l(r0, "initBeautyService", new Object[0]);
        this.g = r5;
        if (this.f != null) goto L5;
        this.f = new com.yy.hiyo.channel.cbase.module.radio.beauty.e(r5, new b(this));
        return;
    L5:
        m.l(r0, "initBeautyService connectOrangeFilter", new Object[0]);
        f r6 = this.f;
        if (r6 == null) goto L8;
        r6.b0();
    L8:
        Nc();
    }

    public final void Jc() {
        if (this.c != null) goto L6;
        this.c = new com.yy.hiyo.channel.cbase.module.radio.beauty.b(this.a, this);
    L6:
        if (this.d != null) goto L9;
        this.d = new com.yy.hiyo.channel.cbase.module.radio.beauty.j();
    L9:
        if (this.f != null) goto L11;
        this.f = new com.yy.hiyo.channel.cbase.module.radio.beauty.e(this.g, null);
    L11:
        h r0 = this.d;
        if (r0 == null) goto L14;
        com.yy.hiyo.channel.cbase.module.radio.beauty.b r1 = this.c;
        Intrinsics.e(r1);
        r0.d(r1);
    L14:
        f r2 = this.f;
        if (r2 == null) goto L17;
        com.yy.hiyo.channel.cbase.module.radio.beauty.b r3 = this.c;
        Intrinsics.e(r3);
        r2.o1(r3);
    L17:
        com.yy.hiyo.channel.cbase.module.radio.beauty.b r4 = this.c;
        if (r4 == null) goto L21;
        r4.K3();
        return;
    }

    public final void K4() {
        this.b.K4();
        m.l(o, "MyRoomCreatorWindow hidePage", new Object[0]);
    }

    public final void Kc() {
        if (this.h != null) goto L5;
        this.h = new com.yy.hiyo.channel.cbase.module.radio.mask.d(this.a);
    L5:
        com.yy.hiyo.channel.cbase.module.radio.mask.d r0 = this.h;
        if (r0 == null) goto L9;
        r0.x(this);
    L9:
        if (this.i != null) goto L11;
        this.i = new e(ChannelMode.NONE);
    L11:
        e r1 = this.i;
        if (r1 == null) goto L14;
        r1.m(new d());
    L14:
        e r2 = this.i;
        if (r2 == null) goto L17;
        com.yy.hiyo.channel.cbase.module.radio.mask.d r3 = this.h;
        Intrinsics.e(r3);
        r2.n(r3);
    L17:
        e r4 = this.i;
        if (r4 == null) goto L21;
        r4.o(ExpressionClassify.ClassifyNone.getValue());
        return;
    }

    public final void Mc() {
        m.l(o, "showSnapShot", new Object[0]);
        com.yy.hiyo.channel.creator.adapter.a r0 = getCurrentPage();
        if (r0 == null) goto L6;
        r0.F6();
        return;
    }

    public final void T5() {
        this.b.T5();
        m.l(o, "MyRoomCreatorWindow showPage", new Object[0]);
    }

    @Nullable
    public final com.yy.hiyo.channel.creator.adapter.a getCurrentPage() {
        return this.b.getCurrentPage();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h = null;
        this.c = null;
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        m.l(o, "MyRoomCreatorWindow onHidden", new Object[0]);
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        String r0 = o;
        m.l(r0, "MyRoomCreatorWindow onShown", new Object[0]);
        setSoftInputMode(34);
        m.l(r0, "MyRoomCreatorWindow softInputMode:" + getSoftInputMode(), new Object[0]);
        if (this.l == false) goto L7;
        com.yy.hiyo.report.base.a r1 = (com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class);
        if (r1 == null) goto L7;
        r1.om(new PunishType[]{PunishType.PT_ENTER_SHOW});
    L7:
        this.l = false;
    }

    @Override // com.yy.appbase.room.b
    public boolean s7() {
        return this.j;
    }

    public final void setDisableChannelMini(boolean r1) {
        this.j = r1;
    }
}
