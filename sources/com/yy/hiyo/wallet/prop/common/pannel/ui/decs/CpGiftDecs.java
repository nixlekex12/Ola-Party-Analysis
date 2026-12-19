package com.yy.hiyo.wallet.prop.common.pannel.ui.decs;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x1;
import com.yy.hiyo.cp.base.bean.CpSeatData;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelData;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class CpGiftDecs extends YYConstraintLayout {

    @NotNull
    public static final a m = null;

    @Nullable
    private final com.yy.hiyo.wallet.prop.common.pannel.x d;

    @Nullable
    private final com.yy.hiyo.wallet.prop.common.pannel.b f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @Nullable
    private CpSeatData i;

    @Nullable
    private ShowGiftPanelParam j;

    @Nullable
    private GiftItemInfo k;

    @NotNull
    private final com.yy.hiyo.wallet.databinding.j l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        m = new a(null);
    }

    public CpGiftDecs(@NotNull Context r3, @Nullable com.yy.hiyo.wallet.prop.common.pannel.x r4, @Nullable com.yy.hiyo.wallet.prop.common.pannel.b r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.d = r4;
        this.f = r5;
        this.g = kotlin.k.b(new CpGiftDecs$kvoBinder$2(this));
        this.h = kotlin.k.b(new CpGiftDecs$tvTittle$2(this));
        LayoutInflater r6 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.wallet.databinding.j r7 = com.yy.hiyo.wallet.databinding.j.c(r6, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(context, …bateListBinding::inflate)");
        this.l = r7;
        FontUtils.d(r7.h, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        setOnClickListener(new com.yy.hiyo.wallet.prop.common.pannel.ui.decs.a(this));
        setVisibility(8);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r8 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.wallet.databinding.j.c(r8, this, true);
        goto L7
    }

    private final com.yy.base.event.kvo.helper.a getKvoBinder() {
        return (com.yy.base.event.kvo.helper.a) this.g.getValue();
    }

    private final YYTextView getTvTittle() {
        return (YYTextView) this.h.getValue();
    }

    public static /* synthetic */ void r3(CpGiftDecs r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(CpGiftDecs r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        CpSeatData r8 = r6.i;
        if (r8 == null) goto L10;
        String r2 = r8.getJumpUrl();
        if (r2 == null) goto L11;
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r2);
        com.yy.hiyo.wallet.prop.common.pannel.x r0 = r6.d;
        if (r0 == null) goto L12;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.b(r0, r6.k, r2, 0, 4, null);
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void t3() {
        CpSeatData r0 = this.i;
        if (r0 == null) goto L65;
        getTvTittle().setText(r0.getTest());
        ArrayList r1 = new ArrayList();
        ShowGiftPanelParam r2 = this.j;
        if (r2 == null) goto L12;
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r3 = r2.getSeatUser();
        if (r3 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue(r3, "seatUser");
        Iterator<T> r4 = r3.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        r1.add(Long.valueOf(((com.yy.hiyo.wallet.base.revenue.gift.param.b) r4.next()).p()));
    L12:
        List<UserInfo> r5 = r0.getList();
        ArrayList r6 = new ArrayList();
        Iterator<T> r7 = r5.iterator();
    L14:
        if (r7.hasNext() == false) goto L18;
        Object r8 = r7.next();
        if (r1.contains(((UserInfo) r8).uid) == false) goto L14;
        r6.add(r8);
        goto L14
    L18:
        int r9 = 0;
        boolean r10 = true;
    L20:
        if (r9 >= 4) goto L46;
        if (r9 == 0) goto L41;
        if (r9 != 1) goto L24;
        CircleImageView r11 = this.l.d;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.recvAvatar2");
        if (u3(r9, r6, r11) == true) goto L39;
    L32:
        r10 = false;
    L45:
        r9 = r9 + 1;
        goto L20
    L39:
        if (r10 == false) goto L32;
    L31:
        r10 = true;
        goto L45
    L24:
        if (r9 != 2) goto L26;
        CircleImageView r12 = this.l.f;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.recvAvatar3");
        if (u3(r9, r6, r12) == false) goto L32;
        if (r10 == false) goto L32;
    L26:
        if (r9 != 3) goto L45;
        CircleImageView r13 = this.l.g;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.recvAvatar4");
        if (u3(r9, r6, r13) == false) goto L32;
        if (r10 == false) goto L32;
    L41:
        CircleImageView r14 = this.l.c;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.recvAvatar1");
        if (u3(r9, r6, r14) == false) goto L32;
        if (r10 == false) goto L32;
    L46:
        if (r10 == true) goto L48;
        return;
    L48:
        if (getVisibility() == 8) goto L67;
        setVisibility(8);
        com.yy.hiyo.wallet.prop.common.pannel.b r15 = this.f;
        if (r15 == null) goto L68;
        GiftPanelData r16 = r15.getData();
        if (r16 == null) goto L69;
        r16.refreshSelectGift();
        return;
    L69:
        return;
    L68:
        return;
    L67:
        return;
    }

    private final boolean u3(int r3, List<UserInfo> r4, CircleImageView r5) {
        com.yy.base.imageloader.g.P(r5, R.drawable.icon_week_gift_default_avatar);
        r5.setVisibility(8);
        if (r3 >= r4.size()) goto L20;
        r5.setVisibility(0);
        com.yy.base.imageloader.g.Q(r5, r4.get(r3).avatar + x1.s(40));
        if (getVisibility() == 0) goto L14;
        setVisibility(0);
        com.yy.hiyo.wallet.prop.common.pannel.b r6 = this.f;
        if (r6 == null) goto L11;
        GiftPanelData r7 = r6.getData();
        if (r7 == null) goto L11;
        r7.refreshSelectGift();
    L11:
        com.yy.hiyo.wallet.prop.common.pannel.x r8 = this.d;
        if (r8 == null) goto L14;
        r8.b();
    L14:
        YYTextView r9 = getTvTittle();
        Intrinsics.checkNotNullExpressionValue(r9, "tvTittle");
        ViewGroup.LayoutParams r10 = r9.getLayoutParams();
        if (r10 == null) goto L19;
        ConstraintLayout.LayoutParams r11 = (ConstraintLayout.LayoutParams) r10;
        r11.p = r5.getId();
        r9.setLayoutParams(r11);
        return false;
    L19:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L20:
        return true;
    }

    public final void Rb(@NotNull ShowGiftPanelParam r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        getKvoBinder().a();
        setVisibility(8);
        CpSeatData r0 = ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).K5(true, null);
        this.i = r0;
        this.j = r4;
        getKvoBinder().d(r0);
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.x getGiftDecsCallback() {
        return this.d;
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.b getPresenter() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "seatCpUser", sourceClass = CpSeatData.class, thread = 1)
    public final void onCpChange(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        if (((List) r6.o()) == null) goto L33;
        StringBuilder r7 = new StringBuilder();
        r7.append("onCpChange ");
        CpSeatData r0 = this.i;
        List<UserInfo> r1 = null;
        if (r0 == null) goto L7;
        List<UserInfo> r2 = r0.getList();
    L8:
        boolean r3 = true;
        if (r2 != null) goto L11;
    L14:
        boolean r4 = true;
    L15:
        r7.append(r4);
        com.yy.base.logger.m.l("CpGiftDecs", r7.toString(), new Object[0]);
        CpSeatData r8 = this.i;
        if (r8 == null) goto L18;
        r1 = r8.getList();
    L18:
        if (r1 != null) goto L20;
    L23:
        if (r3 == true) goto L25;
        t3();
        return;
    L25:
        if (getVisibility() == 8) goto L34;
        setVisibility(8);
        com.yy.hiyo.wallet.prop.common.pannel.b r9 = this.f;
        if (r9 == null) goto L35;
        GiftPanelData r10 = r9.getData();
        if (r10 == null) goto L36;
        r10.refreshSelectGift();
        return;
    L36:
        return;
    L35:
        return;
    L34:
        return;
    L20:
        if (r1.isEmpty() == true) goto L23;
        r3 = false;
        goto L23
    L11:
        if (r2.isEmpty() == true) goto L14;
        r4 = false;
        goto L15
    L7:
        r2 = null;
        goto L8
    }

    public final void onHide() {
        getKvoBinder().a();
        this.i = null;
        this.j = null;
    }

    public final void setGiftInfo(@Nullable GiftItemInfo r1) {
        this.k = r1;
    }
}
