package com.yy.hiyo.channel.plugins.teamup.seat;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.ka;
import com.yy.appbase.unifyconfig.config.yb;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.TeamUpRank;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.holder.h;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends h<SeatItem> {

    @NotNull
    public static final C1658a S = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a M;

    @NotNull
    private final YYTextView N;

    @NotNull
    private final YYImageView O;

    @NotNull
    private final YYImageView P;
    private final int Q;

    @NotNull
    private String R;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.teamup.seat.a$a, reason: collision with other inner class name */
    public static final class C1658a {
        private C1658a() {
        }

        public /* synthetic */ C1658a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        S = new C1658a(null);
    }

    public a(@NotNull View r2, @NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r2, r3);
        this.M = new com.yy.base.event.kvo.helper.a(this);
        View r4 = r2.findViewById(R.id.gameLevel);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.gameLevel)");
        this.N = (YYTextView) r4;
        View r5 = r2.findViewById(R.id.avatar_bg);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.avatar_bg)");
        this.O = (YYImageView) r5;
        View r6 = r2.findViewById(R.id.seatItemBg);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.seatItemBg)");
        this.P = (YYImageView) r6;
        this.Q = w0.d(10.0f);
        this.R = "";
    }

    private final void A0(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        k.H(this.N);
        this.N.setText(r2);
        YYTextView r3 = this.N;
        int r0 = 0;
    L6:
        r3.setVisibility(r0);
        return;
    L5:
        r3 = this.N;
        r0 = 8;
        goto L6
    }

    private final void B0(long r9, String r11) {
        yb.a r0 = yb.b;
        ka r1 = r0.b(z0());
        boolean r2 = r0.c();
        String r3 = null;
        if (r1 == null) goto L5;
        String r4 = r1.c();
    L7:
        if (TextUtils.isEmpty(r4) == true) goto L24;
        this.P.setVisibility(0);
        if (r1 == null) goto L11;
        String r5 = r1.c();
    L13:
        if (Intrinsics.c(r5, this.R) == false) goto L15;
        if (r2 == true) goto L15;
    L25:
        YYImageView r10 = this.O;
        if (r9 <= 0) goto L31;
        r10.setVisibility(0);
        YYImageView r12 = this.O;
        StringBuilder r13 = new StringBuilder();
        if (r1 == null) goto L30;
        r3 = r1.a();
    L30:
        r13.append(r3);
        r13.append(x1.s(75));
        g.Q(r12, r13.toString());
    L33:
        if (TextUtils.isEmpty(r11) == true) goto L36;
        this.O.setVisibility(8);
        return;
    L36:
        return;
    L31:
        r10.setVisibility(8);
    L15:
        if (r1 == null) goto L18;
        String r6 = r1.c();
        if (r6 == null) goto L18;
    L19:
        this.R = r6;
        YYImageView r7 = this.P;
        if (r1 == null) goto L22;
        String r8 = r1.c();
    L23:
        g.Q(r7, r8);
        goto L25
    L22:
        r8 = null;
    L18:
        r6 = "";
        goto L19
    L11:
        r5 = null;
        goto L13
    L24:
        this.P.setVisibility(8);
        goto L25
    L5:
        r4 = null;
        goto L7
    }

    @KvoMethodAnnotation(name = "kvo_gid_rank", sourceClass = TeamUpRank.class, thread = 1)
    private final void updateRank(com.yy.base.event.kvo.b r2) {
        e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source()");
        A0(((TeamUpRank) r3).getRank());
    }

    private final String z0() {
        String r0 = this.b.getChannel().R2().yf().getPluginId();
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected void C(@Nullable String r3) {
        super.C(r3);
        B0(((SeatItem) getData()).uid, r3);
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected void D() {
        super.D();
        this.z.add(Integer.valueOf(R.id.avatar_bg));
        this.A.add(Integer.valueOf(R.id.gameLevel));
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected int J(@Nullable SeatItem r3) {
        ka r0 = yb.b.b(z0());
        if (r0 == null) goto L5;
        String r1 = r0.c();
    L7:
        if (TextUtils.isEmpty(r1) == false) goto L10;
        return super.J(r3);
    L10:
        return w0.d(125.0f);
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected void V() {
        this.d.setMaxWidth(w0.n(44.0f));
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    public void X(@NotNull SeatItem r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        B0(r8.uid, "");
        super.X(r8);
        ka r1 = yb.b.b(z0());
        if (r1 == null) goto L5;
        String r2 = r1.c();
    L7:
        if (TextUtils.isEmpty(r2) == false) goto L10;
    L8:
        this.N.setVisibility(8);
        return;
    L10:
        if (r8.uid <= 0) goto L12;
        TeamUpRank r9 = ((m1) ServiceManagerProxy.getService(m1.class)).jD(r8.uid, z0());
        A0(r9.getRank());
        this.M.d(r9);
        ((m1) ServiceManagerProxy.getService(m1.class)).bm(r9);
        return;
    L12:
        this.M.a();
        goto L8
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        X((SeatItem) r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected void t0(@Nullable SeatItem r8) {
        ka r0 = yb.b.b(z0());
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.e();
    L6:
        if (r0 == null) goto L9;
        r1 = r0.d();
    L9:
        if (TextUtils.isEmpty(r2) == false) goto L11;
    L24:
        super.t0(r8);
        return;
    L11:
        if (TextUtils.isEmpty(r1) == true) goto L24;
        if (r8 == null) goto L16;
        long r5 = r8.uid;
    L18:
        if (r5 > 0) goto L26;
        CircleImageView r3 = this.g.getCircleImageView();
        StringBuilder r4 = new StringBuilder();
        Intrinsics.e(r8);
        if (r8.isLocked() == true) goto L23;
        r2 = r1;
    L23:
        r4.append(r2);
        r4.append(x1.s(75));
        g.Q(r3, r4.toString());
        return;
    L26:
        return;
    L16:
        r5 = 0;
        goto L18
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected void v0() {
        this.d.setMaxWidth(w0.n(28.0f));
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected void x0() {
        this.i.setVisibility(8);
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected void y0(@Nullable YYTextView r3) {
        if (r3 == null) goto L5;
        ViewGroup.LayoutParams r0 = r3.getLayoutParams();
        r0.width = this.Q;
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        r4.height = this.Q;
        return;
    }
}
