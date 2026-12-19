package com.yy.hiyo.videorecord.video.view;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.hiyo.videorecord.VideoConstant;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes9.dex */
public class b extends Dialog {
    private e a;
    private YYFrameLayout b;
    private RecycleImageView c;
    private c d;
    private com.yy.hiyo.videorecord.base.a f;
    private YYLinearLayout g;
    private Context h;
    private com.yy.hiyo.videorecord.video.a.e i;
    private boolean j;
    private ViewGroup k;
    private boolean l;
    private boolean m;

    class a implements Function0<Unit> {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        public Unit a() {
            b.b(this.a);     // Catch: Exception -> L4
            return null;
        L4:
            e = move-exception;
            m.c("BBSVideoVIewFullDialog", "onBackPressed error", e, new Object[0]);
            return null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            return a();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.videorecord.video.view.b$b, reason: collision with other inner class name */
    class RunnableC2436b implements Runnable {
        final /* synthetic */ Function0 a;
        final /* synthetic */ b b;

        /* JADX INFO: renamed from: com.yy.hiyo.videorecord.video.view.b$b$a */
        class a implements Runnable {
            final /* synthetic */ RunnableC2436b a;

            a(RunnableC2436b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                Function0 r0 = this.a.a;
                if (r0 == null) goto L6;
                r0.invoke();
                return;
            }
        }

        RunnableC2436b(b r1, Function0 r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap r0 = b.c(this.b).getCurrentFrame();
            if (r0 == null) goto L5;
            b.d(this.b).setImageBitmap(r0);
            b.d(this.b).setVisibility(0);
        L5:
            b.e(this.b).removeView(b.c(this.b));
            if (b.f(this.b) == null) goto L8;
            b.f(this.b).c(b.c(this.b));
        L8:
            b.e(this.b).post(new a(this));
        }
    }

    public interface c {
        void a(e r1);

        void b(e r1);

        void c(e r1);
    }

    public b(@NonNull Context r2, e r3, com.yy.hiyo.videorecord.base.a r4, com.yy.hiyo.videorecord.video.a.e r5) {
        super(r2, R.style.dialog_full_screen);
        this.a = r3;
        this.f = r4;
        this.h = r2;
        this.i = r5;
    }

    public b(@NonNull Context r2, e r3, com.yy.hiyo.videorecord.base.a r4, com.yy.hiyo.videorecord.video.a.e r5, ViewGroup r6) {
        super(r2, R.style.dialog_full_screen);
        this.a = r3;
        this.f = r4;
        this.h = r2;
        this.i = r5;
        this.k = r6;
    }

    public static /* synthetic */ void a(b r0, View r1) {
        r0.h(r1);
    }

    static /* synthetic */ void b(b r0) {
        super.onBackPressed();
    }

    static /* synthetic */ e c(b r0) {
        return r0.a;
    }

    static /* synthetic */ RecycleImageView d(b r0) {
        return r0.c;
    }

    static /* synthetic */ YYFrameLayout e(b r0) {
        return r0.b;
    }

    static /* synthetic */ c f(b r0) {
        return r0.d;
    }

    private void g() {
        this.b = (YYFrameLayout) findViewById(R.id.container);
        this.c = (RecycleImageView) findViewById(R.id.placeholder);
        findViewById(R.id.imageBack).setOnClickListener(new com.yy.hiyo.videorecord.video.view.a(this));
        c r0 = this.d;
        if (r0 == null) goto L6;
        r0.a(this.a);
    L6:
        if (this.a.getParent() != null) goto L8;
    L10:
        ViewGroup r1 = this.k;
        if (r1 != null) goto L14;
        YYFrameLayout r2 = this.b;
        View r3 = this.a;
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-1, -1);
    L13:
        r2.addView(r3, r4);
        YYLinearLayout r5 = (YYLinearLayout) this.a.findViewById(R.id.llProgress);
        this.g = r5;
        ViewGroup.LayoutParams r6 = r5.getLayoutParams();
        r6.width = a1.f().m();
        this.a.setVideoScaleType(2);
        this.a.F(this.f, null);
        return;
    L14:
        r1.removeAllViews();
        this.k.addView(this.a, new RelativeLayout.LayoutParams(-1, -1));
        if ((this.k.getParent() instanceof ViewGroup) == false) goto L17;
        ((ViewGroup) this.k.getParent()).removeView(this.k);
    L17:
        r2 = this.b;
        r3 = this.k;
        r4 = new FrameLayout.LayoutParams(-1, -1);
        goto L13
    L8:
        if ((this.a.getParent() instanceof ViewGroup) == false) goto L10;
        ((ViewGroup) this.a.getParent()).removeView(this.a);
        goto L10
    }

    private /* synthetic */ void h(View r1) {
        onBackPressed();
    }

    private void i(Function0<Unit> r3) {
        if (com.yy.hiyo.videorecord.video.common.impl.c.x().isPlaying() == false) goto L5;
        com.yy.hiyo.videorecord.video.common.impl.c.x().pause();
    L5:
        this.a.post(new RunnableC2436b(this, r3));
    }

    private void j() {
        if (this.a.getIVideoPlayerManager() != null) goto L5;
        this.a.getContainer().removeAllViews();
        this.i.Z();
        this.a.t(this.f.e);
        return;
    L5:
        if (com.yy.hiyo.videorecord.video.common.impl.c.x().d() == VideoConstant.PlayState.IDLE.getPlayState()) goto L7;
        com.yy.hiyo.videorecord.video.common.impl.c.x().resume();
        return;
    L7:
        this.a.getContainer().removeAllViews();
        this.i.Z();
        com.yy.hiyo.videorecord.video.common.impl.c.x().I(this.f.e, 100, false, this.h);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ViewGroup.LayoutParams r0 = this.g.getLayoutParams();
        r0.width = a1.f().m() - w0.d(30.0f);
        if (this.j == false) goto L5;
        this.a.setMute(com.yy.hiyo.videorecord.video.common.impl.c.x().C());
        this.a.setMuteImage(0);
    L6:
        c r1 = this.d;
        if (r1 == null) goto L9;
        r1.b(this.a);
    L9:
        this.c.setImageDrawable(null);
        super.dismiss();
        return;
    L5:
        this.a.setMute(false);
        goto L6
    }

    public void k(c r1) {
        this.d = r1;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        i(new a(this));
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle r3) {
        super.onCreate(r3);
        requestWindowFeature(1);
        Window r4 = getWindow();
        if (r4 == null) goto L5;
        r4.setFlags(67108864, 67108864);
        WindowManager.LayoutParams r0 = r4.getAttributes();
        r0.width = -1;
        r0.height = -1;
        r4.setAttributes(r0);
        r4.setWindowAnimations(R.style.alpha_dialog_anim);
    L5:
        setContentView(R.layout.video_player_full_layout);
        g();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean r2) {
        super.onWindowFocusChanged(r2);
        if (r2 == false) goto L11;
        boolean r3 = this.a.getMuteImageVisible();
        this.j = r3;
        if (r3 == false) goto L7;
        this.a.setMuteImage(8);
    L7:
        this.a.H();
        this.a.setMute(false);
        this.l = true;
        if (this.m == true) goto L12;
        j();
        return;
    L12:
        return;
    }
}
