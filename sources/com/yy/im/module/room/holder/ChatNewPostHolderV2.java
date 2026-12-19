package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.RoundImageView;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ChatNewPostHolderV2 extends ChatBaseHolder {

    @NotNull
    public static final b Companion = null;

    @NotNull
    private final kotlin.j container$delegate;

    @NotNull
    private final kotlin.j contentView$delegate;

    @NotNull
    private final kotlin.j coverImageView$delegate;
    private boolean destroyed;

    @NotNull
    private final kotlin.j imgCountView$delegate;

    @NotNull
    private final kotlin.j likeSvgaView$delegate;

    @NotNull
    private final kotlin.j likeView$delegate;

    @Nullable
    private ImMessageDBBean messageDBBean;

    @NotNull
    private final kotlin.j multiImgContainer$delegate;

    @NotNull
    private String postId;

    @NotNull
    private final kotlin.j publishTimeView$delegate;

    @NotNull
    private final kotlin.j videoPlayIconView$delegate;

    public static final class a extends com.yy.appbase.callback.g {
        final /* synthetic */ ChatNewPostHolderV2 a;

        a(ChatNewPostHolderV2 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            if (ChatNewPostHolderV2.access$getDestroyed$p(this.a) == false) goto L5;
            return;
        L5:
            SVGAImageView r0 = ChatNewPostHolderV2.access$getLikeSvgaView(this.a);
            Intrinsics.checkNotNullExpressionValue(r0, "likeSvgaView");
            com.yy.weight.extensions.k.E(r0);
        }
    }

    public static final class b {

        public static final class a extends BaseItemBinder<com.yy.im.model.a, ChatNewPostHolderV2> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChatNewPostHolderV2 q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.layout_im_item_post_news_v2, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…t_news_v2, parent, false)");
                return new ChatNewPostHolderV2(r6, this.b);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final BaseItemBinder<com.yy.im.model.a, ChatNewPostHolderV2> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "provider");
            return new a(r2);
        }
    }

    static {
        Companion = new b(null);
    }

    public ChatNewPostHolderV2(@NotNull final View r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "iMvpContext");
        super(r2, r3);
        LazyThreadSafetyMode r4 = LazyThreadSafetyMode.NONE;
        this.container$delegate = kotlin.k.a(r4, new ChatNewPostHolderV2$container$2(r2));
        this.coverImageView$delegate = kotlin.k.a(r4, new ChatNewPostHolderV2$coverImageView$2(r2));
        this.videoPlayIconView$delegate = kotlin.k.a(r4, new ChatNewPostHolderV2$videoPlayIconView$2(r2));
        this.multiImgContainer$delegate = kotlin.k.a(r4, new ChatNewPostHolderV2$multiImgContainer$2(r2));
        this.imgCountView$delegate = kotlin.k.a(r4, new ChatNewPostHolderV2$imgCountView$2(r2));
        this.contentView$delegate = kotlin.k.a(r4, new ChatNewPostHolderV2$contentView$2(r2));
        this.publishTimeView$delegate = kotlin.k.a(r4, new ChatNewPostHolderV2$publishTimeView$2(r2));
        this.likeView$delegate = kotlin.k.a(r4, new ChatNewPostHolderV2$likeView$2(r2));
        this.likeSvgaView$delegate = kotlin.k.a(r4, new ChatNewPostHolderV2$likeSvgaView$2(r2));
        this.postId = "";
        getContainer().setOnClickListener(new a1(this));
        getLikeView().setOnClickListener(new b1(this));
        getLikeSvgaView().setCallback(new a(this));
    }

    private static final void _init_$lambda$0(ChatNewPostHolderV2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (kotlin.text.h.C(r0.postId) == false) goto L5;
        return;
    L5:
        com.yy.im.module.room.refactor.a r2 = r0.getEventCallback();
        if (r2 == null) goto L9;
        r2.i(r0.postId);
        return;
    }

    private static final void _init_$lambda$2(ChatNewPostHolderV2 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (kotlin.text.h.C(r1.postId) == false) goto L5;
        return;
    L5:
        ImMessageDBBean r3 = r1.messageDBBean;
        if (r3 == null) goto L12;
        com.yy.im.module.room.refactor.a r0 = r1.getEventCallback();
        if (r0 == null) goto L10;
        r0.v(r3);
    L10:
        r1.playLikeAnim();
        return;
    }

    public static final /* synthetic */ boolean access$getDestroyed$p(ChatNewPostHolderV2 r0) {
        return r0.destroyed;
    }

    public static final /* synthetic */ SVGAImageView access$getLikeSvgaView(ChatNewPostHolderV2 r0) {
        return r0.getLikeSvgaView();
    }

    private final View getContainer() {
        return (View) this.container$delegate.getValue();
    }

    private final YYTextView getContentView() {
        return (YYTextView) this.contentView$delegate.getValue();
    }

    private final RoundImageView getCoverImageView() {
        return (RoundImageView) this.coverImageView$delegate.getValue();
    }

    private final YYTextView getImgCountView() {
        return (YYTextView) this.imgCountView$delegate.getValue();
    }

    private final SVGAImageView getLikeSvgaView() {
        return (SVGAImageView) this.likeSvgaView$delegate.getValue();
    }

    private final RecycleImageView getLikeView() {
        return (RecycleImageView) this.likeView$delegate.getValue();
    }

    private final YYLinearLayout getMultiImgContainer() {
        return (YYLinearLayout) this.multiImgContainer$delegate.getValue();
    }

    private final YYTextView getPublishTimeView() {
        return (YYTextView) this.publishTimeView$delegate.getValue();
    }

    private final RecycleImageView getVideoPlayIconView() {
        return (RecycleImageView) this.videoPlayIconView$delegate.getValue();
    }

    private final void playLikeAnim() {
        SVGAImageView r0 = getLikeSvgaView();
        Intrinsics.checkNotNullExpressionValue(r0, "likeSvgaView");
        com.yy.weight.extensions.k.Y(r0);
        DyResLoader r1 = DyResLoader.a;
        SVGAImageView r2 = getLikeSvgaView();
        com.yy.hiyo.dyres.inner.d r3 = com.yy.im.b.j;
        Intrinsics.checkNotNullExpressionValue(r3, "im_post_like");
        r1.m(r2, r3, true);
        RecycleImageView r4 = getLikeView();
        Intrinsics.checkNotNullExpressionValue(r4, "likeView");
        com.yy.weight.extensions.k.E(r4);
    }

    public static /* synthetic */ void s(ChatNewPostHolderV2 r0, View r1) {
        _init_$lambda$2(r0, r1);
    }

    private final void stopLikeAnim() {
        getLikeSvgaView().J(true);
    }

    public static /* synthetic */ void t(ChatNewPostHolderV2 r0, View r1) {
        _init_$lambda$0(r0, r1);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.destroyed = true;
        stopLikeAnim();
    }

    public void setData(@NotNull com.yy.im.model.a r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        boolean r0 = false;
        this.destroyed = false;
        ImMessageDBBean r7 = r6.a;
        if (r7 != null) goto L5;
        return;
    L5:
        this.messageDBBean = r7;
        String r1 = r7.getPostId();
        Intrinsics.checkNotNullExpressionValue(r1, "message.postId");
        this.postId = r1;
        com.yy.base.imageloader.g.Q(getCoverImageView(), r7.getPostImage() + com.yy.base.utils.x1.t(75, true));
        YYTextView r2 = getContentView();
        String r3 = r7.getPostContent();
        if (r3 != null) goto L8;
    L9:
        r0 = true;
    L10:
        if (r0 == false) goto L12;
        String r4 = com.yy.base.utils.x0.k(R.string.tips_im_post_content);
    L13:
        r2.setText(r4);
        if (r7.isPostLiked() == false) goto L16;
        RecycleImageView r5 = getLikeView();
        Intrinsics.checkNotNullExpressionValue(r5, "likeView");
        com.yy.weight.extensions.k.E(r5);
    L17:
        int r8 = r7.getPostType();
        if (r8 != 2) goto L20;
        int r9 = r7.getPostImgCount();
        if (r9 <= 1) goto L26;
        YYLinearLayout r10 = getMultiImgContainer();
        Intrinsics.checkNotNullExpressionValue(r10, "multiImgContainer");
        com.yy.weight.extensions.k.Y(r10);
        getImgCountView().setText(String.valueOf(r9));
    L27:
        getPublishTimeView().setText(com.yy.hiyo.bbs.base.f.a.b(Long.valueOf(r7.getPostTime())));
        return;
    L26:
        YYLinearLayout r11 = getMultiImgContainer();
        Intrinsics.checkNotNullExpressionValue(r11, "multiImgContainer");
        com.yy.weight.extensions.k.E(r11);
        goto L27
    L20:
        if (r8 != 3) goto L27;
        RecycleImageView r12 = getVideoPlayIconView();
        Intrinsics.checkNotNullExpressionValue(r12, "videoPlayIconView");
        com.yy.weight.extensions.k.Y(r12);
        goto L27
    L16:
        RecycleImageView r13 = getLikeView();
        Intrinsics.checkNotNullExpressionValue(r13, "likeView");
        com.yy.weight.extensions.k.Y(r13);
        goto L17
    L12:
        r4 = r7.getPostContent();
        goto L13
    L8:
        if (kotlin.text.h.C(r3) == false) goto L10;
        goto L9
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
