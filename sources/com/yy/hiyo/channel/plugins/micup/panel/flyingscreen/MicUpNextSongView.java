package com.yy.hiyo.channel.plugins.micup.panel.flyingscreen;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.micup.interfaces.f;

/* JADX INFO: loaded from: classes7.dex */
public class MicUpNextSongView extends YYFrameLayout implements f {
    private TextView a;

    public MicUpNextSongView(Context r2) {
        this(r2, null);
    }

    public MicUpNextSongView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public MicUpNextSongView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        createView(r1);
    }

    private void createView(Context r8) {
        View r0 = new RecycleImageView(r8);
        r0.setBackgroundResource(R.drawable.bg_mic_up_next_song);
        addView(r0, new FrameLayout.LayoutParams(-1, -2, 17));
        YYTextView r1 = new YYTextView(r8);
        r1.setTextColor(Color.parseColor("#FFFFFFFF"));
        r1.setText(x0.k(R.string.short_tips_mic_up_next_song));
        r1.setAllCaps(true);
        r1.setGravity(17);
        r1.setMaxLines(1);
        r1.setTextSize(1, 22.0f);
        r1.setTypeface(Typeface.defaultFromStyle(1));
        r1.setEllipsize(TextUtils.TruncateAt.END);
        YYTextView r5 = new YYTextView(r8);
        this.a = r5;
        r5.setTextSize(1, 11.0f);
        this.a.setTextColor(-1);
        FontUtils.d(this.a, FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        YYLinearLayout r2 = new YYLinearLayout(r8);
        r2.setOrientation(1);
        r2.setGravity(17);
        r2.addView(r1, -2, -2);
        r2.addView(this.a, -2, -2);
        addView(r2, new FrameLayout.LayoutParams(-2, -2, 17));
    }

    public void gc(int r3, int r4) {
        this.a.setText(x0.l(R.string.short_tips_mic_up_song_progress, new Object[]{Integer.valueOf(r3), Integer.valueOf(r4)}));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.f
    public void onDestroy() {
    }
}
