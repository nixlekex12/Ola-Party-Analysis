package com.yy.hiyo.share.sharetype;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.honor.HonorInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.g0;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes9.dex */
public class t extends g {
    private static final String o = null;
    private static final int p = 0;
    private Context k;
    private int l;
    private String m;
    private String n;

    class a implements com.yy.appbase.service.callback.r {
        final /* synthetic */ t a;

        a(t r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.r
        public void a() {
            com.yy.base.logger.m.l("ProfileCardDataModel", "get latest honor onError OnLatestHonorError", new Object[0]);
            t.r(this.a, -1);
            t.s(this.a, "");
            t.t(this.a, "");
            t.u(this.a);
        }

        @Override // com.yy.appbase.service.callback.r
        public void i(HonorInfo r6) {
            com.yy.base.logger.m.l("ProfileCardDataModel", "get latest honor success", new Object[0]);
            if (r6 != null) goto L7;
            t.r(this.a, -1);
            t.s(this.a, "");
            t.t(this.a, "");
        L5:
            t.u(this.a);
            return;
        L7:
            com.yy.base.logger.m.l("ProfileCardDataModel", "get latest honor success：" + r6.getId(), new Object[0]);
            t.r(this.a, (int) r6.getId());
            t.s(this.a, r6.getName());
            t.t(this.a, r6.getSicon());
            goto L5
        }
    }

    class b implements Runnable {
        final /* synthetic */ t a;

        b(t r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("ProfileCardDataModel", "start load image", new Object[0]);
            t.v(this.a);
        }
    }

    class c implements n {
        final /* synthetic */ t a;

        c(t r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.sharetype.n
        public void a(String r4) {
            com.yy.base.logger.m.l("ProfileCardDataModel", "image save path: %s", new Object[]{r4});
            t r0 = this.a;
            r0.e = r4;
            r0.p();
        }
    }

    static {
        o = SystemUtils.g();
        p = UriProvider.q0();
    }

    public t(UserInfoKS r1, com.yy.appbase.service.c0 r2, com.yy.framework.core.ui.dialog.frame.h r3) {
        super(r1, r2, r3);
    }

    private String A(int r8, String r9) {
        UserInfoKS r0 = this.b;
        long r1 = 0;
        if (r0 != null) goto L5;
    L7:
        String r2 = "";
        long r3 = 0;
    L9:
        return y() + "/a/profilecardlanding/index.html?uid=" + r1 + "&vid=" + r3 + "&medalid=" + r8 + "&medalUrl=" + t1.c(this.n) + "&medalName=" + t1.c(r9) + "&bgImg=" + t1.c(this.f) + "&nick=" + t1.c(D(r2)) + "&lang=" + o + "&fromPage=" + this.h + "&h=" + p;
    L5:
        if (TextUtils.isEmpty(r0.nick) == true) goto L7;
        UserInfoKS r4 = this.b;
        r1 = r4.uid;
        r3 = r4.vid;
        r2 = r4.nick;
        goto L9
    }

    private String B(int r2) {
        if (r2 == 7) goto L5;
        int r3 = R.string.tip_meet_me_in_hago;
    L8:
        return x0.k(r3);
    L5:
        if (p1.k(this.h, "playwithfriend") == false) goto L9;
        r3 = R.string.share_play_with_friend_second_content;
        goto L8
    L9:
        r3 = R.string.share_personal_profile_second_content;
        goto L8
    }

    private String C(int r4) {
        if (r4 != 7) goto L11;
        if (p1.k(this.h, "playwithfriend") == false) goto L9;
        return x0.k(R.string.share_play_with_friend_main_content);
    L9:
        return x0.k(R.string.share_personal_profile_main_content);
    L11:
        return x0.l(R.string.short_summary_nickname_suffix, new Object[]{this.b.nick});
    }

    private String D(String r4) {
        if (r4.length() > 10) goto L5;
        return r4;
    L5:
        return r4.substring(0, 10) + "...";
    }

    static /* synthetic */ int r(t r0, int r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ String s(t r0, String r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ String t(t r0, String r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ void u(t r0) {
        r0.x();
    }

    static /* synthetic */ void v(t r0) {
        r0.w();
    }

    private void w() {
        u r0 = new u(this.k, this.j, this.h);
        r0.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        r0.layout(0, 0, r0.getMeasuredWidth(), r0.getMeasuredHeight());
        UserInfoKS r2 = this.b;
        r0.y3(r2.avatar, r2.nick, r2.vid, r2.sex, i(false), h(false), new c(this));
    }

    private void x() {
        com.yy.base.taskexecutor.u.W(new b(this));
    }

    private String y() {
        EnvSettingType r0 = com.yy.appbase.envsetting.a.j().h();
        String r2 = "https://www.olaparty.com";
        if (r0 == EnvSettingType.Product) goto L9;
        if (r0 != EnvSettingType.Test) goto L9;
        r2 = "https://test.olaparty.com";
    L9:
        return t1.j(r2);
    }

    private void z() {
        ((g0) this.c.U(g0.class)).an(com.yy.appbase.account.b.n(), new a(this));
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String h(boolean r2) {
        String r0 = B(this.j);
        if (r2 == true) goto L5;
        return r0;
    L5:
        return q(r0);
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String i(boolean r2) {
        String r0 = C(this.j);
        if (r2 == true) goto L5;
        return r0;
    L5:
        return q(r0);
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String j() {
        return A(this.l, this.m);
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected void n(Context r1) {
        this.k = r1;
        z();
    }
}
