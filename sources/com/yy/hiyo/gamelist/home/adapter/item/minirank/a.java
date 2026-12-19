package com.yy.hiyo.gamelist.home.adapter.item.minirank;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.minirank.widget.MiniRankGameItemLayout;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a extends com.yy.hiyo.gamelist.home.adapter.item.b<MiniRankBaseData> {

    @NotNull
    private final YYTextView f;

    @NotNull
    private final MiniRankGameItemLayout g;

    @NotNull
    private final MiniRankGameItemLayout h;

    @NotNull
    private final MiniRankGameItemLayout i;

    @NotNull
    private final RoundImageView j;

    @NotNull
    private final C1893a k;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.minirank.a$a, reason: collision with other inner class name */
    public static final class C1893a implements Function2<MiniRankGameItemLayout, MiniRankGameData, Unit> {
        final /* synthetic */ a a;

        C1893a(a r1) {
            this.a = r1;
        }

        public void a(@NotNull MiniRankGameItemLayout r2, @NotNull MiniRankGameData r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "gameData");
            a.I(this.a, r2, r3);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(MiniRankGameItemLayout r1, MiniRankGameData r2) {
            a(r1, r2);
            return Unit.a;
        }
    }

    public a(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemLayout");
        super(r3);
        View r0 = r3.findViewById(R.id.mTvRankName);
        Intrinsics.checkNotNullExpressionValue(r0, "itemLayout.findViewById(R.id.mTvRankName)");
        this.f = (YYTextView) r0;
        View r1 = r3.findViewById(R.id.mLayoutRank1);
        Intrinsics.checkNotNullExpressionValue(r1, "itemLayout.findViewById(R.id.mLayoutRank1)");
        this.g = (MiniRankGameItemLayout) r1;
        View r2 = r3.findViewById(R.id.mLayoutRank2);
        Intrinsics.checkNotNullExpressionValue(r2, "itemLayout.findViewById(R.id.mLayoutRank2)");
        this.h = (MiniRankGameItemLayout) r2;
        View r4 = r3.findViewById(R.id.mLayoutRank3);
        Intrinsics.checkNotNullExpressionValue(r4, "itemLayout.findViewById(R.id.mLayoutRank3)");
        this.i = (MiniRankGameItemLayout) r4;
        View r5 = r3.findViewById(R.id.mIvRankCover);
        Intrinsics.checkNotNullExpressionValue(r5, "itemLayout.findViewById(R.id.mIvRankCover)");
        this.j = (RoundImageView) r5;
        this.k = new C1893a(this);
    }

    public static final /* synthetic */ void I(a r0, View r1, MiniRankBaseData r2) {
        r0.E(r1, r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        J((MiniRankBaseData) r1);
    }

    protected void J(@NotNull MiniRankBaseData r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.A(r5);
        this.itemView.setOnClickListener(null);
        MiniRankItemData r6 = (MiniRankItemData) r5;
        this.f.setText(r6.getRankName());
        this.g.setMPlayBtnClickListener(this.k);
        this.h.setMPlayBtnClickListener(this.k);
        this.i.setMPlayBtnClickListener(this.k);
        k.E(this.g);
        k.E(this.h);
        k.E(this.i);
        this.j.setImageResource(R.drawable.home_list_mini_rank_item_default_cover_shape);
        g.Q(this.j, r6.getRankCover());
        Iterator<T> r7 = r6.getRankList().iterator();
        int r0 = 0;
    L4:
        if (r7.hasNext() == false) goto L20;
        Object r1 = r7.next();
        int r2 = r0 + 1;
        if (r0 >= 0) goto L8;
        r.v();
    L8:
        MiniRankGameData r3 = (MiniRankGameData) r1;
        if (r0 != 0) goto L11;
        k.Y(this.g);
        MiniRankGameItemLayout r4 = this.g;
    L18:
        r4.V(r0, r3);
    L19:
        r0 = r2;
        goto L4
    L11:
        if (r0 != 1) goto L13;
        k.Y(this.h);
        r4 = this.h;
        goto L18
    L13:
        if (r0 != 2) goto L19;
        k.Y(this.i);
        r4 = this.i;
        goto L18
    }
}
