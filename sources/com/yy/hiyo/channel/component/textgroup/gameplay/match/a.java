package com.yy.hiyo.channel.component.textgroup.gameplay.match;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.hiyo.channel.x2;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a implements f {

    @NotNull
    public static final C1365a t = null;
    private Dialog a;

    @Nullable
    private GameInfo b;

    @Nullable
    private List<Long> c;
    private boolean d;
    private boolean f;
    private int g;
    private YYTextView h;
    private YYTextView i;
    private SVGAImageView j;
    private RoundConerImageView k;
    private Group l;
    private ConstraintLayout m;
    private ConstraintLayout n;
    private ConstraintLayout o;
    private RecyclerView p;
    private com.yy.hiyo.channel.component.textgroup.gameplay.match.c q;

    @Nullable
    private b r;

    @NotNull
    private final Runnable s;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.textgroup.gameplay.match.a$a, reason: collision with other inner class name */
    public static final class C1365a {
        private C1365a() {
        }

        public /* synthetic */ C1365a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void onDismiss();
    }

    public static final class c implements a0 {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r2, @Nullable String r3, @Nullable String r4) {
            m.l("GameMatchDialog", "getUserInfos, onFail: id=" + r2 + ", msg=" + r3, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r4, @Nullable List<UserInfoKS> r5) {
            GameInfo r6 = a.b(this.a);
            com.yy.hiyo.channel.component.textgroup.gameplay.match.c r0 = null;
            if (r6 == null) goto L5;
            Integer r7 = Integer.valueOf(r6.getGameMode());
        L7:
            if (r7 == null) goto L13;
            if (r7.intValue() != 1) goto L13;
            a.k(this.a, r5);
            return;
        L13:
            if (r7 != null) goto L16;
            return;
        L16:
            if (r7.intValue() != 4) goto L27;
            a.i(this.a, new com.yy.hiyo.channel.component.textgroup.gameplay.match.c(r5));
            RecyclerView r8 = a.e(this.a);
            if (r8 != null) goto L20;
            Intrinsics.x("mRvPlayerList");
            r8 = null;
        L20:
            com.yy.hiyo.channel.component.textgroup.gameplay.match.c r9 = a.d(this.a);
            if (r9 != null) goto L23;
            Intrinsics.x("mPlayerAdapter");
        L24:
            r8.setAdapter(r0);
            return;
        L23:
            r0 = r9;
            goto L24
        L27:
            return;
        L5:
            r7 = null;
            goto L7
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    public static final class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ a a;

        d(a r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull com.opensource.svgaplayer.z r5) {
            Intrinsics.checkNotNullParameter(r5, "svgaVideoEntity");
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            GameInfo r1 = a.b(this.a);
            SVGAImageView r2 = null;
            if (r1 == null) goto L5;
            String r3 = r1.getIconUrl();
        L7:
            if (TextUtils.isEmpty(r3) == true) goto L13;
            StringBuilder r4 = new StringBuilder();
            GameInfo r6 = a.b(this.a);
            if (r6 == null) goto L11;
            String r7 = r6.getIconUrl();
        L12:
            Intrinsics.e(r7);
            r4.append(r7);
            r4.append(x1.l(TJ.FLAG_FORCESSE3));
            r0.o(r4.toString(), "game-icon");
            goto L13
        L11:
            r7 = null;
        L13:
            SVGAImageView r8 = a.g(this.a);
            if (r8 != null) goto L16;
            Intrinsics.x("mSvgaGameIcon");
            r8 = null;
        L16:
            r8.x(r5, r0);
            SVGAImageView r9 = a.g(this.a);
            if (r9 != null) goto L19;
            Intrinsics.x("mSvgaGameIcon");
            r9 = null;
        L19:
            r9.setLoops(1);
            SVGAImageView r10 = a.g(this.a);
            if (r10 != null) goto L22;
            Intrinsics.x("mSvgaGameIcon");
            r10 = null;
        L22:
            r10.setClearsAfterStop(false);
            SVGAImageView r11 = a.g(this.a);
            if (r11 != null) goto L25;
            Intrinsics.x("mSvgaGameIcon");
        L26:
            r2.A();
            return;
        L25:
            r2 = r11;
            goto L26
        L5:
            r3 = null;
            goto L7
        }
    }

    public static final class e implements Runnable {
        final /* synthetic */ a a;

        e(a r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(a r0) {
            b(r0);
        }

        private static final void b(a r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Dialog r0 = a.a(r1);
            if (r0 != null) goto L5;
            Intrinsics.x("mDialog");
            r0 = null;
        L5:
            r0.dismiss();
            b r2 = a.c(r1);
            if (r2 == null) goto L9;
            r2.onDismiss();
            return;
        }

        @Override // java.lang.Runnable
        public void run() {
            a r0 = this.a;
            a.j(r0, a.f(r0) - 1);
            if (a.f(this.a) < 0) goto L8;
            YYTextView r1 = a.h(this.a);
            if (r1 != null) goto L7;
            Intrinsics.x("mTvCountdown");
            r1 = null;
        L7:
            d0 r2 = d0.a;
            String r3 = x0.k(R.string.short_tips_enter_game);
            Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.short_tips_enter_game)");
            String r4 = String.format(r3, Arrays.copyOf(new Object[]{Integer.valueOf(a.f(this.a))}, 1));
            Intrinsics.checkNotNullExpressionValue(r4, "format(format, *args)");
            r1.setText(r4);
            u.X(this, 1000);
            return;
        L8:
            final a r5 = this.a;
            u.W(new com.yy.hiyo.channel.component.textgroup.gameplay.match.b(r5));
        }
    }

    static {
        t = new C1365a(null);
    }

    public a(@NotNull String r2, @NotNull List<Long> r3, boolean r4, @Nullable b r5) {
        Intrinsics.checkNotNullParameter(r2, "gameId");
        Intrinsics.checkNotNullParameter(r3, "uidList");
        this.c = r3;
        c0 r6 = ServiceManagerProxy.d();
        Intrinsics.e(r6);
        this.b = ((i) r6.U(i.class)).getGameInfoByGid(r2);
        this.d = r4;
        if (r4 == false) goto L5;
        int r7 = 5;
    L6:
        this.g = r7;
        this.r = r5;
        if (r.t(this.c) <= 8) goto L9;
        boolean r8 = true;
    L10:
        this.f = r8;
        StringBuilder r9 = new StringBuilder();
        r9.append("gameId=");
        GameInfo r10 = this.b;
        String r11 = null;
        if (r10 == null) goto L13;
        String r12 = r10.gid;
    L14:
        r9.append(r12);
        r9.append(", icon=");
        GameInfo r13 = this.b;
        if (r13 == null) goto L17;
        r11 = r13.getIconUrl();
    L17:
        r9.append(r11);
        m.l("GameMatchDialog", r9.toString(), new Object[0]);
        this.s = new e(this);
        return;
    L13:
        r12 = null;
        goto L14
    L9:
        r8 = false;
        goto L10
    L5:
        r7 = 3;
        goto L6
    }

    public static final /* synthetic */ Dialog a(a r0) {
        return r0.a;
    }

    public static final /* synthetic */ GameInfo b(a r0) {
        return r0.b;
    }

    public static final /* synthetic */ b c(a r0) {
        return r0.r;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.textgroup.gameplay.match.c d(a r0) {
        return r0.q;
    }

    public static final /* synthetic */ RecyclerView e(a r0) {
        return r0.p;
    }

    public static final /* synthetic */ int f(a r0) {
        return r0.g;
    }

    public static final /* synthetic */ SVGAImageView g(a r0) {
        return r0.j;
    }

    public static final /* synthetic */ YYTextView h(a r0) {
        return r0.i;
    }

    public static final /* synthetic */ void i(a r0, com.yy.hiyo.channel.component.textgroup.gameplay.match.c r1) {
        r0.q = r1;
    }

    public static final /* synthetic */ void j(a r0, int r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void k(a r0, List r1) {
        r0.p(r1);
    }

    private final void l() {
        if (r.f(this.c) == true) goto L6;
        m.l("GameMatchDialog", "getUserInfos, mUidList:" + this.c, new Object[0]);
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(this.c, new c(this));
        return;
    }

    private final void m(Window r9) {
        View r0 = r9.findViewById(R.id.fl_bg);
        Intrinsics.checkNotNullExpressionValue(r0, "window.findViewById(R.id.fl_bg)");
        this.m = (ConstraintLayout) r0;
        RecyclerView r1 = null;
        if (this.d == false) goto L5;
        View r2 = r9.findViewById(R.id.svga_game_icon);
        Intrinsics.checkNotNullExpressionValue(r2, "window.findViewById(R.id.svga_game_icon)");
        this.j = (SVGAImageView) r2;
        n();
    L13:
        View r3 = r9.findViewById(R.id.tv_game_name);
        Intrinsics.checkNotNullExpressionValue(r3, "window.findViewById(R.id.tv_game_name)");
        this.h = (YYTextView) r3;
        View r4 = r9.findViewById(R.id.tv_countdown);
        Intrinsics.checkNotNullExpressionValue(r4, "window.findViewById(R.id.tv_countdown)");
        this.i = (YYTextView) r4;
        YYTextView r5 = this.h;
        if (r5 != null) goto L16;
        Intrinsics.x("mTvGameName");
        r5 = null;
    L16:
        GameInfo r6 = this.b;
        if (r6 == null) goto L19;
        String r7 = r6.getGname();
    L20:
        r5.setText(r7);
        View r8 = r9.findViewById(R.id.group_pk);
        Intrinsics.checkNotNullExpressionValue(r8, "window.findViewById(R.id.group_pk)");
        this.l = (Group) r8;
        View r10 = r9.findViewById(R.id.rv_player_list);
        Intrinsics.checkNotNullExpressionValue(r10, "window.findViewById(R.id.rv_player_list)");
        this.p = (RecyclerView) r10;
        GameInfo r11 = this.b;
        if (r11 == null) goto L23;
        Integer r12 = Integer.valueOf(r11.getGameMode());
    L25:
        if (r12 != null) goto L28;
    L40:
        if (r12 == null) goto L67;
        int r13 = 4;
        if (r12.intValue() != 4) goto L66;
        Group r14 = this.l;
        if (r14 != null) goto L48;
        Intrinsics.x("mGroupPk");
        r14 = null;
    L48:
        if (r14.getVisibility() == 8) goto L50;
        r14.setVisibility(8);
    L50:
        RecyclerView r15 = this.p;
        if (r15 != null) goto L53;
        Intrinsics.x("mRvPlayerList");
        r15 = null;
    L53:
        r15.setVisibility(0);
        Context r16 = r9.getContext();
        if (this.f == false) goto L56;
        r13 = 5;
    L56:
        GridLayoutManager r17 = new GridLayoutManager(r16, r13);
        RecyclerView r18 = this.p;
        if (r18 != null) goto L59;
        Intrinsics.x("mRvPlayerList");
        r18 = null;
    L59:
        r18.setLayoutManager(r17);
        RecyclerView r19 = this.p;
        if (r19 != null) goto L62;
        Intrinsics.x("mRvPlayerList");
    L63:
        r1.addItemDecoration(new com.yy.hiyo.channel.component.textgroup.gameplay.match.d(r.t(this.c)));
        return;
    L62:
        r1 = r19;
        goto L63
    L66:
        return;
    L67:
        return;
    L28:
        if (r12.intValue() != 1) goto L40;
        View r20 = r9.findViewById(R.id.layout_player_one);
        Intrinsics.checkNotNullExpressionValue(r20, "window.findViewById(R.id.layout_player_one)");
        this.n = (ConstraintLayout) r20;
        View r21 = r9.findViewById(R.id.layout_player_two);
        Intrinsics.checkNotNullExpressionValue(r21, "window.findViewById(R.id.layout_player_two)");
        this.o = (ConstraintLayout) r21;
        Group r22 = this.l;
        if (r22 != null) goto L33;
        Intrinsics.x("mGroupPk");
        r22 = null;
    L33:
        if (r22.getVisibility() == 0) goto L35;
        r22.setVisibility(0);
    L35:
        RecyclerView r23 = this.p;
        if (r23 != null) goto L38;
        Intrinsics.x("mRvPlayerList");
    L39:
        r1.setVisibility(8);
        return;
    L38:
        r1 = r23;
        goto L39
    L23:
        r12 = null;
        goto L25
    L19:
        r7 = null;
        goto L20
    L5:
        View r24 = r9.findViewById(R.id.rciv_game_icon);
        Intrinsics.checkNotNullExpressionValue(r24, "window.findViewById(R.id.rciv_game_icon)");
        RoundConerImageView r25 = (RoundConerImageView) r24;
        this.k = r25;
        if (r25 != null) goto L8;
        Intrinsics.x("mRcivGameIcon");
        r25 = null;
    L8:
        GameInfo r26 = this.b;
        if (r26 == null) goto L11;
        String r27 = r26.getIconUrl();
    L12:
        g.Q(r25, r27);
        goto L13
    L11:
        r27 = null;
        goto L12
    }

    private final void n() {
        DyResLoader r0 = DyResLoader.a;
        SVGAImageView r1 = this.j;
        if (r1 != null) goto L5;
        Intrinsics.x("mSvgaGameIcon");
        r1 = null;
    L5:
        com.yy.hiyo.dyres.inner.d r2 = x2.d;
        Intrinsics.checkNotNullExpressionValue(r2, "challenge_game_scroll");
        r0.k(r1, r2, new d(this));
    }

    private final void o() {
        YYTextView r0 = this.i;
        if (r0 != null) goto L5;
        Intrinsics.x("mTvCountdown");
        r0 = null;
    L5:
        d0 r1 = d0.a;
        String r2 = x0.k(R.string.short_tips_enter_game);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.short_tips_enter_game)");
        String r3 = String.format(r2, Arrays.copyOf(new Object[]{Integer.valueOf(this.g)}, 1));
        Intrinsics.checkNotNullExpressionValue(r3, "format(format, *args)");
        r0.setText(r3);
        u.X(this.s, 1000);
    }

    private final void p(List<UserInfoKS> r10) {
        if (r.t(r10) < 2) goto L46;
        int r0 = 0;
        Intrinsics.e(r10);
        int r1 = r10.size();
    L5:
        if (r0 >= r1) goto L50;
        ConstraintLayout r5 = null;
        if (r0 != 0) goto L19;
        ConstraintLayout r6 = this.n;
        if (r6 != null) goto L11;
        Intrinsics.x("mPlayerOne");
        r6 = null;
    L11:
        View r4 = r6.findViewById(R.id.civ_avatar);
        Intrinsics.checkNotNullExpressionValue(r4, "mPlayerOne.findViewById(R.id.civ_avatar)");
        ConstraintLayout r7 = this.n;
        if (r7 != null) goto L14;
        Intrinsics.x("mPlayerOne");
        r7 = null;
    L14:
        View r3 = r7.findViewById(R.id.iv_gender);
        Intrinsics.checkNotNullExpressionValue(r3, "mPlayerOne.findViewById(R.id.iv_gender)");
        ConstraintLayout r8 = this.n;
        if (r8 != null) goto L17;
        Intrinsics.x("mPlayerOne");
    L18:
        View r2 = r5.findViewById(R.id.tv_name);
        String r9 = "mPlayerOne.findViewById(R.id.tv_name)";
    L30:
        Intrinsics.checkNotNullExpressionValue(r2, r9);
        UserInfoKS r11 = r10.get(r0);
        if (r11 == null) goto L45;
        ((YYTextView) r2).setText(r11.nick);
        CircleImageView r12 = (CircleImageView) r4;
        int r13 = r11.sex;
        ESexType r14 = ESexType.ESTFemale;
        if (r13 != r14.getValue()) goto L35;
        String r15 = "#ffFF4A6D";
    L36:
        r12.setBorderColor(com.yy.base.utils.i.e(r15));
        YYImageView r16 = (YYImageView) r3;
        if (r11.sex != r14.getValue()) goto L39;
        int r17 = R.drawable.icon_channel_game_match_female;
    L40:
        r16.setImageResource(r17);
        ImageView r18 = (ImageView) r4;
        String r19 = r11.avatar + x1.s(75);
        if (r11.sex != r14.getValue()) goto L43;
        int r20 = R.drawable.icon_avatar_default_female;
    L44:
        g.R(r18, r19, r20);
        goto L45
    L43:
        r20 = R.drawable.icon_avatar_default_male;
        goto L44
    L39:
        r17 = R.drawable.icon_channel_game_match_male;
        goto L40
    L35:
        r15 = "#ff4098FF";
    L45:
        r0 = r0 + 1;
        goto L5
    L17:
        r5 = r8;
        goto L18
    L19:
        ConstraintLayout r21 = this.o;
        if (r21 != null) goto L22;
        Intrinsics.x("mPlayerTwo");
        r21 = null;
    L22:
        r4 = r21.findViewById(R.id.civ_avatar);
        Intrinsics.checkNotNullExpressionValue(r4, "mPlayerTwo.findViewById(R.id.civ_avatar)");
        ConstraintLayout r22 = this.o;
        if (r22 != null) goto L25;
        Intrinsics.x("mPlayerTwo");
        r22 = null;
    L25:
        r3 = r22.findViewById(R.id.iv_gender);
        Intrinsics.checkNotNullExpressionValue(r3, "mPlayerTwo.findViewById(R.id.iv_gender)");
        ConstraintLayout r23 = this.o;
        if (r23 != null) goto L28;
        Intrinsics.x("mPlayerTwo");
    L29:
        r2 = r5.findViewById(R.id.tv_name);
        r9 = "mPlayerTwo.findViewById(R.id.tv_name)";
        goto L30
    L28:
        r5 = r23;
        goto L29
    L50:
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.e0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.a = r2;
        r2.setCancelable(false);
        r2.setCanceledOnTouchOutside(false);
        Window r3 = r2.getWindow();
        Intrinsics.e(r3);
        r3.setContentView(R.layout.layout_game_match);
        m(r3);
        l();
        o();
    }
}
