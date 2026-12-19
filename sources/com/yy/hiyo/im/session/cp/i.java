package com.yy.hiyo.im.session.cp;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.couples.CoupleInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public class i extends BaseItemBinder.ViewHolder<com.yy.hiyo.cp.base.bean.f> {

    @NotNull
    public static final a j = null;

    @Nullable
    private j b;
    private final CircleImageView c;
    private final TextView d;
    private final ImageView f;
    private final YYSvgaImageView g;
    private final RecycleImageView h;
    private final YYTextView i;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.cp.i$a$a, reason: collision with other inner class name */
        public static final class C1952a extends BaseItemBinder<com.yy.hiyo.cp.base.bean.f, i> {
            final /* synthetic */ j b;

            C1952a(j r1) {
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
                View r5 = r3.inflate(R.layout.cp_list_item, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                i r6 = new i(r5);
                r6.A(this.b);
                return r6;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.cp.base.bean.f, i> a(@NotNull j r2) {
            Intrinsics.checkNotNullParameter(r2, "statusClickListener");
            return new C1952a(r2);
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ i a;

        b(i r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            if (Intrinsics.c(i.y(this.a).getTag(R.id.yy_recycled), com.yy.appbase.c.i) == true) goto L5;
            return;
        L5:
            YYSvgaImageView r3 = i.y(this.a);
            Intrinsics.checkNotNullExpressionValue(r3, "inRoomSvga");
            k.Y(r3);
            i.y(this.a).A();
        }
    }

    static {
        j = new a(null);
    }

    public i(@NotNull View r6) {
        Intrinsics.checkNotNullParameter(r6, "itemView");
        super(r6);
        CircleImageView r0 = (CircleImageView) r6.findViewById(R.id.avatar);
        this.c = r0;
        TextView r1 = (TextView) r6.findViewById(R.id.nickName);
        this.d = r1;
        this.f = (ImageView) r6.findViewById(R.id.iv_online);
        this.g = (YYSvgaImageView) r6.findViewById(R.id.onlineSvga);
        RecycleImageView r2 = (RecycleImageView) r6.findViewById(R.id.bgImg);
        this.h = r2;
        YYTextView r3 = (YYTextView) r6.findViewById(R.id.cpLvTv);
        this.i = r3;
        r6.setOnClickListener(new f(this));
        r0.setOnClickListener(new g(this));
        r2.setOnClickListener(new h(this));
        Intrinsics.checkNotNullExpressionValue(r1, "nickName");
        k.D(r1, FontUtils.FontType.ROBOTO_BOLD);
        Intrinsics.checkNotNullExpressionValue(r3, "cpLvTv");
        k.D(r3, FontUtils.FontType.HagoNumber);
    }

    public static /* synthetic */ void s(i r0, View r1) {
        w(r0, r1);
    }

    public static /* synthetic */ void t(i r0, View r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void u(i r0, View r1) {
        x(r0, r1);
    }

    private static final void v(i r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.getData() == null) goto L8;
        j r3 = r1.b;
        if (r3 == null) goto L9;
        com.yy.hiyo.cp.base.bean.f r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.a(r4);
        return;
    L9:
        return;
    }

    private static final void w(i r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.getData() == null) goto L8;
        j r3 = r1.b;
        if (r3 == null) goto L9;
        com.yy.hiyo.cp.base.bean.f r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.a(r4);
        return;
    L9:
        return;
    }

    private static final void x(i r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        i0 r2 = (i0) ServiceManagerProxy.getService(i0.class);
        com.yy.hiyo.cp.base.bean.f r3 = r0.getData();
        if (r3 == null) goto L7;
        CoupleInfo r4 = r3.a();
        if (r4 == null) goto L7;
        String r5 = r4.cp_main_page;
    L8:
        if (r5 != null) goto L10;
        r5 = "";
    L10:
        r2.nO(r5);
        return;
    L7:
        r5 = null;
        goto L8
    }

    public static final /* synthetic */ YYSvgaImageView y(i r0) {
        return r0.g;
    }

    public final void A(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "statusClickListener");
        this.b = r2;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.cp.base.bean.f r1) {
        z(r1);
    }

    public void z(@NotNull com.yy.hiyo.cp.base.bean.f r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        UserInfo r0 = r5.a().cp_user;
        String r1 = r0.avatar + x1.s(75);
        int r2 = com.yy.appbase.ui.utils.b.a((int) r0.sex.longValue());
        com.yy.base.imageloader.g.S(this.c, r1, r2, r2);
        this.d.setText(r0.nick);
        if (TextUtils.isEmpty(r5.a().label_text) == false) goto L5;
        YYTextView r3 = this.i;
        Intrinsics.checkNotNullExpressionValue(r3, "cpLvTv");
        k.E(r3);
    L6:
        com.yy.base.imageloader.g.C(this.h, r5.a().nest_bg_url, a1.f().m(), w0.d(70));
        int r6 = r5.b();
        m.l("CpViewHolder", "observer" + r6, new Object[0]);
        if (r6 != 3) goto L9;
        this.f.setVisibility(4);
        YYSvgaImageView r7 = this.g;
        Intrinsics.checkNotNullExpressionValue(r7, "inRoomSvga");
        k.E(r7);
        return;
    L9:
        this.f.setVisibility(0);
        if (r6 != 1) goto L12;
        this.f.setImageResource(0);
        YYSvgaImageView r8 = this.g;
        Intrinsics.checkNotNullExpressionValue(r8, "inRoomSvga");
        k.Y(r8);
        YYSvgaImageView r9 = this.g;
        com.yy.hiyo.dyres.inner.d r4 = com.yy.appbase.c.i;
        r9.setTag(R.id.yy_recycled, r4);
        YYSvgaImageView r10 = this.g;
        Intrinsics.checkNotNullExpressionValue(r10, "inRoomSvga");
        k.E(r10);
        DyResLoader r11 = DyResLoader.a;
        YYSvgaImageView r12 = this.g;
        Intrinsics.checkNotNullExpressionValue(r4, "svga_common_in_room");
        r11.k(r12, r4, new b(this));
        return;
    L12:
        this.f.setImageResource(R.drawable.shape_contact_user_status_online_small);
        return;
    L5:
        this.i.setText(r5.a().label_text);
        goto L6
    }
}
