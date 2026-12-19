package com.yy.hiyo.channel.base.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.TagBean;
import java.util.HashMap;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.ELabel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class NewChannelItemVH extends BaseVH<com.yy.appbase.recommend.bean.d> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.channel.base.databinding.k d;

    @NotNull
    private final kotlin.j f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.base.viewholder.NewChannelItemVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1223a extends BaseItemBinder<com.yy.appbase.recommend.bean.d, NewChannelItemVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1223a(com.yy.appbase.common.event.c r1) {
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
            protected NewChannelItemVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.base.databinding.k r8 = com.yy.hiyo.channel.base.databinding.k.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                NewChannelItemVH r9 = new NewChannelItemVH(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.base.databinding.k.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.d, NewChannelItemVH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1223a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public NewChannelItemVH(@NotNull com.yy.hiyo.channel.base.databinding.k r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = kotlin.k.a(LazyThreadSafetyMode.NONE, NewChannelItemVH$tagInfoService$2.INSTANCE);
        this.itemView.setOnClickListener(new l(this));
        r4.h.setOnClickListener(new m(this));
        com.yy.weight.press.d.d(this.itemView, true);
        YYTextView r5 = r4.g;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.hotActiveTv");
        com.yy.weight.extensions.k.D(r5, FontUtils.FontType.HagoNumber);
    }

    private final com.yy.hiyo.bbs.base.service.j A() {
        return (com.yy.hiyo.bbs.base.service.j) this.f.getValue();
    }

    public static /* synthetic */ void w(NewChannelItemVH r0, View r1) {
        y(r0, r1);
    }

    public static /* synthetic */ void x(NewChannelItemVH r0, View r1) {
        z(r0, r1);
    }

    private static final void y(NewChannelItemVH r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.d r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    private static final void z(NewChannelItemVH r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.getData().isJoined() == false) goto L5;
        HashMap r6 = new HashMap();
    L6:
        com.yy.appbase.common.event.b r0 = r4.t();
        if (r0 == null) goto L10;
        com.yy.appbase.recommend.bean.d r7 = r4.getData();
        Intrinsics.checkNotNullExpressionValue(r7, RemoteMessageConst.DATA);
        r0.ne(new com.yy.appbase.recommend.common.c(r7), r6);
        return;
    L10:
        return;
    L5:
        r6 = j0.j(new Pair[]{new Pair("enter_channel_and_join", Boolean.TRUE)});
        goto L6
    }

    public void B(@Nullable com.yy.appbase.recommend.bean.d r5, @Nullable List<Object> r6) {
        super.onPartialUpdate(r5, r6);
        if (r6 != null) goto L5;
        return;
    L5:
        if (Intrinsics.c(r6.get(0), "updateTagInfo") == false) goto L32;
        String r7 = null;
        if (r5 == null) goto L9;
        String r1 = r5.getTagId();
    L11:
        if (CommonExtensionsKt.k(r1) == false) goto L29;
        com.yy.hiyo.bbs.base.service.j r2 = A();
        if (r2 == null) goto L19;
        if (r5 == null) goto L17;
        String r8 = r5.getTagId();
        if (r8 == null) goto L17;
    L18:
        TagBean r9 = r2.oN(r8);
    L20:
        if (r9 == null) goto L22;
        String r3 = r9.getMText();
    L24:
        if (CommonExtensionsKt.k(r3) == false) goto L29;
        this.d.j.setVisibility(0);
        YYTextView r4 = this.d.j;
        Object[] r10 = new Object[1];
        if (r9 == null) goto L28;
        r7 = r9.getMText();
    L28:
        r10[0] = r7;
        r4.setText(x0.l(R.string.title_tag_flag_new, r10));
        return;
    L22:
        r3 = null;
    L17:
        r8 = "";
        goto L18
    L19:
        r9 = null;
    L29:
        this.d.j.setVisibility(8);
        return;
    L9:
        r1 = null;
        goto L11
    }

    public void C(@NotNull com.yy.appbase.recommend.bean.d r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        com.yy.hiyo.channel.base.utils.a.a.c(r9.getChannelVersion(), r9.getChannelAvatar(), r9.getOwnerAvatar(), this.d.b);
        this.d.c.setText(r9.getName());
        long r0 = r9.getDistance();
        YYTextView r1 = this.d.d;
        if (r0 <= 0) goto L5;
        r1.setVisibility(0);
        this.d.d.setText(com.yy.appbase.util.e.a(r9.getDistance()));
    L6:
        int r2 = r9.getTextLabel();
        if (r2 != ELabel.ETextLabel_Active.getValue()) goto L12;
        this.d.g.setVisibility(0);
    L9:
        YYTextView r3 = this.d.i;
    L10:
        r3.setVisibility(8);
        long r4 = r9.getCmemberJoined();
        YYTextView r5 = this.d.k;
        if (r4 <= 0) goto L18;
        r5.setText(String.valueOf(r9.getCmemberJoined()));
        YYTextView r6 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.totalPeopleTv");
        com.yy.weight.extensions.k.Y(r6);
    L19:
        YYTextView r7 = this.d.h;
        if (r9.isJoined() == false) goto L22;
        int r8 = R.string.channel_more_list_page_joined;
    L23:
        r7.setText(r8);
        this.d.h.setEnabled(!r9.isJoined());
        if (r9.getTagId().length() <= 0) goto L26;
        boolean r10 = true;
    L27:
        if (r10 == false) goto L45;
        com.yy.hiyo.bbs.base.service.j r11 = A();
        if (r11 == null) goto L33;
        TagBean r12 = r11.oN(r9.getTagId());
        if (r12 == null) goto L33;
        String r13 = r12.getMText();
    L34:
        YYTextView r14 = this.d.j;
        if (r13 != null) goto L37;
    L40:
        boolean r15 = true;
    L41:
        if (r15 == false) goto L43;
        int r16 = 4;
    L44:
        r14.setVisibility(r16);
        this.d.j.setText(x0.l(R.string.title_tag_flag_new, new Object[]{r13}));
        return;
    L43:
        r16 = 0;
        goto L44
    L37:
        if (r13.length() == 0) goto L40;
        r15 = false;
    L33:
        r13 = null;
        goto L34
    L45:
        this.d.j.setVisibility(8);
        return;
    L26:
        r10 = false;
        goto L27
    L22:
        r8 = R.string.channel_more_list_page_join;
        goto L23
    L18:
        Intrinsics.checkNotNullExpressionValue(r5, "binding.totalPeopleTv");
        com.yy.weight.extensions.k.E(r5);
        goto L19
    L12:
        if (r2 != ELabel.ETextLabel_New.getValue()) goto L14;
        this.d.i.setVisibility(0);
        r3 = this.d.g;
        goto L10
    L14:
        this.d.g.setVisibility(8);
        goto L9
    L5:
        r1.setVisibility(8);
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(Object r1, List r2) {
        B((com.yy.appbase.recommend.bean.d) r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        C((com.yy.appbase.recommend.bean.d) r1);
    }
}
