package com.yy.hiyo.bbs.bussiness.post.postitem.view.basic;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.databinding.a3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class NewPostDetailBottomView extends BaseBasicView implements View.OnClickListener {

    @NotNull
    private final a3 b;

    public NewPostDetailBottomView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        a3 r7 = a3.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Vie…BottomV1Binding::inflate)");
        this.b = r7;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = a3.c(r8, this, true);
        goto L7
    }

    public NewPostDetailBottomView(@NotNull Context r4, @NotNull AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        a3 r9 = a3.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Vie…BottomV1Binding::inflate)");
        this.b = r9;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = a3.c(r10, this, true);
        goto L7
    }

    private final void initView() {
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setOrientation(1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r1) {
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView
    public void setData(@NotNull BasePostInfo r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        YYTextView r0 = this.b.f;
        com.yy.hiyo.bbs.base.f r1 = com.yy.hiyo.bbs.base.f.a;
        r0.setText(r1.b(r8.getModifyTime()));
        Integer r2 = r8.getPublishStatus();
        boolean r3 = true;
        int r4 = 8;
        if (r2 != null) goto L6;
    L8:
        if (r2 != null) goto L11;
    L13:
        this.b.f.setVisibility(0);
    L14:
        int r5 = r8.getVisibility();
        if (r5 == 1) goto L25;
        if (r5 != 2) goto L18;
        this.b.c.setVisibility(0);
        this.b.g.setVisibility(0);
        this.b.f.setText(r1.b(r8.getModifyTime()));
        YYImageView r6 = this.b.c;
        int r7 = R.drawable.icon_publish_sync_fans;
    L26:
        r6.setImageResource(r7);
    L27:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_location_enter_show").p("tagId", r8.getListTopicId()).p("post_id", r8.getPostId()).p("token", r8.getToken()).p("location_name", r8.getLocation()));
        if (r8.getCanJumpToLocation() == false) goto L30;
        this.b.b.setText(String.valueOf(r8.getLocation()));
        this.b.b.setCompoundDrawablePadding(w0.d(1.0f));
        this.b.b.setOnClickListener(this);
    L31:
        a3 r9 = this.b;
        YYLinearLayout r10 = r9.d;
        CharSequence r11 = r9.b.getText();
        if (r11 != null) goto L34;
    L37:
        if (r3 == true) goto L40;
        r4 = 0;
    L40:
        r10.setVisibility(r4);
        Long r12 = r8.getCreatorUid();
        long r13 = com.yy.appbase.account.b.n();
        if (r12 != null) goto L44;
    L48:
        YYTextView r14 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.viewCountTv");
        com.yy.weight.extensions.k.E(r14);
        return;
    L44:
        if (r12.longValue() != r13) goto L48;
        if (CommonExtensionsKt.k(r8.getViewCnt()) == false) goto L48;
        YYTextView r15 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.viewCountTv");
        com.yy.weight.extensions.k.Y(r15);
        this.b.h.setText(r8.getViewCnt());
        return;
    L34:
        if (r11.length() == 0) goto L37;
        r3 = false;
        goto L37
    L30:
        this.b.b.setText(String.valueOf(r8.getLocation()));
        goto L31
    L18:
        if (r5 != 3) goto L20;
        this.b.c.setVisibility(0);
        this.b.g.setVisibility(0);
        this.b.f.setText(r1.b(r8.getModifyTime()));
        r6 = this.b.c;
        r7 = R.drawable.icon_publish_sync_friend;
        goto L26
    L20:
        if (r5 == 4) goto L22;
        this.b.c.setVisibility(8);
        this.b.g.setVisibility(8);
        goto L27
    L22:
        this.b.c.setVisibility(0);
        this.b.g.setVisibility(0);
        this.b.f.setText(r1.b(r8.getModifyTime()));
        r6 = this.b.c;
        r7 = R.drawable.icon_publish_sync_group;
        goto L26
    L25:
        this.b.c.setVisibility(0);
        this.b.g.setVisibility(0);
        this.b.f.setText(r1.b(r8.getModifyTime()));
        r6 = this.b.c;
        r7 = R.drawable.icon_publish_just_me;
        goto L26
    L11:
        if (r2.intValue() != 2) goto L13;
    L7:
        this.b.f.setVisibility(8);
        goto L14
    L6:
        if (r2.intValue() != 1) goto L8;
        goto L7
    }
}
