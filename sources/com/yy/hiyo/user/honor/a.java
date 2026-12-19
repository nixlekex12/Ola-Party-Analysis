package com.yy.hiyo.user.honor;

import android.graphics.Bitmap;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.base.imageloader.q;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.s;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.helper.ShortUrlUtil;
import com.yy.socialplatformbase.data.ShareData;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private static String b;
    private com.yy.hiyo.share.base.c a;

    /* JADX INFO: renamed from: com.yy.hiyo.user.honor.a$a, reason: collision with other inner class name */
    class C2391a implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ ShareData.b a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;

        C2391a(a r1, ShareData.b r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r1, int r2, String r3) {
            this.a.h(x0.l(R.string.honor_get_share_msg, new Object[]{this.b}));
            this.a.c(this.b);
            a.a(this.c).iu(5, this.a.b());
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r2, String r3) {
            this.a.h(x0.l(R.string.honor_get_share_msg, new Object[]{r3}));
            this.a.c(r3);
            a.a(this.c).iu(5, this.a.b());
        }
    }

    class b implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ View a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;

        b(a r1, View r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r3, int r4, String r5) {
            this.c.d(this.a, 1, x0.l(R.string.honor_get_share_msg, new Object[]{this.b}), null);
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r4, String r5) {
            this.c.d(this.a, 1, x0.l(R.string.honor_get_share_msg, new Object[]{r5}), null);
        }
    }

    class c implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ View a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;

        c(a r1, View r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r3, int r4, String r5) {
            this.c.d(this.a, 2, x0.l(R.string.honor_get_share_msg, new Object[]{this.b}), null);
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r4, String r5) {
            this.c.d(this.a, 2, x0.l(R.string.honor_get_share_msg, new Object[]{r5}), null);
        }
    }

    class d implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ ShareData.b a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;

        d(a r1, ShareData.b r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r1, int r2, String r3) {
            this.a.h(x0.l(R.string.honor_get_share_msg, new Object[]{this.b}));
            this.a.c(this.b);
            a.a(this.c).iu(6, this.a.b());
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r2, String r3) {
            this.a.h(x0.l(R.string.honor_get_share_msg, new Object[]{r3}));
            this.a.c(r3);
            a.a(this.c).iu(6, this.a.b());
        }
    }

    class e implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ ShareData.b a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;

        e(a r1, ShareData.b r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r1, int r2, String r3) {
            this.a.h(x0.l(R.string.honor_get_share_msg, new Object[]{this.b}));
            this.a.c(this.b);
            a.a(this.c).iu(9, this.a.b());
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r2, String r3) {
            this.a.h(x0.l(R.string.honor_get_share_msg, new Object[]{r3}));
            this.a.c(r3);
            a.a(this.c).iu(9, this.a.b());
        }
    }

    class f implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ h b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;
        final /* synthetic */ a f;

        /* JADX INFO: renamed from: com.yy.hiyo.user.honor.a$f$a, reason: collision with other inner class name */
        class RunnableC2392a implements Runnable {
            final /* synthetic */ f a;

            RunnableC2392a(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.a;
                a.b(r0.f, r0.b, false);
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
                ShareData r0 = ShareData.builder().k(1).e(this.a).h(this.b.c).g(true).b();
                a.a(this.b.f).iu(this.b.d, r0);
                f r1 = this.b;
                a.b(r1.f, r1.b, true);
            }
        }

        class c implements Runnable {
            final /* synthetic */ f a;

            c(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.a;
                a.b(r0.f, r0.b, false);
            }
        }

        f(a r1, View r2, h r3, String r4, int r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap r0 = q.b(this.a);
            if (r0 != null) goto L6;
            u.W(new RunnableC2392a(this));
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
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: com.yy.hiyo.user.honor.a$g$a, reason: collision with other inner class name */
        class RunnableC2393a implements Runnable {
            final /* synthetic */ g a;

            RunnableC2393a(g r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                g r0 = this.a;
                a.b(r0.c, r0.b, false);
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
                a r1 = r0.c;
                h r2 = r0.b;
                boolean r3 = true;
            L6:
                a.b(r1, r2, r3);
                return;
            L5:
                g r4 = this.b;
                r1 = r4.c;
                r2 = r4.b;
                r3 = false;
                goto L6
            }
        }

        g(a r1, View r2, h r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap r0 = q.b(this.a);
            if (r0 != null) goto L6;
            u.W(new RunnableC2393a(this));
            return;
        L6:
            u.W(new b(this, q.g(r0, "honor_get_" + System.currentTimeMillis() + ".png", w1.d0(), Bitmap.CompressFormat.JPEG, true)));
        }
    }

    public interface h {
        void onFailed();

        void onSuccess();
    }

    static {
        b = UriProvider.g + "/a/hagores-sharepage/index.html?titleId=%d&uid=%d&langCode=%s&h=%d";
    }

    public a(com.yy.hiyo.share.base.c r1) {
        this.a = r1;
    }

    static /* synthetic */ com.yy.hiyo.share.base.c a(a r0) {
        return r0.a;
    }

    static /* synthetic */ void b(a r0, h r1, boolean r2) {
        r0.f(r1, r2);
    }

    private String e(long r3, long r5) {
        com.yy.appbase.envsetting.a.j().h();
        return p1.p(b, new Object[]{Long.valueOf(r3), Long.valueOf(r5), SystemUtils.g(), Integer.valueOf(UriProvider.q0())});
    }

    private void f(h r1, boolean r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r2 == false) goto L6;
        r1.onSuccess();
        return;
    L6:
        r1.onFailed();
    }

    public void c(View r2, h r3) {
        u.q(new g(this, r2, r3));
    }

    public void d(View r8, int r9, String r10, h r11) {
        u.q(new f(this, r8, r11, r10, r9));
    }

    public void g(long r3) {
        String r4 = e(r3, com.yy.appbase.account.b.n());
        ShareData.b r5 = ShareData.builder();
        r5.j(2);
        r5.k(2);
        ShortUrlUtil.getShortUrl(r4, new C2391a(this, r5, r4));
    }

    public void h(long r1, View r3) {
        d(r3, 3, null, null);
    }

    public void i(long r3, View r5) {
        String r4 = e(r3, com.yy.appbase.account.b.n());
        ShortUrlUtil.getShortUrl(r4, new b(this, r5, r4));
    }

    public void j(long r4) {
        ShareData.b r0 = ShareData.builder();
        r0.j(1);
        r0.k(2);
        r0.i(x0.k(R.string.share_default_title));
        String r5 = e(r4, com.yy.appbase.account.b.n());
        ShortUrlUtil.getShortUrl(r5, new d(this, r0, r5));
    }

    public void k(long r3) {
        String r4 = e(r3, com.yy.appbase.account.b.n());
        ShareData.b r5 = ShareData.builder();
        r5.j(2);
        r5.k(2);
        ShortUrlUtil.getShortUrl(r4, new e(this, r5, r4));
    }

    public void l(long r3, View r5) {
        String r4 = e(r3, com.yy.appbase.account.b.n());
        ShortUrlUtil.getShortUrl(r4, new c(this, r5, r4));
    }
}
