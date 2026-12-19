package com.yy.hiyo.gamelist.home.adapter.module.gamewithuser.item;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a extends BaseGameHolder<GameWithUserItemData> {

    @NotNull
    private final View q;

    @NotNull
    private final RoundImageView r;

    @NotNull
    private final YYTextView s;

    @NotNull
    private final CircleImageView t;

    @NotNull
    private final CircleImageView u;

    @NotNull
    private final CircleImageView v;

    public a(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "itemLayout");
        super(r4, 0, 2, null);
        this.q = r4;
        View r0 = r4.findViewById(R.id.icon_card_bg);
        Intrinsics.checkNotNullExpressionValue(r0, "itemLayout.findViewById(R.id.icon_card_bg)");
        this.r = (RoundImageView) r0;
        View r1 = r4.findViewById(R.id.mTvPlayCount);
        Intrinsics.checkNotNullExpressionValue(r1, "itemLayout.findViewById(R.id.mTvPlayCount)");
        this.s = (YYTextView) r1;
        View r2 = r4.findViewById(R.id.mIvUserIcon0);
        Intrinsics.checkNotNullExpressionValue(r2, "itemLayout.findViewById(R.id.mIvUserIcon0)");
        this.t = (CircleImageView) r2;
        View r3 = r4.findViewById(R.id.mIvUserIcon1);
        Intrinsics.checkNotNullExpressionValue(r3, "itemLayout.findViewById(R.id.mIvUserIcon1)");
        this.u = (CircleImageView) r3;
        View r5 = r4.findViewById(R.id.mIvUserIcon2);
        Intrinsics.checkNotNullExpressionValue(r5, "itemLayout.findViewById(R.id.mIvUserIcon2)");
        this.v = (CircleImageView) r5;
    }

    private final void Y(List<String> r5) {
        k.E(this.t);
        k.E(this.u);
        k.E(this.v);
        if (r5 == null) goto L22;
        int r0 = 0;
        Iterator<T> r6 = r5.iterator();
    L6:
        if (r6.hasNext() == false) goto L26;
        Object r1 = r6.next();
        int r2 = r0 + 1;
        if (r0 >= 0) goto L10;
        r.v();
    L10:
        String r3 = (String) r1;
        if (r0 != 0) goto L13;
        k.Y(this.t);
        CircleImageView r4 = this.t;
    L20:
        g.Q(r4, r3);
    L21:
        r0 = r2;
        goto L6
    L13:
        if (r0 != 1) goto L15;
        k.Y(this.u);
        r4 = this.u;
        goto L20
    L15:
        if (r0 != 2) goto L21;
        k.Y(this.v);
        r4 = this.v;
        goto L20
    L26:
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void P(RoundImageView r1, AGameItemData r2) {
        Z(r1, (GameWithUserItemData) r2);
    }

    public void X(@NotNull GameWithUserItemData r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.u(r3);
        Y(r3.getUserIconList());
        ViewGroup.LayoutParams r0 = this.r.getLayoutParams();
        r0.width = r3.getCoverWidth();
        ViewGroup.LayoutParams r1 = this.r.getLayoutParams();
        r1.height = r3.getCoverHeight();
        this.s.setText(r3.getNewDesc());
    }

    protected void Z(@NotNull RoundImageView r3, @NotNull GameWithUserItemData r4) {
        Intrinsics.checkNotNullParameter(r3, "bgImageView");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        g.Q(r3, r4.rectangleCover + r4.getSizePostfix());
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void u(AItemData r1) {
        X((GameWithUserItemData) r1);
    }
}
