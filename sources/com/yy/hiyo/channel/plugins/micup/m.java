package com.yy.hiyo.channel.plugins.micup;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.micup.bean.PlayerInfo;
import com.yy.hiyo.channel.plugins.micup.bean.SeatUser;
import com.yy.hiyo.dyres.api.DyResLoader;

/* JADX INFO: loaded from: classes7.dex */
public class m extends RecyclerView.a0 {
    private SeatUser b;
    private RecycleImageView c;
    private YYTextView d;
    private YYLinearLayout f;
    private YYTextView g;
    private YYTextView h;
    private SVGAImageView i;
    private final com.yy.base.event.kvo.helper.a j;

    class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ m a;

        a(m r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r2) {
            if (m.s(this.a) != null) goto L5;
            return;
        L5:
            if (m.t(this.a) != null) goto L7;
            return;
        L7:
            if (m.t(this.a).getState() != 2) goto L12;
            m.s(this.a).A();
            return;
        }
    }

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ m a;

        b(m r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r2) {
            if (m.s(this.a) != null) goto L5;
            return;
        L5:
            if (m.t(this.a) != null) goto L7;
            return;
        L7:
            if (m.t(this.a).getState() != 1) goto L12;
            m.s(this.a).A();
            return;
        }
    }

    public m(View r2) {
        super(r2);
        this.j = new com.yy.base.event.kvo.helper.a(this);
        this.c = (RecycleImageView) r2.findViewById(R.id.iv_avatar);
        this.d = (YYTextView) r2.findViewById(R.id.tv_out);
        this.f = (YYLinearLayout) r2.findViewById(R.id.ll_sum);
        this.g = (YYTextView) r2.findViewById(R.id.tv_index);
        this.h = (YYTextView) r2.findViewById(R.id.tv_sum);
        SVGAImageView r3 = (SVGAImageView) r2.findViewById(R.id.sv_bg);
        this.i = r3;
        r3.setFillMode(SVGAImageView.FillMode.Forward);
        FontUtils.d(this.g, FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
    }

    static /* synthetic */ SVGAImageView s(m r0) {
        return r0.i;
    }

    static /* synthetic */ SeatUser t(m r0) {
        return r0.b;
    }

    @KvoMethodAnnotation(name = "isFirst", sourceClass = SeatUser.class, thread = 1)
    public void isFirstOne(com.yy.base.event.kvo.b r3) {
        boolean r4 = ((Boolean) r3.n(Boolean.FALSE)).booleanValue();
        YYLinearLayout r0 = this.f;
        if (r4 == false) goto L5;
        int r1 = R.drawable.bg_micup_first_sum;
    L6:
        r0.setBackgroundDrawable(x0.e(r1));
        YYTextView r2 = this.g;
        if (r4 == false) goto L9;
        int r5 = R.color.color_ff7400;
    L10:
        r2.setTextColor(x0.b(r5));
        return;
    L9:
        r5 = R.color.color_ob0505;
        goto L10
    L5:
        r1 = R.drawable.bg_micup_sum;
        goto L6
    }

    @KvoMethodAnnotation(name = "index", sourceClass = SeatUser.class, thread = 1)
    public void onIndexUpdate(com.yy.base.event.kvo.b r4) {
        this.g.setText((((Integer) r4.n(0)).intValue() + 1) + "");
    }

    @KvoMethodAnnotation(name = "score", sourceClass = PlayerInfo.class, thread = 1)
    public void onScoreUpdate(com.yy.base.event.kvo.b r4) {
        this.h.setText(r4.n(0) + "");
    }

    @KvoMethodAnnotation(name = "state", sourceClass = SeatUser.class, thread = 1)
    public void onStateUpdate(com.yy.base.event.kvo.b r4) {
        int r5 = ((Integer) r4.n(0)).intValue();
        this.d.setVisibility(8);
        this.i.setVisibility(4);
        if (r5 != 4) goto L6;
        this.d.setVisibility(0);
        return;
    L6:
        if (r5 != 2) goto L9;
        this.i.setClearsAfterStop(true);
        this.i.setVisibility(0);
        DyResLoader r6 = DyResLoader.a;
        SVGAImageView r0 = this.i;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.channel.plugins.micup.a.j;
        com.yy.framework.core.ui.svga.a r2 = new a(this);
    L8:
        r6.k(r0, r1, r2);
        return;
    L9:
        if (r5 != 1) goto L13;
        this.i.setClearsAfterStop(false);
        this.i.setVisibility(0);
        r6 = DyResLoader.a;
        r0 = this.i;
        r1 = com.yy.hiyo.channel.plugins.micup.a.k;
        r2 = new b(this);
        goto L8
    }

    @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class, thread = 1)
    public void onUserAvatar(com.yy.base.event.kvo.b r3) {
        com.yy.base.imageloader.g.Q(this.c, (String) r3.n(""));
    }

    void u(SeatUser r3) {
        if (r3 != null) goto L4;
    L8:
        com.yy.base.logger.m.d("VH", "seatUser input error:%s", new Object[]{r3});
        return;
    L4:
        if (r3.playerInfo == null) goto L8;
        x();
        this.b = r3;
        this.j.d(r3.userInfoKS);
        this.j.d(r3);
        this.j.d(r3.playerInfo);
    }

    public RecycleImageView v() {
        return this.c;
    }

    public SeatUser w() {
        return this.b;
    }

    public void x() {
        if (this.b == null) goto L6;
        this.j.a();
        return;
    }
}
