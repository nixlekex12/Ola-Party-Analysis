package com.yy.hiyo.pk.video.business.invite.vh;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.dd;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.x0;
import com.yy.hiyo.pk.video.report.PkReportTrack;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends BaseItemBinder.ViewHolder<com.yy.hiyo.pk.video.data.entity.h> {

    @NotNull
    public static final a u = null;

    @NotNull
    private final com.yy.hiyo.pk.video.business.invite.ui.b b;

    @Nullable
    private com.yy.hiyo.pk.base.ui.dialog.c c;
    private int d;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;

    @Nullable
    private View j;

    @Nullable
    private final YYFrameLayout k;

    @Nullable
    private final YYTextView l;

    @Nullable
    private final YYTextView m;

    @Nullable
    private final RecycleImageView n;

    @Nullable
    private final YYTextView o;

    @Nullable
    private final YYTextView p;

    @Nullable
    private final YYTextView q;

    @Nullable
    private final YYTextView r;

    @Nullable
    private final YYImageView s;

    @Nullable
    private final YYView t;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.pk.video.business.invite.vh.p$a$a, reason: collision with other inner class name */
        public static final class C2221a extends BaseItemBinder<com.yy.hiyo.pk.video.data.entity.h, p> {
            final /* synthetic */ boolean b;
            final /* synthetic */ com.yy.hiyo.pk.video.business.invite.ui.b c;

            C2221a(boolean r1, com.yy.hiyo.pk.video.business.invite.ui.b r2) {
                this.b = r1;
                this.c = r2;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected p q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(a.a(p.u, this.b), r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new p(r5, this.c);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ int a(a r0, boolean r1) {
            return r0.d(r1);
        }

        public static /* synthetic */ BaseItemBinder c(a r0, com.yy.hiyo.pk.video.business.invite.ui.b r1, boolean r2, int r3, Object r4) {
            if ((r3 & 2) == 0) goto L6;
            r2 = false;
        L6:
            return r0.b(r1, r2);
        }

        private final int d(boolean r1) {
            if (r1 == false) goto L4;
            return R.layout.layout_turn_pk_invite_header_item;
        L4:
            return R.layout.layout_pk_invite_header_item;
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.pk.video.data.entity.h, p> b(@NotNull com.yy.hiyo.pk.video.business.invite.ui.b r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            return new C2221a(r3, r2);
        }
    }

    public static final class b implements com.yy.hiyo.pk.base.ui.dialog.a {
        final /* synthetic */ p a;

        b(p r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.pk.base.ui.dialog.a
        public void a(@NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            com.yy.hiyo.pk.base.ui.dialog.c r6 = p.J(this.a);
            if (r6 == null) goto L5;
            r6.dismiss();
        L5:
            YYTextView r7 = p.K(this.a);
            if (r7 == null) goto L9;
            r7.setText(r4);
        L9:
            p.I(this.a).Q(r4, false, 0);
        }
    }

    public static final class c implements Animation.AnimationListener {
        final /* synthetic */ p a;
        final /* synthetic */ View b;

        c(p r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r2) {
            p.L(this.a, false);
            this.b.setAlpha(1.0f);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@Nullable Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@Nullable Animation r2) {
            p.L(this.a, true);
            this.b.setAlpha(0.5f);
        }
    }

    static {
        u = new a(null);
    }

    public p(@NotNull View r7, @NotNull com.yy.hiyo.pk.video.business.invite.ui.b r8) {
        Intrinsics.checkNotNullParameter(r7, "itemView");
        Intrinsics.checkNotNullParameter(r8, "listener");
        super(r7);
        this.b = r8;
        this.d = -1;
        YYFrameLayout r9 = (YYFrameLayout) r7.findViewById(R.id.punishLy);
        this.k = r9;
        YYTextView r0 = (YYTextView) r7.findViewById(R.id.punishValue);
        this.l = r0;
        YYTextView r1 = (YYTextView) r7.findViewById(R.id.timeValue);
        this.m = r1;
        RecycleImageView r2 = (RecycleImageView) r7.findViewById(R.id.iconPunish);
        this.n = r2;
        YYTextView r3 = (YYTextView) r7.findViewById(R.id.inviteUserBtn);
        this.o = r3;
        YYTextView r4 = (YYTextView) r7.findViewById(R.id.matchBtn);
        this.p = r4;
        this.q = (YYTextView) r7.findViewById(R.id.inviteOkBtn);
        this.r = (YYTextView) r7.findViewById(R.id.switchNoticeLabel);
        this.s = (YYImageView) r7.findViewById(R.id.switchNoticeBtn);
        this.t = (YYView) r7.findViewById(R.id.timeLine0);
        this.j = r7.findViewById(R.id.inviteRoomBtn);
        if (r9 == null) goto L5;
        r9.setOnClickListener(new h(this));
    L5:
        if (r0 == null) goto L7;
        r0.setOnClickListener(new i(this));
    L7:
        View r10 = this.j;
        if (r10 == null) goto L10;
        r10.setOnClickListener(new j(this));
    L10:
        if (r0 == null) goto L13;
        r0.setMovementMethod(ScrollingMovementMethod.getInstance());
    L13:
        if (r2 == null) goto L15;
        r2.setOnClickListener(new k(this));
    L15:
        dd r11 = (dd) UnifyConfig.INSTANCE.getConfigData(BssCode.VIDEO_PK_CONFIG);
        if (r11 == null) goto L20;
        List<Integer> r12 = r11.f();
        if (r12 == null) goto L20;
        boolean r13 = !r12.isEmpty();
    L21:
        this.h = r13;
        if (r1 == null) goto L24;
        r1.setOnClickListener(new l(this));
    L24:
        if (r3 == null) goto L26;
        r3.setOnClickListener(new m(this));
    L26:
        if (r4 == null) goto L29;
        r4.setOnClickListener(new n(this));
        return;
    L29:
        return;
    L20:
        r13 = false;
        goto L21
    }

    public static /* synthetic */ void A(p r0, View r1) {
        Q(r0, r1);
    }

    private static final void B(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.S();
    }

    private static final void C(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.S();
    }

    private static final void D(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.j();
    }

    private static final void E(p r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        r3.T(r4);
        String r5 = r3.M();
        YYTextView r0 = r3.l;
        if (r0 == null) goto L6;
        r0.setText(r5);
    L6:
        r3.b.Q(r5, false, 0);
        PkReportTrack.a.R();
    }

    private static final void F(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r0.h == false) goto L6;
        r0.b.h1();
        return;
    }

    private static final void G(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.i1();
    }

    private static final void H(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.A("");
    }

    public static final /* synthetic */ com.yy.hiyo.pk.video.business.invite.ui.b I(p r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.hiyo.pk.base.ui.dialog.c J(p r0) {
        return r0.c;
    }

    public static final /* synthetic */ YYTextView K(p r0) {
        return r0.l;
    }

    public static final /* synthetic */ void L(p r0, boolean r1) {
        r0.i = r1;
    }

    private final String M() {
        com.yy.hiyo.pk.video.data.entity.h r0 = getData();
        if (r0 == null) goto L12;
        int r1 = r0.d().size();
        if (r1 <= 0) goto L14;
        int r2 = this.d;
        if (r2 != (-1)) goto L9;
        int r3 = (int) (Math.random() * ((double) r1));
        this.d = r3;
    L11:
        return r0.d().get(r3);
    L9:
        r3 = r2 % r1;
        this.d = r2 + 1;
        goto L11
    L14:
        return "";
    L12:
        return "";
    }

    private static final void O(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.O();
    }

    private final void P(boolean r2) {
        if (r2 == false) goto L18;
        YYTextView r3 = this.r;
        if (r3 == null) goto L7;
        r3.setVisibility(0);
    L7:
        YYImageView r4 = this.s;
        if (r4 == null) goto L11;
        r4.setVisibility(0);
    L11:
        YYView r5 = this.t;
        if (r5 == null) goto L15;
        r5.setVisibility(0);
    L15:
        R(!getData().c());
        YYImageView r6 = this.s;
        if (r6 == null) goto L31;
        r6.setOnClickListener(new o(this));
        return;
    L31:
        return;
    L18:
        YYTextView r7 = this.r;
        if (r7 == null) goto L22;
        r7.setVisibility(8);
    L22:
        YYImageView r8 = this.s;
        if (r8 == null) goto L26;
        r8.setVisibility(8);
    L26:
        YYView r9 = this.t;
        if (r9 == null) goto L33;
        r9.setVisibility(8);
        return;
    }

    private static final void Q(p r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        boolean r4 = !r2.getData().c();
        boolean r0 = !r4;
        r2.getData().m(r4);
        r2.R(r0);
        r2.b.T0(r0);
    }

    private final void R(boolean r2) {
        if (r2 == false) goto L6;
        YYImageView r3 = this.s;
        if (r3 == null) goto L11;
        int r0 = R.drawable.icon_on;
    L9:
        r3.setImageResource(r0);
        return;
    L11:
        return;
    L6:
        r3 = this.s;
        if (r3 == null) goto L12;
        r0 = R.drawable.icon_off;
        goto L9
    }

    private final void S() {
        View r0 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r0, "itemView");
        Activity r1 = com.yy.weight.extensions.k.n(r0);
        if (r1 == null) goto L8;
        Window r2 = r1.getWindow();
        if (r2 == null) goto L8;
        r2.setSoftInputMode(48);
    L8:
        if (this.c != null) goto L10;
        Context r3 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.context");
        this.c = new com.yy.hiyo.pk.base.ui.dialog.c(r3, new b(this));
    L10:
        YYTextView r4 = this.l;
        if (r4 == null) goto L13;
        CharSequence r5 = r4.getText();
    L14:
        String r6 = String.valueOf(r5);
        com.yy.hiyo.pk.base.ui.dialog.c r7 = this.c;
        if (r7 == null) goto L17;
        r7.I(131072, r6);
    L17:
        com.yy.hiyo.pk.base.ui.dialog.c r8 = this.c;
        if (r8 == null) goto L20;
        r8.C(50);
    L20:
        com.yy.hiyo.pk.base.ui.dialog.c r9 = this.c;
        if (r9 == null) goto L23;
        r9.show();
    L23:
        PkReportTrack.a.W();
        return;
    L13:
        r5 = null;
        goto L14
    }

    private final void T(View r3) {
        if (r3.getContext() != null) goto L5;
        return;
    L5:
        if (this.i == true) goto L10;
        Animation r0 = AnimationUtils.loadAnimation(r3.getContext(), R.anim.pk_content_refresh_anim);
        r0.setAnimationListener(new c(this, r3));
        r3.startAnimation(r0);
        return;
    }

    public static /* synthetic */ void s(p r0, View r1) {
        D(r0, r1);
    }

    public static /* synthetic */ void t(p r0, View r1) {
        O(r0, r1);
    }

    public static /* synthetic */ void u(p r0, View r1) {
        H(r0, r1);
    }

    public static /* synthetic */ void v(p r0, View r1) {
        F(r0, r1);
    }

    public static /* synthetic */ void w(p r0, View r1) {
        C(r0, r1);
    }

    public static /* synthetic */ void x(p r0, View r1) {
        B(r0, r1);
    }

    public static /* synthetic */ void y(p r0, View r1) {
        E(r0, r1);
    }

    public static /* synthetic */ void z(p r0, View r1) {
        G(r0, r1);
    }

    public void N(@NotNull com.yy.hiyo.pk.video.data.entity.h r9) {
        Intrinsics.checkNotNullParameter(r9, "config");
        super.setData(r9);
        Boolean r0 = r9.i();
        if (r0 == null) goto L5;
        boolean r1 = r0.booleanValue();
    L6:
        this.g = r1;
        if (r1 == true) goto L9;
        P(getData().e());
    L9:
        this.d = -1;
        long r4 = 60;
        if ((r9.b() % r4) != 0) goto L15;
        YYTextView r2 = this.m;
        if (r2 == null) goto L21;
        StringBuilder r3 = new StringBuilder();
        r3.append(r9.b() / r4);
        r3.append(' ');
        String r5 = x0.k(R.string.tip_wemeet_minutes);
    L19:
        r3.append(r5);
        r2.setText(r3.toString());
    L21:
        if (TextUtils.isEmpty(r9.a()) == false) goto L26;
        YYTextView r6 = this.l;
        if (r6 == null) goto L31;
        String r7 = M();
    L30:
        r6.setText(r7);
    L31:
        com.yy.hiyo.pk.video.business.invite.ui.b r8 = this.b;
        YYTextView r10 = this.l;
        if (r10 == null) goto L34;
        CharSequence r11 = r10.getText();
    L35:
        r8.Q(String.valueOf(r11), this.f, r9.b());
        this.f = true;
        if (com.yy.appbase.extension.a.a(Boolean.valueOf(this.g)) == false) goto L56;
        YYTextView r12 = this.o;
        if (r12 == null) goto L41;
        r12.setVisibility(8);
    L41:
        View r13 = this.j;
        if (r13 == null) goto L45;
        r13.setVisibility(8);
    L45:
        YYTextView r14 = this.p;
        if (r14 == null) goto L49;
        r14.setVisibility(8);
    L49:
        YYTextView r15 = this.q;
        if (r15 == null) goto L53;
        r15.setVisibility(0);
    L53:
        YYTextView r16 = this.q;
        if (r16 == null) goto L73;
        r16.setOnClickListener(new g(this));
        return;
    L73:
        return;
    L56:
        YYTextView r17 = this.o;
        if (r17 == null) goto L60;
        r17.setVisibility(0);
    L60:
        View r18 = this.j;
        if (r18 == null) goto L64;
        r18.setVisibility(0);
    L64:
        YYTextView r19 = this.p;
        if (r19 == null) goto L68;
        r19.setVisibility(0);
    L68:
        YYTextView r20 = this.q;
        if (r20 == null) goto L75;
        r20.setVisibility(8);
        return;
    L75:
        return;
    L34:
        r11 = null;
        goto L35
    L26:
        r6 = this.l;
        if (r6 == null) goto L31;
        r7 = r9.a();
        goto L30
    L15:
        r2 = this.m;
        if (r2 == null) goto L21;
        r3 = new StringBuilder();
        r3.append(r9.b());
        r5 = " S";
        goto L19
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.pk.video.data.entity.h r1) {
        N(r1);
    }
}
