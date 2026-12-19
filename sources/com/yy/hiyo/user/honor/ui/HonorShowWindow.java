package com.yy.hiyo.user.honor.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.honor.HonorInfo;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.share.base.ShareChannelIdDef;
import com.yy.hiyo.user.honor.c;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class HonorShowWindow extends DefaultWindow implements View.OnClickListener {
    private LinearLayout a;
    private RecycleImageView b;
    private TextView c;
    private TextView d;
    private HonorShareView f;
    private ImageView g;
    private ImageView h;
    private TextView i;
    private Runnable j;
    private int k;
    private Animation l;
    private c m;
    private boolean n;

    class a implements g.f {
        final /* synthetic */ HonorShowWindow a;

        a(HonorShowWindow r1) {
            this.a = r1;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            HonorShowWindow.uc(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r1) {
            HonorShowWindow.uc(this.a);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class b implements Runnable {
        final /* synthetic */ HonorShowWindow a;

        b(HonorShowWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (HonorShowWindow.wc(this.a) != null) goto L5;
            return;
        L5:
            HonorShowWindow.Ac(this.a);
            if (HonorShowWindow.xc(this.a) > 0) goto L8;
            HonorShowWindow.Bc(this.a).zj();
            return;
        L8:
            HonorShowWindow.wc(this.a).setText(x0.l(R.string.tap_to_continue, new Object[]{Integer.valueOf(HonorShowWindow.xc(this.a))}));
            u.X(HonorShowWindow.Cc(this.a), 1000);
        }
    }

    public HonorShowWindow(Context r1, c r2, String r3) {
        super(r1, r2, r3);
        this.m = r2;
        Ec();
    }

    static /* synthetic */ int Ac(HonorShowWindow r2) {
        int r0 = r2.k;
        r2.k = r0 - 1;
        return r0;
    }

    static /* synthetic */ c Bc(HonorShowWindow r0) {
        return r0.m;
    }

    static /* synthetic */ Runnable Cc(HonorShowWindow r0) {
        return r0.j;
    }

    private void Ec() {
        View.inflate(getContext(), R.layout.user_honor_layout, getBaseLayer());
        this.a = (LinearLayout) findViewById(R.id.ll_share_container);
        this.c = (TextView) findViewById(R.id.honor_name);
        this.d = (TextView) findViewById(R.id.honor_desc);
        this.b = (RecycleImageView) findViewById(R.id.honor_img);
        this.f = (HonorShareView) findViewById(R.id.share_view);
        this.i = (TextView) findViewById(R.id.count_down_second);
        this.g = (ImageView) findViewById(R.id.iv_save_album_btn);
        this.h = (ImageView) findViewById(R.id.iv_save_album_decoration);
        Fc();
        this.g.setOnClickListener(this);
        this.i.setOnClickListener(this);
    }

    private void Fc() {
        List<com.yy.hiyo.share.base.a> r0 = this.m.i1();
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<com.yy.hiyo.share.base.a> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L28;
        com.yy.hiyo.share.base.a r2 = r1.next();
        YYImageView r3 = new YYImageView(getContext());
        int r4 = x0.d(R.dimen.winning_streak_share_icon_size);
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(r4, r4);
        int r6 = w0.d(12.0f);
        r5.leftMargin = r6;
        r5.rightMargin = r6;
        int r7 = r2.b();
        int r8 = 0;
        if (r7 != 1) goto L11;
        r8 = R.id.share_platform_line;
        int r9 = R.drawable.ico_share_line;
    L27:
        r3.setId(r8);
        r3.setImageResource(r9);
        this.a.addView(r3, r5);
        r3.setOnClickListener(this);
        goto L7
    L11:
        if (r7 != 2) goto L13;
        r8 = R.id.share_platform_whatsapp;
        r9 = R.drawable.ico_share_whatsapp;
        goto L27
    L13:
        if (r7 != 3) goto L15;
        r8 = R.id.share_platform_instagram;
        r9 = R.drawable.ico_share_ins;
        goto L27
    L15:
        if (r7 != 5) goto L17;
        r8 = R.id.share_platform_facebook;
        r9 = R.drawable.ico_share_facebook;
        goto L27
    L17:
        if (r7 != 6) goto L19;
        r8 = R.id.share_platform_messenger;
        r9 = R.drawable.ico_share_messenger;
        goto L27
    L19:
        if (r7 == 9) goto L21;
        r9 = 0;
        goto L27
    L21:
        r8 = R.id.share_platform_vk;
        r9 = R.drawable.ico_share_vk;
        goto L27
    }

    private void Ic(int r2) {
        c r0 = this.m;
        if (r0 == null) goto L6;
        r0.o8(r2);
        return;
    }

    private void Jc() {
        RotateAnimation r7 = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        this.l = r7;
        r7.setDuration(8000);
        this.l.setFillAfter(true);
        this.l.setInterpolator(new LinearInterpolator());
        this.l.setRepeatMode(1);
        this.l.setRepeatCount(-1);
        this.h.setVisibility(0);
        this.h.startAnimation(this.l);
    }

    private void Kc() {
        Runnable r0 = this.j;
        if (r0 == null) goto L5;
        u.Y(r0);
    L5:
        this.i.setText(x0.k(R.string.tap_to_continue_no_timer));
    }

    private void Mc() {
        Animation r0 = this.l;
        if (r0 == null) goto L5;
        r0.cancel();
        this.l = null;
    L5:
        this.h.setVisibility(8);
    }

    private void Nc() {
        if (this.n == false) goto L5;
        return;
    L5:
        this.k = 10;
        if (this.j != null) goto L8;
        this.j = new b(this);
    L8:
        this.i.setText(x0.l(R.string.tap_to_continue, new Object[]{Integer.valueOf(this.k)}));
        u.X(this.j, 1000);
    }

    static /* synthetic */ void uc(HonorShowWindow r0) {
        r0.Nc();
    }

    static /* synthetic */ TextView wc(HonorShowWindow r0) {
        return r0.i;
    }

    static /* synthetic */ int xc(HonorShowWindow r0) {
        return r0.k;
    }

    public void Oc() {
        c r0 = this.m;
        if (r0 == null) goto L5;
        HonorInfo r1 = r0.II();
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        this.c.setText(r1.getName());
        this.d.setText(r1.getDesc());
        g.T(this.b, r1.getBicon(), 0, 0, new a(this));
        this.f.u(r1);
        return;
    L5:
        r1 = null;
        goto L6
    }

    public View getShareView() {
        return this.f;
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        this.n = false;
        Jc();
        Oc();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        int r3 = r2.getId();
        if (r3 != R.id.iv_save_album_btn) goto L8;
        Mc();
        c r4 = this.m;
        if (r4 == null) goto L13;
        r4.lA();
    L13:
        Kc();
        this.n = true;
        return;
    L8:
        if (r3 != R.id.count_down_second) goto L10;
        this.m.zj();
        goto L13
    L10:
        int r5 = ShareChannelIdDef.b(r3);
        if (r5 == (-1)) goto L13;
        Ic(r5);
        goto L13
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        Kc();
        Mc();
    }
}
