package com.yy.hiyo.channel.plugins.teamup.profile.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.image.RoundImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class w implements com.yy.framework.core.ui.dialog.frame.f {
    private int a;
    public RoundImageView b;
    public YYTextView c;
    public YYTextView d;
    public View f;
    public YYTextView g;
    public YYImageView h;
    public Dialog i;

    @Nullable
    private Function0<Unit> j;

    @Nullable
    private Function0<Unit> k;

    public w(int r1) {
        this.a = r1;
    }

    public static /* synthetic */ void a(w r0, DialogInterface r1) {
        m(r0, r1);
    }

    public static /* synthetic */ void b(Dialog r0, View r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void c(w r0, View r1) {
        l(r0, r1);
    }

    private static final void k(Dialog r0, View r1) {
        r0.dismiss();
    }

    private static final void l(w r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.j;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    private static final void m(w r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.k;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @NotNull
    public final YYTextView d() {
        YYTextView r0 = this.g;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("btn");
        return null;
    }

    @NotNull
    public final YYImageView e() {
        YYImageView r0 = this.h;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("closedBtn");
        return null;
    }

    @NotNull
    public final YYTextView f() {
        YYTextView r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("desc");
        return null;
    }

    @NotNull
    public final RoundImageView g() {
        RoundImageView r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("ivTopPic");
        return null;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.Y0;
    }

    @NotNull
    public final Dialog h() {
        Dialog r0 = this.i;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mDialog");
        return null;
    }

    @NotNull
    public final View i() {
        View r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("space");
        return null;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r5) {
        Intrinsics.e(r5);
        r(r5);
        r5.setContentView(R.layout.team_up_game_card_fill_guide_dialog);
        View r0 = r5.findViewById(R.id.iv_top_pic);
        Intrinsics.checkNotNullExpressionValue(r0, "dialog.findViewById(R.id.iv_top_pic)");
        q((RoundImageView) r0);
        View r1 = r5.findViewById(R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(r1, "dialog.findViewById(R.id.tv_title)");
        v((YYTextView) r1);
        View r2 = r5.findViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(r2, "dialog.findViewById(R.id.tv_desc)");
        p((YYTextView) r2);
        View r3 = r5.findViewById(R.id.space);
        Intrinsics.checkNotNullExpressionValue(r3, "dialog.findViewById(R.id.space)");
        u(r3);
        View r4 = r5.findViewById(R.id.tvBtn);
        Intrinsics.checkNotNullExpressionValue(r4, "dialog.findViewById(R.id.tvBtn)");
        n((YYTextView) r4);
        View r6 = r5.findViewById(R.id.icon_close);
        Intrinsics.checkNotNullExpressionValue(r6, "dialog.findViewById(R.id.icon_close)");
        o((YYImageView) r6);
        e().setOnClickListener(new t(r5));
        d().setOnClickListener(new u(this));
        h().setOnDismissListener(new v(this));
        int r7 = this.a;
        if (r7 != 1) goto L5;
        j().setText(x0.k(R.string.teamup_game_card_fill_in_guide_title));
        f().setText(x0.k(R.string.teamup_game_card_fill_in_guide_content));
        d().setText(x0.k(R.string.teamup_game_card_fill_in_guide_btn));
        d().setBackgroundResource(R.drawable.bg_ffc102_20dp);
        g().setImageResource(R.drawable.team_ip_card_fill_guide);
        com.yy.weight.extensions.k.Y(i());
        return;
    L5:
        if (r7 != 2) goto L11;
        j().setText(x0.k(R.string.teamup_game_card_update_data_guide_title));
        f().setText(x0.l(R.string.teamup_game_card_update_data_guide_content, new Object[]{10}));
        d().setText(x0.k(R.string.teamup_game_card_update_data_guide_btn));
        d().setBackgroundResource(R.drawable.bg_4195ff_50dp);
        g().setImageResource(R.drawable.team_up_card_update_guide);
        com.yy.weight.extensions.k.E(i());
        return;
    }

    @NotNull
    public final YYTextView j() {
        YYTextView r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("title");
        return null;
    }

    public final void n(@NotNull YYTextView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void o(@NotNull YYImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void p(@NotNull YYTextView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void q(@NotNull RoundImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void r(@NotNull Dialog r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void s(@Nullable Function0<Unit> r1) {
        this.j = r1;
    }

    public final void t(@Nullable Function0<Unit> r1) {
        this.k = r1;
    }

    public final void u(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void v(@NotNull YYTextView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }
}
