package com.yy.hiyo.login.changebind;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.data.ViewDimension;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.login.bean.BindStatus;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b extends BaseVH<com.yy.hiyo.login.bean.b> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.login.databinding.b d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.login.changebind.b$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C2033a extends BaseItemBinder<com.yy.hiyo.login.bean.b, b> {
            C2033a() {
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
            protected b q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.login.databinding.b r8 = com.yy.hiyo.login.databinding.b.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…ndStatusBinding::inflate)");
                return new b(r8);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = com.yy.hiyo.login.databinding.b.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.login.bean.b, b> a() {
            return new C2033a();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.login.changebind.b$b, reason: collision with other inner class name */
    public /* synthetic */ class C2034b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[BindStatus.values().length];
            r0[BindStatus.SUCCESS.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[BindStatus.PROCESSING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[BindStatus.REJECTED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    static {
        f = new a(null);
    }

    public b(@NotNull com.yy.hiyo.login.databinding.b r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYLinearLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
    }

    public static /* synthetic */ void w(b r0, com.yy.hiyo.login.bean.b r1, View r2) {
        z(r0, r1, r2);
    }

    private final void x(View r6, List<String> r7) {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putLong("uid", 0);
        r1.putInt("index", 0);
        r1.putStringArrayList("photo_list", new ArrayList(r7));
        com.yy.hiyo.camera.base.b.a.e(r6);
        r1.putParcelable("view_dimension", new ViewDimension(r6));
        r1.putBoolean("add_water_mark", true);
        r1.putInt("from_entrance", 8);
        r1.putString("watermark_nick", "olaparty");
        r0.what = com.yy.framework.core.d.OPEN_WINDOW_PHOTO;
        r0.setData(r1);
        com.yy.framework.core.v.r().v(r0);
    }

    private static final void z(b r1, com.yy.hiyo.login.bean.b r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$data");
        RoundImageView r4 = r1.d.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.rejectImg");
        r1.x(r4, r2.a());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.login.bean.b) r1);
    }

    public void y(@NotNull final com.yy.hiyo.login.bean.b r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        this.d.i.setText(r5.e());
        this.d.h.setText(r5.d());
        this.d.b.setText(r5.b());
        int r0 = C2034b.a[r5.c().ordinal()];
        if (r0 != 1) goto L5;
        YYImageView r1 = this.d.c;
        int r2 = R.drawable.login_change_bind_step_success;
    L12:
        r1.setImageResource(r2);
    L14:
        if (r5.c() == BindStatus.REJECTED) goto L16;
    L18:
        FrameLayout r6 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.rejectLayout");
        com.yy.weight.extensions.k.E(r6);
        return;
    L16:
        if ((!r5.a().isEmpty()) == false) goto L18;
        FrameLayout r3 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.rejectLayout");
        com.yy.weight.extensions.k.Y(r3);
        RoundImageView r4 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.rejectImg");
        String r7 = r5.a().get(0);
        float r8 = 90;
        HgImageLoader.t(r4).l(r7).y(com.yy.base.utils.w0.d(r8), com.yy.base.utils.w0.d(r8)).m();
        this.d.f.setOnClickListener(new com.yy.hiyo.login.changebind.a(this, r5));
        return;
    L5:
        if (r0 != 2) goto L7;
        r1 = this.d.c;
        r2 = R.drawable.login_change_bind_step_doing;
        goto L12
    L7:
        if (r0 != 3) goto L14;
        r1 = this.d.c;
        r2 = R.drawable.login_change_bind_step_reject;
        goto L12
    }
}
