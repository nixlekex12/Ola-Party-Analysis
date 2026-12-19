package com.yy.hiyo.wallet.prop.gift.ui.freegift;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.ContainerUtils;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.unifyconfig.config.ra;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.webservice.WebEnvSettings;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.ihago.active.api.activity.ActItemGetRes;
import net.ihago.active.api.activity.ECode;
import net.ihago.active.api.activity.FreeGiftGetLimitRes;
import net.ihago.active.api.activity.FreeGiftGetRes;
import net.ihago.active.api.activity.PropOneLimit;
import net.ihago.money.api.pay.FreeGiftConversionNotify;

/* JADX INFO: loaded from: classes9.dex */
public class h implements com.yy.hiyo.wallet.prop.gift.ui.freegift.e, com.yy.hiyo.wallet.prop.gift.ui.freegift.g {
    private Context a;
    private ViewGroup b;
    private com.yy.hiyo.wallet.prop.gift.model.a c;
    private Set<com.yy.hiyo.wallet.prop.gift.ui.freegift.f> d;
    private GiftHandlerParam f;
    private com.yy.hiyo.wallet.prop.handler.i g;
    private Map<String, PropOneLimit> h;
    private com.yy.weight.reddot.a i;
    private Random j;
    private com.yy.hiyo.wallet.base.revenue.gift.d k;
    private l l;
    private boolean m;
    private com.yy.appbase.degrade.b<GiftItemInfo> n;
    private com.yy.hiyo.wallet.prop.gift.ui.freegift.b o;

    class a extends com.yy.appbase.degrade.d<GiftItemInfo> {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public void a() {
            h.d(this.a, true);
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public void b() {
            h.d(this.a, false);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ void g(Object r1) {
            h((GiftItemInfo) r1);
        }

        public void h(GiftItemInfo r2) {
            h.a(this.a, r2);
        }
    }

    class b extends com.yy.hiyo.proto.callback.k<FreeGiftGetLimitRes> {
        final /* synthetic */ h g;

        b(h r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((FreeGiftGetLimitRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((FreeGiftGetLimitRes) r1);
        }

        public void x(@Nullable FreeGiftGetLimitRes r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            if (r4.props.size() <= 0) goto L17;
            Iterator<PropOneLimit> r5 = r4.props.iterator();
        L7:
            if (r5.hasNext() == false) goto L18;
            PropOneLimit r0 = r5.next();
            String r1 = String.valueOf(r0.prop_id);
            if (h.f(this.g) == null) goto L7;
            h.f(this.g).put(r1, r0);
            goto L7
        L18:
            return;
        }
    }

    class c extends com.yy.hiyo.proto.callback.k<FreeGiftGetRes> {
        final /* synthetic */ GiftItemInfo g;
        final /* synthetic */ h h;

        class a implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
            final /* synthetic */ FreeGiftGetRes a;
            final /* synthetic */ c b;

            a(c r1, FreeGiftGetRes r2) {
                this.b = r1;
                this.a = r2;
            }

            public void a(GiftItemInfo r3) {
                if (r3 == null) goto L5;
                h.k(this.b.h, this.a, r3);
                return;
            }

            @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
            public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
                a(r1);
            }

            @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
            public void onFailed(int r1, String r2) {
            }
        }

        c(h r1, GiftItemInfo r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((FreeGiftGetRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r1, int r2) {
            super.u(r1, r2);
            if (com.yy.base.utils.network.g.N(h.m(this.h)) == true) goto L6;
            com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((FreeGiftGetRes) r1);
        }

        public void x(@Nullable FreeGiftGetRes r5) {
            int r0 = 1;
            if (r5 != null) goto L5;
        L8:
            r0 = 2;
        L9:
            com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", h.j(this.h).getRoomId()).p("function_id", "free_gift_result").p("result_type", String.valueOf(r0)).p("gift_uid", String.valueOf(this.g.getPropsId()));
            if (com.yy.base.env.l.v0() == false) goto L12;
            String r1 = "1";
        L13:
            com.yy.yylite.commonbase.hiido.i.O(r6.p("mode_key", r1));
            return;
        L12:
            r1 = "2";
            goto L13
        L5:
            if (r5.err.__isDefaultInstance() == false) goto L7;
            m.l("FreeGiftPresenter", "collect one gift : %s", new Object[]{r5});
            h.g(this.h, r.p(r5.prop_id), r.p(r5.add_count));
            h.h(this.h, r.p(r5.prop_id), r.p(r5.add_count));
            h.i(this.h).a(r5.prop_id.intValue(), r.p(r5.add_count));
            h.i(this.h).c(r5.prop_id.intValue(), r.p(r5.add_count));
            goto L9
        L7:
            ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).qM(r5.prop_id.intValue(), h.j(this.h).getChannelId(), new a(this, r5));
            goto L8
        }
    }

    class d extends com.yy.hiyo.proto.callback.k<ActItemGetRes> {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.bean.a g;
        final /* synthetic */ h h;

        d(h r1, com.yy.hiyo.wallet.base.revenue.gift.bean.a r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            x((ActItemGetRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r1, int r2) {
            super.u(r1, r2);
            if (com.yy.base.utils.network.g.N(h.m(this.h)) == true) goto L6;
            com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(@Nullable AndroidMessage r1) {
            x((ActItemGetRes) r1);
        }

        public void x(@Nullable ActItemGetRes r9) {
            super.v(r9);
            if (h.o(this.h) != null) goto L5;
            return;
        L5:
            int r0 = 2;
            if (r9 != null) goto L8;
        L18:
            String r1 = "2";
            if (this.g.b() <= 0) goto L23;
            com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", h.j(this.h).getRoomId()).p("function_id", "act_gift_click").p("result_type", "1").p("active_id", String.valueOf(this.g.d()));
            if (com.yy.base.env.l.v0() == true) goto L25;
        L26:
            com.yy.yylite.commonbase.hiido.i.O(r10.p("mode_key", r1));
            return;
        L25:
            r1 = "1";
            goto L26
        L23:
            r10 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", h.j(this.h).getRoomId()).p("function_id", "free_gift_result").p("result_type", String.valueOf(r0)).p("gift_uid", String.valueOf(this.g.d()));
            if (com.yy.base.env.l.v0() == false) goto L26;
        L8:
            if (r9.err.__isDefaultInstance() == false) goto L11;
            h.c(this.h, this.g);
            r0 = 1;
            h.o(this.h).U2(this.g);
            goto L18
        L11:
            if (this.g.b() <= 0) goto L14;
            h.o(this.h).C7();
        L14:
            if (r9.err.code.longValue() != ECode.EItemNotFound.getValue()) goto L16;
        L17:
            ToastUtils.q(h.m(this.h), x0.k(R.string.tips_enough_gift), 0);
            goto L18
        L16:
            if (r9.err.code.longValue() != ECode.EItemExceededLimit.getValue()) goto L18;
            goto L17
        }
    }

    class e implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> {
        final /* synthetic */ GiftItemInfo a;
        final /* synthetic */ PropOneLimit b;
        final /* synthetic */ h c;

        e(h r1, GiftItemInfo r2, PropOneLimit r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(List<GiftItemInfo> r5) {
            if (r.f(r5) == true) goto L13;
            boolean r0 = false;
            Iterator<GiftItemInfo> r6 = r5.iterator();
        L6:
            if (r6.hasNext() == false) goto L12;
            GiftItemInfo r1 = r6.next();
            if (r1.getPropsId() != this.a.getPropsId()) goto L6;
            r0 = true;
            if (r1.getCount() > this.b.current_limit.intValue()) goto L12;
            h.e(this.c, this.a);
        L12:
            if (r0 == false) goto L13;
            return;
        L13:
            h.e(this.c, this.a);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, String r2) {
            h.e(this.c, this.a);
        }
    }

    class f implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ int a;
        final /* synthetic */ h b;

        f(h r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(GiftItemInfo r5) {
            if (r5 == null) goto L5;
            h.j(this.b).getBehavior().E(String.format(x0.k(R.string.tips_reach_gift_daily_count_limit), new Object[]{Integer.valueOf(this.a), r5.getName()}));
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, String r2) {
        }
    }

    class g implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ int a;
        final /* synthetic */ h b;

        g(h r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(GiftItemInfo r4) {
            if (r4 == null) goto L5;
            h.j(this.b).getBehavior().E(String.format(x0.k(R.string.tips_reach_gift_total_count_limit), new Object[]{r4.getName(), Integer.valueOf(this.a)}));
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, String r2) {
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.ui.freegift.h$h, reason: collision with other inner class name */
    class C2530h implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ h c;

        C2530h(h r1, int r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(GiftItemInfo r5) {
            if (r5 == null) goto L5;
            h.j(this.c).getBehavior().E(String.format(x0.k(R.string.tips_after_receive), new Object[]{Integer.valueOf(this.a), r5.getName(), r5.getName(), Integer.valueOf(this.b)}));
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, String r2) {
        }
    }

    public h(ViewGroup r2, GiftHandlerParam r3, com.yy.hiyo.wallet.prop.handler.i r4, com.yy.hiyo.wallet.base.revenue.gift.d r5) {
        this.m = true;
        this.a = r2.getContext();
        this.c = new com.yy.hiyo.wallet.prop.gift.model.a();
        this.d = new HashSet();
        this.h = new HashMap();
        this.f = r3;
        this.g = r4;
        this.i = new com.yy.weight.reddot.d();
        this.j = new Random();
        this.k = r5;
        this.l = new com.yy.hiyo.wallet.prop.gift.ui.freegift.d(this, this.f);
    }

    private void A(int r4, int r5) {
        int r6 = this.c.i(r4);
        boolean r0 = d1.g("key_show_free_gift_guide" + com.yy.appbase.account.b.n(), true);
        if (r6 > 0) goto L8;
        if (r5 <= 0) goto L9;
        if (r0 == false) goto L10;
        this.i.setVisible(true);
        this.f.getBehavior().x(this.i);
        return;
    L10:
        return;
    L9:
        return;
    }

    private void B(int r7, int r8) {
        int r0 = this.c.i(r7);
        int r1 = r0 + r8;
        A(r7, r8);
        Map<String, PropOneLimit> r9 = this.h;
        if (r9 == null) goto L12;
        PropOneLimit r10 = r9.get(String.valueOf(r7));
        if (r10 != null) goto L7;
        return;
    L7:
        if (r0 < r10.max_cnt_limit.longValue()) goto L9;
        return;
    L9:
        if (r1 < r10.max_cnt_limit.longValue()) goto L15;
        I(r7, r10.max_cnt_limit.intValue());
        return;
    L15:
        return;
    }

    private void C(GiftItemInfo r4) {
        if (r4 == null) goto L23;
        Set<com.yy.hiyo.wallet.prop.gift.ui.freegift.f> r0 = this.d;
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.b != null) goto L9;
        return;
    L9:
        if (this.m == true) goto L11;
        return;
    L11:
        com.yy.hiyo.wallet.prop.gift.ui.freegift.f r1 = null;
        if (r0.isEmpty() == false) goto L14;
        r1 = new k(this.b.getContext(), this, this.f.getBehavior().getGiftButtonParam());
    L17:
        r1.setGiftInfo(r4);
        r1.t6(this.b);
        this.c.b(r4.getPropsId());
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", this.f.getRoomId()).p("function_id", "free_gift_show").p("gift_uid", String.valueOf(r4.getPropsId()));
        if (com.yy.base.env.l.v0() == false) goto L20;
        String r2 = "1";
    L21:
        com.yy.yylite.commonbase.hiido.i.O(r5.p("mode_key", r2));
        return;
    L20:
        r2 = "2";
        goto L21
    L14:
        Iterator<com.yy.hiyo.wallet.prop.gift.ui.freegift.f> r3 = this.d.iterator();
        if (r3.hasNext() == false) goto L17;
        r1 = r3.next();
        r3.remove();
        goto L17
    }

    private void D(GiftItemInfo r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.d != null) goto L6;
        return;
    L6:
        if (this.b == null) goto L12;
        E().b(r2);
        return;
    }

    private com.yy.appbase.degrade.b<GiftItemInfo> E() {
        if (this.n != null) goto L6;
        this.n = ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).pd("float_property", new a(this));
    L6:
        return this.n;
    }

    private void G(com.yy.hiyo.wallet.base.revenue.gift.bean.a r5) {
        if (r5 == null) goto L16;
        WebEnvSettings r0 = new WebEnvSettings();
        String r1 = r5.f();
        if (TextUtils.isEmpty(r1) == true) goto L14;
        Uri r6 = Uri.parse(r5.f());
        GiftHandlerParam r2 = this.f;
        if (r2 != null) goto L8;
        String r3 = "";
    L10:
        if (r6.getQueryParameterNames().size() <= 0) goto L12;
        StringBuilder r7 = new StringBuilder();
        r7.append(r1);
        String r4 = ContainerUtils.FIELD_DELIMITER;
    L13:
        r7.append(r4);
        r7.append(UriProvider.e());
        r7.append("&roomId=");
        r7.append(r3);
        r1 = r7.toString();
        goto L14
    L12:
        r7 = new StringBuilder();
        r7.append(r1);
        r4 = "?";
        goto L13
    L8:
        r3 = r2.getRoomId();
    L14:
        r0.url = r1;
        r0.isShowBackBtn = true;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webViewBackgroundColor = 1275068416;
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        ((h0) ServiceManagerProxy.d().U(h0.class)).loadUrl(r0);
        return;
    }

    private void H(int r4, int r5) {
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).qM(this.f.getChannelId(), r4, new f(this, r5));
    }

    private void I(int r4, int r5) {
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).qM(this.f.getChannelId(), r4, new g(this, r5));
    }

    private void J(int r4, int r5, int r6) {
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).qM(this.f.getChannelId(), r4, new C2530h(this, r5, r6));
    }

    static /* synthetic */ void a(h r0, GiftItemInfo r1) {
        r0.C(r1);
    }

    static /* synthetic */ void c(h r0, com.yy.hiyo.wallet.base.revenue.gift.bean.a r1) {
        r0.G(r1);
    }

    static /* synthetic */ boolean d(h r0, boolean r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ void e(h r0, GiftItemInfo r1) {
        r0.D(r1);
    }

    static /* synthetic */ Map f(h r0) {
        return r0.h;
    }

    static /* synthetic */ void g(h r0, int r1, int r2) {
        r0.z(r1, r2);
    }

    static /* synthetic */ void h(h r0, int r1, int r2) {
        r0.B(r1, r2);
    }

    static /* synthetic */ com.yy.hiyo.wallet.prop.gift.model.a i(h r0) {
        return r0.c;
    }

    static /* synthetic */ GiftHandlerParam j(h r0) {
        return r0.f;
    }

    static /* synthetic */ void k(h r0, FreeGiftGetRes r1, GiftItemInfo r2) {
        r0.p(r1, r2);
    }

    static /* synthetic */ Context m(h r0) {
        return r0.a;
    }

    static /* synthetic */ l o(h r0) {
        return r0.l;
    }

    private void p(@NonNull FreeGiftGetRes r9, GiftItemInfo r10) {
        if (r9.err.code.longValue() != ECode.EPropNotFound.getValue()) goto L6;
        ToastUtils.q(this.a, x0.k(R.string.tips_enough_gift), 0);
        return;
    L6:
        if (r9.err.code.longValue() != ECode.EExceededLimit.getValue()) goto L13;
        Map<String, PropOneLimit> r0 = this.h;
        if (r0 == null) goto L22;
        PropOneLimit r11 = r0.get(String.valueOf(r9.prop_id));
        if (r11 == null) goto L23;
        String r12 = String.format(x0.k(R.string.tips_reach_gift_daily_count_limit), new Object[]{r11.sameday_cnt_limit, r10.getName()});
    L19:
        ToastUtils.q(this.a, r12, 0);
        return;
    L23:
        return;
    L22:
        return;
    L13:
        if (r9.err.code.longValue() != ECode.EExceededPackLimit.getValue()) goto L24;
        Map<String, PropOneLimit> r1 = this.h;
        if (r1 == null) goto L25;
        PropOneLimit r13 = r1.get(String.valueOf(r9.prop_id));
        if (r13 == null) goto L26;
        r12 = String.format(x0.k(R.string.tips_reach_gift_total_count_limit), new Object[]{r10.getName(), r13.max_cnt_limit});
        goto L19
    L26:
        return;
    L25:
        return;
    }

    private boolean r(com.yy.hiyo.wallet.base.revenue.gift.bean.a r6) {
        if (r6 == null) goto L11;
        int r7 = r6.g();
        m.l("FreeGiftPresenter", "canFloatActivityProperty, rand = %s", new Object[]{Integer.valueOf(r7)});
        if (r7 > 0) goto L7;
        return true;
    L7:
        int r8 = this.j.nextInt(r7);
        m.l("FreeGiftPresenter", "canFloatActivityProperty, result = %s", new Object[]{Integer.valueOf(r8)});
        if (r8 != 0) goto L12;
        return true;
    L12:
        return false;
    L11:
        return false;
    }

    private boolean s(String r11) {
        if (TextUtils.isEmpty(r11) == true) goto L19;
        int r0 = this.c.f(p1.N(r11));
        int r2 = this.c.e(p1.N(r11));
        int r3 = this.c.i(p1.N(r11));
        Map<String, PropOneLimit> r4 = this.h;
        if (r4 != null) goto L7;
        return true;
    L7:
        PropOneLimit r12 = r4.get(r11);
        if (r12 != null) goto L10;
        return true;
    L10:
        if (r0 < r12.sameroom_cnt_limit.longValue()) goto L12;
    L17:
        return false;
    L12:
        if (r2 >= r12.sameday_cnt_limit.longValue()) goto L17;
        if (r3 >= r12.max_cnt_limit.longValue()) goto L17;
        return true;
    L19:
        return false;
    }

    private void z(int r7, int r8) {
        int r0 = this.c.e(r7);
        int r1 = r0 + r8;
        A(r7, r8);
        Map<String, PropOneLimit> r9 = this.h;
        if (r9 == null) goto L12;
        PropOneLimit r10 = r9.get(String.valueOf(r7));
        if (r10 != null) goto L7;
        return;
    L7:
        if (r0 < r10.sameday_cnt_limit.longValue()) goto L9;
        return;
    L9:
        if (r1 < r10.sameday_cnt_limit.longValue()) goto L15;
        H(r7, r10.sameday_cnt_limit.intValue());
        return;
    L15:
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.e
    public void Cd(com.yy.hiyo.wallet.prop.gift.ui.freegift.f r2) {
        if (r2 == null) goto L7;
        Set<com.yy.hiyo.wallet.prop.gift.ui.freegift.f> r0 = this.d;
        if (r0 == null) goto L8;
        r0.add(r2);
        return;
    L8:
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.e
    public void c9(com.yy.hiyo.wallet.prop.gift.ui.freegift.f r9, k.c r10) {
        if (r10 == null) goto L32;
        if (r9 != null) goto L5;
        return;
    L5:
        if (r10.a() == null) goto L36;
        String r2 = "2";
        if (r10.b() != 1) goto L14;
        GiftItemInfo r11 = (GiftItemInfo) r10.a();
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", this.f.getRoomId()).p("function_id", "free_gift_click").p("gift_uid", String.valueOf(r11.getPropsId()));
        if (com.yy.base.env.l.v0() == false) goto L12;
        r2 = "1";
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r12.p("mode_key", r2));
        this.c.o(String.valueOf(r11.getPropsId()), new c(this, r11));
        return;
    L14:
        if (r10.b() != 2) goto L35;
        com.yy.hiyo.wallet.base.revenue.gift.bean.a r13 = (com.yy.hiyo.wallet.base.revenue.gift.bean.a) r10.a();
        if (r13.j() == false) goto L30;
        G(r13);
        l r14 = this.l;
        if (r14 == null) goto L21;
        r14.U2(r13);
    L21:
        if (r13.b() <= 0) goto L25;
        com.yy.yylite.commonbase.hiido.a r15 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", this.f.getRoomId()).p("function_id", "act_gift_click").p("result_type", "1").p("active_id", String.valueOf(r13.d()));
        if (com.yy.base.env.l.v0() == true) goto L27;
    L28:
        com.yy.yylite.commonbase.hiido.i.O(r15.p("mode_key", r2));
        return;
    L27:
        r2 = "1";
        goto L28
    L25:
        r15 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", this.f.getRoomId()).p("function_id", "free_gift_result").p("result_type", "1").p("gift_uid", String.valueOf(r13.d()));
        if (com.yy.base.env.l.v0() == false) goto L28;
    L30:
        this.c.n(r13, new d(this, r13));
        return;
    L35:
        return;
    L36:
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.g
    public PropOneLimit l(int r2) {
        Map<String, PropOneLimit> r0 = this.h;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.get(String.valueOf(r2));
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.g
    public void onDestroy() {
        E().destroy();
        l r0 = this.l;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.d = null;
        this.h = null;
        this.l = null;
        com.yy.hiyo.wallet.prop.gift.ui.freegift.b r1 = this.o;
        if (r1 == null) goto L9;
        r1.f();
        return;
    }

    @Override // com.yy.appbase.basecontract.a
    public void start() {
        this.c.p(this.f.getRoomId(), new b(this));
        if (ra.a("float_property") == true) goto L5;
        return;
    L5:
        if (this.o != null) goto L9;
        com.yy.hiyo.wallet.prop.gift.ui.freegift.b r0 = new com.yy.hiyo.wallet.prop.gift.ui.freegift.b(E(), this.f.getRoomId(), this.f.getAnchorUid());
        this.o = r0;
        r0.k();
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.g
    public void t(ViewGroup r2) {
        this.l.t(r2);
        this.b = r2;
        this.d = new HashSet();
        start();
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.g
    public void u(GiftItemInfo r2, int r3) {
        if (r2 == null) goto L5;
        this.c.j(r2.getPropsId(), r3);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.g
    public void v() {
        this.i.setVisible(false);
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.g
    public void w(com.yy.hiyo.wallet.prop.gift.data.result.a r5) {
        FreeGiftConversionNotify r6 = r5.g();
        m.l("FreeGiftPresenter", "notifyReceivedGift, if reach limit : %s, receive count : %s, convert count : %s", new Object[]{r6.reach_limit, r6.recv_count, r6.conversion_count});
        int r0 = r6.recv_count.intValue();
        int r1 = r6.conversion_count.intValue();
        if (r1 < 1) goto L6;
        z(r6.prop_id.intValue(), r1);
        J(r6.prop_id.intValue(), r0, r1);
        this.c.a(r6.prop_id.intValue(), r1);
        this.c.c(r6.prop_id.intValue(), r1);
        return;
    L6:
        if (r6.reach_limit.booleanValue() == false) goto L12;
        PropOneLimit r2 = this.h.get(String.valueOf(r6.prop_id));
        if (r2 == null) goto L13;
        I(r6.prop_id.intValue(), r2.max_cnt_limit.intValue());
        return;
    L13:
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.g
    public void x(com.yy.hiyo.wallet.prop.gift.data.result.a r5) {
        if (r5 != null) goto L7;
        if (r.f(r5.a()) == false) goto L7;
        return;
    L7:
        if (this.d != null) goto L9;
        return;
    L9:
        if (this.b != null) goto L11;
        return;
    L11:
        if (this.l == null) goto L42;
        Iterator<com.yy.hiyo.wallet.base.revenue.gift.bean.a> r6 = r5.a().iterator();
    L14:
        if (r6.hasNext() == false) goto L43;
        com.yy.hiyo.wallet.base.revenue.gift.bean.a r0 = r6.next();
        if (r(r0) == false) goto L14;
        if (r0.b() > 0) goto L20;
        com.yy.hiyo.wallet.prop.gift.ui.freegift.f r1 = null;
        if (this.d.isEmpty() == false) goto L24;
        r1 = new k(this.b.getContext(), this, this.f.getBehavior().getGiftButtonParam());
    L27:
        r1.setGiftInfo(r0);
        r1.t6(this.b);
        com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", this.f.getRoomId()).p("function_id", "free_gift_show").p("gift_uid", String.valueOf(r0.d()));
        if (com.yy.base.env.l.v0() == false) goto L30;
        String r3 = "1";
    L31:
        com.yy.yylite.commonbase.hiido.i.O(r2.p("mode_key", r3));
        goto L14
    L30:
        r3 = "2";
        goto L31
    L24:
        Iterator<com.yy.hiyo.wallet.prop.gift.ui.freegift.f> r4 = this.d.iterator();
        if (r4.hasNext() == false) goto L27;
        r1 = r4.next();
        r4.remove();
        goto L27
    L20:
        this.l.n4(r0);
        goto L14
    L43:
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.g
    public void y(com.yy.hiyo.wallet.prop.gift.data.result.a r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r.f(r5.b()) == true) goto L28;
        m.l("FreeGiftPresenter", "float gift size: %s", new Object[]{Integer.valueOf(r5.b().size())});
        Iterator<GiftItemInfo> r6 = r5.b().iterator();
    L8:
        if (r6.hasNext() == false) goto L29;
        GiftItemInfo r0 = r6.next();
        if (s(String.valueOf(r0.getPropsId())) == false) goto L8;
        PropOneLimit r1 = this.h.get(String.valueOf(r0.getPropsId()));
        if (r1 == null) goto L17;
        if (r1.check_current.booleanValue() == false) goto L17;
        this.k.v(new e(this, r0, r1));
    L17:
        D(r0);
        goto L8
    L29:
        return;
    }
}
