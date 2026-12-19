package com.yy.hiyo.channel.component.bigface;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.hgrouter.HgRouter;
import com.live.party.R;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.bigface.base.data.bean.BigFaceTabInfoBean;
import com.yy.hiyo.bigface.base.data.bean.BigFaceTabTipBean;
import com.yy.hiyo.channel.component.bigface.view.BigFaceTabTipView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.money.api.privilegemall.ECode;
import net.ihago.money.api.privilegemall.ECurrencyType;
import net.ihago.room.api.bigemoji.ETabType;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class h extends YYFrameLayout implements t, com.yy.hiyo.channel.component.bigface.b, View.OnClickListener {
    private LoadingStatusLayout a;
    private me.drakeet.multitype.f b;
    private com.yy.hiyo.channel.base.callback.bigface.d c;
    private RecyclerView d;
    private BigFaceTabTipView f;
    private s g;
    private com.yy.hiyo.channel.base.callback.bigface.a h;
    private BigFaceTabInfoBean i;
    private com.yy.hiyo.bigface.b j;
    private String k;
    private String l;
    private int m;
    private long n;
    private int o;
    boolean p;
    boolean q;
    boolean r;
    private com.yy.base.event.kvo.helper.a s;
    private m t;
    private com.yy.framework.core.ui.dialog.frame.h u;

    class a extends GridLayoutManager.b {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r2) {
            if (r2 >= 0) goto L4;
            return 0;
        L4:
            if (r2 < h.gc(this.a).getItemCount()) goto L7;
            return 0;
        L7:
            if ((h.gc(this.a).s().get(r2) instanceof com.yy.hiyo.bigface.base.data.bean.b) == false) goto L9;
            return 4;
        L9:
            if ((h.gc(this.a).s().get(r2) instanceof com.yy.hiyo.bigface.base.data.bean.a) == true) goto L17;
            return 1;
        L17:
            return 4;
        }
    }

    class b implements BigFaceTabTipView.b {
        final /* synthetic */ h a;

        b(h r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.bigface.view.BigFaceTabTipView.b
        public void F2() {
            if (h.hc(this.a) == null) goto L6;
            h.hc(this.a).c(Long.valueOf(h.lc(this.a)));
            return;
        }
    }

    class c implements com.yy.hiyo.wallet.base.weight.f.b {
        final /* synthetic */ h a;

        c(h r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.weight.f.b
        public void c() {
            h.mc(this.a).a();
        }

        @Override // com.yy.hiyo.wallet.base.weight.f.b
        public void d() {
            h.mc(this.a).a();
        }
    }

    class d implements com.yy.appbase.callback.b<Long> {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ h c;

        d(h r1, String r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Long r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, String r5, Object... r6) {
            this.c.P3();
            h.pc(this.c, false, this.a, this.b);
            if (r4 != ECode.ECodeBalanceNotEnough.getValue()) goto L11;
            Message r7 = Message.obtain();
            Bundle r8 = new Bundle();
            r8.putString("gid", h.qc(this.c));
            r8.putString("gameId", h.qc(this.c));
            if (TextUtils.isEmpty(h.uc(this.c)) == true) goto L9;
            com.yy.hiyo.channel.base.service.j r9 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).tm(h.uc(this.c));
            if (r9 == null) goto L9;
            r8.putInt("plugin_type", r9.R2().yf().mode);
            r8.putBoolean("is_on_seat", r9.T2().W8());
        L9:
            r8.putString("roomId", h.uc(this.c));
            r8.putInt("fromType", 12);
            r8.putInt("recharge_dialog_act_type", 1);
            r7.setData(r8);
            r7.what = com.yy.appbase.a.a;
            com.yy.framework.core.v.r().v(r7);
            return;
        L11:
            if (TextUtils.isEmpty(r5) == true) goto L15;
            ToastUtils.n(this.c.getContext(), r5);
            return;
        }

        public void a(Long r3, Object... r4) {
            this.c.P3();
            h.pc(this.c, true, this.a, this.b);
        }
    }

    class e implements com.yy.base.callback.a<com.yy.hiyo.bigface.b> {
        final /* synthetic */ h a;

        e(h r1) {
            this.a = r1;
        }

        public void a(com.yy.hiyo.bigface.b r5) {
            r5.H8(h.uc(this.a), h.lc(this.a), h.wc(this.a));
            h.xc(this.a, r5);
            h r0 = this.a;
            h.Bc(r0, r5.uG(h.lc(r0)));
            if (h.Ac(this.a) == null) goto L6;
            h.jc(this.a).d(h.Ac(this.a));
            h.jc(this.a).d(r5.R8(h.lc(this.a)));
            return;
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.bigface.b r1) {
            a(r1);
        }
    }

    interface f {
    }

    public h(@NonNull Context r1, com.yy.hiyo.channel.base.callback.bigface.d r2) {
        super(r1);
        this.p = true;
        this.s = new com.yy.base.event.kvo.helper.a(this);
        Cc();
        this.c = r2;
    }

    static /* synthetic */ BigFaceTabInfoBean Ac(h r0) {
        return r0.i;
    }

    static /* synthetic */ BigFaceTabInfoBean Bc(h r0, BigFaceTabInfoBean r1) {
        r0.i = r1;
        return r1;
    }

    private void Cc() {
        View.inflate(getContext(), R.layout.layout_face_panel_channel, this);
        com.yy.hiyo.channel.component.bigface.c r0 = new com.yy.hiyo.channel.component.bigface.c();
        this.g = r0;
        r0.a(this);
        this.a = (LoadingStatusLayout) findViewById(R.id.lsl_loading);
        this.d = (RecyclerView) findViewById(R.id.rv_face_list);
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f();
        this.b = r1;
        r1.w(com.yy.hiyo.bigface.base.data.bean.b.class, com.yy.hiyo.channel.component.bigface.view.f.u.a(this));
        this.b.w(FaceDbBean.class, com.yy.hiyo.channel.component.bigface.view.i.i.a(this));
        this.b.w(com.yy.hiyo.bigface.base.data.bean.a.class, com.yy.hiyo.channel.component.bigface.view.k.c.a(this));
        this.f = (BigFaceTabTipView) findViewById(R.id.tipsView);
        GridLayoutManager r2 = new GridLayoutManager(getContext(), 4, 1, false);
        r2.t(new a(this));
        this.d.setLayoutManager(r2);
        this.d.setAdapter(this.b);
        this.f.setCallback(new b(this));
    }

    private void Ic(boolean r5, String r6, int r7) {
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("60089482").p("function_id", "bigface_pannel_giftbag_buy_click").p("tab_id", this.n + "").p("giftbag_id", r7 + "").p("giftbag_gear", r6);
        if (r5 == false) goto L5;
        String r9 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("click_result", r9));
        return;
    L5:
        r9 = "0";
        goto L6
    }

    private List<Object> Jc(List<FaceDbBean> r5) {
        ArrayList r0 = new ArrayList();
        if (r5 == null) goto L17;
        Iterator<FaceDbBean> r6 = r5.iterator();
    L6:
        if (r6.hasNext() == false) goto L17;
        FaceDbBean r1 = r6.next();
        boolean r2 = true;
        com.yy.hiyo.channel.base.callback.bigface.a r3 = this.h;
        if (r3 == null) goto L10;
        r2 = r3.a(r1);
    L10:
        if (r2 == false) goto L6;
        if (r1 == null) goto L6;
        if (r1.isOffline() == false) goto L16;
        if (r1.isAvailable() == false) goto L6;
    L16:
        r0.add(r1);
    L17:
        return r0;
    }

    private void Mc(long r4) {
        if (this.u != null) goto L5;
        this.u = new com.yy.framework.core.ui.dialog.frame.h(getContext());
    L5:
        this.u.x(new com.yy.hiyo.channel.component.bigface.f.a(getContext(), r4, new c(this)).n());
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "bigemoji_ban_show").p("gid", this.l).p("room_id", this.k).p("user_role", this.m + ""));
    }

    private void Oc(BigFaceTabTipBean r2) {
        if (p1.G(r2.getTitle()) == false) goto L9;
        BigFaceTabInfoBean r0 = this.i;
        if (r0 != null) goto L7;
    L8:
        this.f.z3(r2);
        return;
    L7:
        if (r0.getEmojiGoodsList().isEmpty() == true) goto L8;
    L9:
        this.f.setVisibility(8);
    }

    static /* synthetic */ me.drakeet.multitype.f gc(h r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.callback.bigface.d hc(h r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.base.event.kvo.helper.a jc(h r0) {
        return r0.s;
    }

    static /* synthetic */ long lc(h r2) {
        return r2.n;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h mc(h r0) {
        return r0.u;
    }

    static /* synthetic */ void pc(h r0, boolean r1, String r2, int r3) {
        r0.Ic(r1, r2, r3);
    }

    static /* synthetic */ String qc(h r0) {
        return r0.l;
    }

    static /* synthetic */ String uc(h r0) {
        return r0.k;
    }

    static /* synthetic */ int wc(h r0) {
        return r0.o;
    }

    static /* synthetic */ com.yy.hiyo.bigface.b xc(h r0, com.yy.hiyo.bigface.b r1) {
        r0.j = r1;
        return r1;
    }

    public boolean Ec() {
        return this.p;
    }

    public void Fc() {
        P3();
    }

    @Override // com.yy.hiyo.channel.component.bigface.b
    public void I1() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60089482").p("function_id", "bigface_pannel_long_press_button_click"));
        com.yy.hiyo.channel.base.callback.bigface.d r0 = this.c;
        if (r0 == null) goto L9;
        BigFaceTabInfoBean r1 = this.i;
        if (r1 == null) goto L7;
        String r2 = r1.getBuyLink();
    L8:
        r0.a(r2);
        goto L9
    L7:
        r2 = "";
    L9:
        m r3 = this.t;
        if (r3 == null) goto L13;
        r3.f();
        return;
    }

    public void Kc() {
        if (TextUtils.isEmpty(this.k) == true) goto L6;
        this.g.b(this.k, null);
        return;
    }

    public void Nc() {
        this.a.setVisibility(0);
    }

    @Override // com.yy.hiyo.channel.component.bigface.t
    public void P3() {
        this.a.setVisibility(8);
    }

    @Override // com.yy.hiyo.channel.component.bigface.b
    public void fb(int r10, String r11, String r12) {
        Nc();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60089482").p("function_id", "bigface_pannel_giftbag_buy_click").p("tab_id", this.n + "").p("giftbag_id", r10 + "").p("giftbag_gear", r11));
        this.j.kx(r10, ECurrencyType.ECurrencyTypeDiamond.getValue(), r11, r12, this.n, new d(this, r11, r10));
    }

    @Override // com.yy.hiyo.channel.component.bigface.b
    public long getServiceTime() {
        if (this.j != null) goto L5;
        return 0;
    L5:
        return (long) (this.j.a().getCurServiceTime() + (Math.abs(System.currentTimeMillis() - this.j.a().getCurrentLocalTimeMillis()) * 0.001d));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.bigface.b
    public boolean m6() {
        if (this.o == ETabType.ETabAD.getValue()) goto L12;
    L11:
        return false;
    L12:
        if (((com.yy.hiyo.bigface.b) HgRouter.g(com.yy.hiyo.bigface.b.class)).R8(this.n).getCountdown() > 0) goto L14;
        return true;
    L14:
        return false;
    L9:
        e = move-exception;
        com.yy.base.logger.m.d("FacePage", "isTabExpire: " + e.getMessage(), new Object[0]);
        goto L11
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (Ec() == true) goto L5;
        return;
    L5:
        if (this.r == true) goto L7;
        Kc();
        return;
    L7:
        ServiceManagerProxy.c().d(com.yy.hiyo.bigface.b.class, new e(this));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r1) {
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s.a();
        this.i = null;
    }

    public void setBigFaceFilter(com.yy.hiyo.channel.base.callback.bigface.a r1) {
        this.h = r1;
    }

    public void setChannelId(String r1) {
        this.k = r1;
    }

    @Override // com.yy.hiyo.channel.component.bigface.t
    public void setData(List<FaceDbBean> r2) {
        List<?> r3 = Jc(r2);
        BigFaceTabInfoBean r0 = this.i;
        if (r0 != null) goto L5;
    L14:
        this.b.y(r3);
    L15:
        this.b.notifyDataSetChanged();
        P3();
        return;
    L5:
        if (r0.getHasUnAvailable() == false) goto L12;
        if (this.i.getBuyLink().isEmpty() == true) goto L12;
        if (this.i.getEmojiGoodsList().isEmpty() == false) goto L12;
        r3.add(new com.yy.hiyo.bigface.base.data.bean.a());
    L12:
        if (this.i.getEmojiGoodsList().isEmpty() == true) goto L14;
        this.b.y(this.i.getEmojiGoodsList());
        goto L15
    }

    public void setDissmissDialogCallBack(f r1) {
    }

    public void setGid(@Nullable String r1) {
        this.l = r1;
    }

    public void setShowNotAvailable(boolean r1) {
        this.q = r1;
    }

    public void setTabId(long r1) {
        this.n = r1;
    }

    public void setTabMode(boolean r1) {
        this.r = r1;
    }

    public void setTabType(int r1) {
        this.o = r1;
    }

    public void setUserRole(int r1) {
        this.m = r1;
    }

    @Override // com.yy.hiyo.channel.component.bigface.b
    public void t4(FaceDbBean r6, boolean r7) {
        long r0 = w9(r6.getBanned());
        if (r0 <= 0) goto L6;
        Mc(r0);
        return;
    L6:
        if (r6.isAvailable() == false) goto L13;
        if (r7 == true) goto L13;
        com.yy.hiyo.channel.base.callback.bigface.d r8 = this.c;
        if (r8 == null) goto L22;
        r8.b(r6);
        return;
    L22:
        return;
    L13:
        if (r6.getTabType() == ETabType.ETabAD.getValue()) goto L15;
        Context r9 = getContext();
        int r10 = R.string.not_obtained_not_available;
    L19:
        ToastUtils.q(r9, x0.k(r10), 0);
        return;
    L15:
        if (BigFaceTabTipView.f == false) goto L17;
        r9 = getContext();
        r10 = R.string.tips_ad_emoji_expire;
        goto L19
    L17:
        r9 = getContext();
        r10 = R.string.tips_ad_emoji_invaild_click;
        goto L19
    }

    @KvoMethodAnnotation(name = "kvo_countdown", sourceClass = BigFaceTabTipBean.class)
    public void updateCountDown(com.yy.base.event.kvo.b r3) {
        P3();
        if (this.f == null) goto L9;
        BigFaceTabTipBean r4 = (BigFaceTabTipBean) r3.t();
        if (this.o != ETabType.ETabAD.getValue()) goto L7;
        this.b.notifyDataSetChanged();
    L7:
        Oc(r4);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_progress", sourceClass = BigFaceTabTipBean.class)
    public void updateProgress(com.yy.base.event.kvo.b r2) {
        P3();
        if (this.f == null) goto L6;
        Oc((BigFaceTabTipBean) r2.t());
        return;
    }

    @KvoMethodAnnotation(name = "kvo_emoji_goods_list", sourceClass = BigFaceTabInfoBean.class)
    public void updateTabEmojiGoodsList(com.yy.base.event.kvo.b r3) {
        P3();
        setData(this.i.getEmojiList());
        com.yy.hiyo.bigface.b r4 = this.j;
        if (r4 == null) goto L6;
        Oc(r4.R8(this.n));
        return;
    }

    @KvoMethodAnnotation(name = "bigface_page_list", sourceClass = BigFaceTabInfoBean.class)
    public void updateTabList(com.yy.base.event.kvo.b r1) {
        P3();
        setData((List) r1.o());
    }

    @KvoMethodAnnotation(name = "title", sourceClass = BigFaceTabTipBean.class)
    public void updateTip(com.yy.base.event.kvo.b r2) {
        P3();
        if (this.f == null) goto L6;
        Oc((BigFaceTabTipBean) r2.t());
        return;
    }

    @KvoMethodAnnotation(name = "desc", sourceClass = BigFaceTabTipBean.class)
    public void updateTipDesc(com.yy.base.event.kvo.b r2) {
        if (this.f != null) goto L5;
        return;
    L5:
        if (p1.G((String) r2.o()) == false) goto L9;
        Oc((BigFaceTabTipBean) r2.t());
        return;
    }

    @Override // com.yy.hiyo.channel.component.bigface.b
    public long w9(long r6) {
        if (this.j != null) goto L5;
    L10:
        return 0;
    L5:
        if (r6 <= 0) goto L10;
        long r3 = getServiceTime();
        if (r6 <= r3) goto L10;
        return r6 - r3;
    }

    @Override // com.yy.hiyo.channel.component.bigface.b
    public void x4(View r10, FaceDbBean r11) {
        if (this.t != null) goto L5;
        this.t = new m(getContext(), this);
    L5:
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60089482").p("function_id", "bigface_pannel_long_press");
        BigFaceTabInfoBean r3 = this.i;
        if (r3 != null) goto L8;
    L10:
        String r4 = "1";
    L11:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("if_jump", r4));
        if (r10 == null) goto L33;
        if (r11 == null) goto L34;
        long r5 = r11.getEndTime() - getServiceTime();
        if (r11.getEndTime() > 0) goto L17;
    L19:
        boolean r1 = false;
    L20:
        m r6 = this.t;
        if (this.i != null) goto L23;
    L26:
        String r2 = "";
    L27:
        r6.g(r10, r11, r2);
        BigFaceTabInfoBean r12 = this.i;
        if (r12 != null) goto L30;
        return;
    L30:
        if (r12.getBuyLink().isEmpty() == true) goto L36;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60089482").p("function_id", "bigface_pannel_long_press_button_show"));
        return;
    L36:
        return;
    L23:
        if (r11.isAvailable() == false) goto L25;
        if (r1 == false) goto L26;
    L25:
        r2 = this.i.getBuyLink();
        goto L27
    L17:
        if (r5 > 0) goto L19;
        r1 = true;
        goto L20
    L34:
        return;
    L33:
        return;
    L8:
        if (r3.getBuyLink().isEmpty() == false) goto L10;
        r4 = "0";
        goto L11
    }
}
