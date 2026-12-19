package com.yy.hiyo.share.sharetype;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.game.base.bean.StreakWinLevelDef;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class c0 extends YYFrameLayout {
    private Context a;
    private ConstraintLayout b;
    private CircleImageView c;
    private RoundConerImageView d;
    private RoundConerImageView f;
    private YYTextView g;
    private YYTextView h;
    private YYTextView i;
    private YYTextView j;
    private YYImageView k;
    private n l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;

    class a implements com.yy.base.imageloader.g.f {
        final /* synthetic */ c0 a;

        a(c0 r1) {
            this.a = r1;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            c0.gc(this.a, true);
            c0.hc(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r2) {
            c0.gc(this.a, true);
            c0.hc(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class b implements com.yy.base.imageloader.g.f {
        final /* synthetic */ c0 a;

        b(c0 r1) {
            this.a = r1;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            c0.jc(this.a, true);
            c0.hc(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r2) {
            c0.jc(this.a, true);
            c0.hc(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class c implements com.yy.base.imageloader.g.f {
        final /* synthetic */ c0 a;

        c(c0 r1) {
            this.a = r1;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            c0.lc(this.a, true);
            c0.hc(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r2) {
            c0.lc(this.a, true);
            c0.hc(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class d implements Runnable {
        final /* synthetic */ c0 a;

        class a implements Runnable {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                c0.mc(this.a.a).a("");
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ d b;

            b(d r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                c0.mc(this.b.a).a(this.a);
            }
        }

        d(c0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap r0 = com.yy.base.imageloader.q.b(this.a);
            if (r0 != null) goto L6;
            com.yy.base.taskexecutor.u.W(new a(this));
            return;
        L6:
            com.yy.base.taskexecutor.u.W(new b(this, com.yy.base.imageloader.q.h(r0, "streakwinshare", com.yy.base.utils.filestorage.b.l().b("temp").getAbsolutePath(), Bitmap.CompressFormat.JPEG)));
        }
    }

    public c0(Context r3) {
        super(r3);
        this.p = true;
        this.a = r3;
        LayoutInflater.from(r3).inflate(R.layout.layout_streak_win_share_card, this, true);
        this.b = (ConstraintLayout) findViewById(R.id.cl_card_bg);
        this.c = (CircleImageView) findViewById(R.id.civ_avatar);
        this.d = (RoundConerImageView) findViewById(R.id.rciv_game_left);
        this.f = (RoundConerImageView) findViewById(R.id.rciv_game_right);
        this.g = (YYTextView) findViewById(R.id.tv_game_name_left);
        this.h = (YYTextView) findViewById(R.id.tv_game_name_right);
        this.i = (YYTextView) findViewById(R.id.tv_content);
        this.j = (YYTextView) findViewById(R.id.tv_tip);
        this.k = (YYImageView) findViewById(R.id.iv_trophy);
        this.i.setDrawingCacheEnabled(true);
        this.j.setTypeface(FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
    }

    private void Ac(int r2) {
        int r3 = StreakWinLevelDef.getStreakWinLevel(r2);
        if (r3 != 3) goto L5;
        this.b.setBackgroundResource(R.drawable.bg_streak_win_share_card_level1);
        this.c.setBorderColor(x0.b(R.color.color_7eda4c));
        this.i.setBackgroundResource(R.drawable.icon_streak_win_share_banner_level1);
        YYImageView r4 = this.k;
        int r0 = R.drawable.icon_trophy_level1;
    L15:
        r4.setImageResource(r0);
        return;
    L5:
        if (r3 != 5) goto L7;
        this.b.setBackgroundResource(R.drawable.bg_streak_win_share_card_level2);
        this.c.setBorderColor(x0.b(R.color.color_68b1de));
        this.i.setBackgroundResource(R.drawable.icon_streak_win_share_banner_level2);
        r4 = this.k;
        r0 = R.drawable.icon_trophy_level2;
        goto L15
    L7:
        if (r3 != 10) goto L9;
        this.b.setBackgroundResource(R.drawable.bg_streak_win_share_card_level3);
        this.c.setBorderColor(x0.b(R.color.color_f8a300f));
        this.i.setBackgroundResource(R.drawable.icon_streak_win_share_banner_level3);
        r4 = this.k;
        r0 = R.drawable.icon_trophy_level3;
        goto L15
    L9:
        if (r3 != 20) goto L17;
        this.b.setBackgroundResource(R.drawable.bg_streak_win_share_card_level4);
        this.c.setBorderColor(x0.b(R.color.color_fff26b));
        this.i.setBackgroundResource(R.drawable.icon_streak_win_share_banner_level4);
        r4 = this.k;
        r0 = R.drawable.icon_trophy_level4;
        goto L15
    }

    static /* synthetic */ boolean gc(c0 r0, boolean r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ void hc(c0 r0) {
        r0.qc();
    }

    static /* synthetic */ boolean jc(c0 r0, boolean r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ boolean lc(c0 r0, boolean r1) {
        r0.o = r1;
        return r1;
    }

    static /* synthetic */ n mc(c0 r0) {
        return r0.l;
    }

    private void pc() {
        com.yy.base.taskexecutor.u.q(new d(this));
    }

    private void qc() {
        if (this.l != null) goto L5;
        return;
    L5:
        if (this.m == true) goto L7;
        return;
    L7:
        if (this.n == true) goto L9;
        return;
    L9:
        if (this.o == true) goto L11;
        return;
    L11:
        if (this.p == true) goto L18;
        this.p = true;
        pc();
        return;
    }

    private void uc(YYTextView r4, String r5, String r6) {
        SpannableStringBuilder r0 = new SpannableStringBuilder(r5 + r6);
        r0.setSpan(new ForegroundColorSpan(x0.b(R.color.white)), 0, r5.length(), 33);
        r4.setText(r0);
    }

    private void wc(YYTextView r6, String r7) {
        SpannableStringBuilder r1 = new SpannableStringBuilder(String.format(x0.k(R.string.short_summary_streak_win_share), new Object[]{r7}));
        r1.setSpan(new TextAppearanceSpan(this.a, R.style.style_streak_win_count), 0, r7.length(), 33);
        r6.setText(r1);
        r6.setHorizontallyScrolling(false);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void xc(int r9, UserInfoKS r10, List<GameHistoryBean> r11, n r12) {
        if (r10 == null) goto L17;
        if (r12 == null) goto L18;
        this.p = false;
        Ac(r9);
        YYTextView r1 = this.i;
        StringBuilder r2 = new StringBuilder();
        r2.append(r9);
        String r13 = "";
        r2.append("");
        wc(r1, r2.toString());
        if (r11 != null) goto L8;
    L10:
        if (r11 != null) goto L12;
    L14:
        String r14 = "";
    L15:
        this.l = r12;
        com.yy.base.imageloader.g.T(this.c, r10.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r10.sex), com.yy.appbase.ui.utils.b.a(r10.sex), new a(this));
        com.yy.base.imageloader.g.T(this.d, r13, R.drawable.ico_share_game_sheep, R.drawable.ico_share_game_sheep, new b(this));
        com.yy.base.imageloader.g.T(this.f, r14, R.drawable.ico_share_game_knife, R.drawable.ico_share_game_knife, new c(this));
        invalidate();
        return;
    L12:
        if (r11.size() < 2) goto L14;
        GameHistoryBean r15 = r11.get(0);
        uc(this.g, x0.k(R.string.play), " " + r15.totalCount);
        r13 = r15.iconUrl;
        GameHistoryBean r16 = r11.get(1);
        uc(this.h, x0.k(R.string.play), " " + r16.totalCount);
        r14 = r16.iconUrl;
        goto L15
    L8:
        if (r11.size() != 1) goto L10;
        GameHistoryBean r17 = r11.get(0);
        uc(this.g, x0.k(R.string.play), " " + r17.totalCount);
        String r18 = r17.iconUrl;
        r14 = "";
        r13 = r18;
        goto L15
    L18:
        return;
    }
}
