package com.yy.appbase.ui.widget.volume;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;

/* JADX INFO: loaded from: classes5.dex */
public class GameVolumeView extends YYFrameLayout {
    private Context a;
    private View b;
    private SeekBar c;
    private SeekBar d;
    private YYLinearLayout f;
    private YYLinearLayout g;
    private boolean h;
    private j i;

    class a implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ GameVolumeView a;

        a(GameVolumeView r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar r1, int r2, boolean r3) {
            m.o();
            com.yy.appbase.ui.widget.volume.a.c(r2, true);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar r1) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar r1) {
        }
    }

    class b implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ GameVolumeView a;

        b(GameVolumeView r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar r1, int r2, boolean r3) {
            m.o();
            com.yy.appbase.ui.widget.volume.a.b(r2);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar r1) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar r1) {
        }
    }

    class c implements Runnable {
        final /* synthetic */ GameVolumeView a;

        class a implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ c b;

            a(c r1, int r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (GameVolumeView.gc(this.b.a) != null) goto L5;
                return;
            L5:
                GameVolumeView.gc(this.b.a).setProgress(this.a);
            }
        }

        c(GameVolumeView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            u.W(new a(this, (com.yy.appbase.ui.widget.volume.a.g() * 100) / com.yy.appbase.ui.widget.volume.a.f()));
        }
    }

    class d implements Runnable {
        final /* synthetic */ GameVolumeView a;

        class a implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ d b;

            a(d r1, int r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (GameVolumeView.hc(this.b.a) != null) goto L5;
                return;
            L5:
                GameVolumeView.hc(this.b.a).setProgress(this.a);
            }
        }

        d(GameVolumeView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            u.W(new a(this, (com.yy.appbase.ui.widget.volume.a.i() * 100) / com.yy.appbase.ui.widget.volume.a.h()));
        }
    }

    public GameVolumeView(@NonNull Context r2) {
        this(r2, null);
    }

    public GameVolumeView(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public GameVolumeView(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.i = u.k();
        this.a = r1;
        View r4 = LayoutInflater.from(r1).inflate(R.layout.layout_pk_game_volume, this, true);
        this.b = r4;
        jc(r4);
        lc();
    }

    static /* synthetic */ SeekBar gc(GameVolumeView r0) {
        return r0.d;
    }

    static /* synthetic */ SeekBar hc(GameVolumeView r0) {
        return r0.c;
    }

    private void jc(View r2) {
        this.c = (SeekBar) r2.findViewById(R.id.ww_player_volume);
        this.d = (SeekBar) r2.findViewById(R.id.ww_game_volume);
        this.f = (YYLinearLayout) r2.findViewById(R.id.ll_game);
        this.g = (YYLinearLayout) r2.findViewById(R.id.ll_player);
    }

    private void lc() {
        this.c.setOnSeekBarChangeListener(new a(this));
        this.d.setOnSeekBarChangeListener(new b(this));
        qc();
    }

    private void mc() {
        this.i.execute(new c(this), 0);
    }

    private void pc() {
        this.i.execute(new d(this), 0);
    }

    private void qc() {
        mc();
        pc();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        com.yy.appbase.ui.widget.volume.a.j(this.d.getProgress(), this.c.getProgress());
        super.onDetachedFromWindow();
    }

    public void setDirection(boolean r1) {
        this.h = r1;
    }

    public void setGameVolume(boolean r2) {
        int r0 = this.d.getProgress();
        if (r2 == false) goto L5;
        int r1 = r0 + 10;
    L6:
        this.d.setProgress(r1);
        return;
    L5:
        r1 = r0 - 10;
        goto L6
    }

    public void setPlayerVolume(boolean r2) {
        int r0 = this.c.getProgress();
        if (r2 == false) goto L5;
        int r1 = r0 + 10;
    L6:
        this.c.setProgress(r1);
        return;
    L5:
        r1 = r0 - 10;
        goto L6
    }

    public void setType(int r4) {
        if (r4 != 0) goto L5;
        this.g.setVisibility(8);
    L12:
        this.f.setVisibility(0);
        setGameVolume(this.h);
        return;
    L5:
        if (r4 != 1) goto L7;
        this.g.setVisibility(0);
        this.f.setVisibility(8);
        setPlayerVolume(this.h);
        return;
    L7:
        if (r4 != 2) goto L15;
        this.g.setVisibility(0);
        goto L12
    }
}
