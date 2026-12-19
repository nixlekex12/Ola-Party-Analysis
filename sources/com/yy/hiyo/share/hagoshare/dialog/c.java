package com.yy.hiyo.share.hagoshare.dialog;

import android.content.Context;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.v;
import com.yy.hiyo.share.databinding.f;
import com.yy.hiyo.share.hagoshare.data.BbsCardData;
import com.yy.hiyo.share.hagoshare.data.BigCardData;
import com.yy.hiyo.share.hagoshare.data.CardData;
import com.yy.hiyo.share.hagoshare.data.ImageCardData;
import com.yy.hiyo.share.hagoshare.data.SmallCardData;
import com.yy.hiyo.share.hagoshare.data.TextCardData;
import com.yy.hiyo.share.t;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {
    private final int a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final CardData d;
    private final String f;
    private final String g;
    private final int h;
    public Function1<? super CardData, Unit> i;
    public Function0<Unit> j;

    @NotNull
    private final f k;

    public c(int r3, @NotNull String r4, @NotNull String r5, @NotNull CardData r6, @NotNull Context r7) {
        Intrinsics.checkNotNullParameter(r4, "toAvatar");
        Intrinsics.checkNotNullParameter(r5, "toName");
        Intrinsics.checkNotNullParameter(r6, "shareData");
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7, R.style.normal_yydialog);
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = x1.r();
        this.g = x1.s(140);
        this.h = r3;
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        f r9 = f.c(r8, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(context, …gShareToBinding::inflate)");
        this.k = r9;
        createView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = f.c(r10, null, false);
        goto L7
    }

    private final void D() {
        Editable r0 = this.k.f.getText();
        if (r0 == null) goto L6;
        String r1 = r0.toString();
        if (r1 == null) goto L6;
    L7:
        this.d.setInput(r1);
        C().invoke(this.d);
        ToastUtils.q(getContext(), x0.k(R.string.short_tips_had_sent), 0);
        v.r().d(t.c, this.a, 0, this.d);
        return;
    L6:
        r1 = "";
        goto L7
    }

    private final void E() {
        boolean r4 = true;
        if (this.h != 1) goto L5;
        RoundConerImageView r0 = this.k.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.rcivAvatar");
        k.Y(r0);
        CircleImageView r1 = this.k.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.civAvatar");
        k.E(r1);
        g.R(this.k.h, this.b + this.f, R.drawable.ico_default_channel_cover);
    L6:
        this.k.m.setText(this.c);
        String r2 = this.d.getType();
        switch(r2.hashCode()) {
            case -1655966961: goto L59;
            case -1530663951: goto L56;
            case -386266821: goto L53;
            case 97331: goto L50;
            case 3165170: goto L47;
            case 3556653: goto L44;
            case 100313435: goto L22;
            case 138064630: goto L19;
            case 573843632: goto L16;
            case 818848229: goto L13;
            case 1778929693: goto L10;
            default: goto L65;
        };
    L65:
        return;
    L10:
        if (r2.equals("team_up_room") == false) goto L66;
    L61:
        this.k.i.setVisibility(8);
        this.k.l.setVisibility(0);
        return;
    L66:
        return;
    L13:
        if (r2.equals("video_list_host") == true) goto L61;
        return;
    L16:
        if (r2.equals("live_channel") == true) goto L61;
        return;
    L19:
        if (r2.equals("voice_channel") == true) goto L61;
        return;
    L22:
        if (r2.equals("image") == false) goto L70;
        this.k.i.setVisibility(0);
        this.k.l.setVisibility(8);
        CardData r3 = this.d;
        if ((r3 instanceof ImageCardData) == false) goto L28;
        String r5 = ((ImageCardData) r3).getImage();
    L38:
        if (r5.length() > 0) goto L41;
        r4 = false;
    L41:
        if (r4 == false) goto L63;
        RoundConerImageView r6 = this.k.i;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.rcivCover");
        k.t(r6, r5, R.drawable.icon_default_photo);
        return;
    L63:
        return;
    L28:
        if ((r3 instanceof SmallCardData) == false) goto L31;
        r5 = ((SmallCardData) r3).getImage();
        goto L38
    L31:
        if ((r3 instanceof BigCardData) == false) goto L34;
        r5 = ((BigCardData) r3).getImage();
        goto L38
    L34:
        if ((r3 instanceof BbsCardData) == false) goto L36;
        r5 = ((BbsCardData) r3).getImage();
        goto L38
    L36:
        r5 = "";
        goto L38
    L70:
        return;
    L44:
        if (r2.equals("text") == true) goto L61;
        return;
    L47:
        if (r2.equals("game") == true) goto L61;
        return;
    L50:
        if (r2.equals("bbs") == true) goto L61;
        return;
    L53:
        if (r2.equals("video_list_guest") == true) goto L61;
        return;
    L56:
        if (r2.equals("text_channel") == true) goto L61;
        return;
    L59:
        if (r2.equals("activity") == true) goto L61;
        return;
    L5:
        RoundConerImageView r7 = this.k.h;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.rcivAvatar");
        k.E(r7);
        CircleImageView r8 = this.k.d;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.civAvatar");
        k.Y(r8);
        g.R(this.k.d, this.b + this.f, R.drawable.icon_default_photo);
        goto L6
    }

    private final void createView() {
        setCanceledOnTouchOutside(false);
        YYConstraintLayout r0 = this.k.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        setContentView(r0, new ViewGroup.LayoutParams(w0.d(280.0f), -2));
        CardData r1 = this.d;
        if ((r1 instanceof ImageCardData) == false) goto L5;
        g.Q(this.k.i, ((ImageCardData) r1).getImage());
    L5:
        this.k.l.setText(z());
        this.k.k.setOnClickListener(new a(this));
        this.k.n.setOnClickListener(new b(this));
        E();
    }

    public static /* synthetic */ void p(c r0, View r1) {
        s(r0, r1);
    }

    public static /* synthetic */ void r(c r0, View r1) {
        v(r0, r1);
    }

    private static final void s(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.dismiss();
        r0.B().invoke();
        com.yy.hiyo.share.hagoshare.selectpage.b.a.c(r0.d.getSource());
    }

    private static final void v(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.D();
        r0.dismiss();
    }

    private final String z() {
        CardData r0 = this.d;
        if ((r0 instanceof TextCardData) == false) goto L6;
        return ((TextCardData) r0).getContent();
    L6:
        if ((r0 instanceof BigCardData) == false) goto L10;
        StringBuilder r1 = new StringBuilder();
        r1.append(com.yy.hiyo.share.base.utils.a.a.a(this.d.getType()));
        String r2 = ((BigCardData) this.d).getContent();
    L8:
        r1.append(r2);
        return r1.toString();
    L10:
        if ((r0 instanceof SmallCardData) == false) goto L13;
        r1 = new StringBuilder();
        r1.append(com.yy.hiyo.share.base.utils.a.a.a(this.d.getType()));
        r2 = ((SmallCardData) this.d).getSubTitle();
        goto L8
    L13:
        if ((r0 instanceof BbsCardData) == false) goto L15;
        r1 = new StringBuilder();
        r1.append(com.yy.hiyo.share.base.utils.a.a.a(this.d.getType()));
        r2 = ((BbsCardData) this.d).getSubTitle();
        goto L8
    L15:
        return "";
    }

    @NotNull
    public final Function0<Unit> B() {
        Function0<Unit> r0 = this.j;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("onCancelClick");
        return null;
    }

    @NotNull
    public final Function1<CardData, Unit> C() {
        Function1 r0 = this.i;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("onSendClick");
        return null;
    }

    public final void F(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    public final void H(@NotNull Function1<? super CardData, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }
}
