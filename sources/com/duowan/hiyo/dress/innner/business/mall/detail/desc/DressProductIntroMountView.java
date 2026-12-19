package com.duowan.hiyo.dress.innner.business.mall.detail.desc;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.channel.base.alphaplayer.AlphaVideoPlayer;
import com.yy.hiyo.video.base.player.g;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressProductIntroMountView extends YYFrameLayout {

    @Nullable
    private AlphaVideoPlayer a;

    public static final class a extends g {
        final /* synthetic */ DressProductIntroMountView a;

        a(DressProductIntroMountView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void f(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "player");
            m.l("DressProductIntroMountView", "onPlayerError what: %d, extra: %d", new Object[]{Integer.valueOf(r3), Integer.valueOf(r4)});
            DressProductIntroMountView.gc(this.a);
        }
    }

    @JvmOverloads
    public DressProductIntroMountView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
    }

    public /* synthetic */ DressProductIntroMountView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ void gc(DressProductIntroMountView r0) {
        r0.hc();
    }

    private final YYSvgaImageView getImageView() {
        YYSvgaImageView r0 = (YYSvgaImageView) findViewById(R.id.iv_dress_product_intro_mount);
        if (r0 != null) goto L6;
        hc();
        removeAllViews();
        YYSvgaImageView r1 = new YYSvgaImageView(getContext());
        r1.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        addView(r1);
        return r1;
    L6:
        return r0;
    }

    private final String[] getVideoExtensions() {
        return new String[]{".mp4", ".mkv", ".webm", ".avi", ".3gp", ".mov", ".m4v", ".3gpp"};
    }

    private final void hc() {
        AlphaVideoPlayer r0 = this.a;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        this.a = null;
    }

    private final boolean jc(String r9) {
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

    public final void destroy() {
        hc();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void lc(@NotNull String r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        com.yy.base.imageloader.g.C(getImageView(), r2, r3, r4);
    }

    public final void mc(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        i.m(getImageView(), r3, true);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        AlphaVideoPlayer r0 = this.a;
        if (r0 == null) goto L6;
        r0.c();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AlphaVideoPlayer r0 = this.a;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    public final void pc(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        if (jc(r4) == false) goto L9;
        AlphaVideoPlayer r0 = this.a;
        if (r0 == null) goto L7;
        r0.destroy();
    L7:
        removeAllViews();
        AlphaVideoPlayer r1 = new AlphaVideoPlayer(null, 1, null);
        this.a = r1;
        Intrinsics.e(r1);
        r1.O(true);
        r1.G(this, r4, true, new a(this));
        return;
    }
}
