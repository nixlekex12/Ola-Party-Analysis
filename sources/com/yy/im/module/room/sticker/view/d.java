package com.yy.im.module.room.sticker.view;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.im.module.room.sticker.g;

/* JADX INFO: loaded from: classes9.dex */
public class d extends YYLinearLayout {
    private YYTextView a;
    private RecycleImageView b;

    public d(Context r3) {
        super(r3);
        setOrientation(1);
        r();
        setLayoutParams(new ViewGroup.LayoutParams(w0.d(80.0f), w0.d(90.0f)));
    }

    private void r() {
        RecycleImageView r0 = new RecycleImageView(getContext());
        this.b = r0;
        r0.setScaleType(ImageView.ScaleType.CENTER_CROP);
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(w0.d(55.0f), w0.d(55.0f));
        r1.gravity = 1;
        this.b.setLayoutParams(r1);
        addView(this.b);
        YYTextView r2 = new YYTextView(getContext());
        this.a = r2;
        r2.setTextSize(2, 11.0f);
        this.a.setTextColor(i.e("#999999"));
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-1, -1);
        r3.gravity = 1;
        this.a.setGravity(1);
        this.a.setLayoutParams(r3);
        addView(this.a);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setStickerInfo(g r3) {
        this.a.setText(r3.e);
        if (r3.d == true) goto L5;
        com.yy.base.imageloader.g.Q(this.b, r3.b);
        return;
    L5:
        this.b.setImageResource(R.drawable.im_whatsapp_install_icon);
    }
}
