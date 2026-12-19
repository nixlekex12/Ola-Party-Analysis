package com.yy.hiyo.share.sharetype;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
public class p extends YYConstraintLayout {
    private RecycleImageView d;
    private RecycleImageView f;
    private YYTextView g;
    private YYTextView h;
    private YYTextView i;
    private YYTextView j;
    private boolean k;
    private boolean l;
    private int m;

    class a implements com.yy.base.imageloader.g.f {
        final /* synthetic */ n a;
        final /* synthetic */ p b;

        a(p r1, n r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            p.r3(this.b, true);
            p.s3(this.b, this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r4) {
            com.yy.base.featurelog.d.a("FTSHAREDrawerInvite", "load card bg error: %s", new Object[]{r4});
            p.r3(this.b, true);
            p.s3(this.b, this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class b implements com.yy.base.imageloader.g.f {
        final /* synthetic */ n a;
        final /* synthetic */ p b;

        b(p r1, n r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            p.t3(this.b, true);
            p.s3(this.b, this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r4) {
            com.yy.base.featurelog.d.a("FTSHAREDrawerInvite", "load card avatar error: %s", new Object[]{r4});
            p.t3(this.b, true);
            p.s3(this.b, this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class c implements Runnable {
        final /* synthetic */ n a;
        final /* synthetic */ p b;

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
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

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ c b;

            b(c r1, String r2) {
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

        c(p r1, n r2) {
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
            com.yy.base.taskexecutor.u.W(new b(this, com.yy.base.imageloader.q.h(r0, "invite_share", w1.W() + "/share" + File.separator, Bitmap.CompressFormat.JPEG)));
        }
    }

    public p(Context r1, int r2) {
        super(r1);
        this.m = r2;
        u3(r1);
    }

    private void B3(n r2) {
        if (this.k == true) goto L5;
        return;
    L5:
        if (this.l == false) goto L9;
        v3(r2);
        return;
    }

    static /* synthetic */ boolean r3(p r0, boolean r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ void s3(p r0, n r1) {
        r0.B3(r1);
    }

    static /* synthetic */ boolean t3(p r0, boolean r1) {
        r0.l = r1;
        return r1;
    }

    private void u3(Context r2) {
        z3(r2, this.m);
        this.d = (RecycleImageView) findViewById(R.id.iv_profile_share_bg);
        this.f = (RecycleImageView) findViewById(R.id.iv_profile_share_avatar);
        this.g = (YYTextView) findViewById(R.id.tv_profile_user_nick);
        this.h = (YYTextView) findViewById(R.id.tv_profile_user_id);
        this.i = (YYTextView) findViewById(R.id.tv_profile_share_title);
        this.j = (YYTextView) findViewById(R.id.tv_profile_share_subtitle);
    }

    private void v3(n r2) {
        com.yy.base.taskexecutor.u.q(new c(this, r2));
    }

    private int w3(int r2) {
        if (r2 != 7) goto L6;
        return R.drawable.bg_share_card_snapchat;
    L6:
        return R.drawable.ico_drawer_invite_bg;
    }

    private String y3(String r3, int r4) {
        if (r4 != 7) goto L7;
        StringBuilder r5 = new StringBuilder();
        r5.append(r3);
        int r6 = w0.d(210.0f);
        float r1 = 75.0f;
    L5:
        r5.append(x1.v(r6, w0.d(r1), false));
        return r5.toString();
    L7:
        r5 = new StringBuilder();
        r5.append(r3);
        r6 = w0.d(300.0f);
        r1 = 157.0f;
        goto L5
    }

    private void z3(Context r3, int r4) {
        if (r4 != 7) goto L8;
        View.inflate(r3, R.layout.layout_share_card_snapchat, this);
        View r5 = findViewById(R.id.cl_profile_body);
        ViewGroup.LayoutParams r6 = r5.getLayoutParams();
        if (r6 == null) goto L7;
        r6.width = w0.i();
        r5.setLayoutParams(r6);
    L7:
        ViewGroup.LayoutParams r7 = new ViewGroup.LayoutParams(-2, -2);
    L9:
        setLayoutParams(r7);
        return;
    L8:
        LayoutInflater.from(r3).inflate(R.layout.layout_profile_share_card_horizontal, this, true);
        r7 = new ViewGroup.LayoutParams(-2, -2);
        goto L9
    }

    public void C3(String r5, String r6, String r7, long r8, int r10, @Nullable String r11, @Nullable String r12, n r13) {
        if (r13 != null) goto L4;
        return;
    L4:
        int r0 = w3(this.m);
        if (p1.G(r5) == false) goto L7;
        com.yy.base.imageloader.g.T(this.d, y3(r5, this.m), r0, r0, new a(this, r13));
    L8:
        YYTextView r9 = this.g;
        if (r9 == null) goto L11;
        r9.setText(r7);
    L11:
        YYTextView r14 = this.h;
        if (r14 == null) goto L14;
        r14.setText(x0.l(R.string.short_tips_profile_share_user_id, new Object[]{Long.valueOf(r8)}));
    L14:
        YYTextView r15 = this.i;
        if (r15 == null) goto L17;
        r15.setText(r11);
    L17:
        YYTextView r16 = this.j;
        if (r16 == null) goto L20;
        r16.setText(r12);
    L20:
        RecycleImageView r17 = this.f;
        if (r17 == null) goto L23;
        com.yy.base.imageloader.g.T(r17, r6 + x1.s(120), com.yy.appbase.ui.utils.b.a(r10), com.yy.appbase.ui.utils.b.a(r10), new b(this, r13));
    L23:
        invalidate();
        return;
    L7:
        this.d.setImageResource(r0);
        this.k = true;
        B3(r13);
        goto L8
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
