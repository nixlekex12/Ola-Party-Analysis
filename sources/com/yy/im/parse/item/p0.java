package com.yy.im.parse.item;

import android.os.Bundle;
import android.os.Message;
import android.text.Spannable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.notify.NotifyPushToastInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class p0 extends com.yy.im.parse.a {
    private static final int e = 0;
    private com.yy.im.parse.b a;
    private String b;
    private String c;
    private CharSequence d;

    class a implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.bean.d a;
        final /* synthetic */ long b;
        final /* synthetic */ com.yy.hiyo.im.base.data.f c;
        final /* synthetic */ p0 d;

        a(p0 r1, com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, long r3, com.yy.hiyo.im.base.data.f r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        public void a(GiftItemInfo r5) {
            if (this.a.f() >= 100) goto L5;
        L9:
            ImMessageDBBean r6 = this.c.a();
            if (r6 == null) goto L13;
            r6.setReserve1(p0.d(this.d, this.a));
            p0.b(this.d).b(r6);
            return;
        L13:
            return;
        L5:
            if (this.b == com.yy.appbase.account.b.n()) goto L9;
            long r0 = ((com.yy.hiyo.im.r) p0.b(this.d).getServiceManager().U(com.yy.hiyo.im.r.class)).Sh();
            long r2 = this.b;
            if (r0 == r2) goto L9;
            p0.c(this.d, this.a, r2);
            goto L9
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, String r2) {
        }
    }

    class b implements Runnable {
        final /* synthetic */ ImMessageDBBean a;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.bean.d b;
        final /* synthetic */ p0 c;

        b(p0 r1, ImMessageDBBean r2, com.yy.hiyo.wallet.base.revenue.gift.bean.d r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.f, this.a));
            com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.a, this.a));
            ((com.yy.hiyo.wallet.base.k) p0.b(this.c).getServiceManager().U(com.yy.hiyo.wallet.base.k.class)).Up(this.b);
        }
    }

    class c implements com.yy.appbase.service.callback.a0 {
        final /* synthetic */ long a;
        final /* synthetic */ p0 b;

        c(p0 r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r7, List<UserInfoKS> r8) {
            if (com.yy.base.utils.r.f(r8) == false) goto L5;
            return;
        L5:
            UserInfoKS r9 = r8.get(0);
            if (r9 != null) goto L8;
            return;
        L8:
            p0.f(this.b, r9.avatar);
            p0.h(this.b, r9.nick);
            if (TextUtils.isEmpty(p0.i(this.b)) == true) goto L12;
            p0 r0 = this.b;
            p0.k(r0, this.a, p0.e(r0), p0.g(this.b), p0.i(this.b));
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    class d implements com.yy.base.callback.a<Spannable> {
        final /* synthetic */ long a;
        final /* synthetic */ p0 b;

        d(p0 r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(Spannable r7) {
            p0.j(this.b, r7);
            if (TextUtils.isEmpty(p0.g(this.b)) == true) goto L6;
            p0 r0 = this.b;
            p0.k(r0, this.a, p0.e(r0), p0.g(this.b), p0.i(this.b));
            return;
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Spannable r1) {
            a(r1);
        }
    }

    static {
        e = com.yy.base.utils.w0.d(25.0f);
    }

    public p0(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    static /* synthetic */ com.yy.im.parse.b b(p0 r0) {
        return r0.a;
    }

    static /* synthetic */ void c(p0 r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, long r2) {
        r0.p(r1, r2);
    }

    static /* synthetic */ String d(p0 r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
        return r0.n(r1);
    }

    static /* synthetic */ String e(p0 r0) {
        return r0.c;
    }

    static /* synthetic */ String f(p0 r0, String r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ String g(p0 r0) {
        return r0.b;
    }

    static /* synthetic */ String h(p0 r0, String r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ CharSequence i(p0 r0) {
        return r0.d;
    }

    static /* synthetic */ CharSequence j(p0 r0, CharSequence r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ void k(p0 r0, long r1, String r3, String r4, CharSequence r5) {
        r0.o(r1, r3, r4, r5);
    }

    private void l(ImMessageDBBean r3) {
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) this.a.getServiceManager().U(com.yy.appbase.service.o.class)).Pk(ImMessageDBBean.class);
        if (r0 == null) goto L6;
        r0.U(r3, true);
        return;
    }

    private void m(com.yy.hiyo.wallet.base.revenue.gift.bean.d r13, long r14) {
        String r0 = n(r13);
        IChainSpan r5 = ChainSpan.L().w(com.yy.base.utils.x0.l(R.string.summary_im_send_gift, new Object[]{String.valueOf(r13.h().c())}), new Object[]{com.yy.weight.span.f.d().e(13).c(-16777216).b()});
        String r7 = r0 + com.yy.base.utils.x1.s(75);
        int r9 = e;
        r5.b("[gift]", r7, r9, r9, R.drawable.im_user_avatar_place_holder, com.yy.weight.span.c.f()).y(new d(this, r14)).build();
    }

    private String n(com.yy.hiyo.wallet.base.revenue.gift.bean.d r4) {
        if (r4 != null) goto L5;
    L7:
        String r1 = "";
    L8:
        if (r4 != null) goto L11;
        return "";
    L11:
        if (TextUtils.isEmpty(r1) == true) goto L14;
        return r1;
    L14:
        if (r4.p() == null) goto L18;
        return r4.p().getStaticIcon();
    L18:
        if (r4.e() != null) goto L20;
        return "";
    L20:
        return r4.e().e;
    L5:
        if (r4.e() == null) goto L7;
        r1 = r4.p().getGradeIcon(String.valueOf(r4.e().j));
        goto L8
    }

    private void o(long r4, String r6, String r7, CharSequence r8) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.MSG_SHOW_NOTIFY_TOAST;
        NotifyPushToastInfo r1 = new NotifyPushToastInfo();
        r1.addShieldWindow(new int[]{101, LocationRequest.PRIORITY_NO_POWER, 109, 115, 103, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY});
        r1.setJumpType(2);
        r1.setPushType(2);
        r1.setTargetUid(r4);
        r1.setImgUrl(r6);
        r1.setPushTittle(r7);
        r1.setPushContent(r8);
        r1.setButtonText(com.yy.base.utils.x0.k(R.string.btn_im_send_gift_float_btn_text));
        r1.setExtraString1("im_gift");
        Bundle r5 = new Bundle();
        r5.putSerializable("base_toast_info_type", r1);
        r0.setData(r5);
        com.yy.framework.core.v.r().v(r0);
        this.d = null;
        this.b = null;
    }

    private void p(com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, long r3) {
        this.b = null;
        this.d = null;
        m(r2, r3);
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r3, new c(this, r3));
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r17) {
        com.yy.base.logger.m.o();
        if (com.yy.hiyo.wallet.base.revenue.gift.c.e() == true) goto L6;
        com.yy.base.logger.m.l("IImMsgParse", "MsgInnerImGift boss config switch is close", new Object[0]);
        return null;
    L6:
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r9 = ((com.yy.hiyo.wallet.base.k) this.a.getServiceManager().U(com.yy.hiyo.wallet.base.k.class)).RD(r17.d());
        if (r9 != null) goto L10;
        com.yy.base.logger.m.d("IImMsgParse", "parseMsg parse gift bro result is null", new Object[0]);
        return null;
    L10:
        com.yy.hiyo.im.base.data.f r10 = com.yy.hiyo.im.base.data.f.F();
        long r11 = r17.b();
        long r13 = r9.h().g();
        ((com.yy.hiyo.wallet.base.k) this.a.getServiceManager().U(com.yy.hiyo.wallet.base.k.class)).K6(r9.r(), new a(this, r9, r11, r10));
        long r0 = r17.l();
        r10.z0(r0).j(r0).k(r17.d()).D(com.yy.base.utils.p1.P(r17.m())).m(r9).E(27).l(11).E0(0).K0(r11).I0(r13).J0(r9.h().f()).g0(String.valueOf(r9.h().c())).S(false);
        if (r11 != com.yy.appbase.account.b.n()) goto L14;
        r10.y0(true).S(true);
        r10.B0(com.yy.hiyo.im.v.e(com.yy.appbase.account.b.n(), r13));
        ImMessageDBBean r1 = r10.g();
        l(r1);
        com.yy.base.taskexecutor.u.W(new b(this, r1, r9));
        return null;
    L14:
        r10.B0(r17.n());
        return r10;
    }
}
