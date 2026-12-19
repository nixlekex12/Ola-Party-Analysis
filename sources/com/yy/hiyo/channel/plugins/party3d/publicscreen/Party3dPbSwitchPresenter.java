package com.yy.hiyo.channel.plugins.party3d.publicscreen;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class Party3dPbSwitchPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements e {
    private Party3dPbSwitchView h;
    private boolean i;
    private long j;
    private long k;

    public static final class a implements com.yy.hiyo.channel.cbase.publicscreen.callback.a.InterfaceC1235a {
        final /* synthetic */ Party3dPbSwitchPresenter a;

        a(Party3dPbSwitchPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.a.InterfaceC1235a
        public void onHide() {
            Party3dPbSwitchPresenter.nf(this.a, false);
            View r0 = ((IPublicScreenModulePresenter) this.a.getPresenter(IPublicScreenModulePresenter.class)).kf();
            if (r0 == null) goto L5;
            k.Y(r0);
        L5:
            Party3dPbSwitchView r1 = Party3dPbSwitchPresenter.lf(this.a);
            RecyclerView r2 = null;
            if (r1 != null) goto L8;
            Intrinsics.x("mView");
            r1 = null;
        L8:
            k.Y(r1);
            if (r0 == null) goto L11;
            View r3 = r0.findViewById(R.id.rv_chat);
        L13:
            if ((r3 instanceof RecyclerView) == false) goto L15;
            r2 = (RecyclerView) r3;
        L15:
            if (r2 == null) goto L19;
            RecyclerView.Adapter r4 = r2.getAdapter();
            if (r4 == null) goto L19;
            r4.notifyDataSetChanged();
        L19:
            Party3dPbSwitchPresenter.pf(this.a, SystemClock.uptimeMillis());
            return;
        L11:
            r3 = null;
            goto L13
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.a.InterfaceC1235a
        public void onShow() {
            Party3dPbSwitchPresenter.nf(this.a, true);
            View r0 = ((IPublicScreenModulePresenter) this.a.getPresenter(IPublicScreenModulePresenter.class)).kf();
            if (r0 == null) goto L5;
            k.E(r0);
        L5:
            Party3dPbSwitchView r1 = Party3dPbSwitchPresenter.lf(this.a);
            if (r1 != null) goto L8;
            Intrinsics.x("mView");
            r1 = null;
        L8:
            k.E(r1);
            if (Party3dPbSwitchPresenter.kf(this.a) == (-1)) goto L12;
            Party3dPbSwitchPresenter r2 = this.a;
            Party3dPbSwitchPresenter.qf(r2, Party3dPbSwitchPresenter.mf(r2) + (SystemClock.uptimeMillis() - Party3dPbSwitchPresenter.kf(this.a)));
            Party3dPbSwitchPresenter.pf(this.a, -1);
            return;
        }
    }

    public Party3dPbSwitchPresenter() {
        this.j = -1;
    }

    public static /* synthetic */ void jf(Party3dPbSwitchPresenter r0, View r1) {
        sf(r0, r1);
    }

    public static final /* synthetic */ long kf(Party3dPbSwitchPresenter r2) {
        return r2.j;
    }

    public static final /* synthetic */ Party3dPbSwitchView lf(Party3dPbSwitchPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ long mf(Party3dPbSwitchPresenter r2) {
        return r2.k;
    }

    public static final /* synthetic */ void nf(Party3dPbSwitchPresenter r0, boolean r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void pf(Party3dPbSwitchPresenter r0, long r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void qf(Party3dPbSwitchPresenter r0, long r1) {
        r0.k = r1;
    }

    private final void rf() {
        if (this.j == (-1)) goto L5;
        this.k += SystemClock.uptimeMillis() - this.j;
        this.j = -1;
    L5:
        com.yy.hiyo.channel.cbase.module.party3d.a.a.b(cf(), e(), String.valueOf(this.k));
    }

    private static final void sf(Party3dPbSwitchPresenter r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ((IPublicScreenModulePresenter) r3.getPresenter(IPublicScreenModulePresenter.class)).lf().show();
        String r0 = "2";
        if (r3.getChannel().t3().S1() == false) goto L6;
        String r5 = "1";
    L10:
        if (r3.i == false) goto L12;
        r0 = "1";
    L12:
        com.yy.hiyo.channel.cbase.module.party3d.a.a.l(r3.e(), r3.cf(), r5, r0);
        return;
    L6:
        if (r3.getChannel().T2().W8() == false) goto L8;
        r5 = "2";
        goto L10
    L8:
        r5 = "3";
        goto L10
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        rf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r6) {
        Intrinsics.checkNotNullParameter(r6, "container");
        if ((r6 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        YYPlaceHolderView r7 = (YYPlaceHolderView) r6;
        Context r2 = r7.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "container.context");
        Party3dPbSwitchView r4 = null;
        Party3dPbSwitchView r1 = new Party3dPbSwitchView(r2, null, 2, null);
        this.h = r1;
        r7.c(r1);
        ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).lf().Dd(new a(this));
        Party3dPbSwitchView r8 = this.h;
        if (r8 != null) goto L8;
        Intrinsics.x("mView");
    L9:
        r4.setOnClickListener(new com.yy.hiyo.channel.plugins.party3d.publicscreen.a(this));
        ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).lf().hide();
        return;
    L8:
        r4 = r8;
        goto L9
    }
}
