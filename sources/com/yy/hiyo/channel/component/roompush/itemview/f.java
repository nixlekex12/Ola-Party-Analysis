package com.yy.hiyo.channel.component.roompush.itemview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.FrameLayout;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes6.dex */
public class f extends YYLinearLayout implements View.OnClickListener {
    private Context a;
    private com.yy.hiyo.channel.component.roompush.bean.b b;
    private YYTextView c;
    private com.yy.hiyo.channel.component.roompush.callback.a d;

    class a implements g.d {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r1) {
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r4) {
            this.a.setLayoutParams(new FrameLayout.LayoutParams(w0.d(r4.getWidth() / 2), w0.d(r4.getHeight() / 2)));
            this.a.setBackgroundDrawable(new BitmapDrawable(r4));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    public f(Context r1, com.yy.hiyo.channel.component.roompush.bean.b r2, com.yy.hiyo.channel.component.roompush.callback.a r3) {
        super(r1);
        this.a = r1;
        this.b = r2;
        this.d = r3;
        r();
    }

    private void r() {
        View.inflate(this.a, R.layout.layout_roompush_type_3_channel, this);
        YYTextView r0 = (YYTextView) findViewById(R.id.tv_content);
        this.c = r0;
        com.yy.hiyo.channel.component.roompush.bean.b r1 = this.b;
        if (r1 != null) goto L5;
        return;
    L5:
        r0.setText(r1.p());
        setOnClickListener(this);
        if (p1.E(this.b.o()) == false) goto L8;
        YYTextView r2 = this.c;
        String r3 = "#ffffff";
    L9:
        r2.setTextColor(i.e(r3));
        g.H(this.a, this.b.g(), new a(this));
        this.c.setSelected(true);
        return;
    L8:
        r2 = this.c;
        r3 = this.b.o();
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        com.yy.hiyo.channel.component.roompush.callback.a r3 = this.d;
        if (r3 == null) goto L6;
        r3.j2(this.b);
        return;
    }
}
