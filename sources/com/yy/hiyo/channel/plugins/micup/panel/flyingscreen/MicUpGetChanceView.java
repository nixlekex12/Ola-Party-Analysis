package com.yy.hiyo.channel.plugins.micup.panel.flyingscreen;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.plugins.micup.interfaces.f;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public class MicUpGetChanceView extends YYConstraintLayout implements f {
    private CircleImageView d;
    private YYTextView f;
    private YYTextView g;

    public MicUpGetChanceView(Context r2) {
        this(r2, null);
    }

    public MicUpGetChanceView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public MicUpGetChanceView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        r3(r1);
    }

    private void r3(Context r2) {
        LayoutInflater.from(r2).inflate(R.layout.view_mic_up_get_chance_channel, this);
        this.d = (CircleImageView) findViewById(R.id.iv_avatar);
        this.f = (YYTextView) findViewById(R.id.tv_my_name);
        this.g = (YYTextView) findViewById(R.id.tv_other_name);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.f
    public void onDestroy() {
    }

    @UiThread
    public void s3(@NonNull String r3, boolean r4, @Nullable String r5) {
        CircleImageView r0 = this.d;
        if (r0 == null) goto L5;
        g.S(r0, r3, R.drawable.icon_avatar_default_male, R.drawable.icon_avatar_default_male);
    L5:
        YYTextView r6 = this.f;
        if (r6 != null) goto L8;
        return;
    L8:
        if (this.g != null) goto L10;
        return;
    L10:
        if (r4 == false) goto L12;
        r6.setVisibility(0);
        this.g.setVisibility(8);
        return;
    L12:
        r6.setVisibility(8);
        this.g.setVisibility(0);
        this.g.setText(r5);
    }
}
