package com.yy.hiyo.record.videoedit.component;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.record.common.music.MusicPanelPresenter;
import com.yy.hiyo.record.common.music.b0;
import com.yy.hiyo.record.common.music.t;
import com.yy.hiyo.record.common.volume.VolumePresenter;
import com.yy.hiyo.record.data.MusicInfo;
import com.yy.hiyo.record.videoedit.viewmodel.VideoEditPresenter;
import com.yy.hiyo.record.videoedit.viewmodel.VideoEditUIComponentPresenter;
import com.yy.hiyo.record.videoedit.viewmodel.VideoPreviewPresenter;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class n extends com.yy.hiyo.record.videoedit.component.a {

    @NotNull
    public static final a m = null;

    @Nullable
    private YYImageView f;

    @Nullable
    private YYTextView g;

    @Nullable
    private YYTextView h;

    @Nullable
    private FrameLayout i;

    @Nullable
    private YYTextView j;

    @Nullable
    private ProgressBar k;

    @NotNull
    private String l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        m = new a(null);
    }

    public n() {
        this.l = "0";
    }

    public static /* synthetic */ void h(n r0, MusicInfo r1) {
        t(r0, r1);
    }

    public static /* synthetic */ void i(n r0, Integer r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void j(n r0, View r1) {
        q(r0, r1);
    }

    public static /* synthetic */ void k(n r0, View r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void l(n r0, View r1) {
        s(r0, r1);
    }

    public static /* synthetic */ void m(n r0, MusicInfo r1) {
        u(r0, r1);
    }

    public static /* synthetic */ void n(n r0, Integer r1) {
        w(r0, r1);
    }

    public static /* synthetic */ void o(n r0, Integer r1) {
        x(r0, r1);
    }

    private final void p() {
        FrameLayout r0 = this.i;
        Intrinsics.e(r0);
        r0.setVisibility(8);
        YYTextView r1 = this.h;
        Intrinsics.e(r1);
        r1.setVisibility(4);
        com.yy.hiyo.record.videoedit.viewmodel.b r2 = d();
        Intrinsics.e(r2);
        MusicInfo r3 = r2.getSelectMusicLiveData().f();
        boolean r4 = true;
        if (r3 != null) goto L5;
    L7:
        r4 = false;
    L8:
        YYTextView r5 = this.j;
        Intrinsics.e(r5);
        if (r4 == false) goto L11;
        r5.setVisibility(0);
        return;
    L11:
        r5.setVisibility(4);
        return;
    L5:
        if (r3.getMCanRecordAudio() != true) goto L7;
        goto L7
    }

    private static final void q(n r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.hiyo.record.videoedit.viewmodel.b r6 = r4.d();
        if (r6 == null) goto L11;
        DefaultWindow r7 = r6.getWindow();
        if (r7 == null) goto L13;
        com.yy.hiyo.mvp.base.h r0 = r4.c();
        Intrinsics.e(r0);
        MusicPanelPresenter r1 = (MusicPanelPresenter) r0.getPresenter(MusicPanelPresenter.class);
        com.yy.hiyo.mvp.base.h r2 = r4.c();
        Intrinsics.e(r2);
        new t(r2.getContext(), r1).x(r7);
        if (Intrinsics.c(r4.l, "6") == false) goto L12;
        com.yy.hiyo.videorecord.utils.b.a.b("group_music_pg_show", r.r(new Pair[]{new Pair("cur_page", "2")}));
        return;
    L12:
        return;
    L13:
        return;
    }

    private static final void r(n r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.hiyo.record.videoedit.viewmodel.b r7 = r5.d();
        if (r7 == null) goto L19;
        DefaultWindow r8 = r7.getWindow();
        if (r8 == null) goto L22;
        com.yy.hiyo.record.videoedit.viewmodel.b r0 = r5.d();
        if (r0 == null) goto L20;
        com.yy.appbase.safelivedata.a<MusicInfo> r1 = r0.getSelectMusicLiveData();
        if (r1 == null) goto L21;
        MusicInfo r2 = r1.f();
        if (r2 == null) goto L23;
        com.yy.hiyo.mvp.base.h r3 = r5.c();
        Intrinsics.e(r3);
        float r4 = ((VideoPreviewPresenter) r3.getPresenter(VideoPreviewPresenter.class)).df() / 1000.0f;
        if (r4 >= 0.01f) goto L17;
        r4 = 60.0f;
    L17:
        com.yy.hiyo.mvp.base.h r9 = r5.c();
        Intrinsics.e(r9);
        Context r10 = r9.getContext();
        com.yy.hiyo.record.videoedit.viewmodel.b r11 = r5.d();
        Intrinsics.e(r11);
        new com.yy.hiyo.record.common.music.clip.e(r10, r2, r11).K3(r4).L3(true).J3(r5.l).x(r8);
        return;
    L23:
        return;
    L21:
        return;
    L20:
        return;
    L22:
        return;
    }

    private static final void s(n r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.hiyo.record.videoedit.viewmodel.b r6 = r4.d();
        if (r6 == null) goto L16;
        DefaultWindow r7 = r6.getWindow();
        if (r7 == null) goto L19;
        com.yy.hiyo.record.videoedit.viewmodel.b r0 = r4.d();
        if (r0 == null) goto L17;
        com.yy.appbase.safelivedata.a<MusicInfo> r1 = r0.getSelectMusicLiveData();
        if (r1 == null) goto L18;
        MusicInfo r2 = r1.f();
        if (r2 == null) goto L20;
        StringBuilder r3 = new StringBuilder();
        r3.append(r2.getMBgmVolume());
        r3.append(' ');
        r3.append(r2.getMVideoVolume());
        com.yy.base.logger.m.l("MusicEntryComponent", r3.toString(), new Object[0]);
        com.yy.hiyo.mvp.base.h r8 = r4.c();
        Intrinsics.e(r8);
        Context r9 = r8.getContext();
        com.yy.hiyo.mvp.base.h r10 = r4.c();
        Intrinsics.e(r10);
        new com.yy.hiyo.record.common.volume.a(r9, r2, (VolumePresenter) r10.getPresenter(VolumePresenter.class)).x(r7);
        com.yy.hiyo.videorecord.utils.a.a.f("MTV_voice_control_btn_click");
        return;
    L20:
        return;
    L18:
        return;
    L17:
        return;
    L19:
        return;
    }

    private static final void t(n r5, MusicInfo r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.hiyo.mvp.base.h r0 = r5.c();
        Intrinsics.e(r0);
        if (((VideoEditUIComponentPresenter) r0.getPresenter(VideoEditUIComponentPresenter.class)).Ye() != 8) goto L6;
        r5.p();
        return;
    L6:
        r5.z(r6);
    }

    private static final void u(n r5, MusicInfo r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.hiyo.record.videoedit.viewmodel.b r0 = r5.d();
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        r0.setSelectMusicEntry(r6);
    L6:
        if (r6.isGetFromOutside() == false) goto L8;
        return;
    L8:
        com.yy.hiyo.mvp.base.h r1 = r5.c();
        Intrinsics.e(r1);
        float r2 = ((VideoPreviewPresenter) r1.getPresenter(VideoPreviewPresenter.class)).df() / 1000.0f;
        if (r2 >= 0.01f) goto L11;
        r2 = 60.0f;
    L11:
        com.yy.hiyo.record.videoedit.viewmodel.b r3 = r5.d();
        if (r3 == null) goto L18;
        DefaultWindow r4 = r3.getWindow();
        if (r4 == null) goto L19;
        com.yy.hiyo.mvp.base.h r7 = r5.c();
        Intrinsics.e(r7);
        Context r8 = r7.getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        com.yy.hiyo.record.videoedit.viewmodel.b r9 = r5.d();
        Intrinsics.e(r9);
        new com.yy.hiyo.record.common.music.clip.e(r8, r6, r9).K3(r2).L3(true).J3(r5.l).x(r4);
        return;
    L19:
        return;
    }

    private static final void v(n r2, Integer r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.record.videoedit.viewmodel.b r0 = r2.d();
        if (r0 == null) goto L7;
        com.yy.appbase.safelivedata.a<MusicInfo> r1 = r0.getSelectMusicLiveData();
        if (r1 == null) goto L7;
        MusicInfo r4 = r1.f();
    L8:
        if (r4 == null) goto L11;
        r4.setMVideoVolume(r3.intValue() / 100.0f);
        com.yy.hiyo.mvp.base.h r5 = r2.c();
        Intrinsics.e(r5);
        ((VideoEditPresenter) r5.getPresenter(VideoEditPresenter.class)).jf(r4);
        return;
    L11:
        return;
    L7:
        r4 = null;
        goto L8
    }

    private static final void w(n r2, Integer r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.record.videoedit.viewmodel.b r0 = r2.d();
        if (r0 == null) goto L7;
        com.yy.appbase.safelivedata.a<MusicInfo> r1 = r0.getSelectMusicLiveData();
        if (r1 == null) goto L7;
        MusicInfo r4 = r1.f();
    L8:
        if (r4 == null) goto L11;
        r4.setMBgmVolume(r3.intValue() / 100.0f);
        com.yy.hiyo.mvp.base.h r5 = r2.c();
        Intrinsics.e(r5);
        ((VideoEditPresenter) r5.getPresenter(VideoEditPresenter.class)).jf(r4);
        return;
    L11:
        return;
    L7:
        r4 = null;
        goto L8
    }

    private static final void x(n r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        if (r2.intValue() < 0) goto L9;
        ProgressBar r3 = r1.k;
        if (r3 == null) goto L10;
        r3.setProgress(r2.intValue());
        return;
    L10:
        return;
    }

    private final void z(MusicInfo r4) {
        if (r4 != null) goto L4;
        YYImageView r5 = this.f;
        Intrinsics.e(r5);
        r5.setImageResource(R.drawable.icon_music_entry);
        YYTextView r6 = this.g;
        Intrinsics.e(r6);
        r6.setText(x0.k(R.string.record_add_music));
        YYTextView r7 = this.h;
        Intrinsics.e(r7);
        int r0 = 4;
    L5:
        r7.setVisibility(r0);
        return;
    L4:
        YYImageView r1 = this.f;
        Intrinsics.e(r1);
        r1.setImageResource(R.drawable.icon_music_slected);
        YYTextView r2 = this.g;
        Intrinsics.e(r2);
        r2.setText(r4.getSongName() + '(' + r4.getArtistName() + ')');
        r7 = this.h;
        Intrinsics.e(r7);
        r0 = 0;
        goto L5
    }

    @Override // com.yy.hiyo.record.videoedit.component.a
    @NotNull
    public String a() {
        return "MusicEntryComponent";
    }

    @Override // com.yy.hiyo.record.videoedit.component.a
    public void e() {
        ViewGroup r0 = b();
        Intrinsics.e(r0);
        this.f = (YYImageView) r0.findViewById(R.id.bg_music_btn);
        ViewGroup r1 = b();
        Intrinsics.e(r1);
        this.g = (YYTextView) r1.findViewById(R.id.music_title);
        ViewGroup r2 = b();
        Intrinsics.e(r2);
        this.h = (YYTextView) r2.findViewById(R.id.mRecordMusicclip);
        ViewGroup r3 = b();
        Intrinsics.e(r3);
        this.i = (FrameLayout) r3.findViewById(R.id.music_entrylayout);
        ViewGroup r4 = b();
        Intrinsics.e(r4);
        this.j = (YYTextView) r4.findViewById(R.id.mRecordVolume);
        ViewGroup r5 = b();
        Intrinsics.e(r5);
        this.k = (ProgressBar) r5.findViewById(R.id.mPlayerProgress);
        FrameLayout r6 = this.i;
        if (r6 == null) goto L5;
        r6.setOnClickListener(new k(this));
    L5:
        YYTextView r7 = this.h;
        if (r7 == null) goto L8;
        r7.setOnClickListener(new l(this));
    L8:
        YYTextView r8 = this.j;
        if (r8 == null) goto L11;
        r8.setOnClickListener(new m(this));
    L11:
        b0.a.p();
        FrameLayout r9 = this.i;
        Intrinsics.e(r9);
        r9.setVisibility(8);
        com.yy.hiyo.mvp.base.h r10 = c();
        Intrinsics.e(r10);
        if (((VideoEditUIComponentPresenter) r10.getPresenter(VideoEditUIComponentPresenter.class)).Ye() != 8) goto L15;
        p();
        return;
    }

    @Override // com.yy.hiyo.record.videoedit.component.a
    public void f() {
        com.yy.hiyo.record.videoedit.viewmodel.b r0 = d();
        Intrinsics.e(r0);
        com.yy.appbase.safelivedata.a<MusicInfo> r1 = r0.getSelectMusicLiveData();
        com.yy.hiyo.mvp.base.h r2 = c();
        Intrinsics.e(r2);
        r1.j(r2, new f(this));
        com.yy.hiyo.record.videoedit.viewmodel.b r3 = d();
        Intrinsics.e(r3);
        z(r3.getSelectMusicLiveData().f());
        com.yy.hiyo.mvp.base.h r4 = c();
        Intrinsics.e(r4);
        com.yy.appbase.safelivedata.a<MusicInfo> r5 = ((MusicPanelPresenter) r4.getPresenter(MusicPanelPresenter.class)).Ye();
        com.yy.hiyo.mvp.base.h r6 = c();
        Intrinsics.e(r6);
        r5.j(r6, new g(this));
        com.yy.hiyo.mvp.base.h r7 = c();
        Intrinsics.e(r7);
        VolumePresenter r8 = (VolumePresenter) r7.getPresenter(VolumePresenter.class);
        androidx.lifecycle.t<Integer> r9 = r8.Ye();
        com.yy.hiyo.mvp.base.h r10 = c();
        Intrinsics.e(r10);
        r9.j(r10, new h(this));
        androidx.lifecycle.t<Integer> r11 = r8.Xe();
        com.yy.hiyo.mvp.base.h r12 = c();
        Intrinsics.e(r12);
        r11.j(r12, new i(this));
        com.yy.hiyo.mvp.base.h r13 = c();
        Intrinsics.e(r13);
        androidx.lifecycle.t<Integer> r14 = ((VideoEditPresenter) r13.getPresenter(VideoEditPresenter.class)).ef();
        com.yy.hiyo.mvp.base.h r15 = c();
        Intrinsics.e(r15);
        r14.j(r15, new j(this));
    }

    public final void y(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        this.l = r2;
    }
}
