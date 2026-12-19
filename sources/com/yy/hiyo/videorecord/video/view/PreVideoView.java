package com.yy.hiyo.videorecord.video.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;

/* JADX INFO: loaded from: classes9.dex */
public class PreVideoView extends CustomVideoView implements View.OnClickListener, SeekBar.OnSeekBarChangeListener, View.OnTouchListener {
    private boolean A;
    private boolean B;
    private c C;
    private float D;
    private float E;
    private YYFrameLayout l;
    private YYTextView m;
    private YYTextView n;
    private SeekBar o;
    private YYImageView p;
    private RecycleImageView q;
    private LoadingStatusLayout r;
    private b s;
    private View t;
    private YYTextView u;
    private YYTextView v;
    private YYImageView w;
    private YYLinearLayout x;
    private int y;
    private int z;

    static /* synthetic */ class a {
    }

    private class b implements Runnable {
        final /* synthetic */ PreVideoView a;

        private b(PreVideoView r1) {
            this.a = r1;
        }

        /* synthetic */ b(PreVideoView r1, a r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            PreVideoView.Ic(this.a).setVisibility(8);
            PreVideoView.Jc(this.a).setVisibility(8);
        }
    }

    public interface c {
        void exit();
    }

    public PreVideoView(Context r1, AttributeSet r2) {
        super(r1, r2);
        initView();
    }

    static /* synthetic */ YYLinearLayout Ic(PreVideoView r0) {
        return r0.x;
    }

    static /* synthetic */ YYImageView Jc(PreVideoView r0) {
        return r0.p;
    }

    private void Kc(float r5) {
        this.p.getHandler().removeCallbacks(this.s);
        if (r5 >= 0.0f) goto L5;
        return;
    L5:
        if (r5 > this.z) goto L10;
        this.A = true;
        setSeek(true);
        this.v.setText(a1.w((long) ((this.o.getProgress() / 100.0f) * getVideoLength())));
        this.v.setVisibility(0);
        ((FrameLayout.LayoutParams) this.v.getLayoutParams()).leftMargin = (int) ((this.o.getLeft() + r5) - (this.y / 2.0f));
        return;
    }

    private void Mc() {
        this.v.setVisibility(8);
        this.D = 0.0f;
        if (this.A == true) goto L5;
    L7:
        this.A = false;
        return;
    L5:
        if (mc().booleanValue() == false) goto L7;
        this.p.postDelayed(this.s, 3000);
        goto L7
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_video_view, this, true);
        this.l = (YYFrameLayout) findViewById(R.id.container);
        this.m = (YYTextView) findViewById(R.id.tvVideoStart);
        this.n = (YYTextView) findViewById(R.id.tvVideoEnd);
        this.o = (SeekBar) findViewById(R.id.videoProgress);
        this.p = (YYImageView) findViewById(R.id.imPause);
        this.r = (LoadingStatusLayout) findViewById(R.id.llLoading);
        this.q = (RecycleImageView) findViewById(R.id.imCover);
        this.t = findViewById(R.id.video_error);
        this.u = (YYTextView) findViewById(R.id.tvReload);
        this.v = (YYTextView) findViewById(R.id.tvProgress);
        this.w = (YYImageView) findViewById(R.id.imageBack);
        this.x = (YYLinearLayout) findViewById(R.id.llProgress);
        this.l.setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.o.setOnSeekBarChangeListener(this);
        this.o.setOnTouchListener(this);
        this.s = new b(this, null);
        this.u.setOnClickListener(this);
        this.w.setOnClickListener(this);
        this.E = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // com.yy.hiyo.videorecord.video.view.CustomVideoView
    protected void Bc() {
        this.t.setVisibility(8);
        this.r.setVisibility(0);
        this.t.setVisibility(8);
        if (getPlayState() != 0) goto L6;
        this.m.setText("00:00");
        this.n.setText("00:00");
        this.o.setEnabled(false);
        return;
    }

    @Override // com.yy.hiyo.videorecord.video.view.CustomVideoView
    protected void Cc() {
        this.t.setVisibility(8);
        this.p.setImageResource(R.drawable.video_pause);
        this.p.setVisibility(0);
        this.x.setVisibility(0);
        this.o.setEnabled(true);
        if (getIsRealPause().booleanValue() == false) goto L5;
        return;
    L5:
        if (this.p.getVisibility() == 0) goto L7;
        return;
    L7:
        if (this.p.getHandler() == null) goto L12;
        this.p.getHandler().removeCallbacks(this.s);
        return;
    }

    @Override // com.yy.hiyo.videorecord.video.view.CustomVideoView
    protected void Ec() {
        super.Ec();
        if (mc().booleanValue() == false) goto L6;
        this.p.setImageResource(R.drawable.video_play);
        this.p.getHandler().postDelayed(this.s, 3000);
        return;
    }

    @Override // com.yy.hiyo.videorecord.video.view.CustomVideoView
    protected ViewGroup getTextureContainer() {
        return this.l;
    }

    @Override // com.yy.hiyo.videorecord.video.view.CustomVideoView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r6) {
        if (r6.getId() != R.id.container) goto L17;
        if (getPlayState() != 0) goto L7;
        return;
    L7:
        if (getPlayState() != (-1)) goto L10;
        return;
    L10:
        if (mc().booleanValue() == true) goto L12;
        return;
    L12:
        if (this.p.isShown() == true) goto L14;
        this.x.setVisibility(0);
        this.p.setVisibility(0);
    L22:
        this.p.setImageResource(R.drawable.video_play);
        this.p.postDelayed(this.s, 3000);
        return;
    L14:
        this.p.getHandler().removeCallbacks(this.s);
        this.p.setVisibility(8);
        this.x.setVisibility(8);
        return;
    L17:
        if (r6.getId() != R.id.imPause) goto L24;
        if (mc().booleanValue() == false) goto L21;
        pc(true);
        this.p.setImageResource(R.drawable.video_pause);
        this.p.getHandler().removeCallbacks(this.s);
        return;
    L21:
        setSeek(true);
        resume();
        goto L22
    L24:
        if (r6.getId() != R.id.tvReload) goto L27;
        uc();
        return;
    L27:
        if (r6.getId() != R.id.imageBack) goto L38;
        c r7 = this.C;
        if (r7 == null) goto L39;
        r7.exit();
        destroy();
        return;
    L39:
        return;
    }

    @Override // com.yy.hiyo.videorecord.video.view.CustomVideoView, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.p.getHandler() == null) goto L6;
        this.p.getHandler().removeCallbacks(this.s);
        return;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        this.y = this.v.getWidth();
        this.z = this.o.getWidth();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar r1, int r2, boolean r3) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar r1) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar r5) {
        setSeek(true);
        this.m.setText(a1.w((long) ((this.o.getProgress() / 100.0f) * getVideoLength())));
        xc(r5.getProgress());
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r3, MotionEvent r4) {
        int r5 = r4.getAction();
        if (r5 != 0) goto L5;
        float r6 = r4.getX();
    L14:
        this.D = r6;
        return false;
    L5:
        if (r5 != 1) goto L7;
        Mc();
        return false;
    L7:
        if (r5 != 2) goto L19;
        r6 = r4.getX();
        if (Math.abs(r4.getX() - this.D) <= this.E) goto L17;
        Kc(r4.getX());
        goto L14
    L17:
        return false;
    L19:
        return false;
    }

    @Override // com.yy.hiyo.videorecord.video.view.CustomVideoView
    public void setProgress(long r5) {
        super.setProgress(r5);
        if (this.A == true) goto L5;
        this.o.setProgress((int) (((r5 * 1.0f) / getVideoLength()) * 100.0f));
    L5:
        this.m.setText(a1.w(r5));
    }

    public void setSeek(boolean r1) {
        this.B = r1;
    }

    @Override // com.yy.hiyo.videorecord.video.view.CustomVideoView
    public void setVideoLength(long r2) {
        super.setVideoLength(r2);
        this.n.setText(a1.w(r2));
    }
}
