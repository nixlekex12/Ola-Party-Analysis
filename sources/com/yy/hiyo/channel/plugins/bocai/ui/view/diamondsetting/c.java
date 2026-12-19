package com.yy.hiyo.channel.plugins.bocai.ui.view.diamondsetting;

import android.widget.RelativeLayout;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.l;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    class a implements com.yy.hiyo.channel.plugins.bocai.ui.view.diamondsetting.b.InterfaceC1559b {
        final /* synthetic */ DefaultWindow a;
        final /* synthetic */ l b;
        final /* synthetic */ d c;
        final /* synthetic */ c d;

        a(c r1, DefaultWindow r2, l r3, d r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.diamondsetting.b.InterfaceC1559b
        public void a(com.yy.hiyo.channel.plugins.bocai.data.bean.d r4) {
            this.a.getPanelLayer().jc(this.b, true);
            com.yy.base.featurelog.d.b("FTWealth", "onSelect:%s", new Object[]{r4});
            d r0 = this.c;
            if (r0 == null) goto L6;
            r0.a(r4);
            return;
        }
    }

    class b extends l.f {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(l r1) {
        }
    }

    public c() {
    }

    public void a(DefaultWindow r5, List<com.yy.hiyo.channel.plugins.bocai.data.bean.d> r6, d r7) {
        if (r5 != null) goto L5;
        com.yy.base.featurelog.d.b("FTWealth", "DiamondSettingViewManager show page null", new Object[0]);
        return;
    L5:
        l r0 = new l(r5.getContext());
        com.yy.hiyo.channel.plugins.bocai.ui.view.diamondsetting.b r1 = new com.yy.hiyo.channel.plugins.bocai.ui.view.diamondsetting.b(r5.getContext(), new a(this, r5, r0, r7));
        r1.setData(r6);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-1, -2);
        r8.addRule(12);
        r0.setShowAnim(r0.createBottomShowAnimation());
        r0.setHideAnim(r0.createBottomHideAnimation());
        r0.setContent(r1, r8);
        r0.setListener(new b(this));
        r5.getPanelLayer().xc(r0, true);
    }
}
