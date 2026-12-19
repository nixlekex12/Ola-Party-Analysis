package com.duowan.hiyo.dress.innner.business.face;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class ApparatusVH extends BaseItemBinder.ViewHolder<com.duowan.hiyo.dress.innner.business.face.bean.a> {

    @NotNull
    private final h b;

    @NotNull
    private final com.duowan.hiyo.dress.databinding.g c;

    public static final class a {

        @NotNull
        private final com.duowan.hiyo.dress.innner.business.face.bean.a a;

        @NotNull
        private final com.duowan.hiyo.dress.databinding.g b;

        public a(@NotNull com.duowan.hiyo.dress.innner.business.face.bean.a r2, @NotNull com.duowan.hiyo.dress.databinding.g r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "vb");
            this.a = r2;
            this.b = r3;
        }

        @NotNull
        public final com.duowan.hiyo.dress.innner.business.face.bean.a a() {
            return this.a;
        }

        @NotNull
        public final com.duowan.hiyo.dress.databinding.g b() {
            return this.b;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectedItem(data=" + this.a + ", vb=" + this.b + ')';
        }
    }

    public ApparatusVH(@NotNull ViewGroup r7, @NotNull h r8, @NotNull com.duowan.hiyo.dress.databinding.g r9) {
        Intrinsics.checkNotNullParameter(r7, "parent");
        Intrinsics.checkNotNullParameter(r8, "onOperateListener");
        Intrinsics.checkNotNullParameter(r9, "vb");
        super(r9.b());
        this.b = r8;
        this.c = r9;
        k.k(r9.b, 0, new AnonymousClass1(this), 1, null);
    }

    public /* synthetic */ ApparatusVH(ViewGroup r1, h r2, com.duowan.hiyo.dress.databinding.g r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = com.duowan.hiyo.dress.databinding.g.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(LayoutInflater.f….context), parent, false)");
    L5:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ void s(ApparatusVH r0) {
        r0.u();
    }

    private final void u() {
        a r0 = this.b.b();
        if (r0 == null) goto L5;
        YYImageView r2 = r0.b().b;
        Intrinsics.checkNotNullExpressionValue(r2, "it.vb.apparatusItemIv");
        String r1 = r0.a().a();
        float r3 = 24;
        HgImageLoader.t(r2).l(r1).y(w0.d(r3), w0.d(r3)).m();
    L5:
        h r4 = this.b;
        int r5 = getAdapterPosition();
        com.duowan.hiyo.dress.innner.business.face.bean.a r6 = getData();
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.DATA);
        r4.a(r5, new a(r6, this.c));
        YYImageView r7 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r7, "vb.apparatusItemIv");
        String r8 = getData().c();
        float r9 = 24;
        HgImageLoader.t(r7).l(r8).y(w0.d(r9), w0.d(r9)).m();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.duowan.hiyo.dress.innner.business.face.bean.a r1) {
        t(r1);
    }

    public void t(@NotNull com.duowan.hiyo.dress.innner.business.face.bean.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        if (this.b.b() == null) goto L5;
    L7:
        YYImageView r0 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.apparatusItemIv");
        String r5 = r4.a();
        float r1 = 24;
        HgImageLoader.t(r0).l(r5).y(w0.d(r1), w0.d(r1)).m();
        return;
    L5:
        if (getAdapterPosition() != 0) goto L7;
        u();
    }
}
