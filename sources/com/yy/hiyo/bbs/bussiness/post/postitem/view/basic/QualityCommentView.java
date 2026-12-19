package com.yy.hiyo.bbs.bussiness.post.postitem.view.basic;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.Layout;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.fw.FWEventActionKey;
import com.yy.base.event.fw.FWEventAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.m0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.TextSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class QualityCommentView extends BaseBasicView {

    @NotNull
    private final String b;

    @NotNull
    private final RecycleImageView c;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final YYTextView f;

    @Nullable
    private BasePostInfo g;

    @Nullable
    private BasePostInfo h;

    @NotNull
    private String i;

    public static final class a implements com.yy.hiyo.bbs.base.callback.l {
        final /* synthetic */ QualityCommentView a;
        final /* synthetic */ boolean b;

        a(QualityCommentView r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void a(@NotNull String r3, @Nullable String r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "pid");
            com.yy.base.logger.m.l(QualityCommentView.z(this.a), "like comment failed pid: " + r3 + " , code: " + r5, new Object[0]);
            if (r5 != ECode.E_CODE_POST_NOT_EXIST.getValue()) goto L5;
            Context r6 = this.a.getContext();
            int r7 = R.string.tips_post_deleted;
        L6:
            ToastUtils.l(r6, r7);
            return;
        L5:
            r6 = this.a.getContext();
            r7 = R.string.tips_like_failt;
            goto L6
        }

        @Override // com.yy.hiyo.bbs.base.callback.l
        public void c(@NotNull String r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "pid");
            QualityCommentView.C(this.a, !this.b, Long.valueOf(r3));
        }
    }

    public QualityCommentView(@NotNull Context r14, @NotNull AttributeSet r15) {
        Intrinsics.checkNotNullParameter(r14, "context");
        Intrinsics.checkNotNullParameter(r15, "attrs");
        super(r14, r15);
        this.b = "QualityCommentView";
        this.i = "";
        View.inflate(getContext(), R.layout.view_quality_comment, this);
        View r16 = findViewById(R.id.reply_like_iv);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById(R.id.reply_like_iv)");
        RecycleImageView r0 = (RecycleImageView) r16;
        this.c = r0;
        View r17 = findViewById(R.id.reply_like_tv);
        Intrinsics.checkNotNullExpressionValue(r17, "findViewById(R.id.reply_like_tv)");
        YYTextView r18 = (YYTextView) r17;
        this.d = r18;
        View r19 = findViewById(R.id.comment_content_tv);
        Intrinsics.checkNotNullExpressionValue(r19, "findViewById(R.id.comment_content_tv)");
        this.f = (YYTextView) r19;
        com.yy.weight.extensions.k.k(r0, 0, new AnonymousClass1(this), 1, null);
        com.yy.weight.extensions.k.k(r18, 0, new AnonymousClass2(this), 1, null);
        com.yy.weight.extensions.k.k(this, 0, new AnonymousClass3(this), 1, null);
    }

    public QualityCommentView(@NotNull Context r15, @NotNull AttributeSet r16, int r17) {
        Intrinsics.checkNotNullParameter(r15, "context");
        Intrinsics.checkNotNullParameter(r16, "attrs");
        super(r15, r16, r17);
        this.b = "QualityCommentView";
        this.i = "";
        View.inflate(getContext(), R.layout.view_quality_comment, this);
        View r0 = findViewById(R.id.reply_like_iv);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.reply_like_iv)");
        RecycleImageView r7 = (RecycleImageView) r0;
        this.c = r7;
        View r1 = findViewById(R.id.reply_like_tv);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.reply_like_tv)");
        YYTextView r2 = (YYTextView) r1;
        this.d = r2;
        View r3 = findViewById(R.id.comment_content_tv);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.comment_content_tv)");
        this.f = (YYTextView) r3;
        com.yy.weight.extensions.k.k(r7, 0, new AnonymousClass1(this), 1, null);
        com.yy.weight.extensions.k.k(r2, 0, new AnonymousClass2(this), 1, null);
        com.yy.weight.extensions.k.k(this, 0, new AnonymousClass3(this), 1, null);
    }

    public static final /* synthetic */ void A(QualityCommentView r0) {
        r0.E();
    }

    public static final /* synthetic */ void B(QualityCommentView r0) {
        r0.F();
    }

    public static final /* synthetic */ void C(QualityCommentView r0, boolean r1, Long r2) {
        r0.K(r1, r2);
    }

    private final boolean D() {
        if (com.yy.base.utils.network.g.N(getContext()) == false) goto L5;
        return false;
    L5:
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        return true;
    }

    private final void E() {
        if (D() == false) goto L5;
        return;
    L5:
        BasePostInfo r0 = this.h;
        String r1 = "";
        if (r0 == null) goto L9;
        String r2 = r0.getPostId();
        if (r2 == null) goto L9;
    L10:
        BasePostInfo r3 = this.h;
        if (r3 == null) goto L13;
        boolean r4 = r3.getLiked();
    L14:
        m0 r5 = new m0();
        BasePostInfo r6 = this.h;
        if (r6 == null) goto L20;
        String r7 = r6.getToken();
        if (r7 == null) goto L20;
        r1 = r7;
    L20:
        r5.j(r1);
        r5.f(2);
        if ((!kotlin.text.h.C(r2)) == false) goto L30;
        ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class)).pe(r2, !r4, r5, new a(this, r4));
        BasePostInfo r8 = this.h;
        if (r8 == null) goto L31;
        b1 r9 = b1.a;
        String r10 = this.i;
        int r11 = getAttachPage();
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r12 = getMViewEventListener();
        if (r12 == null) goto L27;
        int r13 = r12.getPostDetailFrom();
    L28:
        r9.J(r4, r8, r10, r11, r13);
        return;
    L27:
        r13 = -1;
        goto L28
    L31:
        return;
    L30:
        return;
    L13:
        r4 = false;
    L9:
        r2 = "";
        goto L10
    }

    private final void F() {
        BasePostInfo r0 = this.g;
        VideoSectionInfo r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getPostId();
    L6:
        int r3 = 1;
        if (r2 != null) goto L9;
    L12:
        boolean r4 = true;
    L13:
        if (r4 == false) goto L15;
        return;
    L15:
        Message r5 = Message.obtain();
        r5.what = com.yy.appbase.a.C0726a.a;
        BasePostInfo r6 = this.g;
        if (r6 == null) goto L18;
        r1 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r6);
    L18:
        if (r1 == null) goto L20;
        r3 = 2;
    L20:
        Bundle r7 = new Bundle();
        r7.putString("bbs_post_detail_postid", r2);
        r7.putInt("pg_source", getAttachPage());
        r7.putInt("bbs_post_detail_do_action", r3);
        r5.setData(r7);
        com.yy.framework.core.v.r().v(r5);
        BasePostInfo r8 = this.h;
        if (r8 == null) goto L28;
        b1 r9 = b1.a;
        String r10 = this.i;
        int r11 = getAttachPage();
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r12 = getMViewEventListener();
        if (r12 == null) goto L25;
        int r13 = r12.getPostDetailFrom();
    L26:
        r9.I(r8, r10, r11, r13);
        return;
    L25:
        r13 = -1;
        goto L26
    L28:
        return;
    L9:
        if (kotlin.text.h.C(r2) == true) goto L12;
        r4 = false;
        goto L13
    L5:
        r2 = null;
        goto L6
    }

    private final void H(String r3) {
        final SpannableString r4 = EmojiManager.INSTANCE.getExpressionString(r3);
        this.f.setText(r4);
        this.f.post(new n(this, r4));
    }

    private static final void J(final QualityCommentView r7, SpannableString r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Layout r0 = r7.f.getLayout();
        if (r0 == null) goto L5;
        int r1 = r0.getEllipsisCount(r7.f.getLineCount() - 1);
    L6:
        if (r1 <= 0) goto L9;
        String r3 = x0.k(R.string.text_show_more);
        CharSequence r9 = r8.subSequence(0, (r8.length() - r1) - ("..." + r3).length());
        Intrinsics.checkNotNullExpressionValue(r9, "fullSpannableContent.sub…isCount - showMoreLength)");
        IChainSpan r10 = ChainSpan.b.c(ChainSpan.h, null, 1, null).append(r9).append("...");
        com.yy.weight.span.f r2 = com.yy.weight.span.f.d().e(13).c(com.yy.base.utils.i.e("#3F3F3F"));
        Intrinsics.checkNotNullExpressionValue(r2, "of().size(13).color(Colo…ls.parseColor(\"#3F3F3F\"))");
        r10.w(r3, new Object[]{r2}).a(new QualityCommentView$updateCommentContent$1$1(r7)).build();
        return;
    L9:
        return;
    L5:
        r1 = 0;
        goto L6
    }

    private final void K(boolean r6, Long r7) {
        this.c.setSelected(r6);
        this.d.setSelected(r6);
        boolean r8 = true;
        if (r7 != null) goto L6;
    L9:
        if (r8 == false) goto L11;
        String r9 = "";
    L12:
        this.d.setText(r9);
        return;
    L11:
        r9 = com.yy.hiyo.bbs.base.f.a.a(r7);
        goto L12
    L6:
        if (r7.longValue() == 0) goto L9;
        r8 = false;
        goto L9
    }

    public static /* synthetic */ void s(QualityCommentView r0, SpannableString r1) {
        J(r0, r1);
    }

    public static final /* synthetic */ YYTextView u(QualityCommentView r0) {
        return r0.f;
    }

    public static final /* synthetic */ String z(QualityCommentView r0) {
        return r0.b;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.base.event.fw.b.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.base.event.fw.b.c(this);
    }

    @FWEventAnnotation(name = FWEventActionKey.FWAction_On_Bbs_Like_Changed, thread = 1)
    public final void onLikeChangedEvent(@NotNull com.yy.base.event.core.d r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        com.yy.hiyo.bbs.bussiness.common.a0 r5 = (com.yy.hiyo.bbs.bussiness.common.a0) r4.b();
        if (r5 != null) goto L5;
        return;
    L5:
        String r0 = r5.d();
        BasePostInfo r1 = this.h;
        if (r1 == null) goto L8;
        String r2 = r1.getPostId();
    L10:
        if (Intrinsics.c(r0, r2) == false) goto L16;
        BasePostInfo r3 = this.h;
        if (r3 == null) goto L14;
        r3.setLiked(r5.b());
        r3.setLikeCnt(Long.valueOf(r5.c()));
    L14:
        K(r5.b(), Long.valueOf(r5.c()));
        return;
    L16:
        return;
    L8:
        r2 = null;
        goto L10
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView
    public void setData(@NotNull BasePostInfo r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        this.g = r4;
        String r0 = r4.getToken();
        String r1 = "";
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        this.i = r0;
        List<BasePostInfo> r5 = r4.getQualityComments();
        boolean r2 = false;
        Long r3 = null;
        if (r5 == null) goto L8;
        BasePostInfo r6 = (BasePostInfo) kotlin.collections.r.k0(r5, 0);
    L9:
        this.h = r6;
        if (r6 != null) goto L12;
        com.yy.weight.extensions.k.E(this);
        return;
    L12:
        com.yy.weight.extensions.k.Y(this);
        BasePostInfo r7 = this.h;
        if (r7 == null) goto L15;
        r2 = r7.getLiked();
    L15:
        BasePostInfo r8 = this.h;
        if (r8 == null) goto L18;
        r3 = r8.getLikeCnt();
    L18:
        K(r2, r3);
        BasePostInfo r9 = this.h;
        if (r9 == null) goto L27;
        TextSectionInfo r10 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.h(r9);
        if (r10 == null) goto L27;
        String r11 = r10.getMTxt();
        if (r11 == null) goto L27;
        r1 = r11;
    L27:
        if ((!kotlin.text.h.C(r1)) == false) goto L31;
        H(r1);
        return;
    L31:
        return;
    L8:
        r6 = null;
        goto L9
    }
}
