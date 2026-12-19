package com.yy.hiyo.channel.component.profile.profilecard.widget;

import android.content.Context;
import android.view.View;
import androidx.annotation.StringRes;
import androidx.annotation.UiThread;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes6.dex */
public class b extends YYLinearLayout {
    private Context a;
    private YYTextView b;
    private YYTextView c;

    public b(Context r1) {
        super(r1);
        this.a = r1;
        initView();
    }

    private void initView() {
        View.inflate(this.a, R.layout.layout_profile_card_fans_view_channel, this);
        this.b = (YYTextView) findViewById(R.id.tv_title);
        this.c = (YYTextView) findViewById(R.id.tv_value);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @UiThread
    public void r(long r2) {
        String r3 = p1.t(r2, 1);
        this.c.setText(r3);
    }

    @UiThread
    public void s(@StringRes int r2) {
        this.b.setText(r2);
    }
}
