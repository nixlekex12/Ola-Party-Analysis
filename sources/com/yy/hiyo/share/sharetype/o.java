package com.yy.hiyo.share.sharetype;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class o extends g {

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ Context b;
        final /* synthetic */ o c;

        a(o r1, String r2, Context r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            o.r(this.c, this.a, this.b);
        }
    }

    class b implements n {
        final /* synthetic */ o a;

        b(o r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.sharetype.n
        public void a(String r4) {
            com.yy.base.featurelog.d.b("FTSHAREDrawerInvite", "image save path: %s", new Object[]{r4});
            o r0 = this.a;
            r0.e = r4;
            r0.p();
        }
    }

    public o(UserInfoKS r1, com.yy.appbase.service.c0 r2, com.yy.framework.core.ui.dialog.frame.h r3) {
        super(r1, r2, r3);
    }

    static /* synthetic */ void r(o r0, String r1, Context r2) {
        r0.t(r1, r2);
    }

    private void s(Context r4) {
        com.yy.appbase.service.c0 r1 = this.c;
        if (r1 != null) goto L5;
    L9:
        u("", r4);
        return;
    L5:
        if (r1.U(com.yy.hiyo.share.base.c.class) == null) goto L9;
        Map<String, String> r0 = ((com.yy.hiyo.share.base.c) this.c.U(com.yy.hiyo.share.base.c.class)).Bz("drawer_invite_friend");
        if (com.yy.base.utils.r.g(r0) == true) goto L9;
        u(r0.get("share_card_bg"), r4);
    }

    private void t(String r11, Context r12) {
        p r0 = new p(r12, this.j);
        r0.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        r0.layout(0, 0, r0.getMeasuredWidth(), r0.getMeasuredHeight());
        UserInfoKS r1 = this.b;
        r0.C3(r11, r1.avatar, r1.nick, r1.vid, r1.sex, i(false), h(false), new b(this));
    }

    private void u(String r2, Context r3) {
        com.yy.base.taskexecutor.u.W(new a(this, r2, r3));
    }

    private String v() {
        EnvSettingType r0 = com.yy.appbase.envsetting.a.j().h();
        String r2 = "https://www.olaparty.com";
        if (r0 == EnvSettingType.Product) goto L9;
        if (r0 != EnvSettingType.Test) goto L9;
        r2 = "https://test.olaparty.com";
    L9:
        return t1.j(r2);
    }

    private String w(int r2) {
        if (r2 != 7) goto L7;
        int r3 = R.string.share_invite_friend_second_content;
    L6:
        return x0.k(r3);
    L7:
        r3 = R.string.tip_meet_me_in_hago;
        goto L6
    }

    private String x(int r4) {
        if (r4 != 7) goto L7;
        return x0.k(R.string.share_invite_friend_main_content);
    L7:
        return x0.l(R.string.short_summary_nickname_suffix, new Object[]{this.b.nick});
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String h(boolean r2) {
        String r0 = w(this.j);
        if (r2 == true) goto L5;
        return r0;
    L5:
        return q(r0);
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String i(boolean r2) {
        String r0 = x(this.j);
        if (r2 == true) goto L5;
        return r0;
    L5:
        return q(r0);
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String j() {
        return v() + p1.p("/a/invite-share/blank.html?img=%s&inviteUid=%d&title=%s&desc=%s&h=%d&lang=%s", new Object[]{this.f, Long.valueOf(this.b.uid), i(true), h(true), Integer.valueOf(UriProvider.q0()), SystemUtils.g()});
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected void n(Context r1) {
        s(r1);
    }
}
