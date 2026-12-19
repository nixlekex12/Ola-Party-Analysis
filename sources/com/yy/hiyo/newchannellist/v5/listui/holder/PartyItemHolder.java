package com.yy.hiyo.newchannellist.v5.listui.holder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.hiyo.hgimage.api.ImageData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.o5;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.hiyo.newchannellist.b0;
import com.yy.hiyo.newchannellist.e0;
import com.yy.hiyo.newchannellist.z;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.span.ChainSpan;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PartyItemHolder extends m<z> {

    @NotNull
    private final com.yy.hiyo.newchannellist.databinding.p c;
    private final int d;

    public PartyItemHolder(@NotNull ViewGroup r3, @NotNull com.yy.hiyo.newchannellist.v5.listui.n r4, @NotNull com.yy.hiyo.newchannellist.databinding.p r5) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        Intrinsics.checkNotNullParameter(r4, "callback");
        Intrinsics.checkNotNullParameter(r5, "binding");
        YYConstraintLayout r6 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r6, "binding.root");
        super(r6, r4);
        this.c = r5;
        this.d = com.yy.base.imageloader.o.s((int) (((double) (a1.f().m() - w0.d(50))) * 0.5d), true);
        FontUtils.d(r5.Q, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        FontUtils.d(r5.O, FontUtils.b(FontUtils.FontType.HagoNumber));
    }

    public /* synthetic */ PartyItemHolder(ViewGroup r3, com.yy.hiyo.newchannellist.v5.listui.n r4, com.yy.hiyo.newchannellist.databinding.p r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 4) == 0) goto L9;
        Context r8 = r3.getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "parent.context");
        LayoutInflater r0 = LayoutInflater.from(r8);     // Catch: Exception -> L7
        Intrinsics.checkNotNullExpressionValue(r0, "from(context)");     // Catch: Exception -> L7
        r5 = com.yy.hiyo.newchannellist.databinding.p.c(r0, r3, false);     // Catch: Exception -> L7
    L7:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r9 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r5 = com.yy.hiyo.newchannellist.databinding.p.c(r9, r3, false);
    L9:
        this(r3, r4, r5);
    }

    public static final /* synthetic */ int D(PartyItemHolder r0) {
        return r0.d;
    }

    private final int F(boolean r1) {
        if (r1 == false) goto L4;
        return 0;
    L4:
        return 8;
    }

    private final void G(final TextView r9, b0 r10) {
        if (r10.d().length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L32;
        com.yy.weight.extensions.k.Y(r9);
        if (r10.e().length() <= 0) goto L10;
        boolean r1 = true;
    L11:
        int r3 = -6710887;
        if (r1 == false) goto L17;
        r3 = com.yy.base.utils.i.e(r10.e());     // Catch: Exception -> L15
    L17:
        if (r10.b().length() <= 0) goto L19;
        boolean r2 = true;
    L20:
        if (r2 == true) goto L36;
    L24:
        final int r4 = 0;
    L25:
        ChainSpan r5 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        if (r10.c().length() <= 0) goto L28;
        boolean r6 = true;
    L29:
        if (r6 == false) goto L31;
        float r7 = 12;
        r5.r(r10.c(), w0.d(r7), w0.d(r7));
    L31:
        String r11 = r10.d();
        TextAppearanceSpan r8 = com.yy.weight.span.f.d().e(11).c(r3).b();
        Intrinsics.checkNotNullExpressionValue(r8, "of().size(11).color(textColor).build()");
        r5.w(r11, new Object[]{r8}).h(new PartyItemHolder$updateReason$2(r9, r4, this));
        return;
    L28:
        r6 = false;
        goto L29
    L36:
        r4 = com.yy.base.utils.i.e(r10.b());     // Catch: Exception -> L23
    L19:
        r2 = false;
        goto L20
    L10:
        r1 = false;
        goto L11
    L32:
        r9.setBackgroundResource(0);
        com.yy.weight.extensions.k.E(r9);
        return;
    L5:
        r0 = false;
        goto L6
    }

    private final void H() {
        int r0 = getData().N().size();
        o5.a r1 = o5.b;
        if (r0 > r1.a()) goto L5;
        int r2 = getData().N().size();
    L6:
        this.c.d.setVisibility(4);
        YYConstraintLayout r8 = this.c.A;
        if (r2 > 4) goto L64;
        r8.setVisibility(0);
        this.c.L.setVisibility(8);
        RoundImageView r3 = this.c.j;
        if (r2 != 1) goto L11;
        boolean r9 = true;
    L12:
        r3.setVisibility(F(r9));
        RoundImageView r4 = this.c.i;
        if (r2 != 2) goto L15;
        boolean r10 = true;
    L16:
        r4.setVisibility(F(r10));
        RoundImageView r5 = this.c.l;
        if (r2 != 2) goto L19;
        boolean r11 = true;
    L20:
        r5.setVisibility(F(r11));
        RoundImageView r6 = this.c.k;
        if (r2 != 3) goto L23;
        boolean r12 = true;
    L24:
        r6.setVisibility(F(r12));
        RoundImageView r7 = this.c.v;
        if (r2 <= 2) goto L27;
        boolean r13 = true;
    L28:
        r7.setVisibility(F(r13));
        RoundImageView r14 = this.c.x;
        if (r2 <= 2) goto L31;
        boolean r15 = true;
    L32:
        r14.setVisibility(F(r15));
        RoundImageView r16 = this.c.w;
        if (r2 != 4) goto L35;
        boolean r17 = true;
    L36:
        r16.setVisibility(F(r17));
        RoundImageView r18 = this.c.u;
        if (r2 != 4) goto L39;
        boolean r19 = true;
    L40:
        r18.setVisibility(F(r19));
        YYView r20 = this.c.C;
        if (r2 <= 2) goto L43;
        boolean r21 = true;
    L44:
        r20.setVisibility(F(r21));
        YYView r22 = this.c.K;
        if (r2 < 2) goto L47;
        boolean r23 = true;
    L48:
        r22.setVisibility(F(r23));
        YYView r24 = this.c.f992J;
        if (r2 == 2) goto L53;
        if (r2 == 4) goto L53;
        boolean r25 = false;
    L54:
        r24.setVisibility(F(r25));
        if (r2 == 1) goto L63;
        if (r2 == 2) goto L62;
        if (r2 == 3) goto L61;
        if (r2 != 4) goto L105;
        ImageData.c r26 = com.yy.base.imageloader.g.s0(this.c.v, getData().N().get(0).a());
        int r27 = this.d;
        r26.y(r27 / 2, r27 / 2).p(R.drawable.shape_bg_e2e5eb).m();
        ImageData.c r28 = com.yy.base.imageloader.g.s0(this.c.x, getData().N().get(1).a());
        int r29 = this.d;
        r28.y(r29 / 2, r29 / 2).p(R.drawable.shape_bg_e2e5eb).m();
        ImageData.c r30 = com.yy.base.imageloader.g.s0(this.c.w, getData().N().get(2).a());
        int r31 = this.d;
        r30.y(r31, r31 / 2).p(R.drawable.shape_bg_e2e5eb).m();
        RoundImageView r32 = this.c.u;
        e0 r33 = getData().N().get(3);
    L99:
        ImageData.c r34 = com.yy.base.imageloader.g.s0(r32, r33.a());
        int r35 = this.d;
        int r36 = r35 / 2;
    L101:
        int r37 = r35 / 2;
    L102:
        ImageData.Builder<Drawable> r38 = r34.y(r36, r37);
    L103:
        r38.p(R.drawable.shape_bg_e2e5eb).m();
        return;
    L105:
        return;
    L61:
        ImageData.c r39 = com.yy.base.imageloader.g.s0(this.c.v, getData().N().get(0).a());
        int r40 = this.d;
        r39.y(r40 / 2, r40 / 2).p(R.drawable.shape_bg_e2e5eb).m();
        ImageData.c r41 = com.yy.base.imageloader.g.s0(this.c.x, getData().N().get(1).a());
        int r42 = this.d;
        r41.y(r42 / 2, r42 / 2).p(R.drawable.shape_bg_e2e5eb).m();
        ImageData.c r43 = com.yy.base.imageloader.g.s0(this.c.k, getData().N().get(2).a());
        int r44 = this.d;
        r38 = r43.y(r44, r44 / 2);
        goto L103
    L62:
        ImageData.c r45 = com.yy.base.imageloader.g.s0(this.c.i, getData().N().get(0).a());
        int r46 = this.d;
        r45.y(r46 / 2, r46).p(R.drawable.shape_bg_e2e5eb).m();
        r34 = com.yy.base.imageloader.g.s0(this.c.l, getData().N().get(1).a());
        r37 = this.d;
        r36 = r37 / 2;
        goto L102
    L63:
        ImageData.c r47 = com.yy.base.imageloader.g.s0(this.c.j, getData().N().get(0).a());
        int r48 = this.d;
        r38 = r47.y(r48, r48);
    L53:
        r25 = true;
        goto L54
    L47:
        r23 = false;
        goto L48
    L43:
        r21 = false;
        goto L44
    L39:
        r19 = false;
        goto L40
    L35:
        r17 = false;
        goto L36
    L31:
        r15 = false;
        goto L32
    L27:
        r13 = false;
        goto L28
    L23:
        r12 = false;
        goto L24
    L19:
        r11 = false;
        goto L20
    L15:
        r10 = false;
        goto L16
    L11:
        r9 = false;
        goto L12
    L64:
        r8.setVisibility(8);
        this.c.L.setVisibility(0);
        RoundImageView r49 = this.c.p;
        if (r2 <= 5) goto L67;
        boolean r50 = true;
    L68:
        r49.setVisibility(F(r50));
        RoundImageView r51 = this.c.o;
        if (r2 <= 5) goto L71;
        boolean r52 = true;
    L72:
        r51.setVisibility(F(r52));
        RoundImageView r53 = this.c.r;
        if (r2 <= 5) goto L75;
        boolean r54 = true;
    L76:
        r53.setVisibility(F(r54));
        RoundImageView r55 = this.c.n;
        if (r2 != 5) goto L79;
        boolean r56 = true;
    L80:
        r55.setVisibility(F(r56));
        RoundImageView r57 = this.c.m;
        if (r2 != 5) goto L83;
        boolean r58 = true;
    L84:
        r57.setVisibility(F(r58));
        YYView r59 = this.c.G;
        if (r2 != 5) goto L87;
        boolean r60 = true;
    L88:
        r59.setVisibility(F(r60));
        YYView r61 = this.c.F;
        if (r2 <= 5) goto L91;
        boolean r62 = true;
    L92:
        r61.setVisibility(F(r62));
        YYView r63 = this.c.H;
        if (r2 <= 5) goto L95;
        boolean r64 = true;
    L96:
        r63.setVisibility(F(r64));
        ImageData.c r65 = com.yy.base.imageloader.g.s0(this.c.q, getData().N().get(0).a());
        int r66 = this.d;
        r65.y(r66 / 3, r66 / 2).p(R.drawable.shape_bg_e2e5eb).m();
        ImageData.c r67 = com.yy.base.imageloader.g.s0(this.c.t, getData().N().get(1).a());
        int r68 = this.d;
        r67.y(r68 / 3, r68 / 2).p(R.drawable.shape_bg_e2e5eb).m();
        ImageData.c r69 = com.yy.base.imageloader.g.s0(this.c.s, getData().N().get(2).a());
        int r70 = this.d;
        r69.y(r70 / 3, r70 / 2).p(R.drawable.shape_bg_e2e5eb).m();
        if (r2 != 5) goto L100;
        ImageData.c r71 = com.yy.base.imageloader.g.s0(this.c.n, getData().N().get(3).a());
        int r72 = this.d;
        r71.y(r72 / 2, r72 / 2).p(R.drawable.shape_bg_e2e5eb).m();
        r32 = this.c.m;
        r33 = getData().N().get(4);
        goto L99
    L100:
        ImageData.c r73 = com.yy.base.imageloader.g.s0(this.c.p, getData().N().get(3).a());
        int r74 = this.d;
        r73.y(r74 / 3, r74 / 2).p(R.drawable.shape_bg_e2e5eb).m();
        ImageData.c r75 = com.yy.base.imageloader.g.s0(this.c.o, getData().N().get(4).a());
        int r76 = this.d;
        r75.y(r76 / 3, r76 / 2).p(R.drawable.shape_bg_e2e5eb).m();
        r34 = com.yy.base.imageloader.g.s0(this.c.r, getData().N().get(5).a());
        r35 = this.d;
        r36 = r35 / 3;
        goto L101
    L95:
        r64 = false;
        goto L96
    L91:
        r62 = false;
        goto L92
    L87:
        r60 = false;
        goto L88
    L83:
        r58 = false;
        goto L84
    L79:
        r56 = false;
        goto L80
    L75:
        r54 = false;
        goto L76
    L71:
        r52 = false;
        goto L72
    L67:
        r50 = false;
        goto L68
    L5:
        r2 = r1.a();
        goto L6
    }

    public void E(@NotNull z r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        RecycleImageView r0 = this.c.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivFlag");
        A(r0, r6.L());
        if (o5.b.b(r6.l()) == true) goto L5;
    L9:
        boolean r1 = false;
    L10:
        if (r1 == false) goto L12;
        H();
    L13:
        AppCompatTextView r2 = this.c.P;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvReasion");
        G(r2, r6.a());
        this.c.O.setText(String.valueOf(r6.K()));
        this.c.Q.setText(r6.M());
        this.c.b.setData(r6.O());
        this.c.g.b(r6, true);
        return;
    L12:
        this.c.d.setVisibility(0);
        ImageData.c r3 = com.yy.base.imageloader.g.s0(this.c.d, r6.I());
        int r4 = this.d;
        r3.y(r4, r4).p(R.drawable.shape_bg_e2e5eb).m();
        this.c.A.setVisibility(8);
        this.c.L.setVisibility(8);
        goto L13
    L5:
        if (r6.J() == true) goto L9;
        if ((!r6.N().isEmpty()) == false) goto L9;
        r1 = true;
        goto L10
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.holder.m, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        E((z) r1);
    }
}
