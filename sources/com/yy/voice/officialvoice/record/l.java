package com.yy.voice.officialvoice.record;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ProgressBar;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.voice.base.offlinevoice.VoiceChatInfo;
import com.yy.hiyo.voice.base.offlinevoice.VoicePlayState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class l extends YYConstraintLayout implements com.yy.hiyo.voice.base.offlinevoice.g {
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private VoiceChatInfo d;
    private Animation f;
    private boolean g;

    @NotNull
    private final com.yy.voice.officialvoice.record.b h;
    private ProgressBar i;
    private YYImageView j;
    private YYTextView k;
    private YYView l;

    class a implements View.OnClickListener {
        final /* synthetic */ l a;

        a(l r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (l.r3(this.a) == null) goto L6;
            l.s3(this.a).i(l.r3(this.a));
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ l a;

        b(l r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            l.t3(this.a, 0);
            l.u3(this.a);
        }
    }

    static {
        int r0 = w0.d(114.0f);
        m = r0;
        int r1 = (int) (((double) a1.f().m()) * 0.7d);
        n = r1;
        o = r1 - r0;
    }

    public l(@Nullable Context r1, boolean r2, @NotNull com.yy.voice.officialvoice.record.b r3) {
        super(r1);
        this.g = r2;
        this.h = r3;
        v3();
    }

    private final void C3() {
        if (this.g == false) goto L5;
        YYImageView r0 = this.j;
        int r1 = R.drawable.voice_play_me;
    L6:
        r0.setImageResource(r1);
        return;
    L5:
        r0 = this.j;
        r1 = R.drawable.voice_play_other;
        goto L6
    }

    private final void D3(boolean r2) {
        this.i = (ProgressBar) findViewById(R.id.progressBar);
        this.j = (YYImageView) findViewById(R.id.btnOperator);
        this.k = (YYTextView) findViewById(R.id.timer);
        this.l = (YYView) findViewById(R.id.line);
        if (r2 == false) goto L5;
        this.i.setProgressDrawable(x0.e(R.drawable.voice_progress_bg_me));
        this.j.setImageResource(R.drawable.voice_play_me);
        this.k.setBackgroundResource(R.drawable.voice_time_bg_me);
        YYView r3 = this.l;
        String r0 = "#88FF9621";
    L6:
        r3.setBackgroundColor(com.yy.base.utils.i.e(r0));
        return;
    L5:
        this.i.setProgressDrawable(x0.e(R.drawable.voice_progress_bg_other));
        this.j.setImageResource(R.drawable.voice_play_other);
        this.k.setBackgroundResource(R.drawable.voice_time_bg_other);
        r3 = this.l;
        r0 = "#88888888";
        goto L6
    }

    private void H3(VoicePlayState r2) {
        if (r2 != VoicePlayState.LOADING) goto L6;
        w3();
        return;
    L6:
        if (r2 != VoicePlayState.PLAYING) goto L9;
        y3();
        return;
    L9:
        if (r2 != VoicePlayState.PAUSE) goto L12;
    L10:
        C3();
        return;
    L12:
        if (r2 != VoicePlayState.COMPLETE) goto L16;
        setProgress(100);
    L14:
        B3();
        return;
    L16:
        if (r2 == VoicePlayState.NONE) goto L10;
        goto L10
    }

    static /* synthetic */ VoiceChatInfo r3(l r0) {
        return r0.d;
    }

    static /* synthetic */ com.yy.voice.officialvoice.record.b s3(l r0) {
        return r0.h;
    }

    private final void setProgress(int r3) {
        if (r3 > 0) goto L4;
    L6:
        this.i.setProgress(r3);
        return;
    L4:
        if (Build.VERSION.SDK_INT < 24) goto L6;
        k.a(this.i, r3, true);
    }

    private final void setViewWidth(float r4) {
        int r0 = m;
        if (r4 < 60000.0f) goto L6;
        r0 = n;
    L8:
        ViewGroup.LayoutParams r5 = this.i.getLayoutParams();
        r5.width = r0;
        this.i.setLayoutParams(r5);
        return;
    L6:
        if (r4 <= 1000.0f) goto L8;
        r0 = (int) (r0 + ((r4 / 60000.0f) * o));
        goto L8
    }

    static /* synthetic */ void t3(l r0, int r1) {
        r0.setProgress(r1);
    }

    static /* synthetic */ void u3(l r0) {
        r0.C3();
    }

    private final void v3() {
        LayoutInflater.from(getContext()).inflate(R.layout.voice_chat_view_holder, this, true);
        D3(this.g);
        setOnClickListener(new a(this));
    }

    private final void w3() {
        if (this.f != null) goto L5;
        Animation r0 = AnimationUtils.loadAnimation(getContext(), R.anim.rotate_anim);
        this.f = r0;
        r0.setInterpolator(new LinearInterpolator());
    L5:
        this.j.setImageResource(R.drawable.voice_loading);
        this.j.startAnimation(this.f);
    }

    private final void z3() {
        if (this.g == false) goto L5;
        YYImageView r0 = this.j;
        int r1 = R.drawable.voice_pause_me;
    L6:
        r0.setImageResource(r1);
        return;
    L5:
        r0 = this.j;
        r1 = R.drawable.voice_pause_other;
        goto L6
    }

    public final void B3() {
        u.X(new b(this), 200);
        this.j.clearAnimation();
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.g
    public void X2(@NotNull VoiceChatInfo r10) {
        VoiceChatInfo r0 = this.h.l();
        if (r0 == null) goto L8;
        if (r0 == r10) goto L8;
        if (p1.k(r0.getUrl(), r10.getUrl()) == false) goto L8;
        r10 = r0;
    L8:
        boolean r1 = r10.getMyself();
        if (this.g == r1) goto L11;
        this.g = r1;
        D3(r1);
    L11:
        long r2 = r10.getDuration() / 1000;
        this.k.setText(p1.o("%d:%02d", new Object[]{Long.valueOf(r2 / 60), Long.valueOf(r2 % 60)}));
        setViewWidth(r10.getDuration());
        VoiceChatInfo r3 = this.d;
        if (r3 == r10) goto L17;
        if (r3 == null) goto L15;
        com.yy.base.event.kvo.a.e(r3, this);
    L15:
        this.d = r10;
        com.yy.base.event.kvo.a.c(r10, this);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setMe(boolean r1) {
        this.g = r1;
    }

    @KvoMethodAnnotation(name = "progress", sourceClass = VoiceChatInfo.class, thread = 1)
    public final void updatePlayProgress(com.yy.base.event.kvo.b r5) {
        setProgress((int) ((((VoiceChatInfo) r5.t()).getProgress() * 100.0f) / ((VoiceChatInfo) r5.t()).getDuration()));
    }

    @KvoMethodAnnotation(name = "state", sourceClass = VoiceChatInfo.class, thread = 1)
    public final void updateState(com.yy.base.event.kvo.b r1) {
        H3((VoicePlayState) r1.o());
    }

    public final void y3() {
        this.j.clearAnimation();
        z3();
    }
}
