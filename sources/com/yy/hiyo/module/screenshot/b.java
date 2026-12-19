package com.yy.hiyo.module.screenshot;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.ui.toast.h;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.yylite.commonbase.hiido.i;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class b extends com.yy.framework.core.ui.dialog.frame.YYDialog.b implements View.OnClickListener {
    private TextView a;
    private RecycleImageView b;
    private YYFrameLayout c;
    private YYRelativeLayout d;
    private YYLinearLayout f;
    private YYLinearLayout g;
    private RecycleImageView h;
    private YYFrameLayout i;
    private LinearLayout j;
    private d k;

    class a implements g.f {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            b.p(this.a).setVisibility(0);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r1) {
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.module.screenshot.b$b, reason: collision with other inner class name */
    class RunnableC2152b implements Runnable {
        final /* synthetic */ b a;

        RunnableC2152b(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
            h.c(x0.k(R.string.network_error), 0);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ b b;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ c b;

            a(c r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (b.v(this.b.b) == null) goto L5;
                b.v(this.b.b).fD(this.b.a, this.a);
            L5:
                this.b.b.dismiss();
            }
        }

        c(b r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r1 = "";
            if (b.r(this.b) == null) goto L20;
            b r0 = this.b;
            Bitmap r2 = b.s(r0, b.r(r0));
        L11:
            th = move-exception;
            if (r2 == null) goto L18;
            r2.recycle();
        L18:
            throw th;
        L13:
            m.l("ScreenShotDialog", "创建文件失败", new Object[0]);     // Catch: Throwable -> L11
            if (r2 == null) goto L20;
        L8:
            r2.recycle();
            goto L20
        L6:
            if (Environment.getExternalStorageState().equals("mounted") == false) goto L10;
            File r3 = new File(com.yy.base.utils.filestorage.b.l().u(), "share.png");     // Catch: Throwable -> L11 Exception -> L13
            FileOutputStream r4 = new FileOutputStream(r3);     // Catch: Throwable -> L11 Exception -> L13
            r1 = r3.getAbsolutePath();     // Catch: Throwable -> L11 Exception -> L13
            r2.compress(Bitmap.CompressFormat.PNG, 100, r4);     // Catch: Throwable -> L11 Exception -> L13
            r4.flush();     // Catch: Throwable -> L11 Exception -> L13
            r4.close();     // Catch: Throwable -> L11 Exception -> L13
            goto L8
        L10:
            throw new Exception("创建文件失败!");     // Catch: Throwable -> L11 Exception -> L13
        L20:
            if (TextUtils.isEmpty(r1) == true) goto L24;
            u.W(new a(this, r1));
            return;
        }
    }

    public interface d {
        void fD(int r1, String r2);

        List<com.yy.hiyo.share.base.a> i1();
    }

    public b(Context r2, d r3) {
        super(r2, R.style.Dialog_Fullscreen);
        this.k = r3;
        View r4 = LayoutInflater.from(r2).inflate(R.layout.layout_share_float_layer, null);
        setContentView(r4);
        z(r4);
        B();
    }

    private void B() {
        d r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        List<com.yy.hiyo.share.base.a> r1 = r0.i1();
        if (r1 != null) goto L8;
        return;
    L8:
        Iterator<com.yy.hiyo.share.base.a> r2 = r1.iterator();
    L10:
        if (r2.hasNext() == false) goto L31;
        com.yy.hiyo.share.base.a r3 = r2.next();
        if (r3.b() == 6) goto L10;
        YYImageView r4 = new YYImageView(getContext());
        int r5 = r3.b();
        int r6 = 0;
        if (r5 != 1) goto L17;
        int r7 = R.id.share_platform_line;
        r6 = R.drawable.ico_share_line;
    L30:
        r4.setImageResource(r6);
        r4.setId(r7);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(-2, -2);
        int r9 = w0.d(12.0f);
        r8.leftMargin = r9;
        r8.rightMargin = r9;
        this.j.addView(r4, r8);
        r4.setOnClickListener(this);
        goto L10
    L17:
        if (r5 != 2) goto L19;
        r7 = R.id.share_platform_whatsapp;
        r6 = R.drawable.ico_share_whatsapp;
        goto L30
    L19:
        if (r5 != 3) goto L21;
        r7 = R.id.share_platform_instagram;
        r6 = R.drawable.ico_share_ins;
        goto L30
    L21:
        if (r5 != 5) goto L23;
        r7 = R.id.share_platform_facebook;
        r6 = R.drawable.ico_share_facebook;
        goto L30
    L23:
        if (r5 == 9) goto L25;
        r7 = 0;
        goto L30
    L25:
        r7 = R.id.share_platform_vk;
        r6 = R.drawable.ico_share_vk;
        goto L30
    }

    private Bitmap C(View r6) {
        int r0 = r6.getWidth();
        int r1 = r6.getHeight();
        Bitmap r2 = com.yy.base.memoryrecycle.b.a(r0, r1, Bitmap.Config.ARGB_8888);
        Canvas r3 = new Canvas(r2);
        r3.drawColor(-1);
        r6.layout(0, 0, r0, r1);
        r6.draw(r3);
        return r2;
    }

    private void E(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("function_id", "1").p("page_id", "2").p("share_channel", r4));
    }

    private void F(int r2) {
        u.q(new c(this, r2));
    }

    static /* synthetic */ YYFrameLayout p(b r0) {
        return r0.c;
    }

    static /* synthetic */ YYFrameLayout r(b r0) {
        return r0.i;
    }

    static /* synthetic */ Bitmap s(b r0, View r1) {
        return r0.C(r1);
    }

    static /* synthetic */ d v(b r0) {
        return r0.k;
    }

    private void z(View r2) {
        this.a = (TextView) r2.findViewById(R.id.iv_share_close);
        this.b = (RecycleImageView) r2.findViewById(R.id.iv_share_background);
        this.c = (YYFrameLayout) r2.findViewById(R.id.fl_share_content);
        this.d = (YYRelativeLayout) r2.findViewById(R.id.rl_share_root);
        this.f = (YYLinearLayout) r2.findViewById(R.id.ll_share_content);
        this.h = (RecycleImageView) r2.findViewById(R.id.iv_share_background_view);
        this.g = (YYLinearLayout) r2.findViewById(R.id.ll_share_content_view);
        this.i = (YYFrameLayout) r2.findViewById(R.id.fl_share_content_view);
        this.j = (LinearLayout) r2.findViewById(R.id.share_platform_container);
        this.a.setOnClickListener(this);
        this.d.setOnClickListener(this);
    }

    public void D(String r8) {
        int r0 = a1.f().e();
        int r1 = a1.f().m();
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) this.c.getLayoutParams();
        double r3 = r0;
        r2.topMargin = (int) (0.07d * r3);
        this.c.setLayoutParams(r2);
        FrameLayout.LayoutParams r4 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        r4.width = (int) (((double) r1) * 0.65d);
        r4.height = (int) (r3 * 0.65d);
        this.f.setLayoutParams(r4);
        g.s0(this.b, r8).F(true).E(true).v(new a(this)).m();
        g.s0(this.h, r8).F(true).E(true).m();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        u.W(new RunnableC2152b(this));
        int r3 = r2.getId();
        if (r3 != R.id.share_platform_instagram) goto L7;
        E("4");
        int r4 = 3;
    L5:
        F(r4);
        return;
    L7:
        if (r3 != R.id.share_platform_line) goto L10;
        E("2");
        r4 = 1;
        goto L5
    L10:
        if (r3 != R.id.share_platform_facebook) goto L13;
        E("1");
        r4 = 5;
        goto L5
    L13:
        if (r3 != R.id.share_platform_whatsapp) goto L16;
        E("3");
        r4 = 2;
        goto L5
    L16:
        if (r3 != R.id.share_platform_vk) goto L19;
        F(9);
        E("6");
        return;
    L19:
        if (r3 != R.id.iv_share_close) goto L21;
    L22:
        dismiss();
        return;
    L21:
        if (r3 == R.id.rl_share_root) goto L22;
    }
}
