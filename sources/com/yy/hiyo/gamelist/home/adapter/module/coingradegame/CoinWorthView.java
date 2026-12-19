package com.yy.hiyo.gamelist.home.adapter.module.coingradegame;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextSwitcher;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.coins.base.GameCoinStateData;
import com.yy.weight.extensions.k;
import java.text.NumberFormat;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class CoinWorthView extends YYLinearLayout {

    @Nullable
    private TextSwitcher a;

    @Nullable
    private TextSwitcher b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    @NotNull
    private final a d;

    public static final class a implements Runnable {
        final /* synthetic */ CoinWorthView a;

        a(CoinWorthView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.C();
            this.a.postDelayed(this, 2000);
        }
    }

    public CoinWorthView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.c = new com.yy.base.event.kvo.helper.a(this);
        this.d = new a(this);
        initView();
    }

    public CoinWorthView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.c = new com.yy.base.event.kvo.helper.a(this);
        this.d = new a(this);
        initView();
    }

    public CoinWorthView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.c = new com.yy.base.event.kvo.helper.a(this);
        this.d = new a(this);
        initView();
    }

    private static final View A(CoinWorthView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        return r1.getWorthTextView();
    }

    private static final void B(View r1) {
        com.yy.hiyo.coins.base.f.e(ServiceManagerProxy.d(), false);
    }

    private final void D(TextSwitcher r3, String r4) {
        if (r3 == null) goto L4;
        View r0 = r3.getCurrentView();
    L6:
        if ((r0 instanceof YYTextView) == true) goto L8;
        return;
    L8:
        if (p1.k(((YYTextView) r0).getText().toString(), r4) == true) goto L13;
        if (r3 == null) goto L14;
        r3.setText(r4);
        return;
    L14:
        return;
    L13:
        return;
    L4:
        r0 = null;
        goto L6
    }

    private final YYTextView getCoinAmountTextView() {
        YYTextView r0 = new YYTextView(getContext());
        r0.setTextSize(14.0f);
        r0.setTextColor(x0.b(R.color.color_672500));
        r0.setIncludeFontPadding(false);
        k.H(r0);
        return r0;
    }

    private final YYTextView getWorthTextView() {
        YYTextView r0 = new YYTextView(getContext());
        r0.setTextSize(12.0f);
        r0.setTextColor(x0.b(R.color.color_FF6C3C));
        r0.setIncludeFontPadding(false);
        k.H(r0);
        return r0;
    }

    private final void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_coin_with_worth, this);
        this.a = (TextSwitcher) findViewById(R.id.ts_coin_amount);
        this.b = (TextSwitcher) findViewById(R.id.ts_worth);
        TextSwitcher r0 = this.a;
        if (r0 == null) goto L5;
        r0.setFactory(new f(this));
    L5:
        TextSwitcher r1 = this.b;
        if (r1 == null) goto L8;
        r1.setFactory(new g(this));
    L8:
        com.yy.base.event.kvo.helper.a r2 = this.c;
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L13;
        com.yy.hiyo.coins.base.g r4 = (com.yy.hiyo.coins.base.g) r3.U(com.yy.hiyo.coins.base.g.class);
        if (r4 == null) goto L13;
        GameCoinStateData r5 = r4.CL();
    L14:
        r2.d(r5);
        setOnClickListener(new h());
        return;
    L13:
        r5 = null;
        goto L14
    }

    public static /* synthetic */ void r(View r0) {
        B(r0);
    }

    public static /* synthetic */ View s(CoinWorthView r0) {
        return z(r0);
    }

    public static /* synthetic */ View u(CoinWorthView r0) {
        return A(r0);
    }

    private static final View z(CoinWorthView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        return r1.getCoinAmountTextView();
    }

    public final void C() {
        GameCoinStateData r0 = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).CL();
        if (r0 == null) goto L31;
        long r1 = r0.gameCoinCount;
        TextSwitcher r3 = this.a;
        if (r1 <= 1000000) goto L7;
        String r2 = p1.t(r1, 1);
        Intrinsics.checkNotNullExpressionValue(r2, "getFormatedNumber(it.gameCoinCount, 1)");
    L8:
        D(r3, r2);
        com.yy.hiyo.coins.base.a r4 = r0.coinWorth;
        int r5 = 0;
        if (r4 != null) goto L11;
    L13:
        boolean r6 = false;
    L14:
        if (r6 == false) goto L27;
        float r7 = r0.gameCoinCount;
        com.yy.hiyo.coins.base.a r8 = r0.coinWorth;
        Intrinsics.e(r8);
        float r9 = r7 * r8.b();
        NumberFormat r10 = NumberFormat.getNumberInstance();
        if (r9 >= 1000.0f) goto L19;
        r5 = 1;
    L19:
        r10.setMaximumFractionDigits(r5);
        if (r9 <= 1000000.0f) goto L22;
        String r11 = p1.t((long) r9, 1);
    L23:
        TextSwitcher r12 = this.b;
        if (r12 == null) goto L26;
        k.Y(r12);
    L26:
        TextSwitcher r13 = this.b;
        StringBuilder r14 = new StringBuilder();
        r14.append("≈ ");
        com.yy.hiyo.coins.base.a r15 = r0.coinWorth;
        Intrinsics.e(r15);
        r14.append(r15.c());
        r14.append(' ');
        r14.append(r11);
        D(r13, r14.toString());
        return;
    L22:
        r11 = r10.format(Float.valueOf(r9));
        goto L23
    L27:
        TextSwitcher r16 = this.b;
        if (r16 == null) goto L33;
        k.E(r16);
        return;
    L33:
        return;
    L11:
        if (r4.a() != true) goto L13;
        r6 = true;
        goto L14
    L7:
        r2 = String.valueOf(r1);
        goto L8
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "gameCoinCount", sourceClass = GameCoinStateData.class, thread = 1)
    public final void onGameCoinCountChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (r2.i() == false) goto L6;
        C();
        return;
    }

    @KvoMethodAnnotation(name = "coinWorth", sourceClass = GameCoinStateData.class, thread = 1)
    public final void onGameCoinWorthChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        C();
    }
}
