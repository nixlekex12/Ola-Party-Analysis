package com.yy.hiyo.bbs.bussiness.family;

import android.view.View;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.service.d1;
import java.util.List;
import net.ihago.channel.srv.mgr.MemberWithStatus;

/* JADX INFO: loaded from: classes6.dex */
public class MyFamilyWindow extends DefaultWindow {
    private s a;

    class a implements d1.f {
        final /* synthetic */ MyFamilyWindow a;

        a(MyFamilyWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(String r1, int r2, String r3, Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(String r1, int r2) {
            if (d.c == true) goto L5;
            return;
        L5:
            if (r2 != d.f) goto L7;
            return;
        L7:
            if (MyFamilyWindow.uc(this.a) == null) goto L12;
            d.f = r2;
            MyFamilyWindow.uc(this.a).refresh();
            return;
        }
    }

    public MyFamilyWindow(com.yy.hiyo.mvp.base.h r3, g0 r4, int r5) {
        super(r3.getContext(), r4, "MyFamily");
        this.a = new s(r3, r5);
        getBarLayer().addView(this.a);
    }

    static /* synthetic */ s uc(MyFamilyWindow r0) {
        return r0.a;
    }

    public void destroy() {
        s r0 = this.a;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return super.getNeedOffsetView();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return false;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        com.yy.base.logger.m.l("MyFamilyWindow", "onHidden", new Object[0]);
        com.yy.framework.core.v.r().e(com.yy.appbase.a.C0726a.p, Boolean.FALSE);
        d.c = false;
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        com.yy.base.logger.m.l("MyFamilyWindow", "onShow", new Object[0]);
        com.yy.framework.core.v.r().e(com.yy.appbase.a.C0726a.p, Boolean.TRUE);
        d.c = true;
        refresh();
    }

    public void refresh() {
        ChannelDetailInfo r0 = d.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.baseInfo == null) goto L10;
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(d.d.baseInfo.gid).t3().wd(new a(this));
        return;
    }

    public boolean wc() {
        s r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.w0() == false) goto L7;
        return true;
    }

    public void xc(@Nullable List<MemberWithStatus> r2, int r3) {
        s r0 = this.a;
        if (r0 == null) goto L6;
        r0.x0(r2, r3);
        return;
    }
}
