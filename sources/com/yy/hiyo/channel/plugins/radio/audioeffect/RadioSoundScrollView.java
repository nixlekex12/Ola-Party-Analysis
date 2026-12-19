package com.yy.hiyo.channel.plugins.radio.audioeffect;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.HorizontalScrollView;

/* JADX INFO: loaded from: classes7.dex */
public class RadioSoundScrollView extends HorizontalScrollView {
    private a a;

    public interface a {
        void onScrollChange(View r1, int r2, int r3, int r4, int r5);
    }

    public RadioSoundScrollView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public RadioSoundScrollView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // android.view.View
    protected void onScrollChanged(int r7, int r8, int r9, int r10) {
        super.onScrollChanged(r7, r8, r9, r10);
        a r0 = this.a;
        if (r0 == null) goto L6;
        r0.onScrollChange(this, r7, r8, r9, r10);
        return;
    }

    public void setOnSoundScrollChangeListenerr(a r1) {
        this.a = r1;
    }
}
