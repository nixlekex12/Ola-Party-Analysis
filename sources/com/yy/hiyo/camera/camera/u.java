package com.yy.hiyo.camera.camera;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public class u extends AbsCameraPage {
    private YYTextView a;
    private YYTextView b;
    private NewCropImageView c;
    private e d;
    private int f;
    private int g;
    private View.OnClickListener h;
    private View.OnClickListener i;

    class a implements View.OnClickListener {
        final /* synthetic */ u a;

        a(u r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (u.gc(this.a) == null) goto L6;
            u.gc(this.a).p();
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ u a;

        b(u r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (u.gc(this.a) == null) goto L6;
            u.gc(this.a).q();
            return;
        }
    }

    public u(Context r3, e r4) {
        super(r3);
        this.h = new a(this);
        this.i = new b(this);
        this.d = r4;
        createView(r3);
        this.c.setOnBitmapSaveCompleteListener(r4);
        this.c.setCropRatio(r4.l());
        int r5 = r3.getResources().getDisplayMetrics().widthPixels;
        this.f = r5;
        this.g = (int) ((r5 * 1.0f) / r4.l());
    }

    private void createView(Context r3) {
        LayoutInflater.from(r3).inflate(R.layout.layout_photo_crop, this);
        this.c = (NewCropImageView) findViewById(R.id.iv_photo);
        YYTextView r4 = (YYTextView) findViewById(R.id.tv_chose);
        this.a = r4;
        r4.setOnClickListener(this.i);
        YYTextView r5 = (YYTextView) findViewById(R.id.tv_cancel);
        this.b = r5;
        r5.setOnClickListener(this.h);
        YYTextView r6 = this.b;     // Catch: Exception -> L5
        r6.setText(r6.getText().toString().toUpperCase());     // Catch: Exception -> L5
        YYTextView r7 = this.a;     // Catch: Exception -> L5
        r7.setText(r7.getText().toString().toUpperCase());     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.l("PhotoUploadWithClipPage", "toUpperCase error ex: %s", new Object[]{e});
    }

    static /* synthetic */ e gc(u r0) {
        return r0.d;
    }

    @Override // com.yy.hiyo.camera.camera.r
    public void b7(Bitmap r2) {
        this.c.setImageBitmap(r2);
    }

    @Override // com.yy.hiyo.camera.camera.r
    public void b8() {
        this.c.x(this.f, this.g);
    }

    @Override // com.yy.hiyo.camera.camera.AbsCameraPage, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.camera.camera.r
    public void ob(String r1) {
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        NewCropImageView r0 = this.c;
        if (r0 == null) goto L6;
        r0.setOnBitmapSaveCompleteListener(null);
        return;
    }
}
