package com.yy.hiyo.channel.component.act.scrollact;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.j4;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class f extends g implements c {

    @NotNull
    public static final a B = null;

    @NotNull
    private final Runnable A;

    @NotNull
    private final Context m;
    private final int n;
    private final int o;

    @NotNull
    private final Function0<Integer> p;
    private final int q;

    @Nullable
    private com.yy.hiyo.channel.module.js.a r;
    private boolean s;
    private boolean t;

    @NotNull
    private String u;
    private int v;
    private int w;
    private int x;

    @Nullable
    private com.yy.hiyo.channel.component.act.scrollact.a y;

    @NotNull
    private final j4 z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        B = new a(null);
    }

    public f(@NotNull Context r3, int r4, int r5, boolean r6, @NotNull Function0<Integer> r7) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r7, "hCallback");
        super(r3);
        this.m = r3;
        this.n = r4;
        this.o = r5;
        this.p = r7;
        this.q = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        this.s = true;
        this.t = r6;
        this.u = "";
        this.v = w0.d(10);
        this.w = w0.d(100);
        this.x = w0.d(CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        j4 r10 = j4.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…iewPagerBinding::inflate)");
        this.z = r10;
        this.A = new e(this);
        r10.b.cd(this.q);
        r10.b.dd(6);
        r10.b.Nc(true);
        setScrollCallback(this);
        U();
        if (com.yy.base.g.f == false) goto L13;
        setBackgroundColor(x0.b(R.color.red_ff40_40a));
        return;
    L13:
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = j4.b(r11, this);
        goto L7
    }

    public static /* synthetic */ void T(f r0) {
        b0(r0);
    }

    private final float V(float r2) {
        return (a1.f().m() - r2) - com.yy.appbase.f.B;
    }

    private final float W(float r2) {
        if (this.t == false) goto L8;
        int r0 = this.p.invoke().intValue();
        if (r0 >= 0) goto L7;
        r0 = a1.f().e();
    L7:
        float r1 = r0 - r2;
        int r3 = w0.d(50);
    L10:
        return r1 - r3;
    L8:
        r1 = a1.f().e() - r2;
        r3 = this.x;
        goto L10
    }

    private final void Y() {
        if (this.s == true) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.module.js.a r0 = this.r;
        if (r0 != null) goto L8;
        float r1 = this.n;
        int r2 = this.o;
    L9:
        Z(r1, r2);
        return;
    L8:
        Intrinsics.e(r0);
        r1 = w0.d(r0.e());
        com.yy.hiyo.channel.module.js.a r3 = this.r;
        Intrinsics.e(r3);
        r2 = w0.d(r3.b());
        goto L9
    }

    private final void Z(float r3, float r4) {
        float r5 = V(r3);
        float r6 = W(r4);
        if (r5 >= 0.0f) goto L6;
        r5 = 0.0f;
    L6:
        if (r6 >= 0.0f) goto L8;
        r6 = 0.0f;
    L8:
        b1((int) r5, (int) r6);
        this.s = true;
        setVisibility(0);
        u.Z(this.A);
    }

    private static final void b0(f r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.l("ScrollActView", "timeOutDefaultRunnable", new Object[0]);
        r3.Y();
    }

    public final void U() {
        setLayoutParams(new RelativeLayout.LayoutParams(this.n, this.o + this.v));
        setVisibility(4);
        u.X(this.A, 3000);
    }

    public final void X(@Nullable List<ActivityAction> r2, @NotNull b r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if (r2 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L15;
        com.yy.hiyo.channel.component.act.scrollact.a r4 = this.y;
        if (r4 == null) goto L21;
        r4.j(r.m());
        return;
    L21:
        return;
    L15:
        if (this.y != null) goto L17;
        com.yy.hiyo.channel.component.act.scrollact.a r1 = new com.yy.hiyo.channel.component.act.scrollact.a(r3);
        this.y = r1;
        this.z.b.Vc(r1);
    L17:
        com.yy.hiyo.channel.component.act.scrollact.a r5 = this.y;
        if (r5 == null) goto L22;
        Intrinsics.e(r2);
        r5.j(r2);
        return;
    L22:
        return;
    L5:
        if (r2.isEmpty() == true) goto L8;
        r0 = false;
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.act.scrollact.g, com.yy.hiyo.channel.base.widget.BaseScrollView, com.yy.hiyo.channel.component.act.scrollact.c
    public void b1(int r3, int r4) {
        this.s = false;
        if ((getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L6;
        ViewGroup.LayoutParams r0 = getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) r0;
        r1.setMarginStart(r3);
        r1.topMargin = r4;
        setLayoutParams(r1);
        return;
    }

    public final void c0(int r2) {
        if (r2 == this.w) goto L6;
        this.w = r2;
        this.x = (a1.f().e() - r2) + w0.d(100);
        Y();
        return;
    }

    public final void d0(boolean r3) {
        this.t = r3;
        if (this.s == true) goto L5;
        return;
    L5:
        if (r3 == true) goto L7;
        this.x = w0.d(CrashConfig.DEFAULT_MAX_NO_OF_LINES);
    L8:
        setVisibility(4);
        u.Z(this.A);
        u.X(this.A, 3000);
        return;
    L7:
        this.w = w0.d(100);
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.act.scrollact.c
    public void g1() {
        com.yy.hiyo.channel.component.act.b.a.c(this.u, "");
    }

    @Override // com.yy.hiyo.channel.component.act.scrollact.g, com.yy.hiyo.channel.base.widget.BaseScrollView, com.yy.hiyo.channel.component.act.scrollact.c
    public int getContainerHeight() {
        return getHeight();
    }

    @Override // com.yy.hiyo.channel.component.act.scrollact.g, com.yy.hiyo.channel.base.widget.BaseScrollView, com.yy.hiyo.channel.component.act.scrollact.c
    public int getContainerLeft() {
        return getLeft();
    }

    @Override // com.yy.hiyo.channel.component.act.scrollact.g, com.yy.hiyo.channel.base.widget.BaseScrollView, com.yy.hiyo.channel.component.act.scrollact.c
    public int getContainerTop() {
        return getTop();
    }

    @Override // com.yy.hiyo.channel.component.act.scrollact.g, com.yy.hiyo.channel.base.widget.BaseScrollView, com.yy.hiyo.channel.component.act.scrollact.c
    public int getContainerWidth() {
        return getWidth();
    }

    public final int getDefaultH() {
        return this.o;
    }

    public final int getDefaultW() {
        return this.n;
    }

    @NotNull
    public final Function0<Integer> getHCallback() {
        return this.p;
    }

    @NotNull
    public final Context getMContext() {
        return this.m;
    }

    @Override // com.yy.hiyo.channel.component.act.scrollact.g, com.yy.hiyo.channel.base.widget.BaseScrollView, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull com.yy.hiyo.channel.module.js.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        this.r = r4;
        if (r4 == null) goto L15;
        ViewGroup.LayoutParams r0 = getLayoutParams();
        if (r0 == null) goto L14;
        if (r4.e() <= 0.0f) goto L10;
        r0.width = w0.d(r4.e());
    L10:
        if (r4.b() <= 0.0f) goto L12;
        r0.height = w0.d(r4.b()) + this.v;
    L12:
        setLayoutParams(r0);
        r4.c();
        goto L15
    L14:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    L15:
        Y();
    }

    public final void setRoomId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        this.u = r2;
    }
}
