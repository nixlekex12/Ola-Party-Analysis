package com.yy.hiyo.gamelist.home.adapter.item.favorite;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder;
import com.yy.hiyo.gamelist.home.ui.widget.FlagIconWrapper;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.press.d;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class FavoriteItemHolder extends BaseGameHolder<FavoriteItemData> {

    @NotNull
    public static final a r = null;

    @NotNull
    private static final j<String> s = null;

    @NotNull
    private final FlagIconWrapper q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a() {
            return (String) FavoriteItemHolder.X().getValue();
        }
    }

    static {
        r = new a(null);
        s = k.a(LazyThreadSafetyMode.NONE, FavoriteItemHolder$Companion$thumbnailFix$2.INSTANCE);
    }

    public FavoriteItemHolder(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        super(r4, 0, 2, null);
        View r1 = r4.findViewById(R.id.flagIconHolder);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.flagIconHolder)");
        this.q = new FlagIconWrapper((YYPlaceHolderView) r1);
        d.d(r4, true);
    }

    public static final /* synthetic */ j X() {
        return s;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        Z((FavoriteItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void P(RoundImageView r1, AGameItemData r2) {
        Y(r1, (FavoriteItemData) r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void Q(AGameItemData r1) {
        Z((FavoriteItemData) r1);
    }

    protected void Y(@NotNull RoundImageView r2, @NotNull FavoriteItemData r3) {
        Intrinsics.checkNotNullParameter(r2, "bgImageView");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        com.yy.weight.extensions.k.s(r2, r3.rectangleCover + r.a());
    }

    protected void Z(@NotNull FavoriteItemData r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        super.Q(r12);
        FlagIconWrapper.f(this.q, r12.isFavourite(), r12.getFlagIcon(), false, CommonExtensionsKt.d(8).floatValue(), 0.0f, 0.0f, CommonExtensionsKt.d(8).floatValue(), 52, null);
    }
}
