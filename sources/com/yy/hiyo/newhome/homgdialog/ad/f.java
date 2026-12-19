package com.yy.hiyo.newhome.homgdialog.ad;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.newhome.v5.GameListTopUserInfoData;
import net.ihago.rec.srv.home.PopupInfo;

/* JADX INFO: loaded from: classes8.dex */
public class f extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {
    private RecycleImageView a;
    private SVGAImageView b;
    private View c;
    private PopupInfo d;
    private b f;
    private View g;
    private boolean h;

    class a extends com.yy.appbase.callback.f {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ GameListTopUserInfoData b;
        final /* synthetic */ f c;

        a(f r1, GameInfo r2, GameListTopUserInfoData r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            super.onAnimationEnd(r3);
            if (this.a.getIconUrl().isEmpty() == false) goto L5;
            GameListTopUserInfoData r4 = this.b;
            String r0 = this.a.getImIconUrl();
        L6:
            r4.setGameIcon(r0);
            com.yy.base.logger.m.l("AdDialog", "startDismissAnim getImIconUrl %s, getIconUrl %s", new Object[]{this.a.getImIconUrl(), this.a.getIconUrl()});
            this.b.setGameId(this.a.gid);
            this.b.notifyGameIconChange();
            f.v(this.c);
            return;
        L5:
            r4 = this.b;
            r0 = this.a.getIconUrl();
            goto L6
        }
    }

    interface b {
        boolean a();

        void b(PopupInfo r1);
    }

    public f(Context r2, PopupInfo r3, b r4) {
        super(r2, R.style.Dialog_Trans_Fullscreen);
        this.d = r3;
        this.f = r4;
        z(this);
    }

    private /* synthetic */ void B(Dialog r1, View r2) {
        this.h = true;
        r1.dismiss();
        b r3 = this.f;
        if (r3 == null) goto L6;
        r3.b(this.d);
        return;
    }

    private static /* synthetic */ void C(Dialog r0, View r1) {
        r0.dismiss();
    }

    private /* synthetic */ void D(String r4, String r5) {
        com.yy.base.logger.m.l("AdDialog", "onFetch path: %s", new Object[]{r5});
        PopupInfo r0 = this.d;
        if (TextUtils.isEmpty(r5) == true) goto L6;
        r4 = r5;
    L6:
        E(r0, r4);
    }

    private void E(PopupInfo r7, String r8) {
        com.yy.base.logger.m.l("AdDialog", "setCover path: %s, item: %s", new Object[]{r8, r7});
        if (r7.type.intValue() != 3) goto L6;
        this.a.setVisibility(8);
        this.b.setVisibility(0);
        com.yy.framework.core.ui.svga.i.m(this.b, r8, true);
        return;
    L6:
        if (r7.type.intValue() != 2) goto L8;
        this.a.setVisibility(0);
        this.b.setVisibility(8);
        com.yy.base.imageloader.g.s0(this.a, r8).g(true).d(true).m();
        return;
    L8:
        this.a.setVisibility(0);
        this.b.setVisibility(8);
        com.yy.base.imageloader.g.S(this.a, r8, 275, 340);
    }

    private boolean F(View r6, Dialog r7) {
        com.yy.hiyo.newhome.v5.a r8 = (com.yy.hiyo.newhome.v5.a) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.a.class);
        if (this.h == false) goto L5;
    L22:
        return false;
    L5:
        if (this.f.a() == false) goto L22;
        if (TextUtils.isEmpty(this.d.game_id) == true) goto L22;
        if (r8 == null) goto L22;
        if (this.d == null) goto L22;
        GameListTopUserInfoData r0 = r8.aE();
        com.yy.hiyo.newhome.v5.a.InterfaceC2203a r9 = r8.MB();
        if (r9 == null) goto L14;
        Point r10 = r9.getTopViewLocation();
    L15:
        GameInfo r2 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(this.d.game_id);
        if (r10 == null) goto L22;
        if (r2 == null) goto L22;
        int r3 = r10.y;
        if (r3 <= 0) goto L22;
        AnimatorSet r11 = g.a.a(r6, r10.x, r3);
        r11.addListener(new a(this, r2, r0));
        r6.setBackgroundColor(0);
        this.c.setVisibility(4);
        r11.start();
        return true;
    L14:
        r10 = null;
        goto L15
    }

    public static /* synthetic */ void p(f r0, String r1, String r2) {
        r0.D(r1, r2);
    }

    public static /* synthetic */ void r(Dialog r0, View r1) {
        C(r0, r1);
    }

    public static /* synthetic */ void s(f r0, Dialog r1, View r2) {
        r0.B(r1, r2);
    }

    static /* synthetic */ void v(f r0) {
        super.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (F(this.g, this) == true) goto L6;
        super.dismiss();
        return;
    }

    public void z(final Dialog r11) {
        View r0 = View.inflate(r11.getContext(), R.layout.layout_home_ad_dialog, null);
        this.g = r0;
        r11.setContentView(r0, new ViewGroup.LayoutParams(-1, -1));
        this.a = (RecycleImageView) r11.findViewById(R.id.riv_cover);
        this.c = r11.findViewById(R.id.iv_close);
        this.b = (SVGAImageView) r11.findViewById(R.id.cover_svga);
        this.a.l(false);
        this.c.setVisibility(0);
        this.g.setBackgroundColor(Color.parseColor("#4d000000"));
        View.OnClickListener r1 = new c(this, r11);
        this.a.setOnClickListener(r1);
        this.b.setOnClickListener(r1);
        View.OnClickListener r2 = new d(r11);
        setCanceledOnTouchOutside(true);
        this.g.setOnClickListener(r2);
        this.c.setOnClickListener(r2);
        r11.setCancelable(true);
        PopupInfo r12 = this.d;
        final String r3 = r12.icon_url;
        com.yy.base.logger.m.l("AdDialog", "show item: %s", new Object[]{r12});
        ResPersistUtils.d(ResPersistUtils.Dir.HOME_AD, new com.yy.appbase.resource.file.e(r3, "", null, -1, null), new e(this, r3));
    }
}
