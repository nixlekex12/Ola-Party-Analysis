package com.yy.hiyo.gamelist.home.adapter.item.quarter;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.ui.widget.FlagIconWrapper;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class b extends com.yy.hiyo.gamelist.home.adapter.item.c<QuarterItemData> {

    @NotNull
    private static final a k = null;
    private static final int l = 0;

    @NotNull
    private static final String m = null;

    @NotNull
    private final RoundImageView g;

    @NotNull
    private final RoundImageView h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final FlagIconWrapper j;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
        int r0 = w0.j(g.b) / 4;
        l = r0;
        String r1 = x1.v(r0, r0, true);
        Intrinsics.checkNotNullExpressionValue(r1, "getThumbnailPostfixPx(IT…        ITEM_WIDTH, true)");
        m = r1;
    }

    public b(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        super(r4);
        View r1 = r4.findViewById(R.id.flagIconHolder);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.flagIconHolder)");
        this.j = new FlagIconWrapper((YYPlaceHolderView) r1);
        View r0 = r4.findViewById(R.id.icon_card_bg);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.icon_card_bg)");
        this.g = (RoundImageView) r0;
        View r2 = r4.findViewById(R.id.tv_card);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.tv_card)");
        this.i = (YYTextView) r2;
        View r5 = r4.findViewById(R.id.bottom_card_bg);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.bottom_card_bg)");
        this.h = (RoundImageView) r5;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        K((QuarterItemData) r1);
    }

    public void K(@NotNull QuarterItemData r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        super.A(r12);
        int r0 = i.c(r12.bgColor);
        this.h.setLoadingColor(r0);
        this.g.setLoadingColor(r0);
        com.yy.base.imageloader.g.Q(this.g, r12.squareCover + m);
        this.i.setText(r12.title);
        FlagIconWrapper.e(this.j, r12.getFlagIcon(), false, CommonExtensionsKt.d(10).floatValue(), 0.0f, 0.0f, CommonExtensionsKt.d(10).floatValue(), 26, null);
    }
}
