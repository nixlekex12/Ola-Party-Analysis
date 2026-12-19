package com.yy.hiyo.bbs.bussiness.post.postitem.posttype;

import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.o;
import com.yy.hiyo.bbs.base.bean.sectioninfo.p;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BottomView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.FamilyInfoView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.FamilyTopView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.NearByView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagViewNewStyle;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TopView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BannerSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.ChannelPartySectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.FamilyPartySectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.ImageSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.ImageVideoSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.KtvSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.ShareChannelSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.TextSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.VideoSectionView;
import com.yy.hiyo.bbs.databinding.p0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.entity.SourceType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class CommonPostItemView extends com.yy.hiyo.bbs.bussiness.post.postitem.a {

    @NotNull
    private final kotlin.j A;

    @NotNull
    private final kotlin.j B;

    @NotNull
    private final kotlin.j C;

    @NotNull
    private final kotlin.j D;

    @NotNull
    private final kotlin.j E;

    @Nullable
    private Integer p;

    @Nullable
    private Integer q;

    @NotNull
    private String r;

    @NotNull
    private final p0 s;

    @NotNull
    private NearByView t;

    @NotNull
    private final FamilyInfoView u;

    @NotNull
    private final YYLinearLayout v;

    @NotNull
    private final kotlin.j w;

    @NotNull
    private final kotlin.j x;

    @NotNull
    private final kotlin.j y;

    @NotNull
    private final kotlin.j z;

    public static final class a implements VideoSectionView.a {
        final /* synthetic */ CommonPostItemView a;

        a(CommonPostItemView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.VideoSectionView.a
        public void a() {
            CommonPostItemView.K3(this.a);
        }
    }

    public CommonPostItemView(@NotNull final Context r6) {
        Intrinsics.checkNotNullParameter(r6, "context");
        super(r6);
        this.r = "CommonPostItemView";
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        LayoutInflater r3 = LayoutInflater.from(r2);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        p0 r0 = p0.c(r3, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Lay…ItemViewBinding::inflate)");
        this.s = r0;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        z3();
        YYLinearLayout r1 = r0.p;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.rootView");
        this.v = r1;
        setTopView(r0.u);
        setTopFamilyView(r0.t);
        setBottomView(r0.c);
        setTagView(r0.r);
        NearByView r4 = r0.n;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.lcpivNearby");
        this.t = r4;
        s3();
        ArrayList<BaseView> r5 = getMChildViewList();
        TopView r7 = getTopView();
        Intrinsics.e(r7);
        r5.add(r7);
        ArrayList<BaseView> r8 = getMChildViewList();
        FamilyTopView r9 = getTopFamilyView();
        Intrinsics.e(r9);
        r8.add(r9);
        ArrayList<BaseView> r10 = getMChildViewList();
        BottomView r11 = getBottomView();
        Intrinsics.e(r11);
        r10.add(r11);
        ArrayList<BaseView> r12 = getMChildViewList();
        TagView r13 = getTagView();
        Intrinsics.e(r13);
        r12.add(r13);
        getMChildViewList().add(r0.q);
        getMChildViewList().add(r0.o);
        getMChildViewList().add(this.t);
        this.u = new FamilyInfoView(r6);
        this.w = kotlin.k.b(new CommonPostItemView$textSectionView$2(r6, this));
        this.x = kotlin.k.b(new CommonPostItemView$imageSectionView$2(r6, this));
        this.y = kotlin.k.b(new CommonPostItemView$videoSectionView$2(r6, this));
        this.z = kotlin.k.b(new CommonPostItemView$imageVideoSectionView$2(r6, this));
        this.A = kotlin.k.b(new CommonPostItemView$ktvSectionView$2(r6, this));
        this.B = kotlin.k.b(new CommonPostItemView$bannerSectionView$2(r6, this));
        this.C = kotlin.k.b(new CommonPostItemView$familyPartySectionView$2(r6, this));
        this.D = kotlin.k.b(new CommonPostItemView$channelPartySectionView$2(r6, this));
        this.E = kotlin.k.b(new CommonPostItemView$shareChannelSectionView$2(r6, this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r14 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r0 = p0.c(r14, this, true);
        goto L7
    }

    public static /* synthetic */ void C3(CommonPostItemView r0, View r1) {
        c4(r0, r1);
    }

    public static final /* synthetic */ p0 D3(CommonPostItemView r0) {
        return r0.s;
    }

    public static final /* synthetic */ ArrayList H3(CommonPostItemView r0) {
        return r0.getMChildViewList();
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postitem.view.a J3(CommonPostItemView r0) {
        return r0.getMViewEventListener();
    }

    public static final /* synthetic */ void K3(CommonPostItemView r0) {
        r0.O3();
    }

    private final void L3(BasePostInfo r3) {
        this.v.removeView(this.u);
        Integer r0 = this.q;
        if (r0 != null) goto L6;
    L7:
        Integer r1 = this.q;
        if (r1 != null) goto L11;
    L13:
        String r2 = r3.getFamilyCid();
        if (r2 != null) goto L16;
    L19:
        boolean r4 = true;
    L20:
        if (r4 == false) goto L22;
        return;
    L22:
        if (r3.getFamilyGroupData() != null) goto L25;
        return;
    L25:
        if (o.d(r3) == null) goto L29;
        M3(this, r3, getImageSectionView());
        getImageSectionView().A();
        return;
    L29:
        if (o.j(r3) == false) goto L34;
        M3(this, r3, getTextSectionView());
        return;
    L34:
        return;
    L16:
        if (kotlin.text.h.C(r2) == true) goto L19;
        r4 = false;
        goto L20
    L11:
        if (r1.intValue() != 21) goto L13;
        return;
    L6:
        if (r0.intValue() != 6) goto L7;
    }

    private static final void M3(CommonPostItemView r4, BasePostInfo r5, BaseSectionView r6) {
        int r0 = r4.v.indexOfChild(r6) + 1;
        if (r0 <= 0) goto L10;
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(-1, -2);
        r1.leftMargin = w0.d(15.0f);
        r1.rightMargin = w0.d(15.0f);
        if ((r6 instanceof ImageSectionView) == false) goto L7;
        int r7 = 0;
    L8:
        r1.topMargin = r7;
        r4.v.addView(r4.u, r0, r1);
        r4.u.setData(r5);
        r4.u.setViewEventListener(r4.getMViewEventListener());
        return;
    L7:
        r7 = w0.d(6.0f);
        goto L8
    }

    private final void O3() {
        BasePostInfo r0 = getMInfo();
        boolean r2 = false;
        if (r0 != null) goto L5;
    L7:
        if (r2 == false) goto L14;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r1 = getMViewEventListener();
        if (r1 == null) goto L11;
        r1.l3();
    L11:
        BottomView r3 = this.s.c;
        if (r3 == null) goto L14;
        r3.l0();
    L14:
        b1.a.o1(1);
        return;
    L5:
        if (r0.getLiked() == true) goto L7;
        r2 = true;
        goto L7
    }

    private final void P3(BasePostInfo r3) {
        if (o.b(r3) == null) goto L6;
        getChannelPartySectionView().setChannelActivityInfo(r3.getChannelAct());
        e4(getChannelPartySectionView(), o.b(r3));
        return;
    L6:
        if (this.s.d.f() == false) goto L10;
        com.yy.weight.extensions.k.E(getChannelPartySectionView());
        return;
    }

    private final void Q3(BasePostInfo r2) {
        if (o.c(r2) == null) goto L6;
        e4(getFamilyPartySectionView(), o.c(r2));
        return;
    L6:
        if (this.s.i.f() == false) goto L10;
        com.yy.weight.extensions.k.E(getFamilyPartySectionView());
        return;
    }

    private final void R3(BasePostInfo r3) {
        if (o.d(r3) == null) goto L5;
        com.yy.weight.extensions.k.Y(getImageSectionView());
        ImageSectionView r0 = getImageSectionView();
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r4 = o.d(r3);
        Intrinsics.e(r4);
        r0.setData(r4);
        getImageSectionView().setViewBorderWidth(CommonExtensionsKt.d(Double.valueOf(0.5d)).intValue());
        getImageSectionView().setViewBorderColor(x0.b(R.color.color_e1e1e1));
        if (this.s.q.getVisibility() != 0) goto L13;
        TagViewNewStyle r5 = this.s.q;
        if (r5 == null) goto L12;
        r5.setTagBackground(R.drawable.bg_tag_new_style_bottom_corner);
    L12:
        getImageSectionView().A();
        return;
    L13:
        getImageSectionView().z();
        return;
    L5:
        if (this.s.j.f() == false) goto L15;
        com.yy.weight.extensions.k.E(getImageSectionView());
        return;
    }

    private final void S3(BasePostInfo r5) {
        if (o.e(r5) == null) goto L5;
        com.yy.weight.extensions.k.Y(getKtvSectionView());
        getKtvSectionView().setMPostId(r5.getPostId());
        getKtvSectionView().setToken(r5.getToken());
        KtvSectionView r0 = getKtvSectionView();
        KtvSectionInfo r1 = o.e(r5);
        Intrinsics.e(r1);
        r0.setData(r1);
        com.yy.appbase.recommend.bean.k r2 = r5.getKtvData();
        if (r2 == null) goto L11;
        getKtvSectionView().O(r2.a());
    L11:
        if (this.s.q.getVisibility() != 0) goto L21;
        Integer r3 = this.q;
        if (r3 != null) goto L16;
    L17:
        TagViewNewStyle r4 = this.s.q;
        if (r4 == null) goto L20;
        r4.setTagBackground(R.drawable.bg_tag_new_style_bottom_corner);
    L20:
        getKtvSectionView().N();
    L22:
        Integer r6 = this.q;
        if (r6 != null) goto L26;
    L47:
        d4(r5);
        return;
    L26:
        if (r6.intValue() != 14) goto L47;
        TopView r7 = this.s.u;
        if (r7 == null) goto L31;
        r7.setVisibility(8);
    L31:
        BottomView r8 = this.s.c;
        if (r8 == null) goto L35;
        r8.setVisibility(8);
    L35:
        TagView r9 = this.s.r;
        if (r9 == null) goto L39;
        r9.setVisibility(8);
    L39:
        TagViewNewStyle r10 = this.s.q;
        if (r10 == null) goto L43;
        r10.setVisibility(8);
    L43:
        TextSectionView r11 = getTextSectionView();
        if (r11 == null) goto L47;
        r11.setVisibility(8);
        goto L47
    L16:
        if (r3.intValue() != 14) goto L17;
    L21:
        getKtvSectionView().M();
        goto L22
    L5:
        if (this.s.l.f() == false) goto L49;
        com.yy.weight.extensions.k.E(getKtvSectionView());
        return;
    }

    private final void T3(BasePostInfo r2) {
        p r3 = o.g(r2);
        if (this.s.f.f() == true) goto L5;
        if (r3 != null) goto L5;
        return;
    L5:
        getShareChannelSectionView().z(r3);
    }

    private final void V3(BasePostInfo r3) {
        if (o.h(r3) == null) goto L6;
        e4(getTextSectionView(), o.h(r3));
        getTextSectionView().setMDoubleClickToGiveLikeView(this.s.h);
        getTextSectionView().setMPostInfo(r3);
        return;
    L6:
        if (this.s.s.f() == false) goto L10;
        com.yy.weight.extensions.k.E(getTextSectionView());
        return;
    }

    private final void W3(BasePostInfo r5) {
        if (o.i(r5) != null) goto L11;
        if (this.s.v.f() == false) goto L8;
        com.yy.weight.extensions.k.E(getVideoSectionView());
    L8:
        if (this.s.k.f() == false) goto L42;
        com.yy.weight.extensions.k.E(getImageVideoSectionView());
        return;
    L42:
        return;
    L11:
        if (o.a(r5) != null) goto L29;
        if (this.s.j.f() == false) goto L16;
        com.yy.weight.extensions.k.E(getImageSectionView());
    L16:
        if (this.s.k.f() == false) goto L18;
        com.yy.weight.extensions.k.E(getImageVideoSectionView());
    L18:
        com.yy.weight.extensions.k.Y(getVideoSectionView());
        VideoSectionInfo r0 = o.i(r5);
        if (r0 == null) goto L21;
        getVideoSectionView().setData(r0);
    L21:
        getVideoSectionView().setPostInfo(r5);
        getVideoSectionView().setMOnCallBack(new a(this));
        getVideoSectionView().setViewBorderWidth(CommonExtensionsKt.d(Double.valueOf(0.5d)).intValue());
        getVideoSectionView().setViewBorderColor(x0.b(R.color.color_e1e1e1));
        if (this.s.q.getVisibility() != 0) goto L27;
        TagViewNewStyle r6 = this.s.q;
        if (r6 == null) goto L26;
        r6.setTagBackground(R.drawable.bg_tag_new_style_bottom_corner);
    L26:
        getVideoSectionView().E();
        return;
    L27:
        getVideoSectionView().D();
        return;
    L29:
        if (this.s.v.f() == false) goto L31;
        com.yy.weight.extensions.k.E(getVideoSectionView());
    L31:
        com.yy.weight.extensions.k.Y(getImageVideoSectionView());
        VideoSectionInfo r7 = o.i(r5);
        if (r7 == null) goto L35;
        getImageVideoSectionView().setData(r7);
    L35:
        if (this.s.q.getVisibility() != 0) goto L40;
        TagViewNewStyle r8 = this.s.q;
        if (r8 == null) goto L39;
        r8.setTagBackground(R.drawable.bg_tag_new_style_bottom_corner);
    L39:
        getImageVideoSectionView().A();
        return;
    L40:
        getImageVideoSectionView().z();
    }

    private final void Y3() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.v;
        r0.arg1 = 10;
        r0.arg2 = -1;
        v.r().v(r0);
        com.yy.hiyo.bbs.base.a.v(com.yy.hiyo.bbs.base.a.a, "3", null, 2, null);
    }

    private final void a4() {
        Integer r0 = this.p;
        if (r0 != null) goto L6;
    L46:
        this.s.m.b().setVisibility(8);
        return;
    L6:
        if (r0.intValue() != 0) goto L46;
        BasePostInfo r1 = getMInfo();
        boolean r2 = true;
        if (r1 == null) goto L15;
        Integer r3 = r1.getSource();
        int r4 = SourceType.Cover.getValue();
        if (r3 == null) goto L15;
        if (r3.intValue() != r4) goto L15;
        boolean r5 = true;
    L16:
        if (r5 == false) goto L46;
        BasePostInfo r6 = getMInfo();
        if (r6 == null) goto L25;
        Long r7 = r6.getCreatorUid();
        long r8 = com.yy.appbase.account.b.n();
        if (r7 == null) goto L25;
        if (r7.longValue() != r8) goto L25;
        boolean r9 = true;
    L26:
        if (r9 == false) goto L46;
        Integer r10 = this.q;
        if (r10 == null) goto L46;
        if (10 != r10.intValue()) goto L46;
        this.s.m.b().setVisibility(0);
        BasePostInfo r11 = getMInfo();
        if (r11 == null) goto L40;
        Long r12 = r11.getLikeCnt();
        if (r12 == null) goto L40;
        if (r12.longValue() != 0) goto L40;
    L41:
        YYTextView r13 = this.s.m.b;
        if (r2 == false) goto L44;
        int r14 = R.string.bbs_cover_no_like;
    L45:
        r13.setText(x0.k(r14));
        this.s.m.c.setOnClickListener(new f(this));
        return;
    L44:
        r14 = R.string.bbs_cover_like;
    L40:
        r2 = false;
    L25:
        r9 = false;
    L15:
        r5 = false;
        goto L16
    }

    private static final void c4(CommonPostItemView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Y3();
    }

    private final void d4(BasePostInfo r3) {
        KtvSectionInfo r4 = o.e(r3);
        if (r4 != null) goto L5;
        return;
    L5:
        c0 r0 = ServiceManagerProxy.c();
        if (r0 == null) goto L8;
        com.yy.appbase.service.audioplay.g r1 = (com.yy.appbase.service.audioplay.g) r0.U(com.yy.appbase.service.audioplay.g.class);
    L9:
        if (r1 != null) goto L12;
        return;
    L12:
        if (r1.isPlaying() == true) goto L14;
        return;
    L14:
        if (Intrinsics.c(r1.zf(), r4.getMAudioUrl()) == false) goto L18;
        getKtvSectionView().setKtvPlayView(true);
        return;
    L18:
        return;
    L8:
        r1 = null;
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e4(com.yy.hiyo.bbs.base.view.b r2, com.yy.hiyo.bbs.base.bean.sectioninfo.b r3) {
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.View");
        if (r3 != null) goto L5;
        com.yy.weight.extensions.k.E((View) r2);
        return;
    L5:
        com.yy.weight.extensions.k.Y((View) r2);
        r2.setData(r3);
    }

    public boolean N3() {
        if (this.s.f.f() == true) goto L5;
    L7:
        return false;
    L5:
        if (getShareChannelSectionView().u() == false) goto L7;
        return true;
    }

    public final void X3() {
        BasePostInfo r0 = getMInfo();
        if (r0 == null) goto L5;
        VideoSectionInfo r1 = o.i(r0);
    L6:
        if (r1 == null) goto L9;
        getVideoSectionView().A();
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.a, com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m
    public void f3(@NotNull BasePostInfo r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.f3(r4);
        Integer r0 = this.q;
        if (r0 != null) goto L6;
    L7:
        Integer r1 = this.q;
        if (r1 != null) goto L11;
    L13:
        TagView r2 = this.s.r;
        if (r2 == null) goto L16;
        r2.setData(r4);
    L16:
        NearByView r3 = this.t;
        if (r3 == null) goto L19;
        r3.setData(r4);
    L19:
        TagViewNewStyle r5 = this.s.q;
        if (r5 == null) goto L22;
        r5.setData(r4);
    L22:
        TagViewNewStyle r6 = this.s.q;
        if (r6 == null) goto L26;
        r6.setTagBackground(R.drawable.bg_tag_new_style);
    L26:
        if (r4.getFamilyGroupData() != null) goto L28;
    L51:
        FamilyTopView r7 = this.s.t;
        if (r7 == null) goto L54;
        com.yy.weight.extensions.k.E(r7);
    L54:
        TopView r8 = this.s.u;
        if (r8 == null) goto L57;
        com.yy.weight.extensions.k.Y(r8);
    L57:
        TopView r9 = this.s.u;
        if (r9 == null) goto L60;
        r9.setData(r4);
    L60:
        BottomView r10 = this.s.c;
        if (r10 == null) goto L63;
        r10.setData(r4);
    L63:
        V3(r4);
        R3(r4);
        W3(r4);
        S3(r4);
        Q3(r4);
        P3(r4);
        a4();
        T3(r4);
        this.s.o.setData(r4);
        L3(r4);
        return;
    L28:
        if (p1.E(r4.getFamilyCid()) == true) goto L51;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r11 = getMViewEventListener();
        boolean r12 = false;
        if (r11 != null) goto L32;
    L34:
        if (r12 == true) goto L51;
        TopView r13 = this.s.u;
        if (r13 == null) goto L39;
        com.yy.weight.extensions.k.E(r13);
    L39:
        TagView r14 = this.s.r;
        if (r14 == null) goto L42;
        com.yy.weight.extensions.k.E(r14);
    L42:
        TagViewNewStyle r15 = this.s.q;
        if (r15 == null) goto L45;
        com.yy.weight.extensions.k.E(r15);
    L45:
        FamilyTopView r16 = this.s.t;
        if (r16 == null) goto L48;
        com.yy.weight.extensions.k.Y(r16);
    L48:
        FamilyTopView r17 = this.s.t;
        if (r17 == null) goto L60;
        r17.setData(r4);
        goto L60
    L32:
        if (r11.Md() != 6) goto L34;
        r12 = true;
        goto L34
    L11:
        if (r1.intValue() != 8) goto L13;
    L12:
        com.yy.hiyo.bbs.common.b.a.c();
        goto L13
    L6:
        if (r0.intValue() == 2) goto L12;
        goto L7
    }

    @NotNull
    public final BannerSectionView getBannerSectionView() {
        return (BannerSectionView) this.B.getValue();
    }

    @NotNull
    public final ChannelPartySectionView getChannelPartySectionView() {
        return (ChannelPartySectionView) this.D.getValue();
    }

    @NotNull
    public final FamilyPartySectionView getFamilyPartySectionView() {
        return (FamilyPartySectionView) this.C.getValue();
    }

    @NotNull
    public final ImageSectionView getImageSectionView() {
        return (ImageSectionView) this.x.getValue();
    }

    @NotNull
    public final ImageVideoSectionView getImageVideoSectionView() {
        return (ImageVideoSectionView) this.z.getValue();
    }

    @NotNull
    public final KtvSectionView getKtvSectionView() {
        return (KtvSectionView) this.A.getValue();
    }

    @NotNull
    public final ShareChannelSectionView getShareChannelSectionView() {
        return (ShareChannelSectionView) this.E.getValue();
    }

    @NotNull
    public final TextSectionView getTextSectionView() {
        return (TextSectionView) this.w.getValue();
    }

    @NotNull
    public final VideoSectionView getVideoSectionView() {
        return (VideoSectionView) this.y.getValue();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.a, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.a, com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m
    public void h0(boolean r3, long r4, @NotNull List<String> r6) {
        Intrinsics.checkNotNullParameter(r6, "likedAvatarUrls");
        super.h0(r3, r4, r6);
        if (r4 != 0) goto L5;
        YYTextView r5 = this.s.m.b;
        int r7 = R.string.bbs_cover_no_like;
    L6:
        r5.setText(x0.k(r7));
        return;
    L5:
        r5 = this.s.m.b;
        r7 = R.string.bbs_cover_like;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.a
    public void onPageHide() {
        super.onPageHide();
        if (this.s.f.f() == false) goto L6;
        getShareChannelSectionView().B(false);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.a
    public void onPageShow() {
        super.onPageShow();
        BasePostInfo r0 = getMInfo();
        boolean r2 = false;
        if ((r0 instanceof CommonPostItemInfo) == false) goto L10;
        CommonPostItemInfo r1 = (CommonPostItemInfo) r0;
        if (r1.getVideoSection() == null) goto L10;
        if (getVideoSectionView().z() == true) goto L10;
        VideoSectionView r3 = getVideoSectionView();
        VideoSectionInfo r4 = r1.getVideoSection();
        Intrinsics.e(r4);
        r3.setData(r4);
        com.yy.base.logger.m.l("VideoPostInfo", "Video Had Detach , reset Data", new Object[0]);
    L10:
        if (this.s.f.f() == true) goto L12;
        return;
    L12:
        if (getShareChannelSectionView().getVisibility() != 0) goto L14;
        r2 = true;
    L14:
        if (r2 == false) goto L18;
        getShareChannelSectionView().B(true);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.a, com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m
    public void setKtvPlayView(boolean r2) {
        getKtvSectionView().setKtvPlayView(r2);
    }

    public final void setPageType(int r2) {
        this.q = Integer.valueOf(r2);
        getVideoSectionView().setPostDefine(r2);
    }

    public final void setPosition(int r3) {
        this.p = Integer.valueOf(r3);
        BasePostInfo r0 = getMInfo();
        KtvSectionInfo r1 = null;
        if (r0 == null) goto L5;
        VideoSectionInfo r2 = o.i(r0);
    L6:
        if (r2 == null) goto L8;
        getVideoSectionView().setPosition(r3);
    L8:
        BasePostInfo r4 = getMInfo();
        if (r4 == null) goto L11;
        r1 = o.e(r4);
    L11:
        if (r1 == null) goto L13;
        getKtvSectionView().setMPosition(Integer.valueOf(r3));
    L13:
        a4();
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.a
    public void u3(boolean r2) {
        super.u3(r2);
        if (this.s.f.f() == false) goto L6;
        getShareChannelSectionView().C(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.a
    public void v3() {
        super.v3();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.a
    public void w3() {
        super.w3();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.a
    public void y3() {
        super.y3();
        getVideoSectionView().B();
    }
}
