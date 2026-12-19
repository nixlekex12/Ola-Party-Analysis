package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.engine.impl;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.Priority;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.a1;

/* JADX INFO: loaded from: classes6.dex */
public class a implements com.yy.hiyo.camera.base.ablum_select.mulitablumselect.engine.a {
    public a() {
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.engine.a
    public void a(Context r2, YYImageView r3, Uri r4) {
        c.x(r2).t(r4).h(h.b).i(DownsampleStrategy.b).Y(Math.max(a1.f().i(), a1.f().j()) * 2).c0(Priority.HIGH).D0(r3);
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.engine.a
    public void b(Context r1, int r2, Drawable r3, YYImageView r4, Uri r5) {
        c.x(r1).f().G0(r5).h(h.b).b0(r3).Z(r2, r2).e().D0(r4);
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.engine.a
    public void c(Context r1, int r2, Drawable r3, YYImageView r4, Uri r5) {
        c.x(r1).f().G0(r5).h(h.b).b0(r3).Z(r2, r2).e().D0(r4);
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.engine.a
    public void d(Context r2, YYImageView r3, Uri r4) {
        c.x(r2).m().G0(r4).h(h.b).i(DownsampleStrategy.b).Y(Math.max(a1.f().i(), a1.f().j()) * 2).c0(Priority.HIGH).l().D0(r3);
    }
}
