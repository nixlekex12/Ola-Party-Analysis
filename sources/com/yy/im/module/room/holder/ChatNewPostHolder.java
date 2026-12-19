package com.yy.im.module.room.holder;

import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.span.ChainSpan;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ChatNewPostHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final com.yy.im.databinding.a0 binding;
    private boolean mHasShowTag;

    @Nullable
    private com.yy.im.model.a mMessageData;

    public static final class PairingTagViewHolder extends RecyclerView.a0 {

        @Nullable
        private final YYTextView b;

        public PairingTagViewHolder(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
            this.b = (YYTextView) r2.findViewById(R.id.pairingTagTv);
        }

        public final void s(@NotNull com.yy.hiyo.im.base.c.a r7) {
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
            ChainSpan.b.c(ChainSpan.h, null, 1, null).w(r7.d(), new Object[]{new ForegroundColorSpan(r7.c())}).w(r7.b(), new Object[]{new ForegroundColorSpan(r7.a())}).a(new ChatNewPostHolder$PairingTagViewHolder$bind$1(this)).build();
        }

        @Nullable
        public final YYTextView t() {
            return this.b;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatNewPostHolder$a$a, reason: collision with other inner class name */
        public static final class C2595a extends BaseItemBinder<com.yy.im.model.a, ChatNewPostHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2595a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChatNewPostHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.im.databinding.a0 r5 = com.yy.im.databinding.a0.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new ChatNewPostHolder(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final BaseItemBinder<com.yy.im.model.a, ChatNewPostHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2595a(r2);
        }
    }

    public static final class b extends RecyclerView.Adapter<PairingTagViewHolder> {
        final /* synthetic */ LayoutInflater i;
        final /* synthetic */ com.yy.hiyo.im.base.c j;

        b(LayoutInflater r1, com.yy.hiyo.im.base.c r2) {
            this.i = r1;
            this.j = r2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.j.c().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
            r((PairingTagViewHolder) r1, r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
            return s(r1, r2);
        }

        public void r(@NotNull PairingTagViewHolder r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            r2.s(this.j.c().get(r3));
        }

        @NotNull
        public PairingTagViewHolder s(@NotNull ViewGroup r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r6 = this.i.inflate(R.layout.layout_im_item_post_pairing_tag, r4, false);
            Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…                   false)");
            return new PairingTagViewHolder(r6);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatNewPostHolder(@NotNull com.yy.im.databinding.a0 r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "baseRecyclerAdapter");
        super(r2.b(), r3);
        this.binding = r2;
    }

    public static /* synthetic */ void s(com.yy.im.model.a r0, Ref$ObjectRef r1, ChatNewPostHolder r2, View r3) {
        setData$lambda$6$lambda$5$lambda$2$lambda$1(r0, r1, r2, r3);
    }

    private final void setData(View r5, com.yy.hiyo.im.h r6) {
        if (com.yy.appbase.util.u.j(this.itemView) == false) goto L6;
        return;
    L6:
        if (r6 != null) goto L8;
        YYConstraintLayout r7 = this.binding.g;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.postDynamicCl");
        com.yy.weight.extensions.k.E(r7);
        return;
    L8:
        YYConstraintLayout r0 = this.binding.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.postDynamicCl");
        com.yy.weight.extensions.k.Y(r0);
        com.yy.base.imageloader.g.R(this.binding.d.getCircleImageView(), r6.b() + com.yy.base.utils.x1.s(75), R.drawable.icon_avatar_default_female);
        int r8 = r6.g();
        if (r8 != 1) goto L11;
        this.binding.h.setVisibility(8);
        this.binding.i.setVisibility(8);
        this.binding.f.setText(r6.a());
        return;
    L11:
        if (r8 != 2) goto L13;
        this.binding.i.setVisibility(8);
        if (com.yy.base.utils.r.e(r6.a()) == false) goto L23;
        YYTextView r9 = this.binding.f;
        String r1 = com.yy.base.utils.x0.k(R.string.title_im_post_no_content_image);
    L24:
        r9.setText(r1);
        RoundImageView r10 = this.binding.h;
        StringBuilder r2 = new StringBuilder();
    L25:
        r2.append(r6.c());
        r2.append(com.yy.base.utils.x1.t(75, true));
        com.yy.base.imageloader.g.Q(r10, r2.toString());
        return;
    L23:
        r9 = this.binding.f;
        r1 = r6.a();
        goto L24
    L13:
        if (r8 != 3) goto L30;
        this.binding.i.setVisibility(0);
        if (com.yy.base.utils.r.e(r6.a()) == false) goto L18;
        YYTextView r11 = this.binding.f;
        String r3 = com.yy.base.utils.x0.k(R.string.title_im_post_no_content_video);
    L19:
        r11.setText(r3);
        r10 = this.binding.h;
        r2 = new StringBuilder();
        goto L25
    L18:
        r11 = this.binding.f;
        r3 = r6.a();
        goto L19
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.yy.hiyo.im.base.c] */
    private static final void setData$lambda$6$lambda$5$lambda$2(final Ref$ObjectRef r7, final com.yy.im.model.a r8, final ChatNewPostHolder r9, final View r10) {
        Intrinsics.checkNotNullParameter(r7, "$tagData");
        Intrinsics.checkNotNullParameter(r8, "$data");
        Intrinsics.checkNotNullParameter(r9, "this$0");
        Intrinsics.checkNotNullParameter(r10, "$this_with");
        String r2 = r8.a.getContent();
        Intrinsics.checkNotNullExpressionValue(r2, "data.message.content");
        r7.element = new com.yy.hiyo.im.base.c(r2, com.yy.appbase.account.b.n(), r8.a.getUid());
        com.yy.base.taskexecutor.u.W(new x0(r8, r7, r9, r10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void setData$lambda$6$lambda$5$lambda$2$lambda$1(com.yy.im.model.a r6, Ref$ObjectRef r7, ChatNewPostHolder r8, View r9) {
        Intrinsics.checkNotNullParameter(r6, "$data");
        Intrinsics.checkNotNullParameter(r7, "$tagData");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$this_with");
        r6.f(r7.element);
        com.yy.im.model.a r0 = r8.mMessageData;
        if (r6 == r0) goto L12;
        boolean r1 = false;
        if (r0 == null) goto L11;
        ImMessageDBBean r2 = r0.a;
        if (r2 == null) goto L11;
        if (r6.a.id != r2.id) goto L11;
        r1 = true;
    L11:
        if (r1 == true) goto L12;
        return;
    L12:
        com.yy.hiyo.im.base.c r10 = (com.yy.hiyo.im.base.c) r7.element;
        if (r10 != null) goto L15;
        return;
    L15:
        r8.setPairingTag(r9, r10);
    }

    private static final void setData$lambda$6$lambda$5$lambda$4(com.yy.hiyo.im.h r2, ChatNewPostHolder r3, com.yy.im.model.a r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$data");
        com.yy.hiyo.im.base.c r6 = null;
        if (r2 == null) goto L14;
        com.yy.im.module.room.refactor.a r7 = r3.getEventCallback();
        if (r7 == null) goto L11;
        ImMessageDBBean r0 = r4.a;
        if (r0 == null) goto L9;
        String r1 = r0.getPostId();
    L10:
        r7.i(r1);
        goto L11
    L9:
        r1 = null;
    L11:
        com.yy.im.module.room.refactor.a r8 = r3.getEventCallback();
        if (r8 == null) goto L19;
        r8.k();
    L19:
        Object r9 = r4.c();
        if ((r9 instanceof com.yy.hiyo.im.base.c) == false) goto L22;
        r6 = (com.yy.hiyo.im.base.c) r9;
    L22:
        if (r6 != null) goto L24;
        return;
    L24:
        if ((!r6.c().isEmpty()) == false) goto L28;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "match_tag_click").p("act_uid", String.valueOf(r6.a())).p("tag_content", r6.b()));
        return;
    L28:
        return;
    L14:
        ImMessageDBBean r10 = r4.a;
        if (r10 == null) goto L19;
        long r11 = r10.getToUserId();
        com.yy.im.module.room.refactor.a r12 = r3.getEventCallback();
        if (r12 == null) goto L19;
        r12.D(r11, 8);
        goto L19
    }

    private final void setPairingTag(View r3, com.yy.hiyo.im.base.c r4) {
        if (com.yy.appbase.util.u.j(this.itemView) == false) goto L6;
        return;
    L6:
        if (r4.c().isEmpty() == false) goto L8;
        YYRecyclerView r5 = this.binding.j;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.postPairingTagRv");
        com.yy.weight.extensions.k.E(r5);
        return;
    L8:
        YYRecyclerView r6 = this.binding.j;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.postPairingTagRv");
        com.yy.weight.extensions.k.Y(r6);
        LayoutInflater r7 = LayoutInflater.from(this.itemView.getContext());
        LinearLayoutManager r0 = new LinearLayoutManager(this.itemView.getContext());
        b r1 = new b(r7, r4);
        this.binding.j.setLayoutManager(r0);
        this.binding.j.setAdapter(r1);
        this.binding.j.setLayoutFrozen(true);
        if (this.mHasShowTag == true) goto L13;
        this.mHasShowTag = true;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "match_tag_show").p("act_uid", String.valueOf(r4.a())).p("tag_content", r4.b()));
        return;
    }

    public static /* synthetic */ void t(com.yy.hiyo.im.h r0, ChatNewPostHolder r1, com.yy.im.model.a r2, View r3) {
        setData$lambda$6$lambda$5$lambda$4(r0, r1, r2, r3);
    }

    public static /* synthetic */ void u(Ref$ObjectRef r0, com.yy.im.model.a r1, ChatNewPostHolder r2, View r3) {
        setData$lambda$6$lambda$5$lambda$2(r0, r1, r2, r3);
    }

    @NotNull
    public final com.yy.im.databinding.a0 getBinding() {
        return this.binding;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.yy.hiyo.im.base.c] */
    /* JADX WARN: Type inference failed for: r2v6 */
    public void setData(@NotNull final com.yy.im.model.a r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        this.mMessageData = r7;
        ImMessageDBBean r0 = r7.a;
        if (r0 == null) goto L24;
        final View r1 = this.itemView;
        String r2 = r0.getPostId();
        if (r2 != null) goto L7;
    L10:
        boolean r3 = true;
    L11:
        ?? r4 = 0;
        if (r3 == false) goto L14;
        final com.yy.hiyo.im.h r5 = null;
    L15:
        Intrinsics.checkNotNullExpressionValue(r1, "setData$lambda$6$lambda$5");
        setData(r1, r5);
        final Ref$ObjectRef r6 = new Ref$ObjectRef();
        Object r8 = r7.c();
        if ((r8 instanceof com.yy.hiyo.im.base.c) == false) goto L18;
        r4 = (com.yy.hiyo.im.base.c) r8;
    L18:
        r6.element = r4;
        if (r4 == 0) goto L21;
        setPairingTag(r1, r4);
    L22:
        r1.setOnClickListener(new z0(r5, this, r7));
        return;
    L21:
        com.yy.base.taskexecutor.u.q(new y0(r6, r7, this, r1));
        goto L22
    L14:
        r5 = new com.yy.hiyo.im.h();
        r5.n(r7.a.getPostId());
        r5.o(r7.a.getPostType());
        r5.p(Long.valueOf(r7.a.getPostTime()));
        r5.i(r7.a.getPostContent());
        r5.k(r7.a.getPostImage());
        r5.j(r7.a.getpostCreatorAvatar());
        goto L15
    L7:
        if (r2.length() == 0) goto L10;
        r3 = false;
        goto L11
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
