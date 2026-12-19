package com.yy.hiyo.channel.plugins.party3d.threedguide;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.hiyo.channel.plugins.party3d.databinding.w;
import com.yy.hiyo.video.base.player.PlayState;
import com.yy.hiyo.video.base.player.VideoPlayerParam;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class e extends YYRelativeLayout {

    @NotNull
    public static final a f = null;
    private final int a;
    private boolean b;

    @NotNull
    private final w c;

    @Nullable
    private com.yy.hiyo.video.base.player.b d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public e(int r8, @NotNull Context r9, int r10, int r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r12, "videoUrl");
        super(r9);
        this.a = r8;
        Context r13 = getContext();
        Intrinsics.checkNotNullExpressionValue(r13, "context");
        LayoutInflater r1 = LayoutInflater.from(r13);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        w r14 = w.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r14, "bindingInflate(this, Vie…uideItemBinding::inflate)");
        this.c = r14;
        r14.g.setOutlineProvider(new g());
        r14.g.setClipToOutline(true);
        r14.f.setText(r10);
        r14.b.setImageResource(r11);
        r14.c.setImageResource(r11);
        com.yy.hiyo.video.base.player.b r2 = ((com.yy.hiyo.video.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.video.base.a.class)).Nr(new VideoPlayerParam(r12, VideoPlayerParam.c.a.a()));     // Catch: Exception -> L15
        this.d = r2;     // Catch: Exception -> L15
        if (this.a != 0) goto L22;
        this.b = true;     // Catch: Exception -> L15
        if (r2 == null) goto L13;
        FrameLayout r3 = r14.g;     // Catch: Exception -> L15
        Intrinsics.checkNotNullExpressionValue(r3, "mBinding.vergiVideoContainer");     // Catch: Exception -> L15
        com.yy.hiyo.video.base.player.f r4 = new com.yy.hiyo.video.base.player.f();     // Catch: Exception -> L15
        r4.l(true);     // Catch: Exception -> L15
        Unit r15 = Unit.a;     // Catch: Exception -> L15
        com.yy.hiyo.video.base.player.b.a.a(r2, r3, r4, null, 4, null);     // Catch: Exception -> L15
    L13:
        r14.c.setVisibility(4);     // Catch: Exception -> L15
        return;
    L22:
        return;
    L15:
        e = move-exception;
        m.d("EnterRoomGuideItem", "init error: " + Log.getStackTraceString(e), new Object[0]);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r13, e);
        LayoutInflater r16 = LayoutInflater.from(r13);
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");
        r14 = w.c(r16, this, true);
        goto L7
    }

    public final void S() {
        this.c.c.setVisibility(0);
    }

    public final void T() {
        this.c.c.setVisibility(4);
    }

    public final void destroy() {
        com.yy.hiyo.video.base.player.b r0 = this.d;
        if (r0 == null) goto L8;
        m.l("EnterRoomGuideItem", "destroy " + r0.getState(), new Object[0]);
        if (r0.getState() != PlayState.PLAYING) goto L7;
        r0.a();
    L7:
        r0.destroy();
    L8:
        this.d = null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == true) goto L8;
        this.b = true;
        com.yy.hiyo.video.base.player.b r1 = this.d;
        if (r1 == null) goto L9;
        FrameLayout r2 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r2, "mBinding.vergiVideoContainer");
        com.yy.hiyo.video.base.player.f r3 = new com.yy.hiyo.video.base.player.f();
        r3.l(true);
        Unit r0 = Unit.a;
        com.yy.hiyo.video.base.player.b.a.a(r1, r2, r3, null, 4, null);
        return;
    L9:
        return;
    }
}
