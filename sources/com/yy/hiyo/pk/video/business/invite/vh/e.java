package com.yy.hiyo.pk.video.business.invite.vh;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.pksys.Explain;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class e extends BaseItemBinder.ViewHolder<Explain> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.pk.databinding.g b;
    private final int c;
    private final int d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.pk.video.business.invite.vh.e$a$a, reason: collision with other inner class name */
        public static final class C2219a extends BaseItemBinder<Explain, e> {
            C2219a() {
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
            protected e q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.hiyo.pk.databinding.g r5 = com.yy.hiyo.pk.databinding.g.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new e(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<Explain, e> a() {
            return new C2219a();
        }
    }

    static {
        f = new a(null);
    }

    public e(@NotNull com.yy.hiyo.pk.databinding.g r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
        int r3 = a1.f().m() - w0.d(30);
        this.c = r3;
        this.d = (r3 * 9) / 16;
    }

    @SuppressLint({"SetTextI18n"})
    public void s(@NotNull Explain r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        this.b.d.setText(String.valueOf(getPosition() + 1));
        this.b.f.setText(r6.title);
        this.b.c.setText(r6.text);
        List<String> r0 = r6.url;
        Intrinsics.checkNotNullExpressionValue(r0, "data.url");
        if ((!r0.isEmpty()) == false) goto L8;
        YYLinearLayout r1 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.pkExplainContentImgLy");
        com.yy.weight.extensions.k.Y(r1);
        this.b.b.removeAllViews();
        List<String> r7 = r6.url;
        Intrinsics.checkNotNullExpressionValue(r7, "data.url");
        Iterator<T> r8 = r7.iterator();
    L6:
        if (r8.hasNext() == false) goto L11;
        String r2 = (String) r8.next();
        RecycleImageView r3 = new RecycleImageView(this.b.b().getContext());
        r3.setLayoutParams(new LinearLayout.LayoutParams(this.c, this.d));
        r3.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.b.b.addView(r3);
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        HgImageLoader.t(r3).l(r2).m();
        goto L6
    L11:
        return;
    L8:
        YYLinearLayout r9 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.pkExplainContentImgLy");
        com.yy.weight.extensions.k.E(r9);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Explain r1) {
        s(r1);
    }
}
