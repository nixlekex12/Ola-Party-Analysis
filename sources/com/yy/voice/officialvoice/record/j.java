package com.yy.voice.officialvoice.record;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.voice.base.offlinevoice.VoiceChatInfo;
import com.yy.hiyo.voice.base.offlinevoice.VoicePlayState;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class j extends YYConstraintLayout implements com.yy.hiyo.voice.base.offlinevoice.g {

    @NotNull
    private final b d;

    @NotNull
    private final com.yy.voice.databinding.b f;

    @Nullable
    private VoiceChatInfo g;

    @Nullable
    private Animation h;

    @JvmOverloads
    public j(@NotNull Context r4, @NotNull b r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "iVoiceView");
        super(r4, null);
        this.d = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.voice.databinding.b r8 = com.yy.voice.databinding.b.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Voi…iewRoundBinding::inflate)");
        this.f = r8;
        setBackgroundResource(R.drawable.bg_round_voice_view);
        setOnClickListener(new h(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.voice.databinding.b.b(r9, this);
        goto L7
    }

    private final void B3() {
        this.f.b.setImageResource(R.drawable.round_voice_play);
    }

    private final void C3(VoicePlayState r2) {
        if (r2 != VoicePlayState.LOADING) goto L6;
        u3();
        return;
    L6:
        if (r2 != VoicePlayState.PLAYING) goto L9;
        v3();
        return;
    L9:
        if (r2 != VoicePlayState.PAUSE) goto L12;
    L10:
        B3();
        return;
    L12:
        if (r2 != VoicePlayState.COMPLETE) goto L16;
        setProgress(100);
    L14:
        y3();
        return;
    L16:
        if (r2 == VoicePlayState.NONE) goto L10;
        goto L10
    }

    public static /* synthetic */ void r3(j r0) {
        z3(r0);
    }

    public static /* synthetic */ void s3(j r0, View r1) {
        t3(r0, r1);
    }

    private final void setProgress(int r2) {
        this.f.c.setProgress(r2);
    }

    private static final void t3(j r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        VoiceChatInfo r2 = r0.g;
        if (r2 == null) goto L6;
        b r3 = r0.d;
        Intrinsics.e(r2);
        r3.i(r2);
        return;
    }

    private final void u3() {
        if (this.h != null) goto L5;
        Animation r0 = AnimationUtils.loadAnimation(getContext(), R.anim.rotate_anim);
        this.h = r0;
        Intrinsics.e(r0);
        r0.setInterpolator(new LinearInterpolator());
    L5:
        this.f.b.setImageResource(R.drawable.voice_loading);
        this.f.b.startAnimation(this.h);
    }

    private final void w3() {
        this.f.b.setImageResource(R.drawable.round_voice_pause);
    }

    private static final void z3(j r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.setProgress(0);
        r1.B3();
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.g
    public void X2(@NotNull VoiceChatInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        VoiceChatInfo r0 = this.g;
        if (r0 != null) goto L5;
    L6:
        VoiceChatInfo r1 = this.g;
        if (r1 == null) goto L9;
        Intrinsics.e(r1);
        com.yy.base.event.kvo.a.e(r1, this);
    L9:
        this.g = r2;
        Intrinsics.e(r2);
        com.yy.base.event.kvo.a.c(r2, this);
        return;
    L5:
        if (Intrinsics.c(r0, r2) == false) goto L6;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "progress_rate", sourceClass = VoiceChatInfo.class, thread = 1)
    public final void updatePlayProgress(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        Object r3 = r2.n(Float.valueOf(0.0f));
        Intrinsics.checkNotNullExpressionValue(r3, "event.caseNewValue(0f)");
        setProgress((int) (((Number) r3).floatValue() * 100));
    }

    @KvoMethodAnnotation(name = "state", sourceClass = VoiceChatInfo.class, thread = 1)
    public final void updateState(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        C3((VoicePlayState) r2.o());
    }

    public final void v3() {
        this.f.b.clearAnimation();
        w3();
    }

    public final void y3() {
        u.X(new i(this), 200);
        this.f.b.clearAnimation();
    }
}
