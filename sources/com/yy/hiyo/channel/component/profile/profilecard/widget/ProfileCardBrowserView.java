package com.yy.hiyo.channel.component.profile.profilecard.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.annotation.UiThread;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;

/* JADX INFO: loaded from: classes6.dex */
public class ProfileCardBrowserView extends YYConstraintLayout {
    private YYTextView d;
    private RecycleImageView f;
    private YYTextView g;
    private int h;

    @DrawableRes
    private int i;
    private boolean j;

    public ProfileCardBrowserView(Context r2) {
        super(r2);
        this.h = 1;
        r3(r2);
    }

    public ProfileCardBrowserView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.h = 1;
        r3(r1);
    }

    public ProfileCardBrowserView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.h = 1;
        r3(r1);
    }

    private void r3(Context r2) {
        View.inflate(r2, R.layout.layout_profile_card_browser_view_channel, this);
        YYTextView r3 = (YYTextView) findViewById(R.id.tv_value);
        this.d = r3;
        FontUtils.d(r3, FontUtils.b(FontUtils.FontType.HagoNumber));
        this.g = (YYTextView) findViewById(R.id.tv_title);
        RecycleImageView r4 = (RecycleImageView) findViewById(R.id.iv_medal);
        this.f = r4;
        r4.setVisibility(8);
    }

    private void setLeftIconWhenNotEmptyText(@DrawableRes int r3) {
        if (r.e(this.d.getText()) == true) goto L7;
        if (r3 == 0) goto L8;
        this.f.setVisibility(0);
        this.f.setImageResource(r3);
        return;
    L8:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @UiThread
    public void s3(long r2) {
        if (this.d == null) goto L9;
        String r3 = p1.t(r2, this.h);
        YYTextView r4 = this.d;
        if (this.j == false) goto L7;
        r3 = "LV.".concat(r3);
    L7:
        r4.setText(r3);
        setLeftIconWhenNotEmptyText(this.i);
        return;
    }

    public void setBg(Drawable r1) {
        setBackground(r1);
    }

    public void setLeftIcon(@DrawableRes int r1) {
        this.i = r1;
        setLeftIconWhenNotEmptyText(r1);
    }

    public void setLevelPattern(boolean r1) {
        this.j = r1;
    }

    public void setNumberDigitsAfterPoint(int r1) {
        this.h = r1;
    }

    public void setTextColor(int r2) {
        this.g.setTextColor(r2);
        this.d.setTextColor(r2);
    }

    @UiThread
    public void t3(@StringRes int r2) {
        YYTextView r0 = this.g;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }

    @UiThread
    public void u3(String r2) {
        YYTextView r0 = this.g;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }

    @UiThread
    public void v3(long r2) {
        if (this.d == null) goto L9;
        String r3 = p1.t(r2, this.h);
        YYTextView r4 = this.d;
        if (this.j == false) goto L7;
        r3 = "vip.".concat(r3);
    L7:
        r4.setText(r3);
        setLeftIconWhenNotEmptyText(this.i);
        return;
    }
}
