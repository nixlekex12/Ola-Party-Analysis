package com.yy.hiyo.channel.component.music.musicplayer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.i0;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.component.music.MusicHelper;
import com.yy.hiyo.channel.component.music.widget.VolumeSeekBar;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class a extends YYConstraintLayout implements com.yy.hiyo.channel.component.music.musicplayer.c, View.OnClickListener {
    private Context d;
    private com.yy.hiyo.channel.component.music.musicplayer.b f;
    private View g;
    private VolumeSeekBar h;
    private YYTextView i;
    private CommonStatusLayout j;
    private YYImageView k;
    private l l;
    private l.f m;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.music.musicplayer.a$a, reason: collision with other inner class name */
    class C1329a implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ a a;

        C1329a(a r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar r1, int r2, boolean r3) {
            if (a.r3(this.a) == null) goto L6;
            a.r3(this.a).setVolume(r2);
            return;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar r1) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar r1) {
        }
    }

    class b implements MusicHelper.c {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.music.MusicHelper.c
        public void a(List<MusicPlaylistDBBean> r5) {
            if (a.s3(this.a) == null) goto L5;
            a.s3(this.a).hideAllStatus();
        L5:
            View r0 = this.a.findViewById(R.id.layout_empty);
            View r1 = this.a.findViewById(R.id.layout_player);
            if (r5 != null) goto L8;
        L14:
            if (r0 == null) goto L16;
            r0.setVisibility(0);
        L16:
            if (r1 == null) goto L21;
            r1.setVisibility(8);
            return;
        L21:
            return;
        L8:
            if (r5.isEmpty() == true) goto L14;
            if (r0 == null) goto L12;
            r0.setVisibility(8);
        L12:
            if (r1 == null) goto L19;
            r1.setVisibility(0);
            return;
        }
    }

    class c implements h0 {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            a.r3(this.a).Ab();
        }
    }

    public a(@NonNull Context r1) {
        super(r1);
        this.d = r1;
        t3(null);
    }

    static /* synthetic */ com.yy.hiyo.channel.component.music.musicplayer.b r3(a r0) {
        return r0.f;
    }

    static /* synthetic */ CommonStatusLayout s3(a r0) {
        return r0.j;
    }

    private void u3() {
        this.j.showLoading();
        this.f.M4(new b(this));
    }

    @Override // com.yy.hiyo.channel.component.music.musicplayer.c
    public void V1() {
        u3();
    }

    @Override // com.yy.hiyo.channel.component.music.musicplayer.c
    public void a0(AbsChannelWindow r4) {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        if (this.l != null) goto L5;
        l r1 = new l(getContext());
        this.l = r1;
        r1.setShowAnim(r1.createBottomShowAnimation());
        l r2 = this.l;
        r2.setHideAnim(r2.createBottomHideAnimation());
        this.l.setListener(this.m);
    L5:
        this.l.setContent(getPanel(), r0);
        r4.getPanelLayer().xc(this.l, true);
    }

    @Override // com.yy.hiyo.channel.component.music.musicplayer.c
    public void c8(AbsChannelWindow r4, String r5) {
        r4.getDialogLinkManager().x(new i0.d().c(true).f(x0.k(R.string.stop_music)).g(x0.k(R.string.cancel)).e(x0.l(R.string.bgm_pause_tip, new Object[]{r5})).d(new c(this)).a());
    }

    public View getPanel() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.music.musicplayer.c
    public void n7(AbsChannelWindow r3) {
        if (this.l == null) goto L6;
        r3.getPanelLayer().jc(this.l, true);
        this.l = null;
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (this.f != null) goto L5;
        return;
    L5:
        int r3 = r2.getId();
        if (r3 != R.id.iv_play) goto L9;
        this.f.H();
        return;
    L9:
        if (r3 != R.id.iv_next) goto L12;
        this.f.w1();
        return;
    L12:
        if (r3 != R.id.iv_pre) goto L15;
        this.f.d6();
        return;
    L15:
        if (r3 != R.id.iv_playlist) goto L18;
        this.f.tc();
        return;
    L18:
        if (r3 != R.id.tv_add_music) goto L25;
        this.f.P0();
        return;
    }

    @Override // com.yy.hiyo.channel.component.music.musicplayer.c
    public void setMusicName(String r2) {
        this.i.setText(r2);
        this.i.setSelected(true);
    }

    @Override // com.yy.hiyo.channel.component.music.musicplayer.c
    public void setPanelListener(l.f r1) {
        this.m = r1;
    }

    @Override // com.yy.hiyo.channel.component.music.musicplayer.c
    public void setPlayView(boolean r2) {
        if (r2 == false) goto L4;
        YYImageView r3 = this.k;
        int r0 = R.drawable.music_player_pause;
    L5:
        r3.setImageResource(r0);
        return;
    L4:
        r3 = this.k;
        r0 = R.drawable.music_player_play;
        goto L5
    }

    public void setPresenter(com.yy.hiyo.channel.component.music.musicplayer.b r1) {
        this.f = r1;
        u3();
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.channel.component.music.musicplayer.b) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.music.musicplayer.c
    public void setVolume(int r2) {
        this.h.setProgress(r2);
    }

    public void t3(@Nullable AttributeSet r3) {
        View r4 = View.inflate(this.d, R.layout.layout_music_player_panel_channel, this);
        this.g = r4;
        VolumeSeekBar r5 = (VolumeSeekBar) r4.findViewById(R.id.seekbar_volume);
        this.h = r5;
        r5.setOnSeekBarChangeListener(new C1329a(this));
        this.j = (CommonStatusLayout) this.g.findViewById(R.id.layout_status);
        this.i = (YYTextView) this.g.findViewById(R.id.tv_name);
        this.k = (YYImageView) this.g.findViewById(R.id.iv_play);
        this.g.findViewById(R.id.iv_play).setOnClickListener(this);
        this.g.findViewById(R.id.iv_next).setOnClickListener(this);
        this.g.findViewById(R.id.iv_pre).setOnClickListener(this);
        this.g.findViewById(R.id.iv_playlist).setOnClickListener(this);
        this.g.findViewById(R.id.tv_add_music).setOnClickListener(this);
        this.g.findViewById(R.id.layout_status).setOnClickListener(this);
    }
}
