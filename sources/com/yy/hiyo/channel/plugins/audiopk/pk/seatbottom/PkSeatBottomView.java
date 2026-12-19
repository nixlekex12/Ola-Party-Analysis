package com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.m;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PkSeatBottomView extends YYConstraintLayout implements m {

    @NotNull
    private static final a g = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.audiopk.databinding.g d;

    @Nullable
    private com.yy.hiyo.channel.pk.b f;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ h a;
        final /* synthetic */ Ref$IntRef b;
        final /* synthetic */ int c;
        final /* synthetic */ PkSeatBottomView d;
        final /* synthetic */ Function2<Integer, Integer, Unit> f;
        final /* synthetic */ long g;

        /* JADX WARN: Multi-variable type inference failed */
        b(h r1, Ref$IntRef r2, int r3, PkSeatBottomView r4, Function2<? super Integer, ? super Integer, Unit> r5, long r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.a() == false) goto L5;
            return;
        L5:
            if (this.b.element <= this.c) goto L7;
            return;
        L7:
            if (this.d.getVisibility() != 0) goto L9;
            boolean r0 = true;
        L10:
            if (r0 == false) goto L15;
            this.f.invoke(Integer.valueOf(this.b.element), Integer.valueOf(this.c - this.b.element));
            this.d.postDelayed(this, this.g);
            this.b.element++;
            return;
        L15:
            return;
        L9:
            r0 = false;
            goto L10
        }
    }

    public static final class c implements com.yy.hiyo.channel.pk.e {
        final /* synthetic */ PkSeatBottomView a;

        c(PkSeatBottomView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.pk.e
        public void a(long r4) {
            YYTextView r0 = PkSeatBottomView.w3(this.a).g;
            StringBuilder r1 = new StringBuilder();
            r1.append(r4);
            r1.append('s');
            r0.setText(r1.toString());
            if (r4 != 0) goto L6;
            YYTextView r5 = PkSeatBottomView.w3(this.a).g;
            Intrinsics.checkNotNullExpressionValue(r5, "binding.pkStatusTipsTimer");
            k.E(r5);
            return;
        }
    }

    static {
        g = new a(null);
    }

    @JvmOverloads
    public PkSeatBottomView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PkSeatBottomView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.audiopk.databinding.g r8 = com.yy.hiyo.channel.plugins.audiopk.databinding.g.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…PkBottomBinding::inflate)");
        this.d = r8;
        YYTextView r9 = r8.h;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.punishText");
        k.H(r9);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = com.yy.hiyo.channel.plugins.audiopk.databinding.g.b(r10, this);
        goto L7
    }

    public /* synthetic */ PkSeatBottomView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void B3(PK_BOTTOM_INIT r7, final PkSeatBottomPresenter r8) {
        k.Y(this);
        YYTextView r0 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.pkStatusTipsTimer");
        k.E(r0);
        YYTextView r1 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.pkStatusTips");
        k.Y(r1);
        YYTextView r2 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.punishText");
        k.E(r2);
        if (r7.b() == false) goto L9;
        YYTextView r3 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.btnLeft");
        k.Y(r3);
        YYTextView r4 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.btnRight");
        k.Y(r4);
        if (r7.a() == false) goto L7;
        YYTextView r9 = this.d.f;
        int r5 = R.string.short_tips_audio_pk_bottom_invite_win;
    L8:
        r9.setText(r5);
        this.d.c.setText(R.string.btn_audio_pk_bottom_quit);
        this.d.c.setOnClickListener(new g(r8));
        this.d.d.setText(R.string.btn_audio_pk_bottom_invite);
        k.k(this.d.d, 0, new PkSeatBottomView$updateInitState$1$2(r8), 1, null);
        return;
    L7:
        r9 = this.d.f;
        r5 = R.string.short_tips_audio_pk_bottom_invite_lose;
        goto L8
    L9:
        YYTextView r10 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.btnLeft");
        k.E(r10);
        YYTextView r11 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.btnRight");
        k.E(r11);
        this.d.f.setText(R.string.short_tips_audio_pk_waiting_start_again);
    }

    private static final void C3(PkSeatBottomPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$this_with");
        r0.Cf(PkSeatBottomView$updateInitState$1$1$1.INSTANCE);
    }

    private final void D3(PK_BOTTOM_PUNISH r6) {
        k.Y(this);
        YYTextView r0 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.punishText");
        k.Y(r0);
        if (e0.i() == false) goto L5;
        YYTextView r1 = this.d.h;
        Drawable r2 = x0.e(R.drawable.audio_pk_punish_tips_bg);
        Intrinsics.checkNotNullExpressionValue(r2, "getDrawable(R.drawable.audio_pk_punish_tips_bg)");
        r1.setBackground(new com.yy.weight.drawable.c(r2));
    L6:
        YYTextView r3 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.btnLeft");
        k.E(r3);
        YYTextView r4 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.btnRight");
        k.E(r4);
        YYTextView r5 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.pkStatusTips");
        k.Y(r5);
        this.d.f.setText(r6.b());
        YYTextView r7 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.pkStatusTipsTimer");
        k.Y(r7);
        if (this.f != null) goto L10;
        this.f = new com.yy.hiyo.channel.pk.b(new c(this));
    L10:
        if (r6.a() <= SystemClock.elapsedRealtime()) goto L15;
        com.yy.hiyo.channel.pk.b r8 = this.f;
        if (r8 == null) goto L16;
        r8.h(r6.a());
        return;
    L16:
        return;
    L15:
        return;
    L5:
        this.d.h.setBackgroundResource(R.drawable.audio_pk_punish_tips_bg);
        goto L6
    }

    private final void J3(PK_BOTTOM_RECEIVE_INVITE r5, final PkSeatBottomPresenter r6) {
        k.Y(this);
        YYTextView r0 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.punishText");
        k.E(r0);
        this.d.f.setText(R.string.short_tips_audio_pk_bottom_receive);
        YYTextView r1 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.pkStatusTipsTimer");
        k.E(r1);
        YYTextView r2 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.btnLeft");
        k.Y(r2);
        YYTextView r3 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.btnRight");
        k.Y(r3);
        this.d.c.setText(R.string.btn_audio_pk_bottom_reject);
        this.d.c.setOnClickListener(new e(r6));
        this.d.d.setOnClickListener(new f(r6));
        stopBtnRightRepeat();
        final String r7 = x0.k(R.string.btn_audio_pk_bottom_accept);
        this.d.d.setTag(R.id.btnRight, y3(1000, r5.a(), new PkSeatBottomView$updateReceiveInviteState$1$3(this, r7)));
    }

    private static final void K3(PkSeatBottomPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$this_with");
        r0.Ef(PkSeatBottomView$updateReceiveInviteState$1$1$1.INSTANCE);
    }

    private static final void L3(PkSeatBottomPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$this_with");
        r0.rf(PkSeatBottomView$updateReceiveInviteState$1$2$1.INSTANCE);
    }

    private final void M3(PK_BOTTOM_WAITING_ACCEPT r5, final PkSeatBottomPresenter r6) {
        k.Y(this);
        YYTextView r0 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.punishText");
        k.E(r0);
        this.d.f.setText(R.string.short_tips_audio_pk_bottom_invited);
        YYTextView r1 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.pkStatusTipsTimer");
        k.E(r1);
        YYTextView r2 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.btnLeft");
        k.Y(r2);
        this.d.c.setText(R.string.btn_audio_pk_bottom_quit);
        this.d.c.setOnClickListener(new d(r6, this));
        stopBtnRightRepeat();
        YYTextView r7 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.btnRight");
        k.Y(r7);
        final String r8 = x0.k(R.string.btn_audio_pk_bottom_invite);
        this.d.d.setTag(R.id.btnRight, y3(1000, r5.a(), new PkSeatBottomView$updateWaitingAcceptState$1$2(this, r8)));
    }

    private static final void N3(PkSeatBottomPresenter r0, final PkSeatBottomView r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$this_with");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.Cf(new PkSeatBottomView$updateWaitingAcceptState$1$1$1(r1));
    }

    public static /* synthetic */ void r3(PkSeatBottomView r0, PkSeatBottomPresenter r1, com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.a r2) {
        z3(r0, r1, r2);
    }

    public static /* synthetic */ void s3(PkSeatBottomPresenter r0, PkSeatBottomView r1, View r2) {
        N3(r0, r1, r2);
    }

    private final void setBgTheme(com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r2) {
        this.d.b.setThemeBuilder(r2);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void stopBtnRightRepeat() {
        com.yy.base.logger.m.l("FTAPk.PkSeatBottom.View", "stopBtnRightRepeat", new Object[0]);
        Object r0 = this.d.d.getTag(R.id.btnRight);
        if ((r0 instanceof h) == false) goto L5;
        h r1 = (h) r0;
    L6:
        if (r1 == null) goto L8;
        r1.b(true);
    L8:
        com.yy.hiyo.channel.pk.b r2 = this.f;
        if (r2 == null) goto L12;
        r2.i();
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void t3(PkSeatBottomPresenter r0, View r1) {
        L3(r0, r1);
    }

    public static /* synthetic */ void u3(PkSeatBottomPresenter r0, View r1) {
        K3(r0, r1);
    }

    public static /* synthetic */ void v3(PkSeatBottomPresenter r0, View r1) {
        C3(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.audiopk.databinding.g w3(PkSeatBottomView r0) {
        return r0.d;
    }

    private final h y3(long r11, int r13, Function2<? super Integer, ? super Integer, Unit> r14) {
        Ref$IntRef r2 = new Ref$IntRef();
        h r8 = new h(false, 1, null);
        post(new b(r8, r2, r13, this, r14, r11));
        return r8;
    }

    private static final void z3(PkSeatBottomView r3, PkSeatBottomPresenter r4, com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.a r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$this_with");
        com.yy.base.logger.m.l("FTAPk.PkSeatBottom.View", "setViewModel pkState " + r5, new Object[0]);
        if ((r5 instanceof PK_BOTTOM_INIT) == false) goto L6;
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        r3.B3((PK_BOTTOM_INIT) r5, r4);
        return;
    L6:
        if ((r5 instanceof PK_BOTTOM_WAITING_ACCEPT) == false) goto L9;
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        r3.M3((PK_BOTTOM_WAITING_ACCEPT) r5, r4);
        return;
    L9:
        if ((r5 instanceof PK_BOTTOM_RECEIVE_INVITE) == false) goto L12;
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        r3.J3((PK_BOTTOM_RECEIVE_INVITE) r5, r4);
        return;
    L12:
        if ((r5 instanceof PK_BOTTOM_PUNISH) == false) goto L15;
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        r3.D3((PK_BOTTOM_PUNISH) r5);
        return;
    L15:
        if ((r5 instanceof PK_BOTTOM_GONE) == false) goto L22;
        k.E(r3);
        return;
    }

    public final void H3(long r4) {
        if (r4 <= 0) goto L8;
        com.yy.hiyo.channel.pk.b r0 = this.f;
        if (r0 == null) goto L9;
        r0.g(r4);
        return;
    L9:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @SuppressLint({"SetTextI18n"})
    public final void setViewModel(@NotNull final PkSeatBottomPresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "viewModel");
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.b r0 = com.yy.hiyo.channel.plugins.audiopk.widget.theme.b.a;
        int r1 = r0.j();
        com.yy.hiyo.pk.base.audio.bean.m r2 = r4.jf().getOwnTeam();
        if (r2 == null) goto L5;
        int r3 = r2.d();
    L6:
        setBgTheme(r0.D(r1, r3));
        r4.vf().j(r4.mo770getLifeCycleOwner(), new com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom.c(this, r4));
        r4.mo770getLifeCycleOwner().getLifecycle().a(this);
        return;
    L5:
        r3 = TeamTheme.TEAM_THEME_NONE.getValue();
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 == 0) goto L6;
        stopBtnRightRepeat();
        return;
    }
}
