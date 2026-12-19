package com.yy.hiyo.camera.camera;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class b0 extends AbsCameraPage {

    @NotNull
    public static final a h = null;

    @NotNull
    private final com.yy.hiyo.camera.databinding.r a;
    private e b;
    private int c;
    private int d;

    @NotNull
    private final View.OnClickListener f;

    @NotNull
    private final View.OnClickListener g;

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

    public b0(@NotNull Context r6, @NotNull e r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "presente");
        super(r6);
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        LayoutInflater r3 = LayoutInflater.from(r2);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.camera.databinding.r r0 = com.yy.hiyo.camera.databinding.r.c(r3, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Lay…ideoCropBinding::inflate)");
        this.a = r0;
        this.f = new z(this);
        this.g = new a0(this);
        this.b = r7;
        createView(r6);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r4 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");
        r0 = com.yy.hiyo.camera.databinding.r.c(r4, this, true);
        goto L7
    }

    private final void createView(Context r4) {
        this.a.c.setOnClickListener(this.g);
        this.a.b.setOnClickListener(this.f);
        YYTextView r0 = this.a.b;     // Catch: Exception -> L5
        String r1 = r0.getText().toString().toUpperCase();     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).toUpperCase()");     // Catch: Exception -> L5
        r0.setText(r1);     // Catch: Exception -> L5
        YYTextView r2 = this.a.c;     // Catch: Exception -> L5
        String r3 = r2.getText().toString().toUpperCase();     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).toUpperCase()");     // Catch: Exception -> L5
        r2.setText(r3);     // Catch: Exception -> L5
    L7:
        VideoCropView r5 = this.a.d;
        e r6 = this.b;
        e r7 = null;
        if (r6 != null) goto L10;
        Intrinsics.x("mCameraPresenter");
        r6 = null;
    L10:
        r5.setOnMediaSaveCompleteListener(r6);
        VideoCropView r8 = this.a.d;
        e r9 = this.b;
        if (r9 != null) goto L13;
        Intrinsics.x("mCameraPresenter");
        r9 = null;
    L13:
        r8.setCropRatio(r9.l());
        this.c = 500;
        float r10 = 500 * 1.0f;
        e r11 = this.b;
        if (r11 != null) goto L16;
        Intrinsics.x("mCameraPresenter");
    L17:
        this.d = (int) (r10 / r7.l());
        return;
    L16:
        r7 = r11;
    L5:
        e = move-exception;
        com.yy.base.logger.m.l("VideoCropPage", "toUpperCase error ex: %s", new Object[]{e});
        goto L7
    }

    public static /* synthetic */ void gc(b0 r0, View r1) {
        jc(r0, r1);
    }

    public static /* synthetic */ void hc(b0 r0, View r1) {
        lc(r0, r1);
    }

    private static final void jc(b0 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.b != null) goto L5;
        Intrinsics.x("mCameraPresenter");
    L5:
        e r3 = r1.b;
        if (r3 != null) goto L8;
        Intrinsics.x("mCameraPresenter");
        r3 = null;
    L8:
        r3.p();
    }

    private static final void lc(b0 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.b != null) goto L5;
        Intrinsics.x("mCameraPresenter");
    L5:
        e r3 = r1.b;
        if (r3 != null) goto L8;
        Intrinsics.x("mCameraPresenter");
        r3 = null;
    L8:
        r3.q();
    }

    @Override // com.yy.hiyo.camera.camera.r
    public void b7(@Nullable Bitmap r1) {
    }

    @Override // com.yy.hiyo.camera.camera.r
    public void b8() {
        this.a.d.wc(this.c, this.d);
    }

    @Override // com.yy.hiyo.camera.camera.AbsCameraPage, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.camera.camera.r
    public void ob(@Nullable String r2) {
        this.a.d.setVideoPath(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        VideoCropView r0 = this.a.d;
        if (r0 == null) goto L6;
        r0.setOnMediaSaveCompleteListener(null);
        return;
    }
}
