package com.yy.hiyo.gamelist.home.guide;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.mvp.base.x;
import com.yy.hiyo.x2c.X2CUtils;

/* JADX INFO: loaded from: classes8.dex */
public class HomeGuideViewContainer extends YYFrameLayout implements e {
    private HomeGameGuideView a;
    private RecomVRGuideAnimView b;
    private com.yy.weight.reddot.e c;
    private t<Boolean> d;
    private x f;

    class a implements com.yy.weight.reddot.b {
        final /* synthetic */ HomeGuideViewContainer a;

        a(HomeGuideViewContainer r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.reddot.b
        public void c(boolean r2) {
            HomeGuideViewContainer.jc(this.a).q(Boolean.valueOf(r2));
        }
    }

    public HomeGuideViewContainer(Context r2) {
        super(r2);
        this.c = new com.yy.weight.reddot.e();
        this.d = new t();
        this.f = new x("HomeGuideViewContainer");
        lc();
    }

    public HomeGuideViewContainer(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.c = new com.yy.weight.reddot.e();
        this.d = new t();
        this.f = new x("HomeGuideViewContainer");
        lc();
    }

    public HomeGuideViewContainer(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.c = new com.yy.weight.reddot.e();
        this.d = new t();
        this.f = new x("HomeGuideViewContainer");
        lc();
    }

    public static /* synthetic */ void gc(com.yy.weight.reddot.d r0, Boolean r1) {
        mc(r0, r1);
    }

    public static /* synthetic */ void hc(com.yy.weight.reddot.d r0, Boolean r1) {
        pc(r0, r1);
    }

    static /* synthetic */ t jc(HomeGuideViewContainer r0) {
        return r0.d;
    }

    private void lc() {
        X2CUtils.mergeInflate(getContext(), R.layout.layout_home_guide, this);
        this.c.b(new a(this));
        setVisibility(8);
    }

    private static /* synthetic */ void mc(com.yy.weight.reddot.d r1, Boolean r2) {
        r1.setVisible(Boolean.TRUE.equals(r2));
    }

    private static /* synthetic */ void pc(com.yy.weight.reddot.d r1, Boolean r2) {
        r1.setVisible(Boolean.TRUE.equals(r2));
    }

    public HomeGameGuideView getGameGuideView() {
        if (this.a != null) goto L10;
        ViewStub r0 = (ViewStub) findViewById(R.id.game_guide_view_stub);
        if (r0 != null) goto L8;
        m.d("HomeGuideViewContainer", "showGuide had shown guide before? And showGuide is call again", new Object[0]);
        return null;
    L8:
        this.a = (HomeGameGuideView) r0.inflate();
        final com.yy.weight.reddot.d r1 = com.yy.weight.reddot.d.b(false);
        this.a.qc().j(this.f, new c(r1));
        this.c.a(r1);
    L10:
        return this.a;
    }

    @Override // com.yy.hiyo.gamelist.home.guide.e
    public RecomVRGuideAnimView getRecomVRGuideAnimView() {
        if (this.b != null) goto L8;
        ViewStub r0 = (ViewStub) findViewById(R.id.rec_room_guide);
        if (r0 == null) goto L8;
        this.b = (RecomVRGuideAnimView) r0.inflate();
        final com.yy.weight.reddot.d r1 = com.yy.weight.reddot.d.b(false);
        this.b.U().j(this.f, new b(r1));
        this.c.a(r1);
    L8:
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.gamelist.home.guide.e
    public void onHomeMainShow() {
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View r1) {
        super.onViewAdded(r1);
        setVisibility(0);
    }
}
