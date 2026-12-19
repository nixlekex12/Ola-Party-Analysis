package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.module.recommend.databinding.x1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.RoomTabItemExtra;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class l1 extends BaseVH<com.yy.appbase.recommend.bean.c> {

    @NotNull
    public static final a f = null;
    private static final int g = 0;
    private static final int h = 0;

    @NotNull
    private final x1 d;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final l1 a(@NotNull LayoutInflater r5, @NotNull ViewGroup r6, @Nullable com.yy.appbase.common.event.c r7) {
            Intrinsics.checkNotNullParameter(r5, "inflater");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Context r8 = r6.getContext();
            Intrinsics.checkNotNullExpressionValue(r8, "parent.context");
            LayoutInflater r2 = LayoutInflater.from(r8);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
            x1 r9 = x1.c(r2, r6, false);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(\n        …inflate\n                )");
            l1 r10 = new l1(r9);
            r10.v(r7);
            return r10;
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r8, e);
            LayoutInflater r11 = LayoutInflater.from(r8);
            Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
            r9 = x1.c(r11, r6, false);
            goto L7
        }
    }

    static {
        f = new a(null);
        g = com.yy.base.utils.i.e("#3da2ff");
        h = com.yy.base.utils.i.e("#ff7979");
    }

    public l1(@NotNull x1 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.itemView.setOnClickListener(new k1(this));
        YYView r1 = r4.h;
        if (r1 == null) goto L5;
        r1.setBackgroundResource(R.drawable.shape_cp_onlinedot);
    L5:
        YYTextView r5 = r4.f;
        if (r5 == null) goto L9;
        com.yy.weight.extensions.k.R(r5);
        return;
    }

    public static /* synthetic */ void w(l1 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(l1 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.c r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.m(r5), null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.appbase.recommend.bean.c) r1);
    }

    public void y(@NotNull com.yy.appbase.recommend.bean.c r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        StringBuilder r0 = new StringBuilder();
        boolean r2 = true;
        boolean r3 = false;
        if (r7.getAnchorAvatar().length() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        String r4 = r7.getOwnerAvatar();
    L9:
        r0.append(r4);
        r0.append(com.yy.base.utils.x1.s(75));
        String r5 = r0.toString();
        if (r5.length() == 0) goto L14;
        r2 = false;
    L14:
        if (r2 == false) goto L16;
        this.d.c.setImageResource(R.drawable.icon_default_photo);
    L17:
        this.d.g.setText(r7.getOwnerNick());
        YYTextView r6 = this.d.f;
        RoomTabItemExtra r8 = r7.getRoomTabItemExtra();
        if (r8 == null) goto L22;
        String r9 = r8.cp_declaration;
        if (r9 == null) goto L22;
    L23:
        r6.setText(r9);
        RoomTabItemExtra r10 = r7.getRoomTabItemExtra();
        if (r10 == null) goto L26;
        Boolean r11 = r10.channel_is_online;
    L27:
        if (r11 == null) goto L30;
        Intrinsics.checkNotNullExpressionValue(r11, "data.roomTabItemExtra?.channel_is_online ?: false");
        r3 = r11.booleanValue();
    L30:
        YYView r12 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.tvOnline");
        if (r3 == false) goto L33;
        com.yy.weight.extensions.k.Y(r12);
    L34:
        RecycleImageView r13 = this.d.d;
        if (r7.getOwnerGender() != 1) goto L37;
        int r14 = R.drawable.icon_male_cp;
    L38:
        r13.setImageResource(r14);
        if (r7.getOwnerGender() != 1) goto L41;
        this.d.c.setBorderColor(Color.parseColor("#8ebbfc"));
        YYView r15 = this.d.b;
        int r16 = R.drawable.shape_cp_gradient_bg_boy;
    L42:
        r15.setBackgroundResource(r16);
        return;
    L41:
        this.d.c.setBorderColor(Color.parseColor("#fa95bd"));
        r15 = this.d.b;
        r16 = R.drawable.shape_cp_gradient_bg_girl;
        goto L42
    L37:
        r14 = R.drawable.icon_female_cp;
        goto L38
    L33:
        com.yy.weight.extensions.k.J(r12);
        goto L34
    L26:
        r11 = null;
    L22:
        r9 = "";
        goto L23
    L16:
        com.yy.base.imageloader.g.K(this.d.c, r5, R.drawable.icon_default_photo);
        goto L17
    L8:
        r4 = r7.getAnchorAvatar();
        goto L9
    L5:
        r1 = false;
        goto L6
    }
}
