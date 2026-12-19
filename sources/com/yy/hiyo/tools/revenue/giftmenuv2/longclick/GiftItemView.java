package com.yy.hiyo.tools.revenue.giftmenuv2.longclick;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GiftItemView extends YYConstraintLayout {

    @NotNull
    public static final a l = null;

    @NotNull
    private final com.yy.hiyo.tools.revenue.giftmenuv2.longclick.callback.a d;

    @NotNull
    private YYTextView f;

    @NotNull
    private RecycleImageView g;

    @NotNull
    private RecycleImageView h;

    @NotNull
    private RecycleImageView i;

    @Nullable
    private PackageGiftInfo j;

    @NotNull
    private final j k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new a(null);
    }

    public GiftItemView(@NotNull Context r2, @NotNull com.yy.hiyo.tools.revenue.giftmenuv2.longclick.callback.a r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.d = r3;
        this.k = k.b(new GiftItemView$kvoBinder$2(this));
        View.inflate(getContext(), R.layout.gift_menu_item, this);
        setLayoutParams(new ViewGroup.LayoutParams(com.yy.appbase.f.h, -1));
        View r4 = findViewById(R.id.tvCount);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.tvCount)");
        this.f = (YYTextView) r4;
        View r5 = findViewById(R.id.bgGift);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.bgGift)");
        this.i = (RecycleImageView) r5;
        View r6 = findViewById(R.id.ivDiamond);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.ivDiamond)");
        this.g = (RecycleImageView) r6;
        View r7 = findViewById(R.id.ivGift);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.ivGift)");
        this.h = (RecycleImageView) r7;
        setOnClickListener(new com.yy.hiyo.tools.revenue.giftmenuv2.longclick.a(this));
    }

    private final com.yy.base.event.kvo.helper.a getKvoBinder() {
        return (com.yy.base.event.kvo.helper.a) this.k.getValue();
    }

    public static /* synthetic */ void r3(GiftItemView r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(GiftItemView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        PackageGiftInfo r2 = r0.j;
        if (r2 == null) goto L6;
        r0.d.w0(r2);
        return;
    }

    @NotNull
    public final com.yy.hiyo.tools.revenue.giftmenuv2.longclick.callback.a getCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getKvoBinder().a();
    }

    @KvoMethodAnnotation(name = "kvo_package_gift_count", sourceClass = PackageGiftInfo.class, thread = 1)
    public final void onGiftCountChanged(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        Integer r7 = (Integer) r6.o();
        if (r7 != null) goto L5;
        int r8 = 0;
    L6:
        m.l("GiftMenuItemView", "onGiftCountChanged count " + r8, new Object[0]);
        if (r8 <= 0) goto L9;
        this.g.setVisibility(8);
        this.f.setText(String.valueOf(r8));
        return;
    L9:
        PackageGiftInfo r9 = this.j;
        if (r9 == null) goto L12;
        GiftItemInfo r10 = r9.getGiftItemInfo();
    L13:
        long r1 = com.yy.hiyo.wallet.base.revenue.gift.c.o(r10);
        if (r1 <= 0) goto L20;
        this.g.setVisibility(0);
        PackageGiftInfo r11 = this.j;
        if (r11 != null) goto L18;
        return;
    L18:
        if (r11.getGiftItemInfo() == null) goto L25;
        YYTextView r12 = this.f;
        String r0 = String.valueOf(r1);
    L21:
        r12.setText(r0);
        return;
    L25:
        return;
    L20:
        r12 = this.f;
        r0 = x0.k(R.string.short_tips_free);
        goto L21
    L12:
        r10 = null;
        goto L13
    L5:
        r8 = r7.intValue();
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_package_gift_info", sourceClass = PackageGiftInfo.class, thread = 1)
    public final void onGiftIconChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        PackageGiftInfo r5 = this.j;
        if (r5 == null) goto L8;
        GiftItemInfo r6 = r5.getGiftItemInfo();
        if (r6 == null) goto L9;
        float r1 = 40;
        g.C(this.h, r6.getStaticIcon(), w0.d(r1), w0.d(r1));
        return;
    L9:
        return;
    }

    public final void setData(@NotNull PackageGiftInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        this.j = r2;
        getKvoBinder().a();
        getKvoBinder().d(r2);
    }
}
