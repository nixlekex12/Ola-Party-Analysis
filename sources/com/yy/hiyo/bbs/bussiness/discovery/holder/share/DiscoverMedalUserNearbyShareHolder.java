package com.yy.hiyo.bbs.bussiness.discovery.holder.share;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.bbs.bussiness.discovery.bean.i;
import com.yy.hiyo.bbs.f1;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscoverMedalUserNearbyShareHolder extends c<i> {
    private final int A;
    private final RoundImageView B;
    private final YYTextView C;
    private final YYTextView D;

    public DiscoverMedalUserNearbyShareHolder(@NotNull ViewGroup r7, int r8, @NotNull Function2<? super Integer, ? super com.yy.hiyo.bbs.base.bean.c, Unit> r9) {
        Intrinsics.checkNotNullParameter(r7, "parent");
        Intrinsics.checkNotNullParameter(r9, "onInviteClickedListener");
        super(r7, r8, false, r9);
        this.A = r8;
        RoundImageView r0 = (RoundImageView) this.itemView.findViewById(R.id.bgImage);
        this.B = r0;
        this.C = (YYTextView) this.itemView.findViewById(R.id.gameText);
        this.D = (YYTextView) this.itemView.findViewById(R.id.viewBtn);
        k.k(r0, 0, new AnonymousClass1(this), 1, null);
    }

    public static final /* synthetic */ void S(DiscoverMedalUserNearbyShareHolder r0) {
        r0.T();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void T() {
        if (this.A != 2) goto L5;
        int r0 = ProfileReportBean.ShowSource.b();
    L6:
        P(r0);
        String r1 = UriProvider.A0(((i) getData()).h().uid, ((i) getData()).j().c());
        ((i0) ServiceManagerProxy.c().U(i0.class)).nO(r1);
        if (this.A != 6) goto L9;
        int r2 = 29;
    L10:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.k(r2, ((i) getData()).g(), ((i) getData()).h().uid, ((i) getData()).f(), "4", this.A);
        return;
    L9:
        r2 = 23;
        goto L10
    L5:
        r0 = ProfileReportBean.ShowSource.q();
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.share.c, com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public /* bridge */ /* synthetic */ void O(com.yy.hiyo.bbs.base.bean.c r1) {
        U((i) r1);
    }

    public void U(@NotNull i r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.O(r4);
        if (f1.b(false) == true) goto L8;
        View r5 = A().getContentView();
        if (r5 == null) goto L7;
        k.E(r5);
    L7:
        k.Y(E());
        return;
    L8:
        View r1 = A().getContentView();
        if (r1 == null) goto L11;
        k.Y(r1);
    L11:
        k.E(E());
        this.D.setText(R.string.discover_game_challenge);
        g.K(this.B, r4.j().b(), 0);
        this.C.setText(r4.j().a());
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.share.c, com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        U((i) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        return R.layout.item_discover_people_game_content_layout;
    }
}
