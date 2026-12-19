package com.yy.hiyo.channel.plugins.radio.bottomadd;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.i;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.plugins.radio.audioeffect.RadioSoundRawPlayer;
import com.yy.hiyo.channel.plugins.radio.databinding.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class c extends YYLinearLayout {

    @Nullable
    private l a;

    @NotNull
    private ArrayList<com.yy.hiyo.channel.plugins.radio.audioeffect.a> b;

    @Nullable
    private RadioSoundRawPlayer c;

    @NotNull
    private final e d;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[RadioSoundRawPlayer.AudioPlayState.values().length];
            r0[RadioSoundRawPlayer.AudioPlayState.AUDIO_PLAY_STOP.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[RadioSoundRawPlayer.AudioPlayState.AUDIO_PLAY_NONE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[RadioSoundRawPlayer.AudioPlayState.AUDIO_PLAY_COMPLETE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[RadioSoundRawPlayer.AudioPlayState.AUDIO_PLAY_ERROR.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    public static final class b extends l.f {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r1) {
            super.o9(r1);
            RadioSoundRawPlayer r2 = c.u(this.a);
            if (r2 == null) goto L5;
            r2.m();
        L5:
            RadioSoundRawPlayer r3 = c.u(this.a);
            if (r3 == null) goto L9;
            r3.k();
            return;
        }
    }

    public c(@Nullable Context r4) {
        super(r4);
        this.b = new ArrayList();
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        e r6 = e.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…ioEffectBinding::inflate)");
        this.d = r6;
        z();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = e.b(r7, this);
        goto L7
    }

    private final void A(List<? extends com.yy.hiyo.channel.plugins.radio.audioeffect.a> r7) {
        if (r.f(this.b) == false) goto L6;
        this.b.addAll(r7);
    L6:
        if (this.c != null) goto L9;
        this.c = new RadioSoundRawPlayer(new com.yy.hiyo.channel.plugins.radio.bottomadd.a(this));
    L9:
        if (this.d.b.getChildCount() != 0) goto L13;
        int r8 = 0;
        int r0 = this.b.size();
    L11:
        if (r8 >= r0) goto L15;
        com.yy.hiyo.channel.plugins.radio.audioeffect.c r1 = new com.yy.hiyo.channel.plugins.radio.audioeffect.c(getContext(), this.b.get(r8), this.c, "");
        r1.setIamgeSize(w0.d(40.0f));
        r1.setTextColor(Color.parseColor("#ccffffff"));
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-2, -2);
        r2.leftMargin = w0.d(19.0f);
        this.d.b.addView(r1, r2);
        r8 = r8 + 1;
        goto L11
    L15:
        return;
    }

    private static final void B(final c r1, final RadioSoundRawPlayer.AudioPlayState r2, final int r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        u.W(new com.yy.hiyo.channel.plugins.radio.bottomadd.b(r1, r3, r2));
    }

    private static final void C(c r4, int r5, RadioSoundRawPlayer.AudioPlayState r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.isAttachToWindow() == true) goto L5;
        return;
    L5:
        int r0 = 0;
        int r1 = r4.b.size();
    L6:
        if (r0 >= r1) goto L23;
        if (r4.b.get(r0).c != r5) goto L22;
        if (r6 != null) goto L11;
        int r2 = -1;
    L13:
        if (r2 != 1) goto L15;
    L21:
        View r3 = r4.d.b.getChildAt(r0);
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.audioeffect.RadioSoundItem");
        ((com.yy.hiyo.channel.plugins.radio.audioeffect.c) r3).W();
        goto L22
    L15:
        if (r2 == 2) goto L21;
        if (r2 == 3) goto L21;
        if (r2 == 4) goto L21;
    L11:
        r2 = a.a[r6.ordinal()];
    L22:
        r0 = r0 + 1;
        goto L6
    }

    public static /* synthetic */ void r(c r0, int r1, RadioSoundRawPlayer.AudioPlayState r2) {
        C(r0, r1, r2);
    }

    public static /* synthetic */ void s(c r0, RadioSoundRawPlayer.AudioPlayState r1, int r2) {
        B(r0, r1, r2);
    }

    public static final /* synthetic */ RadioSoundRawPlayer u(c r0) {
        return r0.c;
    }

    private final void z() {
        setBackgroundColor(i.e("#e8272735"));
    }

    public final void D(@Nullable AbsChannelWindow r4, @NotNull List<? extends com.yy.hiyo.channel.plugins.radio.audioeffect.a> r5) {
        Intrinsics.checkNotNullParameter(r5, "list");
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        if (this.a != null) goto L5;
        l r1 = new l(getContext());
        this.a = r1;
        Intrinsics.e(r1);
        l r2 = this.a;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.a;
        Intrinsics.e(r3);
        l r6 = this.a;
        Intrinsics.e(r6);
        r3.setHideAnim(r6.createBottomHideAnimation());
        l r7 = this.a;
        Intrinsics.e(r7);
        r7.setListener(new b(this));
    L5:
        l r8 = this.a;
        Intrinsics.e(r8);
        r8.setContent(this, r0);
        if (r4 == null) goto L10;
        e0 r9 = r4.getPanelLayer();
        if (r9 == null) goto L10;
        r9.xc(this.a, true);
    L10:
        A(r5);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
