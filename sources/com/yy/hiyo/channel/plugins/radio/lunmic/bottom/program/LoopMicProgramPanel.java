package com.yy.hiyo.channel.plugins.radio.lunmic.bottom.program;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.facebook.ads.AdError;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.util.g0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.plugins.radio.lunmic.data.AnchorScheduleInfo;
import com.yy.hiyo.channel.widget.RoomFollowView;
import com.yy.weight.extensions.k;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class LoopMicProgramPanel extends l {

    @NotNull
    private final String a;
    private final boolean b;

    @NotNull
    private final String c;

    @NotNull
    private final e d;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.databinding.e f;

    @NotNull
    private final YYConstraintLayout g;

    @Nullable
    private me.drakeet.multitype.f h;

    @NotNull
    private final List<AnchorScheduleInfo> i;
    private boolean j;
    private int k;
    private int l;
    private boolean m;
    private boolean n;

    public static final class a implements RoomFollowView.b {
        final /* synthetic */ LoopMicProgramPanel a;

        a(LoopMicProgramPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.widget.RoomFollowView.b
        public void a(int r2) {
            LoopMicProgramPanel.c0(this.a).a(r2);
        }
    }

    public static final class b implements d {
        final /* synthetic */ LoopMicProgramPanel a;

        b(LoopMicProgramPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.program.d
        public void a(@NotNull AnchorScheduleInfo r4) {
            Intrinsics.checkNotNullParameter(r4, "item");
            LoopMicProgramPanel.c0(this.a).d(r4.getUid());
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.bottom.program.d
        public void b(@NotNull AnchorScheduleInfo r2, @NotNull RelationInfo r3) {
            Intrinsics.checkNotNullParameter(r2, "item");
            Intrinsics.checkNotNullParameter(r3, "followStatus");
            LoopMicProgramPanel.c0(this.a).b(r2, r3);
        }
    }

    public LoopMicProgramPanel(@Nullable Context r3, @NotNull String r4, boolean r5, @NotNull String r6, @NotNull e r7) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r6, "noticeMsg");
        Intrinsics.checkNotNullParameter(r7, "callback");
        super(r3);
        this.a = r4;
        this.b = r5;
        this.c = r6;
        this.d = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.radio.lunmic.databinding.e r10 = com.yy.hiyo.channel.plugins.radio.lunmic.databinding.e.c(r9, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(null, Lay…rProgramBinding::inflate)");
        this.f = r10;
        YYConstraintLayout r11 = r10.b();
        Intrinsics.checkNotNullExpressionValue(r11, "binding.root");
        this.g = r11;
        this.i = new ArrayList();
        this.k = 120;
        this.l = AdError.SERVER_ERROR_CODE;
        this.m = true;
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        setContent(r11);
        n0(false, true);
        r11.setOnClickListener(new g());
        r10.i.setOnClickListener(new h(this));
        if (this.b == false) goto L10;
        YYTextView r12 = r10.i;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.scheduleEntry");
        k.Y(r12);
    L11:
        RoomFollowView r13 = r10.g;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.followView");
        k.Y(r13);
        r10.g.t3(this.a, true, new a(this));
        r10.h.setLayoutManager(new LinearLayoutManager(r3));
        r10.c.setOnClickListener(new i(this));
        setNoticeMsg(this.c);
        return;
    L10:
        YYTextView r14 = r10.i;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.scheduleEntry");
        k.E(r14);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r15 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        r10 = com.yy.hiyo.channel.plugins.radio.lunmic.databinding.e.c(r15, null, false);
        goto L7
    }

    public static /* synthetic */ void U(LoopMicProgramPanel r0, View r1) {
        Z(r0, r1);
    }

    public static /* synthetic */ void V(LoopMicProgramPanel r0, View r1) {
        b0(r0, r1);
    }

    public static /* synthetic */ void W(LoopMicProgramPanel r0, Boolean r1) {
        t0(r0, r1);
    }

    public static /* synthetic */ void X(View r0) {
        Y(r0);
    }

    private static final void Y(View r0) {
    }

    private static final void Z(LoopMicProgramPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.m0();
    }

    private static final void b0(LoopMicProgramPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.c();
    }

    public static final /* synthetic */ e c0(LoopMicProgramPanel r0) {
        return r0.d;
    }

    public static final /* synthetic */ void d0(LoopMicProgramPanel r0, String r1) {
        r0.j0(r1);
    }

    public static final /* synthetic */ void f0(LoopMicProgramPanel r0, String r1) {
        r0.k0(r1);
    }

    public static final /* synthetic */ void g0(LoopMicProgramPanel r0, CharSequence r1) {
        r0.setNoticeText(r1);
    }

    private final int h0(String r6, int r7) {
        int r0 = w0.i() - w0.d(30.0f);
        YYTextView r1 = this.f.j;
        if (r1 != null) goto L5;
        int r8 = r7;
    L6:
        if (r8 <= 0) goto L8;
        return r8;
    L8:
        return r7;
    L5:
        r8 = g0.a(r6, r1, r0, 3, "...  " + x0.k(R.string.btn_post_content_more));
        goto L6
    }

    private final int i0(String r6, int r7) {
        int r0 = w0.i() - w0.d(30.0f);
        YYTextView r1 = this.f.j;
        if (r1 != null) goto L5;
        int r8 = r7;
    L6:
        if (r8 <= 0) goto L8;
        return r8;
    L8:
        return r7;
    L5:
        r8 = g0.a(r6, r1, r0, 12, "  " + x0.k(R.string.btn_post_content_collapse));
        goto L6
    }

    private final void j0(String r1) {
        v0(r1);
    }

    private final void k0(String r1) {
        x0(r1);
        this.d.e();
    }

    private final void m0() {
        this.d.f();
    }

    private final void n0(boolean r4, boolean r5) {
        if (this.m != r4) goto L5;
        return;
    L5:
        this.m = r4;
        ViewGroup.LayoutParams r0 = this.g.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0;
        r1.width = -1;
        if (r4 == false) goto L8;
        int r2 = 480;
    L9:
        int r3 = CommonExtensionsKt.d(Integer.valueOf(r2)).intValue();
        int r6 = (a1.f().e() * 4) / 5;
        if (r3 <= r6) goto L12;
        r3 = r6;
    L12:
        r1.height = r3;
        if (r5 == false) goto L15;
        r1.addRule(12);
    L15:
        this.g.setLayoutParams(r1);
        if (r5 == true) goto L21;
        if (r4 == false) goto L19;
        q0();
        setNoticeDynamicText(this.f.j.getText().toString());
        return;
    L19:
        r0();
        setNoticeText(this.f.j.getText().toString());
        return;
    L21:
        return;
    L8:
        r2 = 300;
        goto L9
    }

    static /* synthetic */ void o0(LoopMicProgramPanel r0, boolean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.n0(r1, r2);
    }

    private final void q0() {
        if (this.n == true) goto L5;
        return;
    L5:
        this.n = false;
        ViewGroup.LayoutParams r0 = this.f.j.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        this.f.j.setMaxHeight(w0.d(270));
        ((ViewGroup.MarginLayoutParams) r1).height = -2;
        this.f.j.setLayoutParams(r1);
    }

    private final void r0() {
        if (this.n == false) goto L5;
        return;
    L5:
        this.n = true;
        ViewGroup.LayoutParams r0 = this.f.j.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        float r2 = 124;
        this.f.j.setMaxHeight(w0.d(r2));
        ((ViewGroup.MarginLayoutParams) r1).height = w0.d(r2);
        this.f.j.setLayoutParams(r1);
    }

    private final void setNoticeDynamicText(String r3) {
        this.k = h0(r3, 120);
        this.l = i0(r3, Integer.MAX_VALUE);
        if (this.k < r3.length()) goto L5;
        setNoticeText(r3);
        return;
    L5:
        v0(r3);
    }

    private final void setNoticeText(CharSequence r3) {
        this.f.j.setText(r3);
        com.yy.hiyo.channel.component.base.util.b r4 = com.yy.hiyo.channel.component.base.util.b.a;
        YYTextView r0 = this.f.j;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvNotice");
        r4.a(r0, new f(this));
        this.f.j.setMovementMethod(com.yy.appbase.ui.utils.c.a());
    }

    private static final void t0(LoopMicProgramPanel r0, Boolean r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.hide(false);
    }

    private final void u0() {
        if (this.i.isEmpty() == false) goto L7;
        w0();
        return;
    L7:
        if (this.h != null) goto L9;
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f(this.i);
        this.h = r0;
        Intrinsics.e(r0);
        r0.w(AnchorScheduleInfo.class, c.d.a(new b(this)));
        this.f.h.setAdapter(this.h);
    L9:
        YYRecyclerView r1 = this.f.h;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.programList");
        if (r1.getVisibility() == 0) goto L12;
        r1.setVisibility(0);
    L12:
        me.drakeet.multitype.f r2 = this.h;
        if (r2 == null) goto L16;
        r2.y(this.i);
    L16:
        me.drakeet.multitype.f r3 = this.h;
        if (r3 == null) goto L20;
        r3.notifyDataSetChanged();
        return;
    }

    private final void v0(final String r7) {
        if (this.k <= r7.length()) goto L5;
        String r0 = r7;
    L6:
        IChainSpan r1 = ChainSpan.b.c(ChainSpan.h, null, 1, null).e().append(new SpannableStringBuilder(r0)).append("...").g().d().d().e();
        String r2 = x0.k(R.string.btn_post_content_more);
        TextAppearanceSpan r4 = com.yy.weight.span.f.d().e(12).c(x0.b(R.color.color_40000000)).b();
        Intrinsics.checkNotNullExpressionValue(r4, "of().size(12).color(Reso….color_40000000)).build()");
        r1.w(r2, new Object[]{r4}).s(new LoopMicProgramPanel$showCollapsePost$1(this, r7)).g().a(new LoopMicProgramPanel$showCollapsePost$2(this)).build();
        return;
    L5:
        r0 = r7.substring(0, this.k);
        Intrinsics.checkNotNullExpressionValue(r0, "this as java.lang.String…ing(startIndex, endIndex)");
        goto L6
    }

    private final void w0() {
        me.drakeet.multitype.f r0 = this.h;
        if (r0 == null) goto L6;
        r0.y(this.i);
    L6:
        me.drakeet.multitype.f r1 = this.h;
        if (r1 == null) goto L9;
        r1.notifyDataSetChanged();
    L9:
        YYRecyclerView r2 = this.f.h;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.programList");
        if (r2.getVisibility() == 8) goto L13;
        r2.setVisibility(8);
        return;
    }

    private final void x0(final String r6) {
        IChainSpan r0 = ChainSpan.b.c(ChainSpan.h, null, 1, null).e().append(new SpannableStringBuilder(r6)).g().d().d().e();
        String r1 = x0.k(R.string.btn_post_content_collapse);
        TextAppearanceSpan r3 = com.yy.weight.span.f.d().e(12).c(x0.b(R.color.color_40000000)).b();
        Intrinsics.checkNotNullExpressionValue(r3, "of().size(12).color(Reso….color_40000000)).build()");
        r0.w(r1, new Object[]{r3}).s(new LoopMicProgramPanel$showSpreadPost$1(this, r6)).g().a(new LoopMicProgramPanel$showSpreadPost$2(this)).build();
    }

    @NotNull
    public final String getCid() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHidden() {
        super.onHidden();
        this.j = false;
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShown() {
        super.onShown();
        u0();
        this.j = true;
    }

    public final void p0(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "cover");
        Intrinsics.checkNotNullParameter(r3, "name");
        com.yy.base.imageloader.g.Q(this.f.d, r2);
        this.f.f.setText(r3);
    }

    public final void setDataList(@NotNull List<AnchorScheduleInfo> r4) {
        Intrinsics.checkNotNullParameter(r4, "list");
        this.i.clear();
        this.i.addAll(r4);
        if (this.j == false) goto L5;
        u0();
    L5:
        o0(this, !r4.isEmpty(), false, 2, null);
    }

    public final void setNoticeMsg(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "noticeMsg");
        if (r7.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        r7 = x0.k(R.string.radio_room_loop_mic_no_content);
    L8:
        YYImageView r1 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.btnNoticeEdit");
        if (this.b == false) goto L14;
        if (r1.getVisibility() == 0) goto L17;
        r1.setVisibility(0);
    L17:
        if (this.b == false) goto L19;
        float r3 = 15;
        this.f.j.setPaddingRelative(w0.d(r3), w0.d(10), w0.d(r3), w0.d(20));
    L20:
        this.f.j.setMaxHeight(w0.d(270));
        this.f.j.setMovementMethod(com.yy.appbase.ui.utils.c.a());
        this.f.j.setTextIsSelectable(true);
        this.f.j.setAutoLinkMask(1);
        this.f.j.setLinkTextColor(x0.b(R.color.color_335aff));
        YYTextView r2 = this.f.j;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvNotice");
        k.Y(r2);
        if (this.i.size() <= 0) goto L23;
        q0();
        Intrinsics.checkNotNullExpressionValue(r7, RemoteMessageConst.MessageBody.MSG);
        setNoticeDynamicText(r7);
        return;
    L23:
        r0();
        Intrinsics.checkNotNullExpressionValue(r7, RemoteMessageConst.MessageBody.MSG);
        setNoticeText(r7);
        return;
    L19:
        float r4 = 15;
        float r5 = 10;
        this.f.j.setPaddingRelative(w0.d(r4), w0.d(r5), w0.d(r4), w0.d(r5));
        goto L20
    L14:
        if (r1.getVisibility() == 8) goto L17;
        r1.setVisibility(8);
        goto L17
    L5:
        r0 = false;
        goto L6
    }
}
