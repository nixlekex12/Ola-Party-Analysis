package com.yy.hiyo.game.base.widget;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.ani.g;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.b;
import com.yy.base.event.kvo.helper.a;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;
import com.yy.hiyo.game.base.DR;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class GameDownloadingView extends YYFrameLayout {
    private d bubbleSvga;
    private int downloadViewType;
    private boolean hadDetached;
    private TimeInterpolator interpolator;
    private boolean isFinishAnimation;
    private boolean isProgressShow;
    private final a mBinder;
    private float mCurDownloadProgress;
    int mCurMarkColor;
    private int mDefaultLightWidth;
    private int mDefaultProgressBarWidth;
    private RelativeLayout mDownloadAnimationLay;
    private ImageView mDownloadFinishLight;
    private RoundImageView mDownloadMark;
    private GameInfo mGameInfo;
    private ObjectAnimator mLightAnim;
    private Interpolator mLightInterpolator;
    private int mLightWidth;
    private List<ObjectAnimator> mObjectAnimatorCache;
    private LinearLayout mPauseContainer;
    private YYImageView mPauseImg;
    private YYTextView mPauseText;
    private Runnable mPauseTimer;
    private ProgressBar mProgressBar;
    private int mProgressBarWidth;
    private SVGAImageView mProgressBubble;
    private LinearLayout mProgressContainer;
    private boolean mProgressOnly;
    private TextView mProgressSize;
    private TextView mProgressText;
    private LinearLayout mProgressTextContainer;
    private RelativeLayout mScaleContainer;
    private boolean mSimpleProgressSize;
    private IDownloadStateListener mStateListener;
    private IDownloadViewListener mVisibilityListener;
    private boolean needLight;
    private boolean needStrongLight;
    private String progressTips;
    private int type;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.widget.GameDownloadingView$9, reason: invalid class name */
    static /* synthetic */ class AnonymousClass9 {
        static final /* synthetic */ int[] $SwitchMap$com$yy$hiyo$game$base$bean$GameDownloadInfo$DownloadState = null;

        static {
            int[] r0 = new int[GameDownloadInfo.DownloadState.values().length];
            $SwitchMap$com$yy$hiyo$game$base$bean$GameDownloadInfo$DownloadState = r0;
            r0[GameDownloadInfo.DownloadState.download_start.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$yy$hiyo$game$base$bean$GameDownloadInfo$DownloadState[GameDownloadInfo.DownloadState.download_wait.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$com$yy$hiyo$game$base$bean$GameDownloadInfo$DownloadState[GameDownloadInfo.DownloadState.download_pause.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$com$yy$hiyo$game$base$bean$GameDownloadInfo$DownloadState[GameDownloadInfo.DownloadState.downloading.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public interface IDownloadStateListener {
        void onStateChange(GameDownloadInfo.DownloadState r1);
    }

    public interface IDownloadViewListener {
        void onVisibilityleChange(boolean r1);
    }

    public GameDownloadingView(Context r2) {
        super(r2);
        this.mCurDownloadProgress = 10.0f;
        this.type = 2;
        this.downloadViewType = 1;
        this.isProgressShow = true;
        this.needLight = true;
        this.bubbleSvga = DR.download_bubble;
        this.progressTips = "";
        this.mPauseTimer = new AnonymousClass1(this);
        this.mBinder = new a(this);
        createView(r2);
    }

    public GameDownloadingView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.mCurDownloadProgress = 10.0f;
        this.type = 2;
        this.downloadViewType = 1;
        this.isProgressShow = true;
        this.needLight = true;
        this.bubbleSvga = DR.download_bubble;
        this.progressTips = "";
        this.mPauseTimer = new AnonymousClass1(this);
        this.mBinder = new a(this);
        createView(r1);
    }

    public GameDownloadingView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.mCurDownloadProgress = 10.0f;
        this.type = 2;
        this.downloadViewType = 1;
        this.isProgressShow = true;
        this.needLight = true;
        this.bubbleSvga = DR.download_bubble;
        this.progressTips = "";
        this.mPauseTimer = new AnonymousClass1(this);
        this.mBinder = new a(this);
        createView(r1);
    }

    static /* synthetic */ LinearLayout access$000(GameDownloadingView r0) {
        return r0.mPauseContainer;
    }

    static /* synthetic */ RoundImageView access$100(GameDownloadingView r0) {
        return r0.mDownloadMark;
    }

    static /* synthetic */ GameInfo access$200(GameDownloadingView r0) {
        return r0.mGameInfo;
    }

    static /* synthetic */ int access$302(GameDownloadingView r0, int r1) {
        r0.mProgressBarWidth = r1;
        return r1;
    }

    static /* synthetic */ ProgressBar access$400(GameDownloadingView r0) {
        return r0.mProgressBar;
    }

    static /* synthetic */ SVGAImageView access$500(GameDownloadingView r0) {
        return r0.mProgressBubble;
    }

    static /* synthetic */ boolean access$602(GameDownloadingView r0, boolean r1) {
        r0.isFinishAnimation = r1;
        return r1;
    }

    static /* synthetic */ void access$700(GameDownloadingView r0, long r1, int r3, Animator.AnimatorListener r4) {
        r0.lightAnimation(r1, r3, r4);
    }

    static /* synthetic */ ImageView access$800(GameDownloadingView r0) {
        return r0.mDownloadFinishLight;
    }

    private void beginDownload() {
        if (this.mDownloadAnimationLay.getVisibility() != 0) goto L6;
        return;
    L6:
        if (this.mObjectAnimatorCache != null) goto L8;
        this.mObjectAnimatorCache = new ArrayList(8);
    L8:
        this.mDownloadAnimationLay.setVisibility(0);
        IDownloadViewListener r0 = this.mVisibilityListener;
        if (r0 == null) goto L11;
        r0.onVisibilityleChange(true);
    L11:
        this.mDownloadMark.setVisibility(0);
        if (this.mProgressBarWidth > 0) goto L14;
        this.mProgressBar.post(new AnonymousClass2(this));
    L14:
        DyResLoader.a.k(this.mProgressBubble, this.bubbleSvga, new AnonymousClass3(this));
        ObjectAnimator r1 = g.b(this.mDownloadAnimationLay, "alpha", new float[]{0.0f, 1.0f});
        r1.setDuration(120);
        r1.setInterpolator(getInterpolator());
        r1.start();
        this.mObjectAnimatorCache.add(r1);
        ObjectAnimator r2 = g.b(this.mDownloadMark, "alpha", new float[]{0.0f, 0.9f});
        r2.setDuration(120);
        r2.setInterpolator(getInterpolator());
        r2.start();
        this.mObjectAnimatorCache.add(r2);
        RelativeLayout r3 = this.mScaleContainer;
        if (r3 == null) goto L18;
        ObjectAnimator r4 = g.b(r3, "scaleX", new float[]{1.0f, 0.9f});
        ObjectAnimator r5 = g.b(this.mScaleContainer, "scaleY", new float[]{1.0f, 0.9f});
        r4.setInterpolator(this.interpolator);
        r5.setInterpolator(this.interpolator);
        r4.setDuration(250);
        r5.setDuration(250);
        r4.start();
        r5.start();
        this.mObjectAnimatorCache.add(r4);
        this.mObjectAnimatorCache.add(r5);
        return;
    }

    private void checkDownloadViewType(GameDownloadInfo.DownloadState r7) {
        if (this.downloadViewType != 2) goto L20;
        LinearLayout r0 = this.mProgressTextContainer;
        int r1 = r7.getValue();
        GameDownloadInfo.DownloadState r2 = GameDownloadInfo.DownloadState.download_wait;
        if (r1 != r2.getValue()) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        ProgressBar r4 = this.mProgressBar;
        if (r7.getValue() == r2.getValue()) goto L11;
        int r5 = 0;
    L12:
        r4.setVisibility(r5);
        if (r7.getValue() != r2.getValue()) goto L15;
    L18:
        this.mProgressBubble.setVisibility(8);
        return;
    L15:
        if (r7.getValue() == GameDownloadInfo.DownloadState.download_pause.getValue()) goto L18;
        this.mProgressBubble.setVisibility(0);
        return;
    L11:
        r5 = 8;
        goto L12
    L7:
        r3 = 8;
        goto L8
    }

    private void checkGameInfo(GameDownloadInfo r3) {
        GameInfo r0 = this.mGameInfo;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r3 == r0.downloadInfo) goto L9;
        this.mBinder.b("GameDownloadInfo");
        this.mBinder.e("GameDownloadInfo", this.mGameInfo.downloadInfo);
        return;
    }

    private void checkStrongLight() {
        if (this.hadDetached == true) goto L5;
        return;
    L5:
        if (this.needStrongLight == false) goto L16;
        GameInfo r0 = this.mGameInfo;
        if (r0 != null) goto L9;
        return;
    L9:
        if (this.mDownloadFinishLight != null) goto L12;
        return;
    L12:
        if (((Boolean) r0.downloadInfo.getExt("needSplashLight", Boolean.FALSE)).booleanValue() == false) goto L18;
        this.mDownloadFinishLight.setTranslationX(0.0f);
        this.mDownloadFinishLight.setVisibility(0);
        this.mDownloadFinishLight.post(new AnonymousClass7(this));
        return;
    L18:
        return;
    }

    private void createView(Context r3) {
        X2CUtils.mergeInflate(r3, R.layout.layout_game_downloading, this);
        this.mDownloadMark = (RoundImageView) findViewById(R.id.download_mark);
        this.mDownloadAnimationLay = (RelativeLayout) findViewById(R.id.download_animation);
        this.mProgressBar = (ProgressBar) findViewById(R.id.download_progress_bar);
        this.mProgressText = (TextView) findViewById(R.id.progress_text);
        this.mProgressBubble = (SVGAImageView) findViewById(R.id.progress_bubble);
        this.mDownloadFinishLight = (ImageView) findViewById(R.id.download_finish_light);
        this.mProgressContainer = (LinearLayout) findViewById(R.id.progress_container);
        this.mPauseContainer = (LinearLayout) findViewById(R.id.pause_container);
        this.mProgressTextContainer = (LinearLayout) findViewById(R.id.progress_text_container);
        this.mProgressSize = (TextView) findViewById(R.id.progress_size_text);
        this.mPauseImg = (YYImageView) findViewById(R.id.pause_icon);
        YYTextView r4 = (YYTextView) findViewById(R.id.pause_text);
        this.mPauseText = r4;
        FontUtils.FontType r0 = FontUtils.FontType.WenYueXinQingNianTi;
        r4.setTypeface(FontUtils.b(r0));
        this.mProgressText.setTypeface(FontUtils.b(r0));
        this.mProgressSize.setTypeface(FontUtils.b(r0));
        this.mDownloadMark.setBorderRadius(w0.d(3.0f));
    }

    private String gameId() {
        GameInfo r0 = this.mGameInfo;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0.getGid();
    }

    private TimeInterpolator getInterpolator() {
        if (this.interpolator != null) goto L6;
        this.interpolator = new AccelerateDecelerateInterpolator();
    L6:
        return this.interpolator;
    }

    private void handleState(GameDownloadInfo r7) {
        if (isSilentDownload(this.mGameInfo.downloadInfo) == false) goto L5;
        updateProgress(10.0f, 0, 0.0f);
        return;
    L5:
        int r0 = AnonymousClass9.$SwitchMap$com$yy$hiyo$game$base$bean$GameDownloadInfo$DownloadState[r7.getState().ordinal()];
        if (r0 != 1) goto L8;
        u.Z(this.mPauseTimer);
        if (r7.getProgress() > 0) goto L15;
        updateProgress(0.0f, 0, r7.randomInitProgress);
    L22:
        checkDownloadViewType(r7.getState());
        return;
    L15:
        updateProgress(r7);
        goto L22
    L8:
        if (r0 != 2) goto L10;
        u.Z(this.mPauseTimer);
        updateProgress(-1.0f, 0, 0.0f);
        goto L22
    L10:
        if (r0 != 3) goto L12;
        onPause();
        goto L22
    L12:
        if (r0 == 4) goto L14;
        updateProgress(10.0f, 0, 0.0f);
        goto L22
    L14:
        u.Z(this.mPauseTimer);
        goto L15
    }

    private boolean isSilentDownload(GameDownloadInfo r2) {
        GameDownloadInfo.DownloadType r3 = r2.downloadType;
        if (r3 != GameDownloadInfo.DownloadType.silent) goto L5;
    L8:
        return true;
    L5:
        if (r3 == GameDownloadInfo.DownloadType.none) goto L8;
        return false;
    }

    private void lightAnimation(long r7, int r9, Animator.AnimatorListener r10) {
        if (this.mDownloadFinishLight != null) goto L5;
        return;
    L5:
        ObjectAnimator r0 = this.mLightAnim;
        if (r0 == null) goto L8;
        r0.cancel();
    L8:
        ObjectAnimator r1 = ObjectAnimator.ofFloat(this.mDownloadFinishLight, "translationX", new float[]{0.0f, getMeasuredWidth() + (this.mLightWidth * 2)});
        this.mLightAnim = r1;
        r1.setDuration(r7);
        this.mLightAnim.setRepeatCount(r9);
        if (this.mLightInterpolator != null) goto L11;
        this.mLightInterpolator = new DecelerateInterpolator(1.5f);
    L11:
        this.mLightAnim.setInterpolator(this.mLightInterpolator);
        if (r10 == null) goto L14;
        this.mLightAnim.addListener(r10);
    L14:
        this.mLightAnim.addListener(new AnonymousClass6(this));
        this.mLightAnim.start();
    }

    private void onPause() {
        this.mProgressBubble.setVisibility(8);
        this.mProgressContainer.setVisibility(8);
        this.mPauseContainer.setVisibility(0);
        u.Z(this.mPauseTimer);
        u.X(this.mPauseTimer, 2000);
    }

    private void setLightSize() {
        int r0 = getMeasuredHeight();
        this.mLightWidth = (int) (r0 * 1.5f);
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) this.mDownloadFinishLight.getLayoutParams();
        r1.height = r0;
        int r2 = this.mLightWidth;
        r1.width = r2;
        int r3 = -(r2 + getMeasuredWidth());
        r1.leftMargin = r3;
        r1.setMarginStart(r3);
        this.mDownloadFinishLight.setLayoutParams(r1);
    }

    private void setProgressSize(float r5, long r6) {
        if (this.mProgressOnly == false) goto L6;
        this.mProgressText.setVisibility(0);
    L5:
        this.mProgressSize.setVisibility(8);
        return;
    L6:
        float r7 = r6;
        if (r7 >= 8388608.0f) goto L12;
        this.mProgressText.setVisibility(0);
        if (this.mProgressSize.getVisibility() != 8) goto L5;
        return;
    L12:
        if (this.mProgressSize.getVisibility() == 0) goto L14;
        this.mProgressSize.setVisibility(0);
    L14:
        float r8 = r7 / 1048576.0f;
        float r9 = r5 * r8;
        if (this.mSimpleProgressSize == false) goto L17;
        this.mProgressText.setVisibility(8);
        TextView r10 = this.mProgressSize;
        String r11 = p1.p("%.1fm/%.1fm", new Object[]{Float.valueOf(r9), Float.valueOf(r8)});
    L18:
        r10.setText(r11);
        return;
    L17:
        this.mProgressText.setVisibility(0);
        r10 = this.mProgressSize;
        r11 = p1.p("(%.1fm/%.1fm)", new Object[]{Float.valueOf(r9), Float.valueOf(r8)});
        goto L18
    }

    private void updateProgress(float r7, long r8, float r10) {
        m.o();
        if (r7 != 10.0f) goto L6;
        this.mCurDownloadProgress = 10.0f;
        hideDownloadLay();
        return;
    L6:
        float r1 = GameDownloadInfo.downloadInterpolation(r7);
        if (r10 > 0.0f) goto L9;
    L11:
        r10 = r1;
    L13:
        if (r10 >= 0.995f) goto L15;
        beginDownload();
    L15:
        setProgressSize(r10, r8);
        if (this.mDownloadMark.getVisibility() == 0) goto L19;
        this.mDownloadMark.setVisibility(0);
    L19:
        if (this.mPauseContainer.getVisibility() == 8) goto L22;
        this.mPauseContainer.setVisibility(8);
    L22:
        if (this.mProgressContainer.getVisibility() == 0) goto L25;
        this.mProgressContainer.setVisibility(0);
    L25:
        if (this.mProgressBubble.getVisibility() == 0) goto L27;
        this.mProgressBubble.setVisibility(0);
    L27:
        int r3 = (int) (100.0f * r10);
        this.mProgressBar.setProgress(r3);
        if (r.e(this.progressTips) == true) goto L30;
        TextView r9 = this.mProgressText;
        String r11 = this.progressTips;
    L38:
        r9.setText(r11);
        int r12 = this.mProgressBarWidth;
        if (r12 > 0) goto L41;
        r12 = this.mDefaultProgressBarWidth;
    L41:
        float r13 = r12;
        float r14 = r10 * r13;
        if (r14 >= 0.0f) goto L45;
        r14 = 1.0f;
    L45:
        if (e0.i() == false) goto L47;
        r14 = r13 - r14;
    L47:
        this.mProgressBubble.setTranslationX(r14);
        if (this.mProgressBubble.m() == true) goto L50;
        this.mProgressBubble.A();
    L50:
        this.mCurDownloadProgress = r10;
        if (r10 <= 0.995f) goto L54;
        finishDownload();
        hideDownloadLay();
        this.mCurDownloadProgress = 10.0f;
        return;
    L54:
        return;
    L30:
        if (r7 >= 0.0f) goto L34;
        r9 = this.mProgressText;
        int r15 = R.string.downloading_waiting;
    L32:
        r11 = x0.k(r15);
        goto L38
    L34:
        if (r8 <= 8388608.0f) goto L36;
        r9 = this.mProgressText;
        r15 = R.string.short_summary_downloading;
        goto L32
    L36:
        r9 = this.mProgressText;
        r11 = x0.l(R.string.downloading_progress, new Object[]{r3 + "%"});
        goto L38
    L9:
        if (r1 >= r10) goto L11;
        goto L11
    }

    private void updateProgress(GameDownloadInfo r4) {
        checkGameInfo(r4);
        updateProgress(r4.getProgress() / (r4.getTotalBytes() * 1.0f), r4.getTotalBytes(), r4.randomInitProgress);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    public void canStartAnimation() {
        if (this.mCurDownloadProgress < 1.0f) goto L5;
    L9:
        checkStrongLight();
        this.hadDetached = false;
        return;
    L5:
        if (this.mDownloadAnimationLay.getVisibility() != 0) goto L9;
        if (this.mProgressBubble.m() == true) goto L9;
        this.mProgressBubble.A();
        goto L9
    }

    public void checkStartHighLight(final int r3, final long r4) {
        ImageView r0 = this.mDownloadFinishLight;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setTranslationX(0.0f);
        this.mDownloadFinishLight.setVisibility(0);
        this.mDownloadFinishLight.post(new AnonymousClass8(this, r4, r3));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r2) {
        super.dispatchDraw(r2);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.e("GameDownloadingView", e);
    }

    public void finishDownload() {
        if (this.mDownloadAnimationLay.getVisibility() != 8) goto L5;
        return;
    L5:
        if (this.isFinishAnimation == false) goto L8;
        return;
    L8:
        if (this.mObjectAnimatorCache != null) goto L10;
        this.mObjectAnimatorCache = new ArrayList(8);
    L10:
        this.isFinishAnimation = true;
        ObjectAnimator r0 = g.b(this.mDownloadAnimationLay, "alpha", new float[]{1.0f, 0.0f});
        r0.setDuration(180);
        r0.setInterpolator(getInterpolator());
        r0.start();
        this.mObjectAnimatorCache.add(r0);
        ObjectAnimator r1 = g.b(this.mDownloadMark, "alpha", new float[]{0.9f, 0.0f});
        r1.setDuration(180);
        r1.setInterpolator(getInterpolator());
        r1.start();
        this.mObjectAnimatorCache.add(r1);
        r1.addListener(new AnonymousClass4(this));
        RelativeLayout r2 = this.mScaleContainer;
        if (r2 == null) goto L14;
        ObjectAnimator r3 = g.b(r2, "scaleX", new float[]{0.9f, 1.0f});
        ObjectAnimator r4 = g.b(this.mScaleContainer, "scaleY", new float[]{0.9f, 1.0f});
        r3.setInterpolator(this.interpolator);
        r4.setInterpolator(this.interpolator);
        r3.setDuration(180);
        r4.setDuration(180);
        r3.start();
        r4.start();
        this.mObjectAnimatorCache.add(r3);
        this.mObjectAnimatorCache.add(r4);
    L14:
        if (this.needLight == false) goto L18;
        this.mDownloadFinishLight.setTranslationX(0.0f);
        this.mDownloadFinishLight.setVisibility(0);
        this.mDownloadFinishLight.post(new AnonymousClass5(this));
        return;
    }

    public String getGid() {
        GameInfo r0 = this.mGameInfo;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0.getGid();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void hideDownloadLay() {
        if (this.mDownloadAnimationLay.getVisibility() != 8) goto L5;
        return;
    L5:
        if (this.isFinishAnimation == false) goto L8;
        return;
    L8:
        if (r.f(this.mObjectAnimatorCache) == true) goto L18;
        Iterator<ObjectAnimator> r0 = this.mObjectAnimatorCache.iterator();
    L11:
        if (r0.hasNext() == false) goto L17;
        ObjectAnimator r2 = r0.next();
        if (r2 == null) goto L11;
        if (r2.isRunning() == false) goto L11;
        r2.cancel();
        goto L11
    L17:
        this.mObjectAnimatorCache.clear();
    L18:
        this.mDownloadAnimationLay.setVisibility(8);
        IDownloadViewListener r1 = this.mVisibilityListener;
        if (r1 == null) goto L21;
        r1.onVisibilityleChange(false);
    L21:
        this.mDownloadMark.setVisibility(8);
        ViewCompat.e(this.mDownloadAnimationLay).c();
        ViewCompat.e(this.mDownloadMark).c();
        this.mProgressBubble.I();
        this.mProgressBubble.setTranslationX(0.0f);
        RelativeLayout r3 = this.mScaleContainer;
        if (r3 == null) goto L33;
        ViewCompat.e(r3).c();
        this.mScaleContainer.setScaleX(1.0f);
        this.mScaleContainer.setScaleY(1.0f);
        return;
    }

    public boolean isDownloading() {
        GameInfo r0 = this.mGameInfo;
        if (r0 != null) goto L5;
    L9:
        return false;
    L5:
        if (r0.downloadInfo.isDownloading() == false) goto L7;
    L8:
        return true;
    L7:
        if (this.mGameInfo.downloadInfo.isPause() == false) goto L9;
        goto L8
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        e.c(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        GameInfo r0 = this.mGameInfo;
        if (r0 == null) goto L6;
        this.mBinder.e("GameDownloadInfo", r0.downloadInfo);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mBinder.a();
        this.hadDetached = true;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        if (this.needLight == false) goto L6;
        setLightSize();
        return;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public void onState(b r4) {
        GameDownloadInfo r0 = (GameDownloadInfo) r4.t();
        m.o();
        IDownloadStateListener r1 = this.mStateListener;
        if (r1 == null) goto L6;
        r1.onStateChange((GameDownloadInfo.DownloadState) r4.o());
    L6:
        if (isSilentDownload(r0) == false) goto L9;
        updateProgress(10.0f, 0, 0.0f);
        return;
    L9:
        checkGameInfo(r0);
        handleState(r0);
    }

    @KvoMethodAnnotation(name = "progress", sourceClass = GameDownloadInfo.class, thread = 1)
    public void onUpdateProgress(b r3) {
        GameDownloadInfo r4 = (GameDownloadInfo) r3.t();
        m.o();
        if (r4.getState() == GameDownloadInfo.DownloadState.downloading) goto L5;
        return;
    L5:
        if (isSilentDownload(r4) == true) goto L10;
        updateProgress(r4);
        return;
    }

    public void pause() {
        GameInfo r0 = this.mGameInfo;
        if (r0 == null) goto L6;
        r0.downloadInfo.pause();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    public void setBgSrc(Drawable r2) {
        this.mDownloadMark.setImageDrawable(r2);
    }

    public void setBorderRadius(int r2) {
        this.mDownloadMark.setBorderRadius(w0.d(r2));
    }

    public void setBubbleSvga(d r1) {
        this.bubbleSvga = r1;
    }

    public void setDefaultLightWidth(int r1) {
        this.mDefaultLightWidth = r1;
    }

    public void setDefaultProgressBarWidth(int r1) {
        this.mDefaultProgressBarWidth = r1;
    }

    public void setDownloadStateListener(IDownloadStateListener r1) {
        this.mStateListener = r1;
    }

    public void setDownloadViewListener(IDownloadViewListener r1) {
        this.mVisibilityListener = r1;
    }

    public void setDownloadViewType(int r2) {
        this.downloadViewType = r2;
        if (r2 != 2) goto L6;
        LinearLayout.LayoutParams r3 = (LinearLayout.LayoutParams) this.mProgressTextContainer.getLayoutParams();
        r3.topMargin = 0;
        this.mProgressTextContainer.setLayoutParams(r3);
        return;
    }

    public void setGameInfo(GameInfo r4) {
        if (r4 == null) goto L5;
        m.o();
        GameInfo r1 = this.mGameInfo;
        if (r4 == r1) goto L12;
        if (r1 == null) goto L12;
        this.mBinder.b("GameDownloadInfo");
    L12:
        this.mGameInfo = r4;
        this.mBinder.e("GameDownloadInfo", r4.downloadInfo);
        handleState(r4.downloadInfo);
        return;
    L5:
        if (this.mGameInfo == null) goto L7;
        this.mBinder.b("GameDownloadInfo");
        return;
    L7:
        updateProgress(10.0f, 0, 0.0f);
    }

    public void setMarkBackground(int r2) {
        if (this.mCurMarkColor == r2) goto L5;
        this.mDownloadMark.setLoadingColor(r2);
    L5:
        this.mCurMarkColor = r2;
    }

    public void setNeedLight(boolean r1) {
        this.needLight = r1;
    }

    public void setNeedStrongLight(boolean r1) {
        this.needStrongLight = r1;
    }

    public void setPauseImgSize(int r3) {
        LinearLayout.LayoutParams r0 = (LinearLayout.LayoutParams) this.mPauseImg.getLayoutParams();
        if (r0.width == r3) goto L6;
        r0.width = r3;
        r0.height = r3;
        this.mPauseImg.setLayoutParams(r0);
        return;
    }

    public void setPauseTextVisibility(int r2) {
        this.mPauseText.setVisibility(r2);
    }

    public void setProgressBarDrawable(int r2) {
        this.mProgressBar.setProgressDrawable(x0.e(r2));
    }

    public void setProgressBarHeight(int r3) {
        ProgressBar r0 = this.mProgressBar;
        if (r0 == null) goto L8;
        LinearLayout.LayoutParams r1 = (LinearLayout.LayoutParams) r0.getLayoutParams();
        if (r1.height == r3) goto L9;
        r1.height = r3;
        this.mProgressBar.setLayoutParams(r1);
        return;
    L9:
        return;
    }

    public void setProgressBarLP(RelativeLayout.LayoutParams r2) {
        if (r2 == null) goto L5;
        this.mProgressContainer.setLayoutParams(r2);
        return;
    }

    public void setProgressBarWidth(int r3) {
        ProgressBar r0 = this.mProgressBar;
        if (r0 == null) goto L8;
        LinearLayout.LayoutParams r1 = (LinearLayout.LayoutParams) r0.getLayoutParams();
        if (r1.width == r3) goto L9;
        r1.width = r3;
        this.mProgressBar.setLayoutParams(r1);
        return;
    L9:
        return;
    }

    public void setProgressOnly(boolean r1) {
        this.mProgressOnly = r1;
    }

    public void setProgressShow(boolean r2) {
        this.isProgressShow = r2;
        if (r2 == false) goto L5;
        LinearLayout r3 = this.mProgressTextContainer;
        int r0 = 0;
    L6:
        r3.setVisibility(r0);
        return;
    L5:
        r3 = this.mProgressTextContainer;
        r0 = 8;
        goto L6
    }

    public void setProgressSizeTextSize(float r3) {
        TextView r0 = this.mProgressSize;
        if (r0 == null) goto L6;
        r0.setTextSize(2, r3);
        return;
    }

    public void setProgressTextContainerMarginTop(int r2) {
        LinearLayout.LayoutParams r0 = (LinearLayout.LayoutParams) this.mProgressTextContainer.getLayoutParams();
        r0.topMargin = r2;
        this.mProgressTextContainer.setLayoutParams(r0);
    }

    public void setProgressTextSize(float r3) {
        TextView r0 = this.mProgressText;
        if (r0 == null) goto L6;
        r0.setTextSize(2, r3);
        return;
    }

    public void setProgressTips(String r2) {
        this.progressTips = r2;
        this.mProgressText.setText(r2);
    }

    public void setRadius(boolean r2, boolean r3, boolean r4, boolean r5) {
        this.mDownloadMark.r(r2, r3, r4, r5);
    }

    public void setScaleContainer(RelativeLayout r1) {
        this.mScaleContainer = r1;
    }

    public void setSimpleProgressSize(boolean r1) {
        this.mSimpleProgressSize = r1;
    }

    public void setType(int r3) {
        this.type = r3;
        LinearLayout r0 = this.mProgressTextContainer;
        if (r0 == null) goto L9;
        int r1 = 1;
        if (r3 != 1) goto L7;
        r1 = 0;
    L7:
        r0.setOrientation(r1);
        return;
    }

    public void stopAllAnimation() {
        ObjectAnimator r0 = this.mLightAnim;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }
}
