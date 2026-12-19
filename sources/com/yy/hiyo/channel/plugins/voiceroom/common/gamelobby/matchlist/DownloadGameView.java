package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class DownloadGameView extends YYFrameLayout {
    private float a;

    @Nullable
    private GameInfo b;

    @NotNull
    private final ProgressBar c;

    @Nullable
    private b d;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[GameDownloadInfo.DownloadState.values().length];
            r0[GameDownloadInfo.DownloadState.download_start.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[GameDownloadInfo.DownloadState.download_wait.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[GameDownloadInfo.DownloadState.downloading.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    @JvmOverloads
    public DownloadGameView(@Nullable Context r7, @Nullable AttributeSet r8) {
        this(r7, r8, 0, 4, null);
    }

    @JvmOverloads
    public DownloadGameView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = 10.0f;
        View.inflate(r1, R.layout.layout_game_lobby_downloading, this);
        View r4 = findViewById(R.id.progress_download);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.progress_download)");
        this.c = (ProgressBar) r4;
    }

    public /* synthetic */ DownloadGameView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void handleState(GameDownloadInfo r7) {
        GameDownloadInfo.DownloadState r0 = r7.getState();
        if (r0 != null) goto L5;
        int r1 = -1;
    L7:
        if (r1 == 1) goto L17;
        if (r1 != 2) goto L11;
        float r8 = -1.0f;
    L15:
        updateProgress(r8, 0, 0.0f);
        return;
    L11:
        if (r1 == 3) goto L13;
        r8 = 10.0f;
    L13:
        updateProgress(r7);
        return;
    L17:
        if (r7.getProgress() > 0) goto L13;
        updateProgress(0.0f, 0, r7.randomInitProgress);
        return;
    L5:
        r1 = a.a[r0.ordinal()];
        goto L7
    }

    private final void updateProgress(float r1, long r2, float r4) {
        if (r1 != 10.0f) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L9;
        this.a = 10.0f;
        return;
    L9:
        float r5 = GameDownloadInfo.downloadInterpolation(r1);
        if (r4 > 0.0f) goto L12;
    L14:
        r4 = r5;
    L15:
        this.c.setProgress((int) (100 * r4));
        this.a = r4;
        return;
    L12:
        if (r5 >= r4) goto L14;
    L5:
        r3 = false;
        goto L6
    }

    private final void updateProgress(GameDownloadInfo r4) {
        updateProgress(r4.getProgress() / (r4.getTotalBytes() * 1.0f), r4.getTotalBytes(), r4.randomInitProgress);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onState(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.checkNotNullExpressionValue(r4, "event.source<GameDownloadInfo>()");
        GameDownloadInfo r5 = (GameDownloadInfo) r4;
        handleState(r5);
        b r0 = this.d;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        GameDownloadInfo.DownloadState r6 = r5.getState();
        Intrinsics.checkNotNullExpressionValue(r6, "info.state");
        r0.onStateChange(r6);
        return;
    }

    @KvoMethodAnnotation(name = "progress", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onUpdateProgress(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source<GameDownloadInfo>()");
        updateProgress((GameDownloadInfo) r3);
    }

    public final void setDownloadStateListener(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.d = r2;
    }

    public final void setGameInfo(@Nullable GameInfo r2) {
        if (r2 != null) goto L4;
        GameInfo r3 = this.b;
        if (r3 == null) goto L15;
        com.yy.base.event.kvo.a.e(r3.downloadInfo, this);
        return;
    L15:
        return;
    L4:
        if (Intrinsics.c(r2, this.b) == true) goto L9;
        GameInfo r0 = this.b;
        if (r0 == null) goto L9;
        if (r0 == null) goto L9;
        com.yy.base.event.kvo.a.e(r0.downloadInfo, this);
    L9:
        this.b = r2;
        com.yy.base.event.kvo.a.c(r2.downloadInfo, this);
        GameDownloadInfo r4 = r2.downloadInfo;
        Intrinsics.checkNotNullExpressionValue(r4, "gameInfo.downloadInfo");
        handleState(r4);
    }
}
