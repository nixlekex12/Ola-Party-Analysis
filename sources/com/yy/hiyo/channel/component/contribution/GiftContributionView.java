package com.yy.hiyo.channel.component.contribution;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.contribution.rolling.RollingTextView;
import com.yy.hiyo.channel.component.contribution.view.FlowLayout;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class GiftContributionView extends YYLinearLayout implements com.yy.hiyo.mvp.base.g, View.OnClickListener, com.yy.hiyo.channel.cbase.context.pagelifecycle.d {
    private YYTextView a;
    private RollingTextView b;
    private YYTextView c;
    private YYLinearLayout d;
    private YYTextView f;
    private RecycleImageView g;
    private String h;
    private FlowLayout i;
    private RecycleImageView j;
    private View k;
    private i l;

    class a implements Runnable {
        final /* synthetic */ GiftContributionView a;

        a(GiftContributionView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            GiftContributionView.s(this.a).setVisibility(0);
            GiftContributionView.u(this.a).measure(0, 0);
            int r0 = this.a.getMeasuredWidth() - GiftContributionView.z(this.a).getMeasuredWidth();
            RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) GiftContributionView.s(this.a).getLayoutParams();
            r1.setMarginStart(r0 - w0.d(6.0f));
            GiftContributionView.s(this.a).setLayoutParams(r1);
        }
    }

    public GiftContributionView(Context r1) {
        super(r1);
        A(r1);
    }

    public GiftContributionView(Context r1, AttributeSet r2) {
        super(r1, r2);
        A(r1);
    }

    public GiftContributionView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        A(r1);
    }

    private void A(Context r2) {
        View.inflate(r2, R.layout.layout_gift_contribution_channel, this);
        this.a = (YYTextView) findViewById(R.id.tv_contribution);
        this.b = (RollingTextView) findViewById(R.id.tv_contribution_rolling);
        if (e0.i() == false) goto L5;
        int r3 = R.id.tv_contribution_unit_rolling_right;
    L6:
        YYTextView r4 = (YYTextView) findViewById(r3);
        this.c = r4;
        r4.setVisibility(0);
        this.d = (YYLinearLayout) findViewById(R.id.layout_contribution_rolling);
        this.f = (YYTextView) findViewById(R.id.tv_big_rolling);
        this.i = (FlowLayout) findViewById(R.id.fl_avatar);
        this.j = (RecycleImageView) findViewById(R.id.iv_flow_crown);
        this.a.setOnClickListener(this);
        View r5 = findViewById(R.id.layout_contribution);
        this.k = r5;
        r5.setOnClickListener(this);
        this.g = (RecycleImageView) findViewById(R.id.bg_image);
        this.f.setTypeface(FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        this.f.setVisibility(4);
        return;
    L5:
        r3 = R.id.tv_contribution_unit_rolling;
        goto L6
    }

    private /* synthetic */ void B() {
        int r0 = this.a.getMeasuredWidth();
        int r1 = ((LinearLayout.LayoutParams) this.a.getLayoutParams()).getMarginStart() + (r0 / 2);
        int r2 = this.b.getViewWidth() + this.c.getMeasuredWidth();
        if (r2 <= 0) goto L5;
        FrameLayout.LayoutParams r3 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        r3.setMarginStart(r1 - (r2 / 2));
        this.d.setLayoutParams(r3);
    L5:
        int r4 = this.f.getMeasuredWidth();
        if (r4 <= 0) goto L9;
        FrameLayout.LayoutParams r5 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        r5.setMarginStart(r1 - (r4 / 2));
        this.f.setLayoutParams(r5);
        return;
    }

    private void C() {
        u.X(new a(this), 500);
    }

    public static /* synthetic */ void r(GiftContributionView r0) {
        r0.B();
    }

    static /* synthetic */ RecycleImageView s(GiftContributionView r0) {
        return r0.j;
    }

    static /* synthetic */ YYTextView u(GiftContributionView r0) {
        return r0.a;
    }

    static /* synthetic */ FlowLayout z(GiftContributionView r0) {
        return r0.i;
    }

    public void D() {
        if (this.j.getVisibility() != 0) goto L5;
        C();
    L5:
        E();
    }

    public void E() {
        u.W(new f(this));
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        this.l = null;
        setVisibility(8);
    }

    public YYTextView getBigTv() {
        return this.f;
    }

    public YYTextView getGiftContributeTv() {
        return this.a;
    }

    public RollingTextView getGiftRollingTv() {
        return this.b;
    }

    public YYTextView getGiftUnitTv() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3.getId() != R.id.tv_contribution) goto L5;
    L6:
        i r4 = this.l;
        if (r4 == null) goto L11;
        r4.Ne();
        return;
    L11:
        return;
    L5:
        if (r3.getId() == R.id.layout_contribution) goto L6;
    }

    public void setGiftBackground(int r2) {
        this.g.setImageResource(r2);
    }

    public void setGiftContributeNum(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        this.a.setText(x0.k(R.string.short_tips_day_contriubution));
        this.j.setVisibility(8);
    L11:
        this.f.setText(r4);
        return;
    L6:
        if (getVisibility() != 8) goto L8;
        RoomTrack.INSTANCE.giftContributionShow(this.h);
    L8:
        this.a.setText(r4);
        this.a.setTypeface(FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        if (this.i.getUrlSize() <= 0) goto L11;
        C();
        goto L11
    }

    public void setPresenter(i r1) {
        this.l = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((i) r1);
    }

    public void setRoomId(String r1) {
        this.h = r1;
    }

    public void setTopAvatar(List<String> r4) {
        if (r4 != null) goto L5;
        this.i.setVisibility(8);
        return;
    L5:
        this.i.setVisibility(0);
        m.l("GiftContributionPresenter", "setTopAvatar:" + r4, new Object[0]);
        this.i.setUrls(r4);
        if (r4.size() <= 0) goto L9;
        C();
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }
}
