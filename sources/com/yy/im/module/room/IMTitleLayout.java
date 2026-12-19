package com.yy.im.module.room;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p0;
import com.yy.base.utils.x0;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.WaveView;

/* JADX INFO: loaded from: classes9.dex */
public class IMTitleLayout extends YYConstraintLayout {
    private HeadFrameImageView d;
    private YYTextView f;
    private HeadFrameImageView g;
    private YYTextView h;
    private YYTextView i;
    private YYTextView j;
    private YYTextView k;
    private YYImageView l;
    private YYImageView m;
    private YYImageView n;
    private YYImageView o;
    private WaveView p;
    private WaveView q;
    private com.yy.weight.bubble.g r;
    private FollowView s;
    private boolean t;
    private long u;
    private b v;

    class a implements View.OnClickListener {
        final /* synthetic */ IMTitleLayout a;

        a(IMTitleLayout r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            if (p0.a() == false) goto L5;
            return;
        L5:
            this.a.w3();
            if (IMTitleLayout.r3(this.a) == false) goto L8;
            IMTitleLayout r0 = this.a;
            boolean r1 = false;
        L9:
            IMTitleLayout.s3(r0, r1);
            if (IMTitleLayout.u3(this.a) == null) goto L13;
            IMTitleLayout.u3(this.a).a(r4, IMTitleLayout.r3(this.a));
            return;
        L13:
            return;
        L8:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "open_voice").p("act_uid", String.valueOf(IMTitleLayout.t3(this.a))));
            r0 = this.a;
            r1 = true;
            goto L9
        }
    }

    public interface b {
        void a(View r1, boolean r2);
    }

    public IMTitleLayout(Context r1, AttributeSet r2) {
        super(r1, r2);
        y3(r1, r2);
    }

    public IMTitleLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        y3(r1, r2);
    }

    static /* synthetic */ boolean r3(IMTitleLayout r0) {
        return r0.t;
    }

    static /* synthetic */ boolean s3(IMTitleLayout r0, boolean r1) {
        r0.t = r1;
        return r1;
    }

    static /* synthetic */ long t3(IMTitleLayout r2) {
        return r2.u;
    }

    static /* synthetic */ b u3(IMTitleLayout r0) {
        return r0.v;
    }

    @NonNull
    private Point v3(HeadFrameImageView r6) {
        int[] r1 = new int[2];
        r6.getLocationInWindow(r1);
        int r2 = r6.getWidth();
        int r7 = r6.getHeight();
        com.yy.weight.f.a.b(r1);
        r1[0] = r1[0] + (r2 / 2);
        r1[1] = r1[1] + (r7 / 2);
        return new Point(r1[0], r1[1]);
    }

    private void y3(Context r6, AttributeSet r7) {
        View.inflate(r6, R.layout.layout_a_im_title, this);
        setClipChildren(false);
        setPadding(0, 0, 0, 0);
        this.d = (HeadFrameImageView) findViewById(R.id.iv_left_header);
        YYTextView r8 = (YYTextView) findViewById(R.id.tv_left_name);
        this.f = r8;
        r8.setSingleLine();
        this.g = (HeadFrameImageView) findViewById(R.id.iv_right_header);
        YYTextView r9 = (YYTextView) findViewById(R.id.tv_right_name);
        this.h = r9;
        r9.setSingleLine();
        this.l = (YYImageView) findViewById(R.id.iv_back);
        this.m = (YYImageView) findViewById(R.id.iv_voice);
        this.n = (YYImageView) findViewById(R.id.iv_left_voice);
        this.o = (YYImageView) findViewById(R.id.iv_right_voice);
        this.p = (WaveView) findViewById(R.id.wv_left_header);
        this.q = (WaveView) findViewById(R.id.wv_right_header);
        this.s = (FollowView) findViewById(R.id.follow_view);
        this.i = (YYTextView) findViewById(R.id.tv_score_bg);
        this.j = (YYTextView) findViewById(R.id.tv_score_left);
        this.k = (YYTextView) findViewById(R.id.tv_score_right);
        YYTextView r10 = this.j;
        FontUtils.FontType r0 = FontUtils.FontType.CaptainAmerica;
        FontUtils.d(r10, FontUtils.b(r0));
        FontUtils.d(this.k, FontUtils.b(r0));
        this.s.Cc();
        this.m.setOnClickListener(new a(this));
        int r11 = x0.d(R.dimen.im_root_avatar_size) / 2;
        this.p.setDuration(5000);
        this.p.setStyle(Paint.Style.FILL);
        this.p.setColor(x0.b(R.color.wave_color));
        this.p.setInterpolator(new androidx.interpolator.view.animation.c());
        float r12 = r11;
        this.p.setInitialRadius(r12);
        this.q.setDuration(5000);
        this.q.setStyle(Paint.Style.FILL);
        this.q.setColor(x0.b(R.color.wave_color));
        this.q.setInterpolator(new androidx.interpolator.view.animation.c());
        this.q.setInitialRadius(r12);
        e1(0, 0);
    }

    public void e1(int r5, int r6) {
        if (r5 > 0) goto L6;
        if (r6 > 0) goto L6;
        this.i.setBackgroundResource(R.drawable.bg_im_score_draw);
        this.j.setText("0");
        this.k.setText("0");
        return;
    L6:
        this.j.setText(r5 + "");
        this.k.setText(r6 + "");
        if (r5 != r6) goto L9;
        this.i.setBackgroundResource(R.drawable.bg_im_score_draw);
        return;
    L9:
        if (r5 <= r6) goto L12;
        YYTextView r7 = this.i;
        int r8 = R.drawable.bg_im_score_win;
    L11:
        r7.setBackgroundResource(r8);
        return;
    L12:
        if (r5 >= r6) goto L17;
        r7 = this.i;
        r8 = R.drawable.bg_im_score_lose;
        goto L11
    }

    public Point getMyHeadFrameLocation() {
        return v3(this.d);
    }

    public Point getOtherHeadFrameLocation() {
        return v3(this.g);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.s.uc();
        super.onDetachedFromWindow();
    }

    public void setClickInterceptor(com.yy.hiyo.relation.base.follow.view.a r2) {
        this.s.setClickInterceptor(r2);
    }

    public void setMicButtonClickListener(b r1) {
        this.v = r1;
    }

    public void setOnBackButtonClickListener(View.OnClickListener r2) {
        this.l.setOnClickListener(r2);
    }

    public void setOnMyAvatarClickListener(View.OnClickListener r2) {
        this.d.setOnClickListener(r2);
    }

    public void setOnTargetUserAvatarClickListener(View.OnClickListener r2) {
        this.g.setOnClickListener(r2);
    }

    public void w3() {
        com.yy.weight.bubble.g r0 = this.r;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }
}
