package com.yy.hiyo.share.sharetype;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ViewConstructor"})
public class u extends YYConstraintLayout {
    private RecycleImageView d;
    private RecycleImageView f;
    private YYTextView g;
    private YYTextView h;
    private YYTextView i;
    private YYTextView j;
    private int k;
    private String l;

    class a implements com.yy.base.imageloader.g.f {
        final /* synthetic */ n a;
        final /* synthetic */ u b;

        a(u r1, n r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            u.r3(this.b, this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r3) {
            com.yy.base.featurelog.d.a("FTSHAREProfile", "profile share load avatar failed: %s", new Object[]{r3});
            u.r3(this.b, this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class b implements Runnable {
        final /* synthetic */ n a;
        final /* synthetic */ u b;

        class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                n r0 = this.a.a;
                if (r0 == null) goto L6;
                r0.a("");
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.share.sharetype.u$b$b, reason: collision with other inner class name */
        class RunnableC2346b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ b b;

            RunnableC2346b(b r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                n r0 = this.b.a;
                if (r0 == null) goto L6;
                r0.a(this.a);
                return;
            }
        }

        b(u r1, n r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap r0 = com.yy.base.imageloader.q.b(this.b);
            if (r0 != null) goto L6;
            com.yy.base.taskexecutor.u.W(new a(this));
            return;
        L6:
            String r3 = d1.p("last_profile_share_image_name", "");
            if (p1.G(r3) == true) goto L9;
        L11:
            String r1 = com.yy.base.imageloader.q.h(r0, System.currentTimeMillis() + "profile_share", w1.d0(), Bitmap.CompressFormat.JPEG);
            d1.y("last_profile_share_image_name", r1);
            com.yy.base.taskexecutor.u.W(new RunnableC2346b(this, r1));
            return;
        L9:
            if (w1.j0(r3) == false) goto L11;
            w1.B(new File(r3));
            d1.y("last_profile_share_image_name", "");
            goto L11
        }
    }

    public u(Context r1, int r2, String r3) {
        super(r1);
        this.k = r2;
        this.l = r3;
        s3(r1);
    }

    static /* synthetic */ void r3(u r0, n r1) {
        r0.t3(r1);
    }

    private void t3(n r2) {
        com.yy.base.taskexecutor.u.q(new b(this, r2));
    }

    private String u3(String r2, int r3) {
        if (r3 != 5) goto L5;
        StringBuilder r4 = new StringBuilder();
        r4.append(r2);
        float r5 = 150.0f;
    L7:
        r4.append(x1.s(w0.d(r5)));
        return r4.toString();
    L5:
        if (r3 == 7) goto L9;
        r4 = new StringBuilder();
        r4.append(r2);
        r5 = 100.0f;
        goto L7
    L9:
        r4 = new StringBuilder();
        r4.append(r2);
        r5 = 70.0f;
        goto L7
    }

    private int v3(int r2, String r3) {
        if (r2 == 5) goto L15;
        if (r2 != 7) goto L7;
        return R.drawable.bg_share_card_snapchat;
    L7:
        if ("drawer".equals(this.l) == false) goto L10;
        return R.drawable.ico_profile_center_share_bg_vertical;
    L10:
        return R.drawable.ico_profile_page_share_bg_vertical;
    L15:
        if (com.yy.base.env.a.e() == false) goto L17;
        return R.drawable.ico_profile_page_share_bg_horizontal;
    L17:
        if ("drawer".equals(this.l) == false) goto L22;
        return R.drawable.ico_profile_center_share_bg_horizontal;
    L22:
        return R.drawable.ico_profile_page_share_bg_horizontal;
    }

    private void w3(Context r3, int r4) {
        if (r4 == 5) goto L10;
        LayoutInflater r5 = LayoutInflater.from(r3);
        if (r4 == 7) goto L7;
        int r6 = R.layout.layout_profile_share_card_vertical;
    L11:
        r5.inflate(r6, this, true);
    L12:
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        return;
    L7:
        r5.inflate(R.layout.layout_share_card_snapchat, this, true);
        View r7 = findViewById(R.id.cl_profile_body);
        ViewGroup.LayoutParams r8 = r7.getLayoutParams();
        if (r8 == null) goto L12;
        r8.width = w0.i();
        r7.setLayoutParams(r8);
        goto L12
    L10:
        r5 = LayoutInflater.from(r3);
        r6 = R.layout.layout_profile_share_card_horizontal;
        goto L11
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void s3(Context r2) {
        w3(r2, this.k);
        this.d = (RecycleImageView) findViewById(R.id.iv_profile_share_bg);
        this.f = (RecycleImageView) findViewById(R.id.iv_profile_share_avatar);
        this.g = (YYTextView) findViewById(R.id.tv_profile_user_nick);
        this.h = (YYTextView) findViewById(R.id.tv_profile_user_id);
        this.i = (YYTextView) findViewById(R.id.tv_profile_share_title);
        this.j = (YYTextView) findViewById(R.id.tv_profile_share_subtitle);
        YYTextView r3 = this.g;
        if (r3 == null) goto L5;
        FontUtils.d(r3, FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
    L5:
        YYTextView r4 = this.h;
        if (r4 == null) goto L9;
        FontUtils.d(r4, FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        return;
    }

    public void y3(String r4, String r5, long r6, int r8, String r9, String r10, n r11) {
        YYTextView r0 = this.g;
        if (r0 == null) goto L5;
        r0.setText(r5);
    L5:
        YYTextView r7 = this.h;
        if (r7 == null) goto L8;
        r7.setText(x0.l(R.string.short_tips_profile_share_user_id, new Object[]{Long.valueOf(r6)}));
    L8:
        YYTextView r12 = this.i;
        if (r12 == null) goto L11;
        r12.setText(r9);
    L11:
        YYTextView r13 = this.j;
        if (r13 == null) goto L14;
        r13.setText(r10);
    L14:
        RecycleImageView r14 = this.f;
        if (r14 == null) goto L17;
        com.yy.base.imageloader.g.T(r14, u3(r4, this.k), com.yy.appbase.ui.utils.b.a(r8), com.yy.appbase.ui.utils.b.a(r8), new a(this, r11));
    L17:
        RecycleImageView r15 = this.d;
        if (r15 == null) goto L20;
        r15.setImageResource(v3(this.k, this.l));
    L20:
        invalidate();
    }
}
