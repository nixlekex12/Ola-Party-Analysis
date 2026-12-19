package com.yy.hiyo.channel.component.bottombar.fansbadge;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.databinding.r3;
import com.yy.hiyo.channel.databinding.y0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FansBadgeContainer extends YYConstraintLayout {

    @NotNull
    private final r3 d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @Nullable
    private c h;

    @NotNull
    private final List<FansBadgeBean> i;

    @NotNull
    private final f j;

    public static final class a extends RecyclerView.l {
        final /* synthetic */ FansBadgeContainer a;

        a(FansBadgeContainer r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            int r6 = r4.getChildAdapterPosition(r3) % 3;
            if (r6 != 0) goto L8;
            int r7 = FansBadgeContainer.s3(this.a);
        L5:
            int r8 = FansBadgeContainer.s3(this.a);
            int r9 = FansBadgeContainer.t3(this.a);
        L6:
            r2.set(r7, r8, r9, FansBadgeContainer.s3(this.a));
            return;
        L8:
            if (r6 != 2) goto L10;
            r7 = FansBadgeContainer.t3(this.a);
            r8 = FansBadgeContainer.s3(this.a);
            r9 = FansBadgeContainer.s3(this.a);
            goto L6
        L10:
            r7 = FansBadgeContainer.t3(this.a);
            goto L5
        }
    }

    @SourceDebugExtension
    public static final class b extends BaseItemBinder<FansBadgeBean, com.yy.hiyo.channel.component.bottombar.fansbadge.b> {
        final /* synthetic */ FansBadgeContainer b;

        public static final class a implements com.yy.hiyo.channel.component.bottombar.fansbadge.b.a {
            final /* synthetic */ FansBadgeContainer a;

            a(FansBadgeContainer r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.component.bottombar.fansbadge.b.a
            public void a(@NotNull FansBadgeBean r3, int r4) {
                Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
                if (r4 < 0) goto L9;
                c r0 = FansBadgeContainer.r3(this.a);
                if (r0 == null) goto L7;
                r0.a(r3, r3.e());
            L7:
                FansBadgeContainer.u3(this.a, r3, r4);
                return;
            }
        }

        b(FansBadgeContainer r1) {
            this.b = r1;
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
        protected com.yy.hiyo.channel.component.bottombar.fansbadge.b q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
            Intrinsics.checkNotNullParameter(r5, "inflater");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Context r7 = r6.getContext();
            Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
            LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
            y0 r8 = y0.c(r2, r6, false);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …inflate\n                )");
            return new com.yy.hiyo.channel.component.bottombar.fansbadge.b(r8, new a(this.b));
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r7, e);
            LayoutInflater r9 = LayoutInflater.from(r7);
            Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
            r8 = y0.c(r9, r6, false);
            goto L7
        }
    }

    public interface c {
        void a(@NotNull FansBadgeBean r1, boolean r2);
    }

    @JvmOverloads
    public FansBadgeContainer(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public FansBadgeContainer(@NotNull Context r6, @Nullable AttributeSet r7, int r8) {
        Intrinsics.checkNotNullParameter(r6, "context");
        super(r6, r7, r8);
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r10 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");     // Catch: Exception -> L5
        r3 r11 = r3.b(r10, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r11;
        LazyThreadSafetyMode r12 = LazyThreadSafetyMode.NONE;
        this.f = k.a(r12, FansBadgeContainer$offset15$2.INSTANCE);
        this.g = k.a(r12, FansBadgeContainer$offset75$2.INSTANCE);
        ArrayList r13 = new ArrayList();
        this.i = r13;
        f r0 = new f(r13);
        this.j = r0;
        setBackground(x0.e(R.color.white));
        r11.b.setLayoutManager(new GridLayoutManager(r6, 3, 1, false));
        r11.b.addItemDecoration(new a(this));
        r0.w(FansBadgeBean.class, new b(this));
        r11.b.setAdapter(r0);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r14 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r11 = r3.b(r14, this);
        goto L7
    }

    public /* synthetic */ FansBadgeContainer(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final int getOffset15() {
        return ((Number) this.f.getValue()).intValue();
    }

    private final int getOffset75() {
        return ((Number) this.g.getValue()).intValue();
    }

    public static final /* synthetic */ c r3(FansBadgeContainer r0) {
        return r0.h;
    }

    public static final /* synthetic */ int s3(FansBadgeContainer r0) {
        return r0.getOffset15();
    }

    public static final /* synthetic */ int t3(FansBadgeContainer r0) {
        return r0.getOffset75();
    }

    public static final /* synthetic */ void u3(FansBadgeContainer r0, FansBadgeBean r1, int r2) {
        r0.v3(r1, r2);
    }

    private final void v3(FansBadgeBean r8, int r9) {
        if (r8.e() == false) goto L5;
        r8.g(false);
        this.j.notifyItemChanged(r9);
        return;
    L5:
        Iterator<T> r10 = this.i.iterator();
    L7:
        if (r10.hasNext() == false) goto L15;
        FansBadgeBean r0 = (FansBadgeBean) r10.next();
        if (r0.a() == r8.a()) goto L11;
    L13:
        boolean r2 = false;
    L14:
        r0.g(r2);
        goto L7
    L11:
        if (r0.d() != r8.d()) goto L13;
        r2 = true;
        goto L14
    L15:
        this.j.notifyDataSetChanged();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setFansBadgeList(@NotNull List<FansBadgeBean> r2) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        this.i.clear();
        this.i.addAll(r2);
        this.j.notifyDataSetChanged();
    }

    public final void setItemListener(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.h = r2;
    }
}
