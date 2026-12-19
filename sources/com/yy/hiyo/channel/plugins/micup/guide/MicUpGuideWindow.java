package com.yy.hiyo.channel.plugins.micup.guide;

import android.content.Context;
import com.live.party.R;
import com.yy.framework.core.ui.DefaultWindow;

/* JADX INFO: loaded from: classes7.dex */
public class MicUpGuideWindow extends DefaultWindow implements com.yy.hiyo.channel.cbase.widget.e {
    private e a;
    private f b;

    public MicUpGuideWindow(Context r2, f r3) {
        super(r2, r3, "MicUpGuideWindow");
        this.b = r3;
        uc();
        setNeedFullScreen(true);
    }

    private void uc() {
        e r0 = new e(getContext());
        this.a = r0;
        r0.setBgImg(R.drawable.bg_mic_up_blur);
        this.a.setCallback(this);
        getBaseLayer().addView(this.a, -1, -1);
    }

    @Override // com.yy.hiyo.channel.cbase.widget.e
    public void onClose() {
        f r0 = this.b;
        if (r0 == null) goto L6;
        r0.A1();
        return;
    }
}
