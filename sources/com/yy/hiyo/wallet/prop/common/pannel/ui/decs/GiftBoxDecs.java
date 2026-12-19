package com.yy.hiyo.wallet.prop.common.pannel.ui.decs;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.giftpanel.GiftBoxDesc;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GiftBoxDecs extends YYConstraintLayout {

    @Nullable
    private final com.yy.hiyo.wallet.prop.common.pannel.x d;

    @NotNull
    private final RecycleImageView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final YYRecyclerView h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private String j;

    @Nullable
    private GiftItemInfo k;

    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            r2.set(com.yy.appbase.f.a, 0, 0, 0);
        }
    }

    public static final class b implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<? extends GiftItemInfo>> {
        final /* synthetic */ GiftBoxDecs a;

        b(GiftBoxDecs r1) {
            this.a = r1;
        }

        public void a(@Nullable List<? extends GiftItemInfo> r2) {
            if (r2 == null) goto L5;
            GiftBoxDecs.t3(this.a).y(r2);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<? extends GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
        }
    }

    public GiftBoxDecs(@NotNull Context r5, @Nullable com.yy.hiyo.wallet.prop.common.pannel.x r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        this.d = r6;
        this.i = kotlin.k.b(GiftBoxDecs$adapter$2.INSTANCE);
        this.j = "";
        View.inflate(r5, R.layout.layout_gift_box_decs, this);
        View r7 = findViewById(R.id.bgImg);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.bgImg)");
        this.f = (RecycleImageView) r7;
        View r8 = findViewById(R.id.tittleTv);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.tittleTv)");
        YYTextView r9 = (YYTextView) r8;
        this.g = r9;
        View r0 = findViewById(R.id.giftRecy);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.giftRecy)");
        YYRecyclerView r1 = (YYRecyclerView) r0;
        this.h = r1;
        getAdapter().w(GiftItemInfo.class, com.yy.hiyo.wallet.prop.common.pannel.ui.holder.d.d.a(r5));
        LinearLayoutManager r2 = new LinearLayoutManager(r5, 0, false);
        r1.setAdapter(getAdapter());
        r1.setLayoutManager(r2);
        r1.addItemDecoration(new a());
        setOnClickListener(new h(this));
        FontUtils.d(r9, FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
    }

    private final me.drakeet.multitype.f getAdapter() {
        return (me.drakeet.multitype.f) this.i.getValue();
    }

    public static /* synthetic */ void r3(GiftBoxDecs r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(GiftBoxDecs r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        c0 r9 = ServiceManagerProxy.d();
        if (r9 == null) goto L7;
        i0 r10 = (i0) r9.U(i0.class);
        if (r10 == null) goto L7;
        r10.nO(r7.j);
    L7:
        com.yy.hiyo.wallet.prop.common.pannel.x r1 = r7.d;
        if (r1 == null) goto L11;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.b(r1, r7.k, r7.j, 0, 4, null);
        return;
    }

    public static final /* synthetic */ me.drakeet.multitype.f t3(GiftBoxDecs r0) {
        return r0.getAdapter();
    }

    private final void u3(int r4) {
        com.yy.hiyo.wallet.prop.common.pannel.x r5 = this.d;
        if (r5 == null) goto L5;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.a(r5, 0, 0, 2, null);
    L5:
        setVisibility(0);
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.x getMGiftDecsCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void v3(@NotNull GiftItemInfo r9, @NotNull GiftBoxDesc r10, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r9, "giftItemInfo");
        Intrinsics.checkNotNullParameter(r10, "boxDesc");
        Intrinsics.checkNotNullParameter(r11, "jumpUrl");
        this.j = r11;
        this.k = r9;
        u3(r9.getPropsId());
        this.g.setText(r10.text);
        this.g.setSelected(true);
        com.yy.base.imageloader.g.R(this.f, CommonExtensionsKt.C(r10.bg_pic, 1080, 400, false, 4, null), R.drawable.shape_bg_gift_box_desc);
        com.yy.hiyo.wallet.base.k r0 = (com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class);
        List<Reward> r12 = r10.gifts;
        Intrinsics.checkNotNullExpressionValue(r12, "boxDesc.gifts");
        ArrayList r1 = new ArrayList(kotlin.collections.r.w(r12, 10));
        Iterator<T> r13 = r12.iterator();
    L4:
        if (r13.hasNext() == false) goto L6;
        r1.add(((Reward) r13.next()).reward_id);
        goto L4
    L6:
        r0.PF(r1, new b(this));
        com.yy.hiyo.wallet.prop.common.pannel.x r2 = this.d;
        if (r2 == null) goto L11;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.c(r2, r9, r11, 0, 4, null);
        return;
    }
}
