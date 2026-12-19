package com.yy.hiyo.wallet.prop.common.pannel.ui.holder;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class e extends BaseItemBinder.ViewHolder<com.yy.hiyo.wallet.prop.common.pannel.bean.b> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final RecycleImageView b;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.common.pannel.ui.holder.e$a$a, reason: collision with other inner class name */
        public static final class C2513a extends BaseItemBinder<com.yy.hiyo.wallet.prop.common.pannel.bean.b, e> {
            final /* synthetic */ Context b;

            C2513a(Context r1) {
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
            protected e q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                return new e(new RecycleImageView(this.b));
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.wallet.prop.common.pannel.bean.b, e> a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2513a(r2);
        }
    }

    static {
        c = new a(null);
    }

    public e(@NotNull RecycleImageView r4) {
        Intrinsics.checkNotNullParameter(r4, "rootView");
        super(r4);
        this.b = r4;
        r4.setLayoutParams(new ViewGroup.LayoutParams(w0.d(30), -1));
    }

    private final void t(boolean r2) {
        ColorMatrix r0 = new ColorMatrix();
        if (r2 == false) goto L5;
        float r3 = 1.0f;
    L6:
        r0.setSaturation(r3);
        ColorMatrixColorFilter r4 = new ColorMatrixColorFilter(r0);
        this.b.setColorFilter(r4);
        return;
    L5:
        r3 = 0.0f;
        goto L6
    }

    public void s(@NotNull com.yy.hiyo.wallet.prop.common.pannel.bean.b r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        t(r4.b());
        RecycleImageView r0 = this.b;
        GiftItemInfo r5 = r4.a();
        if (r5 == null) goto L5;
        String r6 = r5.getStaticIcon();
    L6:
        float r1 = 50;
        com.yy.base.imageloader.g.C(r0, r6, w0.d(r1), w0.d(r1));
        return;
    L5:
        r6 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.wallet.prop.common.pannel.bean.b r1) {
        s(r1);
    }
}
