package com.yy.hiyo.channel.plugins.micup.panel;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.featurelog.d;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.i;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.micup.interfaces.f;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.wallet.base.giftbox.GiftSweepImageView;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public abstract class BaseMicUpAnimView extends YYFrameLayout implements View.OnClickListener, f {
    private static final int COLOR_BLUE = 0;
    private static final int COLOR_WHITE = 0;
    private static final int COLOR_YELLOW = 0;
    private YYLinearLayout mBottomContainerView;
    protected View mGiftContainerView;
    private SVGAImageView mSVGAImageView;
    protected long mSingerUid;
    private GiftSweepImageView mSweepImageView;
    private YYTextView mTitleView;
    private YYFrameLayout mTopContainerView;
    protected c mUICallback;

    class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;
        final /* synthetic */ BaseMicUpAnimView c;

        a(BaseMicUpAnimView r1, boolean r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r3) {
            d.a("FTMicUpPanel", "determine play svga failed: %s", new Object[]{r3});
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r4) {
            if (BaseMicUpAnimView.access$000(this.c) != null) goto L5;
            d.a("FTMicUpPanel", "determine panel play svga mSVGAImageView == null.", new Object[0]);
            return;
        L5:
            if (this.a == false) goto L7;
            SVGAImageView r0 = BaseMicUpAnimView.access$000(this.c);
            int r1 = -1;
        L8:
            r0.setLoops(r1);
            BaseMicUpAnimView r2 = this.c;
            BaseMicUpAnimView.access$100(r2, this.b, BaseMicUpAnimView.access$000(r2), r4);
            return;
        L7:
            r0 = BaseMicUpAnimView.access$000(this.c);
            r1 = 1;
            goto L8
        }
    }

    class b implements g.d {
        final /* synthetic */ SVGAImageView a;
        final /* synthetic */ z b;
        final /* synthetic */ BaseMicUpAnimView c;

        b(BaseMicUpAnimView r1, SVGAImageView r2, z r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r3) {
            d.a("FTMicUpPanel", "load avatar failed: %s", new Object[]{r3});
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r4) {
            d.b("FTMicUpPanel", "load avatar success.", new Object[0]);
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            r0.n(r4, "toux00");
            this.a.x(this.b, r0);
            this.a.A();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    static {
        COLOR_WHITE = i.e("#FFFFFFFF");
        COLOR_YELLOW = i.e("#FFFFBE03");
        COLOR_BLUE = i.e("#FF25D572");
    }

    public BaseMicUpAnimView(Context r2) {
        this(r2, null);
    }

    public BaseMicUpAnimView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public BaseMicUpAnimView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.mSingerUid = -1;
        initView(r1);
        createView(r1);
        addBottomView(r1);
    }

    static /* synthetic */ SVGAImageView access$000(BaseMicUpAnimView r0) {
        return r0.mSVGAImageView;
    }

    static /* synthetic */ void access$100(BaseMicUpAnimView r0, String r1, SVGAImageView r2, z r3) {
        r0.loadAvatar(r1, r2, r3);
    }

    private void addBottomView(Context r6) {
        View r0 = createBottomView();
        if (r0 == null) goto L5;
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-2, -1);
        r3.rightMargin = w0.d(10.0f);
        r3.gravity = 17;
        this.mBottomContainerView.addView(r0, r3);
    L5:
        View r7 = View.inflate(r6, R.layout.view_mic_up_bottom_send_gift_channel, null);
        this.mGiftContainerView = r7;
        this.mSweepImageView = (GiftSweepImageView) r7.findViewById(R.id.view_sweep);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(-2, -2);
        r8.gravity = 17;
        this.mBottomContainerView.addView(this.mGiftContainerView, r8);
        this.mGiftContainerView.setOnClickListener(this);
    }

    private void initView(Context r2) {
        LayoutInflater.from(r2).inflate(R.layout.view_mic_up_anim_layout_channel, this);
        this.mSVGAImageView = (SVGAImageView) findViewById(R.id.view_svga);
        this.mTitleView = (YYTextView) findViewById(R.id.tv_tip);
        this.mTopContainerView = (YYFrameLayout) findViewById(R.id.fl_top_container);
        this.mBottomContainerView = (YYLinearLayout) findViewById(R.id.ll_bottom_container);
        ((RecycleImageView) findViewById(R.id.iv_rules)).setOnClickListener(this);
    }

    private void loadAvatar(@NonNull String r3, @NonNull SVGAImageView r4, @NonNull z r5) {
        g.H(getContext(), r3, new b(this, r4, r5));
    }

    private void playSvga(@NonNull String r4, com.yy.hiyo.dyres.inner.d r5, boolean r6) {
        DyResLoader.a.k(this.mSVGAImageView, r5, new a(this, r6, r4));
    }

    protected void addTopView(@Nullable View r4) {
        if (this.mTopContainerView != null) goto L5;
        return;
    L5:
        if (r4 == null) goto L8;
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, -2, 8388613);
        r0.rightMargin = w0.d(45.0f);
        this.mTopContainerView.addView(r4, r0);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    protected View createBottomView() {
        return null;
    }

    protected abstract void createView(Context r1);

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        e.c(this);
    }

    public void onClick(View r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        int r4 = r3.getId();
        if (r4 != R.id.iv_rules) goto L10;
        c r5 = this.mUICallback;
        if (r5 == null) goto L15;
        r5.g();
        return;
    L15:
        return;
    L10:
        if (r4 != R.id.fl_gift) goto L17;
        c r6 = this.mUICallback;
        if (r6 == null) goto L18;
        r6.i(this.mSingerUid);
        return;
    L18:
        return;
    }

    public void onDestroy() {
        GiftSweepImageView r0 = this.mSweepImageView;
        if (r0 == null) goto L5;
        r0.j();
    L5:
        SVGAImageView r1 = this.mSVGAImageView;
        if (r1 == null) goto L9;
        r1.J(true);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    public void setUICallback(c r1) {
        this.mUICallback = r1;
    }

    protected void setUid(long r1) {
        this.mSingerUid = r1;
    }

    protected void startPlaySvga(int r7, String r8) {
        d.b("FTMicUpPanel", "updateAudienceSingPanel sing status: %s,mOriginSinger avatar: %s", new Object[]{Integer.valueOf(r7), r8});
        if (p1.E(r8) == false) goto L5;
        r8 = "";
    L5:
        this.mTitleView.setText("");
        if (r7 != 0) goto L9;
        com.yy.hiyo.dyres.inner.d r9 = com.yy.hiyo.channel.plugins.micup.a.b;
    L8:
        playSvga(r8, r9, true);
    L20:
        GiftSweepImageView r10 = this.mSweepImageView;
        if (r10 == null) goto L24;
        r10.m(-1, w0.d(76.0f));
        return;
    L24:
        return;
    L9:
        if (r7 != 1) goto L11;
        this.mTitleView.setTextColor(COLOR_YELLOW);
        this.mTitleView.setText(x0.k(R.string.short_tips_mic_up_recognize));
        r9 = com.yy.hiyo.channel.plugins.micup.a.a;
        goto L8
    L11:
        if (r7 != 2) goto L15;
        this.mTitleView.setTextColor(COLOR_BLUE);
        this.mTitleView.setText(x0.k(R.string.short_tips_mic_up_sing_success));
        com.yy.hiyo.dyres.inner.d r11 = com.yy.hiyo.channel.plugins.micup.a.i;
    L13:
        playSvga(r8, r11, false);
        goto L20
    L15:
        if (r7 != 3) goto L18;
        this.mTitleView.setTextColor(COLOR_WHITE);
        this.mTitleView.setText(x0.k(R.string.short_tips_mic_up_sing_fail));
        r11 = com.yy.hiyo.channel.plugins.micup.a.h;
        goto L13
    L18:
        if (r7 != 4) goto L20;
        this.mTitleView.setTextColor(COLOR_WHITE);
        this.mTitleView.setText(x0.k(R.string.short_tips_mic_up_out));
        r11 = com.yy.hiyo.channel.plugins.micup.a.f;
        goto L13
    }
}
