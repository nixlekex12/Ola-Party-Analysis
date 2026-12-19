package com.yy.hiyo.channel.component.act.rightbanner.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.opensource.svgaplayer.z;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.p1;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.RoomActivityAction;

/* JADX INFO: loaded from: classes6.dex */
public class c extends d {
    private AttachSvgaView b;
    private RoomActivityAction c;
    private String d;

    class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r2) {
            m.e("ActSvgaView", r2);
            c.pc(this.a, null);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            if (this.a.isAttachToWindow() == false) goto L6;
            c.mc(this.a).A();
            return;
        }
    }

    public c(Context r2) {
        super(r2);
        this.b = new AttachSvgaView(r2);
        ViewGroup.LayoutParams r3 = new ViewGroup.LayoutParams(-1, -1);
        addView(this.b, r3);
    }

    static /* synthetic */ AttachSvgaView mc(c r0) {
        return r0.b;
    }

    static /* synthetic */ String pc(c r0, String r1) {
        r0.d = r1;
        return r1;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.ui.d
    public RoomActivityAction getData() {
        return this.c;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.ui.d
    public View getView() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.ui.d, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.ui.d
    public void setData(RoomActivityAction r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.pictureType != ActivityAction.PictureType.SVGA) goto L19;
        this.c = r5;
        this.b.setVisibility(0);
        if (p1.k(this.d, r5.iconUrl) == true) goto L15;
        String r0 = r5.iconUrl;
        this.d = r0;
        if (p1.G(r0) == true) goto L10;
    L12:
        String r1 = "";
    L13:
        i.l(this.b, r5.iconUrl + r1, new a(this));
        goto L15
    L10:
        if (r5.iconUrl.endsWith("svga") == true) goto L12;
        r1 = x1.v(r5.width / 2, r5.height / 2, true);
    L15:
        if (r5.isUpdateSize == false) goto L20;
        hc(this.b, r5);
        return;
    L20:
        return;
    }
}
