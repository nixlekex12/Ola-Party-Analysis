package com.yy.hiyo.gamelist.home.guide;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.base.ani.g;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes8.dex */
public class RecomVRGuideAnimView extends YYRelativeLayout {
    private ObjectAnimator a;
    private final com.yy.appbase.safelivedata.a<Boolean> b;

    public RecomVRGuideAnimView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.b = new com.yy.appbase.safelivedata.a();
        S();
    }

    public RecomVRGuideAnimView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.b = new com.yy.appbase.safelivedata.a();
        S();
    }

    private void S() {
        setLayoutParams(new RelativeLayout.LayoutParams(w0.d(205.0f), w0.d(62.0f)));
        YYTextView r0 = new YYTextView(getContext());
        r0.setTextSize(12.0f);
        r0.setText(x0.k(R.string.tips_voice_room_guide));
        r0.setGravity(16);
        r0.setTextColor(x0.b(R.color.white));
        r0.setTypeface(Typeface.DEFAULT_BOLD);
        r0.setMaxLines(2);
        r0.setEllipsize(TextUtils.TruncateAt.END);
        r0.setPadding(0, w0.d(5.0f), 0, 0);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -2);
        r3.setMargins(w0.d(50.0f), 0, w0.d(5.0f), 0);
        r3.addRule(15);
        addView(r0, r3);
        setBackgroundDrawable(x0.e(R.drawable.bg_vr_list_recom));
        ObjectAnimator r1 = g.a(this, View.TRANSLATION_Y, new float[]{0.0f, w0.d(-10.0f), 0.0f});
        this.a = r1;
        r1.setDuration(500);
        this.a.setRepeatMode(1);
        this.a.setRepeatCount(-1);
        setVisibility(8);
    }

    public void T() {
        setVisibility(8);
        this.a.cancel();
        this.b.q(Boolean.FALSE);
    }

    public LiveData<Boolean> U() {
        return this.b;
    }

    public void V() {
        setVisibility(0);
        this.a.start();
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "in_female_room_show"));
        this.b.q(Boolean.TRUE);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
