package com.yy.hiyo.channel.plugins.general.innerpresenter;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.general.seat.VoiceChatSeatPresenter;
import com.yy.hiyo.proto.r;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.OpenVoiceChatReq;
import net.ihago.channel.srv.mgr.OpenVoiceChatRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class VoiceCallPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a q = null;

    @Nullable
    private RecycleImageView h;

    @Nullable
    private YYPlaceHolderView i;

    @Nullable
    private ViewGroup j;
    private boolean k;
    private boolean l;
    private int m;
    private int n;
    private boolean o;

    @NotNull
    private final e p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements l.e {
        final /* synthetic */ VoiceCallPresenter a;

        b(VoiceCallPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void a(int r2, @Nullable String r3, @Nullable Exception r4) {
            m.d("VoiceCallPresenter", "checkHasPermissionFromNet fail:" + r2 + ", msg:" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void b(@Nullable MyChannelControlConfig r5) {
            boolean r1 = false;
            m.l("VoiceCallPresenter", "checkHasPermissionFromNet success:" + r5, new Object[0]);
            if (this.a.isDestroyed() == false) goto L6;
            m.d("VoiceCallPresenter", "has destroy!!!", new Object[0]);
            return;
        L6:
            VoiceCallPresenter.nf(this.a, true);
            if (r5 != null) goto L9;
        L11:
            if (r1 == false) goto L13;
            VoiceCallPresenter.pf(this.a, true);
        L13:
            VoiceCallPresenter.rf(this.a);
            return;
        L9:
            if (r5.canOpenVoiceChat != true) goto L11;
            r1 = true;
            goto L11
        }
    }

    public static final class c implements d1.f {
        final /* synthetic */ VoiceCallPresenter a;

        c(VoiceCallPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r3, int r4, @Nullable String r5, @Nullable Exception r6) {
            m.d("VoiceCallPresenter", "getMyRole error!!! channelId:" + r3 + ", code:" + r4 + ", msg:" + r5 + ", e:" + r6, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r3, int r4) {
            m.l("VoiceCallPresenter", "getMyRole success, channelId:" + r3 + ", roleType:" + r4, new Object[0]);
            VoiceCallPresenter.qf(this.a, r4);
            VoiceCallPresenter.mf(this.a, true);
            VoiceCallPresenter.rf(this.a);
            this.a.getChannel().v3().Y(true);
        }
    }

    public static final class d implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ Runnable a;

        d(Runnable r1) {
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
            Runnable r3 = this.a;
            if (r3 == null) goto L6;
            r3.run();
            return;
        }
    }

    public static final class e implements u<List<? extends SeatItem>> {
        final /* synthetic */ VoiceCallPresenter a;

        e(VoiceCallPresenter r1) {
            this.a = r1;
        }

        public void a(@Nullable List<? extends SeatItem> r2) {
            if (r2 != null) goto L4;
        L6:
            VoiceCallPresenter.lf(this.a);
            VoiceCallPresenter.rf(this.a);
            return;
        L4:
            if ((!r2.isEmpty()) == false) goto L6;
            VoiceCallPresenter.nf(this.a, true);
            VoiceCallPresenter.pf(this.a, true);
            goto L6
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(List<? extends SeatItem> r1) {
            a(r1);
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.k<OpenVoiceChatRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> g;

        f(com.yy.appbase.callback.b<Boolean> r1) {
            this.g = r1;
            super("openvoicechat");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return super.f(r1, r2, r3);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return super.g(r1);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((OpenVoiceChatRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("VoiceCallPresenter", "openVoiceChat onError:" + r4, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r5 = this.g;
            if (r5 == null) goto L6;
            r5.O1(Boolean.FALSE, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((OpenVoiceChatRes) r1, r2, r4);
        }

        public void x(@NotNull OpenVoiceChatRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            super.w(r3, r4, r6);
            m.l("VoiceCallPresenter", "openVoiceChat onResponse:" + r4 + ' ' + r6, new Object[0]);
            if (q(r4) == false) goto L7;
            com.yy.appbase.callback.b<Boolean> r5 = this.g;
            if (r5 == null) goto L11;
            r5.O1(Boolean.TRUE, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<Boolean> r7 = this.g;
            if (r7 == null) goto L13;
            r7.O1(Boolean.FALSE, new Object[0]);
            return;
        }
    }

    static {
        q = new a(null);
    }

    public VoiceCallPresenter() {
        this.n = -1;
        this.p = new e(this);
    }

    public static /* synthetic */ void jf() {
        xf();
    }

    public static /* synthetic */ void kf(VoiceCallPresenter r0, d r1) {
        wf(r0, r1);
    }

    public static final /* synthetic */ void lf(VoiceCallPresenter r0) {
        r0.sf();
    }

    public static final /* synthetic */ void mf(VoiceCallPresenter r0, boolean r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void nf(VoiceCallPresenter r0, boolean r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void pf(VoiceCallPresenter r0, boolean r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void qf(VoiceCallPresenter r0, int r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void rf(VoiceCallPresenter r0) {
        r0.zf();
    }

    private final void sf() {
        if (this.l == false) goto L5;
        return;
    L5:
        if (isDestroyed() == true) goto L16;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L14;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L15;
        r1.SJ(new b(this));
        return;
    L15:
        return;
    L14:
        return;
    }

    private final void tf() {
        LiveData<List<SeatItem>> r0 = ((VoiceChatSeatPresenter) getPresenter(VoiceChatSeatPresenter.class)).U8();
        if (r0 != null) goto L5;
    L9:
        r0.j(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2(), this.p);
        sf();
        zf();
        return;
    L5:
        if (r0.f() == null) goto L9;
        List<SeatItem> r1 = r0.f();
        Intrinsics.e(r1);
        if (r1.isEmpty() == false) goto L9;
        this.k = true;
        this.l = true;
        goto L9
    }

    private final void uf() {
        getChannel().t3().wd(new c(this));
    }

    private static final void wf(VoiceCallPresenter r1, d r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$mCommonCallback");
        r1.yf(r2);
    }

    private static final void xf() {
    }

    private final void yf(com.yy.appbase.callback.b<Boolean> r5) {
        m.l("VoiceCallPresenter", "openVoiceChat", new Object[0]);
        String r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().e();
        OpenVoiceChatReq r1 = new OpenVoiceChatReq.Builder().cid(r0).build();
        r.o().N(r0, r1, new f(r5));
    }

    private final void zf() {
        if (this.l == true) goto L5;
        return;
    L5:
        if (isDestroyed() == true) goto L44;
        boolean r0 = getChannel().T2().Fa(com.yy.appbase.account.b.n());
        int r1 = getChannel().x().U5(null).baseInfo.openVoiceChatMode;
        int r2 = getChannel().x().U5(null).baseInfo.voiceEnterMode;
        if (r0 == false) goto L11;
    L9:
        int r3 = 0;
    L27:
        this.m = r3;
        ViewGroup r4 = this.j;
        if (r4 == null) goto L31;
        r4.setVisibility(0);
    L31:
        int r5 = this.m;
        if (r5 == 0) goto L37;
        if (r5 == 1) goto L36;
        if (r5 == 2) goto L36;
        return;
    L36:
        com.yy.base.imageloader.g.P(this.h, R.drawable.icon_voice_call_star);
        return;
    L37:
        ViewGroup r6 = this.j;
        if (r6 == null) goto L46;
        r6.setVisibility(4);
        return;
    L46:
        return;
    L11:
        if (getChannel().T2().T9() == true) goto L9;
        if (this.o == false) goto L9;
        int r7 = this.n;
        if (r7 != 15) goto L18;
    L26:
        r3 = 1;
        goto L27
    L18:
        if (r7 == 10) goto L26;
        if (r1 == 1) goto L22;
    L25:
        r3 = 2;
        goto L27
    L22:
        if (r7 != 5) goto L25;
        if (r2 == 2) goto L25;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void g5(@Nullable String r1, @Nullable ChannelDetailInfo r2) {
        super.g5(r1, r2);
        zf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((SeatPresenter) getPresenter(SeatPresenter.class)).U8().o(this.p);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onRoleChanged(@Nullable String r3, long r4, int r6) {
        super.onRoleChanged(r3, r4, r6);
        if (r4 != com.yy.appbase.account.b.n()) goto L6;
        m.l("VoiceCallPresenter", "on my role change role:" + r6, new Object[0]);
        this.n = r6;
        this.o = true;
        sf();
        zf();
        getChannel().v3().Y(true);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        if ((r2 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        this.i = (YYPlaceHolderView) r2;
        uf();
        tf();
    }

    public void vf(@Nullable Runnable r8) {
        m.l("VoiceCallPresenter", "clickVoiceChat", new Object[0]);
        final d r1 = new d(r8);
        int r3 = this.m;
        if (r3 != 0) goto L5;
        if (r8 == null) goto L24;
        r8.run();
    L24:
        m.d("VoiceCallPresenter", "not valid ", new Object[0]);
        return;
    L5:
        if (r3 == 1) goto L18;
        if (r3 != 2) goto L28;
        if (r8 == null) goto L11;
        r8.run();
    L11:
        m.d("VoiceCallPresenter", "STATE_CAN_NOT_OPEN not allow role:" + this.n + ", uid:" + com.yy.appbase.account.b.n(), new Object[0]);
        int r9 = getChannel().x().U5(null).baseInfo.openVoiceChatMode;
        int r0 = R.string.tips_manager_can_open_voice_call;
        if (r9 == 1) goto L14;
    L16:
        ToastUtils.k(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r0, 1);
        return;
    L14:
        if (this.n != 1) goto L16;
        r0 = R.string.tips_member_can_open_voice_call;
        goto L16
    L28:
        return;
    L18:
        if (getChannel().D3().M7() == null) goto L20;
        m.l("VoiceCallPresenter", "getMediaIntercepter not null", new Object[0]);
        com.yy.hiyo.channel.base.service.intercepter.a r10 = getChannel().D3().M7();
        Intrinsics.e(r10);
        r10.a(false, getChannel(), new j(this, r1), new k());
    L21:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.F3();
        return;
    L20:
        yf(r1);
        goto L21
    }
}
