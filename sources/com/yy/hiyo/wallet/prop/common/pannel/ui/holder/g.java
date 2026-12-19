package com.yy.hiyo.wallet.prop.common.pannel.ui.holder;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.h;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.s0;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.wallet.base.q;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftDynamicExpandInfo;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelData;
import com.yy.weight.YYPlaceHolderView;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class g extends c {
    public static String x = "MyViewHolder";
    public static long y = 432000;
    public RecycleImageView d;
    public YYPlaceHolderView f;
    public RecycleImageView g;
    public RecycleImageView h;
    public YYTextView i;
    public YYTextView j;
    public YYTextView k;
    public YYTextView l;
    public YYTextView m;
    public YYLinearLayout n;
    public YYTextView o;
    public YYTextView p;
    public YYImageView q;
    private final YYTextView r;
    public SVGAImageView s;
    private com.yy.hiyo.wallet.prop.common.pannel.bean.c t;
    private boolean u;
    com.yy.hiyo.wallet.prop.common.pannel.b v;
    private final com.yy.base.event.kvo.helper.a w;

    class a implements View.OnClickListener {
        final /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.bean.c a;
        final /* synthetic */ String b;
        final /* synthetic */ g c;

        a(g r1, com.yy.hiyo.wallet.prop.common.pannel.bean.c r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            com.yy.hiyo.wallet.prop.common.pannel.bean.c r3 = this.a;
            if (r3 != null) goto L5;
        L13:
            this.c.D(this.a);
            g.v(this.c, this.a);
            return;
        L5:
            if (r3.t() != 1000) goto L13;
            if (com.yy.hiyo.login.base.utils.a.a(16) == false) goto L9;
            return;
        L9:
            com.yy.hiyo.wallet.prop.gift.statis.a.e0(this.b);
            com.yy.hiyo.wallet.base.revenue.redpacket.room.b r4 = ((q) ServiceManagerProxy.d().U(q.class)).Cm(this.b);
            if (r4 == null) goto L12;
            r4.d();
        L12:
            this.c.D(this.a);
        }
    }

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ SVGAImageView a;
        final /* synthetic */ g b;

        b(g r1, SVGAImageView r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r2) {
            this.a.I();
            this.b.f.setVisibility(4);
            this.b.d.setVisibility(0);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r4) {
            if (r4 != null) goto L5;
        L7:
            this.a.I();
            this.b.f.setVisibility(4);
            this.b.d.setVisibility(0);
            return;
        L5:
            if (g.w(this.b) == false) goto L7;
            this.b.f.setVisibility(0);
            this.a.setImageDrawable(new h(r4));
            this.a.A();
            this.b.d.setVisibility(4);
        }
    }

    static {
    }

    public g(View r2, int r3) {
        super(r2, r3);
        this.w = new com.yy.base.event.kvo.helper.a(this);
        this.k = (YYTextView) r2.findViewById(R.id.tv_x);
        this.j = (YYTextView) r2.findViewById(R.id.tv_price);
        this.l = (YYTextView) r2.findViewById(R.id.tv_pack_count);
        this.d = (RecycleImageView) r2.findViewById(R.id.riv_gift_img);
        this.f = (YYPlaceHolderView) r2.findViewById(R.id.riv_gift_svga);
        this.i = (YYTextView) r2.findViewById(R.id.tv_gift_name);
        this.h = (RecycleImageView) r2.findViewById(R.id.rightCornerMark);
        this.g = (RecycleImageView) r2.findViewById(R.id.riv_icon_new);
        this.m = (YYTextView) r2.findViewById(R.id.tv_single_name);
        this.q = (YYImageView) r2.findViewById(R.id.iv_diamond);
        this.s = (SVGAImageView) r2.findViewById(R.id.svgaHalo);
        this.n = (YYLinearLayout) r2.findViewById(R.id.ll_expire);
        this.o = (YYTextView) r2.findViewById(R.id.tv_expire_pack_count);
        this.p = (YYTextView) r2.findViewById(R.id.tv_expire_time);
        this.r = (YYTextView) r2.findViewById(R.id.tv_gold_count_are_given);
        YYTextView r4 = this.j;
        FontUtils.FontType r5 = FontUtils.FontType.HagoNumber;
        r4.setTypeface(FontUtils.b(r5));
        this.l.setTypeface(FontUtils.b(r5));
        this.k.setTypeface(FontUtils.b(r5));
        if (this.n == null) goto L6;
        this.o.setTypeface(FontUtils.b(r5));
        this.p.setTypeface(FontUtils.b(r5));
        return;
    }

    private String A(String r2, int r3) {
        return r2 + x1.s(r3);
    }

    private String B(double r4) {
        if (r4 < 86400.0d) goto L7;
        int r5 = (int) Math.ceil(r4 / 86400.0d);
        StringBuilder r6 = new StringBuilder();
        r6.append(r5);
        String r7 = "d";
    L5:
        r6.append(r7);
        return r6.toString();
    L7:
        int r8 = (int) Math.ceil(r4 / 3600.0d);
        if (r8 <= 0) goto L10;
        r6 = new StringBuilder();
        r6.append(r8);
        r7 = "h";
        goto L5
    L10:
        return "1h";
    }

    private /* synthetic */ void C(com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.a r2, com.yy.hiyo.wallet.prop.common.pannel.c r3, String r4) {
        r2.h(this, r3, r4, this.itemView);
    }

    private void E() {
        y();
        Keyframe r0 = Keyframe.ofFloat(0.0f, 1.0f);
        Keyframe r2 = Keyframe.ofFloat(0.5f, 1.1f);
        Keyframe r1 = Keyframe.ofFloat(1.0f, 1.0f);
        PropertyValuesHolder r4 = PropertyValuesHolder.ofKeyframe("scaleX", new Keyframe[]{r0, r2, r1});
        PropertyValuesHolder r3 = PropertyValuesHolder.ofKeyframe("scaleY", new Keyframe[]{r0, r2, r1});
        ObjectAnimator r5 = com.yy.base.ani.g.d(this.d, new PropertyValuesHolder[]{r4, r3}).setDuration(1000);
        r5.setRepeatCount(-1);
        this.d.setTag(R.id.gift_item_animator, r5);
        r5.start();
    }

    private void F(g r2, com.yy.hiyo.wallet.prop.common.pannel.c r3, int r4, com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.a r5) {
        com.yy.hiyo.wallet.prop.common.pannel.b r6 = this.v;
        if (r6 != null) goto L5;
        return;
    L5:
        if (r6.getData() != null) goto L7;
        return;
    L7:
        if (this.v.getData().getMPanelFrom() != 13) goto L12;
        H(this.itemView, 4);
        r5.c(r2, r4);
        return;
    }

    private void G(com.yy.hiyo.wallet.prop.common.pannel.bean.c r3) {
        com.yy.hiyo.wallet.prop.common.pannel.b r0 = this.v;
        if (r0 == null) goto L5;
        r0.Ka(this);
    L5:
        this.itemView.setSelected(true);
        if (r3 == null) goto L9;
        J(r3, this.itemView.getContext());
        return;
    }

    private void H(View r1, int r2) {
        if (r1 == null) goto L5;
        r1.setVisibility(r2);
        return;
    }

    private void J(com.yy.hiyo.wallet.prop.common.pannel.bean.c r4, Context r5) {
        String r6 = r4.n();
        if (TextUtils.isEmpty(r6) == true) goto L10;
        com.yy.hiyo.wallet.prop.common.pannel.b r0 = this.v;
        if (r0 == null) goto L10;
        SVGAImageView r7 = r0.R4();
        if (r7 != null) goto L9;
        return;
    L9:
        this.u = true;
        this.f.setVisibility(4);
        this.d.setVisibility(0);
        this.f.a();
        this.f.c(r7);
        i.l(r7, r6, new b(this, r7));
        return;
    L10:
        this.d.setVisibility(0);
        this.f.setVisibility(4);
        if (com.yy.appbase.abtest.newab.a.f.equals(com.yy.appbase.abtest.newab.d.Q.getTest()) == true) goto L13;
        Animation r8 = AnimationUtils.loadAnimation(r5, R.anim.anim_scale_out_in);
        this.d.startAnimation(r8);
        return;
    L13:
        if (this.itemView.isSelected() == false) goto L18;
        E();
        return;
    }

    public static /* synthetic */ void u(g r0, com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.a r1, com.yy.hiyo.wallet.prop.common.pannel.c r2, String r3) {
        r0.C(r1, r2, r3);
    }

    private void updateLabel() {
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r0 = this.t;
        if (r0 == null) goto L5;
        long r1 = r0.e().getCornerExpiryTime();
    L6:
        com.yy.hiyo.wallet.prop.common.pannel.b r2 = this.v;
        if (r2 != null) goto L9;
    L24:
        H(this.h, 8);
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r3 = this.t;
        if (r3 != null) goto L27;
    L35:
        RecycleImageView r4 = this.g;
    L36:
        H(r4, 8);
        return;
    L27:
        if (p1.G(r3.i()) == false) goto L35;
        if (this.t.c() != null) goto L31;
    L34:
        String r5 = this.t.i();
        H(this.g, 0);
        com.yy.base.imageloader.g.Q(this.g, r5 + x1.s(75));
        return;
    L31:
        if (this.t.c().doubleValue() <= 0.0d) goto L34;
        if (s1.k() >= r1) goto L35;
    L9:
        if (r2.getData() == null) goto L24;
        if (this.v.getData().getUserNewUI() == false) goto L24;
        H(this.g, 8);
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r6 = this.t;
        if (r6 != null) goto L15;
    L23:
        r4 = this.h;
        goto L36
    L15:
        if (p1.G(r6.q()) == false) goto L23;
        if (this.t.c() != null) goto L19;
    L22:
        String r7 = this.t.q();
        H(this.h, 0);
        com.yy.base.imageloader.g.C(this.h, r7, 50, 14);
        return;
    L19:
        if (this.t.c().doubleValue() <= 0.0d) goto L22;
        if (s1.k() >= r1) goto L23;
    L5:
        r1 = -1;
        goto L6
    }

    static /* synthetic */ void v(g r0, com.yy.hiyo.wallet.prop.common.pannel.bean.c r1) {
        r0.G(r1);
    }

    static /* synthetic */ boolean w(g r0) {
        return r0.u;
    }

    private void y() {
        ObjectAnimator r0 = (ObjectAnimator) this.d.getTag(R.id.gift_item_animator);
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getRepeatCount() == (-1)) goto L7;
        return;
    L7:
        if (r0.isRunning() == false) goto L12;
        this.d.clearAnimation();
        r0.end();
        r0.cancel();
        return;
    }

    private long z() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r0 instanceof q2) == false) goto L7;
        return ((q2) r0).a().d2;
    L7:
        return y;
    }

    public void D(com.yy.hiyo.wallet.prop.common.pannel.bean.c r5) {
        m.l(x, "onClickGift %s", new Object[]{r5});
        if (this.v == null) goto L13;
        if (r5 != null) goto L6;
        return;
    L6:
        if (r5.t() != 1000) goto L11;
        com.yy.hiyo.wallet.prop.common.pannel.z r6 = this.v.w9();
        if (r6 == null) goto L10;
        r6.j();
    L10:
        this.v.v9();
        return;
    L11:
        this.v.getData().setSelectDefaultGift(false);
        r5.w(false);
        this.v.ue(r5);
        this.v.getData().getMCachePageSelectGift().put(this.v.getData().getCurrentTabType(), r5);
        return;
    }

    public void I() {
        this.d.setVisibility(0);
    }

    public void K() {
        this.itemView.setSelected(false);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.holder.c
    @SuppressLint({"SetTextI18n"})
    public void s(com.yy.hiyo.wallet.prop.common.pannel.bean.c r19, String r20, final com.yy.hiyo.wallet.prop.common.pannel.c r21, final String r22, final com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.a r23, int r24, com.yy.hiyo.wallet.prop.common.pannel.b r25) {
        this.v = r25;
        if (r19 == null) goto L101;
        this.t = r19;
        if (r19.d() > 0) goto L7;
    L17:
        this.k.setVisibility(8);
        this.l.setVisibility(8);
    L19:
        if (r19.t() != 36) goto L23;
        YYImageView r8 = this.q;
        int r10 = R.drawable.icon_ad_currency;
    L21:
        r8.setImageResource(r10);
    L32:
        this.itemView.setBackgroundResource(R.drawable.selector_item_gift_bg);
        if (r25 != null) goto L35;
    L37:
        boolean r9 = false;
    L38:
        if (r9 == false) goto L41;
        this.itemView.setBackgroundResource(R.drawable.selector_new_item_gift_bg);
    L41:
        if (r19.t() != 1000) goto L54;
        H(this.m, 0);
        H(this.i, 8);
        H(this.q, 8);
        H(this.j, 8);
        YYTextView r11 = this.m;
        if (r11 == null) goto L45;
        r11.setText(r19.k());
    L45:
        if (r9 == false) goto L110;
    L55:
        String r0 = r19.s();
        String r12 = r19.k();
        String r13 = r19.h(String.valueOf(r19.g()));
        if (TextUtils.isEmpty(r13) == true) goto L58;
        r12 = x0.l(R.string.tips_gift_level, new Object[]{Integer.valueOf(r19.g()), r19.k()});
        r0 = r13;
    L58:
        this.d.setVisibility(0);
        com.yy.base.imageloader.g.D(this.d, A(r0, 50), 50, 50, R.drawable.icon_gift_default);
        YYTextView r1 = this.i;
        if (r1 == null) goto L62;
        r1.setText(r12);
    L62:
        if (com.yy.hiyo.wallet.base.revenue.gift.c.o(r19.f()) != 0) goto L66;
        YYTextView r2 = this.j;
        if (r2 == null) goto L71;
        String r14 = x0.k(R.string.short_tips_free);
    L69:
        r2.setText(r14);
    L71:
        if (this.n == null) goto L80;
        long r15 = r19.f().getExpireDate();
        if (r19.f().getExpireCount() > 0) goto L75;
    L79:
        this.n.setVisibility(8);
        goto L80
    L75:
        if (r15 <= 0) goto L79;
        if (r15 >= z()) goto L79;
        this.n.setVisibility(0);
        this.o.setText("X" + r19.f().getExpireCount());
        this.p.setText(B((double) r15));
    L80:
        updateLabel();
        H(this.r, 8);
        if (r19.t() != 14) goto L89;
        int r3 = r19.u();
        if (r3 <= 0) goto L89;
        String r4 = p1.t(r3, 1);
        YYTextView r7 = this.r;
        if (r7 == null) goto L87;
        r7.setVisibility(0);
        this.r.setText("+".concat(r4));
    L87:
        u.W(new f(this, r23, r21, r22));
    L89:
        if (r19.t() != 1000) goto L91;
        r23.o(this, r24);
    L91:
        this.f.setTag(R.id.gift_item_data, r19);
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r5 = null;
        if (r25 == null) goto L94;
        r5 = r25.getData().getMSelectedGift();
    L94:
        if (r5 != null) goto L96;
    L100:
        x();
        K();
    L102:
        this.itemView.setOnClickListener(new a(this, r19, r22));
        this.w.a();
        if (r25 != null) goto L105;
    L107:
        if (r19 == null) goto L112;
        this.w.d(r19.e());
        return;
    L112:
        return;
    L105:
        if (r25.getData() == null) goto L107;
        this.w.d(r25.getData());
        goto L107
    L96:
        if (r19.o() != r5.o()) goto L100;
        if (r19.p().equals(r5.p()) == false) goto L100;
        G(r19);
        F(this, r21, r19.f().getPropsId(), r23);
        goto L102
    L66:
        r2 = this.j;
        if (r2 == null) goto L71;
        r14 = s0.a.c(com.yy.hiyo.wallet.base.revenue.gift.c.o(r19.f()));
        goto L69
    L110:
        JSONObject r16 = r19.a();     // Catch: JSONException -> L52
        if (r16 == null) goto L55;
        if ((r16.get("background_res_id") instanceof Integer) == false) goto L55;
        this.itemView.setBackgroundResource(((Integer) r16.get("background_res_id")).intValue());     // Catch: JSONException -> L52
    L52:
        e = move-exception;
        m.e(x, e);
        e.printStackTrace();
        goto L55
    L54:
        H(this.m, 8);
        H(this.i, 0);
        H(this.q, 0);
        H(this.j, 0);
        goto L55
    L35:
        if (r25.getData() == null) goto L37;
        r9 = r25.getData().getUserNewUI();
        goto L38
    L23:
        if (t() != 1826) goto L25;
        this.q.setImageResource(R.drawable.icon_diamond_3d);
        this.j.setTextColor(x0.b(R.color.white));
        goto L32
    L25:
        if (r25 != null) goto L27;
    L31:
        r8 = this.q;
        r10 = R.drawable.icon_diamond_new;
        goto L21
    L27:
        if (r25.getData() == null) goto L31;
        if (r25.getData().getUserNewUI() == false) goto L31;
        r8 = this.q;
        r10 = R.drawable.icon_new_package_gift_diamond;
        goto L21
    L7:
        if (r20.equals("packet") == false) goto L17;
        this.k.setVisibility(0);
        this.l.setVisibility(0);
        if (r25 != null) goto L11;
    L15:
        YYTextView r17 = this.l;
        String r18 = String.valueOf(r19.d());
    L16:
        r17.setText(r18);
        goto L19
    L11:
        if (r25.getData() == null) goto L15;
        if (r25.getData().getUserNewUI() == false) goto L15;
        r17 = this.l;
        r18 = "x" + r19.d();
        goto L16
    L101:
        H(this.itemView, 8);
        goto L102
    }

    @KvoMethodAnnotation(name = "kvo_gift_dynamic_corner_expiry_time", sourceClass = GiftDynamicExpandInfo.class, thread = 1)
    public void updateDynamicExpiryTime(com.yy.base.event.kvo.b r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        long r0 = ((Long) r5.o()).longValue();
        if (r0 > 0) goto L7;
        return;
    L7:
        if (this.h.getVisibility() == 0) goto L11;
        if (r0 <= s1.k()) goto L11;
    L14:
        updateLabel();
        return;
    L11:
        if (this.h.getVisibility() == 0) goto L13;
        return;
    L13:
        if (r0 <= s1.k()) goto L14;
    }

    @KvoMethodAnnotation(name = "selectItem", sourceClass = GiftPanelData.class, thread = 1)
    public void updateSelectGift(com.yy.base.event.kvo.b r4) {
        com.yy.hiyo.wallet.prop.common.pannel.b r5 = this.v;
        boolean r0 = false;
        if (r5 != null) goto L5;
    L13:
        this.itemView.setSelected(false);
        return;
    L5:
        if (r5.getData() == null) goto L13;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r6 = this.v.getData().getMSelectedGift();
        View r1 = this.itemView;
        if (this.t == null) goto L12;
        if (r6 == null) goto L12;
        if (r6.o() != this.t.o()) goto L12;
        r0 = true;
    L12:
        r1.setSelected(r0);
    }

    public void x() {
        this.d.setVisibility(0);
        y();
        this.f.setVisibility(4);
        this.u = false;
    }
}
