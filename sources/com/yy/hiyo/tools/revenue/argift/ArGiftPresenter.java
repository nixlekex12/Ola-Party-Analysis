package com.yy.hiyo.tools.revenue.argift;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.ProtoAdapter;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.hago.media.MEArGift;
import com.yy.hago.media.MEBizCode;
import com.yy.hago.media.MediaEntity;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.common.MediaExtraInfoSendPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.l;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GrabCusPacketMsg;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.tools.revenue.prop.presenter.RoomPropPresenter;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.k;
import com.yy.mediaservice.d0;
import com.yy.mediaservice.x;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ArGiftPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.appbase.callback.b<String>, l<com.yy.hiyo.channel.cbase.publicscreen.msg.a> {

    @NotNull
    public static final a s = null;

    @NotNull
    private final Queue<com.yy.hiyo.tools.revenue.argift.b> h;

    @Nullable
    private j i;
    private boolean j;

    @Nullable
    private List<? extends SeatItem> k;

    @NotNull
    private final kotlin.j l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private final Runnable o;

    @NotNull
    private final c p;
    private boolean q;

    @NotNull
    private final u<List<SeatItem>> r;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<com.yy.hiyo.tools.revenue.argift.b> {
        final /* synthetic */ ArGiftPresenter a;

        b(ArGiftPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.tools.revenue.argift.b r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            m.l("ArGiftPresenter", "downLoadOfRes fail msg : " + r2, new Object[0]);
        }

        public void a(@Nullable com.yy.hiyo.tools.revenue.argift.b r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            StringBuilder r5 = new StringBuilder();
            r5.append("downLoadOfRes onSuccess data : ");
            if (r3 == null) goto L5;
            String r0 = r3.b();
        L6:
            r5.append(r0);
            m.l("ArGiftPresenter", r5.toString(), new Object[0]);
            if (r3 == null) goto L10;
            ArGiftPresenter.pf(this.a, r3);
            return;
        L10:
            return;
        L5:
            r0 = null;
            goto L6
        }
    }

    public static final class c extends com.yy.mediaservice.rtc.callback.e {
        final /* synthetic */ ArGiftPresenter a;

        c(ArGiftPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.rtc.callback.e, com.yy.mediaservice.rtc.callback.b
        public void onRecvMediaExtraInfo(@Nullable String r2, @Nullable MediaEntity r3) {
            super.onRecvMediaExtraInfo(r2, r3);
            ArGiftPresenter.sf(this.a, r2, r3);
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.hiyo.wallet.base.revenue.gift.event.e<k> {
        final /* synthetic */ ArGiftPresenter a;
        final /* synthetic */ int b;

        d(ArGiftPresenter r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable k r5) {
            if (r5 == null) goto L29;
            List<GiftItemInfo> r6 = r5.b();
            if (r6 == null) goto L30;
            ArGiftPresenter r0 = this.a;
            int r1 = this.b;
            Iterator<T> r7 = r6.iterator();
        L7:
            if (r7.hasNext() == false) goto L31;
            GiftItemInfo r2 = (GiftItemInfo) r7.next();
            if (r2 == null) goto L7;
            if (r2.isForceHidden() == true) goto L7;
            if (r2.isVisible() == false) goto L7;
            if (TextUtils.isEmpty(r2.getArOfRescource()) == true) goto L7;
            ArGiftPresenter.nf(r0, r2, r1);
            return;
        L31:
            return;
        L30:
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(k r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
        }
    }

    static {
        s = new a(null);
    }

    public ArGiftPresenter() {
        this.h = new LinkedList();
        this.l = kotlin.k.b(ArGiftPresenter$arGiftModel$2.INSTANCE);
        this.m = kotlin.k.b(ArGiftPresenter$arDownload$2.INSTANCE);
        this.n = kotlin.k.b(new ArGiftPresenter$mGiftBroadcastCallback$2(this));
        this.o = new com.yy.hiyo.tools.revenue.argift.d(this);
        this.p = new c(this);
        this.r = new e(this);
    }

    private final void Af(GiftItemInfo r4) {
        m.l("ArGiftPresenter", "downLoadOfRes arOfResource : " + r4.getArOfRescource(), new Object[0]);
        com.yy.hiyo.tools.revenue.argift.a r0 = Bf();
        int r1 = r4.getPropsId();
        String r5 = r4.getArOfRescource();
        Intrinsics.checkNotNullExpressionValue(r5, "giftInfo.arOfRescource");
        r0.b(r1, r5, new b(this));
    }

    private final com.yy.hiyo.tools.revenue.argift.a Bf() {
        return (com.yy.hiyo.tools.revenue.argift.a) this.m.getValue();
    }

    private final com.yy.hiyo.tools.revenue.argift.c Cf() {
        return (com.yy.hiyo.tools.revenue.argift.c) this.l.getValue();
    }

    private final com.yy.hiyo.channel.cbase.tools.f Df() {
        return (com.yy.hiyo.channel.cbase.tools.f) this.n.getValue();
    }

    private final void Ef() {
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).H0(Df());
    }

    private final boolean Ff() {
        if (this.h.isEmpty() == true) goto L5;
    L8:
        return true;
    L5:
        if (this.j == true) goto L8;
        return false;
    }

    private final void Gf() {
        this.j = false;
        if (this.h.isEmpty() == true) goto L10;
        com.yy.hiyo.tools.revenue.argift.b r1 = this.h.poll();
        if (r1 == null) goto L10;
        if (TextUtils.isEmpty(r1.a()) == true) goto L10;
        Tf(r1);
    L10:
        if (Ff() == true) goto L16;
        j r2 = this.i;
        if (r2 == null) goto L14;
        r2.onResume();
    L14:
        yf(this, 0, 1, null);
        return;
    }

    private final void Jf(String r2, final MediaEntity r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Integer r4 = r3.bizCode;
        int r0 = MEBizCode.KArGift.getValue();
        if (r4 != null) goto L8;
        return;
    L8:
        if (r4.intValue() != r0) goto L11;
        com.yy.base.taskexecutor.u.q(new g(r3, this));
        return;
    }

    private static final void Kf(MediaEntity r3, ArGiftPresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        ProtoAdapter<MEArGift> r1 = MEArGift.ADAPTER;     // Catch: Exception -> L12
        ByteString r5 = r3.info;     // Catch: Exception -> L12
        Intrinsics.checkNotNullExpressionValue(r5, "info.info");     // Catch: Exception -> L12
        MEArGift r6 = r1.decode(r5);     // Catch: Exception -> L12
        Integer r2 = r6.arQueueSize;     // Catch: Exception -> L12
        Intrinsics.checkNotNullExpressionValue(r2, "pk.arQueueSize");     // Catch: Exception -> L12
        if (r2.intValue() <= 0) goto L8;
        j r7 = r4.i;     // Catch: Exception -> L12
        if (r7 == null) goto L8;
        r7.onPause();     // Catch: Exception -> L12
    L8:
        Integer r8 = r6.arQueueSize;     // Catch: Exception -> L12
        Intrinsics.checkNotNullExpressionValue(r8, "pk.arQueueSize");     // Catch: Exception -> L12
        if (r8.intValue() >= 3) goto L17;
        com.yy.base.taskexecutor.u.Z(r4.o);     // Catch: Exception -> L12
        com.yy.base.taskexecutor.u.X(r4.o, r6.arQueueSize.intValue() * 15000);     // Catch: Exception -> L12
        return;
    L17:
        return;
    L12:
        e = move-exception;
        m.e("ArGiftPresenter", e);
    }

    private final void Lf(final GiftItemInfo r11) {
        m.l("ArGiftPresenter", "recyARGift " + r11.getAppId() + " ofSource " + r11.getArOfRescource() + ' ', new Object[0]);
        if (TextUtils.isEmpty(r11.getArOfRescource()) == false) goto L5;
        return;
    L5:
        String r2 = r11.getArOfRescource();
        Intrinsics.checkNotNullExpressionValue(r2, "giftInfo.arOfRescource");
        if (r11.isCheckResMd5() == true) goto L8;
    L10:
        com.yy.hiyo.wallet.base.util.a r1 = null;
    L11:
        ResPersistUtils.d(ResPersistUtils.Dir.AR_GIFT, new com.yy.appbase.resource.file.e(r2, "", r1, -1, null, 16, null), new ArGiftPresenter$recyARGift$1(this, r11));
        return;
    L8:
        if (d1.g("gift_res_check_md5", true) == false) goto L10;
        r1 = new com.yy.hiyo.wallet.base.util.a();
        goto L11
    }

    private final void Mf() {
        x r0 = (x) ServiceManagerProxy.getService(x.class);
        if (r0 == null) goto L8;
        com.yy.mediaservice.room.a r1 = x.a.a(r0, e(), false, 2, null);
        if (r1 == null) goto L9;
        r1.c0(this.p);
        return;
    L9:
        return;
    }

    private static final void Of(ArGiftPresenter r5, Integer r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        m.l("ArGiftPresenter", "reportArGift data " + r6, new Object[0]);
        if (r5.isDestroyed() == false) goto L5;
        return;
    L5:
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.DATA);
        if (r6.intValue() < 2) goto L8;
    L12:
        r5.Cf().a(r5.e(), r6.intValue());
        return;
    L8:
        if (ChannelDefine.k(r5.getChannel().R2().yf().mode) == false) goto L12;
        if (r5.q == true) goto L12;
        r5.q = true;
        ((com.yy.hiyo.videoeffect.orangefilter.a) ServiceManagerProxy.getService(com.yy.hiyo.videoeffect.orangefilter.a.class)).Vk(r6.intValue(), null);
        m.l("ArGiftPresenter", "reportArGift mOrganFilterService initService", new Object[0]);
        goto L12
    }

    private static final void Pf(ArGiftPresenter r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.k = r2;
    }

    private final void Rf(com.yy.hiyo.wallet.base.revenue.gift.bean.d r11) {
        if (r11.z() == true) goto L5;
        return;
    L5:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == true) goto L38;
        GiftItemInfo r12 = r11.p();
        if (r12 == null) goto L10;
        String r13 = r12.getArOfRescource();
    L12:
        if (TextUtils.isEmpty(r13) == true) goto L15;
        com.yy.appbase.account.a.a().putInt("ar_gift_guide", 3);
        return;
    L15:
        boolean r3 = false;
        int r14 = com.yy.appbase.account.a.a().getInt("ar_gift_guide", 0);
        e0 r2 = getChannel();
        if (r2 == null) goto L22;
        y r4 = r2.x();
        if (r4 == null) goto L22;
        Boolean r5 = Boolean.FALSE;
        if (r4.G0("data_service_ar_gift", r5) == null) goto L22;
        Object r6 = r4.d2("data_service_ar_gift", r5);
        Intrinsics.checkNotNullExpressionValue(r6, "it.getExtra(DATE_SERVICE_AR_GUIDE, false)");
        r3 = ((Boolean) r6).booleanValue();
    L22:
        if (r14 < 3) goto L24;
        return;
    L24:
        if (getChannel().R2().yf().isVideoMode() == false) goto L35;
        if (r3 == true) goto L39;
        long r7 = Ze().baseInfo.ownerUid;
        String r8 = getChannel().e();
        Intrinsics.checkNotNullExpressionValue(r8, "channel.channelId");
        int r9 = ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).qf();
        com.yy.hiyo.wallet.base.revenue.prop.bean.b r10 = ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).rf();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L36;
        com.yy.hiyo.wallet.base.k r15 = (com.yy.hiyo.wallet.base.k) r0.U(com.yy.hiyo.wallet.base.k.class);
        if (r15 == null) goto L37;
        r15.KH(r8, r7, r9, r10, false, new d(this, r14));
        return;
    L37:
        return;
    L36:
        return;
    L39:
        return;
    L35:
        return;
    L10:
        r13 = null;
        goto L12
    }

    private final void Sf(com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, boolean r3) {
        if (r3 == true) goto L4;
        return;
    L4:
        if (r2.z() == false) goto L14;
        GiftItemInfo r4 = r2.p();
        if (r4 == null) goto L8;
        String r5 = r4.getArOfRescource();
    L10:
        if (TextUtils.isEmpty(r5) == true) goto L15;
        ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), x0.k(R.string.tips_unsupport_ar_gift), 0);
        return;
    L15:
        return;
    L8:
        r5 = null;
        goto L10
    }

    private final void Tf(com.yy.hiyo.tools.revenue.argift.b r4) {
        this.j = true;
        ((d0) ServiceManagerProxy.getService(d0.class)).zA(r4.b(), this);
        if (Ff() == false) goto L8;
        j r1 = this.i;
        if (r1 == null) goto L7;
        r1.onPause();
    L7:
        xf(1);
    L8:
        m.l("ArGiftPresenter", "startArEffect arOfResource : " + r4.b(), new Object[0]);
    }

    private static final void Uf(ArGiftPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.l("ArGiftPresenter", "timeoutRunnable onResume", new Object[0]);
        j r4 = r3.i;
        if (r4 == null) goto L6;
        r4.onResume();
        return;
    }

    private final void Vf() {
        x r0 = (x) ServiceManagerProxy.getService(x.class);
        if (r0 == null) goto L8;
        com.yy.mediaservice.room.a r1 = x.a.a(r0, e(), false, 2, null);
        if (r1 == null) goto L9;
        r1.T(this.p);
        return;
    L9:
        return;
    }

    public static /* synthetic */ void jf(ArGiftPresenter r0, Integer r1) {
        Of(r0, r1);
    }

    public static /* synthetic */ void kf(ArGiftPresenter r0, List r1) {
        Pf(r0, r1);
    }

    public static /* synthetic */ void lf(MediaEntity r0, ArGiftPresenter r1) {
        Kf(r0, r1);
    }

    public static /* synthetic */ void mf(ArGiftPresenter r0) {
        Uf(r0);
    }

    public static final /* synthetic */ void nf(ArGiftPresenter r0, GiftItemInfo r1, int r2) {
        r0.wf(r1, r2);
    }

    public static final /* synthetic */ void pf(ArGiftPresenter r0, com.yy.hiyo.tools.revenue.argift.b r1) {
        r0.zf(r1);
    }

    public static final /* synthetic */ void qf(ArGiftPresenter r0, GiftItemInfo r1) {
        r0.Af(r1);
    }

    public static final /* synthetic */ List rf(ArGiftPresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ void sf(ArGiftPresenter r0, String r1, MediaEntity r2) {
        r0.Jf(r1, r2);
    }

    public static final /* synthetic */ void tf(ArGiftPresenter r0, GiftItemInfo r1) {
        r0.Lf(r1);
    }

    public static final /* synthetic */ void uf(ArGiftPresenter r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
        r0.Rf(r1);
    }

    public static final /* synthetic */ void vf(ArGiftPresenter r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, boolean r2) {
        r0.Sf(r1, r2);
    }

    private final void wf(GiftItemInfo r7, int r8) {
        if (r7 != null) goto L4;
        return;
    L4:
        String r0 = r7.getStaticIcon();
        if (r0 != null) goto L7;
        r0 = "";
    L7:
        int r9 = r7.getPropsId();
        com.yy.hiyo.channel.cbase.publicscreen.msg.a.C1236a r1 = com.yy.hiyo.channel.cbase.publicscreen.msg.a.n.a().y(r0);
        String r2 = x0.k(R.string.tip_ar_gift_guide);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.tip_ar_gift_guide)");
        com.yy.hiyo.channel.cbase.publicscreen.msg.a r3 = r1.g(r2).v(com.yy.base.env.a.a() + "channel/exactlyChannel?isDeepLink=false&prop_id=" + r9).d("https://o-static.ihago.net/ikxd/3120667010dfb3700246e44d15e4bbf9/roommsgiconnew3.png").x("bg_drawable_res", Integer.valueOf(R.drawable.bg_00dddff_to_00df7a)).w(this).f();
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r10 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r4 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        ChannelInfo r5 = Ze().baseInfo;
        if (r5 == null) goto L10;
        String r6 = r5.gid;
    L11:
        GrabCusPacketMsg r11 = r4.p(r6, r3, 0, 0);
        if (r10 == null) goto L14;
        r10.b8(r11);
    L14:
        e0 r12 = getChannel();
        if (r12 == null) goto L19;
        y r13 = r12.x();
        if (r13 == null) goto L19;
        r13.xa("data_service_ar_gift", Boolean.TRUE);
    L19:
        com.yy.appbase.account.a.a().putInt("ar_gift_guide", r8 + 1);
        return;
    L10:
        r6 = null;
        goto L11
    }

    private final void xf(int r9) {
        m.l("ArGiftPresenter", "pause mGiftQueue size : " + this.h.size() + " deviant : " + r9, new Object[0]);
        MediaEntity.Builder r0 = new MediaEntity.Builder();
        r0.bizCode = MEBizCode.KArGift.getValue();
        r0.info = ByteString.Companion.of$default(ByteString.Companion, MEArGift.ADAPTER.encode(new MEArGift.Builder().arQueueSize(Integer.valueOf(this.h.size() + r9)).build()), 0, 0, 3, null);
        MediaExtraInfoSendPresenter r10 = (MediaExtraInfoSendPresenter) getPresenter(MediaExtraInfoSendPresenter.class);
        MediaEntity r1 = r0.build();
        Intrinsics.checkNotNullExpressionValue(r1, "entity.build()");
        r10.mf(r1);
    }

    static /* synthetic */ void yf(ArGiftPresenter r0, int r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 0;
    L5:
        r0.xf(r1);
    }

    private final void zf(com.yy.hiyo.tools.revenue.argift.b r2) {
        if (this.h.isEmpty() == true) goto L5;
    L7:
        this.h.offer(r2);
        return;
    L5:
        if (this.j == true) goto L7;
        Tf(r2);
    }

    public void Hf(@NotNull com.yy.hiyo.channel.cbase.publicscreen.msg.a r2, @Nullable Object r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L8;
        i0 r5 = (i0) r4.U(i0.class);
        if (r5 == null) goto L9;
        r5.nO(r2.h());
        return;
    L9:
        return;
    }

    public void If(@Nullable String r1, @NotNull Object... r2) {
        Intrinsics.checkNotNullParameter(r2, "ext");
        Gf();
    }

    public final void Nf() {
        ((com.yy.hiyo.channel.cbase.module.radio.config.c) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(com.yy.hiyo.channel.cbase.module.radio.config.c.class)).af(new f(this));
    }

    @Override // com.yy.appbase.callback.b
    public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
        If(r1, r2);
    }

    public final void Qf(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.i = r2;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.l
    public /* bridge */ /* synthetic */ void W7(com.yy.hiyo.channel.cbase.publicscreen.callback.i r1, Object r2) {
        Hf((com.yy.hiyo.channel.cbase.publicscreen.msg.a) r1, r2);
    }

    @Override // com.yy.appbase.callback.b
    public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
        Intrinsics.checkNotNullParameter(r3, "ext");
        Gf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        Ef();
        getChannel().R2().yf().isStarted();
        LiveData<List<SeatItem>> r4 = ((SeatPresenter) getPresenter(SeatPresenter.class)).U8();
        r4.j(mo770getLifeCycleOwner(), this.r);
        if (getChannel().R2().yf().isVideoMode() == false) goto L5;
    L6:
        List<SeatItem> r5 = r4.f();
        if (r5 == null) goto L16;
        Iterator<T> r6 = r5.iterator();
    L10:
        if (r6.hasNext() == false) goto L14;
        Object r0 = r6.next();
        if (((SeatItem) r0).isMe() == false) goto L10;
    L15:
        SeatItem r1 = (SeatItem) r0;
        goto L16
    L14:
        r0 = null;
    L16:
        Nf();
    L17:
        Mf();
        return;
    L5:
        if (ChannelDefine.k(getChannel().R2().yf().mode) == false) goto L17;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Vf();
        this.h.clear();
        this.j = false;
        com.yy.base.taskexecutor.u.Z(this.o);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
