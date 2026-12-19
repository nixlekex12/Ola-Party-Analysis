package com.yy.hiyo.app.push;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bumptech.glide.load.resource.bitmap.w;

/* JADX INFO: loaded from: classes5.dex */
public class d implements com.yy.pushglide.a {
    public d() {
    }

    @Override // com.yy.pushglide.a
    public void a(Context r1, byte[] r2, int r3, int r4, int r5, com.yy.pushglide.b r6) {
        com.bumptech.glide.h<Bitmap> r7 = com.bumptech.glide.c.x(r1).f().K0(r2);
        if (r3 <= 0) goto L5;
        com.bumptech.glide.h r8 = (com.bumptech.glide.h) r7.l0(new w(r3)).Z(r4, r5);
        c r9 = new c(r6);
    L6:
        r8.A0(r9);
        return;
    L5:
        r8 = r7.Z(r4, r5);
        r9 = new c(r6);
        goto L6
    }

    @Override // com.yy.pushglide.a
    public void b(Context r3, String r4, int r5, int r6, int r7, com.yy.pushglide.b r8) {
        com.bumptech.glide.h<Bitmap> r9 = com.bumptech.glide.c.x(r3).f().J0(r4);
        if (r5 <= 0) goto L5;
        com.bumptech.glide.h r10 = (com.bumptech.glide.h) r9.p0(new com.bumptech.glide.load.i[]{new com.bumptech.glide.load.resource.bitmap.h(), new w(r5)}).Z(r6, r7);
        c r11 = new c(r8);
    L6:
        r10.A0(r11);
        return;
    L5:
        r10 = r9.l0(new com.bumptech.glide.load.resource.bitmap.h()).Z(r6, r7);
        r11 = new c(r8);
        goto L6
    }

    @Override // com.yy.pushglide.a
    public void c(Context r3, String r4, int r5, int r6, int r7, ImageView r8) {
        com.bumptech.glide.h<Bitmap> r9 = com.bumptech.glide.c.x(r3).f().J0(r4);
        if (r5 <= 0) goto L5;
        com.bumptech.glide.h r10 = r9.p0(new com.bumptech.glide.load.i[]{new com.bumptech.glide.load.resource.bitmap.h(), new w(r5)});
    L6:
        r10.Z(r6, r7).D0(r8);
        return;
    L5:
        r10 = r9.l0(new com.bumptech.glide.load.resource.bitmap.h());
        goto L6
    }

    @Override // com.yy.pushglide.a
    public void d(Context r1, byte[] r2, int r3, int r4, int r5, ImageView r6) {
        com.bumptech.glide.h<Bitmap> r7 = com.bumptech.glide.c.x(r1).f().K0(r2);
        if (r3 <= 0) goto L5;
        r7 = (com.bumptech.glide.h) r7.l0(new w(r3));
    L5:
        r7.Z(r4, r5).D0(r6);
    }
}
