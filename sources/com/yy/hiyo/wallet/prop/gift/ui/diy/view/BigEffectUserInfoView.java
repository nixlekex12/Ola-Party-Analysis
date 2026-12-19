package com.yy.hiyo.wallet.prop.gift.ui.diy.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class BigEffectUserInfoView extends YYFrameLayout {

    @NotNull
    private CircleImageView a;

    @NotNull
    private final CircleImageView b;

    @NotNull
    private final CircleImageView c;

    @NotNull
    private final CircleImageView d;

    @NotNull
    private final ViewGroup f;

    @NotNull
    private final TextView g;

    @NotNull
    private final TextView h;

    @NotNull
    private final TextView i;

    @NotNull
    private final RecycleImageView j;

    @NotNull
    private final RecycleImageView k;

    @NotNull
    private final List<CircleImageView> l;

    public static final class a implements t {
        final /* synthetic */ RecycleImageView a;

        a(RecycleImageView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@NotNull String r1, long r2) {
            Intrinsics.checkNotNullParameter(r1, "reason");
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfo");
            if (r.f(r3) == false) goto L5;
            return;
        L5:
            UserInfoKS r4 = r3.get(0);
            com.yy.base.imageloader.g.R(this.a, r4.avatar, com.yy.appbase.ui.utils.b.a(r4.sex));
        }
    }

    @JvmOverloads
    public BigEffectUserInfoView(@NotNull Context r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6);
        ArrayList r7 = new ArrayList();
        this.l = r7;
        LayoutInflater.from(r5).inflate(R.layout.layout_big_effect_flash, this, true);
        View r8 = findViewById(R.id.header_sender);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.header_sender)");
        this.a = (CircleImageView) r8;
        View r9 = findViewById(R.id.header_receiver);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.header_receiver)");
        CircleImageView r10 = (CircleImageView) r9;
        this.b = r10;
        View r0 = findViewById(R.id.header_receiver2);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.header_receiver2)");
        CircleImageView r1 = (CircleImageView) r0;
        this.c = r1;
        View r2 = findViewById(R.id.header_receiver3);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.header_receiver3)");
        CircleImageView r3 = (CircleImageView) r2;
        this.d = r3;
        View r4 = findViewById(R.id.header_receiver_layout);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.header_receiver_layout)");
        this.f = (ViewGroup) r4;
        View r11 = findViewById(R.id.nick_sender);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.nick_sender)");
        this.g = (TextView) r11;
        View r12 = findViewById(R.id.nick_receiver);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.nick_receiver)");
        this.h = (TextView) r12;
        View r13 = findViewById(R.id.count);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.count)");
        this.i = (TextView) r13;
        View r14 = findViewById(R.id.banner_bg);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.banner_bg)");
        this.k = (RecycleImageView) r14;
        View r15 = findViewById(R.id.gift_icon);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById(R.id.gift_icon)");
        this.j = (RecycleImageView) r15;
        r7.add(r10);
        r7.add(r1);
        r7.add(r3);
    }

    public static /* synthetic */ void gc(RecycleImageView r0, UserInfoKS r1) {
        jc(r0, r1);
    }

    private final void hc(final RecycleImageView r8, long r9) {
        if (r9 > 0) goto L5;
        return;
    L5:
        if (ServiceManagerProxy.d() == null) goto L15;
        c0 r3 = ServiceManagerProxy.d();
        Intrinsics.e(r3);
        if (r3.U(g0.class) == null) goto L17;
        final UserInfoKS r4 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r9);
        Intrinsics.checkNotNullExpressionValue(r4, "getService(IUserInfoServ…ss.java).getUserInfo(uid)");
        if (r4.ver <= 0) goto L12;
        u.W(new com.yy.hiyo.wallet.prop.gift.ui.diy.view.a(r8, r4));
        return;
    L12:
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        ((g0) r1.U(g0.class)).EB(r9, new a(r8));
        return;
    L17:
        return;
    }

    private static final void jc(RecycleImageView r1, UserInfoKS r2) {
        Intrinsics.checkNotNullParameter(r1, "$imageView");
        Intrinsics.checkNotNullParameter(r2, "$userInfoKS");
        com.yy.base.imageloader.g.R(r1, r2.avatar, com.yy.appbase.ui.utils.b.a(r2.sex));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void lc(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r10, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r10, "result");
        Intrinsics.checkNotNullParameter(r11, "propIcon");
        String r0 = r10.h().m();
        List<com.yy.hiyo.wallet.base.revenue.gift.bean.f> r1 = r10.h().h();
        int r2 = r10.h().c();
        long r3 = r10.h().j();
        String r6 = null;
        if (TextUtils.isEmpty(r11) == true) goto L6;
    L12:
        this.g.setText(r0);
        this.i.setText(x0.l(R.string.short_tips_gift_combo, new Object[]{Integer.valueOf(r2)}));
        com.yy.base.imageloader.g.R(this.j, r11, R.drawable.icon_gift_default);
        hc(this.a, r3);
        if (r1 == null) goto L15;
        int r12 = r1.size();
    L16:
        if (r12 <= 0) goto L35;
        if (r1 == null) goto L21;
        com.yy.hiyo.wallet.base.revenue.gift.bean.f r13 = r1.get(0);
        if (r13 == null) goto L21;
        r6 = r13.a();
    L21:
        if (r1 == null) goto L23;
        int r14 = r1.size();
    L24:
        if (r14 <= 1) goto L26;
        r6 = x0.k(R.string.tips_recv_all);
    L26:
        this.h.setText(r6);
        Iterator<com.yy.hiyo.wallet.base.revenue.gift.bean.f> r15 = r1.iterator();
        int r16 = 0;
    L28:
        if (r15.hasNext() == false) goto L40;
        com.yy.hiyo.wallet.base.revenue.gift.bean.f r4 = r15.next();
        if (r16 >= this.l.size()) goto L41;
        if (r4 == null) goto L34;
        hc(this.l.get(r16), r4.b());
        this.l.get(r16).setVisibility(0);
    L34:
        r16 = r16 + 1;
        goto L28
    L41:
        return;
    L40:
        return;
    L23:
        r14 = 0;
        goto L24
    L35:
        return;
    L15:
        r12 = 0;
        goto L16
    L6:
        if (r10.p() != null) goto L8;
        r11 = "";
        goto L12
    L8:
        GiftItemInfo r17 = r10.p();
        if (r17 == null) goto L11;
        r11 = r17.getStaticIcon();
        goto L12
    L11:
        r11 = null;
        goto L12
    }
}
