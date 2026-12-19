package com.yy.appbase.ui.widget.status;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes5.dex */
public class LoadingMoreStatusLayout extends YYLinearLayout {
    public LoadingMoreStatusLayout(Context r1) {
        super(r1);
        r(r1);
    }

    public LoadingMoreStatusLayout(Context r1, AttributeSet r2) {
        super(r1, r2);
        r(r1);
    }

    public LoadingMoreStatusLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        r(r1);
    }

    private void r(Context r2) {
        LayoutInflater.from(r2).inflate(R.layout.layout_loading_more_status, this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
