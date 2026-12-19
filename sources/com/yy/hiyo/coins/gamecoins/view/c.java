package com.yy.hiyo.coins.gamecoins.view;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.DR;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c extends YYFrameLayout implements com.yy.hiyo.coins.gamecoins.interfaces.d {

    @NotNull
    private final String a;

    @Nullable
    private com.yy.hiyo.coins.gamecoins.bean.c b;

    @Nullable
    private YYTextView c;

    @Nullable
    private RecycleImageView d;

    @Nullable
    private BaseUserView f;

    @Nullable
    private BaseUserView g;

    @Nullable
    private com.yy.hiyo.coins.gamecoins.interfaces.a h;

    @Nullable
    private SelfDoubleView i;

    @Nullable
    private CoinGradeMultipleView j;

    @Nullable
    private BaseUserView k;

    @Nullable
    private BaseUserView l;

    @Nullable
    private com.yy.hiyo.coins.gamecoins.interfaces.b m;

    @Nullable
    private CoinEnterPoolAnimView n;

    @Nullable
    private SelfDoubleView o;

    @Nullable
    private View p;

    @Nullable
    private ImageView q;

    @Nullable
    private TextView r;

    @Nullable
    private RecycleImageView s;

    @Nullable
    private ImageView t;
    private boolean u;

    @Nullable
    private com.yy.hiyo.coins.gamecoins.interfaces.c v;
    private int w;
    private boolean x;
    private boolean y;

    public static final class a implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ List<Bitmap> a;
        final /* synthetic */ c b;

        a(List<Bitmap> r1, c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "filePath");
            if (com.yy.base.utils.r.e(r3) == true) goto L8;
            Bitmap r4 = com.yy.base.imageloader.o.c(r3, com.yy.base.imageloader.d.b(), false);
            if (r4 == null) goto L9;
            List<Bitmap> r0 = this.a;
            c r1 = this.b;
            r0.add(r4);
            c.mc(r1, r0);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        }
    }

    public static final class b implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ List<Bitmap> a;
        final /* synthetic */ c b;

        b(List<Bitmap> r1, c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "filePath");
            if (com.yy.base.utils.r.e(r3) == true) goto L8;
            Bitmap r4 = com.yy.base.imageloader.o.c(r3, com.yy.base.imageloader.d.b(), false);
            if (r4 == null) goto L9;
            List<Bitmap> r0 = this.a;
            c r1 = this.b;
            r0.add(r4);
            c.mc(r1, r0);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.coins.gamecoins.view.c$c, reason: collision with other inner class name */
    public static final class C1781c implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ c a;

        C1781c(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "filePath");
            if (com.yy.base.utils.r.e(r3) == true) goto L13;
            Bitmap r4 = com.yy.base.imageloader.o.c(r3, com.yy.base.imageloader.d.b(), false);
            if (r4 == null) goto L14;
            c r0 = this.a;
            RecycleImageView r1 = c.jc(r0);
            if (r1 == null) goto L9;
            r1.setBackgroundToNull();
        L9:
            RecycleImageView r2 = c.jc(r0);
            if (r2 == null) goto L15;
            r2.setImageBitmap(r4);
            return;
        L15:
            return;
        L14:
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.d(c.lc(this.a), r3, new Object[0]);
        }
    }

    public c(@Nullable Context r1) {
        super(r1);
        this.a = "AbsGameCoinView";
        this.u = true;
        this.w = 1;
    }

    private final void Ac() {
        if (this.u == false) goto L6;
        this.u = false;
        post(new com.yy.hiyo.coins.gamecoins.view.a(this));
        return;
    }

    private static final void Bc(c r7) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        CoinEnterPoolAnimView r1 = r7.n;
        if (r1 == null) goto L20;
        com.yy.hiyo.coins.gamecoins.interfaces.a r0 = r7.h;
        Intrinsics.e(r0);
        View r2 = r0.getAmountView();
        BaseUserView r3 = r7.k;
        View r4 = null;
        if (r3 == null) goto L7;
        View r5 = r3.getUserAvatar();
    L8:
        BaseUserView r6 = r7.f;
        if (r6 == null) goto L11;
        View r8 = r6.getUserAvatar();
    L12:
        BaseUserView r9 = r7.l;
        if (r9 == null) goto L15;
        View r10 = r9.getUserAvatar();
    L16:
        BaseUserView r11 = r7.g;
        if (r11 == null) goto L19;
        r4 = r11.getUserAvatar();
    L19:
        r1.lc(r2, r5, r8, r10, r4);
        goto L20
    L15:
        r10 = null;
        goto L16
    L11:
        r8 = null;
        goto L12
    L7:
        r5 = null;
    L20:
        ((com.yy.hiyo.game.service.e) ServiceManagerProxy.getService(com.yy.hiyo.game.service.e.class)).play("coinEnterPool");
        com.yy.hiyo.coins.gamecoins.interfaces.a r12 = r7.h;
        if (r12 == null) goto L24;
        r12.L8(1);
        return;
    }

    private final void Cc(boolean r3) {
        if (r3 == true) goto L4;
    L9:
        com.yy.hiyo.coins.gamecoins.interfaces.b r4 = this.m;
        if (r4 == null) goto L14;
        r4.setDoubleFinishTipVisibility(8);
        return;
    L14:
        return;
    L4:
        if (d1.g("key_gamecoins_double_show_guide", true) == false) goto L9;
        Ec(false);
        com.yy.hiyo.coins.gamecoins.interfaces.b r1 = this.m;
        if (r1 == null) goto L8;
        r1.setDoubleFinishTipVisibility(0);
    L8:
        d1.u("key_gamecoins_double_show_guide", false);
    }

    @SuppressLint({"ObjectAnimatorBinding"})
    private final void Ec(boolean r7) {
        if (r7 == true) goto L4;
    L40:
        SelfDoubleView r8 = this.o;
        if (r8 == null) goto L44;
        r8.setVisibility(8);
    L44:
        View r9 = this.p;
        if (r9 == null) goto L48;
        r9.setVisibility(8);
    L48:
        ImageView r10 = this.q;
        if (r10 == null) goto L52;
        r10.setVisibility(8);
    L52:
        TextView r11 = this.r;
        if (r11 == null) goto L58;
        r11.setVisibility(8);
        return;
    L58:
        return;
    L4:
        if (d1.g("key_gamecoins_double_show_guide", true) == false) goto L40;
        if (this.x == false) goto L18;
        TextView r12 = this.r;
        if (r12 == null) goto L18;
        com.yy.hiyo.coins.gamecoins.interfaces.c r1 = this.v;
        if (r1 == null) goto L13;
        CoinGradeInfo r2 = r1.a();
    L14:
        if (r2 != null) goto L16;
        int r3 = R.string.tips_coins_second_double_result_guide;
    L17:
        r12.setText(x0.k(r3));
        goto L18
    L16:
        r3 = R.string.tips_coin_grade_multiple_guide;
        goto L17
    L13:
        r2 = null;
    L18:
        this.x = true;
        TextView r13 = this.r;
        if (r13 == null) goto L22;
        r13.setVisibility(0);
    L22:
        SelfDoubleView r14 = this.o;
        if (r14 == null) goto L26;
        r14.setVisibility(0);
    L26:
        View r15 = this.p;
        if (r15 == null) goto L30;
        r15.setVisibility(0);
    L30:
        SelfDoubleView r16 = this.o;
        if (r16 == null) goto L33;
        r16.qc(true, 1);
    L33:
        SelfDoubleView r17 = this.o;
        if (r17 == null) goto L36;
        r17.setNoDoubleVisibility(4);
    L36:
        ImageView r18 = this.q;
        if (r18 == null) goto L39;
        r18.setVisibility(0);
        ObjectAnimator r19 = com.yy.base.ani.g.d(r18, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat("scaleX", new float[]{1.1f, 0.9f, 1.1f}), PropertyValuesHolder.ofFloat("scaleY", new float[]{1.1f, 0.9f, 1.1f})});
        Intrinsics.checkNotNullExpressionValue(r19, "ofPropertyValuesHolder(it, scaleX, scaleY)");
        r19.setDuration(800);
        r19.setRepeatCount(3);
        r19.start();
    L39:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20030225").p("function_id", "dou_new_guide_show"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Fc(long r8) {
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        BaseUserView r1 = this.k;
        boolean r2 = true;
        if (r1 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        T r4 = 0;
        r4 = 0;
        r4 = 0;
        r4 = 0;
        if (r3 == false) goto L14;
        BaseUserView r9 = this.k;
        if (r9 == null) goto L13;
    L12:
        r4 = r9.getUserAvatar();
    L13:
        r0.element = r4;
    L44:
        post(new com.yy.hiyo.coins.gamecoins.view.b(this, r0));
        return;
    L14:
        BaseUserView r5 = this.f;
        if (r5 != null) goto L17;
    L19:
        boolean r6 = false;
    L20:
        if (r6 == false) goto L24;
        r9 = this.f;
        if (r9 == null) goto L13;
    L24:
        BaseUserView r7 = this.l;
        if (r7 != null) goto L27;
    L29:
        boolean r10 = false;
    L30:
        if (r10 == false) goto L34;
        r9 = this.l;
        if (r9 == null) goto L13;
    L34:
        BaseUserView r11 = this.g;
        if (r11 != null) goto L37;
    L39:
        r2 = false;
    L40:
        if (r2 == false) goto L44;
        r9 = this.g;
        if (r9 == null) goto L13;
    L37:
        if (r8 != r11.getTargetUid()) goto L39;
    L27:
        if (r8 != r7.getTargetUid()) goto L29;
        r10 = true;
        goto L30
    L17:
        if (r8 != r5.getTargetUid()) goto L19;
        r6 = true;
        goto L20
    L5:
        if (r8 != r1.getTargetUid()) goto L7;
        r3 = true;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void Ic(c r1, Ref$ObjectRef r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$tempView");
        CoinEnterPoolAnimView r0 = r1.n;
        if (r0 == null) goto L6;
        com.yy.hiyo.coins.gamecoins.interfaces.a r3 = r1.h;
        Intrinsics.e(r3);
        r0.jc(r3.getAmountView(), (View) r2.element);
        return;
    }

    public static /* synthetic */ void gc(c r0, Ref$ObjectRef r1) {
        Ic(r0, r1);
    }

    public static /* synthetic */ void hc(c r0) {
        Bc(r0);
    }

    public static final /* synthetic */ RecycleImageView jc(c r0) {
        return r0.s;
    }

    public static final /* synthetic */ String lc(c r0) {
        return r0.a;
    }

    public static final /* synthetic */ void mc(c r0, List r1) {
        r0.xc(r1);
    }

    private final void pc(com.yy.hiyo.dyres.inner.d r4, com.yy.hiyo.dyres.inner.d r5) {
        ArrayList r0 = new ArrayList();
        DyResLoader r1 = DyResLoader.a;
        r1.c(r4, new a(r0, this));
        r1.c(r5, new b(r0, this));
    }

    private final void qc() {
        com.yy.hiyo.dyres.inner.d r0 = DR.bg_game_coins_result;
        if (this.y == false) goto L5;
        r0 = DR.bg_game_coins_result_land;
    L5:
        RecycleImageView r1 = this.s;
        if (r1 == null) goto L8;
        r1.setBackgroundColor(x0.b(R.color.color_coins_game_bg));
    L8:
        DyResLoader r2 = DyResLoader.a;
        Intrinsics.checkNotNullExpressionValue(r0, "resName");
        r2.c(r0, new C1781c(this));
    }

    private final void uc() {
        com.yy.hiyo.dyres.inner.d r0 = com.yy.hiyo.coins.h.e;
        Intrinsics.checkNotNullExpressionValue(r0, "icon_gamecoins_desk_1");
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.coins.h.f;
        Intrinsics.checkNotNullExpressionValue(r1, "icon_gamecoins_desk_2");
        if (this.y == false) goto L5;
        r0 = com.yy.hiyo.coins.h.g;
        Intrinsics.checkNotNullExpressionValue(r0, "icon_gamecoins_desk_land_1");
        r1 = com.yy.hiyo.coins.h.h;
        Intrinsics.checkNotNullExpressionValue(r1, "icon_gamecoins_desk_land_2");
    L5:
        pc(r0, r1);
    }

    private final void xc(List<Bitmap> r6) {
        if (r6.size() != 0) goto L6;
        return;
    L6:
        if (r6.size() != 1) goto L12;
        Bitmap r7 = r6.get(0);
        ImageView r0 = this.t;
        if (r0 == null) goto L22;
        r0.setImageBitmap(r7);
        return;
    L22:
        return;
    L12:
        if (r6.size() < 2) goto L23;
        BitmapDrawable r1 = new BitmapDrawable(getResources(), r6.get(0));
        BitmapDrawable r3 = new BitmapDrawable(getResources(), r6.get(1));
        AnimationDrawable r8 = new AnimationDrawable();
        r8.addFrame(r1, 300);
        r8.addFrame(r3, 300);
        r8.setOneShot(false);
        ImageView r2 = this.t;
        if (r2 == null) goto L16;
        r2.setImageDrawable(null);
    L16:
        ImageView r4 = this.t;
        if (r4 == null) goto L20;
        r4.setBackground(r8);
    L20:
        r8.start();
        return;
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void A9(long r6, @NotNull com.yy.hiyo.coins.gamecoins.bean.a r8) {
        Intrinsics.checkNotNullParameter(r8, "result");
        KeyEvent.Callback r0 = findViewWithTag(Long.valueOf(r6));
        if ((r0 instanceof com.yy.hiyo.coins.gamecoins.interfaces.i) == false) goto L5;
        com.yy.hiyo.coins.gamecoins.interfaces.i r1 = (com.yy.hiyo.coins.gamecoins.interfaces.i) r0;
    L6:
        if (r1 != null) goto L8;
    L12:
        com.yy.hiyo.coins.gamecoins.interfaces.a r2 = this.h;
        if (r2 == null) goto L15;
        r2.s9(r8.c(), r8.a());
    L15:
        SelfDoubleView r3 = this.i;
        if (r3 == null) goto L18;
        r3.qc(false, 0);
    L18:
        CoinGradeMultipleView r4 = this.j;
        if (r4 == null) goto L30;
        com.yy.hiyo.coins.gamecoins.interfaces.c r5 = this.v;
        if (r5 == null) goto L23;
        int r7 = r5.b();
    L24:
        com.yy.hiyo.coins.gamecoins.interfaces.c r9 = this.v;
        if (r9 == null) goto L27;
        long r10 = r9.e();
    L28:
        r4.H(r7, r10, 0);
        goto L30
    L27:
        r10 = 0;
        goto L28
    L23:
        r7 = 0;
    L30:
        if (this.w == r8.c()) goto L35;
        int r11 = r8.c();
        this.w = r11;
        com.yy.hiyo.coins.gamecoins.interfaces.a r12 = this.h;
        if (r12 == null) goto L34;
        r12.L8(r11);
    L34:
        Fc(r6);
    L35:
        com.yy.hiyo.coins.gamecoins.interfaces.c r13 = this.v;
        boolean r14 = true;
        if (r13 != null) goto L38;
    L40:
        r14 = false;
    L41:
        if (r14 == false) goto L43;
        Ac();
        return;
    L43:
        com.yy.base.logger.m.l(this.a, "anim not finish", new Object[0]);
        return;
    L38:
        if (r13.f() != true) goto L40;
    L8:
        if (r8.b() == false) goto L10;
        int r15 = 2;
    L11:
        r1.D5(r15, r8);
        goto L12
    L10:
        r15 = 3;
        goto L11
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void Cb(@NotNull List<com.yy.hiyo.coins.gamecoins.bean.b> r10) {
        Intrinsics.checkNotNullParameter(r10, "user");
        ArrayList r0 = new ArrayList();
        int r1 = r10.size();
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        long r4 = r10.get(r3).b().uid;
        long r6 = com.yy.appbase.account.b.n();
        com.yy.hiyo.coins.gamecoins.bean.b r5 = r10.get(r3);
        if (r4 != r6) goto L7;
        r0.add(0, r5);
    L8:
        r3 = r3 + 1;
        goto L3
    L7:
        r0.add(r5);
        goto L8
    L9:
        int r11 = r0.size();
    L10:
        if (r2 >= r11) goto L48;
        Boolean r7 = null;
        BaseUserView r8 = null;
        r8 = null;
        r8 = null;
        if (r2 != 0) goto L14;
        r8 = this.g;
    L42:
        if (r8 == null) goto L44;
        r8.lc(((com.yy.hiyo.coins.gamecoins.bean.b) r0.get(r2)).b(), ((com.yy.hiyo.coins.gamecoins.bean.b) r0.get(r2)).a());
    L44:
        if (r8 == null) goto L47;
        r8.setTag(Long.valueOf(((com.yy.hiyo.coins.gamecoins.bean.b) r0.get(r2)).b().uid));
    L47:
        r2 = r2 + 1;
        goto L10
    L14:
        if (r2 != 1) goto L16;
        com.yy.hiyo.coins.gamecoins.bean.c r9 = this.b;
        if (r9 == null) goto L38;
        r7 = Boolean.valueOf(r9.c());
    L38:
        if (Intrinsics.c(r7, Boolean.TRUE) == false) goto L40;
        r8 = this.k;
    L40:
        r8 = this.f;
        goto L42
    L16:
        if (r2 != 2) goto L18;
        com.yy.hiyo.coins.gamecoins.bean.c r12 = this.b;
        if (r12 == null) goto L30;
        Boolean r13 = Boolean.valueOf(r12.c());
    L32:
        if (Intrinsics.c(r13, Boolean.TRUE) == false) goto L42;
    L30:
        r13 = null;
        goto L32
    L18:
        if (r2 != 3) goto L42;
        com.yy.hiyo.coins.gamecoins.bean.c r14 = this.b;
        if (r14 == null) goto L23;
        Boolean r15 = Boolean.valueOf(r14.c());
    L25:
        if (Intrinsics.c(r15, Boolean.TRUE) == false) goto L42;
        r8 = this.l;
        goto L42
    L23:
        r15 = null;
        goto L25
    }

    public void G4(int r5, @NotNull GameInfo r6, @NotNull com.yy.hiyo.coins.gamecoins.interfaces.c r7) {
        Intrinsics.checkNotNullParameter(r6, "gInfo");
        Intrinsics.checkNotNullParameter(r7, "callBack");
        this.v = r7;
        this.b = getViewConfig();
        LayoutInflater r8 = LayoutInflater.from(getContext());
        com.yy.hiyo.coins.gamecoins.bean.c r0 = this.b;
        if (r0 == null) goto L5;
        Integer r1 = Integer.valueOf(r0.a());
    L6:
        Intrinsics.e(r1);
        r8.inflate(r1.intValue(), this);
        CoinEnterPoolAnimView r9 = new CoinEnterPoolAnimView(getContext());
        this.n = r9;
        addView(r9, new FrameLayout.LayoutParams(-1, -1));
        YYTextView r10 = (YYTextView) findViewById(R.id.tv_game_name);
        this.c = r10;
        FontUtils.d(r10, FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        this.d = (RecycleImageView) findViewById(R.id.iv_bg);
        this.f = (BaseUserView) findViewById(R.id.uv_top);
        this.g = (BaseUserView) findViewById(R.id.uv_bottom);
        this.h = getBettingAmount();
        this.i = (SelfDoubleView) findViewById(R.id.sdv);
        this.k = (BaseUserView) findViewById(R.id.uv_left);
        this.l = (BaseUserView) findViewById(R.id.uv_right);
        this.m = getDoubleResult();
        this.o = (SelfDoubleView) findViewById(R.id.guide_sdv);
        this.p = findViewById(R.id.guide_shadow);
        this.q = (ImageView) findViewById(R.id.guide_finger_tab);
        this.r = (TextView) findViewById(R.id.tv_guide_double_tip);
        this.t = (ImageView) findViewById(R.id.desk);
        this.s = (RecycleImageView) findViewById(R.id.iv_coin_bg);
        this.j = (CoinGradeMultipleView) findViewById(R.id.cgmv_multiple);
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).GD(this.d, r6.getGid());
        YYTextView r11 = this.c;
        if (r11 == null) goto L10;
        r11.setText(x0.l(R.string.title_coin_game_name, new Object[]{r6.getGname()}));
    L10:
        BaseUserView r12 = this.g;
        if (r12 == null) goto L13;
        r12.mc(0);
    L13:
        BaseUserView r13 = this.f;
        if (r13 == null) goto L16;
        r13.mc(0);
    L16:
        BaseUserView r14 = this.k;
        if (r14 == null) goto L19;
        r14.mc(0);
    L19:
        BaseUserView r15 = this.l;
        if (r15 == null) goto L22;
        r15.mc(0);
    L22:
        com.yy.hiyo.coins.gamecoins.interfaces.b r16 = this.m;
        if (r16 == null) goto L25;
        r16.N0();
    L25:
        SelfDoubleView r17 = this.i;
        if (r17 == null) goto L28;
        r17.setGameCoinDoubleCallback(r7);
    L28:
        CoinGradeMultipleView r18 = this.j;
        if (r18 == null) goto L32;
        r18.setCallback(r7);
    L32:
        SelfDoubleView r19 = this.o;
        if (r19 == null) goto L35;
        r19.setGameCoinDoubleCallback(r7);
    L35:
        SelfDoubleView r20 = this.o;
        if (r20 == null) goto L39;
        r20.setGuideDouble(true);
    L39:
        this.y = wc();
        qc();
        uc();
        Ec(false);
        Cc(false);
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void Hb(int r2, int r3, int r4) {
        com.yy.hiyo.coins.gamecoins.interfaces.a r0 = this.h;
        if (r0 == null) goto L5;
        r0.N0();
    L5:
        com.yy.hiyo.coins.gamecoins.interfaces.b r1 = this.m;
        if (r1 == null) goto L8;
        r1.K9(r3, r4, r2);
    L8:
        com.yy.hiyo.coins.gamecoins.interfaces.b r5 = this.m;
        if (r5 == null) goto L11;
        r5.ca();
    L11:
        BaseUserView r6 = this.f;
        if (r6 == null) goto L14;
        r6.mc(0);
    L14:
        BaseUserView r7 = this.l;
        if (r7 == null) goto L17;
        r7.mc(0);
    L17:
        BaseUserView r8 = this.g;
        if (r8 == null) goto L20;
        r8.mc(0);
    L20:
        BaseUserView r9 = this.k;
        if (r9 == null) goto L23;
        r9.mc(0);
    L23:
        SelfDoubleView r10 = this.i;
        if (r10 == null) goto L27;
        r10.setVisibility(4);
    L27:
        CoinGradeMultipleView r11 = this.j;
        if (r11 == null) goto L31;
        r11.setVisibility(8);
    L31:
        Cc(true);
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void J6(boolean r4, long r5, int r7) {
        long r0 = com.yy.appbase.account.b.n();
        SelfDoubleView r1 = this.i;
        if (r5 != r0) goto L7;
        if (r1 == null) goto L6;
        r1.qc(r4, 1);
    L6:
        Ec(true);
    L9:
        BaseUserView r6 = (BaseUserView) findViewWithTag(Long.valueOf(r5));
        if (r6 == null) goto L13;
        r6.mc(1);
        return;
    L13:
        return;
    L7:
        if (r1 == null) goto L9;
        r1.qc(r4, 0);
        goto L9
    }

    @Nullable
    protected final com.yy.hiyo.coins.gamecoins.interfaces.a getBatAmountView() {
        return this.h;
    }

    @NotNull
    public com.yy.hiyo.coins.gamecoins.interfaces.a getBettingAmount() {
        KeyEvent.Callback r0 = findViewById(R.id.bav);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById<BettingAmountView>(R.id.bav)");
        return (com.yy.hiyo.coins.gamecoins.interfaces.a) r0;
    }

    @NotNull
    public com.yy.hiyo.coins.gamecoins.interfaces.b getDoubleResult() {
        KeyEvent.Callback r0 = findViewById(R.id.drv);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById<DoubleResultView>(R.id.drv)");
        return (com.yy.hiyo.coins.gamecoins.interfaces.b) r0;
    }

    @Nullable
    protected final com.yy.hiyo.coins.gamecoins.interfaces.b getDoubleResultView() {
        return this.m;
    }

    @Nullable
    protected final YYTextView getTvName() {
        return this.c;
    }

    @NotNull
    public abstract com.yy.hiyo.coins.gamecoins.bean.c getViewConfig();

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void o7() {
        com.yy.base.logger.m.l(this.a, "windowAnimFinish", new Object[0]);
        Ac();
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void p5() {
        if (d1.g("key_gamecoins_double_show_guide", true) == false) goto L19;
        Ec(false);
        SelfDoubleView r1 = this.i;
        if (r1 == null) goto L7;
        r1.qc(false, 0);
    L7:
        CoinGradeMultipleView r2 = this.j;
        if (r2 == null) goto L20;
        com.yy.hiyo.coins.gamecoins.interfaces.c r3 = this.v;
        if (r3 == null) goto L12;
        int r4 = r3.b();
    L13:
        com.yy.hiyo.coins.gamecoins.interfaces.c r5 = this.v;
        if (r5 == null) goto L16;
        long r6 = r5.e();
    L17:
        r2.H(r4, r6, 0);
        return;
    L16:
        r6 = 0;
        goto L17
    L12:
        r4 = 0;
        goto L13
    L20:
        return;
    }

    protected final void setBatAmountView(@Nullable com.yy.hiyo.coins.gamecoins.interfaces.a r1) {
        this.h = r1;
    }

    protected final void setDoubleResultView(@Nullable com.yy.hiyo.coins.gamecoins.interfaces.b r1) {
        this.m = r1;
    }

    public void setGameHistory(@NotNull List<? extends GameHistoryBean> r1) {
        com.yy.hiyo.coins.gamecoins.interfaces.d.a.a(this, r1);
    }

    protected final void setTvName(@Nullable YYTextView r1) {
        this.c = r1;
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void u0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tips");
        com.yy.hiyo.coins.gamecoins.interfaces.a r0 = this.h;
        if (r0 == null) goto L6;
        r0.u0(r2);
        return;
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void u4(int r5, long r6, long r8) {
        long r0 = com.yy.appbase.account.b.n();
        CoinGradeMultipleView r1 = this.j;
        if (r8 != r0) goto L7;
        if (r1 == null) goto L6;
        r1.H(r5, r6, 1);
    L6:
        Ec(true);
    L9:
        BaseUserView r7 = (BaseUserView) findViewWithTag(Long.valueOf(r8));
        if (r7 == null) goto L13;
        r7.mc(1);
        return;
    L13:
        return;
    L7:
        if (r1 == null) goto L9;
        r1.H(r5, r6, 0);
        goto L9
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void ub(long r2, long r4) {
        View r3 = findViewWithTag(Long.valueOf(r2));
        YYTextView r0 = null;
        if ((r3 instanceof BaseUserView) == false) goto L5;
        BaseUserView r5 = (BaseUserView) r3;
    L6:
        if (r5 == null) goto L8;
        r0 = r5.getCoins();
    L8:
        if (r0 == null) goto L12;
        r0.setText(String.valueOf(r4));
        return;
    L12:
        return;
    L5:
        r5 = null;
        goto L6
    }

    public abstract boolean wc();

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void z8(int r2, int r3) {
        com.yy.hiyo.coins.gamecoins.interfaces.b r0 = this.m;
        if (r0 == null) goto L6;
        r0.g4(r2, r3);
        return;
    }
}
