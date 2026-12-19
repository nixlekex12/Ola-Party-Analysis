package com.yy.hiyo.gamelist.home.adapter.item.gameevaluate;

import androidx.constraintlayout.widget.Group;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class GameEvaluateItemHolder$mDownloadViewListener$2 extends Lambda implements Function0<GameDownloadingView.IDownloadViewListener> {
    final /* synthetic */ GameEvaluateItemHolder this$0;

    GameEvaluateItemHolder$mDownloadViewListener$2(GameEvaluateItemHolder r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(GameEvaluateItemHolder r0, boolean r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(GameEvaluateItemHolder r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Group r3 = GameEvaluateItemHolder.X(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "mGroup");
        if ((!r2) == false) goto L8;
        if (r3.getVisibility() == 0) goto L11;
        r3.setVisibility(0);
        return;
    L11:
        return;
    L8:
        if (r3.getVisibility() == 8) goto L13;
        r3.setVisibility(8);
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final GameDownloadingView.IDownloadViewListener invoke() {
        final GameEvaluateItemHolder r0 = this.this$0;
        return new a(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ GameDownloadingView.IDownloadViewListener invoke() {
        return invoke();
    }
}
