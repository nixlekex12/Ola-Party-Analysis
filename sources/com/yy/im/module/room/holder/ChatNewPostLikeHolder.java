package com.yy.im.module.room.holder;

import android.os.Bundle;
import android.os.Message;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ChatNewPostLikeHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final kotlin.j container$delegate;

    @NotNull
    private final kotlin.j contentView$delegate;

    @NotNull
    private final String logTag;

    @NotNull
    private String postId;
    private boolean postOwner;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatNewPostLikeHolder$a$a, reason: collision with other inner class name */
        public static final class C2596a extends BaseItemBinder<com.yy.im.model.a, ChatNewPostLikeHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2596a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChatNewPostLikeHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.layout_im_item_post_like, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…post_like, parent, false)");
                return new ChatNewPostLikeHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final BaseItemBinder<com.yy.im.model.a, ChatNewPostLikeHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "provider");
            return new C2596a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatNewPostLikeHolder(@NotNull final View r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "iMvpContext");
        super(r2, r3);
        this.logTag = "ChatNewPostLikeHolder";
        LazyThreadSafetyMode r4 = LazyThreadSafetyMode.NONE;
        this.container$delegate = kotlin.k.a(r4, new ChatNewPostLikeHolder$container$2(r2));
        this.contentView$delegate = kotlin.k.a(r4, new ChatNewPostLikeHolder$contentView$2(r2));
        this.postId = "";
        getContainer().setOnClickListener(new c1(this));
    }

    private static final void _init_$lambda$0(ChatNewPostLikeHolder r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.postOwner == false) goto L5;
        r1.gotoPostDetail(r1.postId);
        return;
    L5:
        com.yy.base.logger.m.l(r1.logTag, "you are the post owner,do not responsed.", new Object[0]);
    }

    private final View getContainer() {
        return (View) this.container$delegate.getValue();
    }

    private final YYTextView getContentView() {
        return (YYTextView) this.contentView$delegate.getValue();
    }

    private final void gotoPostDetail(String r4) {
        com.yy.base.logger.m.l(this.logTag, "posId: " + r4, new Object[0]);
        if (kotlin.text.h.C(r4) == false) goto L5;
        return;
    L5:
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.C0726a.a;
        Bundle r1 = new Bundle();
        r1.putString("bbs_post_detail_postid", r4);
        r1.putInt("bbs_post_detail_from", 15);
        r0.setData(r1);
        com.yy.framework.core.v.r().v(r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "liked_post_im_click"));
    }

    private final void renderUI(String r5, @StringRes int r6) {
        if (r5.length() <= 12) goto L5;
        String r0 = r5.substring(0, 12);
        Intrinsics.checkNotNullExpressionValue(r0, "this as java.lang.String…ing(startIndex, endIndex)");
    L6:
        CharSequence r7 = com.yy.base.utils.x0.l(r6, new Object[]{r0});
        Intrinsics.checkNotNullExpressionValue(r7, RemoteMessageConst.Notification.CONTENT);
        int r1 = kotlin.text.h.d0(r7, r5, 0, false);
        YYTextView r2 = getContentView();
        if (r1 == (-1)) goto L9;
        SpannableString r3 = new SpannableString(r7);
        r3.setSpan(new ForegroundColorSpan(com.yy.base.utils.x0.b(R.color.color_FFC102)), r1, r5.length() + r1, 17);
        r7 = r3;
    L9:
        r2.setText(r7);
        return;
    L5:
        r0 = r5;
        goto L6
    }

    public static /* synthetic */ void s(ChatNewPostLikeHolder r0, View r1) {
        _init_$lambda$0(r0, r1);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull com.yy.im.model.a r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        ImMessageDBBean r8 = r7.a;
        if (r8 != null) goto L5;
        return;
    L5:
        String r0 = r8.getPostId();
        String r1 = "";
        if (r0 != null) goto L8;
        r0 = "";
    L8:
        this.postId = r0;
        if (r8.getToUserId() != com.yy.appbase.account.b.n()) goto L11;
        boolean r2 = true;
    L12:
        this.postOwner = r2;
        String r3 = r8.getReserve1();
        if (r3 != null) goto L15;
        r3 = "";
    L15:
        String r9 = r8.getReserve2();
        if (r9 == null) goto L20;
        r1 = r9;
    L20:
        if (this.postOwner == false) goto L22;
        renderUI(r3, R.string.tips_im_post_liked_by_other);
    L23:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "liked_post_im_show"));
        return;
    L22:
        renderUI(r1, R.string.tips_im_like_other_post);
        goto L23
    L11:
        r2 = false;
        goto L12
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
