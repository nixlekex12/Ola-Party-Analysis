package com.yy.hiyo.channel.component.voicefilter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.VoiceFilterConfig;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.bean.VoiceFilterData;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class g extends YYRelativeLayout {
    private com.yy.base.event.kvo.helper.a a;
    private RecyclerView b;
    private RecyclerView.Adapter<RecyclerView.a0> c;
    private CardView d;
    private YYTextView f;
    private VoiceFilterAnimItem g;
    private List<VoiceFilterConfig.VoiceFilterConfigData.VoiceFilterConfigItem> h;
    private VoiceFilterPresenter i;
    private boolean j;

    class a extends RecyclerView.Adapter<RecyclerView.a0> {
        final /* synthetic */ g i;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.voicefilter.g$a$a, reason: collision with other inner class name */
        class C1374a extends RecyclerView.a0 {
            final /* synthetic */ a b;

            C1374a(a r1, View r2) {
                this.b = r1;
                super(r2);
            }
        }

        a(g r1) {
            this.i = r1;
        }

        public static /* synthetic */ void r(a r0, int r1, int r2, int r3, int r4) {
            r0.s(r1, r2, r3, r4);
        }

        private /* synthetic */ void s(int r1, int r2, int r3, int r4) {
            g.W(this.i, r2, r3, r4);
            g.X(this.i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return g.V(this.i).size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.a0 r2, int r3) {
            ((com.yy.hiyo.channel.component.voicefilter.c) r2.itemView).d0(r3, (VoiceFilterConfig.VoiceFilterConfigData.VoiceFilterConfigItem) g.V(this.i).get(r3));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r3, int r4) {
            return new C1374a(this, new com.yy.hiyo.channel.component.voicefilter.c(this.i.getContext(), g.U(this.i), new f(this)));
        }
    }

    class b implements Animation.AnimationListener {
        final /* synthetic */ g a;

        class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                g.Y(this.a.a, false);
                g.U(this.a.a).lf();
            }
        }

        b(g r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r3) {
            u.X(new a(this), 300);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    class c implements Runnable {
        final /* synthetic */ g a;

        c(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.Z(this.a).d(g.U(this.a).getChannel().f3().a());
        }
    }

    class d implements Runnable {
        final /* synthetic */ g a;

        d(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.Z(this.a).a();
        }
    }

    public g(Context r1, VoiceFilterPresenter r2) {
        super(r1);
        this.a = new com.yy.base.event.kvo.helper.a(this);
        this.h = new ArrayList();
        this.j = false;
        this.i = r2;
        init();
    }

    public static /* synthetic */ void S(View r0) {
        d0(r0);
    }

    public static /* synthetic */ void T(g r0, View r1) {
        r0.f0(r1);
    }

    static /* synthetic */ VoiceFilterPresenter U(g r0) {
        return r0.i;
    }

    static /* synthetic */ List V(g r0) {
        return r0.h;
    }

    static /* synthetic */ void W(g r0, int r1, int r2, int r3) {
        r0.c0(r1, r2, r3);
    }

    static /* synthetic */ void X(g r0) {
        r0.g0();
    }

    static /* synthetic */ boolean Y(g r0, boolean r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ com.yy.base.event.kvo.helper.a Z(g r0) {
        return r0.a;
    }

    private void b0() {
        com.yy.base.thread.c.e(1, new c(this));
    }

    private void c0(int r5, int r6, int r7) {
        if (this.g.getParent() == null) goto L5;
        removeView(this.g);
    L5:
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, -2);
        int r1 = (getWidth() - (w0.d(10.0f) * 2)) / 4;
        r0.setMarginStart((w0.d(10.0f) + ((r7 % 4) * r1)) + ((r1 - w0.d(45.0f)) / 2));
        r0.topMargin = r6 - SystemUtils.m(getContext());
        addView(this.g, r0);
        VoiceFilterAnimItem r8 = this.g;
        VoiceFilterConfig.VoiceFilterConfigData.VoiceFilterConfigItem r9 = this.h.get(r7);
        if (e0.i() == false) goto L8;
        int r10 = ((BottomPresenter) this.i.getPresenter(BottomPresenter.class)).yg();
        int r2 = (getWidth() - w0.d(22.0f)) - r0.getMarginStart();
    L9:
        r8.U(r9, r10 - r2, (int) (((getHeight() * 0.95f) - r0.topMargin) - w0.d(25.0f)));
        return;
    L8:
        r10 = ((BottomPresenter) this.i.getPresenter(BottomPresenter.class)).yg() - w0.d(22.0f);
        r2 = r0.leftMargin;
        goto L9
    }

    private static /* synthetic */ void d0(View r0) {
    }

    private /* synthetic */ void f0(View r1) {
        g0();
    }

    private void g0() {
        if (this.j == false) goto L5;
        return;
    L5:
        this.j = true;
        AnimationSet r1 = new AnimationSet(true);
        ScaleAnimation r11 = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 0, ((BottomPresenter) this.i.getPresenter(BottomPresenter.class)).yg() - w0.d(10.0f), 1, 1.0f);
        r11.setDuration(400);
        r1.addAnimation(r11);
        r1.setFillAfter(true);
        r1.setInterpolator(l.mPopUpAnimInterpolator);
        r1.setAnimationListener(new b(this));
        this.d.startAnimation(r1);
    }

    private void h0() {
        com.yy.base.thread.c.e(1, new d(this));
    }

    private void init() {
        View.inflate(getContext(), R.layout.layout_channel_voice_filter_panel, this);
        this.b = (RecyclerView) findViewById(R.id.lcvfp_list);
        this.d = (CardView) findViewById(R.id.lcvfp_pannel);
        this.f = (YYTextView) findViewById(R.id.lcvpf_title);
        this.g = new VoiceFilterAnimItem(getContext());
        this.d.setOnClickListener(new com.yy.hiyo.channel.component.voicefilter.d());
        setOnClickListener(new e(this));
        this.b.setLayoutManager(new GridLayoutManager(getContext(), 4));
        a r0 = new a(this);
        this.c = r0;
        this.b.setAdapter(r0);
        b0();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        b0();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h0();
    }

    @KvoMethodAnnotation(name = "voiceFilterInfoList", sourceClass = VoiceFilterData.class)
    public void onListChanged(com.yy.base.event.kvo.b r2) {
        this.h = (List) r2.n(new ArrayList());
        this.c.notifyDataSetChanged();
    }

    @KvoMethodAnnotation(name = "currentChannelMode", sourceClass = VoiceFilterData.class, thread = 1)
    public void onModeChanged(com.yy.base.event.kvo.b r5) {
        if (isAttachToWindow() == true) goto L5;
        return;
    L5:
        ((Integer) r5.n(1)).intValue();
        this.d.setCardBackgroundColor(-1);
        this.d.setAlpha(1.0f);
        this.f.setTextColor(-6710887);
        this.f.setAlpha(1.0f);
    }
}
