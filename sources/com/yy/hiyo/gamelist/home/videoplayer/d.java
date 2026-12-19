package com.yy.hiyo.gamelist.home.videoplayer;

import android.os.Message;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.single.SingleItemData;
import com.yy.hiyo.gamelist.home.statistics.h;

/* JADX INFO: loaded from: classes8.dex */
public class d extends k implements c {
    private VideoPlayerWindow a;
    private SingleItemData b;
    private final com.yy.base.event.kvo.helper.a c;

    static {
    }

    public d(m r1) {
        super(r1);
        this.c = new com.yy.base.event.kvo.helper.a(this);
    }

    @Override // com.yy.hiyo.gamelist.home.videoplayer.c
    public void close() {
        VideoPlayerWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        if (r3.what == com.yy.framework.core.d.SHOW_VIDEO_PLAYER) goto L5;
        return;
    L5:
        if (this.a != null) goto L7;
        this.a = new VideoPlayerWindow(this.mContext, this);
    L7:
        Object r4 = r3.obj;
        if ((r4 instanceof SingleItemData) == false) goto L10;
        this.b = (SingleItemData) r4;
    L10:
        tO(this.b);
        this.a.setSingleItemData(this.b);
        this.mWindowMgr.r(this.a, true);
    }

    @Override // com.yy.hiyo.gamelist.home.videoplayer.c
    public void jn() {
        SingleItemData r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.reserved == true) goto L9;
        a.b().c(this.b);
        h.f.F(this.b.contentId);
        return;
    }

    @KvoMethodAnnotation(name = "mChangeFlag", sourceClass = AItemData.class, thread = 1)
    void onItemDataChanged(com.yy.base.event.kvo.b r2) {
        if (r2.i() == false) goto L5;
        return;
    L5:
        VideoPlayerWindow r3 = this.a;
        if (r3 == null) goto L9;
        r3.uc(this.b);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (this.b == null) goto L5;
        this.c.a();
        this.b = null;
    L5:
        this.a = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r2) {
        super.onWindowShown(r2);
        SingleItemData r3 = this.b;
        if (r3 == null) goto L6;
        h.f.H(r3.contentId);
        return;
    }

    void tO(AItemData r2) {
        if (r2 == null) goto L5;
        this.c.d(r2);
        return;
    }
}
