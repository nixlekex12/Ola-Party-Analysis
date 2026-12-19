package com.yy.hiyo.wallet.prop.im.panel;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.databinding.f0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImGiftTabPage extends YYFrameLayout {

    @NotNull
    private final ImGiftPanelData a;

    @NotNull
    private final f0 b;

    @NotNull
    private final f c;

    public static final class a extends RecyclerView.l {
        final /* synthetic */ int a;
        final /* synthetic */ int b;

        a(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        private final boolean b(int r2) {
            if (r2 >= this.b) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            if (b(r4.getChildLayoutPosition(r3)) == false) goto L6;
            r2.top = this.a;
            return;
        }
    }

    public ImGiftTabPage(@NotNull Context r6, @NotNull ImGiftPanelData r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "giftData");
        super(r6);
        this.a = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r1 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        f0 r9 = f0.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…mTabPageBinding::inflate)");
        this.b = r9;
        f r0 = new f();
        this.c = r0;
        int r2 = w0.d(10);
        r9.b.setLayoutManager(new GridLayoutManager(r6, 4));
        r9.b.addItemDecoration(new a(r2, 4));
        r9.b.setAdapter(r0);
        CommonExtensionsKt.s(r0, GiftItemInfo.class, new AnonymousClass2(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r10 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = f0.b(r10, this);
        goto L7
    }

    public static final /* synthetic */ ImGiftPanelData gc(ImGiftTabPage r0) {
        return r0.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setGiftList(@NotNull List<? extends GiftItemInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "giftList");
        this.c.y(r2);
        this.c.notifyDataSetChanged();
    }
}
