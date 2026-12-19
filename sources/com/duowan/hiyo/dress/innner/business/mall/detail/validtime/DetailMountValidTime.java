package com.duowan.hiyo.dress.innner.business.mall.detail.validtime;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.duowan.hiyo.dress.databinding.k;
import com.duowan.hiyo.dress.innner.business.history.e;
import com.duowan.hiyo.dress.innner.service.ItemUiState;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.w0;
import com.yy.framework.extension.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import net.ihago.money.api.dressup.PriceItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DetailMountValidTime extends YYLinearLayout {

    @NotNull
    private final k a;

    @NotNull
    private final f b;

    @SourceDebugExtension
    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            if (r4.getChildAdapterPosition(r3) <= 0) goto L6;
            r2.left = w0.d(15);
            return;
        }
    }

    @JvmOverloads
    public DetailMountValidTime(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        k r8 = k.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Dre…alidTimeBinding::inflate)");
        this.a = r8;
        f r9 = new f();
        this.b = r9;
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        e.a(r9, com.duowan.hiyo.dress.innner.business.mall.detail.validtime.a.class, AnonymousClass1.INSTANCE);
        r8.b.setAdapter(r9);
        r8.b.addItemDecoration(new a());
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = k.b(r10, this);
        goto L7
    }

    public /* synthetic */ DetailMountValidTime(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    @NotNull
    public final f getAdapter() {
        return this.b;
    }

    @NotNull
    public final k getVb() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void r(@NotNull MallItem r5, @NotNull ItemUiState r6) {
        Intrinsics.checkNotNullParameter(r5, "mallItem");
        Intrinsics.checkNotNullParameter(r6, "itemUiState");
        List<PriceItem> r0 = r5.getPriceList();
        ArrayList r1 = new ArrayList(r.w(r0, 10));
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        r1.add(new com.duowan.hiyo.dress.innner.business.mall.detail.validtime.a(r5, (PriceItem) r2.next(), r6));
        goto L4
    L6:
        this.b.y(r1);
        this.b.notifyDataSetChanged();
    }
}
