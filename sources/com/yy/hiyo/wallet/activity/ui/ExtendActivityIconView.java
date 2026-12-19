package com.yy.hiyo.wallet.activity.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.action.ActivityAction;

/* JADX INFO: loaded from: classes9.dex */
public class ExtendActivityIconView extends ActivityIconView {
    private YYTextView n;
    private YYLinearLayout o;

    public ExtendActivityIconView(Context r1) {
        super(r1);
    }

    public ExtendActivityIconView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public ExtendActivityIconView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.yy.hiyo.wallet.activity.ui.ActivityIconView
    protected int getLayoutId() {
        return R.layout.layout_extend_activity_action;
    }

    @Override // com.yy.hiyo.wallet.activity.ui.ActivityIconView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.wallet.activity.ui.ActivityIconView
    public void jc(@Nullable AttributeSet r1) {
        super.jc(r1);
        this.n = (YYTextView) findViewById(R.id.action_title);
        this.o = (YYLinearLayout) findViewById(R.id.title_layout);
    }

    @Override // com.yy.hiyo.wallet.activity.ui.ActivityIconView
    public void setData(ActivityAction r5) {
        super.setData(r5);
        this.f.setVisibility(8);
        if (r5 != null) goto L5;
        return;
    L5:
        if (p1.E(r5.title) == true) goto L7;
        this.n.setText(r5.title);
        this.o.setVisibility(0);
    L8:
        ActivityAction.PictureType r0 = r5.pictureType;
        if (r0 != ActivityAction.PictureType.SVGA) goto L17;
        if (r5.height > 0) goto L13;
    L15:
        this.c.setVisibility(0);
        return;
    L13:
        if (r5.width <= 0) goto L15;
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        r1.height = w0.d(r5.height / 2);
        r1.width = w0.d(r5.width / 2);
        this.c.setLayoutParams(r1);
        LinearLayout.LayoutParams r2 = (LinearLayout.LayoutParams) this.n.getLayoutParams();
        r2.leftMargin = w0.d((r5.width / 2) + 5);
        this.n.setLayoutParams(r2);
        goto L15
    L17:
        if (r0 == ActivityAction.PictureType.IMAGE) goto L19;
        this.c.setVisibility(8);
        this.b.setVisibility(8);
        return;
    L19:
        if (r5.height > 0) goto L21;
    L23:
        this.b.setVisibility(0);
        return;
    L21:
        if (r5.width <= 0) goto L23;
        FrameLayout.LayoutParams r3 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        r3.height = w0.d(r5.height / 2);
        r3.width = w0.d(r5.width / 2);
        this.b.setLayoutParams(r3);
        LinearLayout.LayoutParams r4 = (LinearLayout.LayoutParams) this.n.getLayoutParams();
        r4.leftMargin = w0.d((r5.width / 2) + 5);
        this.n.setLayoutParams(r4);
        goto L23
    L7:
        this.o.setVisibility(8);
        goto L8
    }
}
