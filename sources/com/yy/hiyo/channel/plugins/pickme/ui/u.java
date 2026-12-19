package com.yy.hiyo.channel.plugins.pickme.ui;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.plugins.pickme.ui.view.PickMeMatchEffectView;
import com.yy.hiyo.channel.plugins.pickme.ui.view.PickMeTipView;

/* JADX INFO: loaded from: classes7.dex */
public class u implements com.yy.hiyo.channel.plugins.pickme.ui.base.d {
    private RelativeLayout a;
    private b b;
    private com.yy.hiyo.channel.plugins.pickme.ui.callback.e c;

    public u(@NonNull RelativeLayout r2) {
        this.b = new b();
        this.c = new s(this);
        this.a = r2;
    }

    public static /* synthetic */ void e(u r0, boolean r1) {
        r0.j(r1);
    }

    public static /* synthetic */ void f(u r0, com.yy.hiyo.channel.plugins.pickme.bean.b r1) {
        r0.k(r1);
    }

    private boolean g() {
        if (this.a == null) goto L6;
        return true;
    L6:
        com.yy.base.featurelog.d.b("FTPickMe#PlayAnimManager", "checkVaild is false!!!", new Object[0]);
        return false;
    }

    private PickMeMatchEffectView h() {
        PickMeMatchEffectView r0 = new PickMeMatchEffectView(this.a.getContext());
        r0.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        r0.setId(R.id.pick_me_match_success_effect);
        r0.setPlayMatchEffectEnd(this.c);
        return r0;
    }

    private PickMeTipView i() {
        PickMeTipView r0 = (PickMeTipView) this.a.findViewById(R.id.pick_me_match_tip);
        if (r0 == null) goto L5;
        return r0;
    L5:
        PickMeTipView r1 = new PickMeTipView(this.a.getContext());
        r1.setId(R.id.pick_me_match_tip);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -2);
        r2.topMargin = w0.d(125.0f);
        r1.setLayoutParams(r2);
        this.a.addView(r1);
        return r1;
    }

    private /* synthetic */ void j(boolean r1) {
        l();
    }

    private /* synthetic */ void k(com.yy.hiyo.channel.plugins.pickme.bean.b r3) {
        com.yy.base.featurelog.d.b("FTPickMe#PlayAnimManager", "addMatchSuccess matchUserInfo: %s", new Object[]{r3});
        if (this.a.findViewById(R.id.pick_me_match_success_effect) != null) goto L6;
        this.a.addView(h());
        l();
        return;
    }

    private void l() {
        b r0 = this.b;
        if (r0 != null) goto L6;
        com.yy.base.featurelog.d.b("FTPickMe#PlayAnimManager", "playMatchEffect mMatchEffectViewManager is null", new Object[0]);
        return;
    L6:
        com.yy.hiyo.channel.plugins.pickme.bean.b r1 = r0.f();
        PickMeMatchEffectView r3 = (PickMeMatchEffectView) this.a.findViewById(R.id.pick_me_match_success_effect);
        if (r1 != null) goto L15;
        if (r3 != null) goto L18;
    L13:
        com.yy.base.featurelog.d.b("FTPickMe#PlayAnimManager", "playMatchEffect end!!!", new Object[0]);
        return;
    L18:
        this.a.removeView(r3);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        com.yy.base.logger.m.d("FTPickMe#PlayAnimManager", "mViewContainer removeView error, " + e.getMessage(), new Object[0]);
        goto L13
    L15:
        if (r3 == null) goto L20;
        r3.N3(r1);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.d
    public void a() {
        if (g() == true) goto L5;
        return;
    L5:
        i().Z(3);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.d
    public void b() {
        if (g() == true) goto L5;
        return;
    L5:
        i().Z(2);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.d
    public void c() {
        if (g() == true) goto L5;
        return;
    L5:
        i().Z(1);
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.d
    public void d(com.yy.hiyo.channel.plugins.pickme.bean.b r3) {
        if (g() == true) goto L5;
        return;
    L5:
        if (r3 != null) goto L9;
        com.yy.base.featurelog.d.b("FTPickMe#PlayAnimManager", "showMatchAnim but matchSuccessInfo is null!!!", new Object[0]);
        return;
    L9:
        if (this.b != null) goto L11;
        this.b = new b();
    L11:
        this.b.c(r3, new t(this));
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.d
    public void onPause() {
        b r0 = this.b;
        if (r0 == null) goto L5;
        r0.e();
        this.b = null;
    L5:
        RelativeLayout r1 = this.a;
        if (r1 == null) goto L14;
        PickMeTipView r2 = (PickMeTipView) r1.findViewById(R.id.pick_me_match_tip);
        if (r2 == null) goto L10;
        this.a.removeView(r2);
    L10:
        View r3 = this.a.findViewById(R.id.pick_me_match_success_effect);
        if (r3 == null) goto L15;
        this.a.removeView(r3);
        return;
    L15:
        return;
    }
}
