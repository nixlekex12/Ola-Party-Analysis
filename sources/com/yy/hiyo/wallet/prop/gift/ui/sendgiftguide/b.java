package com.yy.hiyo.wallet.prop.gift.ui.sendgiftguide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.util.x;
import com.yy.base.imageloader.k;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.wallet.base.giftbox.f;
import com.yy.hiyo.wallet.base.revenue.gift.GiftType;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.g;
import com.yy.hiyo.wallet.base.revenue.gift.bean.m;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.hiyo.wallet.prop.common.pannel.y;
import com.yy.hiyo.wallet.prop.handler.i;
import com.yy.weight.span.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class b implements com.yy.appbase.basecontract.a, com.yy.hiyo.wallet.prop.gift.ui.sendgiftguide.a {
    private Context a;
    private com.yy.hiyo.wallet.base.revenue.gift.event.d b;
    private d c;
    private GiftHandlerParam d;
    private g f;
    private com.yy.hiyo.wallet.prop.gift.model.a g;
    private y h;
    private i i;
    private volatile boolean j;
    private volatile m k;
    private int[] l;
    private boolean m;
    private String n;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.e(this.a) == true) goto L5;
            return;
        L5:
            if (b.f(this.a) == null) goto L9;
            b r0 = this.a;
            b.g(r0, b.f(r0));
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.ui.sendgiftguide.b$b, reason: collision with other inner class name */
    class RunnableC2535b implements Runnable {
        final /* synthetic */ UserInfoKS a;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.param.b b;
        final /* synthetic */ GiftItemInfo c;
        final /* synthetic */ b d;

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.ui.sendgiftguide.b$b$a */
        class a implements com.yy.base.imageloader.g.d {
            final /* synthetic */ SpannableString a;
            final /* synthetic */ int b;
            final /* synthetic */ int c;
            final /* synthetic */ RunnableC2535b d;

            a(RunnableC2535b r1, SpannableString r2, int r3, int r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // com.hiyo.hgimage.api.g
            public void onLoadFailed(Exception r1) {
            }

            @Override // com.yy.base.imageloader.g.d
            public void onResourceReady(Bitmap r5) {
                if (r5 == null) goto L5;
                BitmapDrawable r0 = new BitmapDrawable(r5);
                r0.setBounds(0, 0, w0.d(25.0f), w0.d(25.0f));
                h r6 = new h(r0, 2, 0.0f);
                SpannableString r1 = this.a;
                int r2 = this.b;
                r1.setSpan(r6, r2, this.c + r2, 1);
                b.j(this.d.d).S(this.d.b.c(), this.a);
                return;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.yy.base.imageloader.g.d
            public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                k.a(this, r1, r2, r3);
            }

            @Override // com.hiyo.hgimage.api.g
            public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                k.b(this, r1, r2, r3);
            }
        }

        RunnableC2535b(b r1, UserInfoKS r2, com.yy.hiyo.wallet.base.revenue.gift.param.b r3, GiftItemInfo r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            int r0 = com.yy.appbase.abtest.localab.g.i(b.h(this.d).length);
            e r1 = new e(this.d, this.a.uid);
            new e(this.d, this.b.p());
            String r2 = x0.k(b.h(this.d)[r0]);
            int r3 = r2.indexOf("【用户昵称】");
            if (r3 == (-1)) goto L5;
            r2 = r2.replace("【用户昵称】", this.a.nick);
        L5:
            SpannableString r4 = new SpannableString(r2);
            if (r3 == (-1)) goto L8;
            int r5 = r2.indexOf(this.a.nick);
            r4.setSpan(r1, r5, this.a.nick.length() + r5, 33);
        L8:
            int r6 = r2.indexOf("【礼物icon】");
            if (r6 == (-1)) goto L11;
            com.yy.base.imageloader.g.H(b.i(this.d), this.c.getStaticIcon() + x1.s(75), new a(this, r4, r6, 8));
            return;
        L11:
            b.j(this.d).S(this.b.c(), r4);
        }
    }

    class c implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.param.b a;
        final /* synthetic */ b b;

        c(b r1, com.yy.hiyo.wallet.base.revenue.gift.param.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.j(this.b).b(this.a.p(), "feiwen");
        }
    }

    public static final class d implements Comparator<GiftItemInfo> {
        public d() {
        }

        public int a(GiftItemInfo r5, GiftItemInfo r6) {
            if (r5 == null) goto L13;
            if (r6 == null) goto L13;
            long r1 = com.yy.hiyo.wallet.base.revenue.gift.c.o(r5);
            long r7 = com.yy.hiyo.wallet.base.revenue.gift.c.o(r6);
            if (r1 >= r7) goto L9;
            return -1;
        L9:
            if (r1 != r7) goto L11;
            return 0;
        L11:
            return 1;
        L13:
            return 0;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(GiftItemInfo r1, GiftItemInfo r2) {
            return a(r1, r2);
        }
    }

    private final class e extends ClickableSpan {
        private long a;
        final /* synthetic */ b b;

        e(b r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View r3) {
            b.j(this.b).k0(this.a);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint r2) {
            r2.setColor(-1);
            r2.setUnderlineText(false);
        }
    }

    public b(@NonNull ViewGroup r2, @NonNull i r3, @NonNull GiftHandlerParam r4, @NonNull y r5) {
        this.l = new int[]{R.string.tips_return_public_screen_a, R.string.tips_return_public_screen_b, R.string.tips_return_public_screen_c, R.string.tips_return_public_screen_d, R.string.tips_return_public_screen_e, R.string.tips_return_public_screen_f, R.string.tips_return_public_screen_g};
        this.d = r4;
        this.h = r5;
        this.i = r3;
        this.a = r2.getContext();
        this.b = r4.getBehavior();
        this.g = new com.yy.hiyo.wallet.prop.gift.model.a();
        this.c = new d();
    }

    static /* synthetic */ boolean e(b r0) {
        return r0.j;
    }

    static /* synthetic */ m f(b r0) {
        return r0.k;
    }

    static /* synthetic */ void g(b r0, m r1) {
        r0.l(r1);
    }

    static /* synthetic */ int[] h(b r0) {
        return r0.l;
    }

    static /* synthetic */ Context i(b r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.d j(b r0) {
        return r0.b;
    }

    private GiftItemInfo k(int r10) {
        GiftItemInfo r3 = null;
        if (r10 != GiftType.c) goto L17;
        List<GiftItemInfo> r11 = this.i.h(com.yy.appbase.account.b.n(), 1805);
        if (r.f(r11) == true) goto L68;
        Iterator<GiftItemInfo> r12 = r11.iterator();
    L8:
        if (r12.hasNext() == false) goto L72;
        GiftItemInfo r0 = r12.next();
        if (r0 == null) goto L8;
        if (r0.getType() != 10) goto L8;
        if (r0.getCount() <= 0) goto L8;
    L43:
        return r0;
    L72:
        return null;
    L68:
        return null;
    L17:
        if (r10 != GiftType.d) goto L69;
        List<GiftItemInfo> r13 = this.i.h(com.yy.appbase.account.b.n(), 1805);
        if (r.f(r13) == true) goto L32;
        ArrayList r1 = new ArrayList(r13);
        Collections.sort(r1, this.c);
        Iterator r14 = r1.iterator();
    L22:
        if (r14.hasNext() == false) goto L32;
        GiftItemInfo r2 = (GiftItemInfo) r14.next();
        if (r2 == null) goto L22;
        if (r2.getType() == 10) goto L22;
        if (r2.getCount() <= 0) goto L22;
        if (com.yy.hiyo.wallet.base.revenue.gift.c.o(r2) > 50) goto L22;
        r3 = r2;
    L32:
        if (r3 != null) goto L70;
        ArrayList r15 = new ArrayList(this.i.b(this.d.getChannelId(), 1805));
        if (r.f(r15) == true) goto L71;
        Collections.sort(r15, this.c);
        Iterator r16 = r15.iterator();
    L37:
        if (r16.hasNext() == false) goto L73;
        r0 = (GiftItemInfo) r16.next();
        if (r0 == null) goto L37;
        if (r0.getType() == 10) goto L37;
    L73:
        return r3;
    L71:
        return r3;
    L70:
        return r3;
    L69:
        return null;
    }

    private void l(m r11) {
        if (r11 != null) goto L5;
        return;
    L5:
        GiftItemInfo r4 = null;
        UserInfoKS r1 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r11.c(), null);
        int r8 = 0;
        if (r11.c() != 0) goto L11;
        com.yy.base.featurelog.d.b("FTSendGiftGuide", "handleGuideInfo, guide type : RETURN", new Object[0]);
        GiftItemInfo r2 = k(GiftType.d);
        r8 = 2;
        if (this.f == null) goto L10;
        r1 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(this.f.j(), null);
    L10:
        this.f = null;
        r4 = r2;
    L17:
        o(r11, r1, r8, r4);
        return;
    L11:
        int r0 = r11.a();
        int r3 = GiftType.c;
        if (r0 != r3) goto L14;
        com.yy.base.featurelog.d.b("FTSendGiftGuide", "handleGuideInfo, guide type : FREE", new Object[0]);
        r4 = k(r3);
        goto L17
    L14:
        int r5 = r11.a();
        int r6 = GiftType.d;
        if (r5 != r6) goto L17;
        com.yy.base.featurelog.d.b("FTSendGiftGuide", "handleGuideInfo, guide type : UNFREE", new Object[0]);
        r4 = k(r6);
        r8 = 1;
        goto L17
    }

    private void m(com.yy.hiyo.wallet.base.revenue.gift.param.b r7, GiftItemInfo r8) {
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.c() == null) goto L14;
        if (r8 == null) goto L15;
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.uid == r7.p()) goto L17;
        this.m = true;
        u.X(new RunnableC2535b(this, r0, r7, r8), 5000);
        u.X(new c(this, r7), 3000);
        return;
    L17:
        return;
    L15:
        return;
    }

    private void o(m r17, UserInfoKS r18, int r19, GiftItemInfo r20) {
        if (r20 == null) goto L32;
        if (r18 != null) goto L6;
        return;
    L6:
        if (r19 == 1) goto L8;
    L10:
        com.yy.hiyo.wallet.base.revenue.gift.param.b r6 = new com.yy.hiyo.wallet.base.revenue.gift.param.b();
        r6.n(r18);
        if (r18.uid != this.d.getAnchorUid()) goto L13;
        r6.o(1);
    L13:
        this.g.k(r17, null);
        String r4 = x.b(r20.getName(), 7);
        String r1 = x.b(r18.nick, 7);
        if (r19 != 0) goto L18;
        String r2 = String.format(x0.k(R.string.tips_send_gift_guide_host), new Object[]{r4});
    L28:
        f r3 = new f(0, r2, "", "", r20.getStaticIcon(), "", "");
        r3.f0(1);
        r3.g0(r20);
        r3.h0(Collections.singletonList(r6));
        GiftHandlerParam r5 = this.d;
        if (r5 == null) goto L34;
        r5.getBehavior().y(r3);
        return;
    L34:
        return;
    L18:
        if (r19 == 1) goto L20;
        if (r19 != 2) goto L27;
        r2 = String.format(x0.k(R.string.tips_send_gift_guide_return), new Object[]{r1, r4});
    L27:
        r2 = "";
        goto L28
    L20:
        if (r17.d() != m.d.c) goto L23;
        r2 = String.format(x0.k(R.string.tips_send_gift_guide_attention), new Object[]{r1, r4});
        goto L28
    L23:
        if (r17.d() != m.d.b) goto L27;
        r2 = String.format(x0.k(R.string.tips_send_gift_guide_friend), new Object[]{r4, r1});
        goto L28
    L8:
        if (this.b.P(null, r18.uid) == true) goto L10;
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.sendgiftguide.a
    public void a(g r6) {
        if (this.j == true) goto L5;
        return;
    L5:
        if (this.f != null) goto L14;
        if (r6 != null) goto L8;
        return;
    L8:
        if (r6.g() == com.yy.appbase.account.b.n()) goto L10;
        return;
    L10:
        if (r6.j() == com.yy.appbase.account.b.n()) goto L17;
        this.f = r6;
        u.X(new a(this), 3000);
        return;
    L17:
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.sendgiftguide.a
    public void c(com.yy.hiyo.wallet.base.revenue.gift.param.b r6, GiftItemInfo r7) {
        long r0 = this.g.h();
        if (r0 != (-1)) goto L6;
    L4:
        m(r6, r7);
    L9:
        this.g.d();
        return;
    L6:
        if ((System.currentTimeMillis() - r0) > 604800000) goto L4;
        this.m = false;
        goto L9
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.sendgiftguide.a
    public void d(@NonNull com.yy.hiyo.wallet.prop.gift.data.result.a r9) {
        m r10 = r9.i();
        com.yy.base.featurelog.d.b("FTSendGiftGuide", "setSendGiftGuideInfo : %s", new Object[]{r10});
        if (r10 != null) goto L5;
        return;
    L5:
        if (r10.b() != m.c.a) goto L7;
        return;
    L7:
        if (r10.c() != 0) goto L9;
        com.yy.base.featurelog.d.b("FTSendGiftGuide", "setSendGiftGuideInfo, the target user of send gift return", new Object[0]);
        this.j = true;
        this.k = r10;
    L13:
        this.n = r10.e();
        return;
    L9:
        com.yy.base.featurelog.d.b("FTSendGiftGuide", "setSendGiftGuideInfo, send gift guide", new Object[0]);
        if (p1.k(this.n, r10.e()) == false) goto L12;
        com.yy.base.featurelog.d.b("FTSendGiftGuide", "setSendGiftGuideInfo, scancel send gift return", new Object[0]);
        this.j = false;
    L12:
        l(r10);
        goto L13
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.sendgiftguide.a
    public void destroy() {
        com.yy.base.featurelog.d.b("FTSendGiftGuide", "destroy", new Object[0]);
    }
}
