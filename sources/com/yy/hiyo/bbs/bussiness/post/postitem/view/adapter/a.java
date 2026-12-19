package com.yy.hiyo.bbs.bussiness.post.postitem.view.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.hiyo.hgimage.api.ImageData;
import com.hiyo.hgimage.f;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.o;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends RecyclerView.Adapter<b> {

    @NotNull
    public static final C1111a m = null;

    @NotNull
    private final Context i;

    @NotNull
    private final List<PostImage> j;

    @Nullable
    private c k;

    @Nullable
    private ArrayList<com.yy.weight.span.d> l;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.postitem.view.adapter.a$a, reason: collision with other inner class name */
    public static final class C1111a {
        private C1111a() {
        }

        public /* synthetic */ C1111a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public final class b extends RecyclerView.a0 {

        @NotNull
        private final RecycleImageView b;

        @NotNull
        private final RecycleImageView c;
        final /* synthetic */ a d;

        public b(@NotNull final a r3, View r4) {
            Intrinsics.checkNotNullParameter(r4, "itemView");
            this.d = r3;
            super(r4);
            View r0 = r4.findViewById(R.id.imageIv);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.imageIv)");
            this.b = (RecycleImageView) r0;
            View r1 = r4.findViewById(R.id.imageIvBackup);
            Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.imageIvBackup)");
            RecycleImageView r2 = (RecycleImageView) r1;
            this.c = r2;
            r4.setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.postitem.view.adapter.b(this, r3));
            r2.setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.postitem.view.adapter.c(r3));
        }

        public static /* synthetic */ void s(b r0, a r1, View r2) {
            u(r0, r1, r2);
        }

        public static /* synthetic */ void t(a r0, View r1) {
            v(r0, r1);
        }

        private static final void u(b r1, a r2, View r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "this$1");
            int r4 = r1.getAdapterPosition();
            if (a.s(r2).size() >= 6) goto L5;
        L7:
            c r5 = a.r(r2);
            if (r5 == null) goto L11;
            r5.a(r4, (PostImage) a.s(r2).get(r4));
            return;
        L11:
            return;
        L5:
            if (r4 <= 1) goto L7;
            r4 = r4 + 1;
            goto L7
        }

        private static final void v(a r1, View r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            c r3 = a.r(r1);
            if (r3 == null) goto L6;
            r3.a(2, (PostImage) a.s(r1).get(2));
            return;
        }

        @NotNull
        public final RecycleImageView w() {
            return this.b;
        }

        @NotNull
        public final RecycleImageView x() {
            return this.c;
        }
    }

    public interface c {
        void a(int r1, @NotNull PostImage r2);
    }

    public static final class d implements g.f {
        final /* synthetic */ int a;

        d(int r1) {
            this.a = r1;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            if (this.a != 0) goto L6;
            com.yy.hiyo.bbs.common.b.a.b();
            return;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    static {
        m = new C1111a(null);
    }

    public a(@NotNull Context r2, @NotNull List<PostImage> r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "mList");
        this.i = r2;
        this.j = r3;
    }

    public static final /* synthetic */ c r(a r0) {
        return r0.k;
    }

    public static final /* synthetic */ List s(a r0) {
        return r0.j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.j.size() < 6) goto L7;
        return 5;
    L7:
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        t((b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return u(r1, r2);
    }

    public void t(@NotNull b r12, int r13) {
        Intrinsics.checkNotNullParameter(r12, "holder");
        int r2 = 0;
        if (r13 < this.j.size()) goto L6;
        m.d("ImageAdapterV2", "mList IndexOutOfBoundsException", new Object[0]);
        return;
    L6:
        ArrayList<com.yy.weight.span.d> r0 = this.l;
        if (r0 == null) goto L12;
        Intrinsics.e(r0);
        if (r13 < r0.size()) goto L12;
        m.d("ImageAdapterV2", "imageSizeList IndexOutOfBoundsException", new Object[0]);
        return;
    L12:
        k.E(r12.x());
        String r5 = null;
        if (this.j.size() < 6) goto L55;
        if (r13 <= 1) goto L16;
        int r1 = r13 + 1;
    L17:
        if (r1 != 1) goto L54;
        int r7 = r1 + 1;
        PostImage r3 = this.j.get(r7);
        k.Y(r12.x());
        ViewGroup.LayoutParams r8 = r12.x().getLayoutParams();
        ArrayList<com.yy.weight.span.d> r9 = this.l;
        if (r9 == null) goto L23;
        com.yy.weight.span.d r10 = r9.get(r7);
        if (r10 == null) goto L23;
        int r11 = r10.a;
    L24:
        r8.width = r11;
        ArrayList<com.yy.weight.span.d> r14 = this.l;
        if (r14 == null) goto L29;
        com.yy.weight.span.d r15 = r14.get(r7);
        if (r15 == null) goto L29;
        int r16 = r15.b;
    L30:
        r8.height = r16;
        r12.x().setLayoutParams(r8);
        String r17 = r3.getMThumbnail();
        if (r17 == null) goto L45;
        ImageData.Builder<Drawable> r18 = g.s0(r12.x(), r17).p(R.drawable.bg_post_image_placeholder);
        ArrayList<com.yy.weight.span.d> r19 = this.l;
        if (r19 == null) goto L37;
        com.yy.weight.span.d r20 = r19.get(r7);
        if (r20 == null) goto L37;
        int r21 = r20.a;
    L38:
        int r22 = o.s(r21, true);
        ArrayList<com.yy.weight.span.d> r110 = this.l;
        if (r110 == null) goto L43;
        com.yy.weight.span.d r23 = r110.get(r7);
        if (r23 == null) goto L43;
        int r24 = r23.b;
    L44:
        r18.y(r22, o.s(r24, true)).m();
    L43:
        r24 = 0;
    L37:
        r21 = 0;
    L45:
        ImageData<?> r25 = f.a(r12.x());
        if (r25 == null) goto L48;
        Object r26 = r25.s();
    L50:
        if ((r26 instanceof String) == false) goto L52;
        String r27 = (String) r26;
    L53:
        r3.setMRealThumbnail(r27);
    L56:
        StringBuilder r4 = new StringBuilder();
        r4.append("position: ");
        r4.append(r1);
        r4.append(",  size: ");
        List<PostImage> r28 = this.j;
        if (r28 == null) goto L59;
        Integer r29 = Integer.valueOf(r28.size());
    L60:
        r4.append(r29);
        r4.append(",  imagSizeList: ");
        ArrayList<com.yy.weight.span.d> r30 = this.l;
        if (r30 == null) goto L63;
        Integer r31 = Integer.valueOf(r30.size());
    L64:
        r4.append(r31);
        m.b("ImageAdapterV2", r4.toString(), new Object[0]);
        PostImage r6 = this.j.get(r1);
        ViewGroup.LayoutParams r32 = r12.w().getLayoutParams();
        ArrayList<com.yy.weight.span.d> r33 = this.l;
        if (r33 == null) goto L69;
        com.yy.weight.span.d r34 = r33.get(r1);
        if (r34 == null) goto L69;
        int r35 = r34.a;
    L70:
        r32.width = r35;
        ArrayList<com.yy.weight.span.d> r36 = this.l;
        if (r36 == null) goto L75;
        com.yy.weight.span.d r37 = r36.get(r1);
        if (r37 == null) goto L75;
        int r38 = r37.b;
    L76:
        r32.height = r38;
        r12.w().setLayoutParams(r32);
        String r39 = r6.getMThumbnail();
        if (r39 == null) goto L90;
        ImageData.Builder<Drawable> r40 = g.s0(r12.w(), r39).p(R.drawable.bg_post_image_placeholder);
        ArrayList<com.yy.weight.span.d> r41 = this.l;
        if (r41 == null) goto L83;
        com.yy.weight.span.d r42 = r41.get(r1);
        if (r42 == null) goto L83;
        int r43 = r42.a;
    L84:
        int r44 = o.s(r43, true);
        ArrayList<com.yy.weight.span.d> r45 = this.l;
        if (r45 == null) goto L89;
        com.yy.weight.span.d r46 = r45.get(r1);
        if (r46 == null) goto L89;
        r2 = r46.b;
    L89:
        r40.y(r44, o.s(r2, true)).v(new d(r13)).m();
    L83:
        r43 = 0;
    L90:
        ImageData<?> r111 = f.a(r12.x());
        if (r111 == null) goto L93;
        Object r112 = r111.s();
    L95:
        if ((r112 instanceof String) == false) goto L97;
        r5 = (String) r112;
    L97:
        r6.setMRealThumbnail(r5);
        return;
    L93:
        r112 = null;
    L75:
        r38 = 0;
    L69:
        r35 = 0;
        goto L70
    L63:
        r31 = null;
        goto L64
    L59:
        r29 = null;
        goto L60
    L52:
        r27 = null;
        goto L53
    L48:
        r26 = null;
    L29:
        r16 = 0;
    L23:
        r11 = 0;
        goto L24
    L54:
        k.E(r12.x());
        r12.x().setImageResource(0);
        goto L56
    L16:
        r1 = r13;
        goto L17
    L55:
        r1 = r13;
        goto L56
    }

    @NotNull
    public b u(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        View r6 = LayoutInflater.from(this.i).inflate(R.layout.item_post_image_v2, r4, false);
        Intrinsics.checkNotNullExpressionValue(r6, "from(mContext).inflate(R…_image_v2, parent, false)");
        return new b(this, r6);
    }

    public final void v(@Nullable ArrayList<com.yy.weight.span.d> r1) {
        this.l = r1;
    }

    public final void w(@Nullable c r1) {
        this.k = r1;
    }
}
