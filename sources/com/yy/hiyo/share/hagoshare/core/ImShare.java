package com.yy.hiyo.share.hagoshare.core;

import android.util.Pair;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.im.l;
import com.yy.hiyo.im.n;
import com.yy.hiyo.im.r;
import com.yy.hiyo.share.hagoshare.data.BbsCardData;
import com.yy.hiyo.share.hagoshare.data.BigCardData;
import com.yy.hiyo.share.hagoshare.data.CardData;
import com.yy.hiyo.share.hagoshare.data.ImageCardData;
import com.yy.hiyo.share.hagoshare.data.SmallCardData;
import com.yy.hiyo.share.hagoshare.data.TextCardData;
import kotlin.Unit;
import kotlin.jvm.functions.o;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ImShare implements b {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    public static final class a implements y.e {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j a;
        final /* synthetic */ o<Integer, Boolean, String, String, Unit> b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;

        /* JADX WARN: Multi-variable type inference failed */
        a(com.yy.hiyo.channel.base.service.j r1, o<? super Integer, ? super Boolean, ? super String, ? super String, Unit> r2, int r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.channel.base.service.y.e
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            boolean r6 = false;
            m.d("ImDataFactory", "getInviteEnterToken onError:" + r3, new Object[0]);
            com.yy.hiyo.channel.base.service.plugin.a r7 = this.a.R2();
            if (r7 == null) goto L9;
            ChannelPluginData r8 = r7.yf();
            if (r8 == null) goto L9;
            if (r8.mode != 15) goto L9;
            r6 = true;
        L9:
            this.b.invoke(Integer.valueOf(this.c), Boolean.valueOf(r6), "", this.d);
        }

        @Override // com.yy.hiyo.channel.base.service.y.e
        public void onSuccess(@Nullable String r4, @Nullable String r5) {
            com.yy.hiyo.channel.base.service.plugin.a r6 = this.a.R2();
            boolean r0 = false;
            if (r6 == null) goto L9;
            ChannelPluginData r7 = r6.yf();
            if (r7 == null) goto L9;
            if (r7.mode != 15) goto L9;
            r0 = true;
        L9:
            this.b.invoke(Integer.valueOf(this.c), Boolean.valueOf(r0), r5, this.d);
        }
    }

    public ImShare() {
        this.a = k.b(ImShare$newImService$2.INSTANCE);
        this.b = k.b(ImShare$userService$2.INSTANCE);
    }

    public static /* synthetic */ void b(BbsCardData r0, ImShare r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void c(BigCardData r0, ImShare r1) {
        t(r0, r1);
    }

    public static /* synthetic */ void d(SmallCardData r0, ImShare r1) {
        x(r0, r1);
    }

    public static /* synthetic */ void e(TextCardData r0, UserInfoKS r1, ImShare r2) {
        z(r0, r1, r2);
    }

    public static /* synthetic */ void f(String r0, long r1, UserInfoKS r3, ImShare r4) {
        l(r0, r1, r3, r4);
    }

    public static /* synthetic */ void g(String r0, ImShare r1, long r2) {
        k(r0, r1, r2);
    }

    public static /* synthetic */ void h(ImageCardData r0, UserInfoKS r1, ImShare r2) {
        v(r0, r1, r2);
    }

    public static final /* synthetic */ void i(ImShare r0, SmallCardData r1, int r2, boolean r3, String r4, String r5) {
        r0.p(r1, r2, r3, r4, r5);
    }

    private final void j(final String r2, final long r3) {
        u.X(new e(r2, this, r3), 500);
    }

    private static final void k(final String r7, final ImShare r8, final long r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (CommonExtensionsKt.k(r7) == false) goto L6;
        final UserInfoKS r5 = r8.o().u3(r9);
        Intrinsics.checkNotNullExpressionValue(r5, "userService.getUserInfo(toUserId)");
        u.q(new j(r7, r9, r5, r8));
        return;
    }

    private static final void l(String r11, long r12, UserInfoKS r14, ImShare r15) {
        Intrinsics.checkNotNullParameter(r14, "$user");
        Intrinsics.checkNotNullParameter(r15, "this$0");
        n r1 = n.a;
        String r0 = r14.avatar;
        if (r0 != null) goto L5;
        String r5 = "";
    L6:
        String r16 = r14.nick;
        if (r16 != null) goto L9;
        String r6 = "";
    L10:
        Pair r13 = n.K(r1, r11, r12, r5, r6, null, false, 48, null);
        l r2 = r15.n();
        Intrinsics.checkNotNullExpressionValue(r2, "newImService");
        l.a.a(r2, (com.yy.hiyo.im.base.m) r13.first, (ImMessageDBBean) r13.second, null, 4, null);
        return;
    L9:
        r6 = r16;
        goto L10
    L5:
        r5 = r0;
        goto L6
    }

    private final void m(String r5, o<? super Integer, ? super Boolean, ? super String, ? super String, Unit> r6) {
        String r0 = null;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class);     // Catch: IllegalArgumentException -> L7
        if (r1 == null) goto L9;
        com.yy.hiyo.channel.base.service.j r7 = r1.tm(r5);     // Catch: IllegalArgumentException -> L7
    L10:
        if (r7 == null) goto L16;
        com.yy.hiyo.channel.base.service.plugin.a r2 = r7.R2();
        if (r2 == null) goto L16;
        ChannelPluginData r3 = r2.yf();
        if (r3 == null) goto L16;
        int r4 = r3.mode;
    L17:
        if (r7 == null) goto L25;
        y r8 = r7.x();
        if (r8 == null) goto L25;
        ChannelDetailInfo r9 = r8.a1();
        if (r9 == null) goto L25;
        ChannelInfo r10 = r9.baseInfo;
        if (r10 == null) goto L25;
        r0 = r10.name;
    L25:
        if (r7 == null) goto L27;
        r7.x().H5(new a(r7, r6, r4, r0));
        return;
    L27:
        r6.invoke(Integer.valueOf(r4), Boolean.FALSE, "", r0);
        return;
    L16:
        r4 = -1;
    L9:
        r7 = null;
    L7:
        e = move-exception;
        m.d("ImShare", "IllegalArgumentException:" + e, new Object[0]);
        goto L9
    }

    private final l n() {
        return (l) this.a.getValue();
    }

    private final g0 o() {
        return (g0) this.b.getValue();
    }

    private final void p(SmallCardData r21, int r22, boolean r23, String r24, String r25) {
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r0 = n.a.G(r21.getToUid(), r21.getImage(), r21.getId(), r21.getJumpUrl(), r21.getTitle(), r21.getContent(), r21.getSubTitle(), r21.getType(), r21.getSource(), r21.isCircleIcon(), r21.getPluginId(), r22, r21.getSmallUrl(), r23, com.yy.hiyo.share.base.utils.a.a.a(r21.getType()), r21.getInvitationCode(), r24, r25);
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L9;
        r r2 = (r) r1.U(r.class);
        if (r2 == null) goto L9;
        l r3 = r2.wx();
        if (r3 == null) goto L9;
        r3.c((com.yy.hiyo.im.base.m) r0.first, (ImMessageDBBean) r0.second, null);
    L9:
        j(r21.getInput(), r21.getToUid());
    }

    private final void q(final BbsCardData r3) {
        if (Intrinsics.c(r3.getType(), "voice_channel") == false) goto L5;
        r3.setCircleIcon(true);
    L5:
        u.q(new d(r3, this));
    }

    private static final void r(BbsCardData r22, ImShare r23) {
        Intrinsics.checkNotNullParameter(r22, "$this_with");
        Intrinsics.checkNotNullParameter(r23, "this$0");
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L15;
        com.yy.hiyo.channel.base.l r2 = (com.yy.hiyo.channel.base.l) r1.U(com.yy.hiyo.channel.base.l.class);
        if (r2 == null) goto L15;
        com.yy.hiyo.channel.base.service.j r3 = r2.tm(r22.getId());
        if (r3 == null) goto L15;
        com.yy.hiyo.channel.base.service.plugin.a r4 = r3.R2();
        if (r4 == null) goto L15;
        ChannelPluginData r5 = r4.yf();
        if (r5 == null) goto L15;
        if (r5.mode != 15) goto L15;
        boolean r20 = true;
    L16:
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r6 = n.a.p(r22.getToUid(), r22.getImage(), r22.getId(), r22.getJumpUrl(), r22.getTitle(), r22.getContent(), r22.getSubTitle(), r22.getType(), r22.getSource(), r22.isCircleIcon(), r22.getPluginId(), r22.getSmallUrl(), r22.getExtra(), r22.getReverse(), r20, com.yy.hiyo.share.base.utils.a.a.a(r22.getType()));
        c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L23;
        r r8 = (r) r7.U(r.class);
        if (r8 == null) goto L23;
        l r9 = r8.wx();
        if (r9 == null) goto L23;
        r9.c((com.yy.hiyo.im.base.m) r6.first, (ImMessageDBBean) r6.second, null);
    L23:
        r23.j(r22.getInput(), r22.getToUid());
        return;
    L15:
        r20 = false;
        goto L16
    }

    private final void s(final BigCardData r2) {
        u.q(new h(r2, this));
    }

    private static final void t(BigCardData r13, ImShare r14) {
        Intrinsics.checkNotNullParameter(r13, "$this_with");
        Intrinsics.checkNotNullParameter(r14, "this$0");
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r0 = n.a.F(r13.getToUid(), r13.getImage(), r13.getId(), r13.getJumpUrl(), r13.getTitle(), r13.getContent(), r13.getButtonText(), true, r13.getType(), r13.getSource());
        l r1 = r14.n();
        Intrinsics.checkNotNullExpressionValue(r1, "newImService");
        l.a.a(r1, (com.yy.hiyo.im.base.m) r0.first, (ImMessageDBBean) r0.second, null, 4, null);
        r14.j(r13.getInput(), r13.getToUid());
    }

    private final void u(final ImageCardData r4) {
        g0 r0 = o();
        if (r0 == null) goto L5;
        final UserInfoKS r1 = r0.u3(r4.getToUid());
    L6:
        u.q(new g(r4, r1, this));
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void v(ImageCardData r23, UserInfoKS r24, ImShare r25) {
        Intrinsics.checkNotNullParameter(r23, "$this_with");
        Intrinsics.checkNotNullParameter(r25, "this$0");
        n r4 = n.a;
        String r5 = r23.getImage();
        String r8 = r23.getImage();
        long r9 = r23.getToUid();
        if (r24 == null) goto L5;
        String r6 = r24.avatar;
    L7:
        if (r6 != null) goto L9;
        String r11 = "";
    L10:
        if (r24 == null) goto L15;
        String r0 = r24.nick;
        if (r0 == null) goto L15;
        String r12 = r0;
    L16:
        Pair r1 = n.w(r4, r5, "", true, r8, r9, r11, r12, 0, 0, 0, "", 0, true, null, false, 16384, null);
        if (ServiceManagerProxy.d() == null) goto L25;
        c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L25;
        r r10 = (r) r7.U(r.class);
        if (r10 == null) goto L25;
        l r13 = r10.wx();
        if (r13 == null) goto L25;
        r13.c((com.yy.hiyo.im.base.m) r1.first, (ImMessageDBBean) r1.second, null);
    L25:
        r25.j(r23.getInput(), r23.getToUid());
        return;
    L15:
        r12 = "";
        goto L16
    L9:
        r11 = r6;
        goto L10
    L5:
        r6 = null;
        goto L7
    }

    private final void w(final SmallCardData r3) {
        if (Intrinsics.c(r3.getType(), "voice_channel") == false) goto L5;
        r3.setCircleIcon(true);
    L5:
        u.q(new f(r3, this));
    }

    private static final void x(final SmallCardData r7, final ImShare r8) {
        Intrinsics.checkNotNullParameter(r7, "$this_with");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (Intrinsics.c(r7.getType(), "activity") == false) goto L5;
        r8.p(r7, -1, false, "", "");
        return;
    L5:
        r8.m(r7.getId(), new ImShare$sendSmallCardMsg$1$1$1(r8, r7));
    }

    private final void y(final TextCardData r4) {
        g0 r0 = o();
        if (r0 == null) goto L5;
        final UserInfoKS r1 = r0.u3(r4.getToUid());
    L6:
        u.q(new i(r4, r1, this));
        j(r4.getInput(), r4.getToUid());
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void z(TextCardData r11, UserInfoKS r12, ImShare r13) {
        Intrinsics.checkNotNullParameter(r11, "$this_with");
        Intrinsics.checkNotNullParameter(r13, "this$0");
        n r1 = n.a;
        String r2 = r11.getContent();
        long r3 = r11.getToUid();
        if (r12 == null) goto L5;
        String r14 = r12.avatar;
    L7:
        if (r14 != null) goto L9;
        String r5 = "";
    L10:
        if (r12 == null) goto L15;
        String r15 = r12.nick;
        if (r15 == null) goto L15;
        String r6 = r15;
    L16:
        Pair r16 = n.K(r1, r2, r3, r5, r6, null, false, 48, null);
        l r0 = r13.n();
        Intrinsics.checkNotNullExpressionValue(r0, "newImService");
        l.a.a(r0, (com.yy.hiyo.im.base.m) r16.first, (ImMessageDBBean) r16.second, null, 4, null);
        return;
    L15:
        r6 = "";
        goto L16
    L9:
        r5 = r14;
        goto L10
    L5:
        r14 = null;
        goto L7
    }

    @Override // com.yy.hiyo.share.hagoshare.core.b
    public void a(@NotNull CardData r2) {
        Intrinsics.checkNotNullParameter(r2, "shareData");
        if ((r2 instanceof ImageCardData) == false) goto L6;
        u((ImageCardData) r2);
        return;
    L6:
        if ((r2 instanceof TextCardData) == false) goto L9;
        y((TextCardData) r2);
        return;
    L9:
        if ((r2 instanceof BigCardData) == false) goto L12;
        s((BigCardData) r2);
        return;
    L12:
        if ((r2 instanceof SmallCardData) == false) goto L15;
        w((SmallCardData) r2);
        return;
    L15:
        if ((r2 instanceof BbsCardData) == false) goto L22;
        q((BbsCardData) r2);
        return;
    }
}
