package com.yy.hiyo.channel.plugins.multivideo.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class j0 extends com.yy.hiyo.channel.plugins.multivideo.view.a {

    @NotNull
    public static final a f = null;
    public View d;
    private boolean e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.service.callback.t {
        final /* synthetic */ j0 a;

        b(j0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r6) {
            Intrinsics.checkNotNullParameter(r6, "userInfo");
            com.yy.base.logger.m.l("RoundMicView", "onUISuccess", new Object[0]);
            j0 r1 = this.a;
            com.yy.base.logger.m.l("RoundMicView", "userInfo " + r6.get(0).avatar, new Object[0]);
            com.yy.base.imageloader.g.Q((ImageView) r1.k().findViewById(R.id.iv_avatar), r6.get(0).avatar + x1.s(75));
        }
    }

    static {
        f = new a(null);
    }

    public j0() {
    }

    public static /* synthetic */ void i(UserInfoKS r0, j0 r1) {
        l(r0, r1);
    }

    public static /* synthetic */ void j(q r0, long r1, View r3) {
        m(r0, r1, r3);
    }

    private static final void l(UserInfoKS r4, j0 r5) {
        Intrinsics.checkNotNullParameter(r4, "$userInfoKS");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.base.logger.m.l("RoundMicView", "onUISuccess", new Object[0]);
        com.yy.base.logger.m.l("RoundMicView", "userInfo " + r4.avatar, new Object[0]);
        com.yy.base.imageloader.g.Q((ImageView) r5.k().findViewById(R.id.iv_avatar), r4.avatar + x1.s(75));
    }

    private static final void m(q r0, long r1, View r3) {
        if (r0 == null) goto L5;
        r0.a(r1);
        return;
    }

    private final boolean n() {
        return ViewExtensionsKt.g(k());
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.view.p
    public void a(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.view.p
    public void b(boolean r3) {
        if (n() == false) goto L5;
        return;
    L5:
        RecycleImageView r0 = (RecycleImageView) k().findViewById(R.id.ivRingBg);
        if (r3 == true) goto L8;
    L10:
        int r4 = R.drawable.bg_round_mic;
    L11:
        r0.setBackground(x0.e(r4));
        return;
    L8:
        if (this.e == true) goto L10;
        r4 = R.drawable.bg_round_mic_specking;
        goto L11
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.view.p
    public void d(int r8) {
        if (n() == false) goto L5;
        return;
    L5:
        long r0 = r8;
        if (com.yy.hiyo.channel.base.e0.e(r0) == false) goto L10;
        this.e = true;
        ((YYImageView) k().findViewById(R.id.ivMic)).setVisibility(0);
        com.yy.base.imageloader.g.P((ImageView) k().findViewById(R.id.ivMic), R.drawable.icon_seat_mute_mic);
        ((RecycleImageView) k().findViewById(R.id.ivRingBg)).setBackground(x0.e(R.drawable.bg_round_mic));
        return;
    L10:
        if (com.yy.hiyo.channel.base.e0.d(r0) == false) goto L13;
        this.e = true;
        ((YYImageView) k().findViewById(R.id.ivMic)).setVisibility(0);
        com.yy.base.imageloader.g.P((ImageView) k().findViewById(R.id.ivMic), R.drawable.icon_seat_close_mic);
        ((RecycleImageView) k().findViewById(R.id.ivRingBg)).setBackground(x0.e(R.drawable.bg_round_mic));
        return;
    L13:
        this.e = false;
        ((RecycleImageView) k().findViewById(R.id.ivMic)).setVisibility(8);
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.view.p
    @NotNull
    public View getView() {
        return k();
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.view.a
    public void h(final long r7, @NotNull Context r9, @Nullable final q r10) {
        Intrinsics.checkNotNullParameter(r9, "ctx");
        super.h(r7, r9, r10);
        View r11 = View.inflate(g(), R.layout.layout_round_mic_view, null);
        Intrinsics.checkNotNullExpressionValue(r11, "inflate(context, R.layou…out_round_mic_view, null)");
        o(r11);
        final UserInfoKS r12 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r7);
        Intrinsics.checkNotNullExpressionValue(r12, "getService(IUserInfoServ…        .getUserInfo(uid)");
        if (r12.ver <= 0) goto L5;
        com.yy.base.taskexecutor.u.W(new h0(r12, this));
    L6:
        k().setOnClickListener(new i0(r10, r7));
        return;
    L5:
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(r7, new b(this));
        goto L6
    }

    @NotNull
    public final View k() {
        View r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mView");
        return null;
    }

    public final void o(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }
}
