package com.yy.hiyo.channel.component.profile.profilecard.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.annotation.UiThread;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes6.dex */
public class ProfileCardOperationView extends YYLinearLayout {
    private RecycleImageView a;
    private YYTextView b;

    public ProfileCardOperationView(Context r1) {
        super(r1);
        r(r1);
    }

    public ProfileCardOperationView(Context r1, AttributeSet r2) {
        super(r1, r2);
        r(r1);
    }

    public ProfileCardOperationView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        r(r1);
    }

    private void r(Context r2) {
        View.inflate(r2, R.layout.layout_profile_card_operation_view_channel, this);
        setOrientation(1);
        setGravity(17);
        this.a = (RecycleImageView) findViewById(R.id.iv_profile_card_operate_icon);
        this.b = (YYTextView) findViewById(R.id.tv_profile_card_operate_view);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @UiThread
    public void s(@DrawableRes int r2) {
        RecycleImageView r0 = this.a;
        if (r0 == null) goto L6;
        r0.setBackgroundResource(r2);
        return;
    }

    @UiThread
    public void u(@StringRes int r2) {
        YYTextView r0 = this.b;
        if (r0 == null) goto L6;
        r0.setText(x0.k(r2));
        return;
    }
}
