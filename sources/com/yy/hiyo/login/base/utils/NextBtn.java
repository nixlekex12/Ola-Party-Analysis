package com.yy.hiyo.login.base.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes8.dex */
public class NextBtn extends YYFrameLayout {
    private YYButton a;

    public NextBtn(Context r1, AttributeSet r2) {
        super(r1, r2);
        hc(r1);
    }

    public NextBtn(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        hc(r1);
    }

    private void hc(Context r6) {
        int r0 = x0.d(R.dimen.login_phone_next_btn_textsize);
        int r1 = x0.d(R.dimen.login_select_type_arrow_height);
        int r2 = x0.d(R.dimen.login_phone_next_btn_arrow_topmargin);
        YYButton r3 = new YYButton(r6);
        this.a = r3;
        r3.setTextColor(getResources().getColorStateList(R.color.login_big_btn_text));
        this.a.setEnabled(false);
        this.a.setTextSize(0, r0);
        this.a.getPaint().setFakeBoldText(true);
        this.a.setText(x0.k(R.string.login_phone_window_next_btn));
        FrameLayout.LayoutParams r7 = new FrameLayout.LayoutParams(-2, -2);
        r7.gravity = 17;
        this.a.setLayoutParams(r7);
        addView(this.a);
        Drawable r8 = x0.e(R.drawable.register_icon_arrow_white);
        r8.setBounds(0, r2, r1, r1 + r2);
        this.a.setCompoundDrawables(null, null, r8, null);
        this.a.setBackgroundDrawable(null);
        StateListDrawable r9 = new StateListDrawable();
        r9.addState(new int[]{android.R.attr.state_pressed}, x0.e(R.drawable.next_btn_press));
        r9.addState(new int[]{android.R.attr.state_enabled}, x0.e(R.drawable.next_btn_normal));
        r9.addState(new int[0], x0.e(R.drawable.next_btn_unable));
        setBackgroundDrawable(r9);
        this.a.setClickable(false);
    }

    public void gc() {
        this.a.setCompoundDrawables(null, null, null, null);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setBg(Drawable r1) {
        setBackgroundDrawable(r1);
    }

    @Override // android.view.View
    public void setEnabled(boolean r2) {
        super.setEnabled(r2);
        this.a.setEnabled(r2);
    }

    public final void setText(CharSequence r2) {
        this.a.setText(r2);
    }
}
