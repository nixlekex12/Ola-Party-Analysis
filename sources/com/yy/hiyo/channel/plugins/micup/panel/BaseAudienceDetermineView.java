package com.yy.hiyo.channel.plugins.micup.panel;

import android.content.Context;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.featurelog.d;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public class BaseAudienceDetermineView extends BaseMicUpAnimView {
    private static final int EXTRA_WIDTH = 0;
    private static final int TEXT_SIZE = 0;
    private View mFollowContainer;
    private RecycleImageView mFollowIconView;
    private float mFollowTextWidth;
    private YYTextView mFollowView;
    private float mFollowingTextWidth;
    private float mGiftTextWidth;
    private RelationInfo mRelation;

    static {
        TEXT_SIZE = w0.n(10.0f);
        EXTRA_WIDTH = w0.d(24.0f);
    }

    public BaseAudienceDetermineView(Context r1) {
        super(r1);
    }

    public BaseAudienceDetermineView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public BaseAudienceDetermineView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    private float getMaxTextWidth(float r3) {
        float r0 = this.mGiftTextWidth;
        if (r3 < r0) goto L6;
        return r3;
    L6:
        return r0;
    }

    private void resetFollowAndGiftLayoutParams(int r3) {
        View r0 = this.mFollowContainer;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.mGiftContainerView == null) goto L10;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        ViewGroup.LayoutParams r2 = this.mGiftContainerView.getLayoutParams();
        r1.width = r3;
        r2.width = r3;
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView
    protected View createBottomView() {
        View r0 = View.inflate(getContext(), R.layout.view_mic_up_bottom_follow_channel, null);
        this.mFollowContainer = r0;
        r0.setOnClickListener(this);
        this.mFollowIconView = (RecycleImageView) this.mFollowContainer.findViewById(R.id.iv_follow);
        this.mFollowView = (YYTextView) this.mFollowContainer.findViewById(R.id.tv_follow);
        return this.mFollowContainer;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView
    protected void createView(Context r2) {
        TextPaint r3 = new TextPaint();
        r3.setTextSize(TEXT_SIZE);
        this.mGiftTextWidth = r3.measureText(x0.k(R.string.btn_mic_up_gift));
        this.mFollowTextWidth = r3.measureText(x0.k(R.string.btn_profile_card_follow));
        this.mFollowingTextWidth = r3.measureText(x0.k(R.string.btn_profile_card_following));
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView, com.yy.base.memoryrecycle.views.YYFrameLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        e.c(this);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView, android.view.View.OnClickListener
    public void onClick(View r3) {
        super.onClick(r3);
        if (r3 != this.mFollowContainer) goto L8;
        c r4 = this.mUICallback;
        if (r4 == null) goto L9;
        r4.b(this.mSingerUid);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView, com.yy.hiyo.channel.plugins.micup.interfaces.f
    public void onDestroy() {
        RelationInfo r0 = this.mRelation;
        if (r0 == null) goto L5;
        com.yy.base.event.kvo.a.e(r0, this);
    L5:
        super.onDestroy();
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.BaseMicUpAnimView
    protected void setUid(long r3) {
        super.setUid(r3);
        RelationInfo r4 = this.mRelation;
        if (r4 == null) goto L5;
        com.yy.base.event.kvo.a.e(r4, this);
    L5:
        RelationInfo r5 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.d().U(com.yy.hiyo.relation.base.a.class)).zE(this.mSingerUid);
        this.mRelation = r5;
        com.yy.base.event.kvo.a.c(r5, this);
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public void updateFollowStatus(com.yy.base.event.kvo.b r4) {
        RelationInfo r5 = (RelationInfo) r4.t();
        d.b("FTMicUpPanel", "user follow status: %d", new Object[]{Integer.valueOf(r5.getRelation().getValue())});
        if (r5.isFollow() == true) goto L12;
        float r0 = getMaxTextWidth(this.mFollowTextWidth);
        View r1 = this.mFollowContainer;
        if (r1 == null) goto L20;
        if (this.mFollowView == null) goto L20;
        if (this.mFollowIconView == null) goto L20;
        r1.setBackgroundResource(R.drawable.shape_mic_up_btn_follow);
        this.mFollowIconView.setBackgroundResource(R.drawable.icon_mic_up_follow);
        this.mFollowView.setTextColor(i.e("#FFFF2137"));
        YYTextView r2 = this.mFollowView;
        int r3 = R.string.btn_profile_card_follow;
    L11:
        r2.setText(x0.k(r3));
    L20:
        if (r5.getRelation() == Relation.NONE) goto L23;
        resetFollowAndGiftLayoutParams((int) (r0 + EXTRA_WIDTH));
        return;
    L23:
        return;
    L12:
        r0 = getMaxTextWidth(this.mFollowingTextWidth);
        View r6 = this.mFollowContainer;
        if (r6 == null) goto L20;
        if (this.mFollowView == null) goto L20;
        if (this.mFollowIconView == null) goto L20;
        r6.setBackgroundResource(R.drawable.shape_mic_up_btn_following);
        this.mFollowIconView.setBackgroundResource(R.drawable.icon_mic_up_following);
        this.mFollowView.setTextColor(i.e("#FFFFFFFF"));
        r2 = this.mFollowView;
        r3 = R.string.btn_profile_card_following;
        goto L11
    }
}
