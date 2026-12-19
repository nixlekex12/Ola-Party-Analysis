package com.yy.hiyo.channel.plugins.micup.share;

import android.content.Context;
import android.view.View;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.channel.plugins.micup.share.view.PlayerShareCardView;
import com.yy.hiyo.share.base.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class e extends com.yy.hiyo.share.base.viewprovider.a {
    private PlayerShareCardView g;
    private UserInfoKS h;
    private com.yy.hiyo.channel.plugins.micup.bean.d i;

    class a implements s {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.base.s
        public void a() {
            e.z(this.a, this);
        }
    }

    public e(@NotNull Context r1) {
        super(r1);
    }

    static /* synthetic */ void z(e r0, Object r1) {
        r0.s(r1);
    }

    public void A(UserInfoKS r1) {
        this.h = r1;
        w();
    }

    public void B(com.yy.hiyo.channel.plugins.micup.bean.d r1) {
        this.i = r1;
        w();
    }

    @Override // com.yy.hiyo.share.base.viewprovider.a
    protected View n() {
        PlayerShareCardView r0 = new PlayerShareCardView(o());
        this.g = r0;
        return r0;
    }

    @Override // com.yy.hiyo.share.base.viewprovider.a
    protected int p() {
        return 314;
    }

    @Override // com.yy.hiyo.share.base.viewprovider.a
    protected int q() {
        return 600;
    }

    @Override // com.yy.hiyo.share.base.viewprovider.a
    protected void r() {
        if (this.h == null) goto L5;
        a r0 = new a(this);
        u(r0);
        this.g.T(this.h, r0);
    L5:
        com.yy.hiyo.channel.plugins.micup.bean.d r1 = this.i;
        if (r1 == null) goto L9;
        this.g.setResultData(r1);
        return;
    }
}
