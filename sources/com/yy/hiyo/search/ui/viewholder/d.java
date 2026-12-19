package com.yy.hiyo.search.ui.viewholder;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends BaseVH<com.yy.hiyo.search.base.data.bean.b> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.search.databinding.f d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.search.ui.viewholder.d$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C2311a extends BaseItemBinder<com.yy.hiyo.search.base.data.bean.b, d> {
            C2311a() {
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
            protected d q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.search.databinding.f r8 = com.yy.hiyo.search.databinding.f.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…RoomItemBinding::inflate)");
                return new d(r8);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = com.yy.hiyo.search.databinding.f.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.search.base.data.bean.b, d> a() {
            return new C2311a();
        }
    }

    static {
        f = new a(null);
    }

    public d(@NotNull com.yy.hiyo.search.databinding.f r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new c(this));
        FontUtils.d(r4.d, FontUtils.b(FontUtils.FontType.HagoNumber));
        com.yy.weight.press.d.d(this.itemView, true);
    }

    private final GradientDrawable B(int r3) {
        GradientDrawable r0 = new GradientDrawable();
        r0.setCornerRadius(w0.d(15.0f));
        r0.setColor(r3);
        return r0;
    }

    public static /* synthetic */ void w(d r0, View r1) {
        x(r0, r1);
    }

    private static final void x(d r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.getData() == null) goto L6;
        com.yy.hiyo.search.base.data.bean.b r3 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.DATA);
        r1.z(r3);
        return;
    }

    private final GradientDrawable y(int r3) {
        GradientDrawable r0 = new GradientDrawable();
        r0.setCornerRadius(w0.d(10.0f));
        r0.setColor(i.a(r3, 10));
        return r0;
    }

    private final void z(com.yy.hiyo.search.base.data.bean.b r8) {
        EnterParam r9 = EnterParam.of(r8.c()).Z(43).a0(new EntryInfo(FirstEntType.SEARCH, "3", null, 4, null)).V();
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r9;
        v.r().v(r0);
    }

    public void A(@NotNull com.yy.hiyo.search.base.data.bean.b r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        g.S(this.d.c, r5.a() + x1.s(75), R.drawable.icon_avatar_default_female, com.yy.appbase.ui.utils.b.a(r5.d()));
        this.d.f.setText(r5.b());
        int r0 = i.e(r5.f());
        YYTextView r1 = this.d.d;
        r1.setText(r5.e());
        r1.setBackground(B(r0));
        this.itemView.setBackground(y(r0));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        A((com.yy.hiyo.search.base.data.bean.b) r1);
    }
}
