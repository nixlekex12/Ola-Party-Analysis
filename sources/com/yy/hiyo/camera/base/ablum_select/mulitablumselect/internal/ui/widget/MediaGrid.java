package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.Item;

/* JADX INFO: loaded from: classes6.dex */
public class MediaGrid extends SquareFrameLayout implements View.OnClickListener {
    private YYImageView a;
    private CheckView b;
    private YYImageView c;
    private YYTextView d;
    private Item f;
    private b g;
    private a h;

    public interface a {
        void a(CheckView r1, Item r2, RecyclerView.a0 r3);

        boolean b(ImageView r1, Item r2, RecyclerView.a0 r3);
    }

    public static class b {
        int a;
        Drawable b;
        boolean c;
        RecyclerView.a0 d;
        boolean e;

        public b(int r1, Drawable r2, boolean r3, RecyclerView.a0 r4, boolean r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }
    }

    public MediaGrid(Context r1) {
        super(r1);
        hc(r1);
    }

    public MediaGrid(Context r1, AttributeSet r2) {
        super(r1, r2);
        hc(r1);
    }

    private void hc(Context r3) {
        LayoutInflater.from(r3).inflate(R.layout.media_grid_content, this, true);
        this.a = (YYImageView) findViewById(R.id.media_thumbnail);
        this.b = (CheckView) findViewById(R.id.check_view);
        this.c = (YYImageView) findViewById(R.id.gif);
        this.d = (YYTextView) findViewById(R.id.video_duration);
        this.a.setOnClickListener(this);
        this.b.setOnClickListener(this);
    }

    private void jc() {
        CheckView r0 = this.b;
        if (this.g.e == false) goto L5;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        this.b.setCountable(this.g.c);
        return;
    L5:
        r1 = 8;
        goto L6
    }

    private void mc() {
        YYImageView r0 = this.c;
        if (this.f.isGif() == false) goto L5;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        return;
    L5:
        r1 = 8;
        goto L6
    }

    private void pc() {
        if (this.f.isGif() == false) goto L5;
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.engine.a r1 = com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().n;
        Context r2 = getContext();
        b r0 = this.g;
        r1.b(r2, r0.a, r0.b, this.a, this.f.getContentUri());
        return;
    L5:
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.engine.a r3 = com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.b().n;
        Context r4 = getContext();
        b r5 = this.g;
        r3.c(r4, r5.a, r5.b, this.a, this.f.getContentUri());
    }

    private void qc() {
        if (this.f.isVideo() == false) goto L5;
        this.d.setVisibility(0);
        this.d.setText(DateUtils.formatElapsedTime(this.f.duration / 1000));
        return;
    L5:
        this.d.setVisibility(8);
    }

    public void gc(Item r1) {
        this.f = r1;
        mc();
        jc();
        pc();
        qc();
    }

    public Item getMedia() {
        return this.f;
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.SquareFrameLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void lc(b r1) {
        this.g = r1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r4) {
        a r0 = this.h;
        if (r0 == null) goto L13;
        YYImageView r1 = this.a;
        if (r4 == r1) goto L7;
        CheckView r2 = this.b;
        if (r4 != r2) goto L16;
        r0.a(r2, this.f, this.g.d);
        return;
    L16:
        return;
    L7:
        if (r0.b(r1, this.f, this.g.d) == true) goto L14;
        this.h.a(this.b, this.f, this.g.d);
        return;
    L14:
        return;
    }

    public void setCheckEnabled(boolean r2) {
        this.b.setEnabled(r2);
        YYImageView r0 = this.a;
        if (r2 == false) goto L5;
        float r3 = 1.0f;
    L6:
        r0.setAlpha(r3);
        return;
    L5:
        r3 = 0.5f;
        goto L6
    }

    public void setChecked(boolean r2) {
        this.b.setChecked(r2);
    }

    public void setCheckedNum(int r2) {
        this.b.setCheckedNum(r2);
    }

    public void setOnMediaGridClickListener(a r1) {
        this.h = r1;
    }
}
