package com.yy.appbase.ui.widget.imagelistview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ImageListView extends YYRecyclerView {

    @NotNull
    public static final a n = null;

    @NotNull
    private static RecyclerView.r o;

    @NotNull
    private final f f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private boolean l;
    private boolean m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a() {
            b().b();
            c(new RecyclerView.r());
        }

        @NotNull
        public final RecyclerView.r b() {
            return ImageListView.c();
        }

        public final void c(@NotNull RecyclerView.r r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            ImageListView.d(r2);
        }
    }

    public static final class b {
        private final int a;

        @Nullable
        private final String b;

        public b(int r1, @Nullable String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Nullable
        public final String a() {
            return this.b;
        }

        public final int b() {
            return this.a;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            int r0 = this.a * 31;
            String r1 = this.b;
            if (r1 != null) goto L5;
            int r2 = 0;
        L7:
            return r0 + r2;
        L5:
            r2 = r1.hashCode();
            goto L7
        }

        @NotNull
        public String toString() {
            return "ImageListDataBean(type=" + this.a + ", content=" + this.b + ')';
        }
    }

    public final class c extends RecyclerView.l {
        final /* synthetic */ ImageListView a;

        public c(ImageListView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            int r6 = r4.getChildAdapterPosition(r3);
            if (e0.f() == false) goto L8;
            if (r6 != 0) goto L6;
            return;
        L6:
            if (this.a.g() == false) goto L12;
        L13:
            r2.right = this.a.getItemMargin();
            return;
        L12:
            r2.left = this.a.getItemMargin();
            return;
        L8:
            RecyclerView.Adapter r7 = r4.getAdapter();
            Intrinsics.e(r7);
            if (r6 != (r7.getItemCount() - 1)) goto L11;
            return;
        L11:
            if (this.a.g() == true) goto L13;
            goto L12
        }
    }

    public static final class d extends BaseItemBinder<b, com.yy.appbase.ui.widget.imagelistview.a> {
        final /* synthetic */ ImageListView b;

        d(ImageListView r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((com.yy.appbase.ui.widget.imagelistview.a) r1, (b) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, b r2) {
            q((com.yy.appbase.ui.widget.imagelistview.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull com.yy.appbase.ui.widget.imagelistview.a r2, @NotNull b r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            View r4 = r2.itemView;
            if ((r4 instanceof CircleImageView) == false) goto L5;
            CircleImageView r5 = (CircleImageView) r4;
        L6:
            g.s0(r5, r3.a()).q(new ColorDrawable(this.b.getBgColor())).y(this.b.getItemWidth(), this.b.getItemWidth()).m();
            return;
        L5:
            r5 = null;
            goto L6
        }

        @NotNull
        protected com.yy.appbase.ui.widget.imagelistview.a r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = r3.inflate(R.layout.item_image_list_view_image, r4, false);
            ViewGroup.LayoutParams r6 = r5.getLayoutParams();
            r6.width = this.b.getItemWidth();
            ViewGroup.LayoutParams r7 = r5.getLayoutParams();
            r7.height = this.b.getItemWidth();
            Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.weight.image.CircleImageView");
            ((CircleImageView) r5).setBorderWidth(this.b.getBorderWidth());
            return new com.yy.appbase.ui.widget.imagelistview.a(r5);
        }
    }

    public static final class e extends BaseItemBinder<b, com.yy.appbase.ui.widget.imagelistview.b> {
        final /* synthetic */ ImageListView b;

        e(ImageListView r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((com.yy.appbase.ui.widget.imagelistview.b) r1, (b) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, b r2) {
            q((com.yy.appbase.ui.widget.imagelistview.b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull com.yy.appbase.ui.widget.imagelistview.b r4, @NotNull b r5) {
            Intrinsics.checkNotNullParameter(r4, "holder");
            Intrinsics.checkNotNullParameter(r5, "item");
            super.l(r4, r5);
            r4.s().setImageDrawable(new ColorDrawable(this.b.getBgColor()));
            if (r5.b() != 2) goto L7;
            k.E(r4.u());
            if (r4.t() == null) goto L9;
            k.Y(r4.t());
            g.s0(r4.t(), r5.a()).y(this.b.getItemWidth(), this.b.getItemWidth()).m();
            return;
        L9:
            return;
        L7:
            k.Y(r4.u());
            k.E(r4.t());
            r4.u().setText(r5.a());
            r4.u().setTextColor(this.b.getTextColor());
        }

        @NotNull
        protected com.yy.appbase.ui.widget.imagelistview.b r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = r3.inflate(R.layout.item_image_list_view_text, r4, false);
            ViewGroup.LayoutParams r6 = r5.getLayoutParams();
            r6.width = this.b.getItemWidth();
            Intrinsics.checkNotNullExpressionValue(r5, "view");
            com.yy.appbase.ui.widget.imagelistview.b r7 = new com.yy.appbase.ui.widget.imagelistview.b(r5);
            r7.s().setBorderWidth(this.b.getBorderWidth());
            return r7;
        }
    }

    static {
        n = new a(null);
        o = new RecyclerView.r();
    }

    public ImageListView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public ImageListView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.f = new f();
        this.g = -1;
        this.h = -1;
        this.i = w0.d(2.0f);
        this.j = w0.d(36.0f);
        this.k = -w0.d(6.0f);
        this.m = true;
        TypedArray r5 = r2.obtainStyledAttributes(r3, new int[]{R.attr.border_width, R.attr.isStackFromEnd, R.attr.item_margin, R.attr.item_recycle, R.attr.item_width});
        Intrinsics.checkNotNullExpressionValue(r5, "context.obtainStyledAttr….styleable.ImageListView)");
        this.i = r5.getDimensionPixelSize(0, this.i);
        this.j = r5.getDimensionPixelSize(4, this.j);
        this.k = r5.getDimensionPixelSize(2, this.k);
        this.m = r5.getBoolean(3, this.m);
        this.l = r5.getBoolean(1, this.l);
        r5.recycle();
        e();
        if (this.m == false) goto L6;
        setRecycledViewPool(o);
        return;
    }

    public static /* synthetic */ int b(int r0, b r1) {
        return f(r0, r1);
    }

    public static final /* synthetic */ RecyclerView.r c() {
        return o;
    }

    public static final /* synthetic */ void d(RecyclerView.r r0) {
        o = r0;
    }

    private final void e() {
        this.f.v(b.class).c(new me.drakeet.multitype.d[]{new d(this), new e(this)}).a(new com.yy.appbase.ui.widget.imagelistview.c());
        addItemDecoration(new c(this));
        LinearLayoutManager r0 = new LinearLayoutManager(getContext(), 0, this.l);
        r0.setStackFromEnd(this.l);
        setLayoutManager(r0);
    }

    private static final int f(int r0, b r1) {
        Intrinsics.checkNotNullParameter(r1, "t");
        if (r1.b() != 1) goto L6;
        return 0;
    L6:
        return 1;
    }

    public static /* synthetic */ void i(ImageListView r0, List r1, String r2, int r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = "";
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        r0.h(r1, r2, r3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent r1) {
        return false;
    }

    public final boolean g() {
        return this.l;
    }

    public final int getBgColor() {
        return this.g;
    }

    public final int getBorderWidth() {
        return this.i;
    }

    public final int getItemMargin() {
        return this.k;
    }

    public final boolean getItemRecycle() {
        return this.m;
    }

    public final int getItemWidth() {
        return this.j;
    }

    public final int getTextColor() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void h(@Nullable List<String> r5, @Nullable String r6, int r7) {
        if (getAdapter() != null) goto L5;
        setAdapter(this.f);
    L5:
        ArrayList r0 = new ArrayList();
        if (r5 == null) goto L12;
        Iterator<T> r8 = r5.iterator();
    L9:
        if (r8.hasNext() == false) goto L12;
        r0.add(new b(1, (String) r8.next()));
    L12:
        if (TextUtils.isEmpty(r6) == true) goto L14;
        r0.add(new b(r7, r6));
    L14:
        this.f.y(r0);
        this.f.notifyDataSetChanged();
    }

    public final void j(boolean r1, float r2) {
        if (r1 == false) goto L4;
        int r3 = -w0.d(r2);
    L5:
        this.k = r3;
        return;
    L4:
        r3 = w0.d(r2);
        goto L5
    }

    public final void setBgColor(int r1) {
        this.g = r1;
    }

    public final void setBorderWidth(int r1) {
        this.i = r1;
    }

    public final void setData(@NotNull List<b> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        if (getAdapter() != null) goto L5;
        setAdapter(this.f);
    L5:
        this.f.y(r2);
        this.f.notifyDataSetChanged();
    }

    public final void setItemMargin(int r1) {
        this.k = r1;
    }

    public final void setItemRecycle(boolean r1) {
        this.m = r1;
    }

    public final void setItemWidth(int r1) {
        this.j = r1;
    }

    public final void setStackFromEnd(boolean r1) {
        this.l = r1;
    }

    public final void setTextColor(int r1) {
        this.h = r1;
    }
}
