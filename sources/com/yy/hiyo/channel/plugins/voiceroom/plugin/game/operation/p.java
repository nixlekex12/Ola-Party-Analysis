package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.operation;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.y;
import com.yy.appbase.util.u;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.x2;
import com.yy.weight.image.RoundConerImageView;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class p extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.plugins.game.databinding.c d;

    @Nullable
    private GameOperationPresenter f;

    @Nullable
    private ViewStub g;

    @Nullable
    private View h;

    @Nullable
    private RoundConerImageView i;

    public p(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.game.databinding.c r6 = com.yy.hiyo.channel.plugins.game.databinding.c.b(r1, this);     // Catch: Exception -> L5
    L7:
        this.d = r6;
        this.g = (ViewStub) findViewById(R.id.vs_family_party);
        setMinHeight(w0.d(40.0f));
        r6.i.setOnClickListener(new j(this));
        r6.d.setOnClickListener(new k(this));
        r6.m.setOnClickListener(new l(this));
        r6.c.setOnClickListener(new m(this));
        r6.f.setOnClickListener(new n(this));
        r6.g.setOnClickListener(new o(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.channel.plugins.game.databinding.c.b(r7, this);
        goto L7
    }

    public static /* synthetic */ void B3(p r0, View r1) {
        H3(r0, r1);
    }

    private static final void C3(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        GameOperationPresenter r2 = r0.f;
        if (r2 == null) goto L6;
        r2.Lf();
        return;
    }

    private static final void D3(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        GameOperationPresenter r2 = r0.f;
        if (r2 == null) goto L6;
        r2.Kf();
        return;
    }

    private static final void H3(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        GameOperationPresenter r2 = r0.f;
        if (r2 == null) goto L5;
        r2.Mf();
    L5:
        r0.Q3();
    }

    private static final void J3(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        GameOperationPresenter r2 = r0.f;
        if (r2 == null) goto L6;
        r2.If();
        return;
    }

    private static final void K3(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        GameOperationPresenter r2 = r0.f;
        if (r2 == null) goto L6;
        r2.Yf();
        return;
    }

    private static final void L3(p r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        GameOperationPresenter r3 = r1.f;
        if (r3 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r3.Zf(r2);
        return;
    }

    private static final void O3(p r18) {
        Intrinsics.checkNotNullParameter(r18, "this$0");
        YYLinearLayout r2 = r18.d.i;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.matchLayout");
        Context r3 = r18.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        String r4 = x0.k(R.string.tips_assist_game_quick_match_tips);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.tips_…st_game_quick_match_tips)");
        com.yy.appbase.ui.widget.bubble.a.d(r2, r3, r4, com.yy.base.utils.i.e("#00d672"), 3000, 0, w0.d(5.0f), 4, 2, 0, 0, 0, null, 7680, null);
    }

    private final void Q3() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60129334").p("function_id", "invite_player_click");
        GameOperationPresenter r1 = this.f;
        if (r1 == null) goto L5;
        String r2 = r1.Nf();
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("gid", r2));
        return;
    L5:
        r2 = null;
        goto L6
    }

    private static final void V3(p r18) {
        Intrinsics.checkNotNullParameter(r18, "this$0");
        if (u.j(r18.d.m) == false) goto L6;
        return;
    L6:
        if (r18.d.m.getVisibility() != 0) goto L13;
        RecycleImageView r2 = r18.d.m;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.shareIv");
        Context r3 = r18.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        String r4 = x0.k(R.string.tips_assist_game_invite_tips);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.tips_assist_game_invite_tips)");
        com.yy.appbase.ui.widget.bubble.a.d(r2, r3, r4, com.yy.base.utils.i.e("#ffffff"), 3500, 0, w0.d(5.0f), 4, 2, 0, -16777216, 0, null, 6144, null);
        d1.w("key_assist_game_show_invite" + com.yy.appbase.account.b.n(), Calendar.getInstance().get(6));
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("60129334").p("function_id", "invite_player_show");
        GameOperationPresenter r0 = r18.f;
        if (r0 == null) goto L10;
        String r5 = r0.Nf();
    L11:
        com.yy.yylite.commonbase.hiido.i.O(r1.p("gid", r5));
        return;
    L10:
        r5 = null;
        goto L11
    }

    public static /* synthetic */ void r3(p r0) {
        O3(r0);
    }

    public static /* synthetic */ void s3(p r0, View r1) {
        D3(r0, r1);
    }

    private static final void setFamilyPartyShow$lambda$7$lambda$6(View r1) {
        Intrinsics.checkNotNullParameter(r1, "$it");
        r1.requestFocus();
    }

    public static /* synthetic */ void t3(p r0, View r1) {
        J3(r0, r1);
    }

    public static /* synthetic */ void u3(p r0, View r1) {
        L3(r0, r1);
    }

    public static /* synthetic */ void v3(p r0, View r1) {
        K3(r0, r1);
    }

    public static /* synthetic */ void w3(View r0) {
        setFamilyPartyShow$lambda$7$lambda$6(r0);
    }

    public static /* synthetic */ void y3(p r0, View r1) {
        C3(r0, r1);
    }

    public static /* synthetic */ void z3(p r0) {
        V3(r0);
    }

    public final void M3() {
        if (u.j(this) == false) goto L5;
        return;
    L5:
        this.d.d.setVisibility(0);
        this.d.i.setVisibility(8);
        this.d.k.setVisibility(0);
    }

    public final void N3(boolean r5, boolean r6) {
        if (u.j(this.d.l) == false) goto L6;
        return;
    L6:
        if (r5 == false) goto L8;
        this.d.l.setText(x0.k(R.string.btn_assist_game_cancel_match));
        this.d.b.setVisibility(0);
        this.d.h.setVisibility(8);
        this.d.j.setVisibility(0);
        com.yy.framework.core.ui.svga.i.n(this.d.j, x2.b.f(), true, R.drawable.icon_assist_game_match, R.drawable.icon_assist_game_match);
        return;
    L8:
        this.d.l.setText(x0.k(R.string.btn_assist_game_quick_match));
        this.d.b.setVisibility(8);
        this.d.h.setVisibility(0);
        this.d.j.setVisibility(8);
        if (r6 == true) goto L11;
        return;
    L11:
        if (d1.g("key_assist_game_match_tips", true) == false) goto L16;
        d1.u("key_assist_game_match_tips", false);
        this.d.i.post(new h(this));
        return;
    }

    public final void P3(boolean r3) {
        if (u.j(this) == false) goto L6;
        return;
    L6:
        if (r3 == false) goto L8;
        this.d.d.setVisibility(0);
        this.d.i.setVisibility(0);
        this.d.k.setVisibility(8);
        return;
    L8:
        this.d.d.setVisibility(8);
        this.d.i.setVisibility(8);
        this.d.k.setVisibility(0);
    }

    public final void R3() {
        this.d.f.setVisibility(0);
        y.a r0 = y.b;
        GameOperationPresenter r1 = this.f;
        if (r1 == null) goto L5;
        String r2 = r1.Nf();
    L6:
        String r3 = r0.a(r2);
        if (TextUtils.isEmpty(r3) == true) goto L10;
        com.yy.base.imageloader.g.Q(this.d.f, r3);
        return;
    L10:
        return;
    L5:
        r2 = null;
        goto L6
    }

    public final void S3() {
        RecycleImageView r0 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.gameGiftSettingsIv");
        com.yy.weight.extensions.k.Y(r0);
    }

    public final void T3() {
        com.yy.base.taskexecutor.u.X(new g(this), 3000);
    }

    public final void V4(boolean r3, @Nullable String r4) {
        ViewStub r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        Intrinsics.e(r0);
        if (r0.getParent() == null) goto L13;
        if (r3 == false) goto L22;
        ViewStub r5 = this.g;
        Intrinsics.e(r5);
        View r6 = r5.inflate();
        this.h = r6;
        if (r6 == null) goto L11;
        RoundConerImageView r7 = (RoundConerImageView) r6.findViewById(R.id.riv_avatar);
    L12:
        this.i = r7;
    L18:
        com.yy.base.imageloader.g.R(r7, r4, R.drawable.icon_default_photo);
        goto L22
    L11:
        r7 = null;
    L22:
        final View r8 = this.h;
        if (r8 != null) goto L25;
        return;
    L25:
        if (r8.getVisibility() != 0) goto L27;
        boolean r9 = true;
    L28:
        if (r9 == false) goto L32;
        com.yy.base.taskexecutor.u.X(new i(r8), 300);
        return;
    L32:
        return;
    L27:
        r9 = false;
        goto L28
    L13:
        if (r3 == false) goto L19;
        View r10 = this.h;
        if (r10 == null) goto L17;
        com.yy.weight.extensions.k.Y(r10);
    L17:
        r7 = this.i;
        goto L18
    L19:
        View r11 = this.h;
        if (r11 == null) goto L22;
        com.yy.weight.extensions.k.E(r11);
        goto L22
    }

    @NotNull
    public final View getChangeRoomView() {
        RecycleImageView r0 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.changeRoomIv");
        return r0;
    }

    @NotNull
    public final int[] getIconLocation() {
        int[] r0 = new int[2];
        if (u.j(this) == false) goto L5;
        return r0;
    L5:
        RecycleImageView r1 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.matchIv");
        boolean r2 = true;
        if (r1.getVisibility() != 0) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == false) goto L12;
        View r4 = this.d.h;
    L11:
        r4.getLocationOnScreen(r0);
    L18:
        return r0;
    L12:
        YYSvgaImageView r5 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.matchSvga");
        if (r5.getVisibility() == 0) goto L16;
        r2 = false;
    L16:
        if (r2 == false) goto L18;
        r4 = this.d.j;
        goto L11
    L8:
        r3 = false;
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setChangeRoomShow(boolean r3) {
        if (u.j(this.d.c) == false) goto L5;
        return;
    L5:
        RecycleImageView r0 = this.d.c;
        if (r3 == false) goto L8;
        int r1 = 0;
    L9:
        r0.setVisibility(r1);
        if (r3 == false) goto L13;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_top_roomswitch_btn_show"));
        return;
    L13:
        return;
    L8:
        r1 = 8;
        goto L9
    }

    public final void setName(@Nullable String r2) {
        this.d.k.setText(r2);
    }

    public final void setPresenter(@Nullable GameOperationPresenter r1) {
        this.f = r1;
    }
}
