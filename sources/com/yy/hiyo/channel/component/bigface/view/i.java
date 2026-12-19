package com.yy.hiyo.channel.component.bigface.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends BaseItemBinder.ViewHolder<FaceDbBean> {

    @NotNull
    public static final a i = null;

    @Nullable
    private final com.yy.hiyo.channel.component.bigface.b b;

    @NotNull
    private final RecycleImageView c;

    @NotNull
    private final RecycleImageView d;

    @NotNull
    private final View f;

    @NotNull
    private final YYTextView g;

    @Nullable
    private com.yy.appbase.widget.d h;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bigface.view.i$a$a, reason: collision with other inner class name */
        public static final class C1257a extends BaseItemBinder<FaceDbBean, i> {
            final /* synthetic */ com.yy.hiyo.channel.component.bigface.b b;

            C1257a(com.yy.hiyo.channel.component.bigface.b r1) {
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
            protected i q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_face_channel, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new i(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<FaceDbBean, i> a(@Nullable com.yy.hiyo.channel.component.bigface.b r2) {
            return new C1257a(r2);
        }
    }

    public static final class b implements com.yy.appbase.widget.d.b {
        final /* synthetic */ i a;

        b(i r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.widget.d.b
        public void a() {
            i.v(this.a).setAlpha(0.3f);
            i.w(this.a).setVisibility(8);
        }

        @Override // com.yy.appbase.widget.d.b
        public void b(int r5) {
            i.u(this.a).setText(com.yy.hiyo.channel.component.bigface.a.a.b(r5));
        }
    }

    static {
        i = new a(null);
    }

    public i(@NotNull View r2, @Nullable com.yy.hiyo.channel.component.bigface.b r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = r3;
        View r4 = r2.findViewById(R.id.iv_face_view);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.iv_face_view)");
        this.c = (RecycleImageView) r4;
        View r5 = r2.findViewById(R.id.iv_privilege_flag);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.iv_privilege_flag)");
        this.d = (RecycleImageView) r5;
        View r6 = r2.findViewById(R.id.ll_down_time);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.ll_down_time)");
        this.f = r6;
        View r7 = r2.findViewById(R.id.down_time_tv);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.down_time_tv)");
        YYTextView r8 = (YYTextView) r7;
        this.g = r8;
        FontUtils.d(r8, FontUtils.b(FontUtils.FontType.HagoNumber));
    }

    private final void A(FaceDbBean r9) {
        com.yy.appbase.widget.d r0 = this.h;
        if (r0 == null) goto L6;
        r0.a();
    L6:
        if (r9.isAvailable() == true) goto L9;
        this.f.setVisibility(8);
        return;
    L9:
        com.yy.hiyo.channel.component.bigface.b r1 = this.b;
        if (r1 == null) goto L12;
        long r4 = r1.getServiceTime();
    L14:
        if (r9.getEndTime() > 0) goto L16;
    L24:
        this.f.setVisibility(8);
        return;
    L16:
        if (r4 <= 0) goto L24;
        if (r9.getEndTime() <= r4) goto L24;
        int r10 = (int) Math.abs(r9.getEndTime() - r4);
        if (r10 >= 43200) goto L24;
        this.f.setVisibility(0);
        com.yy.appbase.widget.d r2 = new com.yy.appbase.widget.d(r10);
        this.h = r2;
        r2.d(new b(this));
        com.yy.appbase.widget.d r11 = this.h;
        if (r11 == null) goto L26;
        r11.e();
        return;
    L26:
        return;
    L12:
        r4 = 0;
        goto L14
    }

    public static /* synthetic */ void s(i r0, FaceDbBean r1, boolean r2, View r3) {
        y(r0, r1, r2, r3);
    }

    public static /* synthetic */ boolean t(i r0, FaceDbBean r1, View r2) {
        return z(r0, r1, r2);
    }

    public static final /* synthetic */ YYTextView u(i r0) {
        return r0.g;
    }

    public static final /* synthetic */ RecycleImageView v(i r0) {
        return r0.c;
    }

    public static final /* synthetic */ View w(i r0) {
        return r0.f;
    }

    private static final void y(i r0, FaceDbBean r1, boolean r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$bean");
        com.yy.hiyo.channel.component.bigface.b r4 = r0.b;
        if (r4 == null) goto L6;
        r4.t4(r1, r2);
        return;
    }

    private static final boolean z(i r1, FaceDbBean r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$bean");
        com.yy.hiyo.channel.component.bigface.b r4 = r1.b;
        if (r4 == null) goto L7;
        r4.x4(r3, r2);
        return true;
    L7:
        return true;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewHide() {
        super.onViewHide();
        com.yy.appbase.widget.d r0 = this.h;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        FaceDbBean r0 = getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        A(r0);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(FaceDbBean r1) {
        x(r1);
    }

    public void x(@NotNull final FaceDbBean r11) {
        Intrinsics.checkNotNullParameter(r11, "bean");
        super.setData(r11);
        String r0 = r11.getThumbnail();
        Intrinsics.checkNotNullExpressionValue(r0, "bean.thumbnail");
        long r1 = r11.getEndTime();
        com.yy.hiyo.channel.component.bigface.b r3 = this.b;
        if (r3 == null) goto L5;
        long r6 = r3.getServiceTime();
    L6:
        long r2 = r1 - r6;
        final boolean r4 = true;
        if (r11.getEndTime() > 0) goto L9;
    L10:
        com.yy.hiyo.channel.component.bigface.b r5 = this.b;
        if (r5 != null) goto L13;
    L15:
        boolean r7 = false;
    L16:
        if (r7 == true) goto L19;
        r4 = false;
    L19:
        com.yy.hiyo.channel.component.bigface.b r8 = this.b;
        if (r8 == null) goto L22;
        long r9 = r8.w9(r11.getBanned());
    L24:
        if (r11.isAvailable() == false) goto L30;
        if (r4 == true) goto L30;
        if (r9 > 0) goto L30;
        RecycleImageView r10 = this.c;
        float r12 = 1.0f;
    L31:
        r10.setAlpha(r12);
        A(r11);
        com.yy.base.imageloader.g.R(this.c, r0, R.drawable.icon_default_big_face);
        this.c.setOnClickListener(new g(this, r11, r4));
        this.c.setOnLongClickListener(new h(this, r11));
        return;
    L30:
        r10 = this.c;
        r12 = 0.3f;
        goto L31
    L22:
        r9 = 0;
        goto L24
    L13:
        if (r5.m6() != true) goto L15;
        r7 = true;
        goto L16
    L9:
        if (r2 <= 0) goto L19;
    L5:
        r6 = 0;
        goto L6
    }
}
