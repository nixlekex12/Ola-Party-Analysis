package com.yy.hiyo.camera.camera;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.a1;
import com.yy.base.utils.w1;
import com.yy.hiyo.video.base.player.PlayState;
import com.yy.hiyo.video.base.player.VideoPlayerParam;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class VideoCropView extends YYFrameLayout {

    @NotNull
    public static final a m = null;
    private BeCroppedView a;
    private CropView b;
    private float c;
    private boolean d;

    @NotNull
    private String f;
    private int g;
    private int h;
    private int i;
    private int j;

    @Nullable
    private com.yy.hiyo.video.base.player.b k;

    @Nullable
    private t l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.videoprocess.a {
        final /* synthetic */ VideoCropView a;
        final /* synthetic */ File b;

        b(VideoCropView r1, File r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void c(VideoCropView r0, File r1) {
            e(r0, r1);
        }

        public static /* synthetic */ void d(VideoCropView r0, String r1) {
            f(r0, r1);
        }

        private static final void e(VideoCropView r1, File r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            t r3 = VideoCropView.lc(r1);
            if (r3 == null) goto L6;
            r3.a(r2);
            return;
        }

        private static final void f(VideoCropView r1, String r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$path");
            t r3 = VideoCropView.lc(r1);
            if (r3 == null) goto L6;
            r3.b(new File(r2));
            return;
        }

        @Override // com.yy.hiyo.videoprocess.a
        public void a(@NotNull final String r3) {
            Intrinsics.checkNotNullParameter(r3, "path");
            final VideoCropView r0 = this.a;
            com.yy.base.taskexecutor.u.W(new f0(r0, r3));
        }

        @Override // com.yy.hiyo.videoprocess.a
        public void b() {
            final VideoCropView r0 = this.a;
            final File r1 = this.b;
            com.yy.base.taskexecutor.u.W(new g0(r0, r1));
        }
    }

    static {
        m = new a(null);
    }

    public VideoCropView(@Nullable Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public VideoCropView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.c = 1.0f;
        this.f = "";
        pc(r2);
    }

    public static /* synthetic */ void gc(VideoCropView r0) {
        setVideoPath$lambda$2(r0);
    }

    public static /* synthetic */ boolean hc(VideoCropView r0, View r1, MotionEvent r2) {
        return qc(r0, r1, r2);
    }

    public static /* synthetic */ void jc(VideoCropView r0) {
        setVideoPath$lambda$2$lambda$1(r0);
    }

    public static final /* synthetic */ t lc(VideoCropView r0) {
        return r0.l;
    }

    private final void mc() {
        if ((this.g / this.h) < (a1.f().m() / a1.f().e())) goto L5;
        int r0 = a1.f().m();
        this.i = r0;
        this.j = (this.h * r0) / this.g;
        return;
    L5:
        int r1 = a1.f().e();
        this.j = r1;
        this.i = (this.g * r1) / this.h;
    }

    private final void pc(AttributeSet r8) {
        this.a = new BeCroppedView(getContext());
        CropView r0 = new CropView(getContext());
        this.b = r0;
        BeCroppedView r1 = this.a;
        BeCroppedView r3 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mVideoContainer");
        r1 = null;
    L5:
        r0.setSetCroppedRectListener(r1);
        TypedArray r9 = getContext().obtainStyledAttributes(r8, new int[]{R.attr.cropRatio});
        Intrinsics.checkNotNullExpressionValue(r9, "context.obtainStyledAttr….styleable.VideoCropView)");
        float r4 = r9.getFloat(0, -1.0f);
        if (r4 != (-1.0f)) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L16;
        String r5 = r9.getString(0);
        if (r5 == null) goto L17;
        String[] r6 = (String[]) new Regex(":").split(r5, 0).toArray(new String[0]);
        this.c = Float.parseFloat(r6[0]) / Float.parseFloat(r6[1]);     // Catch: Exception -> L15
    L17:
        r9.recycle();
        ViewGroup.LayoutParams r10 = new ViewGroup.LayoutParams(-1, -1);
        BeCroppedView r7 = this.a;
        if (r7 != null) goto L20;
        Intrinsics.x("mVideoContainer");
        r7 = null;
    L20:
        addView(r7, r10);
        CropView r11 = this.b;
        if (r11 != null) goto L23;
        Intrinsics.x("mCropView");
        r11 = null;
    L23:
        addView(r11, r10);
        BeCroppedView r12 = this.a;
        if (r12 != null) goto L26;
        Intrinsics.x("mVideoContainer");
    L27:
        r3.setOnTouchListener(new c0(this));
        return;
    L26:
        r3 = r12;
        goto L27
    L16:
        this.c = r4;
        goto L17
    L8:
        r2 = false;
        goto L9
    }

    private static final boolean qc(VideoCropView r1, View r2, MotionEvent r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        int r4 = r3.getAction();
        PlayState r5 = null;
        if (r4 != 1) goto L12;
        com.yy.hiyo.video.base.player.b r6 = r1.k;
        if (r6 == null) goto L8;
        r5 = r6.getState();
    L8:
        if (r5 != PlayState.PAUSE) goto L22;
        com.yy.hiyo.video.base.player.b r7 = r1.k;
        if (r7 == null) goto L23;
        r7.c();
        return false;
    L23:
        return false;
    L22:
        return false;
    L12:
        com.yy.hiyo.video.base.player.b r8 = r1.k;
        if (r8 == null) goto L16;
        r5 = r8.getState();
    L16:
        if (r5 != PlayState.PLAYING) goto L25;
        com.yy.hiyo.video.base.player.b r9 = r1.k;
        if (r9 == null) goto L26;
        r9.b();
        return false;
    L26:
        return false;
    L25:
        return false;
    }

    private static final void setVideoPath$lambda$2(final VideoCropView r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.g = ((com.yy.hiyo.videorecord.u) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.u.class)).mu(r3.f);
        r3.h = ((com.yy.hiyo.videorecord.u) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.u.class)).M3(r3.f);
        com.yy.base.taskexecutor.u.W(new e0(r3));
    }

    private static final void setVideoPath$lambda$2$lambda$1(VideoCropView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.uc();
        if (r2.g != 0) goto L5;
        return;
    L5:
        if (r2.h == 0) goto L12;
        r2.mc();
        BeCroppedView r0 = r2.a;
        if (r0 != null) goto L9;
        Intrinsics.x("mVideoContainer");
        r0 = null;
    L9:
        r0.lc(r2.i, r2.j);
        return;
    }

    private final void uc() {
        VideoPlayerParam r0 = new VideoPlayerParam(this.f, VideoPlayerParam.c.a.a());
        com.yy.hiyo.video.base.player.b r2 = ((com.yy.hiyo.video.base.a) ServiceManagerProxy.getService(com.yy.hiyo.video.base.a.class)).Nr(r0);
        this.k = r2;
        Intrinsics.e(r2);
        BeCroppedView r1 = this.a;
        if (r1 != null) goto L5;
        Intrinsics.x("mVideoContainer");
        r1 = null;
    L5:
        BeCroppedView r3 = r1;
        com.yy.hiyo.video.base.player.f r4 = new com.yy.hiyo.video.base.player.f();
        r4.i(com.yy.hiyo.video.base.player.f.b.a.b());
        r4.n(false);
        Unit r5 = Unit.a;
        com.yy.hiyo.video.base.player.b.a.a(r2, r3, r4, null, 4, null);
    }

    public final float getCropRatio() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.hiyo.video.base.player.b r0 = this.k;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    public final void setCropRatio(float r2) {
        this.c = r2;
        CropView r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("mCropView");
        r0 = null;
    L5:
        r0.setCropRatio(r2);
    }

    public final void setOnMediaSaveCompleteListener(@Nullable t r1) {
        this.l = r1;
    }

    public final void setVideoPath(@Nullable String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        Intrinsics.e(r2);
        this.f = r2;
        com.yy.base.taskexecutor.u.q(new d0(this));
        return;
    }

    public final void wc(int r13, int r14) {
        if (this.d == false) goto L5;
        return;
    L5:
        this.d = true;
        BeCroppedView r0 = this.a;
        CropView r1 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("mVideoContainer");
        r0 = null;
    L8:
        RectF r2 = r0.getVideoRealRect();
        CropView r3 = this.b;
        if (r3 != null) goto L11;
        Intrinsics.x("mCropView");
    L12:
        RectF r4 = r1.getCropRect();
        float r5 = r2.width() / this.g;
        float r6 = (r4.left - r2.left) / r5;
        float r7 = (r4.top - r2.top) / r5;
        float r8 = r4.width() / r5;
        float r9 = r4.height() / r5;
        if (r6 >= 0.0f) goto L16;
        r6 = 0.0f;
    L16:
        if (r7 >= 0.0f) goto L18;
        r7 = 0.0f;
    L18:
        float r10 = r6 + r8;
        int r11 = this.g;
        if (r10 <= r11) goto L21;
        r8 = r11 - r6;
    L21:
        float r12 = r7 + r9;
        int r15 = this.h;
        if (r12 <= r15) goto L24;
        r9 = r15 - r7;
    L24:
        RectF r16 = new RectF(r6, r7, r8 + r6, r9 + r7);
        if (TextUtils.isEmpty(w1.L(this.f)) == false) goto L27;
        String r17 = ".mp4";
    L28:
        File r18 = w1.b0(getContext(), com.yy.appbase.account.b.n() + '_' + System.currentTimeMillis() + r17);
        ((com.yy.hiyo.videoprocess.b) ServiceManagerProxy.c().U(com.yy.hiyo.videoprocess.b.class)).yA(this.f, r16, r13, r14, r18.getAbsolutePath(), new b(this, r18));
        return;
    L27:
        r17 = w1.L(this.f);
        goto L28
    L11:
        r1 = r3;
        goto L12
    }
}
