package com.yy.hiyo.wallet.prop.common.pannel.ui.receiver;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.prop.common.pannel.a0;
import com.yy.hiyo.wallet.prop.common.pannel.b0;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class GiftReceiverHeaderView extends YYConstraintLayout implements com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.c, e {

    @NotNull
    private View d;

    @NotNull
    private RecyclerView f;
    public com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b g;

    @NotNull
    private YYTextView h;

    @NotNull
    private View i;

    @NotNull
    private YYImageView j;

    @Nullable
    private a0 k;
    private boolean l;

    @JvmOverloads
    public GiftReceiverHeaderView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        D3();
        setLayoutParams(new ViewGroup.LayoutParams(-1, w0.d(45.0f)));
        setBackgroundResource(R.drawable.bg_color_272735_5dp);
        View r5 = findViewById(R.id.rv_receiver_header_list);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.rv_receiver_header_list)");
        this.f = (RecyclerView) r5;
        View r6 = findViewById(R.id.header_mark);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.header_mark)");
        this.d = r6;
        View r7 = findViewById(R.id.ll_gift_sa);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.ll_gift_sa)");
        this.i = r7;
        View r8 = findViewById(R.id.tv_select);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.tv_select)");
        this.h = (YYTextView) r8;
        View r9 = findViewById(R.id.img_select);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.img_select)");
        this.j = (YYImageView) r9;
        SafeLinearLayoutManager r10 = new SafeLinearLayoutManager(r3, 0, false);
        C3();
        getMReceiverAdapter().n(this);
        this.f.setLayoutManager(r10);
        this.f.setAdapter(getMReceiverAdapter().j());
        this.i.setOnClickListener(new a(this));
        setOnClickListener(new b());
    }

    private final int B3(List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r9, com.yy.hiyo.wallet.base.revenue.gift.param.b r10) {
        if (r.f(r9) == true) goto L11;
        if (r10 == null) goto L11;
        int r0 = r9.size();
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L11;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r3 = r9.get(r2);
        Intrinsics.e(r3);
        if (r3.p() == r10.p()) goto L9;
        r2 = r2 + 1;
        goto L6
    L9:
        return r2;
    L11:
        return 0;
    }

    private final void H3(List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r2) {
        getMReceiverAdapter().p(r2);
        getMReceiverAdapter().f();
    }

    private final void J3(List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r3) {
        List<Integer> r0 = z3(getMReceiverAdapter().getData(), r3);
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(!r0.isEmpty());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L13;
        getMReceiverAdapter().p(r3);
        Intrinsics.e(r0);
        Iterator<T> r4 = r0.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        getMReceiverAdapter().k(((Number) r4.next()).intValue());
        goto L10
    L12:
        return;
    L13:
        h.e r2 = h.b(new b0(getMReceiverAdapter().getData(), r3));
        Intrinsics.checkNotNullExpressionValue(r2, "calculateDiff(ReceiverLi…Adapter.getData(), list))");
        getMReceiverAdapter().p(r3);
        r2.c(getMReceiverAdapter().j());
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void K3(int r2) {
        LinearLayoutManager r0 = (LinearLayoutManager) this.f.getLayoutManager();
        Intrinsics.e(r0);
        r0.scrollToPosition(r2);
    }

    private final void L3() {
        a0 r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        Intrinsics.e(r0);
        r0.c();
    }

    private static final void O3(GiftReceiverHeaderView r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.J3(r2);
    }

    private static final void P3(GiftReceiverHeaderView r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.H3(r2);
    }

    private final void Q3(List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r5, GiftItemInfo r6) {
        if (this.k != null) goto L5;
        return;
    L5:
        boolean r0 = false;
        if (r5.size() <= 1) goto L8;
        boolean r7 = true;
    L9:
        com.yy.appbase.unifyconfig.config.a r2 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if (r6.isMultiplePropsHidden() == false) goto L13;
        m.l("_GiftPanel", "updateSelectAllBtn isMultiplePropsHidden = true", new Object[0]);
        r0 = true;
    L13:
        if ((r2 instanceof q2) == true) goto L15;
        return;
    L15:
        if (((q2) r2).a().y == false) goto L19;
        R3(r7, r0);
        return;
    L19:
        return;
    L8:
        r7 = false;
        goto L9
    }

    private final void R3(boolean r2, boolean r3) {
        if (this.l == false) goto L5;
        return;
    L5:
        View r0 = this.i;
        if (r2 == false) goto L9;
        if (r3 == true) goto L9;
        int r4 = 0;
    L10:
        r0.setVisibility(r4);
        N3();
        return;
    L9:
        r4 = 8;
        goto L10
    }

    public static /* synthetic */ void r3(GiftReceiverHeaderView r0, List r1) {
        P3(r0, r1);
    }

    public static /* synthetic */ void s3(GiftReceiverHeaderView r0, View r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void t3(View r0) {
        w3(r0);
    }

    public static /* synthetic */ void u3(GiftReceiverHeaderView r0, List r1) {
        O3(r0, r1);
    }

    private static final void v3(GiftReceiverHeaderView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.L3();
        r0.M3();
    }

    private static final void w3(View r0) {
    }

    private final void y3(List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r3) {
        if (r.f(r3) == true) goto L8;
        Iterator<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L10;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r0 = r4.next();
        Intrinsics.e(r0);
        r0.k(false);
        r0.l(false);
        r0.i(false);
        goto L6
    L10:
        return;
    }

    private final List<Integer> z3(List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r9, List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r10) {
        if (r9.size() == r10.size()) goto L5;
        return null;
    L5:
        ArrayList r0 = new ArrayList();
        int r1 = 0;
        Iterator<T> r11 = r10.iterator();
    L7:
        if (r11.hasNext() == false) goto L59;
        Object r3 = r11.next();
        int r4 = r1 + 1;
        if (r1 >= 0) goto L11;
        kotlin.collections.r.v();
    L11:
        com.yy.hiyo.wallet.base.revenue.gift.param.b r5 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) r3;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r6 = r9.get(r1);
        if (r6 == null) goto L14;
        Long r7 = Long.valueOf(r6.p());
    L15:
        if (r5 == null) goto L17;
        Long r8 = Long.valueOf(r5.p());
    L19:
        if (Intrinsics.c(r7, r8) == false) goto L20;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r12 = r9.get(r1);
        if (r12 == null) goto L24;
        Boolean r13 = Boolean.valueOf(r12.g());
    L25:
        if (r5 == null) goto L27;
        Boolean r14 = Boolean.valueOf(r5.g());
    L29:
        if (Intrinsics.c(r13, r14) == false) goto L57;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r15 = r9.get(r1);
        if (r15 == null) goto L33;
        Integer r16 = Integer.valueOf(r15.b());
    L34:
        if (r5 == null) goto L36;
        Integer r17 = Integer.valueOf(r5.b());
    L38:
        if (Intrinsics.c(r16, r17) == false) goto L57;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r18 = r9.get(r1);
        if (r18 == null) goto L42;
        Boolean r19 = Boolean.valueOf(r18.h());
    L43:
        if (r5 == null) goto L45;
        Boolean r20 = Boolean.valueOf(r5.h());
    L47:
        if (Intrinsics.c(r19, r20) == false) goto L57;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r21 = r9.get(r1);
        if (r21 == null) goto L51;
        Integer r22 = Integer.valueOf(r21.getIndex());
    L52:
        if (r5 == null) goto L54;
        Integer r23 = Integer.valueOf(r5.getIndex());
    L56:
        if (Intrinsics.c(r22, r23) == false) goto L57;
    L58:
        r1 = r4;
        goto L7
    L54:
        r23 = null;
        goto L56
    L51:
        r22 = null;
        goto L52
    L45:
        r20 = null;
        goto L47
    L42:
        r19 = null;
        goto L43
    L36:
        r17 = null;
        goto L38
    L33:
        r16 = null;
    L57:
        r0.add(Integer.valueOf(r1));
        goto L58
    L27:
        r14 = null;
        goto L29
    L24:
        r13 = null;
        goto L25
    L20:
        return null;
    L17:
        r8 = null;
        goto L19
    L14:
        r7 = null;
        goto L15
    L59:
        return r0;
    }

    public void C3() {
        setMReceiverAdapter(new com.yy.hiyo.wallet.prop.common.pannel.adapter.c(R.drawable.shape_border_avatar));
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e
    public void D0() {
        this.l = true;
        k.E(this.i);
    }

    public void D3() {
        View.inflate(getContext(), R.layout.layout_gift_receiver_header, this);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.c
    public void L(@Nullable com.yy.hiyo.wallet.base.revenue.gift.param.b r2) {
        a0 r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        Intrinsics.e(r0);
        r0.h(r2);
    }

    public void M3() {
    }

    public void N3() {
        YYImageView r0 = this.j;
        a0 r1 = this.k;
        Intrinsics.e(r1);
        if (r1.b() == false) goto L5;
        int r2 = R.drawable.icon_gift_select_all;
    L6:
        r0.setImageResource(r2);
        return;
    L5:
        r2 = R.drawable.icon_gift_unsel_all;
        goto L6
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e
    public void P2(@Nullable final List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r12) {
        if (this.k != null) goto L6;
        return;
    L6:
        if (S3(r12) == true) goto L8;
        return;
    L8:
        if (r12 == null) goto L77;
        y3(r12);
        a0 r0 = this.k;
        Intrinsics.e(r0);
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r1 = r0.e();
        a0 r2 = this.k;
        Intrinsics.e(r2);
        boolean r3 = r2.b();
        a0 r4 = this.k;
        Intrinsics.e(r4);
        List<Long> r5 = r4.a();
        Iterator<com.yy.hiyo.wallet.base.revenue.gift.param.b> r6 = r1.iterator();
        int r7 = 0;
    L11:
        if (r6.hasNext() == false) goto L22;
        r7 = B3(r12, r6.next());
        if ((r12.size() - 1) < r7) goto L11;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r8 = r12.get(r7);
        if (r8 == null) goto L18;
        r8.k(true);
    L18:
        com.yy.hiyo.wallet.base.revenue.gift.param.b r9 = r12.get(r7);
        if (r9 == null) goto L11;
        r9.l(r3);
        goto L11
    L22:
        Iterator<T> r10 = r5.iterator();
    L24:
        if (r10.hasNext() == false) goto L41;
        long r11 = ((Number) r10.next()).longValue();
        Iterator<T> r13 = r12.iterator();
    L27:
        if (r13.hasNext() == false) goto L36;
        Object r14 = r13.next();
        com.yy.hiyo.wallet.base.revenue.gift.param.b r15 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) r14;
        if (r15 != null) goto L31;
    L33:
        boolean r16 = false;
    L34:
        if (r16 == false) goto L27;
    L37:
        com.yy.hiyo.wallet.base.revenue.gift.param.b r17 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) r14;
        if (r17 == null) goto L24;
        r17.i(true);
        goto L24
    L31:
        if (r11 != r15.p()) goto L33;
        r16 = true;
        goto L34
    L36:
        r14 = null;
        goto L37
    L41:
        if (getMReceiverAdapter().getItemCount() <= 0) goto L48;
        if (this.f.isComputingLayout() == false) goto L46;
        RecyclerView r18 = this.f;
        Runnable r19 = new c(this, r12);
    L45:
        r18.post(r19);
    L54:
        if (r12.size() <= 1) goto L56;
        K3(r7);
    L56:
        a0 r20 = this.k;
        Intrinsics.e(r20);
        GiftItemInfo r21 = r20.d();
        if (r21 == null) goto L78;
        Q3(r12, r21);
        return;
    L78:
        return;
    L46:
        J3(r12);
        goto L54
    L48:
        if ((!r12.isEmpty()) == false) goto L54;
        if (this.f.isComputingLayout() == false) goto L52;
        r18 = this.f;
        r19 = new d(this, r12);
        goto L45
    L52:
        H3(r12);
        goto L54
    }

    public boolean S3(@Nullable List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r1) {
        return true;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e
    @Nullable
    public View getFirstReceiverView() {
        if (getMReceiverAdapter().getItemCount() <= 0) goto L8;
        RecyclerView.a0 r0 = this.f.findViewHolderForAdapterPosition(0);
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.itemView;
    L8:
        return null;
    }

    @NotNull
    protected final YYImageView getImgSelect() {
        return this.j;
    }

    @Nullable
    protected final a0 getMPresenter() {
        return this.k;
    }

    @NotNull
    public final com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b getMReceiverAdapter() {
        com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b r0 = this.g;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mReceiverAdapter");
        return null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e
    public void o(@NotNull GiftItemInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "selectedGift");
        a0 r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        Intrinsics.e(r0);
        if (r0.b() == true) goto L8;
    L10:
        a0 r1 = this.k;
        Intrinsics.e(r1);
        Q3(r1.g(), r2);
        return;
    L8:
        if (r2.isMultiplePropsHidden() == false) goto L10;
        L3();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.c
    public int s0(@Nullable com.yy.hiyo.wallet.base.revenue.gift.param.b r1) {
        if (r1 == null) goto L4;
        int r2 = r1.getIndex();
    L6:
        return r2 + 1;
    L4:
        r2 = 0;
        goto L6
    }

    protected final void setImgSelect(@NotNull YYImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    protected final void setMPresenter(@Nullable a0 r1) {
        this.k = r1;
    }

    public final void setMReceiverAdapter(@NotNull com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e
    public void setPresenter(@NotNull a0 r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.k = r2;
        if (r2.l() != 19) goto L6;
        getMReceiverAdapter().m(R.drawable.shape_border_max_avatar);
        return;
    }
}
