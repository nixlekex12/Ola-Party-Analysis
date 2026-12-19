package com.yy.hiyo.wallet.prop.common.pannel.adapter;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import biz.SourceEntry;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.wallet.base.q;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.g;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class b extends RecyclerView.Adapter<com.yy.hiyo.wallet.prop.common.pannel.ui.holder.c> implements com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.a {
    public static long C = 432000;
    private boolean A;
    private int B;
    private final Context i;
    private List<com.yy.hiyo.wallet.prop.common.pannel.bean.c> j;
    private com.yy.hiyo.wallet.prop.common.pannel.b k;
    private g l;
    private g m;
    private final com.yy.hiyo.wallet.prop.common.pannel.c n;
    private com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g o;
    private com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g p;
    boolean q;
    private int r;
    private int s;
    private boolean t;
    private boolean u;
    private boolean v;
    private long w;
    private String x;
    private boolean y;
    private boolean z;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.r(this.a) == true) goto L5;
        L9:
            b.B(this.a);
            return;
        L5:
            if (b.s(this.a) == false) goto L9;
            if (b.x(this.a) == true) goto L9;
            b r0 = this.a;
            b.A(r0, b.y(r0), b.z(this.a));
            goto L9
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.common.pannel.adapter.b$b, reason: collision with other inner class name */
    class RunnableC2506b implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g a;
        final /* synthetic */ int b;
        final /* synthetic */ b c;

        RunnableC2506b(b r1, com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.A(this.c, this.a, this.b);
        }
    }

    class c extends AnimatorListenerAdapter {
        final /* synthetic */ List a;
        final /* synthetic */ b b;

        c(b r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r3) {
            Iterator r4 = this.a.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            ((View) r4.next()).setVisibility(0);
            goto L4
        }
    }

    class d implements com.opensource.svgaplayer.e {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            b.C(this.a, false);
            b.E(this.a, null);
            b.F(this.a, 0);
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    class e implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ AnimatorSet a;
        final /* synthetic */ b b;

        class a implements Runnable {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.D(this.a.b).s.A();
            }
        }

        e(b r1, AnimatorSet r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            this.a.start();
            u.X(new a(this), 500);
            b.D(this.b).itemView.setVisibility(0);
            b.t(this.b);
        }
    }

    class f implements View.OnClickListener {
        final /* synthetic */ b a;

        f(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            com.yy.hiyo.wallet.prop.gift.statis.a.f0(b.u(this.a));
            com.yy.hiyo.wallet.base.revenue.redpacket.room.b r3 = ((q) ServiceManagerProxy.d().U(q.class)).Cm(b.u(this.a));
            if (b.v(this.a) == null) goto L6;
            b.v(this.a).dismiss();
        L6:
            if (b.w(this.a) == null) goto L8;
            b.w(this.a).hide();
        L8:
            if (r3 == null) goto L11;
            r3.d();
            return;
        }
    }

    static {
    }

    public b(Context r1, com.yy.hiyo.wallet.prop.common.pannel.c r2, String r3, int r4) {
        this.n = r2;
        this.x = r3;
        this.i = r1;
        this.B = r4;
    }

    static /* synthetic */ void A(b r0, com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g r1, int r2) {
        r0.U(r1, r2);
    }

    static /* synthetic */ void B(b r0) {
        r0.V();
    }

    static /* synthetic */ boolean C(b r0, boolean r1) {
        r0.y = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g D(b r0) {
        return r0.p;
    }

    static /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g E(b r0, com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g r1) {
        r0.p = r1;
        return r1;
    }

    static /* synthetic */ int F(b r0, int r1) {
        r0.r = r1;
        return r1;
    }

    private long H() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r0 instanceof q2) == false) goto L7;
        return ((q2) r0).a().d2;
    L7:
        return C;
    }

    private String I() {
        com.yy.hiyo.wallet.prop.common.pannel.b r0 = this.k;
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.getData().getRoomId();
    }

    private void J() {
        View r0 = LayoutInflater.from(this.i).inflate(R.layout.layout_coins_gift_guide, null);
        BubbleStyle r1 = (BubbleStyle) r0.findViewById(R.id.ll_root);
        r1.setFillColor(Color.parseColor("#24bdf9"));
        r1.setCornerRadius(w0.d(3.0f));
        this.m = new g(r0, r1);
    }

    private void K() {
        View r0 = LayoutInflater.from(this.i).inflate(R.layout.layout_red_pocket_guide, null);
        BubbleStyle r1 = (BubbleStyle) r0.findViewById(R.id.bfl_root);
        r1.setFillColor(Color.parseColor("#f959cb31"));
        r1.setCornerRadius(w0.d(3.0f));
        this.l = new g(r0, r1);
        r0.setOnClickListener(new f(this));
    }

    private boolean L(List<com.yy.hiyo.wallet.prop.common.pannel.bean.c> r5, List<com.yy.hiyo.wallet.prop.common.pannel.bean.c> r6) {
        if (r5 == null) goto L23;
        if (r6 == null) goto L23;
        if (r5.size() != r6.size()) goto L23;
        int r1 = 0;
    L10:
        if (r1 >= r5.size()) goto L21;
        if (r5.get(r1) == null) goto L20;
        if (r6.get(r1) == null) goto L20;
        if (r5.get(r1).equals(r6.get(r1)) == false) goto L18;
        r1 = r1 + 1;
        goto L10
    L18:
        return false;
    L20:
        return false;
    L21:
        return true;
    L23:
        return false;
    }

    private void R() {
        j r0 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.v() != null) goto L7;
        return;
    L7:
        if (r0.v().entry != SourceEntry.SE_GAME_EXIT_POPUP_NEW_USER.getValue()) goto L12;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "get_free_gift_show"));
        return;
    }

    private void S(List<com.yy.hiyo.wallet.prop.common.pannel.bean.c> r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.isEmpty() == true) goto L24;
        SpannableStringBuilder r0 = new SpannableStringBuilder();
        Iterator<com.yy.hiyo.wallet.prop.common.pannel.bean.c> r7 = r6.iterator();
    L8:
        if (r7.hasNext() == false) goto L16;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r1 = r7.next();
        if (r1 != null) goto L12;
    L14:
        if (r1 == null) goto L8;
        r0.append(r1.o() + "#" + r1.r() + "#" + r1.m() + ",");
        goto L8
    L12:
        if (r1.t() != 29) goto L14;
        com.yy.hiyo.wallet.prop.gift.statis.a.D0(r1.o());
        goto L14
    L16:
        com.yy.hiyo.wallet.prop.gift.statis.a.B(r0.toString(), this.x);
        return;
    }

    private void U(com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g r6, int r7) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (this.l == null) goto L34;
        int[] r0 = new int[2];
        r6.itemView.getLocationInWindow(r0);
        if (r0[0] <= 0) goto L9;
    L10:
        K();
        boolean r2 = d1.g("key_red_pocket_entrance_guide_show", true);
        com.yy.hiyo.wallet.prop.common.pannel.c r4 = this.n;
        if (r4 != null) goto L13;
    L15:
        int r5 = w0.d(7.0f);
        if (r2 == true) goto L18;
        return;
    L18:
        if (this.l.isShowing() == true) goto L32;
        g r3 = this.m;
        if (r3 == null) goto L24;
        if (r3.isShowing() == false) goto L24;
        return;
    L24:
        if (r7 > 3) goto L26;
        g r8 = this.l;
        View r9 = r6.itemView;
        BubbleStyle.ArrowDirection r10 = BubbleStyle.ArrowDirection.Up;
    L27:
        r8.r(r9, r10, r5);
        d1.u("key_red_pocket_entrance_guide_show", false);
        this.v = true;
        com.yy.hiyo.wallet.prop.gift.statis.a.g0(I());
        return;
    L26:
        r8 = this.l;
        r9 = r6.itemView;
        r10 = BubbleStyle.ArrowDirection.Down;
        goto L27
    L32:
        return;
    L13:
        if (r4.Q1() == true) goto L15;
        return;
    L9:
        if (r0[1] > 0) goto L10;
        return;
    }

    private void V() {
        int r3 = 0;
        if (this.r != 0) goto L5;
    L7:
        boolean r0 = false;
    L8:
        com.yy.hiyo.wallet.prop.common.pannel.b r4 = this.k;
        if (r4 == null) goto L11;
        int r5 = r4.getData().getMPanelFrom();
    L13:
        if (r5 == 13) goto L15;
    L28:
        com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g r1 = this.p;
        if (r1 == null) goto L39;
        View r2 = r1.itemView;
        if (r2 == null) goto L40;
        r2.setVisibility(0);
        return;
    L40:
        return;
    L39:
        return;
    L15:
        if (this.p == null) goto L28;
        if (this.y == true) goto L28;
        if (r0 == false) goto L28;
        this.y = true;
        com.yy.appbase.account.a.a().putBoolean("key_special_gift_show_animation_show" + this.r, true);
        ViewGroup r6 = (ViewGroup) this.p.itemView;
        int r7 = r6.getChildCount();
        ArrayList r8 = new ArrayList();
    L20:
        if (r3 >= r7) goto L25;
        View r9 = r6.getChildAt(r3);
        if (r9.getVisibility() != 0) goto L24;
        r9.setVisibility(8);
        r8.add(r9);
    L24:
        r3 = r3 + 1;
        goto L20
    L25:
        ObjectAnimator r10 = com.yy.base.ani.g.a(this.p.itemView, View.SCALE_X, new float[]{0.5f, 1.0f});
        ObjectAnimator r11 = com.yy.base.ani.g.a(this.p.itemView, View.SCALE_Y, new float[]{0.5f, 1.0f});
        ObjectAnimator r12 = com.yy.base.ani.g.a(this.p.itemView, View.ALPHA, new float[]{0.2f, 0.5f});
        AnimatorSet r13 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r13, this.p.itemView, "");
        r13.setDuration(500);
        r13.play(r10).with(r11).with(r12);
        ObjectAnimator r14 = com.yy.base.ani.g.a(this.p.itemView, View.ALPHA, new float[]{0.5f, 1.0f});
        r14.addListener(new c(this, r8));
        r14.setDuration(500);
        ObjectAnimator r15 = ObjectAnimator.ofFloat(this.p.d, View.SCALE_X, new float[]{0.0f, 0.4f, 0.8f, 1.2f, 1.0f});
        r15.setDuration(700);
        ObjectAnimator r16 = ObjectAnimator.ofFloat(this.p.d, View.SCALE_Y, new float[]{0.0f, 0.4f, 0.8f, 1.2f, 1.0f});
        r16.setDuration(700);
        AnimatorSet r17 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r17, this.p.d, "");
        r17.play(r16).with(r15).with(r14).after(r13);
        SVGAImageView r18 = this.p.s;
        if (r18 == null) goto L37;
        r18.setCallback(new d(this));
        this.p.s.setLoops(1);
        DyResLoader.a.k(this.p.s, com.yy.hiyo.wallet.a.e, new e(this, r17));
        return;
    L37:
        return;
    L11:
        r5 = 0;
        goto L13
    L5:
        if (com.yy.appbase.account.a.a().getBoolean("key_special_gift_show_animation_show" + this.r, false) == true) goto L7;
        r0 = true;
        goto L8
    }

    static /* synthetic */ boolean r(b r0) {
        return r0.t;
    }

    static /* synthetic */ boolean s(b r0) {
        return r0.u;
    }

    static /* synthetic */ void t(b r0) {
        r0.R();
    }

    static /* synthetic */ String u(b r0) {
        return r0.I();
    }

    static /* synthetic */ g v(b r0) {
        return r0.l;
    }

    static /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.c w(b r0) {
        return r0.n;
    }

    static /* synthetic */ boolean x(b r0) {
        return r0.v;
    }

    static /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g y(b r0) {
        return r0.o;
    }

    static /* synthetic */ int z(b r0) {
        return r0.s;
    }

    public void G(String r7) {
        com.yy.hiyo.wallet.prop.common.pannel.b r0 = this.k;
        if (r0 == null) goto L5;
        this.A = r0.o4(r7);
        boolean r1 = this.k.getData().isVideo();
        int r2 = this.k.getData().getRoomMode();
    L6:
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("60129245").p("function_id", "privilege_center_bubble_show").p("activity_id", r7);
        String r3 = "0";
        if (this.A == false) goto L9;
        String r4 = "0";
    L10:
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("banner_source", r4).p("room_type", r2 + "");
        if (r1 == false) goto L13;
        r3 = "1";
    L13:
        i.O(r9.p("is_video", r3));
        return;
    L9:
        r4 = "1";
        goto L10
    L5:
        r1 = false;
        r2 = 10;
        goto L6
    }

    public void M(@NonNull com.yy.hiyo.wallet.prop.common.pannel.ui.holder.c r10, int r11) {
        r10.s(this.j.get(r11), this.x, this.n, I(), this, r11, this.k);
    }

    @NonNull
    public com.yy.hiyo.wallet.prop.common.pannel.ui.holder.c N(@NonNull ViewGroup r5, int r6) {
        if (r6 != GiftItemViewType.BANNER_ITEM.getType()) goto L6;
        this.z = true;
        return new com.yy.hiyo.wallet.prop.common.pannel.ui.holder.b(LayoutInflater.from(r5.getContext()).inflate(R.layout.layout_gift_banner_view, r5, false), this.B);
    L6:
        int r0 = R.layout.item_gift;
        GiftItemViewType r2 = GiftItemViewType.PACKAGE_ITEM;
        if (r6 != r2.getType()) goto L9;
        r0 = R.layout.item_packet_gift;
    L9:
        com.yy.hiyo.wallet.prop.common.pannel.b r3 = this.k;
        if (r3 == null) goto L19;
        if (r3.getData() == null) goto L19;
        if (this.k.getData().getUserNewUI() == false) goto L19;
        r0 = R.layout.item_new_gift;
        if (r6 != r2.getType()) goto L19;
        r0 = R.layout.item_new_packet_gift;
    L19:
        return new com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g(X2CUtils.inflate(r5.getContext(), r0, r5, false), this.B);
    }

    public void O(boolean r1) {
        if (r1 == false) goto L4;
        this.q = true;
    L4:
        this.t = false;
    }

    public void P(List<com.yy.hiyo.wallet.prop.common.pannel.bean.c> r6, boolean r7) {
        if (r7 == false) goto L4;
    L5:
        this.q = false;
        setData(r6);
    L7:
        if (this.t == false) goto L10;
        return;
    L10:
        if (this.z == false) goto L12;
        G(this.x);
    L12:
        S(r6);
        if ("packet".equals(this.x) == false) goto L26;
        List<com.yy.hiyo.wallet.prop.common.pannel.bean.c> r8 = this.j;
        if (r8 == null) goto L26;
        Iterator<com.yy.hiyo.wallet.prop.common.pannel.bean.c> r9 = r8.iterator();
    L18:
        if (r9.hasNext() == false) goto L26;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r10 = r9.next();
        long r0 = r10.f().getExpireDate();
        if (r10.f().getExpireCount() <= 0) goto L18;
        if (r0 <= 0) goto L18;
        if (r0 >= H()) goto L18;
        com.yy.hiyo.wallet.prop.gift.statis.a.A(String.valueOf(r10.o()), String.valueOf(r0));
    L26:
        this.t = true;
        u.X(new a(this), 300);
        return;
    L4:
        if (this.q == false) goto L7;
        goto L5
    }

    public void Q(@NonNull com.yy.hiyo.wallet.prop.common.pannel.ui.holder.c r7) {
        super.onViewAttachedToWindow(r7);
        List<com.yy.hiyo.wallet.prop.common.pannel.bean.c> r0 = this.j;
        if (r0 == null) goto L12;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r8 = r0.get(r7.getAdapterPosition());
        long r1 = System.currentTimeMillis();
        if (r8 != null) goto L7;
        return;
    L7:
        if (r8.t() == 1000) goto L9;
        return;
    L9:
        if ((r1 - this.w) <= 1000) goto L15;
        this.w = r1;
        com.yy.hiyo.wallet.prop.gift.statis.a.q0(I());
        return;
    L15:
        return;
    }

    public void T(com.yy.hiyo.wallet.prop.common.pannel.b r1) {
        this.k = r1;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.a
    public void c(@NotNull com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g r1, int r2) {
        this.p = r1;
        this.r = r2;
    }

    public List<com.yy.hiyo.wallet.prop.common.pannel.bean.c> getData() {
        return this.j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (r.f(this.j) == false) goto L5;
        return 0;
    L5:
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r2) {
        return this.j.get(r2).v().getType();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.a
    public void h(com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g r4, com.yy.hiyo.wallet.prop.common.pannel.c r5, String r6, View r7) {
        if (r4 == null) goto L20;
        if (r7 != null) goto L6;
        return;
    L6:
        if (this.m != null) goto L8;
        J();
    L8:
        int[] r8 = new int[2];
        r7.getLocationInWindow(r8);
        if (r8[0] <= 0) goto L11;
    L12:
        boolean r1 = d1.g("key_show_coin_gift_guide", true);
        if (r5 != null) goto L15;
    L17:
        if (r1 == false) goto L22;
        int r9 = w0.d(7.0f);
        this.m.r(r7, BubbleStyle.ArrowDirection.Down, r9);
        d1.u("key_show_coin_gift_guide", false);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033117").p("function_id", "ruby_gift_tips_show").p("room_id", r6));
        return;
    L22:
        return;
    L15:
        if (r5.Q1() == true) goto L17;
        return;
    L11:
        if (r8[1] > 0) goto L12;
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.a
    public boolean i() {
        return this.A;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.a
    public void o(com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g r2, int r3) {
        this.u = true;
        this.o = r2;
        this.s = r3;
        if (this.t == true) goto L5;
        return;
    L5:
        if (this.v == true) goto L9;
        u.U(new RunnableC2506b(this, r2, r3));
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        M((com.yy.hiyo.wallet.prop.common.pannel.ui.holder.c) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return N(r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewAttachedToWindow(@NonNull RecyclerView.a0 r1) {
        Q((com.yy.hiyo.wallet.prop.common.pannel.ui.holder.c) r1);
    }

    public void setData(List<com.yy.hiyo.wallet.prop.common.pannel.bean.c> r2) {
        if (this.j != null) goto L6;
        this.j = new ArrayList();
    L6:
        if (L(r2, this.j) == false) goto L8;
        return;
    L8:
        this.j.clear();
        if (r2 == null) goto L11;
        this.j.addAll(r2);
    L11:
        notifyDataSetChanged();
    }
}
