package com.yy.hiyo.gamelist.home.videogame.widge;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.gamelist.databinding.d0;
import com.yy.hiyo.gamelist.home.adapter.item.videogame.VideoGameItemData;
import com.yy.hiyo.video.base.player.PlayState;
import com.yy.weight.LoadingView;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.rec.srv.home.VideoEntConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class VideoPlayerWithProgressLayout extends YYConstraintLayout {

    @NotNull
    private static final a i = null;

    @Nullable
    private VideoGameItemData d;

    @NotNull
    private final d0 f;

    @NotNull
    private final j g;

    @NotNull
    private final c h;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PlayState.values().length];
            r0[PlayState.PLAYING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[PlayState.NONE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    static {
        i = new a(null);
    }

    public VideoPlayerWithProgressLayout(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        d0 r7 = d0.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Vid…ssLayoutBinding::inflate)");
        this.f = r7;
        this.g = k.b(new VideoPlayerWithProgressLayout$mVideoPlayer$2(this));
        setOnClickListener(new com.yy.hiyo.gamelist.home.videogame.widge.a(this));
        r7.b.setOnClickListener(new com.yy.hiyo.gamelist.home.videogame.widge.b(this));
        this.h = new c(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = d0.b(r8, this);
        goto L7
    }

    public VideoPlayerWithProgressLayout(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        d0 r7 = d0.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Vid…ssLayoutBinding::inflate)");
        this.f = r7;
        this.g = k.b(new VideoPlayerWithProgressLayout$mVideoPlayer$2(this));
        setOnClickListener(new com.yy.hiyo.gamelist.home.videogame.widge.a(this));
        r7.b.setOnClickListener(new com.yy.hiyo.gamelist.home.videogame.widge.b(this));
        this.h = new c(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = d0.b(r8, this);
        goto L7
    }

    private final void B3() {
        YYImageView r0 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mIvBtnPlay");
        com.yy.weight.extensions.k.E(r0);
        LoadingView r1 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mLoadingView");
        com.yy.weight.extensions.k.Y(r1);
    }

    private final void C3() {
        LoadingView r0 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mLoadingView");
        com.yy.weight.extensions.k.E(r0);
        YYImageView r1 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mIvBtnPlay");
        com.yy.weight.extensions.k.Y(r1);
    }

    private final void D3() {
        LoadingView r0 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mLoadingView");
        com.yy.weight.extensions.k.E(r0);
        YYImageView r1 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mIvBtnPlay");
        com.yy.weight.extensions.k.E(r1);
        RecycleImageView r2 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mIvVideoCover");
        com.yy.weight.extensions.k.E(r2);
    }

    private final com.yy.hiyo.video.base.player.b getMVideoPlayer() {
        return (com.yy.hiyo.video.base.player.b) this.g.getValue();
    }

    public static /* synthetic */ void r3(VideoPlayerWithProgressLayout r0, View r1) {
        t3(r0, r1);
    }

    public static /* synthetic */ void s3(VideoPlayerWithProgressLayout r0, View r1) {
        u3(r0, r1);
    }

    private static final void t3(VideoPlayerWithProgressLayout r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.video.base.player.b r3 = r1.getMVideoPlayer();
        if (r3 == null) goto L5;
        PlayState r4 = r3.getState();
    L7:
        if (r4 != PlayState.PLAYING) goto L12;
        com.yy.hiyo.video.base.player.b r5 = r1.getMVideoPlayer();
        if (r5 == null) goto L13;
        r5.b();
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r4 = null;
        goto L7
    }

    private static final void u3(VideoPlayerWithProgressLayout r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "second_pg_video_play_click"));
        StringBuilder r5 = new StringBuilder();
        r5.append("video state: ");
        com.yy.hiyo.video.base.player.b r0 = r3.getMVideoPlayer();
        PlayState r1 = null;
        if (r0 == null) goto L5;
        PlayState r2 = r0.getState();
    L6:
        r5.append(r2);
        m.b("VideoPlayerWithProgressLayout", r5.toString(), new Object[0]);
        com.yy.hiyo.video.base.player.b r6 = r3.getMVideoPlayer();
        if (r6 == null) goto L9;
        r1 = r6.getState();
    L9:
        if (r1 != null) goto L11;
        int r7 = -1;
    L13:
        if (r7 != 1) goto L15;
        return;
    L15:
        if (r7 == 2) goto L19;
        com.yy.hiyo.video.base.player.b r8 = r3.getMVideoPlayer();
        if (r8 == null) goto L22;
        r8.c();
        return;
    L22:
        return;
    L19:
        r3.J3();
        return;
    L11:
        r7 = b.a[r1.ordinal()];
        goto L13
    L5:
        r2 = null;
        goto L6
    }

    public static final /* synthetic */ d0 v3(VideoPlayerWithProgressLayout r0) {
        return r0.f;
    }

    public static final /* synthetic */ void w3(VideoPlayerWithProgressLayout r0) {
        r0.B3();
    }

    public static final /* synthetic */ void y3(VideoPlayerWithProgressLayout r0) {
        r0.C3();
    }

    public static final /* synthetic */ void z3(VideoPlayerWithProgressLayout r0) {
        r0.D3();
    }

    public final void H3() {
        com.yy.hiyo.video.base.player.b r0 = getMVideoPlayer();
        if (r0 == null) goto L5;
        PlayState r1 = r0.getState();
    L7:
        if (r1 != PlayState.PLAYING) goto L12;
        com.yy.hiyo.video.base.player.b r2 = getMVideoPlayer();
        if (r2 == null) goto L13;
        r2.b();
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L7
    }

    public final void J3() {
        com.yy.hiyo.video.base.player.b r0 = getMVideoPlayer();
        if (r0 == null) goto L6;
        YYFrameLayout r1 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mVideoContainer");
        com.yy.hiyo.video.base.player.b.a.a(r0, r1, null, this.h, 2, null);
        return;
    }

    @Nullable
    public final VideoGameItemData getMData() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.hiyo.video.base.player.b r0 = getMVideoPlayer();
        if (r0 == null) goto L5;
        PlayState r1 = r0.getState();
    L7:
        if (r1 != PlayState.PLAYING) goto L11;
        com.yy.hiyo.video.base.player.b r2 = getMVideoPlayer();
        if (r2 == null) goto L11;
        r2.a();
    L11:
        com.yy.hiyo.video.base.player.b r3 = getMVideoPlayer();
        if (r3 == null) goto L15;
        r3.destroy();
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L7
    }

    public final void setData(@NotNull VideoGameItemData r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        this.d = r6;
        VideoEntConf r0 = r6.getVideoEntConf();
        if (r0 == null) goto L5;
        Long r1 = r0.duration;
    L7:
        if (r1 != null) goto L9;
        long r3 = 0;
    L11:
        if (r3 <= 0) goto L13;
        YYProgressBar r2 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mPb");
        com.yy.weight.extensions.k.Y(r2);
    L13:
        g.R(this.f.c, r6.getVideoCover(), R.drawable.home_video_game_download_video_default_cover);
        return;
    L9:
        r3 = r1.longValue();
        goto L11
    L5:
        r1 = null;
        goto L7
    }

    public final void setMData(@Nullable VideoGameItemData r1) {
        this.d = r1;
    }
}
