package com.yy.hiyo.channel.plugins.micup.panel.flyingscreen;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.plugins.micup.interfaces.f;

/* JADX INFO: loaded from: classes7.dex */
public class MicUpNoChanceView extends YYConstraintLayout implements f {
    public MicUpNoChanceView(Context r2) {
        this(r2, null);
    }

    public MicUpNoChanceView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public MicUpNoChanceView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        LayoutInflater.from(r1).inflate(R.layout.view_mic_up_no_chance_channel, this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.f
    public void onDestroy() {
    }
}
