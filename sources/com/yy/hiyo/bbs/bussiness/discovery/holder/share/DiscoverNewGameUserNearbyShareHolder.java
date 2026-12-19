package com.yy.hiyo.bbs.bussiness.discovery.holder.share;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.d;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.bussiness.discovery.bean.e;
import com.yy.hiyo.bbs.f1;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscoverNewGameUserNearbyShareHolder extends c<e> {
    private final int A;
    private final RoundImageView B;
    private final YYTextView C;

    public DiscoverNewGameUserNearbyShareHolder(@NotNull ViewGroup r7, int r8, @NotNull Function2<? super Integer, ? super com.yy.hiyo.bbs.base.bean.c, Unit> r9) {
        Intrinsics.checkNotNullParameter(r7, "parent");
        Intrinsics.checkNotNullParameter(r9, "onInviteClickedListener");
        super(r7, r8, true, r9);
        this.A = r8;
        RoundImageView r0 = (RoundImageView) this.itemView.findViewById(R.id.bgImage);
        this.B = r0;
        this.C = (YYTextView) this.itemView.findViewById(R.id.gameText);
        k.k(r0, 0, new AnonymousClass1(this), 1, null);
    }

    public static final /* synthetic */ void S(DiscoverNewGameUserNearbyShareHolder r0) {
        r0.T();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void T() {
        Bundle r0 = new Bundle();
        r0.putLong("target_uid", ((e) getData()).h().uid);
        r0.putInt("im_page_mode", 1);
        r0.putString("im_page_text", ((e) getData()).j().c());
        if (this.A != 2) goto L5;
        int r1 = 16;
    L6:
        r0.putInt("im_page_source", r1);
        Message r2 = Message.obtain();
        r2.what = d.IM_ROOM_SHOW;
        r2.setData(r0);
        v.r().n(r2);
        if (this.A != 6) goto L9;
        int r3 = 29;
    L10:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.k(r3, ((e) getData()).g(), ((e) getData()).h().uid, ((e) getData()).f(), "3", this.A);
        return;
    L9:
        r3 = 23;
        goto L10
    L5:
        r1 = 15;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.share.c, com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public /* bridge */ /* synthetic */ void O(com.yy.hiyo.bbs.base.bean.c r1) {
        U((e) r1);
    }

    public void U(@NotNull e r4) {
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
        g.K(this.B, r4.j().b().getIconUrl(), 0);
        this.C.setText(r4.j().a());
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.share.c, com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        U((e) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        return R.layout.item_discover_people_game_new_content_layout;
    }
}
