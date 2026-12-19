package com.yy.hiyo.gamelist.home.topchart.page.trendingpage;

import android.view.View;
import com.chad.library.adapter.base.BaseViewHolder;
import com.live.party.R;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.gamelist.home.adapter.item.topchart.TopChartGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.topchart.e;
import com.yy.hiyo.gamelist.home.ui.widget.NewGameDownloadingLayout;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class TrendingHolder extends BaseViewHolder {

    @NotNull
    private TopChartGameItemData b;

    @NotNull
    private final a c;

    public static final class a implements Function1<GameDownloadInfo.DownloadState, Unit> {
        final /* synthetic */ TrendingHolder a;

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.topchart.page.trendingpage.TrendingHolder$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C1930a {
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

        a(TrendingHolder r1) {
            this.a = r1;
        }

        public void a(@Nullable GameDownloadInfo.DownloadState r6) {
            NewGameDownloadingLayout r0 = (NewGameDownloadingLayout) this.a.getView(R.id.layoutGameDownloading);
            if (r6 != null) goto L5;
            int r7 = -1;
        L7:
            if (r7 != 1) goto L9;
        L15:
            Intrinsics.checkNotNullExpressionValue(r0, "loadingLayout");
            k.Y(r0);
            this.a.setGone(R.id.tvGamePlay, false);
            return;
        L9:
            if (r7 == 2) goto L15;
            if (r7 == 3) goto L15;
            if (r7 == 4) goto L15;
            Intrinsics.checkNotNullExpressionValue(r0, "loadingLayout");
            k.E(r0);
            this.a.setGone(R.id.tvGamePlay, true);
            return;
        L5:
            r7 = C1930a.a[r6.ordinal()];
            goto L7
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GameDownloadInfo.DownloadState r1) {
            a(r1);
            return Unit.a;
        }
    }

    public TrendingHolder(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2);
        this.b = new TopChartGameItemData();
        this.c = new a(this);
    }

    public final void s(@NotNull e r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        TopChartGameItemData r0 = this.b;
        r0.itemId = r3.b().getGid();
        TopChartGameItemData r1 = this.b;
        r1.bgColor = r3.b().bgColor;
        NewGameDownloadingLayout r4 = (NewGameDownloadingLayout) getView(R.id.layoutGameDownloading);
        r4.setData(this.b);
        r4.setMDownloadStateChangeListener(this.c);
    }

    public final void t() {
    }
}
