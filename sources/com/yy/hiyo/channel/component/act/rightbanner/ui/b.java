package com.yy.hiyo.channel.component.act.rightbanner.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.RoomActivityAction;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public class b extends d {
    private RoundImageView b;
    private RoomActivityAction c;

    class a implements Runnable {
        final /* synthetic */ RoomActivityAction a;
        final /* synthetic */ b b;

        a(b r1, RoomActivityAction r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.mc(this.b, this.a, R.drawable.yylite_launcher);
        }
    }

    public b(Context r2) {
        super(r2);
        RoundImageView r0 = new RoundImageView(r2);
        this.b = r0;
        r0.setScaleType(ImageView.ScaleType.CENTER_CROP);
        int r3 = w0.d(3.0f);
        this.b.setBorderRadius(r3);
        ViewGroup.LayoutParams r4 = new ViewGroup.LayoutParams(-1, -1);
        addView(this.b, r4);
    }

    static /* synthetic */ void mc(b r0, RoomActivityAction r1, int r2) {
        r0.pc(r1, r2);
    }

    private void pc(RoomActivityAction r4, int r5) {
        String r0 = x1.q(Math.max(r4.width / 2, 75), Math.max(r4.height / 2, 75));
        g.S(this.b, r4.iconUrl + r0, 0, r5);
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
    protected void jc(View r1, RoomActivityAction r2) {
        super.jc(r1, r2);
        if (r2 != null) goto L5;
        return;
    L5:
        post(new a(this, r2));
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.ui.d
    public void setData(RoomActivityAction r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.pictureType != ActivityAction.PictureType.IMAGE) goto L10;
        this.c = r4;
        m.l("ActImageView", "iconUrl=%s", new Object[]{r4.iconUrl});
        pc(r4, R.drawable.yylite_launcher);
        if (r4.isUpdateSize == false) goto L11;
        hc(this.b, r4);
        return;
    L11:
        return;
    }
}
