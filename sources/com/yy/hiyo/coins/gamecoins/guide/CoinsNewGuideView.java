package com.yy.hiyo.coins.gamecoins.guide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.imageloader.o;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.coins.h;
import com.yy.hiyo.dyres.api.DyResLoader;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class CoinsNewGuideView extends YYRelativeLayout {
    private View a;
    private YYTextView b;
    private YYTextView c;
    private YYTextView d;
    private View f;
    private YYImageView g;
    private YYImageView h;
    private YYImageView i;
    private int j;
    private View k;
    private ViewTreeObserver.OnGlobalLayoutListener l;
    private Runnable m;

    class a implements View.OnClickListener {
        final /* synthetic */ CoinsNewGuideView a;

        a(CoinsNewGuideView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            CoinsNewGuideView.S(this.a);
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ CoinsNewGuideView a;

        b(CoinsNewGuideView r1) {
            this.a = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewTreeObserver r0 = this.a.getViewTreeObserver();
            if (r0 != null) goto L5;
            return;
        L5:
            r0.removeOnGlobalLayoutListener(this);
            CoinsNewGuideView.T(this.a);
        }
    }

    class c implements Runnable {
        final /* synthetic */ CoinsNewGuideView a;

        c(CoinsNewGuideView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CoinsNewGuideView.U(this.a) <= 0) goto L5;
            u.X(this, 1000);
            CoinsNewGuideView.W(this.a).setText(String.valueOf(CoinsNewGuideView.U(this.a)));
            CoinsNewGuideView.V(this.a);
            return;
        L5:
            CoinsNewGuideView.S(this.a);
        }
    }

    class d implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ CoinsNewGuideView a;

        d(CoinsNewGuideView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            if (r.e(r3) == true) goto L9;
            Bitmap r4 = o.c(r3, com.yy.base.imageloader.d.b(), false);
            if (r4 != null) goto L7;
            return;
        L7:
            CoinsNewGuideView.X(this.a).setImageBitmap(r4);
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r1) {
        }
    }

    class e implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ CoinsNewGuideView a;

        e(CoinsNewGuideView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            if (r.e(r3) == true) goto L9;
            Bitmap r4 = o.c(r3, com.yy.base.imageloader.d.b(), false);
            if (r4 != null) goto L7;
            return;
        L7:
            CoinsNewGuideView.Y(this.a).setImageBitmap(r4);
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r1) {
        }
    }

    class f implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ CoinsNewGuideView a;

        f(CoinsNewGuideView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            if (r.e(r3) == true) goto L9;
            Bitmap r4 = o.c(r3, com.yy.base.imageloader.d.b(), false);
            if (r4 != null) goto L7;
            return;
        L7:
            CoinsNewGuideView.Z(this.a).setImageBitmap(r4);
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r1) {
        }
    }

    class g implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ CoinsNewGuideView a;

        g(CoinsNewGuideView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            if (r.e(r3) == true) goto L9;
            Bitmap r4 = o.c(r3, com.yy.base.imageloader.d.b(), false);
            if (r4 != null) goto L7;
            return;
        L7:
            this.a.setBackgroundToNull();
            BitmapDrawable r0 = new BitmapDrawable(r4);
            this.a.setBackgroundDrawable(r0);
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r1) {
        }
    }

    public CoinsNewGuideView(Context r2) {
        super(r2);
        this.j = 5;
        this.l = new b(this);
        this.m = new c(this);
        f0(r2);
    }

    public CoinsNewGuideView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.j = 5;
        this.l = new b(this);
        this.m = new c(this);
        f0(r1);
    }

    public CoinsNewGuideView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.j = 5;
        this.l = new b(this);
        this.m = new c(this);
        f0(r1);
    }

    static /* synthetic */ void S(CoinsNewGuideView r0) {
        r0.c0();
    }

    static /* synthetic */ void T(CoinsNewGuideView r0) {
        r0.b0();
    }

    static /* synthetic */ int U(CoinsNewGuideView r0) {
        return r0.j;
    }

    static /* synthetic */ int V(CoinsNewGuideView r2) {
        int r0 = r2.j;
        r2.j = r0 - 1;
        return r0;
    }

    static /* synthetic */ YYTextView W(CoinsNewGuideView r0) {
        return r0.b;
    }

    static /* synthetic */ YYImageView X(CoinsNewGuideView r0) {
        return r0.g;
    }

    static /* synthetic */ YYImageView Y(CoinsNewGuideView r0) {
        return r0.h;
    }

    static /* synthetic */ YYImageView Z(CoinsNewGuideView r0) {
        return r0.i;
    }

    private void b0() {
        int r0 = w0.g(getContext());
        if (r0 > 0) goto L5;
        return;
    L5:
        int r1 = w0.k(r0);
        int r2 = ((w0.k(this.c.getHeight()) + w0.k(this.d.getHeight())) + 64) + 55;
        if (r1 > r2) goto L8;
        return;
    L8:
        int r3 = r1 - r2;
        if (r3 >= 436) goto L11;
        float r4 = w0.d(r3);
        int r5 = (int) (0.26605505f * r4);
        int r6 = (int) (r4 * 0.36697248f);
        g0(this.g, 2.586207f, r5);
        g0(this.h, 1.96875f, r6);
        g0(this.i, 1.96875f, r6);
    L11:
        int r7 = this.f.getHeight();
        int r8 = w0.d(64.0f);
        this.a.getLayoutParams().height = r8;
        int r9 = ((int) (r8 * 0.5625f)) - (r7 / 2);
        if (r9 <= 0) goto L14;
        ((RelativeLayout.LayoutParams) this.f.getLayoutParams()).bottomMargin = r9;
    L14:
        requestLayout();
    }

    private void c0() {
        u.Y(this.m);
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.coins.base.e.b;
        v.r().v(r0);
    }

    private void d0() {
        DyResLoader r0 = DyResLoader.a;
        r0.c(h.c, new d(this));
        r0.c(h.a, new e(this));
        r0.c(h.b, new f(this));
        r0.c(h.d, new g(this));
    }

    private void f0(Context r2) {
        LayoutInflater.from(r2).inflate(R.layout.layout_coins_new_guide, this);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.a = findViewById(R.id.rl_btn);
        this.b = (YYTextView) findViewById(R.id.tv_time);
        this.c = (YYTextView) findViewById(R.id.tv_title1);
        this.d = (YYTextView) findViewById(R.id.tv_title2);
        this.g = (YYImageView) findViewById(R.id.iv_title);
        this.h = (YYImageView) findViewById(R.id.iv_title_icon_1);
        this.i = (YYImageView) findViewById(R.id.iv_title_icon_2);
        this.k = findViewById(R.id.rootView);
        this.f = findViewById(R.id.ll_title);
        setBackgroundColor(Color.parseColor("#FFB001"));
        d0();
        this.a.setOnClickListener(new a(this));
        this.j = 5;
        u.W(this.m);
    }

    private void g0(View r1, float r2, int r3) {
        RelativeLayout.LayoutParams r4 = (RelativeLayout.LayoutParams) r1.getLayoutParams();
        r4.height = r3;
        r4.width = (int) (r3 * r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalLayoutListener(this.l);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u.Y(this.m);
    }
}
