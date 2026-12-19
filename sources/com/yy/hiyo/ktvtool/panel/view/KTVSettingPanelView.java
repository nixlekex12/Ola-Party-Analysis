package com.yy.hiyo.ktvtool.panel.view;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.ktvtool.yinxiao.KtvEffectDialog;

/* JADX INFO: loaded from: classes8.dex */
public class KTVSettingPanelView extends YYFrameLayout implements View.OnClickListener, com.yy.hiyo.ktvtool.panel.view.a {
    private static boolean q;
    private View a;
    private View b;
    private SeekBar c;
    private SeekBar d;
    private TextView f;
    private TextView g;
    private ImageView h;
    private ImageView i;
    private ImageView j;
    private YYTextView k;
    private int l;
    private boolean m;
    private d n;
    private boolean o;
    Runnable p;

    class a implements Runnable {
        final /* synthetic */ KTVSettingPanelView a;

        a(KTVSettingPanelView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (KTVSettingPanelView.gc(this.a) <= 0) goto L5;
            KTVSettingPanelView.hc(this.a);
            com.yy.base.taskexecutor.u.X(this, 1000);
            return;
        L5:
            if (KTVSettingPanelView.jc(this.a) == null) goto L10;
            KTVSettingPanelView.jc(this.a).d();
            return;
        }
    }

    class b implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ KTVSettingPanelView a;

        b(KTVSettingPanelView r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar r1, int r2, boolean r3) {
            KTVSettingPanelView.lc(this.a);
            KTVSettingPanelView.mc(this.a).setText(String.valueOf(r2));
            ConstraintLayout.LayoutParams r4 = new ConstraintLayout.LayoutParams((ConstraintLayout.LayoutParams) KTVSettingPanelView.mc(this.a).getLayoutParams());
            ((ViewGroup.MarginLayoutParams) r4).leftMargin = (int) (((r1.getThumb().getBounds().left + r1.getX()) - KTVSettingPanelView.mc(this.a).getWidth()) - w0.d(16.0f));
            KTVSettingPanelView.mc(this.a).setLayoutParams(r4);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar r2) {
            KTVSettingPanelView.mc(this.a).setVisibility(0);
            KTVSettingPanelView.lc(this.a);
            KTVSettingPanelView.jc(this.a).c(true);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar r3) {
            KTVSettingPanelView.mc(this.a).setVisibility(8);
            int r4 = r3.getProgress();
            KTVSettingPanelView.pc(this.a, r4);
            KTVSettingPanelView.qc(this.a, r4);
        }
    }

    class c implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ KTVSettingPanelView a;

        c(KTVSettingPanelView r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar r1, int r2, boolean r3) {
            KTVSettingPanelView.lc(this.a);
            KTVSettingPanelView.uc(this.a).setText(String.valueOf(r2));
            ConstraintLayout.LayoutParams r4 = new ConstraintLayout.LayoutParams((ConstraintLayout.LayoutParams) KTVSettingPanelView.uc(this.a).getLayoutParams());
            ((ViewGroup.MarginLayoutParams) r4).leftMargin = (int) (((r1.getThumb().getBounds().left + r1.getX()) - KTVSettingPanelView.uc(this.a).getWidth()) - w0.d(16.0f));
            KTVSettingPanelView.uc(this.a).setLayoutParams(r4);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar r2) {
            KTVSettingPanelView.uc(this.a).setVisibility(0);
            KTVSettingPanelView.lc(this.a);
            KTVSettingPanelView.jc(this.a).c(false);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar r3) {
            KTVSettingPanelView.uc(this.a).setVisibility(8);
            int r4 = r3.getProgress();
            KTVSettingPanelView.wc(this.a, r4);
            KTVSettingPanelView.xc(this.a, r4);
        }
    }

    public interface d {
        void a(View r1);

        void b(View r1);

        void c(boolean r1);

        void clickBack();

        void d();
    }

    static {
    }

    public KTVSettingPanelView(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.p = new a(this);
        LayoutInflater.from(r2).inflate(R.layout.layout_ktv_setting_panel_channel, this, true);
        this.a = findViewById(R.id.layout_setting_owner);
        this.b = findViewById(R.id.layout_setting_singer);
        this.c = (SeekBar) findViewById(R.id.sb_music);
        this.d = (SeekBar) findViewById(R.id.sb_voice);
        this.g = (TextView) findViewById(R.id.tv_voice_seekbar_number);
        this.f = (TextView) findViewById(R.id.tv_music_seekbar_number);
        this.h = (ImageView) findViewById(R.id.iv_pause);
        this.i = (ImageView) findViewById(R.id.iv_pause_owner);
        this.j = (ImageView) findViewById(R.id.iv_skip_owner);
        this.k = (YYTextView) findViewById(R.id.tv_pause);
        findViewById(R.id.layout_pause).setOnClickListener(this);
        findViewById(R.id.layout_skip).setOnClickListener(this);
        findViewById(R.id.iv_back).setOnClickListener(this);
        this.i.setOnClickListener(this);
        this.j.setOnClickListener(this);
        this.d.setOnSeekBarChangeListener(new b(this));
        this.c.setOnSeekBarChangeListener(new c(this));
        if (com.yy.base.g.f == true) goto L5;
        return;
    L5:
        if (d1.g("ktvyinxiaoswitch", false) == false) goto L9;
        findViewById(R.id.btn_yinxiao_setting).setVisibility(0);
        findViewById(R.id.btn_yinxiao_setting).setOnClickListener(this);
        return;
    }

    private void Bc() {
        this.l = 5;
    }

    private void Cc(int r4) {
        d1.w("key_ktv_music_progress" + com.yy.appbase.account.b.n(), r4);
        if (d1.e("key_ktv_voice_progress" + com.yy.appbase.account.b.n()) == true) goto L6;
        Ec(60);
        return;
    }

    private void Ec(int r4) {
        d1.w("key_ktv_voice_progress" + com.yy.appbase.account.b.n(), r4);
        if (d1.e("key_ktv_music_progress" + com.yy.appbase.account.b.n()) == true) goto L6;
        Cc(70);
        return;
    }

    private void Fc() {
        Bc();
        com.yy.base.taskexecutor.u.W(this.p);
    }

    private void Ic(int r4) {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class);
        if (r0 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 != null) goto L8;
        return;
    L8:
        String r2 = r1.e();
        if (r2 != null) goto L11;
        return;
    L11:
        com.yy.mediaservice.x r3 = (com.yy.mediaservice.x) ServiceManagerProxy.d().U(com.yy.mediaservice.x.class);
        if (r3 != null) goto L14;
        return;
    L14:
        com.yy.mediaservice.room.a r5 = r3.SE(r2, false);
        if (r5 != null) goto L17;
        return;
    L17:
        com.yy.mediaservice.rtc.api.d r6 = r5.A();
        if (r6 != null) goto L20;
        return;
    L20:
        r6.f(r4);
    }

    private void Jc() {
        this.c.setProgress(getMusicProgress());
    }

    private void Mc(int r4) {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class);
        if (r0 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 != null) goto L8;
        return;
    L8:
        String r2 = r1.e();
        if (r2 != null) goto L11;
        return;
    L11:
        com.yy.mediaservice.x r3 = (com.yy.mediaservice.x) ServiceManagerProxy.d().U(com.yy.mediaservice.x.class);
        if (r3 != null) goto L14;
        return;
    L14:
        com.yy.mediaservice.room.a r5 = r3.SE(r2, false);
        if (r5 != null) goto L17;
        return;
    L17:
        r5.setMicVolume(r4);
    }

    private void Nc() {
        this.d.setProgress(getVoiceProgress());
    }

    static /* synthetic */ int gc(KTVSettingPanelView r0) {
        return r0.l;
    }

    private int getMusicProgress() {
        return d1.l("key_ktv_music_progress" + com.yy.appbase.account.b.n(), 70);
    }

    private int getVoiceProgress() {
        String r0 = "key_ktv_voice_progress" + com.yy.appbase.account.b.n();
        if (q == false) goto L5;
        int r1 = 50;
    L7:
        return d1.l(r0, r1);
    L5:
        r1 = 60;
        goto L7
    }

    static /* synthetic */ int hc(KTVSettingPanelView r2) {
        int r0 = r2.l;
        r2.l = r0 - 1;
        return r0;
    }

    static /* synthetic */ d jc(KTVSettingPanelView r0) {
        return r0.n;
    }

    static /* synthetic */ void lc(KTVSettingPanelView r0) {
        r0.Bc();
    }

    static /* synthetic */ TextView mc(KTVSettingPanelView r0) {
        return r0.g;
    }

    static /* synthetic */ void pc(KTVSettingPanelView r0, int r1) {
        r0.Ec(r1);
    }

    static /* synthetic */ void qc(KTVSettingPanelView r0, int r1) {
        r0.Mc(r1);
    }

    public static void setHasHeadset(boolean r0) {
        q = r0;
    }

    static /* synthetic */ TextView uc(KTVSettingPanelView r0) {
        return r0.f;
    }

    static /* synthetic */ void wc(KTVSettingPanelView r0, int r1) {
        r0.Cc(r1);
    }

    static /* synthetic */ void xc(KTVSettingPanelView r0, int r1) {
        r0.Ic(r1);
    }

    public void Ac(boolean r3, boolean r4, boolean r5) {
        this.o = true;
        this.m = r5;
        int r6 = 0;
        if (r4 == false) goto L5;
        this.a.setVisibility(8);
        this.b.setVisibility(0);
    L13:
        Jc();
        Nc();
        Kc(this.m);
        Fc();
        return;
    L5:
        View r7 = this.a;
        if (r3 == false) goto L8;
        int r1 = 0;
    L9:
        r7.setVisibility(r1);
        View r8 = this.b;
        if (r3 == false) goto L12;
        r6 = 8;
    L12:
        r8.setVisibility(r6);
        goto L13
    L8:
        r1 = 8;
        goto L9
    }

    public void Kc(boolean r3) {
        ImageView r0 = this.h;
        if (r3 == false) goto L5;
        int r1 = R.drawable.ico_ktv_panel_setting_resume;
    L6:
        r0.setImageResource(r1);
        ImageView r2 = this.i;
        if (r3 == false) goto L9;
        int r4 = R.drawable.ico_ktv_owne_panel_setting_resume;
    L10:
        r2.setImageResource(r4);
        YYTextView r5 = this.k;
        if (r3 == false) goto L13;
        int r6 = R.string.title_ktv_setting_resume;
    L14:
        r5.setText(x0.k(r6));
        return;
    L13:
        r6 = R.string.title_ktv_setting_pause;
        goto L14
    L9:
        r4 = R.drawable.ico_ktv_owne_panel_setting_pause;
        goto L10
    L5:
        r1 = R.drawable.ico_ktv_panel_setting_pause;
        goto L6
    }

    public Point getAvatarPoint() {
        return null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public boolean isShowing() {
        return this.o;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        int r0 = r3.getId();
        if (r0 != R.id.layout_pause) goto L5;
    L23:
        Bc();
        d r1 = this.n;
        if (r1 == null) goto L33;
        r1.a(r3);
        return;
    L33:
        return;
    L5:
        if (r0 == R.id.iv_pause_owner) goto L23;
        if (r0 != R.id.layout_skip) goto L10;
    L20:
        Bc();
        d r2 = this.n;
        if (r2 == null) goto L31;
        r2.b(r3);
        return;
    L31:
        return;
    L10:
        if (r0 == R.id.iv_skip_owner) goto L20;
        if (r0 != R.id.btn_yinxiao_setting) goto L16;
        new KtvEffectDialog(getContext()).show();
        return;
    L16:
        if (r0 != R.id.iv_back) goto L28;
        Bc();
        d r4 = this.n;
        if (r4 == null) goto L29;
        r4.clickBack();
        return;
    L29:
        return;
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public void q4(boolean r1) {
        this.m = r1;
    }

    public void setOnSettingPanelListener(d r1) {
        this.n = r1;
    }

    public void setSdkVolume(boolean r3) {
        int r0 = 50;
        if (r3 == false) goto L5;
        int r1 = getVoiceProgress();
    L6:
        Mc(r1);
        if (r3 == false) goto L9;
        r0 = getMusicProgress();
    L9:
        Ic(r0);
        return;
    L5:
        r1 = 50;
        goto L6
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public void t7() {
        this.o = false;
        com.yy.base.taskexecutor.u.Z(this.p);
    }
}
