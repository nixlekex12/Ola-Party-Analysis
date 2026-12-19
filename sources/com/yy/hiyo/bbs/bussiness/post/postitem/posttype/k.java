package com.yy.hiyo.bbs.bussiness.post.postitem.posttype;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.f0;
import com.yy.hiyo.bbs.base.bean.j0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.o;
import com.yy.hiyo.bbs.bussiness.common.LiveRoomStreamCardView;
import com.yy.hiyo.bbs.bussiness.common.RoomCardView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.FamilyGroupView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.NewPostDetailBottomView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagViewPostDetail;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.ChannelPartySectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.FamilyPartySectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.ImageListViewPagerSectionViewNew;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.KtvSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.VideoSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.VideoSectionViewV1;
import com.yy.hiyo.bbs.databinding.o0;
import com.yy.hiyo.bbs.widget.PostTextView;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.entity.SourceType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class k extends com.yy.hiyo.bbs.bussiness.post.postitem.a {

    @Nullable
    private Integer p;

    @Nullable
    private Integer q;
    private int r;

    @Nullable
    private FamilyGroupView s;

    @NotNull
    private final o0 t;

    public static final class a implements VideoSectionView.a {
        final /* synthetic */ k a;

        a(k r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.VideoSectionView.a
        public void a() {
            k.K3(this.a);
        }
    }

    public static final class b implements TagViewPostDetail.b {
        b() {
        }
    }

    public k(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        o0 r7 = o0.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…emDetailBinding::inflate)");
        this.t = r7;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        z3();
        setTagView(r7.r);
        this.s = r7.h;
        s3();
        ArrayList<BaseView> r0 = getMChildViewList();
        TagView r1 = getTagView();
        Intrinsics.e(r1);
        r0.add(r1);
        getMChildViewList().add(r7.s);
        getMChildViewList().add(r7.j);
        getMChildViewList().add(r7.b);
        getMChildViewList().add(r7.q);
        getMChildViewList().add(r7.t);
        getMChildViewList().add(r7.k);
        getMChildViewList().add(r7.i);
        getMChildViewList().add(r7.d);
        VideoSectionViewV1 r3 = r7.t;
        if (r3 == null) goto L11;
        r3.setMOnCallBack(new a(this));
    L11:
        TagViewPostDetail r8 = r7.q;
        if (r8 == null) goto L18;
        r8.setCallBack(new b());
        return;
    L18:
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = o0.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void C3(BasePostInfo r0, k r1, View r2) {
        O3(r0, r1, r2);
    }

    public static /* synthetic */ void D3(BasePostInfo r0, k r1, View r2) {
        P3(r0, r1, r2);
    }

    public static /* synthetic */ void H3(k r0, View r1) {
        S3(r0, r1);
    }

    public static /* synthetic */ void J3(k r0, BasePostInfo r1, View r2) {
        N3(r0, r1, r2);
    }

    public static final /* synthetic */ void K3(k r0) {
        r0.M3();
    }

    private final void L3(String r7) {
        v r0 = v.r();
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.f;
        r1.obj = EnterParam.of(r7).Z(186).a0(new EntryInfo(FirstEntType.FRIENDS, "4", "3")).V();
        r0.v(r1);
    }

    private final void M3() {
        BasePostInfo r0 = getMInfo();
        boolean r2 = false;
        if (r0 != null) goto L5;
    L7:
        if (r2 == false) goto L11;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r1 = getMViewEventListener();
        if (r1 == null) goto L11;
        r1.l3();
    L11:
        b1.a.o1(1);
        return;
    L5:
        if (r0.getLiked() == true) goto L7;
        r2 = true;
        goto L7
    }

    private static final void N3(k r10, BasePostInfo r11, View r12) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullParameter(r11, "$data");
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r13 = r10.getMViewEventListener();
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
        EnterParam.b r17 = EnterParam.of(r0).g0(false).Z(EnterParam.e.r).a0(r16);
        Long r18 = r11.getCreatorUid();
        if (r18 == null) goto L64;
        r14 = r18.toString();
    L64:
        EnterParam r19 = r17.o0("follow_uid", r14).V();
        Message r110 = Message.obtain();
        r110.what = com.yy.appbase.a.d.f;
        r110.obj = r19;
        v.r().v(r110);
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

    private static final void O3(BasePostInfo r0, k r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$data");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        BasePostInfo.e r3 = r0.getSharedChannel();
        Intrinsics.e(r3);
        if (r3.c() == 0) goto L6;
        r1.L3(r0.getShareChannelId());
        return;
    }

    private static final void P3(BasePostInfo r0, k r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$data");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        BasePostInfo.e r3 = r0.getSharedChannel();
        Intrinsics.e(r3);
        if (r3.c() == 0) goto L6;
        r1.L3(r0.getShareChannelId());
        return;
    }

    private final void Q3() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.v;
        r0.arg1 = 10;
        r0.arg2 = -1;
        v.r().v(r0);
        com.yy.hiyo.bbs.base.a.v(com.yy.hiyo.bbs.base.a.a, "3", null, 2, null);
    }

    private final void R3() {
        Integer r0 = this.p;
        if (r0 != null) goto L6;
    L46:
        this.t.l.b().setVisibility(8);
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
        this.t.l.b().setVisibility(0);
        BasePostInfo r11 = getMInfo();
        if (r11 == null) goto L40;
        Long r12 = r11.getLikeCnt();
        if (r12 == null) goto L40;
        if (r12.longValue() != 0) goto L40;
    L41:
        YYTextView r13 = this.t.l.b;
        if (r2 == false) goto L44;
        int r14 = R.string.bbs_cover_no_like;
    L45:
        r13.setText(x0.k(r14));
        this.t.l.c.setOnClickListener(new g(this));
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

    private static final void S3(k r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Q3();
    }

    private final void T3(BasePostInfo r3) {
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
        this.t.k.setKtvPlayView(true);
        return;
    L18:
        return;
    L8:
        r1 = null;
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void V3(com.yy.hiyo.bbs.base.view.b r2, com.yy.hiyo.bbs.base.bean.sectioninfo.b r3) {
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.View");
        if (r3 != null) goto L5;
        com.yy.weight.extensions.k.E((View) r2);
        return;
    L5:
        com.yy.weight.extensions.k.Y((View) r2);
        r2.setData(r3);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.a
    public void B3(@Nullable String r2) {
        super.B3(r2);
        this.t.s.setText(r2);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.a, com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m
    public void f3(@NotNull final BasePostInfo r18) {
        Intrinsics.checkNotNullParameter(r18, RemoteMessageConst.DATA);
        super.f3(r18);
        TagView r2 = this.t.r;
        if (r2 == null) goto L5;
        r2.setData(r18);
    L5:
        NewPostDetailBottomView r3 = this.t.c;
        if (r3 == null) goto L8;
        r3.setData(r18);
    L8:
        TagViewPostDetail r4 = this.t.q;
        if (r4 == null) goto L12;
        r4.setData(r18);
    L12:
        if (p1.G(r18.getFamilyCid()) == false) goto L21;
        FamilyGroupView r5 = this.t.h;
        if (r5 == null) goto L17;
        com.yy.weight.extensions.k.Y(r5);
    L17:
        if (r18.getFamilyGroupData() == null) goto L22;
        FamilyGroupView r6 = this.t.h;
        if (r6 == null) goto L22;
        BasePostInfo.c r7 = r18.getFamilyGroupData();
        Intrinsics.e(r7);
        r6.setData(r7);
    L22:
        FamilyGroupView r8 = this.t.h;
        if (r8 == null) goto L25;
        r8.setOnClickListener(new h(this, r18));
    L25:
        V3(this.t.s, o.h(r18));
        if (o.h(r18) == null) goto L32;
        PostTextView r9 = this.t.s.getBinding().b;
        if (r9 == null) goto L32;
        r9.setTypeface(Typeface.defaultFromStyle(1));
    L32:
        if (o.e(r18) != null) goto L34;
        KtvSectionView r10 = this.t.k;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.ktvSectionView");
        com.yy.weight.extensions.k.E(r10);
    L42:
        if (o.d(r18) != null) goto L44;
        YYRelativeLayout r11 = this.t.m;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.rlViewpager");
        com.yy.weight.extensions.k.E(r11);
    L50:
        if (o.i(r18) != null) goto L52;
        VideoSectionViewV1 r12 = this.t.t;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.videoSectionView");
        com.yy.weight.extensions.k.E(r12);
    L54:
        if (o.c(r18) != null) goto L56;
        FamilyPartySectionView r13 = this.t.i;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.familyPartySectionView");
        com.yy.weight.extensions.k.E(r13);
    L58:
        if (o.b(r18) != null) goto L60;
        ChannelPartySectionView r14 = this.t.d;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.channelPartySectionView");
        com.yy.weight.extensions.k.E(r14);
    L65:
        if (r18.getShareChannelId().length() <= 0) goto L67;
        boolean r15 = true;
    L69:
        if (r15 == true) goto L71;
    L89:
        LiveRoomStreamCardView r1 = this.t.p;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.sharedLiveChannelSection");
        com.yy.weight.extensions.k.E(r1);
        RoomCardView r16 = this.t.o;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.sharedChannelSection");
        com.yy.weight.extensions.k.E(r16);
    L90:
        R3();
        return;
    L71:
        if (r18.getSharedChannel() == null) goto L89;
        BasePostInfo.e r17 = r18.getSharedChannel();
        Intrinsics.e(r17);
        if (Intrinsics.c(r17.h(), "radio") == false) goto L83;
        RoomCardView r19 = this.t.o;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.sharedChannelSection");
        com.yy.weight.extensions.k.E(r19);
        LiveRoomStreamCardView r20 = this.t.p;
        Intrinsics.checkNotNullExpressionValue(r20, "binding.sharedLiveChannelSection");
        com.yy.weight.extensions.k.Y(r20);
        LiveRoomStreamCardView r21 = this.t.p;
        String r22 = r18.getShareChannelId();
        BasePostInfo.e r23 = r18.getSharedChannel();
        Intrinsics.e(r23);
        String r24 = r23.a();
        BasePostInfo.e r25 = r18.getSharedChannel();
        Intrinsics.e(r25);
        String r26 = r25.h();
        BasePostInfo.e r27 = r18.getSharedChannel();
        Intrinsics.e(r27);
        long r28 = r27.b();
        BasePostInfo.e r29 = r18.getSharedChannel();
        Intrinsics.e(r29);
        String r110 = r29.d();
        BasePostInfo.e r30 = r18.getSharedChannel();
        Intrinsics.e(r30);
        String r111 = r30.e();
        BasePostInfo.e r31 = r18.getSharedChannel();
        Intrinsics.e(r31);
        if (r31.c() != 0) goto L77;
        boolean r112 = true;
    L78:
        BasePostInfo.e r32 = r18.getSharedChannel();
        Intrinsics.e(r32);
        boolean r113 = r32.i();
        BasePostInfo.e r33 = r18.getSharedChannel();
        Intrinsics.e(r33);
        Long r34 = (Long) r.j0(r33.f());
        if (r34 == null) goto L81;
        long r35 = r34.longValue();
    L82:
        r21.set(new f0(r22, r24, r26, r28, r110, r111, r112, r113, r35));
    L88:
        this.t.o.setOnClickListener(new i(r18, this));
        this.t.p.setOnClickListener(new j(r18, this));
        goto L90
    L81:
        r35 = 0;
        goto L82
    L77:
        r112 = false;
        goto L78
    L83:
        RoomCardView r36 = this.t.o;
        Intrinsics.checkNotNullExpressionValue(r36, "binding.sharedChannelSection");
        com.yy.weight.extensions.k.Y(r36);
        LiveRoomStreamCardView r37 = this.t.p;
        Intrinsics.checkNotNullExpressionValue(r37, "binding.sharedLiveChannelSection");
        com.yy.weight.extensions.k.E(r37);
        RoomCardView r38 = this.t.o;
        String r39 = r18.getShareChannelId();
        BasePostInfo.e r40 = r18.getSharedChannel();
        Intrinsics.e(r40);
        String r41 = r40.a();
        BasePostInfo.e r42 = r18.getSharedChannel();
        Intrinsics.e(r42);
        String r43 = r42.h();
        BasePostInfo.e r44 = r18.getSharedChannel();
        Intrinsics.e(r44);
        List<Long> r45 = r44.f();
        BasePostInfo.e r46 = r18.getSharedChannel();
        Intrinsics.e(r46);
        int r114 = r46.g();
        BasePostInfo.e r47 = r18.getSharedChannel();
        Intrinsics.e(r47);
        if (r47.c() != 0) goto L86;
        boolean r115 = true;
    L87:
        r38.set(new j0(r39, r41, r43, r45, r114, r115));
        goto L88
    L86:
        r115 = false;
        goto L87
    L67:
        r15 = false;
        goto L69
    L60:
        ChannelPartySectionView r48 = this.t.d;
        Intrinsics.checkNotNullExpressionValue(r48, "binding.channelPartySectionView");
        com.yy.weight.extensions.k.Y(r48);
        FamilyGroupView r49 = this.t.h;
        if (r49 == null) goto L63;
        com.yy.weight.extensions.k.E(r49);
    L63:
        this.t.d.setChannelActivityInfo(r18.getChannelAct());
        ChannelPartySectionView r50 = this.t.d;
        com.yy.hiyo.bbs.base.bean.sectioninfo.c r51 = o.b(r18);
        Intrinsics.e(r51);
        r50.setData(r51);
        goto L65
    L56:
        FamilyPartySectionView r52 = this.t.i;
        Intrinsics.checkNotNullExpressionValue(r52, "binding.familyPartySectionView");
        com.yy.weight.extensions.k.Y(r52);
        FamilyPartySectionView r53 = this.t.i;
        com.yy.hiyo.bbs.base.bean.sectioninfo.d r54 = o.c(r18);
        Intrinsics.e(r54);
        r53.setData(r54);
        goto L58
    L52:
        VideoSectionViewV1 r55 = this.t.t;
        Intrinsics.checkNotNullExpressionValue(r55, "binding.videoSectionView");
        com.yy.weight.extensions.k.Y(r55);
        VideoSectionViewV1 r56 = this.t.t;
        VideoSectionInfo r57 = o.i(r18);
        Intrinsics.e(r57);
        r56.setData(r57);
        VideoSectionViewV1 r58 = this.t.t;
        BasePostInfo r59 = getMInfo();
        Intrinsics.e(r59);
        r58.setPostInfo(r59);
        goto L54
    L44:
        YYRelativeLayout r60 = this.t.m;
        Intrinsics.checkNotNullExpressionValue(r60, "binding.rlViewpager");
        com.yy.weight.extensions.k.Y(r60);
        this.t.j.A(this.r);
        ImageListViewPagerSectionViewNew r61 = this.t.j;
        BasePostInfo r62 = getMInfo();
        if (r62 == null) goto L47;
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r63 = o.d(r62);
    L48:
        Intrinsics.e(r63);
        r61.setData(r63);
        goto L50
    L47:
        r63 = null;
        goto L48
    L34:
        KtvSectionView r64 = this.t.k;
        Intrinsics.checkNotNullExpressionValue(r64, "binding.ktvSectionView");
        com.yy.weight.extensions.k.Y(r64);
        this.t.k.setToken(r18.getToken());
        KtvSectionInfo r65 = o.e(r18);
        if (r65 == null) goto L37;
        this.t.k.setData(r65);
    L37:
        com.yy.appbase.recommend.bean.k r66 = r18.getKtvData();
        if (r66 == null) goto L40;
        this.t.k.O(r66.a());
    L40:
        T3(r18);
        goto L42
    L21:
        com.yy.base.logger.m.l("CommonPostItemViewDetailV1", "familyCid is empty, hide familyGroupView", new Object[0]);
        goto L22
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
        YYTextView r5 = this.t.l.b;
        int r7 = R.string.bbs_cover_no_like;
    L6:
        r5.setText(x0.k(r7));
        return;
    L5:
        r5 = this.t.l.b;
        r7 = R.string.bbs_cover_like;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        LiveRoomStreamCardView r0 = this.t.p;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.sharedLiveChannelSection");
        if (r0.getVisibility() != 8) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == true) goto L9;
        this.t.p.B3(true);
        return;
    L9:
        return;
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LiveRoomStreamCardView r0 = this.t.p;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.sharedLiveChannelSection");
        if (r0.getVisibility() != 8) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == true) goto L9;
        this.t.p.B3(false);
        return;
    L9:
        return;
    L5:
        r1 = false;
        goto L6
    }

    public final void setDefaultImageIndex(int r1) {
        this.r = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.a, com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m
    public void setKtvPlayView(boolean r2) {
        this.t.k.setKtvPlayView(r2);
    }

    public final void setPageType(int r1) {
        this.q = Integer.valueOf(r1);
    }

    public final void setPosition(int r3) {
        this.p = Integer.valueOf(r3);
        BasePostInfo r0 = getMInfo();
        KtvSectionInfo r1 = null;
        if (r0 == null) goto L5;
        VideoSectionInfo r2 = o.i(r0);
    L6:
        if (r2 == null) goto L8;
        this.t.t.setPosition(r3);
    L8:
        BasePostInfo r4 = getMInfo();
        if (r4 == null) goto L11;
        r1 = o.e(r4);
    L11:
        if (r1 == null) goto L13;
        this.t.k.setMPosition(Integer.valueOf(r3));
    L13:
        R3();
        return;
    L5:
        r2 = null;
        goto L6
    }

    public final void setShowRecommendSwitch(boolean r2) {
        TagViewPostDetail r0 = this.t.q;
        if (r0 == null) goto L7;
        r0.setShowTagRecommendSwitch(r2);
        return;
    }
}
