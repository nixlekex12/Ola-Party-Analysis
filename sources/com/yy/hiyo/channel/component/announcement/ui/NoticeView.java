package com.yy.hiyo.channel.component.announcement.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes6.dex */
public class NoticeView extends YYLinearLayout implements View.OnClickListener, com.yy.hiyo.channel.cbase.context.pagelifecycle.d {
    private YYTextView a;
    private ImageView b;
    private ImageView c;
    private View.OnClickListener d;

    public NoticeView(Context r1) {
        super(r1);
        r(r1);
    }

    public NoticeView(Context r1, AttributeSet r2) {
        super(r1, r2);
        r(r1);
    }

    public NoticeView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        r(r1);
    }

    private void r(Context r2) {
        LayoutInflater.from(r2).inflate(R.layout.layout_room_notice_channel, this);
        setBackgroundResource(R.drawable.bg_shape_room_notice);
        this.a = (YYTextView) findViewById(R.id.tv_notice);
        this.b = (ImageView) findViewById(R.id.iv_notice);
        this.c = (ImageView) findViewById(R.id.iv_notice_round);
        setOnClickListener(this);
        setOrientation(0);
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        View.OnClickListener r0 = this.d;
        if (r0 == null) goto L6;
        r0.onClick(r2);
        return;
    }

    public void s(boolean r3) {
        if (r3 == false) goto L5;
        this.c.setVisibility(0);
        this.a.setVisibility(8);
        this.b.setVisibility(8);
        setBackgroundColor(0);
        return;
    L5:
        this.c.setVisibility(8);
        this.a.setVisibility(0);
        this.b.setVisibility(0);
        setBackgroundResource(R.drawable.bg_shape_room_notice);
    }

    public void setClickListener(View.OnClickListener r1) {
        this.d = r1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.View
    public void setVisibility(int r2) {
        if (r2 == getVisibility()) goto L6;
        super.setVisibility(r2);
        return;
    }

    public void u(boolean r2, boolean r3, String r4) {
        if (r2 == false) goto L9;
        if (r3 == true) goto L9;
        setVisibility(0);
        YYTextView r5 = this.a;
        int r6 = R.string.title_room_edit_notice;
    L6:
        r5.setText(x0.k(r6));
        return;
    L9:
        if (r.e(r4) == false) goto L12;
        setVisibility(8);
        return;
    L12:
        if (r3 == false) goto L14;
        setVisibility(8);
    L15:
        r5 = this.a;
        r6 = R.string.title_room_notice;
        goto L6
    L14:
        setVisibility(0);
        goto L15
    }

    public void z() {
        this.b.setColorFilter(x0.b(R.color.black));
        this.a.setTextColor(x0.b(R.color.black_333333));
        setBackgroundResource(R.drawable.bg_white_notice);
    }
}
