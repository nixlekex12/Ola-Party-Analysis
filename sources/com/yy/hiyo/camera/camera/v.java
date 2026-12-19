package com.yy.hiyo.camera.camera;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;

/* JADX INFO: loaded from: classes6.dex */
public class v extends AbsCameraPage {
    private e a;
    private RecycleImageView b;

    class a implements View.OnClickListener {
        final /* synthetic */ v a;

        a(v r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (v.gc(this.a) == null) goto L6;
            v.gc(this.a).q();
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ v a;

        b(v r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (v.gc(this.a) == null) goto L6;
            v.gc(this.a).p();
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ v a;

        c(v r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
        }
    }

    class d implements com.yy.base.imageloader.g.f {
        final /* synthetic */ v a;

        d(v r1) {
            this.a = r1;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            if (r1 != null) goto L5;
            v.gc(this.a).r();
            return;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r1) {
            v.gc(this.a).r();
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    public v(Context r1, e r2) {
        super(r1);
        this.a = r2;
        createView(r1);
    }

    private void createView(Context r2) {
        LayoutInflater.from(r2).inflate(R.layout.window_edit_single_photo, this);
        this.b = (RecycleImageView) findViewById(R.id.iv_photo);
        findViewById(R.id.tv_chose).setOnClickListener(new a(this));
        findViewById(R.id.tv_cancel).setOnClickListener(new b(this));
        setOnClickListener(new c(this));
    }

    static /* synthetic */ e gc(v r0) {
        return r0.a;
    }

    @Override // com.yy.hiyo.camera.camera.r
    public void b7(Bitmap r2) {
        this.b.setImageBitmap(r2);
    }

    @Override // com.yy.hiyo.camera.camera.r
    public void b8() {
    }

    @Override // com.yy.hiyo.camera.camera.AbsCameraPage, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.camera.camera.r
    public void ob(String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L6;
        com.yy.base.imageloader.g.T(this.b, r4, -1, -1, new d(this));
        return;
    }
}
