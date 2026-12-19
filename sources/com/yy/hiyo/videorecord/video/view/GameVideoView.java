package com.yy.hiyo.videorecord.video.view;

import android.content.Context;
import android.graphics.Point;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.videorecord.h;
import com.yy.hiyo.videorecord.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GameVideoView extends YYFrameLayout implements com.yy.hiyo.video.base.player.e, com.yy.hiyo.video.base.player.d, com.yy.hiyo.video.base.player.c, i {

    @NotNull
    public static final a h = null;

    @NotNull
    private final com.yy.hiyo.videorecord.video.common.b a;

    @NotNull
    private final h b;

    @NotNull
    private final com.yy.hiyo.videorecord.base.a c;

    @NotNull
    private final Point d;
    private final long f;
    private boolean g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public GameVideoView(@NotNull Context r2, @NotNull h r3, @NotNull com.yy.hiyo.videorecord.base.a r4, boolean r5, @NotNull Point r6, long r7) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "listener");
        Intrinsics.checkNotNullParameter(r4, "myVideoSectionInfo");
        Intrinsics.checkNotNullParameter(r6, "point");
        super(r2);
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.f = r7;
        com.yy.hiyo.videorecord.video.common.impl.c r8 = com.yy.hiyo.videorecord.video.common.impl.c.x().M(com.yy.hiyo.videorecord.video.common.impl.d.a()).O(this).P(this).N(this).R(0);
        Intrinsics.checkNotNullExpressionValue(r8, "getInstance()\n          …ease(this).setPosition(0)");
        this.a = r8;
        r8.e(r5);
    }

    public static final /* synthetic */ h gc(GameVideoView r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.hiyo.videorecord.video.common.b hc(GameVideoView r0) {
        return r0.a;
    }

    public static final /* synthetic */ boolean jc(GameVideoView r0) {
        return r0.g;
    }

    public static final /* synthetic */ long lc(GameVideoView r2) {
        return r2.f;
    }

    private final void mc() {
        ViewGroup.LayoutParams r0 = getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r0;
        r1.gravity = 17;
        com.yy.hiyo.videorecord.base.a r2 = this.c;
        r1.width = r2.b;
        r1.height = r2.c;
        r1.setMarginStart(w0.d(this.d.x));
        r1.topMargin = w0.d(this.d.y);
    }

    @Override // com.yy.hiyo.videorecord.i
    public void B2() {
        com.yy.hiyo.videorecord.video.common.impl.c.x().pause();
    }

    @Override // com.yy.hiyo.videorecord.i
    public void C4() {
        com.yy.hiyo.videorecord.video.common.impl.c.x().resume();
    }

    @Override // com.yy.hiyo.video.base.player.d
    public void Ca(long r1) {
    }

    @Override // com.yy.hiyo.videorecord.i
    public void N5() {
        com.yy.hiyo.videorecord.video.common.impl.c.x().L(true);
        if (getParent() != null) goto L5;
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(this);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L18;
        throw e;
    L18:
        return;
    }

    @Override // com.yy.hiyo.video.base.player.e
    public void O6() {
        this.b.H7(Long.valueOf(this.f));
    }

    @Override // com.yy.hiyo.video.base.player.e
    public void S6() {
    }

    @Override // com.yy.hiyo.videorecord.i
    public void ac(@NotNull String r8, int r9, int r10, int r11) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.URL);
        mc();
        this.a.setDisplayMode(r9);
        this.a.h(r8, r11, r10, getContext(), new GameVideoView$play$1(this));
    }

    @Override // com.yy.hiyo.video.base.player.e
    public void e() {
        this.b.My(Long.valueOf(this.f));
    }

    @Override // com.yy.hiyo.videorecord.i
    public void e2() {
        this.g = true;
        N5();
    }

    @Override // com.yy.hiyo.video.base.player.e
    public void g6() {
        this.b.fr(Long.valueOf(this.f));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.video.base.player.e
    public void l5() {
        this.b.qa(Long.valueOf(this.f));
    }

    @Override // com.yy.hiyo.video.base.player.e
    public void m7() {
        this.b.Mu(Long.valueOf(this.f));
        N5();
    }

    @Override // com.yy.hiyo.video.base.player.d
    public void p8(long r1) {
    }

    @Override // com.yy.hiyo.video.base.player.e
    public void rb() {
        this.b.Hr(Long.valueOf(this.f));
    }

    @Override // com.yy.hiyo.video.base.player.c
    public void release() {
    }

    @Override // com.yy.hiyo.video.base.player.e
    public void resume() {
        this.b.Ro(Long.valueOf(this.f));
    }
}
