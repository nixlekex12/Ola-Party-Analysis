package com.yy.hiyo.gamelist.home.adapter.item.favorite;

import android.view.View;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.x0;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.ui.widget.FlagIconWrapper;
import com.yy.hiyo.gamelist.home.ui.widget.NewGameDownloadingLayout;
import com.yy.hiyo.gamelist.home.ui.widget.flipper.CustomViewFlipper;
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
public final class FavoriteDetailItemHolder extends BaseGameHolder<FavoriteDetailData> {

    @NotNull
    public static final a y = null;

    @NotNull
    private static final j<String> z = null;

    @NotNull
    private final FlagIconWrapper q;

    @NotNull
    private final TextView r;

    @NotNull
    private final CustomViewFlipper s;

    @NotNull
    private final TextView t;

    @NotNull
    private final TextView u;

    @NotNull
    private final j v;

    @NotNull
    private final TextView w;

    @NotNull
    private final j x;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ String a(a r0) {
            return r0.b();
        }

        private final String b() {
            Object r0 = FavoriteDetailItemHolder.a0().getValue();
            Intrinsics.checkNotNullExpressionValue(r0, "<get-thumbnailFix>(...)");
            return (String) r0;
        }
    }

    static {
        y = new a(null);
        z = k.a(LazyThreadSafetyMode.NONE, FavoriteDetailItemHolder$Companion$thumbnailFix$2.INSTANCE);
    }

    public FavoriteDetailItemHolder(@NotNull final View r4) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        super(r4, 0, 2, null);
        View r1 = r4.findViewById(R.id.flagIconHolder);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.flagIconHolder)");
        this.q = new FlagIconWrapper((YYPlaceHolderView) r1);
        View r0 = r4.findViewById(R.id.tvFavourite);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById<TextView>(R.id.tvFavourite)");
        this.r = (TextView) r0;
        View r2 = r4.findViewById(R.id.vfPlayer);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById<Cu…ewFlipper>(R.id.vfPlayer)");
        this.s = (CustomViewFlipper) r2;
        View r3 = r4.findViewById(R.id.tvPlayerPart);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById<TextView>(R.id.tvPlayerPart)");
        this.t = (TextView) r3;
        View r5 = r4.findViewById(R.id.tvTime);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById<TextView>(R.id.tvTime)");
        this.u = (TextView) r5;
        LazyThreadSafetyMode r6 = LazyThreadSafetyMode.NONE;
        this.v = k.a(r6, new FavoriteDetailItemHolder$mDownloadingView$2(r4, this));
        View r7 = r4.findViewById(R.id.tvPlay);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById<TextView>(R.id.tvPlay)");
        this.w = (TextView) r7;
        this.x = k.a(r6, new FavoriteDetailItemHolder$mOnlineAdapter$2(this));
        d.d(r4, true);
    }

    public static final /* synthetic */ NewGameDownloadingLayout X(FavoriteDetailItemHolder r0) {
        return r0.b0();
    }

    public static final /* synthetic */ CustomViewFlipper Y(FavoriteDetailItemHolder r0) {
        return r0.s;
    }

    public static final /* synthetic */ TextView Z(FavoriteDetailItemHolder r0) {
        return r0.w;
    }

    public static final /* synthetic */ j a0() {
        return z;
    }

    private final NewGameDownloadingLayout b0() {
        Object r0 = this.v.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mDownloadingView>(...)");
        return (NewGameDownloadingLayout) r0;
    }

    private final com.yy.hiyo.gamelist.home.ui.widget.flipper.a c0() {
        return (com.yy.hiyo.gamelist.home.ui.widget.flipper.a) this.x.getValue();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        e0((FavoriteDetailData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void C(AItemData r1) {
        f0((FavoriteDetailData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void P(RoundImageView r1, AGameItemData r2) {
        d0(r1, (FavoriteDetailData) r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void Q(AGameItemData r1) {
        e0((FavoriteDetailData) r1);
    }

    protected void d0(@NotNull RoundImageView r3, @NotNull FavoriteDetailData r4) {
        Intrinsics.checkNotNullParameter(r3, "bgImageView");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        if (Intrinsics.c(r4.squareCover, r4.rectangleCover) == false) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append(r4.rectangleCover);
        String r5 = FavoriteItemHolder.r.a();
    L6:
        r0.append(r5);
        com.yy.weight.extensions.k.s(r3, r0.toString());
        return;
    L5:
        r0 = new StringBuilder();
        r0.append(r4.squareCover);
        r5 = a.a(y);
        goto L6
    }

    protected void e0(@NotNull FavoriteDetailData r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        super.Q(r12);
        if (r12.isFavourite() == false) goto L5;
        com.yy.weight.extensions.k.Y(this.r);
    L7:
        if (r12.desc.length() <= 0) goto L9;
        boolean r0 = true;
    L10:
        if (r0 == false) goto L13;
        com.yy.weight.extensions.k.E(this.s);
        com.yy.weight.extensions.k.Y(this.t);
        this.t.setText(r12.desc);
    L16:
        this.u.setText(r12.formatLatestPlayTime());
        b0().setData(r12);
        FlagIconWrapper.f(this.q, r12.isFavourite(), r12.getFlagIcon(), false, CommonExtensionsKt.d(8).floatValue(), 0.0f, 0.0f, CommonExtensionsKt.d(8).floatValue(), 52, null);
        return;
    L13:
        if (r12.player <= 0) goto L15;
        com.yy.weight.extensions.k.Y(this.s);
        com.yy.weight.extensions.k.Y(this.t);
        this.t.setText(x0.k(R.string.game_player));
        c0().e(r12.player);
        goto L16
    L15:
        com.yy.weight.extensions.k.E(this.s);
        com.yy.weight.extensions.k.E(this.t);
        goto L16
    L9:
        r0 = false;
        goto L10
    L5:
        com.yy.weight.extensions.k.E(this.r);
        goto L7
    }

    protected void f0(@NotNull FavoriteDetailData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.C(r2);
        com.yy.hiyo.gamelist.home.adapter.item.favourite.j r0 = com.yy.hiyo.gamelist.home.adapter.item.favourite.j.a;
        AModuleData r3 = r2.moduleData;
        if (r3 == null) goto L5;
        String r4 = r3.moduleId;
    L6:
        r0.b(r4);
        return;
    L5:
        r4 = null;
        goto L6
    }
}
