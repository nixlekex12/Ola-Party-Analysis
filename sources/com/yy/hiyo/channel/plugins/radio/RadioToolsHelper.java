package com.yy.hiyo.channel.plugins.radio;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.p1;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.g1;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.b1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.radio.mask.ChannelMode;
import com.yy.hiyo.channel.paidlive.PaidLiveSwitchConfigPanel;
import com.yy.hiyo.channel.plugins.radio.video.live.RadioLivePresenter;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.mask.ExpressionClassify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RadioToolsHelper extends BaseChannelPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> implements com.yy.framework.core.t, com.yy.hiyo.channel.plugins.radio.base.a {

    @NotNull
    public static final a s = null;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.beauty.b h;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.mask.d i;

    @Nullable
    private com.yy.hiyo.channel.base.service.paidlive.a j;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.mask.e k;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.beauty.h l;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.beauty.f m;
    private int n;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.debug.d o;

    @NotNull
    private final ArrayList<com.yy.hiyo.channel.plugins.radio.audioeffect.a> p;

    @NotNull
    private final List<com.yy.hiyo.dyres.inner.d> q;

    @NotNull
    private final kotlin.j r;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ Function2<String, Integer, Unit> a;
        final /* synthetic */ int b;
        final /* synthetic */ com.yy.hiyo.dyres.inner.d c;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super String, ? super Integer, Unit> r1, int r2, com.yy.hiyo.dyres.inner.d r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "filePath");
            this.a.invoke(r3, Integer.valueOf(this.b + 1));
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.l("VoiceRoomBottomAddPresenterV2", "downloadSoundItem error:" + this.c.d(), new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class c<T> implements Comparator {
        public c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(Integer.valueOf(((com.yy.hiyo.channel.plugins.radio.audioeffect.a) r1).c), Integer.valueOf(((com.yy.hiyo.channel.plugins.radio.audioeffect.a) r2).c));
        }
    }

    public static final class d implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ RadioToolsHelper a;

        d(RadioToolsHelper r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(RadioToolsHelper r0) {
            c(r0);
        }

        private static final void c(RadioToolsHelper r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            if (r1.isDestroyed() == true) goto L9;
            com.yy.hiyo.channel.cbase.module.radio.beauty.f r0 = RadioToolsHelper.jf(r1);
            if (r0 == null) goto L7;
            r0.b0();
        L7:
            RadioToolsHelper.mf(r1);
            return;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            b(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.l("VoiceRoomBottomAddPresenterV2", "initBeautyService fail errCode:" + r2 + " msg:" + r3, new Object[0]);
        }

        public void b(@Nullable Boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (Intrinsics.c(r2, Boolean.TRUE) == false) goto L5;
            com.yy.base.logger.m.l("VoiceRoomBottomAddPresenterV2", "data==true initBeautyService connectOrangeFilter", new Object[0]);
            final RadioToolsHelper r4 = this.a;
            com.yy.base.taskexecutor.u.W(new v(r4));
            return;
        L5:
            com.yy.base.logger.m.l("VoiceRoomBottomAddPresenterV2", "initBeautyService fail data==false", new Object[0]);
        }
    }

    static {
        s = new a(null);
    }

    public RadioToolsHelper() {
        this.n = -1;
        this.p = new ArrayList();
        this.q = r.r(new com.yy.hiyo.dyres.inner.d[]{com.yy.hiyo.channel.plugins.radio.a.l, com.yy.hiyo.channel.plugins.radio.a.m, com.yy.hiyo.channel.plugins.radio.a.n, com.yy.hiyo.channel.plugins.radio.a.o, com.yy.hiyo.channel.plugins.radio.a.p, com.yy.hiyo.channel.plugins.radio.a.q, com.yy.hiyo.channel.plugins.radio.a.r});
        this.r = kotlin.k.b(new RadioToolsHelper$paidLivePanelCallback$2(this));
        z.i().p(com.yy.hiyo.channel.cbase.module.radio.c.a, this);
    }

    private final void Cf() {
        int r0 = rf().getInt("radio_mask_id", -1);
        com.yy.base.logger.m.l("VoiceRoomBottomAddPresenterV2", "initOrangeFilter mask id:" + r0, new Object[0]);
        if (r0 == (-1)) goto L6;
        com.hgrouter.service.b r1 = ServiceManagerProxy.getService(com.yy.hiyo.videoeffect.orangefilter.a.class);
        Intrinsics.checkNotNullExpressionValue(r1, "getService(IOrangeFilterService::class.java)");
        com.yy.hiyo.videoeffect.orangefilter.a.C2430a.a((com.yy.hiyo.videoeffect.orangefilter.a) r1, r0, null, 2, null);
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.module.radio.beauty.f jf(RadioToolsHelper r0) {
        return r0.m;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.paidlive.a kf(RadioToolsHelper r0) {
        return r0.j;
    }

    public static final /* synthetic */ ArrayList lf(RadioToolsHelper r0) {
        return r0.p;
    }

    public static final /* synthetic */ void mf(RadioToolsHelper r0) {
        r0.Cf();
    }

    private final void pf(com.yy.hiyo.dyres.inner.d r3, int r4, Function2<? super String, ? super Integer, Unit> r5) {
        DyResLoader.a.c(r3, new b(r5, r4, r3));
    }

    private final RadioToolsHelper$paidLivePanelCallback$2.a qf() {
        return (RadioToolsHelper$paidLivePanelCallback$2.a) this.r.getValue();
    }

    private final SharedPreferences rf() {
        long r0 = com.yy.appbase.account.b.n();
        g1 r2 = g1.a;
        Context r3 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r3, "sApplicationContext");
        return r2.e(r3, "Live" + r0, 0);
    }

    private final void xf(final Context r6) {
        this.p.clear();
        Iterator<T> r0 = this.q.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L8;
        r.v();
    L8:
        com.yy.hiyo.dyres.inner.d r4 = (com.yy.hiyo.dyres.inner.d) r2;
        Intrinsics.checkNotNullExpressionValue(r4, "dResource");
        pf(r4, r1, new RadioToolsHelper$preLoadSoundItemList$1$1(r6, this));
        r1 = r3;
        goto L4
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Af() {
        if (this.i != null) goto L5;
        this.i = new com.yy.hiyo.channel.cbase.module.radio.mask.d(((ChannelPageContext) getMvpContext()).getContext());
    L5:
        com.yy.hiyo.channel.cbase.module.radio.mask.d r0 = this.i;
        if (r0 == null) goto L9;
        r0.x(ef());
    L9:
        if (this.k != null) goto L11;
        this.k = new com.yy.hiyo.channel.cbase.module.radio.mask.e(ChannelMode.RADIO_MODE);
    L11:
        com.yy.hiyo.channel.cbase.module.radio.mask.e r1 = this.k;
        if (r1 == null) goto L14;
        com.yy.hiyo.channel.cbase.module.radio.mask.d r2 = this.i;
        Intrinsics.e(r2);
        r1.n(r2);
    L14:
        com.yy.hiyo.channel.cbase.module.radio.mask.e r3 = this.k;
        if (r3 == null) goto L18;
        r3.o(ExpressionClassify.ClassifyNone.getValue());
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Bf(@NotNull b1 r4, boolean r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "paidLiveConfig");
        if (this.j != null) goto L5;
        FragmentActivity r1 = ((ChannelPageContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        this.j = new PaidLiveSwitchConfigPanel(r1);
    L5:
        if (r5 == true) goto L9;
        com.yy.hiyo.channel.base.service.paidlive.a r0 = this.j;
        if (r0 == null) goto L9;
        String r2 = x0.k(R.string.paid_live_start);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.paid_live_start)");
        r0.setButtonText(r2);
    L9:
        com.yy.hiyo.channel.base.service.paidlive.a r3 = this.j;
        if (r3 == null) goto L12;
        r3.setData(r4);
    L12:
        com.yy.hiyo.channel.base.service.paidlive.a r7 = this.j;
        if (r7 == null) goto L15;
        r7.setCallback(qf());
    L15:
        com.yy.hiyo.channel.base.service.paidlive.a r8 = this.j;
        if (r8 == null) goto L18;
        r8.x(ef());
    L18:
        com.yy.hiyo.channel.cbase.channelhiido.d.a.t(e(), r5, r6);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        uf((ChannelPageContext) r1);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.base.a
    public void n1() {
        com.yy.base.logger.m.l("VoiceRoomBottomAddPresenterV2", "destroyOrangeFilter", new Object[0]);
        com.yy.hiyo.channel.cbase.module.radio.beauty.f r0 = this.m;
        if (r0 == null) goto L5;
        r0.n1();
    L5:
        this.m = null;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.yy.hiyo.mvp.base.h] */
    public final void nf(boolean r3) {
        if (this.o != null) goto L5;
        this.o = new com.yy.hiyo.channel.plugins.radio.debug.d(getMvpContext());
    L5:
        com.yy.hiyo.channel.plugins.radio.debug.d r0 = this.o;
        if (r0 == null) goto L9;
        r0.i(ef(), r3);
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L25;
        int r3 = this.n;
        if (r3 >= 0) goto L12;
    L14:
        boolean r4 = false;
    L15:
        if (r4 == false) goto L26;
        Object r6 = r5.b;
        if ((r6 instanceof Integer) == false) goto L27;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Int");
        int r7 = ((Integer) r6).intValue();
        if (r7 == (-1)) goto L23;
        if (r7 != 1) goto L29;
        p8(this.n);
        return;
    L29:
        return;
    L23:
        com.yy.base.logger.m.l("VoiceRoomBottomAddPresenterV2", "RADIO_LIVE_BACKGROUND destroyOrangeFilter", new Object[0]);
        n1();
        return;
    L27:
        return;
    L26:
        return;
    L12:
        if (r3 >= 2) goto L14;
        r4 = true;
        goto L15
    L25:
        return;
    L5:
        if (r5.a != com.yy.hiyo.channel.cbase.module.radio.c.a) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.logger.m.l("VoiceRoomBottomAddPresenterV2", "onDestroy destroyOrangeFilter", new Object[0]);
        n1();
        this.i = null;
        this.h = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        uf((ChannelPageContext) r1);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.base.a
    public void p8(int r3) {
        if (p1.b.a() == false) goto L5;
        return;
    L5:
        this.n = r3;
        if (this.m != null) goto L8;
        this.m = new com.yy.hiyo.channel.cbase.module.radio.beauty.e(r3, new d(this));
        return;
    L8:
        com.yy.base.logger.m.l("VoiceRoomBottomAddPresenterV2", "initBeautyService connectOrangeFilter", new Object[0]);
        com.yy.hiyo.channel.cbase.module.radio.beauty.f r4 = this.m;
        if (r4 == null) goto L11;
        r4.b0();
    L11:
        Cf();
    }

    @NotNull
    public final List<com.yy.hiyo.channel.plugins.radio.audioeffect.a> sf() {
        ArrayList r0 = new ArrayList();
        if (this.p.size() <= 0) goto L8;
        Iterator r1 = r.J0(new CopyOnWriteArrayList(this.p), new c()).iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        com.yy.hiyo.channel.plugins.radio.audioeffect.a r2 = (com.yy.hiyo.channel.plugins.radio.audioeffect.a) r1.next();
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r0.add(r2);
    L8:
        return r0;
    }

    public final void tf(@NotNull com.yy.hiyo.channel.cbase.module.radio.mask.a r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        if (this.k != null) goto L5;
        this.k = new com.yy.hiyo.channel.cbase.module.radio.mask.e(ChannelMode.RADIO_MODE);
    L5:
        com.yy.hiyo.channel.cbase.module.radio.mask.e r0 = this.k;
        if (r0 == null) goto L8;
        r0.m(r3);
    L8:
        com.yy.hiyo.channel.cbase.module.radio.mask.e r4 = this.k;
        if (r4 == null) goto L12;
        r4.j(ExpressionClassify.ClassifyNone.getValue());
        return;
    }

    public void uf(@NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        FragmentActivity r3 = r2.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "mvpContext.context");
        xf(r3);
    }

    public final void vf() {
        Af();
        boolean r0 = getChannel().R2().yf().isVideoMode();
        com.yy.hiyo.channel.cbase.channelhiido.f.a.M0(8, r0);
        if (rf().getBoolean("mask_new", false) == false) goto L6;
        SharedPreferences.Editor r1 = rf().edit();
        Intrinsics.checkNotNullExpressionValue(r1, "editor");
        r1.putBoolean("mask_new", false);
        r1.apply();
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void wf() {
        ((RadioLivePresenter) ((ChannelPageContext) getMvpContext()).getPresenter(RadioLivePresenter.class)).Hf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void yf() {
        new com.yy.hiyo.channel.plugins.radio.bottomadd.c(((ChannelPageContext) getMvpContext()).getContext()).D(ef(), sf());
        if (this.p.size() == this.q.size()) goto L10;
        com.yy.base.logger.m.d("VoiceRoomBottomAddPresenterV2", "showAudioEffectPanel preLoadSoundItemList!!!", new Object[0]);
        FragmentActivity r1 = ((ChannelPageContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        xf(r1);
        if (com.yy.base.g.f == true) goto L7;
        return;
    L7:
        if (com.yy.base.utils.g.e() == false) goto L12;
        ToastUtils.q(((ChannelPageContext) getMvpContext()).getContext(), "音效资源不完整，重新下载中~", 0);
        return;
    L12:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zf() {
        if (this.h != null) goto L6;
        FragmentActivity r1 = ((ChannelPageContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        this.h = new com.yy.hiyo.channel.cbase.module.radio.beauty.b(r1, ef());
    L6:
        if (this.l != null) goto L9;
        this.l = new com.yy.hiyo.channel.cbase.module.radio.beauty.j();
    L9:
        if (this.m != null) goto L11;
        this.m = new com.yy.hiyo.channel.cbase.module.radio.beauty.e(this.n, null);
    L11:
        com.yy.hiyo.channel.cbase.module.radio.beauty.h r0 = this.l;
        if (r0 == null) goto L14;
        com.yy.hiyo.channel.cbase.module.radio.beauty.b r2 = this.h;
        Intrinsics.e(r2);
        r0.d(r2);
    L14:
        com.yy.hiyo.channel.cbase.module.radio.beauty.f r3 = this.m;
        if (r3 == null) goto L17;
        com.yy.hiyo.channel.cbase.module.radio.beauty.b r4 = this.h;
        Intrinsics.e(r4);
        r3.o1(r4);
    L17:
        com.yy.hiyo.channel.cbase.module.radio.beauty.b r5 = this.h;
        if (r5 == null) goto L21;
        r5.K3();
        return;
    }
}
