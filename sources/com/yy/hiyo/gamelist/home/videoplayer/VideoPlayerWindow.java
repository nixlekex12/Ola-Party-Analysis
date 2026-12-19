package com.yy.hiyo.gamelist.home.videoplayer;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.gamelist.home.adapter.item.single.SingleItemData;

/* JADX INFO: loaded from: classes8.dex */
public class VideoPlayerWindow extends DefaultWindow {
    private b a;

    public VideoPlayerWindow(Context r2, c r3) {
        super(r2, r3, "VideoPlayer");
        setBackgroundColor(-16777216);
        if (this.a != null) goto L5;
        this.a = new b(r2, r3);
    L5:
        getBaseLayer().addView(this.a);
    }

    public void setSingleItemData(SingleItemData r2) {
        b r0 = this.a;
        if (r0 == null) goto L6;
        r0.setSingleItemData(r2);
        return;
    }

    public void uc(SingleItemData r2) {
        b r0 = this.a;
        if (r0 == null) goto L6;
        r0.X(r2);
        return;
    }
}
