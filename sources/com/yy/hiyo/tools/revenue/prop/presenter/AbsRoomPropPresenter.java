package com.yy.hiyo.tools.revenue.prop.presenter;

import android.os.Message;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.service.n0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter;
import com.yy.hiyo.channel.cbase.tools.f;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.wallet.base.k;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.event.d;
import com.yy.hiyo.wallet.base.revenue.gift.event.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AbsRoomPropPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {
    protected final List<WeakReference<com.yy.hiyo.wallet.base.revenue.gift.event.b>> h;
    private String i;

    class a implements e<GiftItemInfo> {
        final /* synthetic */ com.yy.appbase.callback.b a;
        final /* synthetic */ AbsRoomPropPresenter b;

        a(AbsRoomPropPresenter r1, com.yy.appbase.callback.b r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(GiftItemInfo r4) {
            com.yy.appbase.callback.b r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r4 != null) goto L7;
        L13:
            boolean r5 = false;
        L14:
            r0.O1(Boolean.valueOf(r5), new Object[0]);
            return;
        L7:
            if (r4.isForceHidden() == true) goto L13;
            if (r4.isVisible() == false) goto L13;
            if (r4.getCount() <= 0) goto L13;
            r5 = true;
            goto L14
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, String r3) {
            com.yy.appbase.callback.b r4 = this.a;
            if (r4 == null) goto L6;
            r4.O1(Boolean.FALSE, new Object[0]);
            return;
        }
    }

    public AbsRoomPropPresenter() {
        this.h = new ArrayList();
        this.i = "";
    }

    public static /* synthetic */ List jf(AbsRoomPropPresenter r0) {
        return r0.vf();
    }

    private void lf() {
        int r1 = getChannel().R2().yf().mode;
        String r2 = getChannel().R2().yf().getPluginId();
        if (r1 == 14) goto L5;
    L9:
        String r0 = null;
    L10:
        ((k) ServiceManagerProxy.d().U(k.class)).i7().c(r1, r2, r0);
        return;
    L5:
        if (((IRadioModulePresenter) getPresenter(IRadioModulePresenter.class)).uf() == false) goto L9;
        r0 = ((IRadioModulePresenter) getPresenter(IRadioModulePresenter.class)).Cf();
        if (TextUtils.isEmpty(r0) == true) goto L9;
        goto L9
    }

    private void tf() {
        getPresenter(SeatLocationPresenter.class);
    }

    private boolean uf() {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(IVideoLinkMicPresenter.class) == true) goto L5;
        return false;
    L5:
        return ((IVideoLinkMicPresenter) getPresenter(IVideoLinkMicPresenter.class)).nf();
    }

    private /* synthetic */ List vf() {
        return getChannel().T2().g6().getSeatUidsList();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NonNull c r4, boolean r5) {
        super.Fc(r4, r5);
        ((k) ServiceManagerProxy.c().U(k.class)).Qr(true);
        if (r5 == true) goto L5;
        ((com.yy.hiyo.wallet.base.expiration.a) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.expiration.a.class)).as(getChannel().e(), pf(), B());
    L5:
        if (r5 == false) goto L7;
        return;
    L7:
        tf();
        sf(ef().getExtLayer());
    }

    public void H0(f r2) {
        rf().H0(r2);
    }

    public void Z0(f r2) {
        rf().Z0(r2);
    }

    protected String getRoomId() {
        return Ze().baseInfo.gid;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NonNull com.yy.hiyo.channel.cbase.context.c<c> r4) {
        super.mo751if(r4);
        zf((String) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).F7().getExtra("GIFT_TOKEN", ""));
        ((n0) ServiceManagerProxy.d().U(n0.class)).yK(new com.yy.hiyo.tools.revenue.prop.presenter.a(this));
        rf().r(getChannel(), Ze(), nf());
        lf();
    }

    public void kf(com.yy.hiyo.wallet.base.revenue.gift.event.b r3) {
        if (r3 == null) goto L5;
        this.h.add(new WeakReference(r3));
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable c r1) {
        super.la(r1);
    }

    public void mf(int r3, int r4, com.yy.appbase.callback.b<Boolean> r5) {
        ((k) ServiceManagerProxy.d().U(k.class)).qM(r3, r4, new a(this, r5));
    }

    @NonNull
    protected abstract d nf();

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((n0) ServiceManagerProxy.d().U(n0.class)).onDestroy();
        this.h.clear();
        ((com.yy.hiyo.wallet.base.expiration.a) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.expiration.a.class)).onDestroy();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(@NonNull h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public int pf() {
        if (B() == 14) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L10;
        String r0 = null;
    L11:
        m.l("AbsRoomPropPresenter", "getGiftChannel isInRadioCloudGame: " + r1, new Object[0]);
        return com.yy.hiyo.channel.gift.c.a.c(getChannel(), uf(), r1, r0);
    L10:
        r0 = ((IRadioModulePresenter) getPresenter(IRadioModulePresenter.class)).Cf();
        goto L11
    L5:
        if (((IRadioModulePresenter) getPresenter(IRadioModulePresenter.class)).uf() == false) goto L7;
        r1 = true;
        goto L8
    }

    @Nullable
    public com.yy.hiyo.wallet.base.revenue.prop.bean.b qf() {
        int r0 = nf().b3();
        com.yy.hiyo.wallet.base.revenue.prop.bean.b r1 = new com.yy.hiyo.wallet.base.revenue.prop.bean.b();
        if (r0 <= 0) goto L5;
        boolean r2 = true;
        r1.b(r0);
    L6:
        int r3 = nf().L();
        if (r3 <= 0) goto L9;
        r1.c(r3);
    L9:
        if (r2 == false) goto L11;
        return r1;
    L11:
        return null;
    L5:
        r2 = false;
        goto L6
    }

    @NonNull
    protected abstract com.yy.hiyo.tools.revenue.prop.c rf();

    public void sf(ViewGroup r2) {
        rf().p(r2);
    }

    public void wf(@NotNull Message r2) {
        Object r3 = r2.obj;
        if ((r3 instanceof com.yy.hiyo.wallet.base.revenue.gift.f) == false) goto L9;
        com.yy.hiyo.wallet.base.revenue.gift.f r4 = (com.yy.hiyo.wallet.base.revenue.gift.f) r3;
        com.yy.hiyo.tools.revenue.prop.c r0 = rf();
        if (r0 == null) goto L7;
        r4.a(r0.b());
        return;
    L7:
        r4.onError();
        return;
    }

    public void xf() {
        rf().n();
    }

    public void yf(com.yy.hiyo.wallet.base.revenue.prop.bean.e r2) {
        rf().c(r2);
    }

    public void zf(String r1) {
        this.i = r1;
    }
}
