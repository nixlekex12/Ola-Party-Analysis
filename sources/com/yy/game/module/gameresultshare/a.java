package com.yy.game.module.gameresultshare;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.q;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.s;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.k;
import com.yy.game.gamemodule.pkgame.gameresult.GameResultTipsManager;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.helper.ShortUrlUtil;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.game.service.r;
import com.yy.socialplatformbase.data.HagoShareData;
import com.yy.socialplatformbase.data.ShareData;
import java.io.File;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public class a extends k implements r {
    private static final String h = null;
    private static String i;
    private Paint a;
    private Paint b;
    private Paint c;
    private Paint d;
    private Random f;
    private int g;

    /* JADX INFO: renamed from: com.yy.game.module.gameresultshare.a$a, reason: collision with other inner class name */
    class RunnableC0979a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ boolean d;
        final /* synthetic */ boolean f;
        final /* synthetic */ String g;
        final /* synthetic */ boolean h;
        final /* synthetic */ com.yy.socialplatformbase.callback.k i;
        final /* synthetic */ String j;
        final /* synthetic */ a k;

        /* JADX INFO: renamed from: com.yy.game.module.gameresultshare.a$a$a, reason: collision with other inner class name */
        class C0980a implements ShortUrlUtil.IGetShortUrl {
            final /* synthetic */ GameInfo a;
            final /* synthetic */ RunnableC0979a b;

            C0980a(RunnableC0979a r1, GameInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
            public void onError(String r13, int r14, String r15) {
                RunnableC0979a r16 = this.b;
                a.IO(r16.k, r13, r16.h, r16.g, r16.b, r16.i, r16.j, r16.a, this.a, r16.c, r16.d, r16.f);
            }

            @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
            public void onSuccess(String r13, String r14) {
                RunnableC0979a r15 = this.b;
                a.IO(r15.k, r14, r15.h, r15.g, r15.b, r15.i, r15.j, r15.a, this.a, r15.c, r15.d, r15.f);
            }
        }

        /* JADX INFO: renamed from: com.yy.game.module.gameresultshare.a$a$b */
        class b implements ShortUrlUtil.IGetShortUrl {
            final /* synthetic */ GameInfo a;
            final /* synthetic */ RunnableC0979a b;

            b(RunnableC0979a r1, GameInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
            public void onError(String r13, int r14, String r15) {
                RunnableC0979a r16 = this.b;
                a r0 = r16.k;
                int r1 = r16.b;
                String r3 = a.JO(r0, r13, r16.h, r16.g);
                RunnableC0979a r17 = this.b;
                String r4 = r17.a;
                String r5 = r17.g;
                String r6 = this.a.getScoreType();
                RunnableC0979a r18 = this.b;
                a.KO(r0, r1, "", r3, r4, r5, r6, r18.i, r18.c, r18.d, r18.f, false);
            }

            @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
            public void onSuccess(String r17, String r18) {
                RunnableC0979a r1 = this.b;
                String r7 = a.JO(r1.k, r18, r1.h, r1.g);
                RunnableC0979a r2 = this.b;
                a r4 = r2.k;
                int r5 = r2.b;
                String r8 = r2.a;
                String r9 = r2.g;
                String r10 = this.a.getScoreType();
                RunnableC0979a r3 = this.b;
                a.KO(r4, r5, "", r7, r8, r9, r10, r3.i, r3.c, r3.d, r3.f, false);
            }
        }

        /* JADX INFO: renamed from: com.yy.game.module.gameresultshare.a$a$c */
        class c implements ShortUrlUtil.IGetShortUrl {
            final /* synthetic */ RunnableC0979a a;

            c(RunnableC0979a r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
            public void onError(String r2, int r3, String r4) {
                RunnableC0979a r5 = this.a;
                a r6 = r5.k;
                a.MO(r6, r2, a.JO(r6, r2, r5.h, r5.g), this.a.i);
            }

            @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
            public void onSuccess(String r3, String r4) {
                RunnableC0979a r5 = this.a;
                String r6 = a.JO(r5.k, r4, r5.h, r5.g);
                RunnableC0979a r0 = this.a;
                a.MO(r0.k, r4, r6, r0.i);
            }
        }

        /* JADX INFO: renamed from: com.yy.game.module.gameresultshare.a$a$d */
        class d implements ShortUrlUtil.IGetShortUrl {
            final /* synthetic */ String a;
            final /* synthetic */ RunnableC0979a b;

            d(RunnableC0979a r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
            public void onError(String r3, int r4, String r5) {
                RunnableC0979a r6 = this.b;
                a r7 = r6.k;
                a.OO(r7, this.a, r3, a.JO(r7, r3, r6.h, r6.g), this.b.i);
            }

            @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
            public void onSuccess(String r4, String r5) {
                RunnableC0979a r6 = this.b;
                String r7 = a.JO(r6.k, r5, r6.h, r6.g);
                RunnableC0979a r0 = this.b;
                a.OO(r0.k, this.a, r5, r7, r0.i);
            }
        }

        /* JADX INFO: renamed from: com.yy.game.module.gameresultshare.a$a$e */
        class e implements ShortUrlUtil.IGetShortUrl {
            final /* synthetic */ RunnableC0979a a;

            e(RunnableC0979a r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
            public void onError(String r2, int r3, String r4) {
                RunnableC0979a r5 = this.a;
                a r6 = r5.k;
                a.vO(r6, r2, a.JO(r6, r2, r5.h, r5.g), this.a.i);
            }

            @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
            public void onSuccess(String r3, String r4) {
                RunnableC0979a r5 = this.a;
                String r6 = a.JO(r5.k, r4, r5.h, r5.g);
                RunnableC0979a r0 = this.a;
                a.vO(r0.k, r4, r6, r0.i);
            }
        }

        RunnableC0979a(a r1, String r2, int r3, int r4, boolean r5, boolean r6, String r7, boolean r8, com.yy.socialplatformbase.callback.k r9, String r10) {
            this.k = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
            this.i = r9;
            this.j = r10;
        }

        @Override // java.lang.Runnable
        public void run() {
            GameInfo r0 = ((i) this.k.getServiceManager().U(i.class)).getGameInfoByGid(this.a);
            if (r0 != null) goto L5;
            return;
        L5:
            int r2 = this.b;
            if (r2 != 2) goto L10;
            a r3 = this.k;
            String r1 = a.FO(r3, this.c, a.tO(r3, this.d, this.f), this.a, this.g, com.yy.appbase.account.b.n(), a.uO(), this.h);
            ShortUrlUtil.IGetShortUrl r4 = new C0980a(this, r0);
        L8:
            ShortUrlUtil.getShortUrl(r1, r4);
            return;
        L10:
            if (r2 != 1) goto L13;
            a r5 = this.k;
            r1 = a.FO(r5, this.c, a.tO(r5, this.d, this.f), this.a, this.g, com.yy.appbase.account.b.n(), a.uO(), this.h);
            r4 = new b(this, r0);
            goto L8
        L13:
            if (r2 != 3) goto L19;
            if (this.h == false) goto L17;
            a.LO(this.k, R.drawable.single_game_relive_share, r2, "", this.i);
            return;
        L17:
            a.KO(this.k, r2, this.j, "", this.a, this.g, r0.getScoreType(), this.i, this.c, this.d, this.f, true);
            return;
        L19:
            if (r2 != 5) goto L23;
            a r6 = this.k;
            String r7 = a.FO(r6, this.c, a.tO(r6, this.d, this.f), this.a, this.g, com.yy.appbase.account.b.n(), a.uO(), this.h);
            ShortUrlUtil.IGetShortUrl r8 = new c(this);
        L21:
            ShortUrlUtil.getShortUrl(r7, r8);
            return;
        L23:
            if (r2 != 6) goto L30;
            if (com.yy.socialplatformbase.c.a(com.yy.base.g.b, "com.facebook.orca") == true) goto L28;
            a.NO(this.k, x0.k(R.string.share_platform_messenger), this.i);
            return;
        L28:
            a r9 = this.k;
            ShortUrlUtil.getShortUrl(a.FO(r9, this.c, a.tO(r9, this.d, this.f), this.a, this.g, com.yy.appbase.account.b.n(), a.uO(), this.h), new d(this, x0.k(R.string.share_default_title)));
            return;
        L30:
            if (r2 != 9) goto L33;
            a r10 = this.k;
            r7 = a.FO(r10, this.c, a.tO(r10, this.d, this.f), this.a, this.g, com.yy.appbase.account.b.n(), a.uO(), this.h);
            r8 = new e(this);
            goto L21
        L33:
            if (r2 != 13) goto L41;
            String r11 = p1.p("hago://game/singleGame/centre?gameId=%s&autoDownload=true", new Object[]{this.a});
            a.xO(this.k, this.a, this.g, a.wO(this.k, this.h), r11, this.j, this.i);
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ int f;
        final /* synthetic */ boolean g;
        final /* synthetic */ boolean h;
        final /* synthetic */ com.yy.socialplatformbase.callback.k i;
        final /* synthetic */ boolean j;
        final /* synthetic */ a k;

        b(a r1, int r2, String r3, String r4, String r5, int r6, boolean r7, boolean r8, com.yy.socialplatformbase.callback.k r9, boolean r10) {
            this.k = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
            this.i = r9;
            this.j = r10;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.yO(this.k, this.a, this.b, this.c, this.d, this.f, this.g, this.h, this.i, this.j);
        }
    }

    class c implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        c(a r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ToastUtils.q(a.zO(this.b), p1.p(x0.k(R.string.app_uninstall_ips), new Object[]{this.a}), 1);
        }
    }

    class d implements com.yy.base.imageloader.g.d {
        final /* synthetic */ com.yy.socialplatformbase.callback.k a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ boolean e;
        final /* synthetic */ boolean f;
        final /* synthetic */ boolean g;
        final /* synthetic */ String h;
        final /* synthetic */ int i;
        final /* synthetic */ a j;

        /* JADX INFO: renamed from: com.yy.game.module.gameresultshare.a$d$a, reason: collision with other inner class name */
        class C0981a implements g {
            final /* synthetic */ d a;

            C0981a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.game.module.gameresultshare.a.g
            public void a(String r4) {
                d r0 = this.a;
                ShareData r5 = a.BO(r0.j, r4, r0.h);
                d r1 = this.a;
                a.CO(r1.j, r1.i, r5, r1.a);
            }
        }

        d(a r1, com.yy.socialplatformbase.callback.k r2, String r3, int r4, String r5, boolean r6, boolean r7, boolean r8, String r9, int r10) {
            this.j = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
            this.h = r9;
            this.i = r10;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r6) {
            m.d("GameResultShareService", "share loadBitmap onLoadFailed e = " + r6.getMessage(), new Object[0]);
            com.yy.socialplatformbase.callback.k r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(null, new RuntimeException("Load bitmap fail e = " + r6.getMessage()));
            return;
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r10) {
            a.DO(this.j, r10, this.b, String.valueOf(this.c), a.AO(this.j, this.d), this.e, this.f, this.g, new C0981a(this));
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

    class e implements Runnable {
        final /* synthetic */ Bitmap a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ boolean f;
        final /* synthetic */ boolean g;
        final /* synthetic */ boolean h;
        final /* synthetic */ g i;
        final /* synthetic */ a j;

        e(a r1, Bitmap r2, String r3, String r4, String r5, boolean r6, boolean r7, boolean r8, g r9) {
            this.j = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
            this.i = r9;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap r1 = this.a;
            if (r1 == null) goto L5;
            String r0 = a.EO(this.j, r1, this.b, this.c, this.d, this.f, this.g, this.h);
        L6:
            g r2 = this.i;
            if (r2 == null) goto L10;
            r2.a(r0);
            return;
        L10:
            return;
        L5:
            r0 = "";
            goto L6
        }
    }

    class f implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ com.yy.socialplatformbase.callback.k c;
        final /* synthetic */ int d;
        final /* synthetic */ a f;

        f(a r1, String r2, int r3, com.yy.socialplatformbase.callback.k r4, int r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (w1.j0(a.GO()) == false) goto L6;
            ShareData r0 = a.BO(this.f, a.GO(), this.a);
        L5:
            a.CO(this.f, this.b, r0, this.c);
            return;
        L6:
            Bitmap r1 = x1.f(a.HO(this.f), this.d);
            if (r1 == null) goto L10;
            String r2 = q.h(a.oP(r1, 0.8f), "game_relive_share", w1.d0(), Bitmap.CompressFormat.JPEG);
            r0 = a.BO(this.f, r2, this.a);
            goto L5
        }
    }

    interface g {
        void a(String r1);
    }

    static {
        h = SystemUtils.g();
        i = null;
    }

    public a(com.yy.framework.core.m r1) {
        super(r1);
    }

    static /* synthetic */ String AO(a r0, String r1) {
        return r0.dP(r1);
    }

    static /* synthetic */ ShareData BO(a r0, String r1, String r2) {
        return r0.UO(r1, r2);
    }

    static /* synthetic */ void CO(a r0, int r1, ShareData r2, com.yy.socialplatformbase.callback.k r3) {
        r0.TO(r1, r2, r3);
    }

    static /* synthetic */ void DO(a r0, Bitmap r1, String r2, String r3, String r4, boolean r5, boolean r6, boolean r7, g r8) {
        r0.PO(r1, r2, r3, r4, r5, r6, r7, r8);
    }

    static /* synthetic */ String EO(a r0, Bitmap r1, String r2, String r3, String r4, boolean r5, boolean r6, boolean r7) {
        return r0.ZO(r1, r2, r3, r4, r5, r6, r7);
    }

    static /* synthetic */ String FO(a r0, int r1, String r2, String r3, String r4, long r5, String r7, boolean r8) {
        return r0.WO(r1, r2, r3, r4, r5, r7, r8);
    }

    static /* synthetic */ String GO() {
        return fP();
    }

    static /* synthetic */ Context HO(a r0) {
        return r0.mContext;
    }

    static /* synthetic */ void IO(a r0, String r1, boolean r2, String r3, int r4, com.yy.socialplatformbase.callback.k r5, String r6, String r7, GameInfo r8, int r9, boolean r10, boolean r11) {
        r0.SO(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    static /* synthetic */ String JO(a r0, String r1, boolean r2, String r3) {
        return r0.XO(r1, r2, r3);
    }

    static /* synthetic */ void KO(a r0, int r1, String r2, String r3, String r4, String r5, String r6, com.yy.socialplatformbase.callback.k r7, int r8, boolean r9, boolean r10, boolean r11) {
        r0.hP(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    static /* synthetic */ void LO(a r0, int r1, int r2, String r3, com.yy.socialplatformbase.callback.k r4) {
        r0.iP(r1, r2, r3, r4);
    }

    static /* synthetic */ void MO(a r0, String r1, String r2, com.yy.socialplatformbase.callback.k r3) {
        r0.jP(r1, r2, r3);
    }

    static /* synthetic */ void NO(a r0, String r1, com.yy.socialplatformbase.callback.k r2) {
        r0.gP(r1, r2);
    }

    static /* synthetic */ void OO(a r0, String r1, String r2, String r3, com.yy.socialplatformbase.callback.k r4) {
        r0.lP(r1, r2, r3, r4);
    }

    private void PO(Bitmap r12, String r13, String r14, String r15, boolean r16, boolean r17, boolean r18, g r19) {
        u.q(new e(this, r12, r13, r14, r15, r16, r17, r18, r19));
    }

    private Drawable QO(boolean r3) {
        if (com.yy.base.utils.u.u() == false) goto L9;
        Drawable r0 = x0.e(R.drawable.shape_single_game_resukt_share_title);
        if (r3 == false) goto L7;
        String r4 = "#ff3545";
    L8:
        r0.setColorFilter(Color.parseColor(r4), PorterDuff.Mode.SRC_IN);
        return r0;
    L7:
        r4 = "#fbb122";
        goto L8
    L9:
        if (r3 == false) goto L11;
        int r5 = R.drawable.single_game_result_history_best_score_img;
    L13:
        return x0.e(r5);
    L11:
        r5 = R.drawable.single_game_result_week_best_score_img;
        goto L13
    }

    private String RO(boolean r4) {
        EnvSettingType r5 = com.yy.appbase.envsetting.a.j().h();
        if (r5 == EnvSettingType.Product) goto L11;
        if (r5 != EnvSettingType.Dev) goto L8;
        return "https://test.olaparty.com";
    L8:
        if (r5 != EnvSettingType.Test) goto L11;
        return "https://test.olaparty.com";
    L11:
        return "https://www.olaparty.com";
    }

    private void SO(String r14, boolean r15, String r16, int r17, com.yy.socialplatformbase.callback.k r18, String r19, String r20, GameInfo r21, int r22, boolean r23, boolean r24) {
        String r3 = XO(r14, r15, r16);
        if (r15 == false) goto L5;
        iP(R.drawable.single_game_relive_share, r17, r3, r18);
        return;
    L5:
        hP(r17, r19, r3, r20, r16, r21.getScoreType(), r18, r22, r23, r24, false);
    }

    private void TO(int r2, ShareData r3, com.yy.socialplatformbase.callback.k r4) {
        eP().iu(r2, r3);
        if (r4 == null) goto L6;
        r4.a(r3);
        return;
    }

    private ShareData UO(String r3, String r4) {
        ShareData r5 = ShareData.builder().k(1).j(1).h(r4).e(r3).b();
        r5.isSystemShare = true;
        return r5;
    }

    private String VO(boolean r2) {
        if (r2 == false) goto L6;
        return aP();
    L6:
        return this.mContext.getResources().getString(R.string.single_game_result_share_content);
    }

    private String WO(int r12, String r13, String r14, String r15, long r16, String r18, boolean r19) {
        String r2 = RO(r19);
        if (r19 == false) goto L7;
        return p1.p(r2 + "/a/hagosharegame/index.html?bestScore=%s&gameId=%s&gameName=%s&uid=%s&type=%s&langCode=%s&h=%d", new Object[]{Integer.valueOf(r12), r14, r15, Long.valueOf(r16), Integer.valueOf(this.g), r18, Integer.valueOf(UriProvider.q0())});
    L7:
        return p1.p(r2 + "/a/indonesiasharepage/index.html?score=%s&isNewRecord=%s&gameId=%s&uid=%s&langCode=%s&h=%d", new Object[]{Integer.valueOf(r12), r13, r14, Long.valueOf(r16), r18, Integer.valueOf(UriProvider.q0())});
    }

    private String XO(String r3, boolean r4, String r5) {
        if (r4 == false) goto L7;
        StringBuilder r6 = new StringBuilder();
        String r0 = aP();
    L5:
        r6.append(r0);
        r6.append(" ");
        r6.append(r3);
        return r6.toString();
    L7:
        r6 = new StringBuilder();
        r0 = this.mContext.getResources().getString(R.string.single_game_result_share_content);
        goto L5
    }

    private ShareData YO(String r2) {
        ShareData r3 = ShareData.builder().h(r2).k(0).j(1).b();
        r3.isSystemShare = true;
        return r3;
    }

    private String ZO(Bitmap r25, String r26, String r27, String r28, boolean r29, boolean r30, boolean r31) {
        Bitmap r12 = com.yy.base.memoryrecycle.b.f(r25, 720, 720, true);
        int r13 = r12.getWidth();
        int r2 = r12.getHeight();
        Rect r3 = new Rect();
        this.a.getTextBounds(r26, 0, r26.length(), r3);
        Rect r4 = new Rect();
        this.b.getTextBounds(r27, 0, r27.length(), r4);
        Rect r15 = new Rect();
        this.c.getTextBounds(r28, 0, r28.length(), r15);
        int r8 = r2 / 4;
        int r7 = (r4.height() + r8) + 70;
        int r6 = (r15.height() + r7) + 50;
        Canvas r5 = new Canvas(r12);
        int r9 = r3.width();
        if (r9 <= r13) goto L5;
        Canvas r11 = r5;
        String r0 = r26.substring(0, this.a.breakText(r26, 0, r26.length(), true, r13, null) - 3) + "...";
        r11.drawText(r0, (r13 / 2) - (this.a.measureText(r0) / 2.0f), r8, this.a);
    L6:
        int r1 = r13 / 2;
        r11.drawText(r27, r1 - (this.b.measureText(r27) / 2.0f), r7, this.b);
        if (r29 == true) goto L28;
        if (r30 == true) goto L30;
        r11.drawText(r28, r1 - (r15.width() / 2), r6, this.c);
    L23:
        m.l("GameResultShareService", "start gen slogan", new Object[0]);
        if (r31 == false) goto L26;
        Bitmap r10 = oP(com.yy.base.memoryrecycle.b.l(this.mContext.getResources(), R.drawable.share_icon), 0.3f);
        Rect r14 = new Rect(0, r12.getHeight() - 90, r12.getWidth(), r12.getHeight());
        r11.drawRect(new Rect(0, r14.top, r14.right, r14.bottom), this.a);
        int r16 = r14.bottom;
        int r17 = r16 - ((r16 - r14.top) / 2);
        r11.drawBitmap(r10, 0.0f, r17 - (r10.getHeight() / 2), null);
        String r18 = this.mContext.getResources().getString(R.string.single_game_result_share_slogan);
        r11.drawText(r18, (r13 - this.d.measureText(r18)) - 20.0f, r17 + 10, this.d);
    L26:
        m.l("GameResultShareService", "gen slogan end", new Object[0]);
        String r19 = w1.d0();
        s.e(r19 + File.separator + "game_result_share.png");
        return q.h(r12, "game_result_share.png", r19, Bitmap.CompressFormat.PNG);
    L30:
        Bitmap r20 = cP(R.string.single_game_best_of_today, QO(false));     // Catch: Exception -> L20
        m.l("GameResultShareService", "isWeekBestScore newRecordBitmap = " + r20, new Object[0]);     // Catch: Exception -> L20
        if (r20 == null) goto L23;
        Bitmap r21 = oP(r20, 0.5f);     // Catch: Exception -> L20
        r11.drawBitmap(r21, (r13 / 2) - (r21.getWidth() / 2), r7 + 50, null);     // Catch: Exception -> L20
    L20:
        e = move-exception;
        e.printStackTrace();
        m.l("GameResultShareService", "isWeekBestScore " + e.getMessage(), new Object[0]);
        goto L23
    L28:
        Bitmap r22 = cP(R.string.game_result_best_record, QO(true));     // Catch: Exception -> L13
        m.l("GameResultShareService", "isWeekBestScore newRecordBitmap = " + r22, new Object[0]);     // Catch: Exception -> L13
        if (r22 == null) goto L23;
        Bitmap r23 = oP(r22, 0.5f);     // Catch: Exception -> L13
        r11.drawBitmap(r23, (r12.getWidth() / 2) - (r23.getWidth() / 2), r7 + 50, null);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        e.printStackTrace();
        m.l("GameResultShareService", "isHistoryBestScore " + e.getMessage(), new Object[0]);
        goto L23
    L5:
        r11 = r5;
        r11.drawText(r26, (r13 / 2) - (r9 / 2), r8, this.a);
        goto L6
    }

    private String aP() {
        int r0 = this.g;
        if (r0 == 0) goto L15;
        if (r0 != 1) goto L7;
        int r1 = R.string.single_game_share_relive_type_two;
    L12:
        return x0.k(r1);
    L7:
        if (r0 != 2) goto L9;
        r1 = R.string.single_game_share_relive_type_three;
        goto L12
    L9:
        return x0.k(R.string.single_game_share_relive_type_one);
    L15:
        return x0.k(R.string.single_game_share_relive_type_one);
    }

    private String bP(boolean r1, boolean r2) {
        if (r1 == false) goto L5;
        return "2";
    L5:
        if (r2 == false) goto L8;
        return "1";
    L8:
        return "0";
    }

    private Bitmap cP(@StringRes int r3, Drawable r4) {
        YYTextView r0 = new YYTextView(com.yy.base.g.b);
        r0.setText(r3);
        r0.setTextSize(44.0f);
        r0.setTextColor(Color.parseColor("#ffffff"));
        FontUtils.d(r0, FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        r0.setBackground(r4);
        r0.setGravity(17);
        r0.setIncludeFontPadding(false);
        r0.setPadding(60, 20, 60, 20);
        r0.setDrawingCacheEnabled(true);
        r0.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        r0.layout(0, 0, r0.getMeasuredWidth(), r0.getMeasuredHeight());
        return r0.getDrawingCache();
    }

    private String dP(String r2) {
        if ("Time".equals(r2) == false) goto L6;
        int r3 = R.string.single_game_result_time_tips;
    L10:
        return this.mContext.getResources().getString(r3);
    L6:
        if ("Stage".equals(r2) == false) goto L8;
        r3 = R.string.single_game_result_stage_tips;
        goto L10
    L8:
        r3 = R.string.single_game_result_score_tips;
        goto L10
    }

    private com.yy.hiyo.share.base.c eP() {
        return (com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class);
    }

    private static String fP() {
        String r0 = i;
        if (r0 != null) goto L5;
        return r0;
    L5:
        String r1 = w1.d0() + File.separator + "game_relive_share.jpg";
        i = r1;
        return r1;
    }

    private void gP(String r4, com.yy.socialplatformbase.callback.k r5) {
        if (r5 == null) goto L4;
        r5.b(null, new RuntimeException("Platform is uninstall!"));
    L4:
        u.W(new c(this, r4));
    }

    private void hP(int r15, String r16, String r17, String r18, String r19, String r20, com.yy.socialplatformbase.callback.k r21, int r22, boolean r23, boolean r24, boolean r25) {
        if (TextUtils.isEmpty(r16) == true) goto L7;
        com.yy.base.imageloader.g.H(this.mContext, r16, new d(this, r21, r19, r22, r20, r23, r24, r25, r17, r15));
        return;
    L7:
        if (TextUtils.isEmpty(r17) == true) goto L10;
        TO(r15, YO(r17), r21);
        return;
    }

    private void iP(@DrawableRes int r8, int r9, String r10, com.yy.socialplatformbase.callback.k r11) {
        u.q(new f(this, r10, r9, r11, r8));
    }

    private void init() {
        if (this.a == null) goto L5;
        return;
    L5:
        Paint r0 = new Paint();
        this.a = r0;
        r0.setAntiAlias(true);
        this.a.setTextSize(60.0f);
        this.a.setColor(-1);
        Paint r1 = this.a;
        FontUtils.FontType r3 = FontUtils.FontType.WenYueXinQingNianTi;
        r1.setTypeface(FontUtils.b(r3));
        Paint r2 = new Paint();
        this.b = r2;
        r2.setAntiAlias(true);
        this.b.setTextSize(198.0f);
        this.b.setColor(this.mContext.getResources().getColor(R.color.game_result_share_score));
        Paint r4 = this.b;
        FontUtils.FontType r5 = FontUtils.FontType.DINMittelschriftAlternate;
        r4.setTypeface(FontUtils.b(r5));
        Paint r6 = new Paint();
        this.c = r6;
        r6.setAntiAlias(true);
        this.c.setTextSize(44.0f);
        this.c.setColor(-1);
        this.c.setTypeface(Typeface.create(Typeface.DEFAULT_BOLD, 1));
        this.c.setTypeface(FontUtils.b(r3));
        Paint r7 = new Paint();
        this.d = r7;
        r7.setAntiAlias(true);
        this.d.setTextSize(26.0f);
        this.d.setColor(this.mContext.getResources().getColor(R.color.game_result_share_slogan));
        this.d.setTypeface(FontUtils.b(r5));
    }

    private void jP(String r3, String r4, com.yy.socialplatformbase.callback.k r5) {
        ShareData r6 = ShareData.builder().j(2).k(2).h(r4).c(r3).b();
        eP().iu(5, r6);
        if (r5 == null) goto L6;
        r5.a(r6);
        return;
    }

    private void kP(int r14, String r15, String r16, String r17, int r18, boolean r19, boolean r20, com.yy.socialplatformbase.callback.k r21, boolean r22) {
        init();
        if (r22 == true) goto L5;
    L8:
        u.q(new RunnableC0979a(this, r15, r14, r18, r19, r20, r16, r22, r21, r17));
        return;
    L5:
        if (this.f != null) goto L7;
        this.f = new Random();
    L7:
        this.g = this.f.nextInt(3);
        goto L8
    }

    private void lP(String r3, String r4, String r5, com.yy.socialplatformbase.callback.k r6) {
        ShareData r7 = ShareData.builder().j(1).k(2).i(r3).h(r5).c(r4).b();
        eP().iu(6, r7);
        if (r6 == null) goto L6;
        r6.a(r7);
        return;
    }

    private void mP(String r7, String r8, String r9, String r10, String r11, com.yy.socialplatformbase.callback.k r12) {
        HagoShareData r13 = com.yy.game.module.gameresultshare.b.a.a(r7, r8, r9, r10, r11);
        ShareData r14 = ShareData.builder().d(r13).b();
        eP().iu(13, r14);
        if (r12 == null) goto L6;
        r12.a(r14);
        return;
    }

    private void nP(String r3, String r4, com.yy.socialplatformbase.callback.k r5) {
        ShareData r6 = ShareData.builder().j(2).k(2).h(r4).i("Link").c(r3).b();
        eP().iu(9, r6);
        if (r5 == null) goto L6;
        r5.a(r6);
        return;
    }

    public static Bitmap oP(Bitmap r7, float r8) {
        int r3 = r7.getWidth();
        int r4 = r7.getHeight();
        Matrix r5 = new Matrix();
        r5.postScale(r8, r8);
        return com.yy.base.memoryrecycle.b.d(r7, 0, 0, r3, r4, r5, true);
    }

    static /* synthetic */ String tO(a r0, boolean r1, boolean r2) {
        return r0.bP(r1, r2);
    }

    static /* synthetic */ String uO() {
        return h;
    }

    static /* synthetic */ void vO(a r0, String r1, String r2, com.yy.socialplatformbase.callback.k r3) {
        r0.nP(r1, r2, r3);
    }

    static /* synthetic */ String wO(a r0, boolean r1) {
        return r0.VO(r1);
    }

    static /* synthetic */ void xO(a r0, String r1, String r2, String r3, String r4, String r5, com.yy.socialplatformbase.callback.k r6) {
        r0.mP(r1, r2, r3, r4, r5, r6);
    }

    static /* synthetic */ void yO(a r0, int r1, String r2, String r3, String r4, int r5, boolean r6, boolean r7, com.yy.socialplatformbase.callback.k r8, boolean r9) {
        r0.kP(r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    static /* synthetic */ Context zO(a r0) {
        return r0.mContext;
    }

    @Override // com.yy.hiyo.game.service.r
    public void Cf(int r13, String r14, String r15, String r16, int r17, boolean r18, boolean r19, com.yy.socialplatformbase.callback.k r20, boolean r21) {
        if (u.O() == true) goto L5;
        u.W(new b(this, r13, r14, r15, r16, r17, r18, r19, r20, r21));
        return;
    L5:
        kP(r13, r14, r15, r16, r17, r18, r19, r20, r21);
    }

    @Override // com.yy.hiyo.game.service.r
    public String Ck(long r8, int r10, boolean r11, String r12, String r13) {
        return new com.yy.game.module.streakwin.e((com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class)).g(r8, r10, r11, r12, r13);
    }

    @Override // com.yy.hiyo.game.service.r
    public void Qz() {
        GameResultTipsManager.Instance.initConfig();
    }
}
