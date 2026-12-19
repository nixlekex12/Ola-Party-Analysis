package com.yy.hiyo.gamelist.home.data.parse;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder;
import com.yy.hiyo.gamelist.home.ui.widget.NewGameDownloadingLayout;
import com.yy.weight.image.RoundImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class u extends BaseGameHolder<CoinSingleItemData> {

    @NotNull
    private static final a t = null;

    @NotNull
    private static final String u = null;
    private static final int v = 0;

    @NotNull
    private final com.yy.hiyo.gamelist.databinding.k q;
    private View r;

    @NotNull
    private final b s;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Function1<GameDownloadInfo.DownloadState, Unit> {
        final /* synthetic */ u a;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[GameDownloadInfo.DownloadState.values().length];
                r0[GameDownloadInfo.DownloadState.downloading.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
            L13:
                r0[GameDownloadInfo.DownloadState.download_wait.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
            L19:
                r0[GameDownloadInfo.DownloadState.wait_in_line.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
            L15:
                r0[GameDownloadInfo.DownloadState.download_start.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
            L7:
                a = r0;
            }
        }

        b(u r1) {
            this.a = r1;
        }

        public void a(@Nullable GameDownloadInfo.DownloadState r4) {
            if (r4 != null) goto L4;
            int r5 = -1;
        L6:
            if (r5 != 1) goto L8;
        L14:
            NewGameDownloadingLayout r6 = this.a.X().f;
            Intrinsics.checkNotNullExpressionValue(r6, "binding.layoutGameDownloading");
            com.yy.weight.extensions.k.Y(r6);
            YYTextView r7 = this.a.X().g;
            Intrinsics.checkNotNullExpressionValue(r7, "binding.playBtn");
            com.yy.weight.extensions.k.E(r7);
            return;
        L8:
            if (r5 == 2) goto L14;
            if (r5 == 3) goto L14;
            if (r5 == 4) goto L14;
            NewGameDownloadingLayout r8 = this.a.X().f;
            Intrinsics.checkNotNullExpressionValue(r8, "binding.layoutGameDownloading");
            com.yy.weight.extensions.k.E(r8);
            YYTextView r9 = this.a.X().g;
            Intrinsics.checkNotNullExpressionValue(r9, "binding.playBtn");
            com.yy.weight.extensions.k.Y(r9);
            return;
        L4:
            r5 = a.a[r4.ordinal()];
            goto L6
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GameDownloadInfo.DownloadState r1) {
            a(r1);
            return Unit.a;
        }
    }

    static {
        t = new a(null);
        String r0 = x1.s(52);
        Intrinsics.checkNotNullExpressionValue(r0, "getThumbnailPostfix(52)");
        u = r0;
        v = (int) (com.yy.hiyo.gamelist.home.ui.k.d() * 0.875f);
    }

    public u(@NotNull com.yy.hiyo.gamelist.databinding.k r5) {
        Intrinsics.checkNotNullParameter(r5, "binding");
        YYConstraintLayout r0 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, 0, 2, null);
        this.q = r5;
        this.r = this.itemView.findViewById(R.id.icon_card_fl);
        this.s = new b(this);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        Z((CoinSingleItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void P(RoundImageView r1, AGameItemData r2) {
        Y(r1, (CoinSingleItemData) r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void Q(AGameItemData r1) {
        Z((CoinSingleItemData) r1);
    }

    @NotNull
    public final com.yy.hiyo.gamelist.databinding.k X() {
        return this.q;
    }

    protected void Y(@NotNull RoundImageView r6, @NotNull CoinSingleItemData r7) {
        Intrinsics.checkNotNullParameter(r6, "bgImageView");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        com.yy.weight.extensions.k.s(r6, r7.squareCover + u);
        if (r7.isGold == false) goto L6;
        com.yy.framework.core.v r8 = com.yy.framework.core.v.r();
        int r9 = com.yy.appbase.growth.l.p;
        View r3 = this.r;
        Intrinsics.checkNotNullExpressionValue(r3, "mIconLayout");
        r8.e(r9, new com.yy.appbase.growth.f(new com.yy.hiyo.coins.base.growth.a(1, r3), M()));
        return;
    }

    protected void Z(@NotNull CoinSingleItemData r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.Q(r6);
        View r0 = this.itemView;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        r1.width = ((Number) CommonExtensionsKt.y(r6.isHorizonScroll(), Integer.valueOf(v), -1)).intValue();
        r0.requestLayout();
        YYTextView r2 = this.q.h;
        if (r6.desc.length() != 0) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L8;
        String r4 = r6.title;
    L9:
        r2.setText(r4);
        this.q.f.setData(r6);
        this.q.f.setMDownloadStateChangeListener(this.s);
        return;
    L8:
        r4 = r6.desc;
        goto L9
    L5:
        r3 = false;
        goto L6
    }
}
