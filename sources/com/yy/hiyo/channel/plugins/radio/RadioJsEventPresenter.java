package com.yy.hiyo.channel.plugins.radio;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.radio.video.UserLinkMicPresenter;
import com.yy.hiyo.channel.plugins.radio.video.VideoPkPresenter;
import com.yy.mediaservice.x;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class RadioJsEventPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a h = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.radio.b> {
        final /* synthetic */ RadioJsEventPresenter a;
        final /* synthetic */ IJsEventCallback b;

        b(RadioJsEventPresenter r1, IJsEventCallback r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.cbase.module.radio.b r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            RadioJsEventPresenter.jf(this.a, this.b, 4, "error get radio config fail");
        }

        public void a(@Nullable com.yy.hiyo.channel.cbase.module.radio.b r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            if (RadioJsEventPresenter.kf(this.a) == false) goto L6;
            RadioJsEventPresenter.jf(this.a, this.b, 5, "audience linking");
            return;
        L6:
            x r7 = (x) ServiceManagerProxy.getService(x.class);
            int r0 = 2;
            Boolean r1 = null;
            boolean r2 = false;
            if (r7 == null) goto L12;
            com.yy.mediaservice.room.a r8 = x.a.a(r7, this.a.e(), false, 2, null);
            if (r8 == null) goto L12;
            r1 = Boolean.valueOf(r8.y());
        L12:
            if (r5 != null) goto L14;
        L16:
            if (r2 == true) goto L18;
        L25:
            RadioJsEventPresenter r9 = this.a;
            IJsEventCallback r10 = this.b;
            String r3 = "error has not permission";
        L26:
            RadioJsEventPresenter.jf(r9, r10, r0, r3);
            return;
        L18:
            if (((com.yy.hiyo.pk.base.video.a) ServiceManagerProxy.c().U(com.yy.hiyo.pk.base.video.a.class)).Ow() == false) goto L25;
            if (com.yy.appbase.extension.a.a(r1) == false) goto L25;
            if (RadioJsEventPresenter.lf(this.a) == false) goto L24;
            r9 = this.a;
            r10 = this.b;
            r0 = 3;
            r3 = "error, pking";
            goto L26
        L24:
            ((VideoPkPresenter) this.a.getPresenter(VideoPkPresenter.class)).hg();
            RadioJsEventPresenter.jf(this.a, this.b, 1, "success");
            return;
        L14:
            if (r5.f() != true) goto L16;
            r2 = true;
            goto L16
        }
    }

    public static final class c implements com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.radio.b> {
        final /* synthetic */ RadioJsEventPresenter a;
        final /* synthetic */ com.yy.hiyo.channel.cbase.module.videopk.a b;

        c(RadioJsEventPresenter r1, com.yy.hiyo.channel.cbase.module.videopk.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.cbase.module.radio.b r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            RadioJsEventPresenter r5 = this.a;
            IJsEventCallback r6 = this.b.b();
            Intrinsics.e(r6);
            RadioJsEventPresenter.jf(r5, r6, 4, "error get radio config fail");
        }

        public void a(@Nullable com.yy.hiyo.channel.cbase.module.radio.b r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            if (RadioJsEventPresenter.kf(this.a) == false) goto L6;
            RadioJsEventPresenter r7 = this.a;
            IJsEventCallback r8 = this.b.b();
            Intrinsics.e(r8);
            RadioJsEventPresenter.jf(r7, r8, 5, "audience linking");
            return;
        L6:
            x r9 = (x) ServiceManagerProxy.getService(x.class);
            int r0 = 2;
            Boolean r1 = null;
            boolean r2 = false;
            if (r9 == null) goto L12;
            com.yy.mediaservice.room.a r10 = x.a.a(r9, this.a.e(), false, 2, null);
            if (r10 == null) goto L12;
            r1 = Boolean.valueOf(r10.y());
        L12:
            if (r5 != null) goto L14;
        L16:
            if (r2 == true) goto L18;
        L25:
            RadioJsEventPresenter r11 = this.a;
            IJsEventCallback r12 = this.b.b();
            Intrinsics.e(r12);
            String r3 = "error has not permission";
        L26:
            RadioJsEventPresenter.jf(r11, r12, r0, r3);
            return;
        L18:
            if (((com.yy.hiyo.pk.base.video.a) ServiceManagerProxy.c().U(com.yy.hiyo.pk.base.video.a.class)).Ow() == false) goto L25;
            if (com.yy.appbase.extension.a.a(r1) == false) goto L25;
            if (RadioJsEventPresenter.lf(this.a) == false) goto L24;
            r11 = this.a;
            r12 = this.b.b();
            Intrinsics.e(r12);
            r0 = 3;
            r3 = "error, pking";
            goto L26
        L24:
            ((VideoPkPresenter) this.a.getPresenter(VideoPkPresenter.class)).lg(this.b);
            RadioJsEventPresenter r13 = this.a;
            IJsEventCallback r4 = this.b.b();
            Intrinsics.e(r4);
            RadioJsEventPresenter.jf(r13, r4, 1, "success");
            return;
        L14:
            if (r5.f() != true) goto L16;
            r2 = true;
            goto L16
        }
    }

    static {
        h = new a(null);
    }

    public RadioJsEventPresenter() {
    }

    public static final /* synthetic */ void jf(RadioJsEventPresenter r0, IJsEventCallback r1, int r2, String r3) {
        r0.mf(r1, r2, r3);
    }

    public static final /* synthetic */ boolean kf(RadioJsEventPresenter r0) {
        return r0.nf();
    }

    public static final /* synthetic */ boolean lf(RadioJsEventPresenter r0) {
        return r0.pf();
    }

    private final void mf(IJsEventCallback r4, int r5, String r6) {
        com.yy.base.logger.m.l("RadioJsEventPresenter", "code: " + r5 + ", msg: " + r6, new Object[0]);
        r4.callJs(BaseJsParam.errorParam(r5, r6));
    }

    private final boolean nf() {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(UserLinkMicPresenter.class) == true) goto L5;
    L7:
        return false;
    L5:
        if (((UserLinkMicPresenter) getPresenter(UserLinkMicPresenter.class)).mg() == false) goto L7;
        return true;
    }

    private final boolean pf() {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(VideoPkPresenter.class) == true) goto L5;
    L7:
        return false;
    L5:
        if (((VideoPkPresenter) getPresenter(VideoPkPresenter.class)).mf() == false) goto L7;
        return true;
    }

    public final void qf(@NotNull IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        if (getChannel().R2().yf().isVideoMode() == true) goto L5;
    L7:
        mf(r4, 2, "error has not permission");
        return;
    L5:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().t3().I8(com.yy.appbase.account.b.n()) == false) goto L7;
        ((RadioPresenter) getPresenter(RadioPresenter.class)).Gf(new b(this, r4));
    }

    public final void rf(@NotNull com.yy.hiyo.channel.cbase.module.videopk.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        if (r4.b() != null) goto L6;
        return;
    L6:
        if (getChannel().R2().yf().isVideoMode() == true) goto L8;
    L10:
        IJsEventCallback r5 = r4.b();
        Intrinsics.e(r5);
        mf(r5, 2, "error has not permission");
        return;
    L8:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().t3().I8(com.yy.appbase.account.b.n()) == false) goto L10;
        ((RadioPresenter) getPresenter(RadioPresenter.class)).Gf(new c(this, r4));
    }
}
