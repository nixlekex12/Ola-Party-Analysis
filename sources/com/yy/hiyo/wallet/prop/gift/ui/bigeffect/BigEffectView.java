package com.yy.hiyo.wallet.prop.gift.ui.bigeffect;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.c1;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.u0;
import androidx.appcompat.widget.v0;
import androidx.appcompat.widget.x0;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.util.x;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class BigEffectView extends YYFrameLayout implements n {
    private static String s = "BigEffectView";
    private View a;
    private SVGAImageView b;
    private CircleImageView c;
    private CircleImageView d;
    private CircleImageView f;
    private CircleImageView g;
    private ViewGroup h;
    private TextView i;
    private TextView j;
    private TextView k;
    private RecycleImageView l;
    private t m;
    private t n;
    private t o;
    private RecycleImageView p;
    private List<CircleImageView> q;
    private m r;

    class a implements com.opensource.svgaplayer.e {
        final /* synthetic */ BigEffectView a;

        a(BigEffectView r1) {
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
            if (BigEffectView.gc(this.a) == null) goto L6;
            BigEffectView.gc(this.a).b();
            return;
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a a;
        final /* synthetic */ BigEffectView b;

        b(BigEffectView r1, com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r2) {
            com.yy.base.logger.m.e("BigEffectView", r2);
            if (BigEffectView.gc(this.b) == null) goto L6;
            BigEffectView.gc(this.b).b();
            return;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            if (BigEffectView.hc(this.b, this.a) == false) goto L5;
        L6:
            com.opensource.svgaplayer.h r1 = new com.opensource.svgaplayer.h(r3, BigEffectView.jc(this.b, this.a));
            BigEffectView.lc(this.b).setImageDrawable(r1);
        L8:
            if (BigEffectView.lc(this.b) == null) goto L11;
            BigEffectView.lc(this.b).A();
            return;
        L11:
            return;
        L5:
            if (this.a.b != 13) goto L8;
            goto L6
        }
    }

    class c implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ String b;
        final /* synthetic */ SVGADynamicEntity c;
        final /* synthetic */ String d;
        final /* synthetic */ p f;
        final /* synthetic */ BigEffectView g;

        c(BigEffectView r1, List r2, String r3, SVGADynamicEntity r4, String r5, p r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            UserInfoKS r0 = (UserInfoKS) this.a.get(0);
            BigEffectView.mc(this.g, r0.avatar + x1.j(40), this.b, this.c);
            BigEffectView.pc(this.g, this.c, r0.nick, this.d, this.f);
        }
    }

    class d implements com.yy.appbase.service.callback.t {
        final /* synthetic */ String a;
        final /* synthetic */ SVGADynamicEntity b;
        final /* synthetic */ String c;
        final /* synthetic */ p d;
        final /* synthetic */ BigEffectView e;

        d(BigEffectView r1, String r2, SVGADynamicEntity r3, String r4, p r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NonNull @NotNull List<UserInfoKS> r5) {
            if (com.yy.base.utils.r.f(r5) == false) goto L5;
            return;
        L5:
            UserInfoKS r6 = r5.get(0);
            BigEffectView.mc(this.e, r6.avatar + x1.j(40), this.a, this.b);
            BigEffectView.pc(this.e, this.b, r6.nick, this.c, this.d);
        }
    }

    class e implements com.yy.base.imageloader.g.d {
        final /* synthetic */ SVGADynamicEntity a;
        final /* synthetic */ String b;
        final /* synthetic */ BigEffectView c;

        e(BigEffectView r1, SVGADynamicEntity r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r1) {
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r3) {
            this.a.n(r3, this.b);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    class f implements Runnable {
        final /* synthetic */ RecycleImageView a;
        final /* synthetic */ UserInfoKS b;
        final /* synthetic */ BigEffectView c;

        f(BigEffectView r1, RecycleImageView r2, UserInfoKS r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecycleImageView r0 = this.a;
            UserInfoKS r1 = this.b;
            com.yy.base.imageloader.g.R(r0, r1.avatar, com.yy.appbase.ui.utils.b.a(r1.sex));
        }
    }

    class g implements com.yy.appbase.service.callback.t {
        final /* synthetic */ RecycleImageView a;
        final /* synthetic */ BigEffectView b;

        g(BigEffectView r1, RecycleImageView r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r3) {
            if (com.yy.base.utils.r.f(r3) == false) goto L5;
            return;
        L5:
            UserInfoKS r4 = r3.get(0);
            com.yy.base.imageloader.g.R(this.a, r4.avatar, com.yy.appbase.ui.utils.b.a(r4.sex));
        }
    }

    static {
    }

    public BigEffectView(Context r2) {
        super(r2);
        this.q = new ArrayList();
        createView(r2);
    }

    public BigEffectView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.q = new ArrayList();
        createView(r1);
    }

    public BigEffectView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.q = new ArrayList();
        createView(r1);
    }

    private void Ac() {
        if (this.n != null) goto L9;
        int r0 = w0.j(getContext());
        int r1 = w0.g(getContext());
        int r2 = r1 - r0;
        if (this.r.a() == true) goto L8;
        r2 = r2 - com.yy.appbase.f.n;
    L8:
        this.n = new t(r2, r0, r0);
    L9:
        FrameLayout.LayoutParams r3 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        r3.width = this.n.c();
        r3.height = this.n.a();
        r3.topMargin = this.n.b();
        this.b.setLayoutParams(r3);
        FrameLayout.LayoutParams r4 = (FrameLayout.LayoutParams) this.a.getLayoutParams();
        r4.topMargin = this.n.b() - com.yy.appbase.f.e;
        this.a.setLayoutParams(r4);
    }

    private void Bc(com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r5) {
        if (com.yy.base.utils.r.e(r5.u) == false) goto L5;
        return;
    L5:
        if (com.yy.base.utils.r.e(r5.v) == true) goto L9;
        ViewGroup r0 = (ViewGroup) findViewById(R.id.familyLayout);
        TextView r1 = (TextView) findViewById(R.id.familyNameTv);
        RecycleImageView r2 = (RecycleImageView) findViewById(R.id.familyLvIv);
        r0.setVisibility(0);
        this.h.setVisibility(8);
        r1.setText(x.b(r5.u, 6));
        com.yy.base.imageloader.g.Q(r2, r5.v + x1.s(75));
        return;
    }

    private void Cc() {
        if (this.o != null) goto L5;
        this.o = new t(0, w0.j(getContext()), w0.g(getContext()));
    L5:
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        r0.width = this.o.c();
        r0.height = this.o.a();
        r0.topMargin = this.o.b();
        this.b.setLayoutParams(r0);
    }

    private void Ec() {
        if (this.m != null) goto L5;
        this.m = new t(w0.d(140.0f), w0.d(200.0f), w0.d(130.0f));
    L5:
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        r0.width = this.m.c();
        r0.height = this.m.a();
        r0.topMargin = this.m.b();
        this.b.setLayoutParams(r0);
    }

    private boolean Fc(com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r4) {
        if (r4.p != 4) goto L9;
        p r5 = r4.q;
        if (r5 == null) goto L9;
        if (r5.a() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    private void Ic(List<Long> r11, SVGADynamicEntity r12, String r13, String r14, p r15) {
        if (ServiceManagerProxy.d() != null) goto L5;
        return;
    L5:
        if (ServiceManagerProxy.d().U(g0.class) == null) goto L23;
        g0 r1 = (g0) ServiceManagerProxy.d().U(g0.class);
        ArrayList r4 = new ArrayList();
        Iterator<Long> r2 = r11.iterator();
    L9:
        if (r2.hasNext() == false) goto L15;
        UserInfoKS r3 = r1.u3(r2.next().longValue());
        if (r3.ver <= 0) goto L15;
        r4.add(r3);
    L15:
        if (r4.size() != r11.size()) goto L17;
        com.yy.base.taskexecutor.u.W(new c(this, r4, r13, r12, r14, r15));
        return;
    L17:
        ((g0) ServiceManagerProxy.d().U(g0.class)).O6(r11, new d(this, r13, r12, r14, r15));
        return;
    }

    private void Jc(String r3, String r4, SVGADynamicEntity r5) {
        com.yy.base.imageloader.g.H(getContext(), r3, new e(this, r5, r4));
    }

    private void Kc(com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r9) {
        String r1 = r9.d;
        int r2 = 8;
        if (r9.r == false) goto L5;
        int r0 = 8;
    L6:
        int r3 = r9.p;
        if (r3 != 3) goto L10;
        Cc();
    L25:
        r2 = r0;
    L26:
        this.a.setVisibility(r2);
        if (TextUtils.isEmpty(r9.s) == true) goto L30;
        if (r2 != 0) goto L30;
        com.yy.base.imageloader.g.Q(this.p, r9.s);
    L30:
        com.yy.appbase.resource.file.e r7 = new com.yy.appbase.resource.file.e(r1, "", null, -1, null);
        ResPersistUtils.l(this.b, ResPersistUtils.Dir.GIFT_SVGA, r7, new b(this, r9));
        return;
    L10:
        if (r3 != 2) goto L13;
        Ec();
        goto L26
    L13:
        if (r3 == 4) goto L15;
        Ac();
        goto L25
    L15:
        if (Fc(r9) == true) goto L18;
        r2 = r0;
    L18:
        p r4 = r9.q;
        if (r4 != null) goto L21;
    L23:
        Ac();
        goto L26
    L21:
        if (TextUtils.equals("full", r4.b()) == false) goto L23;
        Cc();
        goto L26
    L5:
        r0 = 0;
        goto L6
    }

    private void Mc(String r7, RecycleImageView r8, long r9) {
        if (r9 > 0) goto L5;
        return;
    L5:
        if (ServiceManagerProxy.d() != null) goto L7;
        return;
    L7:
        if (ServiceManagerProxy.d().U(g0.class) == null) goto L17;
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r9);
        if (r2.ver <= 0) goto L12;
        com.yy.base.taskexecutor.u.W(new f(this, r8, r2));
        return;
    L12:
        ((g0) ServiceManagerProxy.d().U(g0.class)).EB(r9, new g(this, r8));
        return;
    }

    private void createView(Context r2) {
        LayoutInflater.from(r2).inflate(R.layout.layout_big_effect, this);
        this.a = findViewById(R.id.top_container);
        this.b = (SVGAImageView) findViewById(R.id.big_effect_svga);
        this.c = (CircleImageView) findViewById(R.id.header_sender);
        this.d = (CircleImageView) findViewById(R.id.header_receiver);
        this.f = (CircleImageView) findViewById(R.id.header_receiver2);
        this.g = (CircleImageView) findViewById(R.id.header_receiver3);
        this.h = (ViewGroup) findViewById(R.id.header_receiver_layout);
        this.i = (TextView) findViewById(R.id.nick_sender);
        this.j = (TextView) findViewById(R.id.nick_receiver);
        this.k = (TextView) findViewById(R.id.count);
        this.p = (RecycleImageView) findViewById(R.id.banner_bg);
        this.l = (RecycleImageView) findViewById(R.id.gift_icon);
        this.q.add(this.d);
        this.q.add(this.f);
        this.q.add(this.g);
        this.b.setLoops(1);
        this.b.setCallback(new a(this));
    }

    static /* synthetic */ m gc(BigEffectView r0) {
        return r0.r;
    }

    private TextPaint getNameTextPaint() {
        TextPaint r0 = new TextPaint();
        r0.setColor(Color.parseColor("#ffee93"));
        r0.setTextSize(20.0f);
        return r0;
    }

    private TextPaint getWishTextPaint() {
        TextPaint r0 = new TextPaint();
        r0.setColor(Color.parseColor("#ffee93"));
        r0.setTextSize(22.0f);
        r0.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        return r0;
    }

    static /* synthetic */ boolean hc(BigEffectView r0, com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r1) {
        return r0.Fc(r1);
    }

    static /* synthetic */ SVGADynamicEntity jc(BigEffectView r0, com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r1) {
        return r0.xc(r1);
    }

    static /* synthetic */ SVGAImageView lc(BigEffectView r0) {
        return r0.b;
    }

    static /* synthetic */ void mc(BigEffectView r0, String r1, String r2, SVGADynamicEntity r3) {
        r0.Jc(r1, r2, r3);
    }

    static /* synthetic */ void pc(BigEffectView r0, SVGADynamicEntity r1, String r2, String r3, p r4) {
        r0.qc(r1, r2, r3, r4);
    }

    private void qc(SVGADynamicEntity r16, String r17, String r18, p r19) {
        CharSequence r6 = TextUtils.ellipsize(r17, wc(r19), w0.d(40.0f), TextUtils.TruncateAt.END);
        r16.q(new StaticLayout(r6, 0, r6.length(), wc(r19), 0, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false), r18);
    }

    @SuppressLint({"NewApi"})
    private StaticLayout.Builder uc(CharSequence r4) {
        return c1.a(x0.a(androidx.appcompat.widget.w0.a(v0.a(u0.a(r4, 0, r4.length(), getNameTextPaint(), 0), Layout.Alignment.ALIGN_NORMAL), 0.0f, 1.0f), false), 1);
    }

    private TextPaint wc(p r3) {
        TextPaint r0 = new TextPaint();
        if (r3 != null) goto L5;
    L7:
        float r1 = 15.0f;
    L8:
        r0.setTextSize(r1);
        if (r3 != null) goto L11;
    L13:
        String r4 = "#ffffff";
    L14:
        r0.setColor(Color.parseColor(r4));
        return r0;
    L11:
        if (TextUtils.isEmpty(r3.c()) == true) goto L13;
        r4 = r3.c();
        goto L14
    L5:
        if (r3.d() <= 0) goto L7;
        r1 = r3.d();
        goto L8
    }

    private SVGADynamicEntity xc(com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r22) {
        SVGADynamicEntity r8 = new SVGADynamicEntity();
        int r0 = r22.a;
        if (r0 != 18020033) goto L5;
    L14:
        CharSequence r10 = TextUtils.ellipsize(r22.i, getNameTextPaint(), w0.d(35.0f), TextUtils.TruncateAt.END);
        CharSequence r1 = TextUtils.ellipsize(r22.g, getNameTextPaint(), w0.d(35.0f), TextUtils.TruncateAt.END);
        String r2 = r22.o;
        if (p1.E(r2) == false) goto L18;
        r2 = com.yy.base.utils.x0.k(R.string.title_greeting_card_default_slogan);
    L18:
        if (Build.VERSION.SDK_INT < 23) goto L20;
        uc(r10);
        r8.q(d1.a(uc(r10)), "name1");
        r8.q(d1.a(uc(r1)), "name2");
    L21:
        r8.q(new StaticLayout(r2, 0, r2.length(), getWishTextPaint(), 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false), "wishes");
        Jc(r22.j + x1.j(40), "head", r8);
    L22:
        return r8;
    L20:
        r8.q(new StaticLayout(r10, 0, r10.length(), getNameTextPaint(), 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false), "name1");
        r8.q(new StaticLayout(r1, 0, r1.length(), getNameTextPaint(), 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false), "name2");
        goto L21
    L5:
        if (r0 == 18020034) goto L14;
        if (Fc(r22) == false) goto L22;
        qc(r8, com.yy.base.utils.x0.k(R.string.btn_gift_panel_send), "give", null);
        if (e0.i() == false) goto L12;
        SVGADynamicEntity r3 = r8;
        Ic(Collections.singletonList(Long.valueOf(r22.f)), r3, "recipient_profile", "recipient_nickname", r22.q);
        long r4 = r22.h;
    L13:
        Ic(Collections.singletonList(Long.valueOf(r4)), r3, "giver_profile", "giver_nickname", r22.q);
        goto L22
    L12:
        r3 = r8;
        Ic(Collections.singletonList(Long.valueOf(r22.h)), r3, "recipient_profile", "recipient_nickname", r22.q);
        r4 = r22.f;
        goto L13
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.bigeffect.n
    public void Z8(com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r7) {
        if (r7 != null) goto L5;
    L30:
        m r8 = this.r;
        if (r8 == null) goto L33;
        r8.b();
    L33:
        com.yy.base.logger.m.d(s, "start return", new Object[0]);
        return;
    L5:
        if (TextUtils.isEmpty(r7.d) == true) goto L30;
        com.yy.base.logger.m.l(s, "start %s", new Object[]{r7.d});
        if (r7.b != 11) goto L10;
        Bc(r7);
    L10:
        this.i.setText(r7.g);
        String r1 = r7.i;
        List<com.yy.hiyo.wallet.base.revenue.gift.bean.f> r3 = r7.k;
        if (r3 != null) goto L13;
    L15:
        this.j.setText(r1);
        this.k.setText(com.yy.base.utils.x0.l(R.string.short_tips_gift_combo, new Object[]{Integer.valueOf(r7.c)}));
        com.yy.base.imageloader.g.R(this.l, r7.l, R.drawable.icon_gift_default);
        Mc(r7.j, this.c, r7.f);
        List<com.yy.hiyo.wallet.base.revenue.gift.bean.f> r2 = r7.k;
        if (r2 != null) goto L18;
    L28:
        Kc(r7);
        return;
    L18:
        if (r2.size() <= 0) goto L28;
        int r4 = 0;
    L21:
        if (r4 >= r7.k.size()) goto L28;
        com.yy.hiyo.wallet.base.revenue.gift.bean.f r5 = r7.k.get(r4);
        if (r5 == null) goto L27;
        long r6 = r5.b();
        if (r4 >= this.q.size()) goto L28;
        Mc("", this.q.get(r4), r6);
        this.q.get(r4).setVisibility(0);
    L27:
        r4 = r4 + 1;
        goto L21
    L13:
        if (r3.size() <= 1) goto L15;
        r1 = com.yy.base.utils.x0.k(R.string.tips_recv_all);
        goto L15
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.bigeffect.n
    @NotNull
    public ViewGroup getContentView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.bigeffect.n
    public void setPresenter(m r1) {
        this.r = r1;
    }
}
