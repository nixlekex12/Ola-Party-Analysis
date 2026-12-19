package com.yy.hiyo.channel.plugins.party3d.ktv.rank;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.e0;
import com.yy.base.utils.i;
import com.yy.hiyo.channel.plugins.party3d.databinding.h;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class KTVRoomRankView extends YYFrameLayout {

    @NotNull
    private final h a;

    @NotNull
    private final f b;

    public static final class a extends BaseItemBinder<b, c> {
        final /* synthetic */ KTVRoomRankView b;

        a(KTVRoomRankView r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((c) r1, (b) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, b r2) {
            q((c) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull c r4, @NotNull b r5) {
            Intrinsics.checkNotNullParameter(r4, "holder");
            Intrinsics.checkNotNullParameter(r5, "item");
            super.l(r4, r5);
            g.s0(r4.s(), r5.a()).q(new ColorDrawable(-1)).y(CommonExtensionsKt.d(15).intValue(), CommonExtensionsKt.d(15).intValue()).m();
            if (r4.getAdapterPosition() != (KTVRoomRankView.gc(this.b).s().size() - 1)) goto L5;
            r4.s().setBorderColor(i.e("#FFE12D"));
            k.Y(r4.t());
            return;
        L5:
            r4.s().setBorderColor(-1);
            k.J(r4.t());
        }

        @NotNull
        protected c r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = r3.inflate(R.layout.layout_ktv3d_room_rank_item_view, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "view");
            return new c(r5);
        }
    }

    public static final class b {

        @Nullable
        private final String a;

        /* JADX WARN: Multi-variable type inference failed */
        public b() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public b(@Nullable String r1) {
            this.a = r1;
        }

        public /* synthetic */ b(String r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = "";
        L5:
            this(r1);
        }

        @Nullable
        public final String a() {
            return this.a;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof b) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.a, ((b) r4).a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            String r0 = this.a;
            if (r0 != null) goto L6;
            return 0;
        L6:
            return r0.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImageListDataBean(url=" + this.a + ')';
        }
    }

    public static final class c extends BaseItemBinder.ViewHolder<b> {

        @NotNull
        private final CircleImageView b;

        @NotNull
        private final YYImageView c;

        public c(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            super(r3);
            View r0 = r3.findViewById(R.id.circleImg);
            Intrinsics.checkNotNullExpressionValue(r0, "view.findViewById(R.id.circleImg)");
            this.b = (CircleImageView) r0;
            View r4 = r3.findViewById(R.id.crownImg);
            Intrinsics.checkNotNullExpressionValue(r4, "view.findViewById(R.id.crownImg)");
            this.c = (YYImageView) r4;
        }

        @NotNull
        public final CircleImageView s() {
            return this.b;
        }

        @NotNull
        public final YYImageView t() {
            return this.c;
        }
    }

    public final class d extends RecyclerView.l {
        private final int a;
        final /* synthetic */ KTVRoomRankView b;

        public d(KTVRoomRankView r1) {
            this.b = r1;
            this.a = -CommonExtensionsKt.d(6).intValue();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            int r6 = r4.getChildAdapterPosition(r3);
            if (e0.f() == false) goto L6;
            if (r6 == 0) goto L10;
        L8:
            r2.right = this.a;
            return;
        L10:
            return;
        L6:
            RecyclerView.Adapter r7 = r4.getAdapter();
            Intrinsics.e(r7);
            if (r6 != (r7.getItemCount() - 1)) goto L8;
        }
    }

    @JvmOverloads
    public KTVRoomRankView(@NotNull Context r6, @Nullable AttributeSet r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        super(r6, r7);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r2 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        h r9 = h.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…RankViewBinding::inflate)");
        this.a = r9;
        f r0 = new f();
        this.b = r0;
        r0.w(b.class, new a(this));
        r9.b.addItemDecoration(new d(this));
        YYRecyclerView r3 = r9.b;
        LinearLayoutManager r4 = new LinearLayoutManager(r6, 0, true);
        r4.setStackFromEnd(true);
        r3.setLayoutManager(r4);
        r9.b.setAdapter(r0);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r10 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = h.c(r10, this, true);
        goto L7
    }

    public /* synthetic */ KTVRoomRankView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ f gc(KTVRoomRankView r0) {
        return r0.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@NotNull List<String> r5) {
        Intrinsics.checkNotNullParameter(r5, "list");
        ArrayList r0 = new ArrayList();
        int r1 = r5.size();
    L3:
        r1 = r1 - 1;
        if ((-1) >= r1) goto L6;
        r0.add(new b(r5.get(r1)));
        goto L3
    L6:
        this.b.y(r0);
        this.b.notifyDataSetChanged();
    }
}
