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
public class r extends YYRelativeLayout {
    private Context a;
    private RoundConerImageView b;
    private CircleImageView c;
    private YYTextView d;
    private YYTextView f;
    private n g;
    private boolean h;
    private boolean i;
    private boolean j;

    class a implements com.yy.base.imageloader.g.f {
        final /* synthetic */ r a;

        a(r r1) {
            this.a = r1;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            r.S(this.a, true);
            r.T(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r2) {
            r.S(this.a, true);
            r.T(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class b implements com.yy.base.imageloader.g.f {
        final /* synthetic */ r a;

        b(r r1) {
            this.a = r1;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            r.U(this.a, true);
            r.T(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r2) {
            r.U(this.a, true);
            r.T(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class c implements Runnable {
        final /* synthetic */ r a;

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                r.V(this.a.a).a("");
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
                r.V(this.b.a).a(this.a);
            }
        }

        c(r r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap r0 = com.yy.base.imageloader.q.b(this.a);
            if (r0 != null) goto L6;
            com.yy.base.taskexecutor.u.W(new a(this));
            return;
        L6:
            com.yy.base.taskexecutor.u.W(new b(this, com.yy.base.imageloader.q.h(r0, "pkGameShare", w1.d0(), Bitmap.CompressFormat.JPEG)));
        }
    }

    public r(Context r3) {
        super(r3);
        this.a = r3;
        LayoutInflater.from(r3).inflate(R.layout.layout_pk_game_share_card, this, true);
        this.b = (RoundConerImageView) findViewById(R.id.rciv_game_icon);
        this.c = (CircleImageView) findViewById(R.id.cciv_avatar);
        this.d = (YYTextView) findViewById(R.id.tv_nick_name);
        YYTextView r4 = (YYTextView) findViewById(R.id.tv_card_title);
        this.f = r4;
        r4.setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
    }

    static /* synthetic */ boolean S(r r0, boolean r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ void T(r r0) {
        r0.X();
    }

    static /* synthetic */ boolean U(r r0, boolean r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ n V(r r0) {
        return r0.g;
    }

    private void W() {
        com.yy.base.taskexecutor.u.q(new c(this));
    }

    private void X() {
        if (this.g != null) goto L5;
        return;
    L5:
        if (this.h == true) goto L7;
        return;
    L7:
        if (this.i == true) goto L9;
        return;
    L9:
        if (this.j == true) goto L15;
        this.j = true;
        W();
        return;
    }

    public void Y(UserInfoKS r4, String r5, n r6) {
        if (r4 == null) goto L7;
        if (r6 == null) goto L8;
        this.j = false;
        this.g = r6;
        this.d.setText(r4.nick);
        com.yy.base.imageloader.g.T(this.c, r4.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r4.sex), com.yy.appbase.ui.utils.b.a(r4.sex), new a(this));
        com.yy.base.imageloader.g.T(this.b, r5, R.drawable.icon_default_photo, R.drawable.icon_default_photo, new b(this));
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
