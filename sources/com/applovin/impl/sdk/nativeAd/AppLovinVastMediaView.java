package com.applovin.impl.sdk.nativeAd;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.ar;
import com.applovin.impl.bq;
import com.applovin.impl.go;
import com.applovin.impl.gq;
import com.applovin.impl.hq;
import com.applovin.impl.kh;
import com.applovin.impl.lq;
import com.applovin.impl.mh;
import com.applovin.impl.mq;
import com.applovin.impl.nh;
import com.applovin.impl.nq;
import com.applovin.impl.od;
import com.applovin.impl.oj;
import com.applovin.impl.p;
import com.applovin.impl.pq;
import com.applovin.impl.qd;
import com.applovin.impl.qo;
import com.applovin.impl.r;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.t00;
import com.applovin.impl.t4;
import com.applovin.impl.u5;
import com.applovin.impl.uo;
import com.applovin.impl.up;
import com.applovin.impl.x3;
import com.applovin.impl.yh;
import com.applovin.impl.yp;
import com.applovin.impl.zj;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinSdkUtils;
import com.live.party.R;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public class AppLovinVastMediaView extends AppLovinMediaView implements AppLovinCommunicatorSubscriber, zp.b {
    private final AtomicBoolean automaticPauseHandled;
    private final AtomicBoolean automaticResumeHandled;
    private final Handler countdownHandler;
    private final t4 countdownManager;

    @Nullable
    private ImageView industryIconImageView;
    private final AtomicBoolean initialOnAttachedToWindowHandled;
    private boolean isVideoMuted;
    private boolean isVideoPausedByUser;
    private final boolean isVideoStream;
    private long lastVideoPositionFromPauseMillis;
    private final p lifecycleCallbacksAdapter;
    private final AtomicBoolean mediaErrorHandled;
    private final zj mediaPlayer;

    @Nullable
    private ImageView muteButtonImageView;

    @Nullable
    private ImageView playPauseButtonImageView;

    @Nullable
    private FrameLayout replayIconContainer;
    private int savedVideoPercentViewed;
    private long startTimeMillis;
    private final bq vastAd;
    private long videoDurationMillis;
    private final AtomicBoolean videoEndListenerNotified;
    private final Set<lq> videoProgressTrackers;
    private final com.applovin.exoplayer2.ui.e videoView;
    private boolean videoWasCompleted;

    @Nullable
    private LinearLayout videoWidgetLinearLayout;
    private Activity viewActivity;

    class a extends p {
        final /* synthetic */ AppLovinVastMediaView a;

        a(AppLovinVastMediaView r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity r2) {
            if (r2.equals(AppLovinVastMediaView.access$000(this.a)) == false) goto L6;
            AppLovinVastMediaView.access$300(this.a);
            return;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity r2) {
            if (r2.equals(AppLovinVastMediaView.access$000(this.a)) == true) goto L5;
            return;
        L5:
            if (AppLovinVastMediaView.access$100(this.a) == true) goto L9;
            AppLovinVastMediaView.access$200(this.a);
            return;
        }
    }

    class b implements t4.b {
        final /* synthetic */ AppLovinVastMediaView a;

        b(AppLovinVastMediaView r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.t4.b
        public void a() {
            long r0 = AppLovinVastMediaView.access$700(this.a).getDuration() - AppLovinVastMediaView.access$700(this.a).getCurrentPosition();
            long r1 = TimeUnit.MILLISECONDS.toSeconds(AppLovinVastMediaView.access$800(this.a) - r0);
            int r2 = AppLovinVastMediaView.access$900(this.a);
            HashSet r3 = new HashSet();
            Iterator r4 = new HashSet(AppLovinVastMediaView.access$1000(this.a)).iterator();
        L4:
            if (r4.hasNext() == false) goto L8;
            lq r5 = (lq) r4.next();
            if (r5.a(r1, r2) == false) goto L4;
            r3.add(r5);
            AppLovinVastMediaView.access$1000(this.a).remove(r5);
            goto L4
        L8:
            AppLovinVastMediaView.access$1100(this.a, r3);
            if (r2 < 25) goto L13;
            if (r2 >= 50) goto L13;
            AppLovinVastMediaView.access$1200(this.a).getAdEventTracker().x();
            return;
        L13:
            if (r2 < 50) goto L16;
            if (r2 >= 75) goto L16;
            AppLovinVastMediaView.access$1200(this.a).getAdEventTracker().y();
            return;
        L16:
            if (r2 < 75) goto L26;
            AppLovinVastMediaView.access$1200(this.a).getAdEventTracker().C();
            return;
        }

        @Override // com.applovin.impl.t4.b
        public boolean b() {
            return !AppLovinVastMediaView.access$1300(this.a);
        }
    }

    private class c implements View.OnClickListener {
        final /* synthetic */ AppLovinVastMediaView a;

        private c(AppLovinVastMediaView r1) {
            this.a = r1;
        }

        /* synthetic */ c(AppLovinVastMediaView r1, a r2) {
            this(r1);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            hq r0 = AppLovinVastMediaView.access$1200(this.a).k1();
            if (r0 != null) goto L5;
            return;
        L5:
            Uri r1 = r0.b();
            if (r1 != null) goto L8;
            return;
        L8:
            t r2 = this.a.logger;
            if (t.a() == false) goto L11;
            this.a.logger.a("AppLovinVastMediaView", "Industry icon clicked, opening URL: " + r1);
        L11:
            AppLovinVastMediaView.access$2100(this.a, bq.d.h);
            up.a(r1, r5.getContext(), this.a.sdk);
        }
    }

    private class d implements AppLovinTouchToClickListener.OnClickListener {
        private final AppLovinNativeAdImpl a;
        final /* synthetic */ AppLovinVastMediaView b;

        public d(AppLovinVastMediaView r1, AppLovinNativeAdImpl r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
        public void onClick(View r4, MotionEvent r5) {
            AppLovinVastMediaView.access$2100(this.b, bq.d.b);
            AppLovinVastMediaView.access$1200(this.b).getAdEventTracker().v();
            if (AppLovinVastMediaView.access$1200(this.b).F0() == true) goto L5;
            return;
        L5:
            Uri r6 = AppLovinVastMediaView.access$1200(this.b).j0();
            if (r6 != null) goto L8;
            return;
        L8:
            t r0 = this.b.logger;
            if (t.a() == false) goto L11;
            this.b.logger.a("AppLovinVastMediaView", "Clicking through video");
        L11:
            this.b.sdk.i().maybeSubmitPersistentPostbacks(AppLovinVastMediaView.access$1200(this.b).a(r5, false));
            if (((Boolean) this.b.sdk.a(oj.N)).booleanValue() == true) goto L14;
        L16:
            Context r1 = this.b.getContext();
        L17:
            this.a.handleNativeAdClick(r6, null, r5, r1);
            return;
        L14:
            if (AppLovinVastMediaView.access$000(this.b) == null) goto L16;
            r1 = AppLovinVastMediaView.access$000(this.b);
            goto L17
        }
    }

    private class e implements nh.c, com.applovin.exoplayer2.ui.d.e {
        final /* synthetic */ AppLovinVastMediaView a;

        private e(AppLovinVastMediaView r1) {
            this.a = r1;
        }

        /* synthetic */ e(AppLovinVastMediaView r1, a r2) {
            this(r1);
        }

        public static /* synthetic */ void a(e r0) {
            r0.c();
        }

        private /* synthetic */ void c() {
            AppLovinVastMediaView.access$700(this.a).a(0);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(int r1) {
            t00.a(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(go r1, int r2) {
            t00.b(this, r1, r2);
        }

        @Override // com.applovin.impl.nh.c
        public void a(kh r4) {
            AppLovinVastMediaView.access$1900(this.a, "Video view error (" + zp.a(r4, this.a.sdk) + ")");
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(mh r1) {
            t00.d(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(nh.b r1) {
            t00.e(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(nh.f r1, nh.f r2, int r3) {
            t00.f(this, r1, r2, r3);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(nh r1, nh.d r2) {
            t00.g(this, r1, r2);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(od r1, int r2) {
            t00.h(this, r1, r2);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(qd r1) {
            t00.i(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(qo r1, uo r2) {
            t00.j(this, r1, r2);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void a(boolean r1, int r2) {
            t00.k(this, r1, r2);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void b() {
            t00.l(this);
        }

        @Override // com.applovin.impl.nh.c
        public void b(int r5) {
            t r0 = this.a.logger;
            if (t.a() == false) goto L6;
            this.a.logger.a("AppLovinVastMediaView", "Player state changed to state " + r5 + " and will play when ready: " + AppLovinVastMediaView.access$700(this.a).l());
        L6:
            if (r5 != 3) goto L12;
            AppLovinVastMediaView.access$700(this.a).a(!AppLovinVastMediaView.access$1400(this.a) ? 1 : 0);
            AppLovinVastMediaView r6 = this.a;
            AppLovinVastMediaView.access$802(r6, AppLovinVastMediaView.access$700(r6).getDuration());
            AppLovinVastMediaView.access$1200(this.a).getAdEventTracker().b(TimeUnit.MILLISECONDS.toSeconds(AppLovinVastMediaView.access$800(this.a)), zp.e(this.a.sdk));
            t r7 = this.a.logger;
            if (t.a() == false) goto L10;
            this.a.logger.a("AppLovinVastMediaView", "MediaPlayer prepared: " + AppLovinVastMediaView.access$700(this.a));
        L10:
            AppLovinVastMediaView.access$1500(this.a).b();
            return;
        L12:
            if (r5 != 4) goto L22;
            t r8 = this.a.logger;
            if (t.a() == false) goto L16;
            this.a.logger.a("AppLovinVastMediaView", "Video completed");
        L16:
            AppLovinVastMediaView.access$1302(this.a, true);
            AppLovinVastMediaView.access$1600(this.a);
            if (AppLovinVastMediaView.access$1700(this.a) == null) goto L19;
            ar.a(AppLovinVastMediaView.access$1700(this.a), 250, new g(this));
            return;
        L19:
            AppLovinVastMediaView.access$1800(this.a);
            return;
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void b(kh r1) {
            t00.m(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void b(boolean r1) {
            t00.n(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void b(boolean r1, int r2) {
            t00.o(this, r1, r2);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void c(int r1) {
            t00.p(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void c(boolean r1) {
            t00.q(this, r1);
        }

        @Override // com.applovin.exoplayer2.ui.d.e
        public void d(int r1) {
            if (r1 != 0) goto L5;
            AppLovinVastMediaView.access$2000(this.a).c();
            return;
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void d(boolean r1) {
            t00.r(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void e(int r1) {
            t00.s(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void e(boolean r1) {
            t00.t(this, r1);
        }
    }

    private class f implements View.OnClickListener {
        final /* synthetic */ AppLovinVastMediaView a;

        private f(AppLovinVastMediaView r1) {
            this.a = r1;
        }

        /* synthetic */ f(AppLovinVastMediaView r1, a r2) {
            this(r1);
        }

        private /* synthetic */ void a() {
            AppLovinVastMediaView.access$1302(this.a, false);
            AppLovinVastMediaView.access$2500(this.a).set(false);
            this.a.sdk.e().a(AppLovinVastMediaView.access$2600(this.a));
            AppLovinVastMediaView.access$200(this.a);
        }

        public static /* synthetic */ void a(f r0) {
            r0.a();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            if (r4 != AppLovinVastMediaView.access$2200(this.a)) goto L9;
            if (AppLovinVastMediaView.access$700(this.a).isPlaying() == false) goto L7;
            AppLovinVastMediaView.access$102(this.a, true);
            AppLovinVastMediaView.access$300(this.a);
            return;
        L7:
            AppLovinVastMediaView.access$102(this.a, false);
            AppLovinVastMediaView.access$200(this.a);
            return;
        L9:
            if (r4 != AppLovinVastMediaView.access$2300(this.a)) goto L12;
            boolean r5 = AppLovinVastMediaView.access$1400(this.a);
            boolean r0 = !r5;
            AppLovinVastMediaView.access$1402(this.a, r0);
            AppLovinVastMediaView.access$700(this.a).a(r5 ? 1.0f : 0.0f);
            AppLovinVastMediaView.access$2400(this.a, r0);
            return;
        L12:
            if (r4 != AppLovinVastMediaView.access$1700(this.a)) goto L18;
            ar.b(AppLovinVastMediaView.access$1700(this.a), 250, new h(this));
            return;
        }
    }

    public AppLovinVastMediaView(AppLovinNativeAdImpl r11, k r12, Context r13) {
        super(r11, r12, r13);
        Handler r0 = new Handler(Looper.getMainLooper());
        this.countdownHandler = r0;
        this.countdownManager = new t4(r0, this.sdk);
        this.videoEndListenerNotified = new AtomicBoolean();
        this.mediaErrorHandled = new AtomicBoolean();
        this.initialOnAttachedToWindowHandled = new AtomicBoolean();
        this.automaticPauseHandled = new AtomicBoolean();
        this.automaticResumeHandled = new AtomicBoolean();
        this.isVideoMuted = true;
        this.lastVideoPositionFromPauseMillis = -1;
        HashSet r1 = new HashSet();
        this.videoProgressTrackers = r1;
        this.lifecycleCallbacksAdapter = new a(this);
        bq r2 = r11.getVastAd();
        this.vastAd = r2;
        boolean r3 = r2.G0();
        this.isVideoStream = r3;
        if (zp.a(oj.n1, r12) == false) goto L5;
        checkCachedAdResourcesAsync(!r3);
    L5:
        if (r3 == false) goto L7;
        AppLovinCommunicator.getInstance(r13).subscribe(this, "video_caching_failed");
    L7:
        a r4 = null;
        if (r2.q1() == false) goto L11;
        this.industryIconImageView = hq.a(r2.k1().d(), r13, r12);
        int r5 = AppLovinSdkUtils.dpToPx(r13, ((Integer) r12.a(oj.W4)).intValue());
        this.industryIconImageView.setLayoutParams(new FrameLayout.LayoutParams(r5, r5, ((Integer) r12.a(oj.Y4)).intValue()));
        this.industryIconImageView.setOnClickListener(new c(this, r4));
        addView(this.industryIconImageView);
    L11:
        if (((Boolean) r12.a(oj.d5)).booleanValue() == false) goto L18;
        LinearLayout r6 = new LinearLayout(r13);
        this.videoWidgetLinearLayout = r6;
        r6.setOrientation(0);
        this.videoWidgetLinearLayout.setBackgroundResource(R.drawable.applovin_rounded_black_background);
        this.videoWidgetLinearLayout.setAlpha(((Float) r12.a(oj.c5)).floatValue());
        ImageView r7 = new ImageView(r13);
        this.playPauseButtonImageView = r7;
        r7.setClickable(true);
        f r8 = new f(this, r4);
        this.playPauseButtonImageView.setOnClickListener(r8);
        int r9 = AppLovinSdkUtils.dpToPx(r13, ((Integer) r12.a(oj.a5)).intValue());
        this.playPauseButtonImageView.setLayoutParams(new FrameLayout.LayoutParams(r9, r9));
        populatePlayPauseImage(false);
        this.videoWidgetLinearLayout.addView(this.playPauseButtonImageView);
        this.muteButtonImageView = new ImageView(r13);
        if (populateMuteImage(this.isVideoMuted) == false) goto L15;
        int r10 = AppLovinSdkUtils.dpToPx(r13, ((Integer) r12.a(oj.Z4)).intValue());
        this.muteButtonImageView.setClickable(true);
        this.muteButtonImageView.setOnClickListener(r8);
        this.muteButtonImageView.setLayoutParams(new FrameLayout.LayoutParams(r10, r10));
        this.videoWidgetLinearLayout.addView(this.muteButtonImageView);
    L16:
        int r14 = AppLovinSdkUtils.dpToPx(r13, ((Integer) r12.a(oj.b5)).intValue());
        this.videoWidgetLinearLayout.setPadding(r14, r14, r14, r14);
        int r15 = r14 * 2;
        this.videoWidgetLinearLayout.setLayoutParams(new FrameLayout.LayoutParams((r9 + r10) + r15, Math.max(r9, r10) + r15, 8388691));
        addView(this.videoWidgetLinearLayout);
        goto L18
    L15:
        r10 = 0;
    L18:
        if (((Boolean) r12.a(oj.e5)).booleanValue() == false) goto L20;
        FrameLayout r16 = new FrameLayout(getContext());
        this.replayIconContainer = r16;
        r16.setBackgroundColor(-16777216);
        this.replayIconContainer.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.replayIconContainer.setVisibility(4);
        this.replayIconContainer.setOnClickListener(new f(this, r4));
        ImageView r17 = new ImageView(getContext());
        int r18 = AppLovinSdkUtils.dpToPx(r13, ((Integer) r12.a(oj.f5)).intValue());
        r17.setLayoutParams(new FrameLayout.LayoutParams(r18, r18, 17));
        r17.setImageResource(R.drawable.applovin_ic_replay_icon);
        r17.setAdjustViewBounds(true);
        r17.setMaxHeight(this.replayIconContainer.getHeight());
        r17.setMaxWidth(this.replayIconContainer.getWidth());
        this.replayIconContainer.addView(r17);
        addView(this.replayIconContainer);
    L20:
        zj r19 = new zj.b(getContext()).a();
        this.mediaPlayer = r19;
        e r20 = new e(this, r4);
        r19.a(r20);
        r19.a(0);
        com.applovin.exoplayer2.ui.e r21 = new com.applovin.exoplayer2.ui.e(getContext());
        this.videoView = r21;
        r21.c();
        r21.setControllerVisibilityListener(r20);
        r21.setPlayer(r19);
        r21.setOnTouchListener(new AppLovinTouchToClickListener(r12, oj.B0, getContext(), new d(this, r11)));
        addView(r21);
        bringChildToFront(this.industryIconImageView);
        bringChildToFront(this.videoWidgetLinearLayout);
        prepareMediaPlayer();
        r11.setVideoView(r21);
        r1.addAll(r2.a(bq.d.d, mq.a));
    }

    static /* synthetic */ Activity access$000(AppLovinVastMediaView r0) {
        return r0.viewActivity;
    }

    static /* synthetic */ boolean access$100(AppLovinVastMediaView r0) {
        return r0.isVideoPausedByUser;
    }

    static /* synthetic */ Set access$1000(AppLovinVastMediaView r0) {
        return r0.videoProgressTrackers;
    }

    static /* synthetic */ boolean access$102(AppLovinVastMediaView r0, boolean r1) {
        r0.isVideoPausedByUser = r1;
        return r1;
    }

    static /* synthetic */ void access$1100(AppLovinVastMediaView r0, Set r1) {
        r0.maybeFireTrackers(r1);
    }

    static /* synthetic */ bq access$1200(AppLovinVastMediaView r0) {
        return r0.vastAd;
    }

    static /* synthetic */ boolean access$1300(AppLovinVastMediaView r0) {
        return r0.videoWasCompleted;
    }

    static /* synthetic */ boolean access$1302(AppLovinVastMediaView r0, boolean r1) {
        r0.videoWasCompleted = r1;
        return r1;
    }

    static /* synthetic */ boolean access$1400(AppLovinVastMediaView r0) {
        return r0.isVideoMuted;
    }

    static /* synthetic */ boolean access$1402(AppLovinVastMediaView r0, boolean r1) {
        r0.isVideoMuted = r1;
        return r1;
    }

    static /* synthetic */ t4 access$1500(AppLovinVastMediaView r0) {
        return r0.countdownManager;
    }

    static /* synthetic */ void access$1600(AppLovinVastMediaView r0) {
        r0.finishVideo();
    }

    static /* synthetic */ FrameLayout access$1700(AppLovinVastMediaView r0) {
        return r0.replayIconContainer;
    }

    static /* synthetic */ void access$1800(AppLovinVastMediaView r0) {
        r0.showMediaImageView();
    }

    static /* synthetic */ void access$1900(AppLovinVastMediaView r0, String r1) {
        r0.handleMediaError(r1);
    }

    static /* synthetic */ void access$200(AppLovinVastMediaView r0) {
        r0.maybeHandleResume();
    }

    static /* synthetic */ com.applovin.exoplayer2.ui.e access$2000(AppLovinVastMediaView r0) {
        return r0.videoView;
    }

    static /* synthetic */ void access$2100(AppLovinVastMediaView r0, bq.d r1) {
        r0.maybeFireTrackers(r1);
    }

    static /* synthetic */ ImageView access$2200(AppLovinVastMediaView r0) {
        return r0.playPauseButtonImageView;
    }

    static /* synthetic */ ImageView access$2300(AppLovinVastMediaView r0) {
        return r0.muteButtonImageView;
    }

    static /* synthetic */ boolean access$2400(AppLovinVastMediaView r0, boolean r1) {
        return r0.populateMuteImage(r1);
    }

    static /* synthetic */ AtomicBoolean access$2500(AppLovinVastMediaView r0) {
        return r0.automaticResumeHandled;
    }

    static /* synthetic */ p access$2600(AppLovinVastMediaView r0) {
        return r0.lifecycleCallbacksAdapter;
    }

    static /* synthetic */ void access$300(AppLovinVastMediaView r0) {
        r0.maybeHandlePause();
    }

    static /* synthetic */ zj access$700(AppLovinVastMediaView r0) {
        return r0.mediaPlayer;
    }

    static /* synthetic */ long access$800(AppLovinVastMediaView r2) {
        return r2.videoDurationMillis;
    }

    static /* synthetic */ long access$802(AppLovinVastMediaView r0, long r1) {
        r0.videoDurationMillis = r1;
        return r1;
    }

    static /* synthetic */ int access$900(AppLovinVastMediaView r0) {
        return r0.getVideoPercentViewed();
    }

    private void checkCachedAdResourcesAsync(boolean r4) {
        zp.a(r4, this.vastAd, this.sdk, k.k(), this);
    }

    private void checkCachedAdResourcesImmediately(boolean r4) {
        if (zp.a(r4, this.vastAd, this.sdk, getContext()).isEmpty() == false) goto L5;
        return;
    L5:
        handleUnavailableCachedResources();
    }

    private void finishVideo() {
        maybeFireTrackers(bq.d.d, "close");
        maybeHandlePause();
        this.sdk.e().b(this.lifecycleCallbacksAdapter);
        if (this.videoWasCompleted == false) goto L6;
        maybeFireRemainingCompletionTrackers();
        this.vastAd.getAdEventTracker().w();
    L6:
        if (this.videoEndListenerNotified.compareAndSet(false, true) == false) goto L9;
        long r0 = SystemClock.elapsedRealtime() - this.startTimeMillis;
        this.sdk.i().trackVideoEnd(this.vastAd, TimeUnit.MILLISECONDS.toSeconds(r0), getVideoPercentViewed(), this.isVideoStream);
        return;
    }

    private int getVideoPercentViewed() {
        long r0 = this.mediaPlayer.getCurrentPosition();
        if (this.videoWasCompleted == false) goto L7;
        return 100;
    L7:
        if (r0 <= 0) goto L11;
        return (int) ((r0 / this.videoDurationMillis) * 100.0f);
    L11:
        return this.savedVideoPercentViewed;
    }

    private void handleMediaError(String r3) {
        if (t.a() == false) goto L5;
        this.logger.b("AppLovinVastMediaView", r3);
    L5:
        maybeFireTrackers(bq.d.i, gq.o);
        this.vastAd.getAdEventTracker().b(r3);
        if (this.mediaErrorHandled.compareAndSet(false, true) == false) goto L9;
        finishVideo();
        showMediaImageView();
        return;
    }

    private void handleUnavailableCachedResources() {
        if (t.a() == false) goto L5;
        this.logger.b("AppLovinVastMediaView", "Video failed due to unavailable resources");
    L5:
        finishVideo();
        showMediaImageView();
    }

    private void maybeFireRemainingCompletionTrackers() {
        if (getVideoPercentViewed() >= this.vastAd.m0()) goto L5;
        return;
    L5:
        if (this.videoProgressTrackers.isEmpty() == false) goto L7;
        return;
    L7:
        if (t.a() == false) goto L9;
        this.logger.k("AppLovinVastMediaView", "Firing " + this.videoProgressTrackers.size() + " un-fired video progress trackers when video was completed.");
    L9:
        maybeFireTrackers(this.videoProgressTrackers);
    }

    private void maybeFireTrackers(bq.d r2) {
        maybeFireTrackers(r2, gq.b);
    }

    private void maybeFireTrackers(bq.d r2, gq r3) {
        maybeFireTrackers(r2, "", r3);
    }

    private void maybeFireTrackers(bq.d r2, String r3) {
        maybeFireTrackers(r2, r3, gq.b);
    }

    private void maybeFireTrackers(bq.d r2, String r3, gq r4) {
        maybeFireTrackers(this.vastAd.a(r2, r3), r4);
    }

    private void maybeFireTrackers(Set<lq> r2) {
        maybeFireTrackers(r2, gq.b);
    }

    private void maybeFireTrackers(Set<lq> r10, gq r11) {
        if (r10 != null) goto L4;
        return;
    L4:
        if (r10.isEmpty() == true) goto L16;
        long r4 = TimeUnit.MILLISECONDS.toSeconds(this.mediaPlayer.getCurrentPosition());
        pq r0 = this.vastAd.p1();
        if (r0 == null) goto L9;
        Uri r1 = r0.c();
    L10:
        Uri r6 = r1;
        if (t.a() == false) goto L13;
        this.logger.a("AppLovinVastMediaView", "Firing " + r10.size() + " tracker(s): " + r10);
    L13:
        nq.a(r10, r4, r6, r11, this.sdk);
        return;
    L9:
        r1 = null;
        goto L10
    }

    private void maybeHandleOnAttachedToWindow() {
        if (this.initialOnAttachedToWindowHandled.compareAndSet(false, true) == true) goto L6;
        return;
    L6:
        if (this.industryIconImageView != null) goto L8;
    L10:
        this.startTimeMillis = SystemClock.elapsedRealtime();
        maybeFireTrackers(bq.d.a);
        maybeFireTrackers(bq.d.d, "creativeView");
        this.vastAd.getAdEventTracker().g();
        this.vastAd.setHasShown(true);
        this.sdk.i().trackImpression(this.vastAd);
        this.viewActivity = r.a(ar.b(this));
        this.sdk.e().a(this.lifecycleCallbacksAdapter);
        this.mediaPlayer.a(true);
        this.countdownManager.a("PROGRESS_TRACKING", TimeUnit.SECONDS.toMillis(1), new b(this));
        return;
    L8:
        if (this.vastAd.q1() == false) goto L10;
        maybeFireTrackers(bq.d.g);
        this.industryIconImageView.setVisibility(0);
        goto L10
    }

    private void maybeHandlePause() {
        if (this.automaticPauseHandled.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        maybeFireTrackers(bq.d.d, "pause");
        this.vastAd.getAdEventTracker().z();
        pauseVideo();
        populatePlayPauseImage(true);
        this.automaticResumeHandled.set(false);
    }

    private void maybeHandleResume() {
        if (this.automaticResumeHandled.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        maybeFireTrackers(bq.d.d, "resume");
        this.vastAd.getAdEventTracker().A();
        if (this.lastVideoPositionFromPauseMillis < 0) goto L12;
        if (t.a() == false) goto L10;
        this.logger.a("AppLovinVastMediaView", "Resuming video at position " + this.lastVideoPositionFromPauseMillis);
    L10:
        this.mediaPlayer.a(true);
        this.countdownManager.b();
        this.lastVideoPositionFromPauseMillis = -1;
    L14:
        populatePlayPauseImage(false);
        this.automaticPauseHandled.set(false);
        return;
    L12:
        if (t.a() == false) goto L14;
        this.logger.a("AppLovinVastMediaView", "Invalid last video position, isVideoPlaying=" + this.mediaPlayer.isPlaying());
        goto L14
    }

    private void pauseVideo() {
        if (t.a() == false) goto L5;
        this.logger.a("AppLovinVastMediaView", "Pausing video");
    L5:
        this.savedVideoPercentViewed = getVideoPercentViewed();
        this.lastVideoPositionFromPauseMillis = this.mediaPlayer.getCurrentPosition();
        this.mediaPlayer.a(false);
        this.countdownManager.c();
        if (t.a() == false) goto L9;
        this.logger.a("AppLovinVastMediaView", "Paused video at position " + this.lastVideoPositionFromPauseMillis + " ms");
        return;
    }

    private boolean populateMuteImage(boolean r5) {
        if (this.muteButtonImageView != null) goto L6;
        return false;
    L6:
        if (x3.f() == false) goto L15;
        Context r0 = getContext();
        if (r5 == false) goto L10;
        int r3 = R.drawable.applovin_ic_unmute_to_mute;
    L11:
        AnimatedVectorDrawable r1 = (AnimatedVectorDrawable) r0.getDrawable(r3);
        if (r1 == null) goto L15;
        this.muteButtonImageView.setImageDrawable(r1);
        r1.start();
        return true;
    L10:
        r3 = R.drawable.applovin_ic_mute_to_unmute;
    L15:
        if (r5 == false) goto L17;
        Uri r6 = this.vastAd.L();
    L18:
        if (r6 != null) goto L20;
        return false;
    L20:
        ImageViewUtils.setImageUri(this.muteButtonImageView, r6, this.sdk);
        return true;
    L17:
        r6 = this.vastAd.e0();
        goto L18
    }

    private void populatePlayPauseImage(boolean r2) {
        ImageView r0 = this.playPauseButtonImageView;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 == false) goto L7;
        int r3 = R.drawable.applovin_ic_play_icon;
    L8:
        r0.setImageResource(r3);
        return;
    L7:
        r3 = R.drawable.applovin_ic_pause_icon;
        goto L8
    }

    private void prepareMediaPlayer() {
        if (zp.a(oj.n1, this.sdk) == true) goto L5;
        checkCachedAdResourcesImmediately(!this.isVideoStream);
    L5:
        yh r0 = new yh.b(new u5(getContext(), yp.a(getContext(), "com.applovin.sdk"))).a(od.a(this.vastAd.s0()));
        this.mediaPlayer.a(!this.isVideoMuted ? 1 : 0);
        this.mediaPlayer.a(r0);
        this.mediaPlayer.b();
        this.mediaPlayer.a(false);
    }

    private void showMediaImageView() {
        if (this.imageView.getDrawable() != null) goto L5;
        return;
    L5:
        this.imageView.setVisibility(0);
        this.videoView.setVisibility(8);
        LinearLayout r0 = this.videoWidgetLinearLayout;
        if (r0 == null) goto L8;
        r0.setVisibility(8);
    L8:
        ImageView r1 = this.industryIconImageView;
        if (r1 == null) goto L12;
        r1.setVisibility(8);
        return;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinMediaView
    public void destroy() {
        finishVideo();
        ImageView r0 = this.industryIconImageView;
        if (r0 == null) goto L5;
        r0.setOnClickListener(null);
    L5:
        ImageView r1 = this.playPauseButtonImageView;
        if (r1 == null) goto L8;
        r1.setOnClickListener(null);
    L8:
        ImageView r2 = this.muteButtonImageView;
        if (r2 == null) goto L11;
        r2.setOnClickListener(null);
    L11:
        FrameLayout r3 = this.replayIconContainer;
        if (r3 == null) goto L14;
        r3.setOnClickListener(null);
    L14:
        this.videoView.setOnTouchListener(null);
        this.viewActivity = null;
        this.mediaPlayer.V();
        this.vastAd.getAdEventTracker().f();
        this.countdownManager.a();
        this.countdownHandler.removeCallbacksAndMessages(null);
        if (this.isVideoStream == false) goto L17;
        AppLovinCommunicator.getInstance(getContext()).unsubscribe(this, "video_caching_failed");
    L17:
        super.destroy();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "AppLovinVastMediaView";
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        maybeHandleOnAttachedToWindow();
        if (this.isVideoPausedByUser == true) goto L6;
        maybeHandleResume();
        return;
    }

    @Override // com.applovin.impl.zp.b
    public void onCachedResourcesChecked(boolean r1) {
        if (r1 == false) goto L4;
        return;
    L4:
        handleUnavailableCachedResources();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        maybeHandlePause();
        super.onDetachedFromWindow();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage r6) {
        if ("video_caching_failed".equals(r6.getTopic()) == true) goto L5;
        return;
    L5:
        Bundle r7 = r6.getMessageData();
        if (r7.getLong("ad_id") == this.vastAd.getAdIdNumber()) goto L8;
        return;
    L8:
        if (this.isVideoStream == false) goto L22;
        int r0 = r7.getInt("load_response_code");
        String r8 = r7.getString("load_exception_message");
        if (r8 != null) goto L16;
        if (r0 < 200) goto L16;
        if (r0 >= 300) goto L16;
        return;
    L16:
        if (this.videoWasCompleted == false) goto L18;
        return;
    L18:
        if (this.mediaPlayer.isPlaying() == true) goto L25;
        handleMediaError("Video cache error during stream. ResponseCode=" + r0 + ", exception=" + r8);
        return;
    L25:
        return;
    }
}
