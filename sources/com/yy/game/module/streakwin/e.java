package com.yy.game.module.streakwin;

import android.graphics.Bitmap;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.base.imageloader.q;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.s;
import com.yy.base.utils.t1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.helper.ShortUrlUtil;
import com.yy.socialplatformbase.data.ShareData;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class e implements com.yy.hiyo.share.base.f {
    private static String c = "https://www.kaixindou.net/a/indonesiasharepage/win.html?uid=%d&streakWin=%d&langCode=%s&h=%d&isNewUser=%d&imgShare=%s&nick=%s";
    private static String d = "https://test.kaixindou.net/a/indonesiasharepage/win.html?uid=%d&streakWin=%d&langCode=%s&h=%d&isNewUser=%d&imgShare=%s&nick=%s";
    private com.yy.hiyo.share.base.c a;
    private h b;

    class a implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ ShareData.b d;
        final /* synthetic */ String e;
        final /* synthetic */ e f;

        a(e r1, boolean r2, String r3, int r4, ShareData.b r5, String r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r3, int r4, String r5) {
            if (this.a == false) goto L5;
            int r6 = R.string.tip_three_win_share_content;
        L6:
            this.d.h(x0.l(r6, new Object[]{this.b, Integer.valueOf(this.c), this.e}));
            this.d.c(this.e);
            e.a(this.f).iu(5, this.d.b());
            e r7 = this.f;
            e.c(r7, e.b(r7), true);
            return;
        L5:
            r6 = R.string.streak_win_share_msg;
            goto L6
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r4, String r5) {
            if (this.a == false) goto L5;
            int r6 = R.string.tip_three_win_share_content;
        L6:
            this.d.h(x0.l(r6, new Object[]{this.b, Integer.valueOf(this.c), r5}));
            this.d.c(r5);
            e.a(this.f).iu(5, this.d.b());
            e r7 = this.f;
            e.c(r7, e.b(r7), true);
            return;
        L5:
            r6 = R.string.streak_win_share_msg;
            goto L6
        }
    }

    class b implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ ShareData.b d;
        final /* synthetic */ String e;
        final /* synthetic */ e f;

        b(e r1, boolean r2, String r3, int r4, ShareData.b r5, String r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r3, int r4, String r5) {
            if (this.a == false) goto L5;
            int r6 = R.string.tip_three_win_share_content;
        L6:
            this.d.h(x0.l(r6, new Object[]{this.b, Integer.valueOf(this.c), this.e}));
            e.a(this.f).iu(1, this.d.b());
            e r7 = this.f;
            e.c(r7, e.b(r7), true);
            return;
        L5:
            r6 = R.string.streak_win_share_msg;
            goto L6
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r4, String r5) {
            if (this.a == false) goto L5;
            int r6 = R.string.tip_three_win_share_content;
        L6:
            this.d.h(x0.l(r6, new Object[]{this.b, Integer.valueOf(this.c), r5}));
            e.a(this.f).iu(1, this.d.b());
            e r7 = this.f;
            e.c(r7, e.b(r7), true);
            return;
        L5:
            r6 = R.string.streak_win_share_msg;
            goto L6
        }
    }

    class c implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ View d;
        final /* synthetic */ String e;
        final /* synthetic */ e f;

        c(e r1, boolean r2, String r3, int r4, View r5, String r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r2, int r3, String r4) {
            if (this.a == false) goto L5;
            int r5 = R.string.tip_three_win_share_content;
        L6:
            this.f.e(this.d, 2, x0.l(r5, new Object[]{this.b, Integer.valueOf(this.c), this.e}));
            return;
        L5:
            r5 = R.string.streak_win_share_msg;
            goto L6
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r4, String r5) {
            if (this.a == false) goto L5;
            int r6 = R.string.tip_three_win_share_content;
        L6:
            this.f.e(this.d, 2, x0.l(r6, new Object[]{this.b, Integer.valueOf(this.c), r5}));
            return;
        L5:
            r6 = R.string.streak_win_share_msg;
            goto L6
        }
    }

    class d implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ ShareData.b c;
        final /* synthetic */ String d;
        final /* synthetic */ e e;

        d(e r1, String r2, int r3, ShareData.b r4, String r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r2, int r3, String r4) {
            this.c.h(x0.l(R.string.streak_win_share_msg, new Object[]{this.a, Integer.valueOf(this.b), this.d}));
            this.c.c(this.d);
            e.a(this.e).iu(6, this.c.b());
            e r5 = this.e;
            e.c(r5, e.b(r5), true);
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r3, String r4) {
            this.c.h(x0.l(R.string.streak_win_share_msg, new Object[]{this.a, Integer.valueOf(this.b), r4}));
            this.c.c(r4);
            e.a(this.e).iu(6, this.c.b());
            e r5 = this.e;
            e.c(r5, e.b(r5), true);
        }
    }

    /* JADX INFO: renamed from: com.yy.game.module.streakwin.e$e, reason: collision with other inner class name */
    class C0990e implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ ShareData.b d;
        final /* synthetic */ String e;
        final /* synthetic */ e f;

        C0990e(e r1, boolean r2, String r3, int r4, ShareData.b r5, String r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r3, int r4, String r5) {
            if (this.a == false) goto L5;
            int r6 = R.string.tip_three_win_share_content;
        L6:
            this.d.h(x0.l(r6, new Object[]{this.b, Integer.valueOf(this.c), this.e}));
            this.d.c(this.e);
            e.a(this.f).iu(9, this.d.b());
            e r7 = this.f;
            e.c(r7, e.b(r7), true);
            return;
        L5:
            r6 = R.string.streak_win_share_msg;
            goto L6
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r4, String r5) {
            if (this.a == false) goto L5;
            int r6 = R.string.tip_three_win_share_content;
        L6:
            this.d.h(x0.l(r6, new Object[]{this.b, Integer.valueOf(this.c), r5}));
            this.d.c(r5);
            e.a(this.f).iu(9, this.d.b());
            e r7 = this.f;
            e.c(r7, e.b(r7), true);
            return;
        L5:
            r6 = R.string.streak_win_share_msg;
            goto L6
        }
    }

    class f implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ e d;

        class a implements Runnable {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                e r0 = this.a.d;
                e.c(r0, e.b(r0), false);
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ f b;

            b(f r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                ShareData.b r0 = ShareData.builder();
                r0.j(1);
                r0.k(1);
                r0.e(this.a);
                r0.h(this.b.b);
                r0.g(true);
                e.a(this.b.d).iu(this.b.c, r0.b());
                e r1 = this.b.d;
                e.c(r1, e.b(r1), true);
            }
        }

        class c implements Runnable {
            final /* synthetic */ f a;

            c(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                e r0 = this.a.d;
                e.c(r0, e.b(r0), false);
            }
        }

        f(e r1, View r2, String r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap r0 = q.b(this.a);
            if (r0 != null) goto L6;
            u.W(new a(this));
            return;
        L6:
            String r1 = w1.d0();
            s.e(r1 + File.separator + "viewimage.png");
            String r2 = q.h(r0, "viewimage.png", r1, Bitmap.CompressFormat.PNG);
            if (r.e(r2) == true) goto L9;
            u.W(new b(this, r2));
            return;
        L9:
            u.W(new c(this));
        }
    }

    class g implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ h b;
        final /* synthetic */ e c;

        class a implements Runnable {
            final /* synthetic */ g a;

            a(g r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                g r0 = this.a;
                e.c(r0.c, r0.b, false);
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ g b;

            b(g r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (r.e(this.a) == true) goto L5;
                g r0 = this.b;
                e r1 = r0.c;
                h r2 = r0.b;
                boolean r3 = true;
            L6:
                e.c(r1, r2, r3);
                e r4 = this.b.c;
                e.c(r4, e.b(r4), r3);
                return;
            L5:
                g r5 = this.b;
                r1 = r5.c;
                r2 = r5.b;
                r3 = false;
                goto L6
            }
        }

        g(e r1, View r2, h r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap r0 = q.b(this.a);
            if (r0 != null) goto L6;
            u.W(new a(this));
            return;
        L6:
            u.W(new b(this, q.g(r0, "winning_streak_" + System.currentTimeMillis() + ".png", w1.d0(), Bitmap.CompressFormat.JPEG, true)));
        }
    }

    public interface h {
        void onFailed();

        void onSuccess();
    }

    static {
    }

    public e(com.yy.hiyo.share.base.c r1) {
        this.a = r1;
    }

    static /* synthetic */ com.yy.hiyo.share.base.c a(e r0) {
        return r0.a;
    }

    static /* synthetic */ h b(e r0) {
        return r0.b;
    }

    static /* synthetic */ void c(e r0, h r1, boolean r2) {
        r0.i(r1, r2);
    }

    private void d(View r2, h r3) {
        u.q(new g(this, r2, r3));
    }

    private String f(long r8, int r10, boolean r11) {
        return g(r8, r10, r11, "", "");
    }

    private void i(h r1, boolean r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r2 == false) goto L6;
        r1.onSuccess();
        return;
    L6:
        r1.onFailed();
    }

    @Override // com.yy.hiyo.share.base.f
    public String cE() {
        return "winning_streak_share";
    }

    public void e(View r2, int r3, String r4) {
        u.q(new f(this, r2, r4, r3));
    }

    public String g(long r11, int r13, boolean r14, String r15, String r16) {
        EnvSettingType r0 = com.yy.appbase.envsetting.a.j().h();
        if (r0 != EnvSettingType.Dev) goto L6;
        String r1 = p1.p(d, new Object[]{Long.valueOf(r11), Integer.valueOf(r13), SystemUtils.g(), Integer.valueOf(UriProvider.q0()), Integer.valueOf(r14 ? 1 : 0), r15, r16});
    L13:
        return t1.p(r1);
    L6:
        if (r0 != EnvSettingType.Product) goto L9;
        r1 = p1.p(c, new Object[]{Long.valueOf(r11), Integer.valueOf(r13), SystemUtils.g(), Integer.valueOf(UriProvider.q0()), Integer.valueOf(r14 ? 1 : 0), r15, r16});
        goto L13
    L9:
        if (r0 != EnvSettingType.Test) goto L11;
        r1 = p1.p(d, new Object[]{Long.valueOf(r11), Integer.valueOf(r13), SystemUtils.g(), Integer.valueOf(UriProvider.q0()), Integer.valueOf(r14 ? 1 : 0), r15, r16});
        goto L13
    L11:
        r1 = p1.p(c, new Object[]{Long.valueOf(r11), Integer.valueOf(r13), SystemUtils.g(), Integer.valueOf(UriProvider.q0()), Integer.valueOf(r14 ? 1 : 0), r15, r16});
        goto L13
    }

    public List<com.yy.hiyo.share.base.a> h() {
        return this.a.r0(this);
    }

    public void j(View r1, h r2) {
        d(r1, r2);
    }

    public void k(h r1) {
        this.b = r1;
    }

    public void l(String r10, int r11, boolean r12) {
        String r0 = f(com.yy.appbase.account.b.n(), r11, r12);
        ShareData.b r7 = ShareData.builder();
        r7.k(2);
        r7.j(2);
        ShortUrlUtil.getShortUrl(r0, new a(this, r12, r10, r11, r7, r0));
    }

    public void m(View r3) {
        e(r3, 3, null);
    }

    public void n(String r10, int r11, boolean r12) {
        String r0 = f(com.yy.appbase.account.b.n(), r11, r12);
        ShareData.b r7 = ShareData.builder();
        r7.j(1);
        r7.k(0);
        r7.g(true);
        ShortUrlUtil.getShortUrl(r0, new b(this, r12, r10, r11, r7, r0));
    }

    public void o(String r8, int r9, boolean r10) {
        ShareData.b r4 = ShareData.builder();
        r4.j(1);
        r4.k(2);
        r4.i(x0.k(R.string.share_default_title));
        String r11 = f(com.yy.appbase.account.b.n(), r9, r10);
        ShortUrlUtil.getShortUrl(r11, new d(this, r8, r9, r4, r11));
    }

    public void p(String r10, int r11, boolean r12) {
        String r0 = f(com.yy.appbase.account.b.n(), r11, r12);
        ShareData.b r7 = ShareData.builder();
        r7.j(2);
        r7.k(2);
        ShortUrlUtil.getShortUrl(r0, new C0990e(this, r12, r10, r11, r7, r0));
    }

    public void q(View r10, String r11, int r12, boolean r13) {
        String r0 = f(com.yy.appbase.account.b.n(), r12, r13);
        ShortUrlUtil.getShortUrl(r0, new c(this, r13, r11, r12, r10, r0));
    }
}
