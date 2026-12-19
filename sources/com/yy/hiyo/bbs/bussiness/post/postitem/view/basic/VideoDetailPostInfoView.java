package com.yy.hiyo.bbs.bussiness.post.postitem.view.basic;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.bussiness.post.postdetail.v2.widget.PostDetailUserInfoView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.TextSectionView;
import com.yy.hiyo.bbs.databinding.i1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class VideoDetailPostInfoView extends YYRelativeLayout {

    @NotNull
    public static final a h = null;
    private static final int i = 0;

    @NotNull
    private final i1 a;

    @NotNull
    private final TagView b;

    @NotNull
    private final TagViewNewVideoPostDetail c;

    @NotNull
    private final PostDetailUserInfoView d;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postitem.view.a f;
    private int g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
        i = w0.d(220.0f);
    }

    public VideoDetailPostInfoView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        i1 r8 = i1.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …inding::inflate\n        )");
        this.a = r8;
        this.g = 1;
        r8.d.r3(FamilyGroupView.Style.DARK);
        View r0 = findViewById(R.id.tagView);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.tagView)");
        this.b = (TagView) r0;
        View r1 = findViewById(R.id.tagNewStyleView);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.tagNewStyleView)");
        this.c = (TagViewNewVideoPostDetail) r1;
        View r2 = findViewById(R.id.postDetailBottomUserView);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.postDetailBottomUserView)");
        this.d = (PostDetailUserInfoView) r2;
        r8.i.c0();
        r8.i.setEnableCollapse(true);
        r8.i.setEnableSpreadAndCollapseWhenClickText(true);
        r8.i.setSpreadTextMaxLine(12);
        r8.i.setOnTextStateChangeListener(new h0(this));
        b0(true);
        X();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = i1.b(r9, this);
        goto L7
    }

    public VideoDetailPostInfoView(@NotNull Context r4, @NotNull AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        i1 r9 = i1.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(\n        …inding::inflate\n        )");
        this.a = r9;
        this.g = 1;
        r9.d.r3(FamilyGroupView.Style.DARK);
        View r10 = findViewById(R.id.tagView);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.tagView)");
        this.b = (TagView) r10;
        View r11 = findViewById(R.id.tagNewStyleView);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.tagNewStyleView)");
        this.c = (TagViewNewVideoPostDetail) r11;
        View r12 = findViewById(R.id.postDetailBottomUserView);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.postDetailBottomUserView)");
        this.d = (PostDetailUserInfoView) r12;
        r9.i.c0();
        r9.i.setEnableCollapse(true);
        r9.i.setEnableSpreadAndCollapseWhenClickText(true);
        r9.i.setSpreadTextMaxLine(12);
        r9.i.setOnTextStateChangeListener(new h0(this));
        b0(true);
        X();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r13 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r9 = i1.b(r13, this);
        goto L7
    }

    public static /* synthetic */ void S(VideoDetailPostInfoView r0, BasePostInfo r1, View r2) {
        Z(r0, r1, r2);
    }

    public static /* synthetic */ void T(VideoDetailPostInfoView r0, View r1) {
        Y(r0, r1);
    }

    public static final /* synthetic */ void U(VideoDetailPostInfoView r0) {
        r0.W();
    }

    public static final /* synthetic */ void V(VideoDetailPostInfoView r0) {
        r0.d0();
    }

    private final void W() {
        if (this.g != 1) goto L5;
        return;
    L5:
        this.g = 1;
        setOnClickListener(null);
        setClickable(false);
        ViewGroup.LayoutParams r0 = this.a.b.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0;
        r1.addRule(6, R.id.contentLayout);
        this.a.b.setLayoutParams(r1);
        b0(true);
        requestLayout();
        invalidate();
    }

    private final void X() {
        if (this.g != 0) goto L6;
        setOnClickListener(new f0(this));
        return;
    }

    private static final void Y(VideoDetailPostInfoView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r0.g != 0) goto L6;
        r0.W();
        r0.a.i.M();
        return;
    }

    private static final void Z(VideoDetailPostInfoView r10, BasePostInfo r11, View r12) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullParameter(r11, "$data");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r13 = r10.f;
        String r14 = null;
        if (r13 == null) goto L5;
        Integer r15 = Integer.valueOf(r13.getPostDetailFrom());
    L7:
        if (r15 == null) goto L13;
        if (r15.intValue() != 3) goto L13;
        EntryInfo r16 = new EntryInfo(FirstEntType.FRIENDS, "1", "3");
    L58:
        String r0 = r11.getFamilyCid();
        if (r0 != null) goto L61;
        r0 = "";
    L61:
        EnterParam.b r17 = EnterParam.of(r0).g0(false).Z(EnterParam.e.s).a0(r16);
        Long r18 = r11.getCreatorUid();
        if (r18 == null) goto L64;
        r14 = r18.toString();
    L64:
        EnterParam r19 = r17.o0("follow_uid", r14).V();
        Message r110 = Message.obtain();
        r110.what = com.yy.appbase.a.d.f;
        r110.obj = r19;
        com.yy.framework.core.v.r().v(r110);
        return;
    L13:
        if (r15 == null) goto L19;
        if (r15.intValue() != 2) goto L19;
        r16 = new EntryInfo(FirstEntType.FRIENDS, "3", "3");
    L19:
        if (r15 == null) goto L25;
        if (r15.intValue() != 9) goto L25;
        r16 = new EntryInfo(FirstEntType.FRIENDS, "4", "3");
    L25:
        if (r15 != null) goto L28;
    L30:
        boolean r1 = true;
        if (r15 == null) goto L37;
        if (r15.intValue() != 1) goto L37;
        r16 = new EntryInfo(FirstEntType.FRIENDS, "5", "-1");
    L37:
        if (r15 == null) goto L43;
        if (r15.intValue() != 13) goto L43;
    L49:
        if (r1 == false) goto L52;
        r16 = new EntryInfo(FirstEntType.FRIENDS, "6", "3");
        goto L58
    L52:
        if (r15 != null) goto L55;
    L57:
        r16 = new EntryInfo(FirstEntType.FRIENDS, null, null, 6, null);
        goto L58
    L55:
        if (r15.intValue() != 16) goto L57;
        r16 = new EntryInfo(FirstEntType.FRIENDS, "7", "3");
    L43:
        if (r15 != null) goto L46;
    L48:
        r1 = false;
        goto L49
    L46:
        if (r15.intValue() != 21) goto L48;
    L28:
        if (r15.intValue() != 4) goto L30;
        r16 = new EntryInfo(FirstEntType.BIG_PROFILE_CARD, "3", "3");
        goto L58
    L5:
        r15 = null;
        goto L7
    }

    private final void d0() {
        if (this.g != 0) goto L5;
        return;
    L5:
        this.g = 0;
        X();
        setClickable(true);
        ViewGroup.LayoutParams r1 = this.a.b.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) r1;
        r2.removeRule(6);
        this.a.b.setLayoutParams(r2);
        b0(true);
        requestLayout();
        invalidate();
    }

    private final void setFamilyGroupClick(final BasePostInfo r3) {
        this.a.d.setOnClickListener(new g0(this, r3));
    }

    public final void b0(boolean r3) {
        YYView r0 = this.a.b;
        if (r3 == true) goto L5;
        Drawable r4 = new ColorDrawable(0);
    L9:
        r0.setBackground(r4);
        return;
    L5:
        if (this.g != 0) goto L7;
        r4 = new ColorDrawable(x0.b(R.color.color_7f000000));
        goto L9
    L7:
        r4 = x0.e(R.drawable.bbs_detail_video_shadow_bottom);
        goto L9
    }

    public final void c0(@NotNull BasePostInfo r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "baseInfo");
        this.a.f.setVisibility(0);
        this.a.f.O(r5, r4, r3);
    }

    public final void f0(@NotNull BasePostInfo r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        this.a.h.setData(r6);
        this.a.g.setData(r6);
        if (p1.G(r6.getFamilyCid()) == false) goto L7;
        FamilyGroupView r0 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.familyGroupView");
        com.yy.weight.extensions.k.Y(r0);
        if (r6.getFamilyGroupData() == null) goto L8;
        FamilyGroupView r1 = this.a.d;
        BasePostInfo.c r2 = r6.getFamilyGroupData();
        Intrinsics.e(r2);
        r1.setData(r2);
    L8:
        ArrayList<TagBean> r3 = r6.getMTags();
        if (r3 == null) goto L11;
        TagBean r4 = (TagBean) kotlin.collections.r.k0(r3, 0);
    L12:
        if (r4 != null) goto L14;
    L18:
        setFamilyGroupClick(r6);
        return;
    L14:
        if (CommonExtensionsKt.k(r4.getMAid()) == false) goto L16;
        this.a.h.setTagLayoutBackground(R.drawable.bg_tag_activity);
    L17:
        this.a.g.setTagLayoutBackground(R.drawable.bg_tag_normal_dark);
        goto L18
    L16:
        this.a.h.setTagLayoutBackground(R.drawable.bg_tag_normal_dark);
        goto L17
    L11:
        r4 = null;
        goto L12
    L7:
        com.yy.base.logger.m.l("CommonPostItemViewDetailV1", "familyCid is empty, hide familyGroupView", new Object[0]);
        FamilyGroupView r5 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.familyGroupView");
        com.yy.weight.extensions.k.E(r5);
        goto L8
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setTagViewVisibility(boolean r2) {
        if (r2 == false) goto L5;
        TagView r3 = this.a.h;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.tagView");
        com.yy.weight.extensions.k.Y(r3);
        return;
    L5:
        TagView r4 = this.a.h;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.tagView");
        com.yy.weight.extensions.k.E(r4);
        TagViewNewVideoPostDetail r5 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tagNewStyleView");
        com.yy.weight.extensions.k.E(r5);
    }

    public final void setTextSection(@NotNull BasePostInfo r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        if (com.yy.hiyo.bbs.base.bean.sectioninfo.o.h(r3) == null) goto L5;
        TextSectionView r0 = this.a.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.textSectionView");
        com.yy.weight.extensions.k.Y(r0);
        this.a.i.setData(com.yy.hiyo.bbs.base.bean.sectioninfo.o.f(r3));
        return;
    L5:
        TextSectionView r4 = this.a.i;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.textSectionView");
        com.yy.weight.extensions.k.E(r4);
    }

    public final void setTextSectionViewVisibility(boolean r2) {
        if (r2 == false) goto L5;
        TextSectionView r3 = this.a.i;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.textSectionView");
        com.yy.weight.extensions.k.Y(r3);
        return;
    L5:
        TextSectionView r4 = this.a.i;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.textSectionView");
        com.yy.weight.extensions.k.E(r4);
    }

    public final void setViewEventListener(@Nullable com.yy.hiyo.bbs.bussiness.post.postitem.view.a r2) {
        this.f = r2;
        this.a.i.setViewEventListener(r2);
        this.a.h.setViewEventListener(r2);
        this.a.g.setViewEventListener(r2);
    }
}
