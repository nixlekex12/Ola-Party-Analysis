package com.yy.hiyo.share.sharetype;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes9.dex */
public class a0 extends YYRelativeLayout {
    private Context a;
    private RoundConerImageView b;
    private CircleImageView c;
    private YYTextView d;
    private YYTextView f;
    private YYTextView g;
    private n h;
    private boolean i;
    private boolean j;
    private boolean k;

    class a implements com.yy.base.imageloader.g.f {
        final /* synthetic */ a0 a;

        a(a0 r1) {
            this.a = r1;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            a0.S(this.a, true);
            a0.T(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r2) {
            a0.S(this.a, true);
            a0.T(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class b implements com.yy.base.imageloader.g.f {
        final /* synthetic */ a0 a;

        b(a0 r1) {
            this.a = r1;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            a0.U(this.a, true);
            a0.T(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r2) {
            a0.U(this.a, true);
            a0.T(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class c implements Runnable {
        final /* synthetic */ a0 a;

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                a0.V(this.a.a).a("");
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
                a0.V(this.b.a).a(this.a);
            }
        }

        c(a0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap r0 = com.yy.base.imageloader.q.b(this.a);
            if (r0 != null) goto L6;
            com.yy.base.taskexecutor.u.W(new a(this));
            return;
        L6:
            com.yy.base.taskexecutor.u.W(new b(this, com.yy.base.imageloader.q.h(r0, "singleGameShare", w1.d0(), Bitmap.CompressFormat.JPEG)));
        }
    }

    public a0(Context r3) {
        super(r3);
        this.a = r3;
        LayoutInflater.from(r3).inflate(R.layout.layout_single_game_share_card, this, true);
        this.b = (RoundConerImageView) findViewById(R.id.rciv_game_icon);
        this.c = (CircleImageView) findViewById(R.id.cciv_avatar);
        this.d = (YYTextView) findViewById(R.id.tv_nick_name);
        this.f = (YYTextView) findViewById(R.id.tv_game_record);
        YYTextView r4 = (YYTextView) findViewById(R.id.tv_card_title);
        this.g = r4;
        r4.setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
    }

    static /* synthetic */ boolean S(a0 r0, boolean r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ void T(a0 r0) {
        r0.X();
    }

    static /* synthetic */ boolean U(a0 r0, boolean r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ n V(a0 r0) {
        return r0.h;
    }

    private void W() {
        com.yy.base.taskexecutor.u.q(new c(this));
    }

    private void X() {
        if (this.h != null) goto L5;
        return;
    L5:
        if (this.i == true) goto L7;
        return;
    L7:
        if (this.j == true) goto L9;
        return;
    L9:
        if (this.k == true) goto L15;
        this.k = true;
        W();
        return;
    }

    public void Y(UserInfoKS r3, String r4, long r5, n r7) {
        if (r3 == null) goto L7;
        if (r7 == null) goto L8;
        this.k = false;
        this.h = r7;
        this.d.setText(r3.nick);
        this.f.setText("" + r5);
        com.yy.base.imageloader.g.T(this.c, r3.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r3.sex), com.yy.appbase.ui.utils.b.a(r3.sex), new a(this));
        com.yy.base.imageloader.g.T(this.b, r4, R.drawable.icon_default_photo, R.drawable.icon_default_photo, new b(this));
        invalidate();
        return;
    L8:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
