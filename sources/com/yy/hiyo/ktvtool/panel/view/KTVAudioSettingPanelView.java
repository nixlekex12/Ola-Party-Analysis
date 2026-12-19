package com.yy.hiyo.ktvtool.panel.view;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.base.bean.ktvaudioeffect.KtvAudioEffectData;
import com.yy.hiyo.channel.base.service.r0;
import com.yy.hiyo.ktvtool.yinxiao.KtvEffectDialog;
import com.yy.weight.SwitchButton;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import net.ihago.ktv.srv.popularity.PopLevelAwardConfig;
import net.ihago.ktv.srv.popularity.PopLevelInfo;
import net.ihago.ktv.srv.popularity.ToneQualityConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class KTVAudioSettingPanelView extends YYConstraintLayout implements View.OnClickListener, com.yy.hiyo.ktvtool.panel.view.a {

    @NotNull
    public static final a F = null;
    private static boolean G;

    @NotNull
    private final kotlin.j A;

    @NotNull
    private final kotlin.j B;

    @NotNull
    private RecyclerView.p C;

    @NotNull
    private final g D;

    @NotNull
    private final f E;

    @Nullable
    private final e0 d;

    @Nullable
    private com.yy.framework.core.ui.l f;

    @NotNull
    private final View g;

    @NotNull
    private View h;

    @NotNull
    private final SeekBar i;

    @NotNull
    private final SeekBar j;

    @NotNull
    private final YYTextView k;

    @NotNull
    private final YYTextView l;

    @NotNull
    private final YYTextView m;

    @NotNull
    private final ImageView n;

    @NotNull
    private final YYTextView o;

    @NotNull
    private final YYImageView p;
    private boolean q;

    @Nullable
    private b r;

    @NotNull
    private me.drakeet.multitype.f s;

    @NotNull
    private final YYTextView t;

    @NotNull
    private final YYTextView u;

    @NotNull
    private final YYRecyclerView v;

    @NotNull
    private final ViewGroup w;

    @NotNull
    private final View x;

    @NotNull
    private final View y;

    @NotNull
    private final SwitchButton z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(boolean r1) {
            KTVAudioSettingPanelView.w3(r1);
        }
    }

    public interface b {
        void a(@NotNull View r1);

        void b(@NotNull View r1);

        void c(boolean r1);

        void clickBack();

        void d(int r1);

        void e();

        void f(boolean r1);

        void g();

        void h();

        void i();
    }

    public static final class c extends RecyclerView.v {
        c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public boolean onInterceptTouchEvent(@NotNull RecyclerView r2, @NotNull MotionEvent r3) {
            Intrinsics.checkNotNullParameter(r2, "rv");
            Intrinsics.checkNotNullParameter(r3, "e");
            return true;
        }
    }

    public static final class d extends BaseItemBinder<com.yy.hiyo.ktvtool.audioeffect.a, com.yy.hiyo.ktvtool.audioeffect.b> {
        final /* synthetic */ KTVAudioSettingPanelView b;

        d(KTVAudioSettingPanelView r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(KTVAudioSettingPanelView r0, com.yy.hiyo.ktvtool.audioeffect.a r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(KTVAudioSettingPanelView r0, com.yy.hiyo.ktvtool.audioeffect.a r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            b r3 = KTVAudioSettingPanelView.t3(r0);
            if (r3 == null) goto L6;
            r3.d(r1.c());
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.ktvtool.audioeffect.b) r1, (com.yy.hiyo.ktvtool.audioeffect.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.ktvtool.audioeffect.a r2) {
            r((com.yy.hiyo.ktvtool.audioeffect.b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.ktvtool.audioeffect.b r3, @NotNull final com.yy.hiyo.ktvtool.audioeffect.a r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            final KTVAudioSettingPanelView r0 = this.b;
            r3.u(new i(r0, r4));
        }

        @NotNull
        protected com.yy.hiyo.ktvtool.audioeffect.b t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_ktv_audio_effect_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…ut_ktv_audio_effect_item)");
            return new com.yy.hiyo.ktvtool.audioeffect.b(r5);
        }
    }

    public static final class e extends RecyclerView.l {
        private final int a;

        e() {
            this.a = w0.d(10.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            if (com.yy.base.utils.e0.i() == false) goto L10;
            RecyclerView.Adapter r6 = r4.getAdapter();
            if (r6 != null) goto L7;
            return;
        L7:
            if (r4.getChildAdapterPosition(r3) == (r6.getItemCount() - 1)) goto L11;
        L12:
            r2.set(0, 0, this.a, 0);
            return;
        L11:
            int r7 = this.a;
            r2.set(r7, 0, r7, 0);
            return;
        L10:
            if (r4.getChildAdapterPosition(r3) != 0) goto L12;
            goto L11
        }
    }

    public static final class f implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ KTVAudioSettingPanelView a;

        f(KTVAudioSettingPanelView r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@NotNull SeekBar r1, int r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r1, "seekBar");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(@NotNull SeekBar r2) {
            Intrinsics.checkNotNullParameter(r2, "seekBar");
            if (KTVAudioSettingPanelView.t3(this.a) == null) goto L6;
            b r3 = KTVAudioSettingPanelView.t3(this.a);
            Intrinsics.e(r3);
            r3.c(false);
            return;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(@NotNull SeekBar r2) {
            Intrinsics.checkNotNullParameter(r2, "seekBar");
            int r3 = r2.getProgress();
            KTVAudioSettingPanelView.u3(this.a, r3);
            KTVAudioSettingPanelView.y3(this.a, r3);
        }
    }

    public static final class g implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ KTVAudioSettingPanelView a;

        g(KTVAudioSettingPanelView r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@NotNull SeekBar r1, int r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r1, "seekBar");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(@NotNull SeekBar r2) {
            Intrinsics.checkNotNullParameter(r2, "seekBar");
            if (KTVAudioSettingPanelView.t3(this.a) == null) goto L6;
            b r3 = KTVAudioSettingPanelView.t3(this.a);
            Intrinsics.e(r3);
            r3.c(true);
            return;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(@NotNull SeekBar r2) {
            Intrinsics.checkNotNullParameter(r2, "seekBar");
            int r3 = r2.getProgress();
            KTVAudioSettingPanelView.v3(this.a, r3);
            KTVAudioSettingPanelView.z3(this.a, r3);
        }
    }

    static {
        F = new a(null);
    }

    public KTVAudioSettingPanelView(@NotNull Context r2, @Nullable AttributeSet r3, @Nullable e0 r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.d = r4;
        this.s = new me.drakeet.multitype.f();
        this.A = kotlin.k.b(new KTVAudioSettingPanelView$mBinder$2(this));
        this.B = kotlin.k.b(KTVAudioSettingPanelView$audioEffectService$2.INSTANCE);
        this.C = new c();
        this.D = new g(this);
        this.E = new f(this);
        LayoutInflater.from(r2).inflate(R.layout.layout_ktv_audio_setting_panel_channel, this, true);
        View r5 = findViewById(R.id.layout_setting_singer);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.layout_setting_singer)");
        this.g = r5;
        View r6 = findViewById(R.id.sb_music);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.sb_music)");
        this.i = (SeekBar) r6;
        View r7 = findViewById(R.id.sb_voice);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.sb_voice)");
        this.j = (SeekBar) r7;
        View r8 = findViewById(R.id.iv_pause);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.iv_pause)");
        this.n = (ImageView) r8;
        View r9 = findViewById(R.id.tv_pause);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.tv_pause)");
        this.o = (YYTextView) r9;
        View r10 = findViewById(R.id.tv_voice);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.tv_voice)");
        this.k = (YYTextView) r10;
        View r11 = findViewById(R.id.tv_music);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.tv_music)");
        this.l = (YYTextView) r11;
        View r12 = findViewById(R.id.audio_effect_title);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.audio_effect_title)");
        this.m = (YYTextView) r12;
        View r13 = findViewById(R.id.layout_quality);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.layout_quality)");
        this.h = r13;
        View r14 = findViewById(R.id.tv_quality_value);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.tv_quality_value)");
        YYTextView r15 = (YYTextView) r14;
        this.t = r15;
        View r16 = findViewById(R.id.tv_quality_level);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById(R.id.tv_quality_level)");
        this.u = (YYTextView) r16;
        View r17 = findViewById(R.id.iv_quality_more);
        Intrinsics.checkNotNullExpressionValue(r17, "findViewById(R.id.iv_quality_more)");
        this.p = (YYImageView) r17;
        View r18 = findViewById(R.id.audio_effect_rv);
        Intrinsics.checkNotNullExpressionValue(r18, "findViewById(R.id.audio_effect_rv)");
        this.v = (YYRecyclerView) r18;
        View r19 = findViewById(R.id.layout_pause);
        Intrinsics.checkNotNullExpressionValue(r19, "findViewById(R.id.layout_pause)");
        ViewGroup r20 = (ViewGroup) r19;
        this.w = r20;
        View r21 = findViewById(R.id.quality_divider);
        Intrinsics.checkNotNullExpressionValue(r21, "findViewById(R.id.quality_divider)");
        this.x = r21;
        View r22 = findViewById(R.id.layout_in_ear);
        Intrinsics.checkNotNullExpressionValue(r22, "findViewById(R.id.layout_in_ear)");
        this.y = r22;
        View r23 = findViewById(R.id.sb_in_ear);
        Intrinsics.checkNotNullExpressionValue(r23, "findViewById(R.id.sb_in_ear)");
        SwitchButton r24 = (SwitchButton) r23;
        this.z = r24;
        r20.setOnClickListener(this);
        findViewById(R.id.layout_skip).setOnClickListener(this);
        findViewById(R.id.iv_back).setOnClickListener(this);
        this.h.setOnClickListener(this);
        this.h.setClickable(false);
        r24.setOnCheckedChangeListener(new h(this));
        if (com.yy.base.g.f == true) goto L5;
    L7:
        findViewById(R.id.iv_close).setOnClickListener(this);
        D3();
        String r25 = com.yy.hiyo.channel.cbase.e.b.getString("key_ktv_show_select_quality_string", null);
        if (TextUtils.isEmpty(r25) == true) goto L11;
        r15.setText(r25);
        return;
    L11:
        return;
    L5:
        if (d1.g("ktvyinxiaoswitch", false) == false) goto L7;
        findViewById(R.id.btn_yinxiao_setting).setVisibility(0);
        findViewById(R.id.btn_yinxiao_setting).setOnClickListener(this);
        goto L7
    }

    public KTVAudioSettingPanelView(@NotNull Context r2, @NotNull e0 r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "panelLayer");
        this(r2, null, r3);
    }

    private final void B3() {
        com.yy.base.logger.m.l("KTVAudioSettingPanelView", "bindObserver", new Object[0]);
        getMBinder().d(getAudioEffectService().a());
    }

    private final void D3() {
        com.yy.base.logger.m.l("KTVAudioSettingPanelView", "initEffectList", new Object[0]);
        this.s.y(getAudioEffectService().a().ktvAudioEffectList);
        this.s.w(com.yy.hiyo.ktvtool.audioeffect.a.class, new d(this));
        this.v.addItemDecoration(new e());
        LinearLayoutManager r1 = new LinearLayoutManager(getContext(), 0, false);
        this.v.setLayoutManager(r1);
        this.v.setAdapter(this.s);
    }

    private final void J3(int r4) {
        d1.w("key_ktv_music_progress" + com.yy.appbase.account.b.n(), r4);
        if (d1.e("key_ktv_voice_progress" + com.yy.appbase.account.b.n()) == true) goto L6;
        K3(60);
        return;
    }

    private final void K3(int r4) {
        d1.w("key_ktv_voice_progress" + com.yy.appbase.account.b.n(), r4);
        if (d1.e("key_ktv_music_progress" + com.yy.appbase.account.b.n()) == true) goto L6;
        J3(70);
        return;
    }

    private final void L3() {
        com.yy.base.logger.m.l("KTVAudioSettingPanelView", "unBindObserver", new Object[0]);
        getMBinder().a();
    }

    private final void N3(int r4) {
        com.yy.base.logger.m.l("KTVAudioSettingPanelView", "updateMusic", new Object[0]);
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L12;
        com.yy.mediaservice.x r1 = (com.yy.mediaservice.x) r0.U(com.yy.mediaservice.x.class);
        if (r1 == null) goto L13;
        com.yy.mediaservice.room.a r2 = r1.Ji();
        if (r2 == null) goto L14;
        com.yy.mediaservice.rtc.api.d r3 = r2.A();
        if (r3 == null) goto L15;
        r3.f(r4);
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    private final void O3() {
        this.i.setProgress(getMusicProgress());
    }

    private final void R3(int r4) {
        com.yy.base.logger.m.l("KTVAudioSettingPanelView", "updateVoice", new Object[0]);
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        com.yy.mediaservice.x r1 = (com.yy.mediaservice.x) r0.U(com.yy.mediaservice.x.class);
        if (r1 == null) goto L11;
        com.yy.mediaservice.room.a r2 = r1.Ji();
        if (r2 == null) goto L12;
        r2.setMicVolume(r4);
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void S3() {
        this.j.setProgress(getVoiceProgress());
    }

    private final r0 getAudioEffectService() {
        return (r0) this.B.getValue();
    }

    private final com.yy.base.event.kvo.helper.a getMBinder() {
        return (com.yy.base.event.kvo.helper.a) this.A.getValue();
    }

    private final int getMusicProgress() {
        return d1.l("key_ktv_music_progress" + com.yy.appbase.account.b.n(), 70);
    }

    private final int getVoiceProgress() {
        String r0 = "key_ktv_voice_progress" + com.yy.appbase.account.b.n();
        if (G == false) goto L5;
        int r1 = 50;
    L7:
        return d1.l(r0, r1);
    L5:
        r1 = 60;
        goto L7
    }

    public static /* synthetic */ void r3(KTVAudioSettingPanelView r0, SwitchButton r1, boolean r2, boolean r3) {
        s3(r0, r1, r2, r3);
    }

    private static final void s3(KTVAudioSettingPanelView r0, SwitchButton r1, boolean r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r3 == false) goto L8;
        b r4 = r0.r;
        if (r4 == null) goto L9;
        r4.f(r2);
        return;
    L9:
        return;
    }

    private final void setSettingPanelEnable(boolean r5) {
        this.j.setEnabled(r5);
        this.i.setEnabled(r5);
        SeekBar r0 = this.j;
        float r1 = 1.0f;
        if (r5 == false) goto L5;
        float r3 = 1.0f;
    L6:
        r0.setAlpha(r3);
        SeekBar r2 = this.i;
        if (r5 == false) goto L9;
        float r4 = 1.0f;
    L10:
        r2.setAlpha(r4);
        YYRecyclerView r6 = this.v;
        if (r5 == true) goto L14;
        r1 = 0.3f;
    L14:
        r6.setAlpha(r1);
        YYTextView r7 = this.k;
        int r8 = R.color.white;
        if (r5 == false) goto L17;
        int r9 = R.color.white;
    L18:
        r7.setTextColor(x0.b(r9));
        YYTextView r10 = this.l;
        if (r5 == false) goto L21;
        int r11 = R.color.white;
    L22:
        r10.setTextColor(x0.b(r11));
        YYTextView r12 = this.m;
        if (r5 == true) goto L26;
        r8 = R.color.color_white_30;
    L26:
        r12.setTextColor(x0.b(r8));
        this.v.removeOnItemTouchListener(this.C);
        if (r5 == true) goto L30;
        this.v.addOnItemTouchListener(this.C);
        return;
    L30:
        return;
    L21:
        r11 = R.color.color_white_30;
        goto L22
    L17:
        r9 = R.color.color_white_30;
        goto L18
    L9:
        r4 = 0.3f;
        goto L10
    L5:
        r3 = 0.3f;
        goto L6
    }

    public static final /* synthetic */ b t3(KTVAudioSettingPanelView r0) {
        return r0.r;
    }

    public static final /* synthetic */ void u3(KTVAudioSettingPanelView r0, int r1) {
        r0.J3(r1);
    }

    public static final /* synthetic */ void v3(KTVAudioSettingPanelView r0, int r1) {
        r0.K3(r1);
    }

    public static final /* synthetic */ void w3(boolean r0) {
        G = r0;
    }

    public static final /* synthetic */ void y3(KTVAudioSettingPanelView r0, int r1) {
        r0.N3(r1);
    }

    public static final /* synthetic */ void z3(KTVAudioSettingPanelView r0, int r1) {
        r0.R3(r1);
    }

    public final void C3(boolean r2, boolean r3) {
        F.a(r2);
        setSdkVolume(r3);
        S3();
        O3();
    }

    public void H3(boolean r5, boolean r6, boolean r7) {
        int r1 = 0;
        com.yy.base.logger.m.l("KTVAudioSettingPanelView", "onPanelViewShow hasPausePolicy:" + r5 + " isSinger:" + r6 + " isPause:" + r6, new Object[0]);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        if (this.f != null) goto L5;
        com.yy.framework.core.ui.l r2 = new com.yy.framework.core.ui.l(getContext());
        this.f = r2;
        Intrinsics.e(r2);
        com.yy.framework.core.ui.l r3 = this.f;
        Intrinsics.e(r3);
        r2.setShowAnim(r3.createBottomShowAnimation());
        com.yy.framework.core.ui.l r4 = this.f;
        Intrinsics.e(r4);
        com.yy.framework.core.ui.l r8 = this.f;
        Intrinsics.e(r8);
        r4.setHideAnim(r8.createBottomHideAnimation());
    L5:
        com.yy.framework.core.ui.l r9 = this.f;
        Intrinsics.e(r9);
        r9.setContent(this, r0);
        e0 r10 = this.d;
        if (r10 == null) goto L8;
        r10.xc(this.f, true);
    L8:
        this.q = r7;
        this.g.setVisibility(0);
        setSettingPanelEnable(r6);
        ViewGroup r11 = this.w;
        if (r5 == true) goto L12;
        r1 = 8;
    L12:
        r11.setVisibility(r1);
        this.j.setOnSeekBarChangeListener(this.D);
        this.i.setOnSeekBarChangeListener(this.E);
        O3();
        S3();
        P3(this.q);
        B3();
        getAudioEffectService().Ci();
        b r12 = this.r;
        if (r12 == null) goto L16;
        r12.h();
        return;
    }

    public final void M3(@Nullable com.yy.hiyo.ktvtool.base.bean.d r7, boolean r8) {
        com.yy.weight.extensions.k.Y(this.h);
        com.yy.weight.extensions.k.Y(this.x);
        if (r7 == null) goto L9;
        PopLevelAwardConfig r1 = r7.a();
        if (r1 == null) goto L9;
        List<ToneQualityConf> r2 = r1.tone_quality_list;
        if (r2 == null) goto L9;
        int r3 = r2.size();
    L11:
        if (r3 < 2) goto L14;
        if (r8 == false) goto L14;
        this.p.setVisibility(0);
        this.h.setClickable(true);
    L15:
        d0 r9 = d0.a;
        String r4 = x0.k(R.string.user_level_lv_prefix);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.user_level_lv_prefix)");
        String r5 = String.format(r4, Arrays.copyOf(new Object[]{0}, 1));
        Intrinsics.checkNotNullExpressionValue(r5, "format(format, *args)");
        if (r7 == null) goto L20;
        PopLevelInfo r10 = r7.b();
        if (r10 == null) goto L20;
        String r11 = x0.k(R.string.user_level_lv_prefix);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.user_level_lv_prefix)");
        r5 = String.format(r11, Arrays.copyOf(new Object[]{r10.level}, 1));
        Intrinsics.checkNotNullExpressionValue(r5, "format(format, *args)");
    L20:
        this.u.setText(r5);
        return;
    L14:
        this.h.setClickable(false);
        this.p.setVisibility(8);
    L9:
        r3 = 0;
        goto L11
    }

    public final void P3(boolean r3) {
        ImageView r0 = this.n;
        if (r3 == false) goto L5;
        int r1 = R.drawable.ico_ktv_panel_setting_resume;
    L6:
        r0.setImageResource(r1);
        YYTextView r2 = this.o;
        if (r3 == false) goto L9;
        int r4 = R.string.title_ktv_setting_resume;
    L10:
        r2.setText(x0.k(r4));
        return;
    L9:
        r4 = R.string.title_ktv_setting_pause;
        goto L10
    L5:
        r1 = R.drawable.ico_ktv_panel_setting_pause;
        goto L6
    }

    public final void Q3(@Nullable String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        this.t.setText(r2);
    }

    @KvoMethodAnnotation(name = "curaudioeffectenable", sourceClass = KtvAudioEffectData.class)
    public final void enableAudioEffect(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        if (r5.i() == false) goto L5;
        return;
    L5:
        Boolean r6 = (Boolean) r5.o();
        if (r6 == null) goto L21;
        int r1 = 0;
        com.yy.base.logger.m.l("KTVAudioSettingPanelView", "enable audio effect:" + r6.booleanValue(), new Object[0]);
        YYTextView r0 = this.m;
        if (r6.booleanValue() == false) goto L10;
        int r2 = 0;
    L11:
        r0.setVisibility(r2);
        YYRecyclerView r3 = this.v;
        if (r6.booleanValue() == true) goto L15;
        r1 = 8;
    L15:
        r3.setVisibility(r1);
        if (r6.booleanValue() == true) goto L22;
        b r7 = this.r;
        if (r7 == null) goto L23;
        r7.e();
        return;
    L23:
        return;
    L22:
        return;
    L10:
        r2 = 8;
        goto L11
    }

    @Nullable
    public Point getAvatarPoint() {
        return null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public boolean isShowing() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "v");
        int r0 = r3.getId();
        if (r0 != R.id.layout_pause) goto L8;
        b r1 = this.r;
        if (r1 == null) goto L31;
        Intrinsics.e(r1);
        r1.a(r3);
        return;
    L31:
        return;
    L8:
        if (r0 != R.id.layout_skip) goto L13;
        b r2 = this.r;
        if (r2 == null) goto L33;
        r2.b(r3);
        return;
    L33:
        return;
    L13:
        if (r0 != R.id.btn_yinxiao_setting) goto L16;
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        new KtvEffectDialog(r4).show();
        return;
    L16:
        if (r0 != R.id.iv_back) goto L21;
        b r5 = this.r;
        if (r5 == null) goto L36;
        r5.clickBack();
        return;
    L36:
        return;
    L21:
        if (r0 != R.id.iv_close) goto L26;
        b r6 = this.r;
        if (r6 == null) goto L38;
        r6.i();
        return;
    L38:
        return;
    L26:
        if (r0 != R.id.layout_quality) goto L40;
        b r7 = this.r;
        if (r7 == null) goto L41;
        r7.g();
        return;
    L41:
        return;
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public void q4(boolean r1) {
        this.q = r1;
    }

    public final void setInEarMode(boolean r2) {
        com.yy.weight.extensions.k.Y(this.y);
        this.z.setChecked(r2);
    }

    public final void setOnSettingPanelListener(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.r = r2;
    }

    public final void setSdkVolume(boolean r4) {
        com.yy.base.logger.m.l("KTVAudioSettingPanelView", "setSdkVolume", new Object[0]);
        int r0 = 50;
        if (r4 == false) goto L5;
        int r1 = getVoiceProgress();
    L6:
        R3(r1);
        if (r4 == false) goto L9;
        r0 = getMusicProgress();
    L9:
        N3(r0);
        return;
    L5:
        r1 = 50;
        goto L6
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public void t7() {
        com.yy.base.logger.m.l("KTVAudioSettingPanelView", "onPanelViewHide", new Object[0]);
        if (this.f == null) goto L5;
        e0 r0 = this.d;
        Intrinsics.e(r0);
        r0.jc(this.f, true);
        this.f = null;
    L5:
        this.j.setOnSeekBarChangeListener(null);
        this.i.setOnSeekBarChangeListener(null);
        this.j.setOnClickListener(null);
        this.i.setOnClickListener(null);
        L3();
    }

    @KvoMethodAnnotation(name = "ktvaudioeffect", sourceClass = KtvAudioEffectData.class)
    public final void updateAudioEffectList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == false) goto L6;
        return;
    L6:
        if (((com.yy.base.event.kvo.list.a) r2.o()) == null) goto L9;
        this.s.notifyDataSetChanged();
        return;
    }

    @KvoMethodAnnotation(name = "curaudioeffectselect", sourceClass = KtvAudioEffectData.class)
    public final void updateSelectAudioEffect(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        Integer r4 = (Integer) r3.o();
        if (r4 == null) goto L9;
        this.s.notifyDataSetChanged();
        com.yy.base.logger.m.l("KTVAudioSettingPanelView", "select effect id:" + r4.intValue(), new Object[0]);
        return;
    }
}
