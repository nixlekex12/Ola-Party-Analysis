package com.yy.hiyo.channel.base.alphaplayer;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.o;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.video.base.player.PlayState;
import com.yy.hiyo.video.base.player.g;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class CommonEffectsPlayer extends YYFrameLayout {

    @NotNull
    private ImageView.ScaleType a;

    @Nullable
    private c b;

    @Nullable
    private String c;

    @Nullable
    private AlphaVideoPlayer d;

    public static final class a extends g {
        final /* synthetic */ CommonEffectsPlayer a;

        a(CommonEffectsPlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void c(@NotNull com.yy.hiyo.video.base.player.b r2) {
            Intrinsics.checkNotNullParameter(r2, "player");
            c r3 = CommonEffectsPlayer.hc(this.a);
            if (r3 == null) goto L6;
            r3.onPlayComplete();
            return;
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void f(@NotNull com.yy.hiyo.video.base.player.b r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "player");
            m.l("CommonEffectsPlayer", "onPlayerError what: %d, extra: %d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5)});
            CommonEffectsPlayer.gc(this.a);
            c r6 = CommonEffectsPlayer.hc(this.a);
            if (r6 == null) goto L6;
            r6.e(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void h(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r2, "player");
            c r6 = CommonEffectsPlayer.hc(this.a);
            if (r6 == null) goto L6;
            r6.f(r3, r4, r5);
            return;
        }
    }

    @JvmOverloads
    public CommonEffectsPlayer(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.a = ImageView.ScaleType.CENTER_CROP;
    }

    public static final /* synthetic */ void gc(CommonEffectsPlayer r0) {
        r0.jc();
    }

    private final YYSvgaImageView getImageView() {
        YYSvgaImageView r0 = (YYSvgaImageView) findViewById(R.id.iv_common_effects_player);
        if (r0 != null) goto L6;
        jc();
        YYSvgaImageView r1 = new YYSvgaImageView(getContext());
        r1.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r1.setScaleType(this.a);
        addView(r1);
        return r1;
    L6:
        return r0;
    }

    private final String[] getVideoExtensions() {
        return new String[]{".mp4", ".mkv", ".webm", ".avi", ".3gp", ".mov", ".m4v", ".3gpp"};
    }

    public static final /* synthetic */ c hc(CommonEffectsPlayer r0) {
        return r0.b;
    }

    private final void jc() {
        m.l("CommonEffectsPlayer", "destroyVideo", new Object[0]);
        AlphaVideoPlayer r0 = this.d;
        if (r0 == null) goto L5;
        PlayState r1 = r0.getState();
    L7:
        if (r1 == PlayState.DESTROY) goto L9;
        AlphaVideoPlayer r2 = this.d;
        if (r2 == null) goto L15;
        r2.destroy();
    L15:
        this.d = null;
        removeAllViews();
        return;
    L9:
        if (getChildCount() <= 0) goto L17;
        removeAllViews();
        return;
    L17:
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final boolean lc(String r9) {
        String[] r0 = getVideoExtensions();
        int r1 = r0.length;
        int r3 = 0;
    L4:
        if (r3 >= r1) goto L18;
        String r5 = r0[r3];
        if (h.x(r9, r5, true) == false) goto L8;
    L11:
        boolean r6 = true;
    L12:
        if (r6 == true) goto L13;
        r3 = r3 + 1;
        goto L4
    L13:
        return true;
    L8:
        if (h.U(r9, r5, false, 2, null) == true) goto L11;
        r6 = false;
        goto L12
    L18:
        return false;
    }

    private final void mc(String r3, boolean r4) {
        AlphaVideoPlayer r0 = this.d;
        if (r0 == null) goto L8;
        if (r0.getState() == PlayState.DESTROY) goto L8;
        destroy();
    L8:
        if (getChildCount() <= 0) goto L10;
        removeAllViews();
    L10:
        AlphaVideoPlayer r1 = new AlphaVideoPlayer(this.c);
        this.d = r1;
        Intrinsics.e(r1);
        r1.O(true);
        r1.G(this, r3, r4, new a(this));
    }

    public static /* synthetic */ void xc(CommonEffectsPlayer r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        r0.wc(r1, r2);
    }

    public final void destroy() {
        jc();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L13;
        AlphaVideoPlayer r1 = this.d;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.getState() == PlayState.DESTROY) goto L15;
        r1.c();
        return;
    L15:
        return;
    L13:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AlphaVideoPlayer r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getState() == PlayState.DESTROY) goto L9;
        r0.b();
        return;
    }

    public final void pc(int r3) {
        com.yy.base.imageloader.g.s0(getImageView(), null).p(r3).m();
    }

    public final void qc(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
        m.l("CommonEffectsPlayer", "showImage", new Object[0]);
        if (getWidth() != 0) goto L5;
    L7:
        m.d("CommonEffectsPlayer", "showImage width/height = 0, " + getWidth() + ", " + getHeight(), new Object[0]);
        com.yy.base.imageloader.g.Q(getImageView(), r5);
        return;
    L5:
        if (getHeight() == 0) goto L7;
        YYSvgaImageView r0 = getImageView();
        HgImageLoader.t(r0).l(r5).y(getWidth(), getHeight()).m();
    }

    public final void setEffectUrl(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.URL);
        if (TextUtils.isEmpty(r6) == false) goto L7;
        m.d("CommonEffectsPlayer", "setEffectUrl return!", new Object[0]);
        return;
    L7:
        if (lc(r6) == false) goto L10;
        xc(this, r6, false, 2, null);
        return;
    L10:
        if (h.y(r6, ".svga", false, 2, null) == false) goto L13;
        uc(r6);
        return;
    L13:
        if (o.n(r6) == false) goto L15;
        qc(r6);
        return;
    L15:
        m.d("CommonEffectsPlayer", "setEffectUrl unknow type!", new Object[0]);
    }

    public final void setExtCacheDir(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "path");
        this.c = r2;
    }

    public final void setImageScaleType(@NotNull ImageView.ScaleType r2) {
        Intrinsics.checkNotNullParameter(r2, "type");
        this.a = r2;
    }

    public final void setOnVideoStateListener(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.b = r2;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 == 0) goto L6;
        jc();
        return;
    }

    public final void uc(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        m.l("CommonEffectsPlayer", "showSvga", new Object[0]);
        i.m(getImageView(), r4, true);
    }

    public final void wc(@NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        if (lc(r4) == true) goto L6;
        m.d("CommonEffectsPlayer", "url is not video", new Object[0]);
        return;
    L6:
        m.l("CommonEffectsPlayer", "showVideo", new Object[0]);
        mc(r4, r5);
    }
}
