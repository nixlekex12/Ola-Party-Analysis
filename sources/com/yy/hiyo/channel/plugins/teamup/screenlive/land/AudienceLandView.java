package com.yy.hiyo.channel.plugins.teamup.screenlive.land;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.teamup.screenlive.land.swipe.KTVSwipeContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AudienceLandView extends YYConstraintLayout {

    @NotNull
    public static final a t = null;

    @Nullable
    private b d;

    @Nullable
    private ViewGroup f;

    @Nullable
    private YYFrameLayout g;

    @Nullable
    private YYImageView h;

    @Nullable
    private YYTextView i;

    @Nullable
    private RecycleImageView j;

    @Nullable
    private YYTextView k;

    @Nullable
    private YYConstraintLayout l;

    @Nullable
    private YYConstraintLayout m;

    @Nullable
    private RecycleImageView n;

    @Nullable
    private RecycleImageView o;

    @Nullable
    private KTVSwipeContainer p;

    @NotNull
    private final com.yy.hiyo.channel.plugins.teamup.screenlive.land.swipe.d q;

    @Nullable
    private AnchorGoneView r;
    private YYFrameLayout s;

    public static final enum MicState extends Enum<MicState> {
        private static final /* synthetic */ MicState[] $VALUES = null;
        public static final MicState BAND = null;
        public static final MicState CLOSE = null;
        public static final MicState GONE = null;
        public static final MicState OPEN = null;

        private static final /* synthetic */ MicState[] $values() {
            return new MicState[]{GONE, OPEN, CLOSE, BAND};
        }

        static {
            GONE = new MicState("GONE", 0);
            OPEN = new MicState("OPEN", 1);
            CLOSE = new MicState("CLOSE", 2);
            BAND = new MicState("BAND", 3);
            $VALUES = $values();
        }

        private MicState(String r1, int r2) {
            super(r1, r2);
        }

        public static MicState valueOf(String r1) {
            return (MicState) Enum.valueOf(MicState.class, r1);
        }

        public static MicState[] values() {
            return (MicState[]) $VALUES.clone();
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a();

        void b();

        void c();

        void d();
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[MicState.values().length];
            r0[MicState.CLOSE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[MicState.OPEN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[MicState.BAND.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[MicState.GONE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    static {
        t = new a(null);
    }

    public AudienceLandView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, null);
    }

    public AudienceLandView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public AudienceLandView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.q = new com.yy.hiyo.channel.plugins.teamup.screenlive.land.swipe.d();
        C3();
    }

    private final void C3() {
        View.inflate(getContext(), R.layout.team_up_screen_live_audience_land, this);
        this.h = (YYImageView) findViewById(R.id.iv_back);
        KTVSwipeContainer r0 = (KTVSwipeContainer) findViewById(R.id.swipe_container);
        this.p = r0;
        com.yy.hiyo.channel.plugins.teamup.screenlive.land.swipe.d r1 = this.q;
        Intrinsics.e(r0);
        r1.h(r0);
        KTVSwipeContainer r2 = this.p;
        List<View> r3 = null;
        if (r2 == null) goto L7;
        Sequence<View> r4 = com.yy.weight.extensions.l.b(r2);
        if (r4 == null) goto L7;
        Sequence r5 = kotlin.sequences.k.q(r4, new AudienceLandView$initView$filterNot$1(this));
    L8:
        com.yy.hiyo.channel.plugins.teamup.screenlive.land.swipe.d r6 = this.q;
        if (r5 == null) goto L11;
        List<View> r7 = kotlin.sequences.k.D(r5);
    L13:
        if (e0.n(r7) == false) goto L15;
        r3 = r7;
    L15:
        if (r3 != null) goto L17;
        r3 = new ArrayList();
    L17:
        r6.g(r3);
        YYImageView r8 = this.h;
        if (r8 == null) goto L20;
        r8.setOnClickListener(new i(this));
    L20:
        this.i = (YYTextView) findViewById(R.id.tv_name);
        this.j = (RecycleImageView) findViewById(R.id.iv_lock);
        this.k = (YYTextView) findViewById(R.id.tv_online);
        this.l = (YYConstraintLayout) findViewById(R.id.rv_seat);
        this.m = (YYConstraintLayout) findViewById(R.id.cv_public_screen);
        this.n = (RecycleImageView) findViewById(R.id.iv_comment_input);
        RecycleImageView r9 = (RecycleImageView) findViewById(R.id.iv_mic);
        this.o = r9;
        if (r9 == null) goto L23;
        r9.setOnClickListener(new j(this));
    L23:
        RecycleImageView r10 = this.n;
        if (r10 == null) goto L26;
        r10.setOnClickListener(new k(this));
    L26:
        View r11 = findViewById(R.id.iv_exit_full);
        if (r11 == null) goto L29;
        r11.setOnClickListener(new l(this));
    L29:
        YYTextView r12 = this.k;
        if (r12 == null) goto L32;
        r12.setOnClickListener(new m(this));
    L32:
        this.r = (AnchorGoneView) findViewById(R.id.anchorGoneView);
        View r13 = findViewById(R.id.video_container);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.video_container)");
        this.s = (YYFrameLayout) r13;
        return;
    L11:
        r7 = null;
    L7:
        r5 = null;
        goto L8
    }

    private static final void D3(AudienceLandView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.d;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    private static final void H3(AudienceLandView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.d;
        if (r2 == null) goto L6;
        r2.c();
        return;
    }

    private static final void J3(AudienceLandView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.d;
        if (r2 == null) goto L6;
        r2.d();
        return;
    }

    private static final void K3(AudienceLandView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.d;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    private static final void L3(AudienceLandView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.d;
        if (r2 == null) goto L6;
        r2.b();
        return;
    }

    public static /* synthetic */ void r3(AudienceLandView r0, View r1) {
        K3(r0, r1);
    }

    public static /* synthetic */ void s3(AudienceLandView r0, View r1) {
        J3(r0, r1);
    }

    public static /* synthetic */ void t3(AudienceLandView r0, View r1) {
        D3(r0, r1);
    }

    public static /* synthetic */ void u3(AudienceLandView r0, View r1) {
        H3(r0, r1);
    }

    public static /* synthetic */ void v3(AudienceLandView r0, View r1) {
        L3(r0, r1);
    }

    public static final /* synthetic */ YYImageView w3(AudienceLandView r0) {
        return r0.h;
    }

    public final void B3(@Nullable ViewGroup r4) {
        this.f = r4;
        YYFrameLayout r0 = new YYFrameLayout(getContext());
        this.g = r0;
        Intrinsics.e(r0);
        r0.addView(r4, new FrameLayout.LayoutParams(-1, -1));
        YYFrameLayout r5 = this.s;
        if (r5 != null) goto L5;
        Intrinsics.x("mVideoContainer");
        r5 = null;
    L5:
        YYFrameLayout r1 = this.g;
        Intrinsics.e(r1);
        r5.addView(r1, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void M3(boolean r1, @Nullable String r2) {
        if (r1 == false) goto L6;
        AnchorGoneView r3 = this.r;
        if (r3 == null) goto L10;
        r3.T(r2);
        return;
    L10:
        return;
    L6:
        AnchorGoneView r4 = this.r;
        if (r4 == null) goto L12;
        r4.S();
        return;
    }

    public final void N3(boolean r1) {
        if (r1 == false) goto L6;
        RecycleImageView r2 = this.j;
        if (r2 == null) goto L10;
        com.yy.weight.extensions.k.Z(r2);
        return;
    L10:
        return;
    L6:
        RecycleImageView r3 = this.j;
        if (r3 == null) goto L12;
        com.yy.weight.extensions.k.F(r3);
        return;
    }

    public final void O3(@NotNull MicState r2) {
        Intrinsics.checkNotNullParameter(r2, "state");
        int r3 = c.a[r2.ordinal()];
        if (r3 != 1) goto L5;
        RecycleImageView r4 = this.o;
        if (r4 == null) goto L29;
        com.yy.weight.extensions.k.Z(r4);
    L29:
        RecycleImageView r5 = this.o;
        if (r5 == null) goto L38;
        int r0 = R.drawable.icon_screen_live_voice_off;
    L32:
        r5.setImageResource(r0);
        return;
    L38:
        return;
    L5:
        if (r3 != 2) goto L7;
        RecycleImageView r6 = this.o;
        if (r6 == null) goto L23;
        com.yy.weight.extensions.k.Z(r6);
    L23:
        r5 = this.o;
        if (r5 == null) goto L37;
        r0 = R.drawable.icon_screen_live_voice_on;
        goto L32
    L37:
        return;
    L7:
        if (r3 != 3) goto L9;
        RecycleImageView r7 = this.o;
        if (r7 == null) goto L17;
        com.yy.weight.extensions.k.Z(r7);
    L17:
        r5 = this.o;
        if (r5 == null) goto L36;
        r0 = R.drawable.icon_lan_ban_mic;
        goto L32
    L36:
        return;
    L9:
        if (r3 != 4) goto L39;
        RecycleImageView r8 = this.o;
        if (r8 == null) goto L34;
        com.yy.weight.extensions.k.F(r8);
        return;
    L34:
        return;
    }

    public final void P3(long r5) {
        YYTextView r0 = this.k;
        if (r0 == null) goto L7;
        r0.setText(x0.l(R.string.title_online_users, new Object[]{Long.valueOf(r5)}));
        return;
    }

    public final void Q3(@Nullable String r2) {
        YYTextView r0 = this.i;
        if (r0 == null) goto L7;
        r0.setText(r2);
        return;
    }

    public final void R3(int r12, int r13) {
        YYFrameLayout r0 = this.s;
        YYFrameLayout r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mVideoContainer");
        r0 = null;
    L5:
        int r2 = r0.getWidth();
        YYFrameLayout r3 = this.s;
        if (r3 != null) goto L8;
        Intrinsics.x("mVideoContainer");
    L9:
        int r4 = r1.getHeight();
        float r14 = r12;
        float r5 = r2;
        float r15 = r13;
        float r6 = r4;
        if ((r14 / r5) <= (r15 / r6)) goto L15;
        float r7 = (r5 * r15) / r14;
        float r8 = (r6 - r7) / 2;
        com.yy.base.logger.m.l("AudienceLandView", "w:" + r2 + ", h:" + r7 + ", vGap:" + r8, new Object[0]);
        YYFrameLayout r16 = this.g;
        if (r16 == null) goto L21;
        FrameLayout.LayoutParams r17 = new FrameLayout.LayoutParams(r2, (int) r7);
        int r9 = (int) r8;
        r17.setMargins(0, r9, 0, r9);
    L19:
        r16.setLayoutParams(r17);
        return;
    L21:
        return;
    L15:
        float r10 = (r6 * r14) / r15;
        float r11 = (r5 - r10) / 2;
        com.yy.base.logger.m.l("AudienceLandView", "w:" + r10 + ", h:" + r4 + ", hGap:" + r11, new Object[0]);
        r16 = this.g;
        if (r16 == null) goto L22;
        r17 = new FrameLayout.LayoutParams((int) r10, r4);
        int r18 = (int) r11;
        r17.setMargins(r18, 0, r18, 0);
        goto L19
    L22:
        return;
    L8:
        r1 = r3;
        goto L9
    }

    public final void destroy() {
    }

    @Nullable
    public final b getListener() {
        return this.d;
    }

    @Nullable
    public final ViewGroup getPlayView() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setListener(@Nullable b r1) {
        this.d = r1;
    }

    public final void y3(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "view");
        if (r4.getParent() != null) goto L5;
    L13:
        YYConstraintLayout r0 = this.m;
        if (r0 == null) goto L19;
        r0.addView(r4, new ConstraintLayout.LayoutParams(-1, -1));
        return;
    L19:
        return;
    L5:
        if ((r4.getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r1 = r4.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r1).removeView(r4);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    public final void z3(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "view");
        if (r5.getParent() != null) goto L5;
    L13:
        YYConstraintLayout r0 = this.l;
        if (r0 == null) goto L19;
        r0.addView(r5, new ConstraintLayout.LayoutParams(r5.getWidth(), r5.getHeight()));
        return;
    L19:
        return;
    L5:
        if ((r5.getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r1 = r5.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r1).removeView(r5);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }
}
