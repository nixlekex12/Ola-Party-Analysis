package com.yy.hiyo.channel.plugins.micup.panel.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.UiThread;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes7.dex */
public class MicUpHeartView extends YYLinearLayout {
    private RecycleImageView a;
    private RecycleImageView b;

    public MicUpHeartView(Context r2) {
        this(r2, null);
    }

    public MicUpHeartView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public MicUpHeartView(Context r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        setOrientation(0);
        setBackgroundResource(R.drawable.shape_mic_up_heart_container);
        setGravity(17);
        setLayoutParams(new ViewGroup.LayoutParams(w0.d(44.0f), w0.d(22.0f)));
        r(r2);
    }

    private void r(Context r4) {
        ViewGroup.LayoutParams r0 = new LinearLayout.LayoutParams(w0.d(18.0f), w0.d(18.0f));
        RecycleImageView r1 = new RecycleImageView(r4);
        this.a = r1;
        addView(r1, r0);
        RecycleImageView r2 = new RecycleImageView(r4);
        this.b = r2;
        addView(r2, r0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @UiThread
    public void setLeftLifeValue(int r4) {
        if (r4 > 0) goto L7;
        this.a.setImageResource(R.drawable.icon_mic_up_white_heart);
    L5:
        this.b.setImageResource(R.drawable.icon_mic_up_white_heart);
        return;
    L7:
        if (r4 != 1) goto L10;
        this.a.setImageResource(R.drawable.icon_mic_up_red_heart);
        goto L5
    L10:
        if (r4 != 2) goto L14;
        this.a.setImageResource(R.drawable.icon_mic_up_red_heart);
        this.b.setImageResource(R.drawable.icon_mic_up_red_heart);
        return;
    }
}
