package com.yy.hiyo.wallet.prop.gift.ui.bigeffect;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.alphaplayer.AlphaVideoPlayer;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class j extends YYFrameLayout implements n {
    private View a;
    public YYFrameLayout b;
    private CircleImageView c;
    private CircleImageView d;
    private CircleImageView f;
    private CircleImageView g;
    private TextView h;
    private TextView i;
    private TextView j;
    private RecycleImageView k;
    public SVGAImageView l;

    @Nullable
    private RecycleImageView m;

    @NotNull
    private final List<CircleImageView> n;

    @Nullable
    private m o;

    @Nullable
    private AlphaVideoPlayer p;
    private boolean q;

    @NotNull
    private final TextPaint r;
    private long s;
    private boolean t;
    private boolean u;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ String a;
        final /* synthetic */ j b;
        final /* synthetic */ com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a c;
        final /* synthetic */ GiftItemInfo.ReplaceConfig d;

        a(String r1, j r2, com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r3, GiftItemInfo.ReplaceConfig r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "Failed to load replace svga[" + this.a + ']', new Object[0]);
            this.b.Vc();
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r12) {
            Intrinsics.checkNotNullParameter(r12, "entity");
            com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "loadGiftInfoSvga finished [" + this.a + ']', new Object[0]);
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            j r3 = this.b;
            String r5 = x0.k(R.string.btn_gift_panel_send);
            Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.btn_gift_panel_send)");
            j.Sc(r3, r0, r5, "give", 0, null, 24, null);
            boolean r1 = e0.i();
            j r4 = this.b;
            if (r1 == false) goto L5;
            SVGADynamicEntity r6 = r0;
            j.pc(r4, this.c.f, r6, "recipient_profile", "recipient_nickname", this.d);
            j r7 = this.b;
            long r8 = this.c.h;
        L6:
            j.pc(r7, r8, r6, "giver_profile", "giver_nickname", this.d);
            this.b.getGiftInfoSvga().setImageDrawable(new com.opensource.svgaplayer.h(r12, r0));
            j.uc(this.b, true);
            this.b.Vc();
            return;
        L5:
            r6 = r0;
            j.pc(r4, this.c.h, r6, "recipient_profile", "recipient_nickname", this.d);
            r7 = this.b;
            r8 = this.c.f;
            goto L6
        }
    }

    public static final class b implements com.yy.appbase.service.callback.t {
        final /* synthetic */ RecycleImageView a;

        b(RecycleImageView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfo");
            if (com.yy.base.utils.r.f(r3) == false) goto L5;
            return;
        L5:
            UserInfoKS r4 = r3.get(0);
            com.yy.base.imageloader.g.R(this.a, r4.avatar, com.yy.appbase.ui.utils.b.a(r4.sex));
        }
    }

    public static final class c implements com.yy.appbase.service.callback.t {
        final /* synthetic */ j a;
        final /* synthetic */ String b;
        final /* synthetic */ SVGADynamicEntity c;
        final /* synthetic */ String d;
        final /* synthetic */ GiftItemInfo.ReplaceConfig e;

        c(j r1, String r2, SVGADynamicEntity r3, String r4, GiftItemInfo.ReplaceConfig r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r11) {
            Intrinsics.checkNotNullParameter(r11, "userInfo");
            if (com.yy.base.utils.r.f(r11) == false) goto L5;
            return;
        L5:
            UserInfoKS r12 = r11.get(0);
            j.qc(this.a, r12.avatar + x1.j(40), this.b, this.c);
            j r4 = this.a;
            SVGADynamicEntity r5 = this.c;
            String r6 = r12.nick;
            Intrinsics.checkNotNullExpressionValue(r6, "userInfoBean.nick");
            j.wc(r4, r5, r6, this.d, this.e.getTextSize(), this.e.getTextColor());
        }
    }

    public static final class d implements com.yy.base.imageloader.g.d {
        final /* synthetic */ SVGADynamicEntity a;
        final /* synthetic */ String b;

        d(SVGADynamicEntity r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@NotNull Bitmap r3) {
            Intrinsics.checkNotNullParameter(r3, "bitmap");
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

    public static final class e extends com.yy.hiyo.video.base.player.g {
        final /* synthetic */ j a;
        final /* synthetic */ int b;
        final /* synthetic */ com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a c;

        e(j r1, int r2, com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void k(j r0) {
            l(r0);
        }

        private static final void l(j r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            m r0 = j.lc(r1);
            if (r0 == null) goto L5;
            r0.b();
        L5:
            r1.Ac();
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void a(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, long r4) {
            Intrinsics.checkNotNullParameter(r2, "player");
            super.a(r2, r3, r4);
            if (r3 != 3) goto L6;
            j.xc(this.a, r4);
            return;
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void b(@NotNull com.yy.hiyo.video.base.player.b r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "player");
            super.b(r2, r3);
            this.a.Nc(r3);
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void c(@NotNull com.yy.hiyo.video.base.player.b r4) {
            Intrinsics.checkNotNullParameter(r4, "player");
            com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "onPlayComplete " + com.yy.base.g.a(), new Object[0]);
            int r5 = com.yy.base.g.a();
            if (r5 != 2) goto L5;
            long r0 = 100;
        L9:
            final j r6 = this.a;
            com.yy.base.taskexecutor.u.X(new k(r6), r0);
            return;
        L5:
            if (r5 == 3) goto L7;
            r0 = 150;
            goto L9
        L7:
            r0 = 10;
            goto L9
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void f(@NotNull com.yy.hiyo.video.base.player.b r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "player");
            com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "onPlayerError what: %d, extra: %d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5)});
            m r6 = j.lc(this.a);
            if (r6 == null) goto L5;
            r6.b();
        L5:
            this.a.Ac();
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void h(@NotNull com.yy.hiyo.video.base.player.b r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "player");
            com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "onPlayFirstFrameShow ", new Object[0]);
            View r5 = j.mc(this.a);
            if (r5 != null) goto L5;
            Intrinsics.x("topContainerView");
            r5 = null;
        L5:
            r5.setVisibility(this.b);
            if (TextUtils.isEmpty(this.c.s) == false) goto L8;
        L10:
            this.a.Nc(0);
            return;
        L8:
            if (this.b != 0) goto L10;
            com.yy.base.imageloader.g.Q(j.jc(this.a), this.c.s);
            goto L10
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void j(@NotNull com.yy.hiyo.video.base.player.b r1, int r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "player");
            this.a.Mc(r1, r2);
        }
    }

    public j(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.n = new ArrayList();
        this.r = new TextPaint();
        createView(r2);
    }

    private final void Cc(com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r13) {
        String r0 = r13.t.d();
        GiftItemInfo.ReplaceConfig r10 = r13.t.c();
        if (r0.length() <= 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == true) goto L8;
    L12:
        Vc();
        return;
    L8:
        if (r10.getReplaceType() != GiftItemInfo.ReplaceConfig.DEFAULT_REPLACE_TYPE) goto L10;
    L11:
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "loadGiftInfoSvga[" + r0 + ']', new Object[0]);
        ResPersistUtils.l(getGiftInfoSvga(), ResPersistUtils.Dir.GIFT_SVGA, new com.yy.appbase.resource.file.e(r0, "", null, -1, null, 16, null), new a(r0, this, r13, r10));
        return;
    L10:
        if (r10.getReplaceType() != GiftItemInfo.ReplaceConfig.SAME_MP4_REPLACE_TYPE) goto L12;
    L5:
        r1 = false;
        goto L6
    }

    private final void Ec(final RecycleImageView r8, long r9) {
        if (r9 > 0) goto L5;
        return;
    L5:
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L10;
        g0 r4 = (g0) r3.U(g0.class);
        if (r4 == null) goto L10;
        final UserInfoKS r5 = r4.u3(r9);
    L11:
        if (r5 != null) goto L13;
    L15:
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L22;
        g0 r0 = (g0) r1.U(g0.class);
        if (r0 == null) goto L23;
        r0.EB(r9, new b(r8));
        return;
    L23:
        return;
    L22:
        return;
    L13:
        if (r5.ver <= 0) goto L15;
        com.yy.base.taskexecutor.u.W(new h(r8, r5));
        return;
    L10:
        r5 = null;
        goto L11
    }

    private static final void Fc(RecycleImageView r1, UserInfoKS r2) {
        Intrinsics.checkNotNullParameter(r1, "$imageView");
        com.yy.base.imageloader.g.R(r1, r2.avatar, com.yy.appbase.ui.utils.b.a(r2.sex));
    }

    private final void Ic(long r10, final SVGADynamicEntity r12, final String r13, final String r14, final GiftItemInfo.ReplaceConfig r15) {
        if (ServiceManagerProxy.d() == null) goto L12;
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        if (r1.U(g0.class) == null) goto L14;
        c0 r2 = ServiceManagerProxy.d();
        Intrinsics.e(r2);
        final UserInfoKS r4 = ((g0) r2.U(g0.class)).u3(r10);
        Intrinsics.checkNotNullExpressionValue(r4, "getServiceManager()!!.ge…       ).getUserInfo(uid)");
        if (r4.ver <= 0) goto L10;
        com.yy.base.taskexecutor.u.W(new i(this, r4, r13, r12, r14, r15));
        return;
    L10:
        c0 r3 = ServiceManagerProxy.d();
        Intrinsics.e(r3);
        ((g0) r3.U(g0.class)).EB(r10, new c(this, r13, r12, r14, r15));
        return;
    L14:
        return;
    }

    private static final void Jc(j r7, UserInfoKS r8, String r9, SVGADynamicEntity r10, String r11, GiftItemInfo.ReplaceConfig r12) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$userInfoKS");
        Intrinsics.checkNotNullParameter(r9, "$key");
        Intrinsics.checkNotNullParameter(r10, "$dynamicEntity");
        Intrinsics.checkNotNullParameter(r11, "$nickKey");
        Intrinsics.checkNotNullParameter(r12, "$replaceConfig");
        r7.Kc(r8.avatar + x1.j(40), r9, r10);
        String r3 = r8.nick;
        Intrinsics.checkNotNullExpressionValue(r3, "userInfoKS.nick");
        r7.Oc(r10, r3, r11, r12.getTextSize(), r12.getTextColor());
    }

    private final void Kc(String r3, String r4, SVGADynamicEntity r5) {
        com.yy.base.imageloader.g.H(getContext(), r3, new d(r5, r4));
    }

    private final void Oc(SVGADynamicEntity r15, String r16, String r17, int r18, String r19) {
        Tc(this.r, r18, r19);
        CharSequence r5 = TextUtils.ellipsize(r16, this.r, w0.d(40.0f), TextUtils.TruncateAt.END);
        r15.q(new StaticLayout(r5, 0, r5.length(), this.r, 0, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false), r17);
    }

    static /* synthetic */ void Sc(j r6, SVGADynamicEntity r7, String r8, String r9, int r10, String r11, int r12, Object r13) {
        if (r13 != null) goto L13;
        if ((r12 & 8) == 0) goto L6;
        int r4 = 0;
    L8:
        if ((r12 & 16) == 0) goto L10;
        r11 = null;
    L10:
        r6.Oc(r7, r8, r9, r4, r11);
        return;
    L6:
        r4 = r10;
        goto L8
    L13:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTextForSvga");
    }

    private final void Tc(TextPaint r1, int r2, String r3) {
        if (r2 <= 0) goto L4;
        float r4 = r2;
    L5:
        r1.setTextSize(r4);
        if (r3 != null) goto L8;
    L11:
        boolean r5 = true;
    L12:
        if (r5 == false) goto L14;
        int r6 = -1;
    L15:
        r1.setColor(r6);
        return;
    L14:
        r6 = Color.parseColor(r3);
        goto L15
    L8:
        if (r3.length() == 0) goto L11;
        r5 = false;
        goto L12
    L4:
        r4 = 15.0f;
        goto L5
    }

    private final void Uc(com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r7) {
        if (this.p == null) goto L7;
        com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "showVideo last play is not finish?", new Object[0]);
        AlphaVideoPlayer r0 = this.p;
        if (r0 == null) goto L7;
        r0.destroy();
    L7:
        this.s = 0;
        if (r7.r == false) goto L10;
    L13:
        int r1 = 8;
    L14:
        setLocation(r7);
        this.p = new AlphaVideoPlayer(null, 1, null);
        if (CommonExtensionsKt.k(r7.t.d()) == false) goto L20;
        AlphaVideoPlayer r2 = this.p;
        if (r2 == null) goto L20;
        r2.O(true);
    L20:
        AlphaVideoPlayer r3 = this.p;
        if (r3 == null) goto L24;
        r3.N(com.yy.hiyo.video.base.player.f.b.a.b());
    L24:
        AlphaVideoPlayer r4 = this.p;
        if (r4 == null) goto L28;
        r4.G(getGiftVideoEffectContainer(), r7.t.b(), false, new e(this, r1, r7));
        return;
    L28:
        return;
    L10:
        if (CommonExtensionsKt.k(r7.t.d()) == true) goto L13;
        r1 = 0;
        goto L14
    }

    private final void createView(Context r3) {
        LayoutInflater.from(r3).inflate(R.layout.layout_big_effect_video, this);
        View r4 = findViewById(R.id.top_container);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.top_container)");
        this.a = r4;
        View r5 = findViewById(R.id.gift_video_effect_container);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.gift_video_effect_container)");
        setGiftVideoEffectContainer((YYFrameLayout) r5);
        View r6 = findViewById(R.id.header_sender);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.header_sender)");
        this.c = (CircleImageView) r6;
        View r7 = findViewById(R.id.header_receiver);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.header_receiver)");
        this.d = (CircleImageView) r7;
        View r8 = findViewById(R.id.header_receiver2);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.header_receiver2)");
        this.f = (CircleImageView) r8;
        View r9 = findViewById(R.id.header_receiver3);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.header_receiver3)");
        this.g = (CircleImageView) r9;
        View r10 = findViewById(R.id.nick_sender);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.nick_sender)");
        this.h = (TextView) r10;
        View r11 = findViewById(R.id.nick_receiver);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.nick_receiver)");
        this.i = (TextView) r11;
        View r12 = findViewById(R.id.count);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.count)");
        this.j = (TextView) r12;
        this.m = (RecycleImageView) findViewById(R.id.banner_bg);
        View r13 = findViewById(R.id.gift_icon);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.gift_icon)");
        this.k = (RecycleImageView) r13;
        View r14 = findViewById(R.id.svga_gift_info);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.svga_gift_info)");
        setGiftInfoSvga((SVGAImageView) r14);
        List<CircleImageView> r15 = this.n;
        CircleImageView r0 = this.d;
        CircleImageView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("receiverHeader");
        r0 = null;
    L5:
        r15.add(r0);
        List<CircleImageView> r16 = this.n;
        CircleImageView r2 = this.f;
        if (r2 != null) goto L8;
        Intrinsics.x("receiverHeader2");
        r2 = null;
    L8:
        r16.add(r2);
        List<CircleImageView> r17 = this.n;
        CircleImageView r18 = this.g;
        if (r18 != null) goto L11;
        Intrinsics.x("receiverHeader3");
    L12:
        r17.add(r1);
        return;
    L11:
        r1 = r18;
        goto L12
    }

    public static /* synthetic */ void gc(j r0, UserInfoKS r1, String r2, SVGADynamicEntity r3, String r4, GiftItemInfo.ReplaceConfig r5) {
        Jc(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void hc(RecycleImageView r0, UserInfoKS r1) {
        Fc(r0, r1);
    }

    public static final /* synthetic */ RecycleImageView jc(j r0) {
        return r0.m;
    }

    public static final /* synthetic */ m lc(j r0) {
        return r0.o;
    }

    public static final /* synthetic */ View mc(j r0) {
        return r0.a;
    }

    public static final /* synthetic */ void pc(j r0, long r1, SVGADynamicEntity r3, String r4, String r5, GiftItemInfo.ReplaceConfig r6) {
        r0.Ic(r1, r3, r4, r5, r6);
    }

    public static final /* synthetic */ void qc(j r0, String r1, String r2, SVGADynamicEntity r3) {
        r0.Kc(r1, r2, r3);
    }

    private final void setHeaderImage(com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r7) {
        CircleImageView r0 = this.c;
        if (r0 != null) goto L5;
        Intrinsics.x("senderHeader");
        r0 = null;
    L5:
        Ec(r0, r7.f);
        if (com.yy.base.utils.r.f(r7.k) == false) goto L8;
        return;
    L8:
        int r1 = r7.k.size();
        int r2 = 0;
    L9:
        if (r2 >= r1) goto L16;
        com.yy.hiyo.wallet.base.revenue.gift.bean.f r3 = r7.k.get(r2);
        if (r3 == null) goto L15;
        long r4 = r3.b();
        if (r2 >= this.n.size()) goto L21;
        Ec(this.n.get(r2), r4);
        this.n.get(r2).setVisibility(0);
        goto L15
    L21:
        return;
    L15:
        r2 = r2 + 1;
        goto L9
    }

    private final void setLocation(com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r11) {
        int r0 = w0.j(getContext());
        int r1 = w0.g(getContext());
        l r2 = r11.t;
        View r3 = null;
        if (r2 == null) goto L5;
        String r4 = r2.a();
    L7:
        if (Intrinsics.c(r4, "full") == false) goto L10;
        t r5 = new t(0, r0, r1);
    L21:
        ViewGroup.LayoutParams r6 = getGiftVideoEffectContainer().getLayoutParams();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r7 = (FrameLayout.LayoutParams) r6;
        r7.width = r5.c();
        r7.height = r5.a();
        r7.topMargin = r5.b();
        getGiftVideoEffectContainer().setLayoutParams(r7);
        String r8 = r11.t.c().getSvgaSize();
        ViewGroup.LayoutParams r9 = getGiftInfoSvga().getLayoutParams();
        Intrinsics.f(r9, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r10 = (FrameLayout.LayoutParams) r9;
        if (Bc(r11) == false) goto L24;
        r10.width = r5.c();
        r10.height = r5.a();
        r10.topMargin = r5.b();
        return;
    L24:
        boolean r12 = Intrinsics.c(r8, "full");
        r10.width = -1;
        if (r12 == false) goto L27;
        r10.height = -1;
        r10.topMargin = 0;
        return;
    L27:
        r10.height = (r0 * 400) / 720;
        r10.topMargin = (r1 * 100) / 1280;
        return;
    L10:
        if (this.q == false) goto L12;
        int r13 = r1 - r0;
    L13:
        View r14 = this.a;
        if (r14 != null) goto L16;
        Intrinsics.x("topContainerView");
        r14 = null;
    L16:
        ViewGroup.LayoutParams r15 = r14.getLayoutParams();
        Intrinsics.f(r15, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r16 = (FrameLayout.LayoutParams) r15;
        r16.topMargin = r13 - com.yy.appbase.f.e;
        View r17 = this.a;
        if (r17 != null) goto L19;
        Intrinsics.x("topContainerView");
    L20:
        r3.setLayoutParams(r16);
        r5 = new t(r13, r0, r0);
        goto L21
    L19:
        r3 = r17;
        goto L20
    L12:
        r13 = (r1 - r0) - com.yy.appbase.f.n;
        goto L13
    L5:
        r4 = null;
        goto L7
    }

    public static final /* synthetic */ void uc(j r0, boolean r1) {
        r0.t = r1;
    }

    public static final /* synthetic */ void wc(j r0, SVGADynamicEntity r1, String r2, String r3, int r4, String r5) {
        r0.Oc(r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void xc(j r0, long r1) {
        r0.s = r1;
    }

    public final void Ac() {
        this.t = false;
        this.u = false;
        getGiftInfoSvga().I();
        AlphaVideoPlayer r0 = this.p;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        this.p = null;
    }

    public boolean Bc(@Nullable com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r3) {
        if (r3 == null) goto L12;
        l r4 = r3.t;
        if (r4 == null) goto L13;
        GiftItemInfo.ReplaceConfig r5 = r4.c();
        if (r5 != null) goto L9;
        return false;
    L9:
        if (r5.getReplaceType() != GiftItemInfo.ReplaceConfig.SAME_MP4_REPLACE_TYPE) goto L15;
        return true;
    L15:
        return false;
    L13:
        return false;
    L12:
        return false;
    }

    public void Mc(@NotNull com.yy.hiyo.video.base.player.b r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "player");
    }

    public void Nc(long r4) {
        if (this.t == true) goto L5;
        return;
    L5:
        if (this.u == true) goto L9;
        getGiftInfoSvga().H(r4 / this.s, true);
        this.u = true;
        return;
    }

    public void Vc() {
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.bigeffect.n
    public void Z8(@NotNull com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r7) {
        Intrinsics.checkNotNullParameter(r7, "playInfo");
        l r0 = r7.t;
        if (r0 != null) goto L5;
    L28:
        m r8 = this.o;
        if (r8 == null) goto L31;
        r8.b();
    L31:
        com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "start return", new Object[0]);
        return;
    L5:
        if (TextUtils.isEmpty(r0.b()) == true) goto L28;
        String r1 = r7.t.d();
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "start giftVideoUrl:" + r7.t.b() + ", replaceSvga:" + r1, new Object[0]);
        Cc(r7);
        TextView r2 = this.h;
        RecycleImageView r3 = null;
        if (r2 != null) goto L10;
        Intrinsics.x("senderNick");
        r2 = null;
    L10:
        r2.setText(r7.g);
        TextView r4 = this.i;
        if (r4 != null) goto L13;
        Intrinsics.x("receiverNick");
        r4 = null;
    L13:
        List<com.yy.hiyo.wallet.base.revenue.gift.bean.f> r5 = r7.k;
        if (r5 != null) goto L16;
    L18:
        String r6 = r7.i;
    L19:
        r4.setText(r6);
        TextView r9 = this.j;
        if (r9 != null) goto L22;
        Intrinsics.x("count");
        r9 = null;
    L22:
        r9.setText(x0.l(R.string.short_tips_gift_combo, new Object[]{Integer.valueOf(r7.c)}));
        RecycleImageView r10 = this.k;
        if (r10 != null) goto L25;
        Intrinsics.x("giftIcon");
    L26:
        com.yy.base.imageloader.g.R(r3, r7.l, R.drawable.icon_gift_default);
        setHeaderImage(r7);
        Uc(r7);
        return;
    L25:
        r3 = r10;
        goto L26
    L16:
        if (r5.size() <= 1) goto L18;
        r6 = x0.k(R.string.tips_recv_all);
        goto L19
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.bigeffect.n
    @NotNull
    public ViewGroup getContentView() {
        return this;
    }

    @NotNull
    public final SVGAImageView getGiftInfoSvga() {
        SVGAImageView r0 = this.l;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("giftInfoSvga");
        return null;
    }

    @NotNull
    public final YYFrameLayout getGiftVideoEffectContainer() {
        YYFrameLayout r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("giftVideoEffectContainer");
        return null;
    }

    @Nullable
    protected final AlphaVideoPlayer getMVideoPlayer() {
        return this.p;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setGiftInfoSvga(@NotNull SVGAImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.l = r2;
    }

    public final void setGiftVideoEffectContainer(@NotNull YYFrameLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    protected final void setMVideoPlayer(@Nullable AlphaVideoPlayer r1) {
        this.p = r1;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.bigeffect.n
    public void setPresenter(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "iPresenter");
        this.o = r2;
        this.q = r2.a();
    }
}
