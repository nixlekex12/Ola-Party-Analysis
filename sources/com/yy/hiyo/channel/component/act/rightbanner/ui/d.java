package com.yy.hiyo.channel.component.act.rightbanner.ui;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.action.RoomActivityAction;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d extends YYFrameLayout {
    private com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a.InterfaceC1242a a;

    class a implements View.OnClickListener {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (d.gc(this.a) == null) goto L6;
            d.gc(this.a).J1(this.a.getData());
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            d r0 = this.a;
            r0.hc(r0.getView(), this.a.getData());
        }
    }

    class c implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ RoomActivityAction b;
        final /* synthetic */ d c;

        c(d r1, View r2, RoomActivityAction r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.jc(this.a, this.b);
        }
    }

    public d(Context r1) {
        super(r1);
        setOnClickListener(new a(this));
    }

    static /* synthetic */ com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a.InterfaceC1242a gc(d r0) {
        return r0.a;
    }

    public abstract RoomActivityAction getData();

    public abstract View getView();

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    protected void hc(View r2, RoomActivityAction r3) {
        if (r3 == null) goto L13;
        if (r2 != null) goto L6;
        return;
    L6:
        if (getMeasuredWidth() > 0) goto L8;
    L11:
        post(new c(this, r2, r3));
        return;
    L8:
        if (getMeasuredHeight() <= 0) goto L11;
        jc(r2, r3);
        return;
    }

    protected void jc(View r5, RoomActivityAction r6) {
        int r0 = w0.d(r6.width / 2);
        int r7 = w0.d(r6.height / 2);
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r5.getLayoutParams();
        int r2 = getMeasuredWidth();
        int r3 = getMeasuredHeight();
        if (r2 <= 0) goto L6;
        if (r0 <= r2) goto L6;
        r0 = r2;
    L6:
        if (r3 <= 0) goto L9;
        if (r7 <= r3) goto L9;
        r7 = r3;
    L9:
        r1.width = r0;
        r1.height = r7;
        r1.gravity = 81;
        r5.setLayoutParams(r1);
    }

    public void lc() {
        requestLayout();
        post(new b(this));
    }

    public abstract void setData(RoomActivityAction r1);

    public void setListener(com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a.InterfaceC1242a r1) {
        this.a = r1;
    }
}
