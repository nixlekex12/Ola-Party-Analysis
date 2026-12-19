package com.tradplus.crosspro.ui;

import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tradplus.ads.base.CommonUtil;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.common.util.Audio;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.crosspro.manager.CPResourceManager;
import com.tradplus.crosspro.manager.resource.CPVideoUtil;
import com.tradplus.crosspro.network.base.CPError;
import com.tradplus.crosspro.network.base.CPErrorCode;
import com.tradplus.crosspro.ui.util.ViewUtil;
import java.io.FileDescriptor;
import java.io.FileInputStream;

/* JADX INFO: loaded from: classes4.dex */
public class PlayerView extends RelativeLayout implements TextureView.SurfaceTextureListener {
    public static final String TAG = null;
    private boolean canClose;
    private CPAdResponse cpAdResponse;
    private boolean isNative;
    private int mAdChoiceCNResId;
    private ImageView mAdChoiceIcon;
    private final int mAdChoiceIconIndex;
    private int mAdChoiceResId;
    private ImageView mCloseBtn;
    private final int mCloseButtonIndex;
    private int mCloseResId;
    private CountDownView mCountDownView;
    private final int mCountDownViewIndex;
    private int mCurrentPosition;
    private int mDuration;
    private FileInputStream mFileInputStream;
    private boolean mFlag;
    private boolean mIsCN;
    private boolean mIsMediaPlayerPrepared;
    private boolean mIsMute;
    private boolean mIsVideoPlayCompletion;
    private boolean mIsVideoStart;
    private int mLeftMargin;
    private int mLeftMarginDp;
    private OnPlayerListener mListener;
    private Handler mMainHandler;
    private MediaPlayer mMediaPlayer;
    private ImageView mMuteBtn;
    private final int mMuteButtonIndex;
    private int mMuteResId;
    private int mNoMuteResId;
    private Thread mProgressThread;
    private long mShowCloseTime;
    private final int mSkipIndex;
    private FileDescriptor mSourceFD;
    private String mSourcePath;
    private Surface mSurface;
    private SurfaceTexture mSurfaceTexture;
    private TextureView mTextureView;
    private int mTopMargin;
    private int mTopMarginDp;
    private int mVideoHeight;
    private boolean mVideoPlay25;
    private boolean mVideoPlay50;
    private boolean mVideoPlay75;
    private int mVideoProgress25;
    private int mVideoProgress50;
    private int mVideoProgress75;
    private int mVideoWidth;
    private int mViewMargin;
    private int mViewMarginDp;
    private int mViewSize;
    private int mViewSizeDp;
    private int skipMaxTime;
    private SkipView skipView;

    public interface OnPlayerListener {
        void onVideoClick();

        void onVideoCloseClick();

        void onVideoPlayCompletion();

        void onVideoPlayEnd();

        void onVideoPlayProgress(int r1);

        void onVideoPlayStart();

        void onVideoShowFailed(CPError r1);

        void onVideoSkip();

        void onVideoUpdateProgress(int r1);
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        boolean saveIsMute;
        boolean saveIsVideoPlayCompletion;
        boolean saveIsVideoStart;
        int savePosition;
        boolean saveVideoPlay25;
        boolean saveVideoPlay50;
        boolean saveVideoPlay75;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            public SavedState a(Parcel r2) {
                return new SavedState(r2);
            }

            public SavedState[] b(int r1) {
                return new SavedState[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        public SavedState(Parcel r2) {
            super(r2);
            this.savePosition = r2.readInt();
            boolean[] r0 = new boolean[6];
            r2.readBooleanArray(r0);
            this.saveVideoPlay25 = r0[0];
            this.saveVideoPlay50 = r0[1];
            this.saveVideoPlay75 = r0[2];
            this.saveIsVideoStart = r0[3];
            this.saveIsVideoPlayCompletion = r0[4];
            this.saveIsMute = r0[5];
        }

        public SavedState(Parcelable r1) {
            super(r1);
        }

        public String print() {
            return "SavedState(\nsavePosition - " + this.savePosition + "\nsaveVideoPlay25 - " + this.saveVideoPlay25 + "\nsaveVideoPlay50 - " + this.saveVideoPlay50 + "\nsaveVideoPlay75 - " + this.saveVideoPlay75 + "\nsaveIsVideoStart - " + this.saveIsVideoStart + "\nsaveIsVideoPlayCompletion - " + this.saveIsVideoPlayCompletion + "\nsaveIsMute - " + this.saveIsMute + "\n)";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            super.writeToParcel(r3, r4);
            r3.writeInt(this.savePosition);
            r3.writeBooleanArray(new boolean[]{this.saveVideoPlay25, this.saveVideoPlay50, this.saveVideoPlay75, this.saveIsVideoStart, this.saveIsVideoPlayCompletion, this.saveIsMute});
        }
    }

    class a extends Handler {
        final /* synthetic */ boolean a;
        final /* synthetic */ PlayerView b;

        a(PlayerView r1, Looper r2, boolean r3) {
            this.b = r1;
            this.a = r3;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r5) {
            PlayerView.access$002(this.b, r5.what);
            LogUtil.ownShow("MediaPlayer mCurrentPosition()..." + PlayerView.access$000(this.b));
            if (PlayerView.access$000(this.b) > 0) goto L6;
            return;
        L6:
            if (PlayerView.access$100(this.b) != null) goto L13;
            if (PlayerView.access$200(this.b) < 0) goto L13;
            if (PlayerView.access$000(this.b) < PlayerView.access$200(this.b)) goto L13;
            this.b.showCloseButton();
        L13:
            if (PlayerView.access$300(this.b) == true) goto L20;
            if (PlayerView.access$400(this.b) == true) goto L20;
            PlayerView.access$302(this.b, true);
            if (PlayerView.access$500(this.b) == null) goto L20;
            PlayerView.access$500(this.b).onVideoPlayStart();
        L20:
            if (PlayerView.access$600(this.b) == false) goto L23;
            PlayerView.access$700(this.b).showView();
        L23:
            if (PlayerView.access$500(this.b) == null) goto L26;
            PlayerView.access$500(this.b).onVideoUpdateProgress(PlayerView.access$000(this.b));
        L26:
            if (PlayerView.access$800(this.b) == true) goto L34;
            if (PlayerView.access$000(this.b) < PlayerView.access$900(this.b)) goto L34;
            PlayerView.access$802(this.b, true);
            if (PlayerView.access$500(this.b) == null) goto L48;
            OnPlayerListener r6 = PlayerView.access$500(this.b);
            int r0 = 25;
        L32:
            r6.onVideoPlayProgress(r0);
        L48:
            if (this.a == true) goto L51;
            PlayerView.access$1400(this.b);
        L51:
            if (PlayerView.access$1500(this.b) != null) goto L53;
            return;
        L53:
            if (PlayerView.access$1500(this.b).isShown() == false) goto L57;
            PlayerView.access$1500(this.b).refresh(PlayerView.access$000(this.b));
            return;
        L57:
            return;
        L34:
            if (PlayerView.access$1000(this.b) == true) goto L41;
            if (PlayerView.access$000(this.b) < PlayerView.access$1100(this.b)) goto L41;
            PlayerView.access$1002(this.b, true);
            if (PlayerView.access$500(this.b) == null) goto L48;
            r6 = PlayerView.access$500(this.b);
            r0 = 50;
        L41:
            if (PlayerView.access$1200(this.b) == true) goto L48;
            if (PlayerView.access$000(this.b) < PlayerView.access$1300(this.b)) goto L48;
            PlayerView.access$1202(this.b, true);
            if (PlayerView.access$500(this.b) == null) goto L48;
            r6 = PlayerView.access$500(this.b);
            r0 = 75;
            goto L32
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ PlayerView a;

        b(PlayerView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (PlayerView.access$400(this.a) == false) goto L5;
            return;
        L5:
            PlayerView r3 = this.a;
            PlayerView.access$1602(r3, !PlayerView.access$1600(r3));
            if (PlayerView.access$1600(this.a) == false) goto L10;
            PlayerView.access$1800(this.a).setBackgroundResource(PlayerView.access$1700(this.a));
            if (PlayerView.access$1900(this.a) == null) goto L15;
            MediaPlayer r4 = PlayerView.access$1900(this.a);
            float r0 = 0.0f;
        L13:
            r4.setVolume(r0, r0);
            return;
        L15:
            return;
        L10:
            PlayerView.access$1800(this.a).setBackgroundResource(PlayerView.access$2000(this.a));
            if (PlayerView.access$1900(this.a) == null) goto L16;
            r4 = PlayerView.access$1900(this.a);
            r0 = 1.0f;
            goto L13
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ PlayerView a;

        c(PlayerView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (PlayerView.access$500(this.a) == null) goto L6;
            PlayerView.access$500(this.a).onVideoCloseClick();
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ PlayerView a;

        d(PlayerView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
        L3:
            if (PlayerView.access$2100(this.a) == false) goto L17;
            if (PlayerView.access$400(this.a) == true) goto L3;
            if (PlayerView.access$1900(this.a) == null) goto L3;
            if (PlayerView.access$1900(this.a).isPlaying() == false) goto L3;
            if (PlayerView.access$2200(this.a) == null) goto L3;
            PlayerView.access$2200(this.a).sendEmptyMessage(PlayerView.access$1900(this.a).getCurrentPosition());
            Thread.sleep(200);     // Catch: InterruptedException -> L15
        L15:
            e = move-exception;
            e.printStackTrace();
            goto L3
        }
    }

    class e implements MediaPlayer.OnPreparedListener {
        final /* synthetic */ PlayerView a;

        e(PlayerView r1) {
            this.a = r1;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer r3) {
            LogUtil.ownShow("MediaPlayer onPrepared()...");
            PlayerView.access$2302(this.a, true);
            PlayerView r4 = this.a;
            PlayerView.access$2402(r4, PlayerView.access$1900(r4).getDuration());
            LogUtil.ownShow("MediaPlayer mDuration()..." + PlayerView.access$2400(this.a));
            PlayerView.access$602(this.a, true);
            if (PlayerView.access$1500(this.a) == null) goto L5;
            PlayerView.access$1500(this.a).setDuration(PlayerView.access$2400(this.a));
        L5:
            PlayerView r5 = this.a;
            PlayerView.access$902(r5, Math.round(PlayerView.access$2400(r5) * 0.25f));
            PlayerView r6 = this.a;
            PlayerView.access$1102(r6, Math.round(PlayerView.access$2400(r6) * 0.5f));
            PlayerView r7 = this.a;
            PlayerView.access$1302(r7, Math.round(PlayerView.access$2400(r7) * 0.75f));
            if (PlayerView.access$000(this.a) <= 0) goto L8;
            PlayerView.access$1900(this.a).seekTo(PlayerView.access$000(this.a));
            return;
        L8:
            this.a.start();
        }
    }

    class f implements MediaPlayer.OnSeekCompleteListener {
        final /* synthetic */ PlayerView a;

        f(PlayerView r1) {
            this.a = r1;
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer r1) {
            this.a.start();
        }
    }

    class g implements MediaPlayer.OnCompletionListener {
        final /* synthetic */ PlayerView a;

        g(PlayerView r1) {
            this.a = r1;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer r2) {
            PlayerView.access$2500(this.a);
            PlayerView.access$402(this.a, true);
            PlayerView r3 = this.a;
            PlayerView.access$002(r3, PlayerView.access$2400(r3));
            if (PlayerView.access$500(this.a) == null) goto L6;
            PlayerView.access$500(this.a).onVideoPlayCompletion();
            return;
        }
    }

    class h implements MediaPlayer.OnErrorListener {
        final /* synthetic */ PlayerView a;

        h(PlayerView r1) {
            this.a = r1;
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer r1, int r2, int r3) {
            if (PlayerView.access$500(this.a) == null) goto L7;
            PlayerView.access$500(this.a).onVideoShowFailed(CPErrorCode.get("402", "Video player error!"));
            return true;
        L7:
            return true;
        }
    }

    class i implements View.OnClickListener {
        final /* synthetic */ PlayerView a;

        i(PlayerView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (PlayerView.access$500(this.a) == null) goto L6;
            PlayerView.access$500(this.a).onVideoClick();
            return;
        }
    }

    static {
        TAG = PlayerView.class.getSimpleName();
    }

    public PlayerView(ViewGroup r4, OnPlayerListener r5, boolean r6, boolean r7, boolean r8) {
        super(r4.getContext());
        this.mCurrentPosition = -1;
        this.mFlag = false;
        this.mIsVideoStart = false;
        this.mIsVideoPlayCompletion = false;
        this.mIsMediaPlayerPrepared = false;
        this.mViewSizeDp = 29;
        this.mViewMarginDp = 60;
        this.mLeftMarginDp = 19;
        int r0 = 30;
        this.mTopMarginDp = 30;
        this.mCountDownViewIndex = 1;
        this.mMuteButtonIndex = 2;
        this.mCloseButtonIndex = 3;
        this.mAdChoiceIconIndex = 4;
        this.mSkipIndex = 5;
        this.mListener = r5;
        this.isNative = r8;
        if (r7 == false) goto L5;
        r0 = 5;
    L5:
        this.skipMaxTime = r0;
        this.mIsCN = r6;
        setId(CommonUtil.getResId(getContext(), "cp_player_view_id", "id"));
        setSaveEnabled(true);
        attachTo(r4);
        this.mMainHandler = new a(this, Looper.getMainLooper(), r8);
    }

    static /* synthetic */ int access$000(PlayerView r0) {
        return r0.mCurrentPosition;
    }

    static /* synthetic */ int access$002(PlayerView r0, int r1) {
        r0.mCurrentPosition = r1;
        return r1;
    }

    static /* synthetic */ ImageView access$100(PlayerView r0) {
        return r0.mCloseBtn;
    }

    static /* synthetic */ boolean access$1000(PlayerView r0) {
        return r0.mVideoPlay50;
    }

    static /* synthetic */ boolean access$1002(PlayerView r0, boolean r1) {
        r0.mVideoPlay50 = r1;
        return r1;
    }

    static /* synthetic */ int access$1100(PlayerView r0) {
        return r0.mVideoProgress50;
    }

    static /* synthetic */ int access$1102(PlayerView r0, int r1) {
        r0.mVideoProgress50 = r1;
        return r1;
    }

    static /* synthetic */ boolean access$1200(PlayerView r0) {
        return r0.mVideoPlay75;
    }

    static /* synthetic */ boolean access$1202(PlayerView r0, boolean r1) {
        r0.mVideoPlay75 = r1;
        return r1;
    }

    static /* synthetic */ int access$1300(PlayerView r0) {
        return r0.mVideoProgress75;
    }

    static /* synthetic */ int access$1302(PlayerView r0, int r1) {
        r0.mVideoProgress75 = r1;
        return r1;
    }

    static /* synthetic */ void access$1400(PlayerView r0) {
        r0.showView();
    }

    static /* synthetic */ CountDownView access$1500(PlayerView r0) {
        return r0.mCountDownView;
    }

    static /* synthetic */ boolean access$1600(PlayerView r0) {
        return r0.mIsMute;
    }

    static /* synthetic */ boolean access$1602(PlayerView r0, boolean r1) {
        r0.mIsMute = r1;
        return r1;
    }

    static /* synthetic */ int access$1700(PlayerView r0) {
        return r0.mMuteResId;
    }

    static /* synthetic */ ImageView access$1800(PlayerView r0) {
        return r0.mMuteBtn;
    }

    static /* synthetic */ MediaPlayer access$1900(PlayerView r0) {
        return r0.mMediaPlayer;
    }

    static /* synthetic */ long access$200(PlayerView r2) {
        return r2.mShowCloseTime;
    }

    static /* synthetic */ int access$2000(PlayerView r0) {
        return r0.mNoMuteResId;
    }

    static /* synthetic */ boolean access$2100(PlayerView r0) {
        return r0.mFlag;
    }

    static /* synthetic */ Handler access$2200(PlayerView r0) {
        return r0.mMainHandler;
    }

    static /* synthetic */ boolean access$2302(PlayerView r0, boolean r1) {
        r0.mIsMediaPlayerPrepared = r1;
        return r1;
    }

    static /* synthetic */ int access$2400(PlayerView r0) {
        return r0.mDuration;
    }

    static /* synthetic */ int access$2402(PlayerView r0, int r1) {
        r0.mDuration = r1;
        return r1;
    }

    static /* synthetic */ void access$2500(PlayerView r0) {
        r0.stopProgressThread();
    }

    static /* synthetic */ boolean access$300(PlayerView r0) {
        return r0.mIsVideoStart;
    }

    static /* synthetic */ boolean access$302(PlayerView r0, boolean r1) {
        r0.mIsVideoStart = r1;
        return r1;
    }

    static /* synthetic */ boolean access$400(PlayerView r0) {
        return r0.mIsVideoPlayCompletion;
    }

    static /* synthetic */ boolean access$402(PlayerView r0, boolean r1) {
        r0.mIsVideoPlayCompletion = r1;
        return r1;
    }

    static /* synthetic */ OnPlayerListener access$500(PlayerView r0) {
        return r0.mListener;
    }

    static /* synthetic */ boolean access$600(PlayerView r0) {
        return r0.canClose;
    }

    static /* synthetic */ boolean access$602(PlayerView r0, boolean r1) {
        r0.canClose = r1;
        return r1;
    }

    static /* synthetic */ SkipView access$700(PlayerView r0) {
        return r0.skipView;
    }

    static /* synthetic */ boolean access$800(PlayerView r0) {
        return r0.mVideoPlay25;
    }

    static /* synthetic */ boolean access$802(PlayerView r0, boolean r1) {
        r0.mVideoPlay25 = r1;
        return r1;
    }

    static /* synthetic */ int access$900(PlayerView r0) {
        return r0.mVideoProgress25;
    }

    static /* synthetic */ int access$902(PlayerView r0, int r1) {
        r0.mVideoProgress25 = r1;
        return r1;
    }

    private void attachTo(ViewGroup r3) {
        r3.addView(this, 0, new RelativeLayout.LayoutParams(-1, -1));
    }

    private boolean checkValid() {
        FileInputStream r0 = CPResourceManager.getInstance().getInputStream(this.mSourcePath);
        this.mFileInputStream = r0;
        boolean r1 = true;
        if (r0 != null) goto L16;
    L8:
        if (r1 == false) goto L12;
        FileInputStream r2 = this.mFileInputStream;
        if (r2 == null) goto L12;
        r2.close();     // Catch: Throwable -> L13
    L12:
        return r1;
    L16:
        this.mSourceFD = r0.getFD();     // Catch: Throwable -> L7
        r1 = false;
        goto L8
    }

    private void computeVideoSize() {
        if (this.mVideoWidth != 0) goto L5;
    L14:
        DisplayMetrics r0 = getResources().getDisplayMetrics();     // Catch: Exception -> L11
        CPVideoUtil.Size r1 = CPVideoUtil.getAdaptiveVideoSize(this.mSourceFD, r0.widthPixels, r0.heightPixels);     // Catch: Exception -> L11
        if (r1 == null) goto L16;
        this.mVideoWidth = r1.width;     // Catch: Exception -> L11
        this.mVideoHeight = r1.height;     // Catch: Exception -> L11
        return;
    L16:
        return;
    L11:
        e = move-exception;
        e.printStackTrace();
        return;
    L5:
        if (this.mVideoHeight == 0) goto L14;
    }

    private void init() {
        LogUtil.ownShow("init...");
        if (checkValid() == false) goto L8;
        OnPlayerListener r0 = this.mListener;
        if (r0 == null) goto L10;
        r0.onVideoShowFailed(CPErrorCode.get("401", "Video file error!"));
        return;
    L10:
        return;
    L8:
        initParams();
        computeVideoSize();
        initTextureView();
        initMediaPlayer();
        initCountDownView();
        initMutebutton();
        initAdChoiceIcon();
        initSkipView();
    }

    private void initAdChoiceIcon() {
        if (getChildAt(4) == null) goto L5;
        removeViewAt(4);
    L5:
        ImageView r0 = new ImageView(getContext());
        this.mAdChoiceIcon = r0;
        r0.setId(CommonUtil.getResId(getContext(), "cp_ad_choice_id", "id"));
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(50, 50);
        r1.addRule(12);
        this.mAdChoiceIcon.setVisibility(0);
        addView(this.mAdChoiceIcon, r1);
        if (this.mIsCN == false) goto L8;
        ImageView r2 = this.mAdChoiceIcon;
        int r3 = this.mAdChoiceCNResId;
    L9:
        r2.setBackgroundResource(r3);
        return;
    L8:
        r2 = this.mAdChoiceIcon;
        r3 = this.mAdChoiceResId;
        goto L9
    }

    private void initCloseButton() {
        if (getChildAt(3) == null) goto L5;
        removeViewAt(3);
    L5:
        ImageView r1 = new ImageView(getContext());
        this.mCloseBtn = r1;
        r1.setId(CommonUtil.getResId(getContext(), "cp_btn_close_id", "id"));
        int r2 = this.mViewSize;
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(r2, r2);
        r3.addRule(11);
        r3.rightMargin = this.mViewMargin;
        r3.addRule(6, this.mCountDownView.getId());
        r3.addRule(8, this.mCountDownView.getId());
        addView(this.mCloseBtn, 3, r3);
        this.mCloseBtn.setImageResource(this.mCloseResId);
        ViewUtil.expandTouchArea(this.mCloseBtn, this.mViewSize / 2);
        this.mCloseBtn.setOnClickListener(new c(this));
    }

    private void initCountDownView() {
        if (getChildAt(1) == null) goto L5;
        removeViewAt(1);
    L5:
        CountDownView r1 = new CountDownView(getContext());
        this.mCountDownView = r1;
        r1.setId(CommonUtil.getResId(getContext(), "cp_count_down_view_id", "id"));
        int r2 = this.mViewSize;
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(r2, r2);
        r3.leftMargin = this.mLeftMargin;
        r3.topMargin = this.mTopMargin;
        this.mCountDownView.setVisibility(4);
        addView(this.mCountDownView, 1, r3);
    }

    private void initMediaPlayer() {
        if (this.mMediaPlayer != null) goto L16;
        MediaPlayer r0 = new MediaPlayer();
        this.mMediaPlayer = r0;
        boolean r1 = this.mIsMute;
        float r2 = 0.0f;
        if (r1 == false) goto L7;
        float r4 = 0.0f;
    L8:
        if (r1 == true) goto L11;
        r2 = 1.0f;
    L11:
        r0.setVolume(r4, r2);
        this.mMediaPlayer.setAudioStreamType(3);
        this.mMediaPlayer.setOnPreparedListener(new e(this));
        this.mMediaPlayer.setOnSeekCompleteListener(new f(this));
        if (this.mIsVideoPlayCompletion == true) goto L14;
        this.mMediaPlayer.setOnCompletionListener(new g(this));
    L14:
        this.mMediaPlayer.setOnErrorListener(new h(this));
        return;
    L7:
        r4 = 1.0f;
        goto L8
    }

    private void initMutebutton() {
        if (getChildAt(2) == null) goto L5;
        removeViewAt(2);
    L5:
        ImageView r1 = new ImageView(getContext());
        this.mMuteBtn = r1;
        r1.setId(CommonUtil.getResId(getContext(), "cp_btn_mute_id", "id"));
        int r2 = this.mViewSize;
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(r2, r2);
        r3.topMargin = this.mTopMargin;
        r3.leftMargin = this.mViewMargin;
        this.mMuteBtn.setVisibility(4);
        addView(this.mMuteBtn, 2, r3);
        if (this.mIsMute == false) goto L8;
        ImageView r0 = this.mMuteBtn;
        int r4 = this.mMuteResId;
    L9:
        r0.setBackgroundResource(r4);
        this.mMuteBtn.setOnClickListener(new b(this));
        return;
    L8:
        r0 = this.mMuteBtn;
        r4 = this.mNoMuteResId;
        goto L9
    }

    private void initParams() {
        this.mViewSize = (int) TypedValue.applyDimension(1, this.mViewSizeDp, getContext().getResources().getDisplayMetrics());
        this.mViewMargin = (int) TypedValue.applyDimension(1, this.mViewMarginDp, getContext().getResources().getDisplayMetrics());
        this.mLeftMargin = (int) TypedValue.applyDimension(1, this.mLeftMarginDp, getContext().getResources().getDisplayMetrics());
        this.mTopMargin = (int) TypedValue.applyDimension(1, this.mTopMarginDp, getContext().getResources().getDisplayMetrics());
        this.mMuteResId = CommonUtil.getResId(getContext(), "cp_video_mute", "drawable");
        this.mAdChoiceResId = CommonUtil.getResId(getContext(), "cp_ad", "drawable");
        this.mAdChoiceCNResId = CommonUtil.getResId(getContext(), "cp_ad_cn", "drawable");
        this.mNoMuteResId = CommonUtil.getResId(getContext(), "cp_video_no_mute", "drawable");
        this.mCloseResId = CommonUtil.getResId(getContext(), "cp_video_close", "drawable");
    }

    private void initSkipView() {
        if (this.isNative == false) goto L6;
        return;
    L6:
        if (getChildAt(5) == null) goto L8;
        removeViewAt(5);
    L8:
        SkipView r0 = new SkipView(getContext());
        this.skipView = r0;
        r0.setId(CommonUtil.getResId(getContext(), "cp_skip_view_id", "id"));
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-2, -2);
        r1.addRule(11);
        r1.rightMargin = this.mLeftMargin;
        r1.topMargin = this.mTopMargin;
        this.skipView.init(getContext(), this.mListener);
        addView(this.skipView, r1);
    }

    private void initTextureView() {
        if (this.mTextureView != null) goto L11;
        TextureView r0 = new TextureView(getContext());
        this.mTextureView = r0;
        r0.setSurfaceTextureListener(this);
        this.mTextureView.setKeepScreenOn(true);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -1);
        int r2 = this.mVideoWidth;
        if (r2 == 0) goto L9;
        int r3 = this.mVideoHeight;
        if (r3 == 0) goto L9;
        r1.width = r2;
        r1.height = r3;
    L9:
        r1.addRule(13);
        removeAllViews();
        addView(this.mTextureView, r1);
        this.mTextureView.setOnClickListener(new i(this));
        return;
    }

    private void openPlayer() {
        init();
        this.mMediaPlayer.reset();     // Catch: Throwable -> L15
        if (this.mSourceFD.valid() == false) goto L14;
        LogUtil.ownShow("video resource valid - " + this.mSourceFD.valid());     // Catch: Throwable -> L15
        this.mMediaPlayer.setDataSource(this.mSourceFD);     // Catch: Throwable -> L15
        FileInputStream r0 = this.mFileInputStream;     // Catch: Throwable -> L20
        if (r0 == null) goto L10;
        r0.close();     // Catch: Throwable -> L20
    L10:
        if (this.mSurface != null) goto L12;
        this.mSurface = new Surface(this.mSurfaceTexture);     // Catch: Throwable -> L15
    L12:
        this.mMediaPlayer.setSurface(this.mSurface);     // Catch: Throwable -> L15
        this.mMediaPlayer.prepareAsync();     // Catch: Throwable -> L15
        return;
    L14:
        throw new IllegalStateException("cp video resource is valid");     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        OnPlayerListener r1 = this.mListener;
        if (r1 == null) goto L25;
        r1.onVideoShowFailed(CPErrorCode.get("402", th.getMessage()));
        return;
    }

    private void showCountDownView() {
        CountDownView r0 = this.mCountDownView;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isShown() == true) goto L9;
        this.mCountDownView.setVisibility(0);
        return;
    }

    private void showMuteButton() {
        ImageView r0 = this.mMuteBtn;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isShown() == true) goto L9;
        this.mMuteBtn.setVisibility(0);
        return;
    }

    private void showView() {
        showCountDownView();
        showMuteButton();
    }

    private void startProgressThread() {
        if (this.mProgressThread == null) goto L5;
        return;
    L5:
        this.mFlag = true;
        com.yy.base.taskexecutor.hook.f r0 = new com.yy.base.taskexecutor.hook.f(new d(this), "\u200bcom.tradplus.crosspro.ui.PlayerView", "com.tradplus.crosspro.ui.PlayerView#startProgressThread");
        this.mProgressThread = r0;
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.tradplus.crosspro.ui.PlayerView").start();
    }

    private void stopProgressThread() {
        this.mFlag = false;
        this.mProgressThread = null;
    }

    public boolean isPlaying() {
        MediaPlayer r0 = this.mMediaPlayer;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (this.mIsMediaPlayerPrepared == true) goto L7;
        return false;
    L7:
        return r0.isPlaying();
    }

    public void load(String r1) {
        this.mSourcePath = r1;
        init();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LogUtil.ownShow("onDetachedFromWindow()...");
        release();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r5) {
        LogUtil.ownShow("onRestoreInstanceState...");
        if ((r5 instanceof SavedState) == false) goto L15;
        SavedState r6 = (SavedState) r5;
        LogUtil.ownShow("onRestoreInstanceState..." + r6.print());
        super.onRestoreInstanceState(r6.getSuperState());
        this.mCurrentPosition = r6.savePosition;
        this.mVideoPlay25 = r6.saveVideoPlay25;
        this.mVideoPlay50 = r6.saveVideoPlay50;
        this.mVideoPlay75 = r6.saveVideoPlay75;
        this.mIsVideoStart = r6.saveIsVideoStart;
        this.mIsVideoPlayCompletion = r6.saveIsVideoPlayCompletion;
        boolean r7 = r6.saveIsMute;
        this.mIsMute = r7;
        MediaPlayer r0 = this.mMediaPlayer;
        if (r0 == null) goto L16;
        float r1 = 0.0f;
        if (r7 == false) goto L9;
        float r3 = 0.0f;
    L10:
        if (r7 == true) goto L13;
        r1 = 1.0f;
    L13:
        r0.setVolume(r3, r1);
        return;
    L9:
        r3 = 1.0f;
        goto L10
    L16:
        return;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        LogUtil.ownShow("onSaveInstanceState...");
        SavedState r2 = new SavedState(super.onSaveInstanceState());
        r2.savePosition = this.mCurrentPosition;
        r2.saveVideoPlay25 = this.mVideoPlay25;
        r2.saveVideoPlay50 = this.mVideoPlay50;
        r2.saveVideoPlay75 = this.mVideoPlay75;
        r2.saveIsVideoStart = this.mIsVideoStart;
        r2.saveIsVideoPlayCompletion = this.mIsVideoPlayCompletion;
        r2.saveIsMute = this.mIsMute;
        LogUtil.ownShow("onSaveInstanceState..." + r2.print());
        return r2;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture r1, int r2, int r3) {
        LogUtil.ownShow("onSurfaceTextureAvailable()...");
        this.mSurfaceTexture = r1;
        openPlayer();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture r1) {
        LogUtil.ownShow("onSurfaceTextureDestroyed()...");
        release();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture r1, int r2, int r3) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture r1) {
    }

    public void pause() {
        LogUtil.ownShow("pause()");
        stopProgressThread();
        if (isPlaying() == false) goto L6;
        this.mMediaPlayer.pause();
        return;
    }

    public void release() {
        if (this.mIsMediaPlayerPrepared == true) goto L5;
        return;
    L5:
        LogUtil.ownShow("release...");
        stopProgressThread();
        this.mSurfaceTexture = null;
        this.mSurface = null;
        MediaPlayer r1 = this.mMediaPlayer;
        if (r1 != null) goto L8;
    L11:
        Handler r2 = this.mMainHandler;
        if (r2 == null) goto L14;
        r2.removeCallbacksAndMessages(null);
    L14:
        this.mIsMediaPlayerPrepared = false;
        return;
    L8:
        if (r1.isPlaying() == false) goto L10;
        this.mMediaPlayer.stop();
    L10:
        this.mMediaPlayer.reset();
        this.mMediaPlayer.release();
        this.mMediaPlayer = null;
        goto L11
    }

    public void setSetting(CPAdResponse r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        boolean r1 = true;
        if (this.isNative == false) goto L10;
        if (r5.getVideo_mute() != 2) goto L13;
    L12:
        r1 = false;
    L13:
        this.mIsMute = r1;
        if (this.mIsMute == true) goto L16;
        this.mIsMute = Audio.isAudioSilent(getContext());
    L16:
        this.mShowCloseTime = r5.getShow_close_time() * 1000;
        LogUtil.ownShow("isMute - " + this.mIsMute);
        LogUtil.ownShow("showCloseTime - " + this.mShowCloseTime);
        return;
    L10:
        if (r5.getVideo_mute() != 0) goto L12;
        goto L12
    }

    public void setVideoMute(boolean r1) {
        this.mIsMute = r1;
    }

    public void showCloseButton() {
        initCloseButton();
    }

    public void start() {
        LogUtil.ownShow("start()");
        MediaPlayer r0 = this.mMediaPlayer;
        if (r0 != null) goto L5;
    L7:
        startProgressThread();
        return;
    L5:
        if (this.mIsMediaPlayerPrepared == false) goto L7;
        r0.start();
        goto L7
    }

    public void stop() {
        LogUtil.ownShow("stop()");
        MediaPlayer r0 = this.mMediaPlayer;
        if (r0 == null) goto L6;
        r0.stop();
        return;
    }
}
