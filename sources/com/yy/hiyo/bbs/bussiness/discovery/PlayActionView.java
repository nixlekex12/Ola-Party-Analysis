package com.yy.hiyo.bbs.bussiness.discovery;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;

/* JADX INFO: loaded from: classes6.dex */
public class PlayActionView extends YYRelativeLayout {
    public PlayActionView(Context r1) {
        super(r1);
        init();
    }

    public PlayActionView(Context r1, AttributeSet r2) {
        super(r1, r2);
        init();
    }

    public PlayActionView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        init();
    }

    private void init() {
        View.inflate(getContext(), R.layout.view_bbs_play_action, this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
