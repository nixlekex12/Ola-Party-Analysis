package com.yy.game.group;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.DecodeFormat;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    @NotNull
    public static final i a = null;

    public static final class a implements com.yy.base.imageloader.g.d {
        final /* synthetic */ View a;

        a(View r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r3) {
            if (r3 == null) goto L8;
            View r0 = this.a;
            if (r0 == null) goto L9;
            r0.setBackground(new BitmapDrawable(r3));
            return;
        L9:
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public static final class b implements com.yy.base.imageloader.g.d {
        final /* synthetic */ View a;

        b(View r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r3) {
            if (r3 == null) goto L8;
            View r0 = this.a;
            if (r0 == null) goto L9;
            r0.setBackground(new BitmapDrawable(r3));
            return;
        L9:
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public static final class c implements com.hiyo.hgimage.api.g {
        final /* synthetic */ View a;

        c(View r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(View r0, Drawable r1) {
            c(r0, r1);
        }

        private static final void c(View r0, Drawable r1) {
            r0.setBackground(r1);
        }

        public void b(@Nullable final Drawable r1, boolean r2, @Nullable DataSource r3) {
            final View r4 = this.a;
            if (r4 == null) goto L6;
            r4.post(new j(r4, r1));
            return;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Object r1, boolean r2, DataSource r3) {
            b((Drawable) r1, r2, r3);
        }
    }

    static {
        a = new i();
    }

    private i() {
    }

    public final void a(@Nullable Context r2, @Nullable String r3, @Nullable View r4) {
        com.yy.base.imageloader.g.t0(r2, r3, new b(r4)).u(DecodeFormat.PREFER_ARGB_8888).m();
    }

    public final void b(@Nullable Context r2, @Nullable String r3, @Nullable View r4, float r5, float r6) {
        com.yy.base.imageloader.g.t0(r2, r3, new a(r4)).y(w0.d(r5), w0.d(r6)).u(DecodeFormat.PREFER_ARGB_8888).m();
    }

    public final void c(@Nullable Context r2, @Nullable String r3, @Nullable View r4) {
        com.yy.base.imageloader.g.a0(r2, r3, new c(r4));
    }
}
