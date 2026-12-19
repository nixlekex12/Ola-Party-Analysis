package com.yy.hiyo.gamelist.home.adapter.item.minirank.widget;

import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.gamelist.home.ui.widget.NewGameDownloadingLayout;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements Function1<GameDownloadInfo.DownloadState, Unit> {
    final /* synthetic */ MiniRankGameItemLayout a;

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

    b(MiniRankGameItemLayout r1) {
        this.a = r1;
    }

    public void a(@Nullable GameDownloadInfo.DownloadState r4) {
        if (r4 != null) goto L4;
        int r5 = -1;
    L6:
        if (r5 != 1) goto L8;
    L14:
        NewGameDownloadingLayout r6 = MiniRankGameItemLayout.U(this.a).c;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.mLayoutGameDownloading");
        k.Y(r6);
        YYTextView r7 = MiniRankGameItemLayout.U(this.a).f;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.mTvBtnPlay");
        k.E(r7);
        return;
    L8:
        if (r5 == 2) goto L14;
        if (r5 == 3) goto L14;
        if (r5 == 4) goto L14;
        NewGameDownloadingLayout r8 = MiniRankGameItemLayout.U(this.a).c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.mLayoutGameDownloading");
        k.E(r8);
        YYTextView r9 = MiniRankGameItemLayout.U(this.a).f;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.mTvBtnPlay");
        k.Y(r9);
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
