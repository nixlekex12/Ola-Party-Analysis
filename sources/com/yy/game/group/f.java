package com.yy.game.group;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.DecodeFormat;
import com.hiyo.hgimage.api.ImageData;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.TeamMatchGameGroupThemeConfig;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.game.base.bean.GameGroupEnterParams;
import com.yy.hiyo.mvp.base.PageMvpContext;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends com.yy.framework.core.ui.l {
    private final View a;
    private boolean b;

    @NotNull
    private GameGroupEnterParams c;

    @NotNull
    private PageMvpContext d;

    @NotNull
    private final LinearLayout.LayoutParams f;

    @NotNull
    private final LinearLayout.LayoutParams g;

    @Nullable
    private Drawable h;

    @Nullable
    private Drawable i;
    private int j;
    private int k;

    @Nullable
    private TextView l;

    @Nullable
    private TextView m;

    @Nullable
    private TextView n;

    @Nullable
    private ViewPager o;

    @Nullable
    private TeamMatchGameGroupThemeConfig p;

    public static final class a implements com.yy.base.imageloader.g.d {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r3) {
            if (r3 == null) goto L8;
            f r0 = this.a;
            f.f0(r0, new BitmapDrawable(r3));
            TextView r4 = f.Z(r0);
            if (r4 == null) goto L9;
            r4.setBackground(f.c0(r0));
            return;
        L9:
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public static final class b implements com.yy.base.imageloader.g.d {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r3) {
            if (r3 == null) goto L8;
            f r0 = this.a;
            f.d0(r0, new BitmapDrawable(r3));
            TextView r4 = f.Y(r0);
            if (r4 == null) goto L9;
            r4.setBackground(f.b0(r0));
            return;
        L9:
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public f(@NotNull Context r3, @NotNull GameGroupEnterParams r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "params");
        super(r3);
        if (r5 == false) goto L5;
        int r0 = R.layout.window_game_group_land;
    L6:
        View r6 = View.inflate(r3, r0, null);
        this.a = r6;
        this.b = r5;
        this.c = r4;
        this.d = PageMvpContext.k.c(this);
        this.f = new LinearLayout.LayoutParams(w0.d(125.0f), w0.d(39.0f));
        this.g = new LinearLayout.LayoutParams(w0.d(158.0f), w0.d(46.0f));
        this.j = Color.parseColor("#FFFFFF");
        this.k = Color.parseColor("#142153");
        setContent(r6, new RelativeLayout.LayoutParams(-1, -1));
        setCanHideOutside(false);
        setCanKeyback(true);
        g0();
        m0();
        i0();
        h0();
        ViewPager r7 = this.o;
        Intrinsics.e(r7);
        r7.setAdapter(new com.yy.game.group.a(this.c, this.d));
        return;
    L5:
        r0 = R.layout.window_game_group;
        goto L6
    }

    public static /* synthetic */ void U(f r0, View r1) {
        q0(r0, r1);
    }

    public static /* synthetic */ void V(f r0, View r1) {
        p0(r0, r1);
    }

    public static /* synthetic */ void W(f r0, View r1) {
        o0(r0, r1);
    }

    public static /* synthetic */ void X(f r0, View r1) {
        n0(r0, r1);
    }

    public static final /* synthetic */ TextView Y(f r0) {
        return r0.m;
    }

    public static final /* synthetic */ TextView Z(f r0) {
        return r0.l;
    }

    public static final /* synthetic */ Drawable b0(f r0) {
        return r0.i;
    }

    public static final /* synthetic */ Drawable c0(f r0) {
        return r0.h;
    }

    public static final /* synthetic */ void d0(f r0, Drawable r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void f0(f r0, Drawable r1) {
        r0.h = r1;
    }

    private final void g0() {
        this.o = (ViewPager) findViewById(R.id.viewPager);
        this.l = (TextView) findViewById(R.id.btnRecommend);
        this.m = (TextView) findViewById(R.id.btnMyChannel);
        this.n = (TextView) findViewById(R.id.tvCreateChannel);
        TextView r0 = this.l;
        TextPaint r1 = null;
        if (r0 == null) goto L5;
        TextPaint r2 = r0.getPaint();
    L7:
        if (r2 == null) goto L10;
        r2.setFakeBoldText(true);
    L10:
        TextView r3 = this.m;
        if (r3 == null) goto L13;
        r1 = r3.getPaint();
    L13:
        if (r1 == null) goto L17;
        r1.setFakeBoldText(true);
        return;
    L17:
        return;
    L5:
        r2 = null;
        goto L7
    }

    private final void h0() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_MATCH_ROOM_GAME_GROUP_THEME);
        if ((r0 instanceof TeamMatchGameGroupThemeConfig) == false) goto L5;
        this.p = (TeamMatchGameGroupThemeConfig) r0;
    L5:
        TeamMatchGameGroupThemeConfig r1 = this.p;
        if (r1 == null) goto L79;
        TextView r2 = this.l;
        String r3 = null;
        if (r2 == null) goto L10;
        Context r4 = r2.getContext();
    L11:
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r5 = r1.a(this.c.getGameId());
        if (r5 == null) goto L14;
        String r6 = r5.getGame_group_tab_select();
    L15:
        ImageData.Builder<Bitmap> r7 = com.yy.base.imageloader.g.t0(r4, r6, new a(this)).y(w0.d(158.0f), w0.d(46.0f));
        DecodeFormat r8 = DecodeFormat.PREFER_ARGB_8888;
        r7.u(r8).m();
        TextView r9 = this.m;
        if (r9 == null) goto L18;
        Context r10 = r9.getContext();
    L19:
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r11 = r1.a(this.c.getGameId());
        if (r11 == null) goto L22;
        String r12 = r11.getGame_group_tab_unselect();
    L23:
        com.yy.base.imageloader.g.t0(r10, r12, new b(this)).y(w0.d(134.0f), w0.d(39.0f)).u(r8).m();
        View r13 = findViewById(R.id.btnCreateGroup);
        YYImageView r14 = (YYImageView) findViewById(R.id.ivPlus);
        RecycleImageView r15 = (RecycleImageView) findViewById(R.id.contentLayout);
        YYImageView r16 = (YYImageView) findViewById(R.id.bottomLayout);
        i r17 = i.a;
        if (r13 == null) goto L26;
        Context r18 = r13.getContext();
    L27:
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r19 = r1.a(this.c.getGameId());
        if (r19 == null) goto L30;
        String r20 = r19.getBtn_game_create_group_9();
    L31:
        r17.c(r18, r20, r13);
        if (r14 == null) goto L34;
        Context r21 = r14.getContext();
    L35:
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r22 = r1.a(this.c.getGameId());
        if (r22 == null) goto L38;
        String r23 = r22.getGame_group_img_plus();
    L39:
        r17.a(r21, r23, r14);
        if (this.b == false) goto L44;
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r24 = r1.a(this.c.getGameId());
        if (r24 == null) goto L47;
        String r25 = r24.getGame_group_page_bg_top_land();
    L48:
        com.yy.base.imageloader.g.Q(r15, r25);
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r26 = r1.a(this.c.getGameId());
        if (r26 == null) goto L51;
        String r27 = r26.getGame_group_page_bg_bottom();
    L52:
        com.yy.base.imageloader.g.Q(r16, r27);
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r28 = r1.a(this.c.getGameId());     // Catch: Exception -> L74
        if (r28 == null) goto L56;
        String r29 = r28.getTab_text_select_color();     // Catch: Exception -> L74
    L57:
        this.j = Color.parseColor(r29);     // Catch: Exception -> L74
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r30 = r1.a(this.c.getGameId());     // Catch: Exception -> L74
        if (r30 == null) goto L60;
        String r31 = r30.getTab_text_normal_color();     // Catch: Exception -> L74
    L61:
        this.k = Color.parseColor(r31);     // Catch: Exception -> L74
        TextView r32 = this.l;     // Catch: Exception -> L74
        if (r32 == null) goto L64;
        r32.setTextColor(this.j);     // Catch: Exception -> L74
    L64:
        TextView r33 = this.m;     // Catch: Exception -> L74
        if (r33 == null) goto L67;
        r33.setTextColor(this.k);     // Catch: Exception -> L74
    L67:
        TextView r34 = this.n;     // Catch: Exception -> L74
        if (r34 == null) goto L80;
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r35 = r1.a(this.c.getGameId());     // Catch: Exception -> L74
        if (r35 == null) goto L72;
        r3 = r35.getCreate_channel_text_color();     // Catch: Exception -> L74
    L72:
        r34.setTextColor(Color.parseColor(r3));     // Catch: Exception -> L74
        Unit r36 = Unit.a;     // Catch: Exception -> L74
        return;
    L80:
        return;
    L60:
        r31 = null;
        goto L61
    L56:
        r29 = null;
    L74:
        e = move-exception;
        com.yy.base.logger.m.e("GameGroupRecommendVH", e);
        Unit r37 = Unit.a;
        return;
    L51:
        r27 = null;
    L47:
        r25 = null;
        goto L48
    L44:
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r38 = r1.a(this.c.getGameId());
        if (r38 == null) goto L47;
        r25 = r38.getGame_group_page_bg_top();
        goto L48
    L38:
        r23 = null;
        goto L39
    L34:
        r21 = null;
        goto L35
    L30:
        r20 = null;
        goto L31
    L26:
        r18 = null;
        goto L27
    L22:
        r12 = null;
        goto L23
    L18:
        r10 = null;
        goto L19
    L14:
        r6 = null;
        goto L15
    L10:
        r4 = null;
        goto L11
    }

    private final void i0() {
        this.f.gravity = 80;
        this.g.gravity = 48;
    }

    private final void j0() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.G;
        com.yy.hiyo.channel.base.bean.create.a r1 = com.yy.hiyo.channel.base.bean.create.a.b("", 19);
        r1.t = 15;
        r1.L = this.c.getGameId();
        r1.v = "hago.channel";
        r0.obj = r1;
        v.r().v(r0);
    }

    private final void k0(int r6) {
        TextView r3 = this.l;
        if (r6 != 0) goto L9;
        if (r3 == null) goto L6;
        r3.setLayoutParams(this.g);
        r3.setBackground(this.h);
        r3.setTextColor(this.j);
        r3.setTextSize(2, 12.0f);
    L6:
        TextView r0 = this.m;
        if (r0 == null) goto L14;
        r0.setLayoutParams(this.f);
        r0.setBackground(this.i);
        r0.setTextColor(this.k);
        r0.setTextSize(2, 10.0f);
    L14:
        ViewPager r1 = this.o;
        if (r1 == null) goto L18;
        r1.setCurrentItem(r6, false);
        return;
    L18:
        return;
    L9:
        if (r3 == null) goto L11;
        r3.setLayoutParams(this.f);
        r3.setBackground(this.i);
        r3.setTextColor(this.k);
        r3.setTextSize(2, 10.0f);
    L11:
        TextView r2 = this.m;
        if (r2 == null) goto L14;
        r2.setLayoutParams(this.g);
        r2.setBackground(this.h);
        r2.setTextColor(this.j);
        r2.setTextSize(2, 12.0f);
        goto L14
    }

    private final void m0() {
        TextView r0 = this.l;
        Intrinsics.e(r0);
        r0.setOnClickListener(new com.yy.game.group.b(this));
        TextView r1 = this.m;
        Intrinsics.e(r1);
        r1.setOnClickListener(new c(this));
        YYView r2 = (YYView) findViewById(R.id.closeBtn);
        if (r2 == null) goto L5;
        r2.setOnClickListener(new d(this));
    L5:
        findViewById(R.id.btnCreateGroup).setOnClickListener(new e(this));
    }

    private static final void n0(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.k0(0);
    }

    private static final void o0(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.k0(1);
    }

    private static final void p0(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.hide(false);
        r0.d.onDestroy();
        r0.d.getViewModelStore().a();
    }

    private static final void q0(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.j0();
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
