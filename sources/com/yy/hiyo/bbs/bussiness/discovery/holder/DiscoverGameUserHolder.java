package com.yy.hiyo.bbs.bussiness.discovery.holder;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.f1;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscoverGameUserHolder extends DiscoverWithFollowHolder<com.yy.hiyo.bbs.bussiness.discovery.bean.e> {
    private final int B;
    private final RoundImageView C;
    private final YYTextView D;
    private final YYTextView E;

    public DiscoverGameUserHolder(@NotNull ViewGroup r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "parent");
        super(r8, r9, false, 4, null);
        this.B = r9;
        RoundImageView r0 = (RoundImageView) this.itemView.findViewById(R.id.bgImage);
        this.C = r0;
        this.D = (YYTextView) this.itemView.findViewById(R.id.gameText);
        this.E = (YYTextView) this.itemView.findViewById(R.id.viewBtn);
        com.yy.weight.extensions.k.k(r0, 0, new AnonymousClass1(this), 1, null);
    }

    public static final /* synthetic */ void W(DiscoverGameUserHolder r0) {
        r0.X();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void X() {
        Bundle r0 = new Bundle();
        r0.putLong("target_uid", ((com.yy.hiyo.bbs.bussiness.discovery.bean.e) getData()).h().uid);
        r0.putInt("im_page_mode", 1);
        r0.putString("im_page_text", ((com.yy.hiyo.bbs.bussiness.discovery.bean.e) getData()).j().c());
        if (this.B != 2) goto L5;
        int r1 = 16;
    L6:
        r0.putInt("im_page_source", r1);
        Message r2 = Message.obtain();
        r2.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        r2.setData(r0);
        v.r().n(r2);
        if (this.B != 6) goto L9;
        int r3 = 29;
    L10:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.k(r3, ((com.yy.hiyo.bbs.bussiness.discovery.bean.e) getData()).g(), ((com.yy.hiyo.bbs.bussiness.discovery.bean.e) getData()).h().uid, ((com.yy.hiyo.bbs.bussiness.discovery.bean.e) getData()).f(), "3", this.B);
        return;
    L9:
        r3 = 23;
        goto L10
    L5:
        r1 = 15;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.DiscoverWithFollowHolder, com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public /* bridge */ /* synthetic */ void O(com.yy.hiyo.bbs.base.bean.c r1) {
        Y((com.yy.hiyo.bbs.bussiness.discovery.bean.e) r1);
    }

    public void Y(@NotNull com.yy.hiyo.bbs.bussiness.discovery.bean.e r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.O(r4);
        if (f1.b(false) == true) goto L8;
        View r5 = A().getContentView();
        if (r5 == null) goto L7;
        com.yy.weight.extensions.k.E(r5);
    L7:
        com.yy.weight.extensions.k.Y(E());
        return;
    L8:
        View r1 = A().getContentView();
        if (r1 == null) goto L11;
        com.yy.weight.extensions.k.Y(r1);
    L11:
        com.yy.weight.extensions.k.E(E());
        this.E.setText(R.string.discover_game_challenge);
        com.yy.base.imageloader.g.K(this.C, r4.j().b().getIconUrl(), 0);
        this.D.setText(r4.j().a());
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.DiscoverWithFollowHolder, com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        Y((com.yy.hiyo.bbs.bussiness.discovery.bean.e) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        return R.layout.item_discover_people_game_content_layout;
    }
}
