package com.yy.hiyo.channel.component.profile.profilecard.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.annotation.UiThread;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.wallet.base.giftbox.GiftSweepImageView;

/* JADX INFO: loaded from: classes6.dex */
public class ProfileCardButton extends YYRelativeLayout {
    private RecycleImageView a;
    private YYTextView b;
    private GiftSweepImageView c;

    public ProfileCardButton(Context r1) {
        super(r1);
        createView(r1);
    }

    public ProfileCardButton(Context r1, AttributeSet r2) {
        super(r1, r2);
        createView(r1);
    }

    public ProfileCardButton(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        createView(r1);
    }

    private void createView(@NonNull Context r2) {
        View.inflate(r2, R.layout.layout_profile_card_button_channel, this);
        this.c = (GiftSweepImageView) findViewById(R.id.sweep_img);
        this.a = (RecycleImageView) findViewById(R.id.iv_icon);
        this.b = (YYTextView) findViewById(R.id.tv_text);
        com.yy.weight.press.a.a(this);
    }

    public void S() {
        this.c.j();
    }

    public void T() {
        YYTextView r0 = this.b;
        if (r0 == null) goto L6;
        r0.setTypeface(Typeface.DEFAULT_BOLD);
        return;
    }

    public void U(boolean r4) {
        this.c.m(-1, w0.d(168.0f));
        RoomTrack.INSTANCE.onVoiceChatProfileCardAnimShow(r4);
    }

    @UiThread
    public void V(@DrawableRes int r1) {
        setBackgroundResource(r1);
    }

    @UiThread
    public void W(@DrawableRes int r2) {
        RecycleImageView r0 = this.a;
        if (r0 == null) goto L6;
        r0.setBackgroundResource(r2);
        return;
    }

    @UiThread
    public void X(@ColorRes int r2, @StringRes int r3) {
        YYTextView r0 = this.b;
        if (r0 == null) goto L6;
        r0.setTextColor(x0.b(r2));
        this.b.setText(x0.k(r3));
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setTextSize(int r2) {
        YYTextView r0 = this.b;
        if (r0 == null) goto L6;
        r0.setTextSize(r2);
        return;
    }
}
