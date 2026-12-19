package com.yy.hiyo.wallet.prop.common.pannel.ui.receiver;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.r;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.prop.common.pannel.a0;
import com.yy.hiyo.wallet.prop.common.pannel.b0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class InnerPKGiftReceiverHeaderView extends YYRelativeLayout implements com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.c, e {

    @NotNull
    private RecyclerView a;

    @NotNull
    private RecyclerView b;

    @NotNull
    private com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b c;

    @NotNull
    private com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b d;

    @Nullable
    private a0 f;

    @JvmOverloads
    public InnerPKGiftReceiverHeaderView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        View.inflate(r4, R.layout.layout_inner_pk_gift_receiver_header, this);
        View r6 = findViewById(R.id.rv_receiver_header_left);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.rv_receiver_header_left)");
        this.a = (RecyclerView) r6;
        View r7 = findViewById(R.id.rv_receiver_header_right);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.rv_receiver_header_right)");
        this.b = (RecyclerView) r7;
        LinearLayoutManager r8 = new LinearLayoutManager(r4, 0, false);
        com.yy.hiyo.wallet.prop.common.pannel.adapter.c r1 = new com.yy.hiyo.wallet.prop.common.pannel.adapter.c(R.drawable.icon_gift_header_selected);
        this.c = r1;
        r1.n(this);
        this.a.setLayoutManager(r8);
        this.a.setAdapter(this.c.j());
        LinearLayoutManager r9 = new LinearLayoutManager(r4, 0, false);
        com.yy.hiyo.wallet.prop.common.pannel.adapter.c r10 = new com.yy.hiyo.wallet.prop.common.pannel.adapter.c(R.drawable.icon_gift_header_selected);
        this.d = r10;
        r10.n(this);
        this.b.setLayoutManager(r9);
        this.b.setAdapter(this.d.j());
        setOnClickListener(new f());
    }

    public static /* synthetic */ void S(View r0) {
        T(r0);
    }

    private static final void T(View r0) {
    }

    private final void U(List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r3) {
        if (r.f(r3) == true) goto L11;
        Iterator<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L17;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r0 = r4.next();
        if (r0 == null) goto L6;
        r0.k(false);
        goto L6
    L17:
        return;
    }

    private final int V(int r1) {
        switch(r1) {
            case 0: goto L7;
            case 1: goto L6;
            case 2: goto L7;
            case 3: goto L6;
            case 4: goto L5;
            case 5: goto L4;
            case 6: goto L5;
            case 7: goto L4;
            default: goto L12;
        };
    L4:
        return 4;
    L5:
        return 3;
    L6:
        return 2;
    L7:
        return 1;
    L12:
        return r1;
    }

    private final void W(List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r12, com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.b r13) {
        if (this.f != null) goto L5;
        return;
    L5:
        U(r12);
        a0 r0 = this.f;
        Intrinsics.e(r0);
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r1 = r0.e();
        a0 r2 = this.f;
        Intrinsics.e(r2);
        List<Long> r3 = r2.a();
        Iterator<T> r4 = r1.iterator();
    L6:
        Object r5 = null;
        if (r4.hasNext() == false) goto L24;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r6 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) r4.next();
        Iterator<T> r7 = r12.iterator();
    L10:
        if (r7.hasNext() == false) goto L21;
        Object r8 = r7.next();
        com.yy.hiyo.wallet.base.revenue.gift.param.b r9 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) r8;
        if (r6 == null) goto L14;
        Long r10 = Long.valueOf(r6.p());
    L15:
        if (r9 == null) goto L17;
        Long r11 = Long.valueOf(r9.p());
    L19:
        if (Intrinsics.c(r10, r11) == false) goto L10;
        r5 = r8;
        goto L21
    L17:
        r11 = null;
        goto L19
    L14:
        r10 = null;
    L21:
        com.yy.hiyo.wallet.base.revenue.gift.param.b r14 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) r5;
        if (r14 == null) goto L6;
        r14.k(true);
        goto L6
    L24:
        Iterator<T> r15 = r3.iterator();
    L26:
        if (r15.hasNext() == false) goto L42;
        long r16 = ((Number) r15.next()).longValue();
        Iterator<T> r17 = r12.iterator();
    L29:
        if (r17.hasNext() == false) goto L37;
        Object r18 = r17.next();
        com.yy.hiyo.wallet.base.revenue.gift.param.b r19 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) r18;
        boolean r20 = false;
        if (r19 == null) goto L35;
        if (r16 != r19.p()) goto L35;
        r20 = true;
    L35:
        if (r20 == false) goto L29;
    L38:
        com.yy.hiyo.wallet.base.revenue.gift.param.b r21 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) r18;
        if (r21 == null) goto L26;
        r21.i(true);
        goto L26
    L37:
        r18 = null;
        goto L38
    L42:
        if (r13.getItemCount() <= 0) goto L45;
        h.e r22 = h.b(new b0(r13.getData(), r12));
        Intrinsics.checkNotNullExpressionValue(r22, "calculateDiff(\n         …          )\n            )");
        r13.p(r12);
        r22.c(r13.j());
        return;
    L45:
        if ((!r12.isEmpty()) == false) goto L68;
        r13.p(r12);
        r13.f();
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e
    public void D0() {
        e.a.b(this);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.c
    public void L(@Nullable com.yy.hiyo.wallet.base.revenue.gift.param.b r2) {
        a0 r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        Intrinsics.e(r0);
        r0.f(r2);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e
    public void P2(@Nullable List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r9) {
        if (r9 == null) goto L37;
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        Iterator<T> r10 = r9.iterator();
    L5:
        if (r10.hasNext() == false) goto L36;
        Object r2 = r10.next();
        com.yy.hiyo.wallet.base.revenue.gift.param.b r3 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) r2;
        boolean r4 = true;
        if (r3 != null) goto L9;
    L11:
        boolean r6 = false;
    L12:
        if (r6 == true) goto L33;
        if (r3 != null) goto L15;
    L17:
        boolean r7 = false;
    L18:
        if (r7 == true) goto L33;
        if (r3 != null) goto L21;
    L23:
        boolean r8 = false;
    L24:
        if (r8 == true) goto L33;
        if (r3 != null) goto L27;
    L29:
        boolean r5 = false;
    L30:
        if (r5 == true) goto L33;
        r4 = false;
        goto L33
    L27:
        if (r3.getIndex() != 5) goto L29;
        r5 = true;
        goto L30
    L21:
        if (r3.getIndex() != 4) goto L23;
        r8 = true;
        goto L24
    L15:
        if (r3.getIndex() != 1) goto L17;
        r7 = true;
    L33:
        if (r4 == true) goto L34;
        r1.add(r2);
        goto L5
    L34:
        r0.add(r2);
        goto L5
    L9:
        if (r3.getIndex() != 0) goto L11;
        r6 = true;
        goto L12
    L36:
        Pair r11 = new Pair(r0, r1);
    L38:
        if (r11 == null) goto L41;
        List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r12 = (List) r11.getFirst();
        if (r12 == null) goto L41;
    L42:
        W(r12, this.c);
        if (r11 == null) goto L46;
        List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r13 = (List) r11.getSecond();
        if (r13 == null) goto L46;
    L47:
        W(r13, this.d);
        return;
    L46:
        r13 = new ArrayList();
    L41:
        r12 = new ArrayList();
        goto L42
    L37:
        r11 = null;
        goto L38
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e
    @Nullable
    public View getFirstReceiverView() {
        return e.a.a(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e
    public void o(@NotNull GiftItemInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "selectedGift");
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.c
    public int s0(@Nullable com.yy.hiyo.wallet.base.revenue.gift.param.b r1) {
        if (r1 == null) goto L4;
        int r2 = r1.getIndex();
    L6:
        return V(r2);
    L4:
        r2 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e
    public void setPresenter(@NotNull a0 r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.f = r2;
    }
}
