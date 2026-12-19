package com.yy.hiyo.component.publicscreen.reply.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.o;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends BaseVH<ImageMsg> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final RoundImageView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.component.publicscreen.reply.vh.b$a$a, reason: collision with other inner class name */
        public static final class C1795a extends BaseItemBinder<ImageMsg, b> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1795a(com.yy.appbase.common.event.c r1) {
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
            protected b q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_reply_detail_root_image_vh, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                b r6 = new b(r5);
                r6.v(this.b);
                return r6;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<ImageMsg, b> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1795a(r2);
        }
    }

    static {
        h = new a(null);
    }

    public b(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        View r0 = r3.findViewById(R.id.iv_img);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.iv_img)");
        this.d = (RoundImageView) r0;
        View r1 = r3.findViewById(R.id.tv_text);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_text)");
        this.f = (YYTextView) r1;
        View r4 = r3.findViewById(R.id.tv_time);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tv_time)");
        this.g = (YYTextView) r4;
    }

    private final String w() {
        if (p1.G(getData().getNanoUrl()) == false) goto L5;
        String r0 = getData().getNanoUrl();
    L7:
        if (p1.G(r0) == true) goto L9;
        return r0;
    L9:
        if (o.l(r0) == false) goto L11;
        return r0;
    L11:
        return r0 + x1.s(75);
    L5:
        r0 = getData().getImageUrl();
        goto L7
    }

    private final void y(ImageMsg r9) {
        ViewGroup.LayoutParams r0 = this.d.getLayoutParams();
        if (r0 == null) goto L24;
        float r1 = r9.getWidth();
        float r2 = r9.getHigh();
        float r3 = r1 / r2;
        if (r3 < 1.77f) goto L8;
        int r10 = ChannelDefine.c;
        int r4 = (int) (r2 * (r10 / r1));
    L22:
        r0.width = r10;
        r0.height = r4;
        return;
    L8:
        if (r3 > 0.56f) goto L12;
        int r11 = ChannelDefine.c;
        int r5 = (int) (r1 * (r11 / r2));
    L10:
        int r7 = r5;
        r4 = r11;
        r10 = r7;
        goto L22
    L12:
        if (r3 > 1.33f) goto L17;
        if (r3 < 0.75f) goto L17;
    L21:
        r10 = ChannelDefine.b;
        r4 = r10;
    L17:
        if (r3 <= 0.56f) goto L21;
        if (r3 >= 1.77f) goto L21;
        r5 = (int) (w0.d(r1) * r9.getScale());
        r11 = (int) (w0.d(r2) * r9.getScale());
        goto L10
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        x((ImageMsg) r1);
    }

    public void x(@NotNull ImageMsg r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        if (r5.isRevokeMsg() == false) goto L5;
        this.f.setText(x0.k(R.string.tip_reply_detail_msg_deleted));
        k.Y(this.f);
        k.E(this.d);
    L6:
        this.g.setText(com.yy.hiyo.bbs.base.f.a.b(Long.valueOf(r5.getTs())));
        return;
    L5:
        y(r5);
        g.R(this.d, w(), R.drawable.icon_img1_default);
        k.E(this.f);
        k.Y(this.d);
        goto L6
    }
}
