package com.yy.hiyo.channel.plugins.radio.seat.view;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.h1;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.radio.audioeffect.RadioSoundRawPlayer;
import com.yy.hiyo.channel.plugins.radio.audioeffect.RadioSoundScrollView;
import com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.WaveView;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class RadioSeatView extends YYRelativeLayout implements com.yy.hiyo.channel.cbase.context.pagelifecycle.d {
    private com.yy.hiyo.channel.base.service.j A;
    private Animation B;
    private Animation C;
    private RelationInfo D;
    private com.yy.hiyo.channel.plugins.radio.seat.warpper.b E;
    private final com.yy.base.event.kvo.helper.a F;
    private YYTextView a;
    private View b;
    private View c;
    private View d;
    private View f;
    private View g;
    private View h;
    private RecycleImageView i;
    private RecycleImageView j;
    private YYImageView k;
    private YYImageView l;
    private WaveView m;
    private SVGAImageView n;
    private HeadFrameImageView o;
    private YYLinearLayout p;
    private RadioSoundScrollView q;
    private SeatItem r;
    private boolean s;
    private boolean t;
    private boolean u;
    private ObjectAnimator v;
    private ObjectAnimator w;
    private List<com.yy.hiyo.channel.plugins.radio.audioeffect.a> x;
    private RadioSoundRawPlayer y;
    private RadioSeatPresenter.f z;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[RadioSoundRawPlayer.AudioPlayState.values().length];
            a = r0;
            r0[RadioSoundRawPlayer.AudioPlayState.AUDIO_PLAY_STOP.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[RadioSoundRawPlayer.AudioPlayState.AUDIO_PLAY_NONE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[RadioSoundRawPlayer.AudioPlayState.AUDIO_PLAY_COMPLETE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[RadioSoundRawPlayer.AudioPlayState.AUDIO_PLAY_ERROR.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ RadioSeatView a;

        b(RadioSeatView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r8) {
            if (RadioSeatView.X(this.a) == false) goto L5;
            return;
        L5:
            if (RadioSeatView.Y(this.a) != null) goto L7;
            return;
        L7:
            if (RadioSeatView.h0(this.a) == null) goto L11;
            if (RadioSeatView.h0(this.a).isRunning() == false) goto L11;
            return;
        L11:
            if (RadioSeatView.Y(this.a).isFollow() == true) goto L26;
            RadioSeatView.i0(this.a, 7);
            LinkedHashMap r0 = new LinkedHashMap();
            r0.put("radio_model", "2");
            h1 r1 = (h1) RadioSeatView.j0(this.a).v().getExtra("from_recommend_info", null);
            String r2 = "token";
            if (r1 == null) goto L17;
            String r3 = r1.a();
        L15:
            r0.put(r2, r3);
        L21:
            com.yy.hiyo.channel.base.hiido.b.h(RadioSeatView.k0(this.a).c(), RadioSeatView.j0(this.a).e(), 7, r0);
            return;
        L17:
            if (RadioSeatView.k0(this.a).c() != RadioSeatView.j0(this.a).v().matchedUid) goto L21;
            if (r.e(RadioSeatView.k0(this.a).f()) == true) goto L21;
            r0.put("token", RadioSeatView.k0(this.a).g());
            r0.put("post_id", RadioSeatView.k0(this.a).f());
            r0.put("send_post_uid", "" + RadioSeatView.k0(this.a).c());
            r3 = RadioSeatView.k0(this.a).b();
            r2 = "post_pg_source";
            goto L15
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ RadioSeatView a;

        c(RadioSeatView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            RadioSeatView.n0(this.a).smoothScrollBy(RadioSeatView.m0(this.a).getWidth(), 0);
            com.yy.hiyo.channel.cbase.channelhiido.f.a.E0(RadioSeatView.j0(this.a).e());
        }
    }

    class d implements RadioSoundScrollView.a {
        final /* synthetic */ RadioSeatView a;

        d(RadioSeatView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.audioeffect.RadioSoundScrollView.a
        public void onScrollChange(View r1, int r2, int r3, int r4, int r5) {
            if ((RadioSeatView.n0(this.a).getScrollX() + RadioSeatView.n0(this.a).getWidth()) != RadioSeatView.m0(this.a).getWidth()) goto L5;
            View r6 = RadioSeatView.o0(this.a);
            int r7 = 4;
        L6:
            r6.setVisibility(r7);
            com.yy.hiyo.channel.cbase.channelhiido.f.a.E0(RadioSeatView.j0(this.a).e());
            return;
        L5:
            r6 = RadioSeatView.o0(this.a);
            r7 = 0;
            goto L6
        }
    }

    class e implements Animator.AnimatorListener {
        final /* synthetic */ RadioSeatView a;

        e(RadioSeatView r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r2) {
            RadioSeatView.p0(this.a).setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            RadioSeatView.p0(this.a).setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    class f implements RadioSoundRawPlayer.c {
        final /* synthetic */ RadioSeatView a;

        class a implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ RadioSoundRawPlayer.AudioPlayState b;
            final /* synthetic */ f c;

            a(f r1, int r2, RadioSoundRawPlayer.AudioPlayState r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c.a.isAttachToWindow() == true) goto L5;
                return;
            L5:
                int r0 = 0;
            L7:
                if (r0 >= RadioSeatView.Z(this.c.a).size()) goto L21;
                if (((com.yy.hiyo.channel.plugins.radio.audioeffect.a) RadioSeatView.Z(this.c.a).get(r0)).c != this.a) goto L20;
                int r1 = a.a[this.b.ordinal()];
                if (r1 != 1) goto L13;
            L19:
                ((com.yy.hiyo.channel.plugins.radio.audioeffect.c) RadioSeatView.m0(this.c.a).getChildAt(r0)).W();
                goto L20
            L13:
                if (r1 == 2) goto L19;
                if (r1 == 3) goto L19;
                if (r1 == 4) goto L19;
            L20:
                r0 = r0 + 1;
                goto L7
            }
        }

        f(RadioSeatView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.audioeffect.RadioSoundRawPlayer.c
        public void a(RadioSoundRawPlayer.AudioPlayState r2, int r3) {
            u.W(new a(this, r3, r2));
        }
    }

    class g implements Animation.AnimationListener {
        final /* synthetic */ RadioSeatView a;

        g(RadioSeatView r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            RadioSeatView.c0(this.a).setVisibility(4);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r2) {
            RadioSeatView.b0(this.a).setSelected(true);
        }
    }

    class h implements Animation.AnimationListener {
        final /* synthetic */ RadioSeatView a;

        h(RadioSeatView r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            RadioSeatView.d0(this.a).setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r2) {
            RadioSeatView.b0(this.a).setSelected(false);
        }
    }

    class i implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ RadioSeatView a;

        i(RadioSeatView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            if (this.a.isAttachToWindow() == true) goto L5;
            return;
        L5:
            if (RadioSeatView.f0(this.a) == false) goto L9;
            RadioSeatView.g0(this.a).A();
            return;
        }
    }

    class j implements Runnable {
        final /* synthetic */ RadioSeatView a;

        j(RadioSeatView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (RadioSeatView.c0(this.a).getVisibility() != 0) goto L12;
            int r0 = RadioSeatView.c0(this.a).getMeasuredHeight();
            if (r0 > 0) goto L7;
            return;
        L7:
            if (RadioSeatView.b0(this.a).getLayoutParams() != null) goto L9;
            return;
        L9:
            if ((RadioSeatView.b0(this.a).getLayoutParams() instanceof RelativeLayout.LayoutParams) == false) goto L15;
            RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) RadioSeatView.b0(this.a).getLayoutParams();
            r1.topMargin = r0 + w0.d(5.0f);
            return;
        L15:
            return;
        }
    }

    public RadioSeatView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.F = new com.yy.base.event.kvo.helper.a(this);
        init();
    }

    public RadioSeatView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.F = new com.yy.base.event.kvo.helper.a(this);
        init();
    }

    public RadioSeatView(Context r1, com.yy.hiyo.channel.plugins.radio.seat.warpper.b r2, RadioSeatPresenter.f r3, com.yy.hiyo.channel.base.service.j r4) {
        super(r1);
        this.F = new com.yy.base.event.kvo.helper.a(this);
        this.E = r2;
        this.z = r3;
        this.A = r4;
        init();
    }

    private /* synthetic */ void A0(View r5) {
        long r0 = this.E.c();
        if (r0 == com.yy.appbase.account.b.n()) goto L5;
    L9:
        RadioSeatPresenter.f r6 = this.z;
        if (r6 == null) goto L14;
        r6.a(r0);
        return;
    L14:
        return;
    L5:
        if (this.u == true) goto L9;
        RadioSeatPresenter.f r7 = this.z;
        if (r7 == null) goto L9;
        r7.b(1);
    }

    private void E0() {
        getSoundItemList();
        if (this.y != null) goto L6;
        this.y = new RadioSoundRawPlayer(new f(this));
    L6:
        if (this.p.getChildCount() != 0) goto L12;
        int r0 = 0;
    L9:
        if (r0 >= this.x.size()) goto L12;
        com.yy.hiyo.channel.plugins.radio.audioeffect.c r2 = new com.yy.hiyo.channel.plugins.radio.audioeffect.c(getContext(), this.x.get(r0), this.y, this.A.e());
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-2, -2);
        r3.leftMargin = w0.d(15.0f);
        this.p.addView(r2, r3);
        r0 = r0 + 1;
    L12:
        if (this.B != null) goto L15;
        Animation r1 = AnimationUtils.loadAnimation(getContext(), R.anim.anim_show_radio_sound_layout);
        this.B = r1;
        r1.setAnimationListener(new g(this));
    L15:
        if (this.d.getVisibility() == 0) goto L19;
        this.d.setVisibility(0);
        this.d.startAnimation(this.B);
        return;
    }

    private void F0() {
        if (this.w != null) goto L6;
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.b, "alpha", new float[]{1.0f, 0.0f});
        this.w = r0;
        r0.setDuration(700);
        this.w.addListener(new e(this));
    L6:
        if (this.w.isRunning() == true) goto L9;
        this.w.start();
        return;
    }

    private void J0() {
        this.h.post(new j(this));
    }

    public static /* synthetic */ Unit S(RadioSeatView r0, Long r1, String r2) {
        return r0.w0(r1, r2);
    }

    public static /* synthetic */ void T(RadioSeatView r0, View r1) {
        r0.A0(r1);
    }

    public static /* synthetic */ Unit U(RadioSeatView r0, RelationInfo r1) {
        return r0.v0(r1);
    }

    public static /* synthetic */ void V(RadioSeatView r0, View r1) {
        r0.x0(r1);
    }

    public static /* synthetic */ void W(RadioSeatView r0, View r1) {
        r0.z0(r1);
    }

    static /* synthetic */ boolean X(RadioSeatView r0) {
        return r0.s;
    }

    static /* synthetic */ RelationInfo Y(RadioSeatView r0) {
        return r0.D;
    }

    static /* synthetic */ List Z(RadioSeatView r0) {
        return r0.x;
    }

    static /* synthetic */ View b0(RadioSeatView r0) {
        return r0.c;
    }

    static /* synthetic */ View c0(RadioSeatView r0) {
        return r0.h;
    }

    static /* synthetic */ View d0(RadioSeatView r0) {
        return r0.d;
    }

    static /* synthetic */ boolean f0(RadioSeatView r0) {
        return r0.u;
    }

    static /* synthetic */ SVGAImageView g0(RadioSeatView r0) {
        return r0.n;
    }

    private void getSoundItemList() {
        if (this.x != null) goto L9;
        com.yy.hiyo.channel.plugins.radio.seat.warpper.b r0 = this.E;
        if (r0 == null) goto L10;
        this.x = r0.a();
        return;
    L10:
        return;
    }

    static /* synthetic */ ObjectAnimator h0(RadioSeatView r0) {
        return r0.w;
    }

    static /* synthetic */ void i0(RadioSeatView r0, int r1) {
        r0.r0(r1);
    }

    private void init() {
        this.s = false;
        this.t = false;
        this.u = false;
        View.inflate(getContext(), R.layout.layout_channel_radio_seat, this);
        this.b = findViewById(R.id.lcrlp_follow);
        this.a = (YYTextView) findViewById(R.id.lcrlp_nick);
        this.l = (YYImageView) findViewById(R.id.lcrlp_nick_icon);
        this.c = findViewById(R.id.lcrlp_sound);
        this.d = findViewById(R.id.lcrlp_sound_layout);
        this.f = findViewById(R.id.lcrlp_cover);
        this.g = findViewById(R.id.lcrlp_sound_more);
        this.i = (RecycleImageView) findViewById(R.id.lcrlp_follow_icon);
        this.j = (RecycleImageView) findViewById(R.id.lcrlp_tip_icon);
        this.m = (WaveView) findViewById(R.id.lcrlp_speak_anim);
        this.o = (HeadFrameImageView) findViewById(R.id.lcrlp_logo);
        this.p = (YYLinearLayout) findViewById(R.id.lcrlp_sound_list_layout);
        this.k = (YYImageView) findViewById(R.id.lcrlp_speak_silent);
        this.n = (SVGAImageView) findViewById(R.id.lcrlp_speak_wave);
        this.q = (RadioSoundScrollView) findViewById(R.id.lcrlp_sound_scroll);
        this.h = findViewById(R.id.lcrlp_bottom_layout);
        this.m.setDuration(4000);
        this.m.setStyle(Paint.Style.FILL);
        this.m.setMaxRadius(w0.d(40.0f));
        this.m.setInterpolator(new androidx.interpolator.view.animation.c());
        this.m.setInitialRadius(w0.d(37.0f));
        this.m.setColor(com.yy.base.utils.i.e("#31FFDB"));
        this.n.setScaleType(ImageView.ScaleType.FIT_XY);
        u0();
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j j0(RadioSeatView r0) {
        return r0.A;
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.radio.seat.warpper.b k0(RadioSeatView r0) {
        return r0.E;
    }

    static /* synthetic */ YYLinearLayout m0(RadioSeatView r0) {
        return r0.p;
    }

    static /* synthetic */ RadioSoundScrollView n0(RadioSeatView r0) {
        return r0.q;
    }

    static /* synthetic */ View o0(RadioSeatView r0) {
        return r0.g;
    }

    static /* synthetic */ View p0(RadioSeatView r0) {
        return r0.b;
    }

    private void q0() {
        RadioSoundRawPlayer r0 = this.y;
        if (r0 == null) goto L5;
        r0.m();
    L5:
        this.h.setVisibility(0);
        if (this.C != null) goto L9;
        Animation r1 = AnimationUtils.loadAnimation(getContext(), R.anim.anim_dismiss_radio_sound_layout);
        this.C = r1;
        r1.setAnimationListener(new h(this));
    L9:
        if (this.d.getVisibility() == 8) goto L11;
        this.d.startAnimation(this.C);
    L11:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.B(this.A.e());
    }

    private void r0(int r8) {
        if (this.s == false) goto L5;
        return;
    L5:
        this.s = true;
        this.i.setBackgroundResource(R.drawable.icon_radio_following);
        if (this.v != null) goto L8;
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.i, "rotation", new float[]{360.0f});
        this.v = r0;
        r0.setRepeatCount(-1);
    L8:
        this.v.start();
        if (this.D == null) goto L12;
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).Bd(this.D.getUid(), com.yy.hiyo.relation.base.follow.c.a.b(r8 + ""), new com.yy.hiyo.channel.plugins.radio.seat.view.g(this), new com.yy.hiyo.channel.plugins.radio.seat.view.h(this));
        return;
    }

    private void t0(boolean r3) {
        this.s = false;
        if (r3 == false) goto L10;
        if (this.v != null) goto L7;
        return;
    L7:
        if (isAttachToWindow() == false) goto L16;
        this.v.end();
        this.i.setBackgroundResource(R.drawable.icon_radio_follow);
        F0();
        return;
    L16:
        return;
    L10:
        if (this.v != null) goto L12;
        return;
    L12:
        if (isAttachToWindow() == false) goto L19;
        this.v.end();
        this.i.setBackgroundResource(R.drawable.icon_radio_follow);
        return;
    }

    private void u0() {
        this.b.setOnClickListener(new b(this));
        this.c.setOnClickListener(new com.yy.hiyo.channel.plugins.radio.seat.view.d(this));
        this.o.setOnClickListener(new com.yy.hiyo.channel.plugins.radio.seat.view.e(this));
        this.f.setOnClickListener(new com.yy.hiyo.channel.plugins.radio.seat.view.f(this));
        this.g.setOnClickListener(new c(this));
        this.q.setOnSoundScrollChangeListenerr(new d(this));
    }

    private /* synthetic */ Unit v0(RelationInfo r1) {
        t0(true);
        return Unit.a;
    }

    private /* synthetic */ Unit w0(Long r1, String r2) {
        t0(false);
        return Unit.a;
    }

    private /* synthetic */ void x0(View r1) {
        if (this.d.getVisibility() == 0) goto L5;
        E0();
        return;
    L5:
        q0();
    }

    private /* synthetic */ void z0(View r5) {
        long r0 = this.E.c();
        if (r0 == com.yy.appbase.account.b.n()) goto L5;
    L9:
        RadioSeatPresenter.f r6 = this.z;
        if (r6 == null) goto L14;
        r6.a(r0);
        return;
    L14:
        return;
    L5:
        if (this.u == true) goto L9;
        RadioSeatPresenter.f r7 = this.z;
        if (r7 == null) goto L9;
        r7.b(1);
    }

    public void B0(@Nullable String r3, long r4, int r6) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.o.setTag(Long.valueOf(r4));
        if (r3.equals(this.o.getTag(R.id.lcrlp_logo)) == false) goto L7;
        return;
    L7:
        int r5 = com.yy.appbase.ui.utils.b.a(r6);
        com.yy.base.imageloader.g.s0(this.o.getCircleImageView(), r3 + x1.s(75)).q(x0.e(r5)).h(r5).m();
        this.o.setTag(R.id.lcrlp_logo, r3);
        com.yy.weight.press.c.c(this.o.getCircleImageView(), 1.0f);
    }

    public void G0() {
        if (isAttachToWindow() == true) goto L5;
        return;
    L5:
        if (this.u == true) goto L7;
        return;
    L7:
        if (this.t == true) goto L13;
        this.t = true;
        this.m.o();
        this.o.getCircleImageView().setBorderColor(com.yy.base.utils.i.e("#38B95F"));
        return;
    }

    public void H0() {
        if (isAttachToWindow() == true) goto L5;
        return;
    L5:
        if (this.u == true) goto L7;
        return;
    L7:
        if (this.t == false) goto L13;
        this.t = false;
        this.o.getCircleImageView().setBorderColor(R.color.transparent);
        return;
    }

    public void I0(SeatItem r8) {
        this.r = r8;
        if (r8 != null) goto L5;
    L27:
        this.u = false;
        this.j.setImageResource(R.drawable.icon_radio_owner_not_in);
        this.j.setVisibility(0);
        this.f.setVisibility(0);
        this.k.setVisibility(0);
        this.k.setImageResource(R.drawable.bg_radio_owner_leave);
        this.n.I();
        this.a.setText(R.string.tips_channel_radio_owner_not_in);
        this.l.setVisibility(8);
        this.b.setVisibility(8);
        q0();
        this.c.setVisibility(8);
        this.F.a();
        return;
    L5:
        if (r8.uid == 0) goto L27;
        this.u = true;
        this.f.setVisibility(8);
        this.a.setText(r8.userInfo.nick);
        this.l.setVisibility(0);
        if (this.A.t3().I8(r8.uid) == false) goto L10;
        YYImageView r2 = this.l;
        int r3 = R.drawable.icon_seat_host;
    L11:
        r2.setImageResource(r3);
        if (r8.isMe() == true) goto L14;
        q0();
        this.c.setVisibility(8);
        this.F.a();
        RelationInfo r4 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).zE(r8.uid);
        this.D = r4;
        this.F.d(r4);
    L22:
        if (r8.isMicOpen() == true) goto L24;
        this.j.setImageResource(R.drawable.icon_voiceoff);
        this.j.setVisibility(0);
        this.n.I();
        this.k.setVisibility(0);
        this.k.setImageResource(R.drawable.bg_radio_wave_owner_in);
        return;
    L24:
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        if (this.n.m() == true) goto L30;
        DyResLoader.a.k(this.n, com.yy.hiyo.channel.plugins.radio.a.c, new i(this));
        return;
    L30:
        return;
    L14:
        if (r8.isMicOpen() == false) goto L16;
        this.c.setVisibility(0);
    L17:
        this.b.setVisibility(8);
        if (this.D == null) goto L22;
        this.F.a();
        goto L22
    L16:
        q0();
        goto L17
    L10:
        r2 = this.l;
        r3 = R.drawable.icon_room_host;
        goto L11
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        setVisibility(8);
    }

    public View getLogoView() {
        return this.o;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        SeatItem r0 = this.r;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isMe() == true) goto L9;
        this.F.a();
        RelationInfo r1 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).zE(this.r.uid);
        this.D = r1;
        this.F.d(r1);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q0();
        RadioSoundRawPlayer r0 = this.y;
        if (r0 == null) goto L5;
        r0.k();
        this.y = null;
    L5:
        this.p.removeAllViews();
        H0();
        ObjectAnimator r1 = this.v;
        if (r1 == null) goto L8;
        r1.end();
        this.v = null;
    L8:
        this.F.a();
    }

    public void setAvatarFrame(@Nullable String r3) {
        if (isAttachToWindow() == true) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r3) == false) goto L8;
        this.o.setHeadFrame(null);
    L9:
        J0();
        return;
    L8:
        this.o.setFrameWidthAndHeight(w0.d(70.0f));
        this.o.Fc(r3, 0.9f);
        goto L9
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public void updateFollowStatus(com.yy.base.event.kvo.b r2) {
        this.D = (RelationInfo) r2.t();
        if (isAttachToWindow() == true) goto L5;
        return;
    L5:
        ObjectAnimator r3 = this.v;
        if (r3 == null) goto L8;
        r3.end();
    L8:
        this.i.setBackgroundResource(R.drawable.icon_radio_follow);
        if (this.D.isFollow() == true) goto L11;
        this.b.setVisibility(0);
        this.b.setAlpha(1.0f);
        return;
    L11:
        ObjectAnimator r4 = this.w;
        if (r4 == null) goto L16;
        if (r4.isRunning() == false) goto L16;
        return;
    L16:
        if (this.s == true) goto L21;
        this.b.setVisibility(8);
        return;
    }
}
