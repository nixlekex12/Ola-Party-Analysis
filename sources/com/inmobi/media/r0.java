package com.inmobi.media;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"NewApi"})
public final class r0 implements u4 {

    @NotNull
    public final AnimatedImageDrawable a;

    @Nullable
    public u4.a b;

    public static final class a extends Animatable2.AnimationCallback {
        public final /* synthetic */ r0 a;

        public a(r0 r1) {
            this.a = r1;
        }

        public void onAnimationEnd(@NotNull Drawable r2) {
            Intrinsics.checkNotNullParameter(r2, "drawable");
            super.onAnimationEnd(r2);
            com.bytedance.sdk.component.adexpress.dynamic.dynamicview.a.a(this.a.a);
        }

        public void onAnimationStart(@NotNull Drawable r2) {
            Intrinsics.checkNotNullParameter(r2, "drawable");
            super.onAnimationStart(r2);
        }
    }

    public r0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "filePath");
        this.a = (AnimatedImageDrawable) com.bytedance.sdk.component.adexpress.Jd.b.a(com.bytedance.sdk.openadsdk.core.widget.b.a(new File(r2)));
    }

    @Override // com.inmobi.media.u4
    public int a() {
        return tj.a(this.a);
    }

    @Override // com.inmobi.media.u4
    public void a(@Nullable Canvas r1, float r2, float r3) {
        Intrinsics.e(r1);
        r1.translate(r2, r3);
        uj.a(this.a, r1);
    }

    @Override // com.inmobi.media.u4
    public void a(@Nullable u4.a r1) {
        this.b = r1;
    }

    @Override // com.inmobi.media.u4
    public void a(boolean r1) {
    }

    @Override // com.inmobi.media.u4
    public void b() {
    }

    @Override // com.inmobi.media.u4
    public boolean c() {
        return sj.a(this.a);
    }

    @Override // com.inmobi.media.u4
    public int d() {
        return rj.a(this.a);
    }

    @Override // com.inmobi.media.u4
    public void start() {
        qj.a(this.a, new a(this));
        com.bytedance.sdk.component.adexpress.dynamic.dynamicview.a.a(this.a);
    }
}
