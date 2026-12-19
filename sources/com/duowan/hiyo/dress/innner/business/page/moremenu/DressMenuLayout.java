package com.duowan.hiyo.dress.innner.business.page.moremenu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.duowan.hiyo.dress.databinding.g1;
import com.duowan.hiyo.dress.innner.business.page.moremenu.gender.DressMenuGenderHolder;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.weight.bubble.BubbleLinearLayout;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressMenuLayout extends YYFrameLayout {

    @NotNull
    private final g1 a;

    @NotNull
    private final BubbleLinearLayout b;

    @NotNull
    private final f c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    @Nullable
    private DressMenuData f;

    public static final class a extends BaseItemBinder<DressMenuItemData, DressMenuCommonHolder> {
        a() {
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @NotNull
        protected DressMenuCommonHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            return new DressMenuCommonHolder(r4, null, 2, null);
        }
    }

    public static final class b extends BaseItemBinder<DressMenuItemData, DressMenuGenderHolder> {
        b() {
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @NotNull
        protected DressMenuGenderHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            return new DressMenuGenderHolder(r4, null, 2, null);
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[KvoListHelper.KvoListChangeType.values().length];
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Replace.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Remove.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Reload.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Move.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    @JvmOverloads
    public DressMenuLayout(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        g1 r7 = g1.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…nuLayoutBinding::inflate)");
        this.a = r7;
        BubbleLinearLayout r8 = r7.c;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.settingBubble");
        this.b = r8;
        f r0 = new f();
        this.c = r0;
        this.d = new com.yy.base.event.kvo.helper.a(this);
        r8.setCornerRadius(w0.d(5.0f));
        r8.setFillColor(x0.b(R.color.white));
        r7.b.setAdapter(r0);
        r0.v(DressMenuItemData.class).c(new me.drakeet.multitype.d[]{new a(), new b()}).a(new com.duowan.hiyo.dress.innner.business.page.moremenu.a());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = g1.b(r9, this);
        goto L7
    }

    public /* synthetic */ DressMenuLayout(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ int gc(int r0, DressMenuItemData r1) {
        return hc(r0, r1);
    }

    private static final int hc(int r0, DressMenuItemData r1) {
        Intrinsics.checkNotNullParameter(r1, "t");
        if (r1.getId() != DressMenuId.GENDER) goto L6;
        return 1;
    L6:
        return 0;
    }

    @NotNull
    public final BubbleLinearLayout getBubbleLayout() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setMenuData(@NotNull DressMenuData r3) {
        Intrinsics.checkNotNullParameter(r3, "menuData");
        this.f = r3;
        this.c.y(r3.getMenus());
        this.c.notifyDataSetChanged();
        this.d.d(r3);
    }

    @KvoMethodAnnotation(name = "kvo_menus", sourceClass = DressMenuData.class)
    public final void updateDatas(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        List<?> r0 = (List) r3.o();
        if (r0 == null) goto L24;
        this.c.y(r0);
        KvoListHelper.a r1 = KvoListHelper.a(r3);
        KvoListHelper.KvoListChangeType r4 = KvoListHelper.b(r3);
        int r5 = c.a[r4.ordinal()];
        if (r5 != 1) goto L10;
        this.c.notifyItemRangeInserted(r1.a, r1.b);
        return;
    L10:
        if (r5 != 2) goto L12;
        this.c.notifyItemRangeChanged(r1.a, r1.b);
        return;
    L12:
        if (r5 != 3) goto L14;
        this.c.notifyItemRangeRemoved(r1.a, r1.b);
        return;
    L14:
        if (r5 != 4) goto L16;
        this.c.notifyDataSetChanged();
        return;
    L16:
        if (r5 != 5) goto L29;
        f r6 = this.c;
        int r2 = r1.a;
        r6.notifyItemMoved(r2, r1.b + r2);
        return;
    L29:
        return;
    }
}
