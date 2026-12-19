package com.yy.hiyo.record.common.volume;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.record.data.MusicInfo;
import com.yy.hiyo.videoeffect.widget.InheritedSeekBar;
import com.yy.hiyo.videorecord.databinding.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a extends YYConstraintLayout {

    @NotNull
    private final MusicInfo d;

    @NotNull
    private final VolumePresenter f;

    @Nullable
    private l g;

    @NotNull
    private final f h;

    /* JADX INFO: renamed from: com.yy.hiyo.record.common.volume.a$a, reason: collision with other inner class name */
    public static final class C2267a implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ a a;

        C2267a(a r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@Nullable SeekBar r1, int r2, boolean r3) {
            if (r3 == false) goto L5;
            this.a.getMPresenter().bf(r2);
            return;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(@Nullable SeekBar r1) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(@Nullable SeekBar r1) {
        }
    }

    public static final class b implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@Nullable SeekBar r1, int r2, boolean r3) {
            if (r3 == false) goto L5;
            this.a.getMPresenter().af(r2);
            return;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(@Nullable SeekBar r1) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(@Nullable SeekBar r1) {
        }
    }

    public static final class c extends l.f {
        c() {
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r1) {
            super.o9(r1);
        }
    }

    public a(@NotNull Context r4, @NotNull MusicInfo r5, @NotNull VolumePresenter r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "musicInfo");
        Intrinsics.checkNotNullParameter(r6, "mPresenter");
        super(r4);
        this.d = r5;
        this.f = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        f r9 = f.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…umePanelBinding::inflate)");
        this.h = r9;
        r3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = f.b(r10, this);
        goto L7
    }

    private final void r3() {
        setBackgroundColor(x0.b(R.color.record_panel_bg));
        StringBuilder r0 = new StringBuilder();
        r0.append(this.d.getMBgmVolume());
        r0.append(' ');
        r0.append(this.d.getMVideoVolume());
        m.l("VolumePanel", r0.toString(), new Object[0]);
        if (Build.VERSION.SDK_INT > 22) goto L5;
        ViewGroup.LayoutParams r1 = this.h.f.getLayoutParams();
        r1.height = -2;
        this.h.f.setLayoutParams(r1);
        ViewGroup.LayoutParams r2 = this.h.c.getLayoutParams();
        r2.height = -2;
        this.h.c.setLayoutParams(r2);
    L5:
        float r3 = 100;
        this.f.Ze((int) (this.d.getMVideoVolume() * r3), (int) (this.d.getMBgmVolume() * r3));
        this.h.f.setOnSeekBarChangeListener(new C2267a(this));
        this.h.f.setMax(100);
        InheritedSeekBar r4 = this.h.f;
        Integer r5 = this.f.Ye().f();
        Intrinsics.e(r5);
        r4.setProgress(r5.intValue());
        this.h.c.setOnSeekBarChangeListener(new b(this));
        this.h.c.setMax(100);
        InheritedSeekBar r6 = this.h.c;
        Integer r7 = this.f.Xe().f();
        Intrinsics.e(r7);
        r6.setProgress(r7.intValue());
    }

    @NotNull
    public final VolumePresenter getMPresenter() {
        return this.f;
    }

    @NotNull
    public final MusicInfo getMusicInfo() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void x(@NotNull DefaultWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "window");
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, w0.d(180.0f));
        r0.addRule(12);
        if (this.g != null) goto L5;
        l r1 = new l(getContext());
        this.g = r1;
        Intrinsics.e(r1);
        l r2 = this.g;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.g;
        Intrinsics.e(r3);
        l r5 = this.g;
        Intrinsics.e(r5);
        r3.setHideAnim(r5.createBottomHideAnimation());
        l r6 = this.g;
        Intrinsics.e(r6);
        r6.setListener(new c());
    L5:
        l r7 = this.g;
        Intrinsics.e(r7);
        r7.setContent(this, r0);
        r4.getPanelLayer().xc(this.g, true);
    }
}
