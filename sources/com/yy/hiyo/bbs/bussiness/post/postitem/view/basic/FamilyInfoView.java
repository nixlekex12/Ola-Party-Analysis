package com.yy.hiyo.bbs.bussiness.post.postitem.view.basic;

import android.content.Context;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.widget.imagelistview.ImageListView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class FamilyInfoView extends BaseBasicView {

    @NotNull
    private final String b;

    @NotNull
    private final RecycleImageView c;

    @NotNull
    private final ImageListView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    public FamilyInfoView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.b = "FamilyInfoView";
        View.inflate(getContext(), R.layout.view_family_info, this);
        View r3 = findViewById(R.id.iv_bg);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.iv_bg)");
        this.c = (RecycleImageView) r3;
        View r4 = findViewById(R.id.iv_avatars);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.iv_avatars)");
        this.d = (ImageListView) r4;
        View r5 = findViewById(R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.tv_content)");
        this.f = (YYTextView) r5;
        View r6 = findViewById(R.id.btn_join);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.btn_join)");
        this.g = (YYTextView) r6;
    }

    public FamilyInfoView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        this.b = "FamilyInfoView";
        View.inflate(getContext(), R.layout.view_family_info, this);
        View r4 = findViewById(R.id.iv_bg);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.iv_bg)");
        this.c = (RecycleImageView) r4;
        View r5 = findViewById(R.id.iv_avatars);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.iv_avatars)");
        this.d = (ImageListView) r5;
        View r6 = findViewById(R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.tv_content)");
        this.f = (YYTextView) r6;
        View r7 = findViewById(R.id.btn_join);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.btn_join)");
        this.g = (YYTextView) r7;
    }

    public FamilyInfoView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        this.b = "FamilyInfoView";
        View.inflate(getContext(), R.layout.view_family_info, this);
        View r5 = findViewById(R.id.iv_bg);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.iv_bg)");
        this.c = (RecycleImageView) r5;
        View r6 = findViewById(R.id.iv_avatars);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.iv_avatars)");
        this.d = (ImageListView) r6;
        View r7 = findViewById(R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.tv_content)");
        this.f = (YYTextView) r7;
        View r8 = findViewById(R.id.btn_join);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.btn_join)");
        this.g = (YYTextView) r8;
    }

    private final void A(BasePostInfo r12) {
        String r0 = r12.getFamilyCid();
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        int r1 = getAttachPage();
        if (r1 != 2) goto L8;
        EntryInfo r2 = new EntryInfo(FirstEntType.FRIENDS, "3", "1");
    L21:
        Message r3 = Message.obtain();
        r3.what = com.yy.appbase.a.d.f;
        EnterParam r4 = EnterParam.obtain(r0, EnterParam.e.q);
        r4.joinChannel = true;
        r4.joinMemberFrom = "74";
        r4.entryInfo = r2;
        Long r13 = r12.getCreatorUid();
        if (r13 == null) goto L24;
        String r14 = r13.toString();
    L25:
        r4.setExtra("follow_uid", r14);
        r3.obj = r4;
        com.yy.framework.core.v.r().v(r3);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "square_channel_card_join_click").p("room_id", r0));
        return;
    L24:
        r14 = null;
        goto L25
    L8:
        if (r1 != 3) goto L10;
        r2 = new EntryInfo(FirstEntType.FRIENDS, "1", "1");
        goto L21
    L10:
        if (r1 != 8) goto L12;
        r2 = new EntryInfo(FirstEntType.FRIENDS, "4", "1");
        goto L21
    L12:
        if (r1 != 10) goto L14;
        r2 = new EntryInfo(FirstEntType.BIG_PROFILE_CARD, "3", "1");
        goto L21
    L14:
        if (r1 == 23) goto L16;
        r2 = new EntryInfo(FirstEntType.UNKNOWN, null, null, 6, null);
        goto L21
    L16:
        r2 = new EntryInfo(FirstEntType.FRIENDS, "2", "1");
        goto L21
    }

    public static final /* synthetic */ void s(FamilyInfoView r0, BasePostInfo r1) {
        r0.z(r1);
    }

    public static final /* synthetic */ void u(FamilyInfoView r0, BasePostInfo r1) {
        r0.A(r1);
    }

    private final void z(BasePostInfo r12) {
        String r0 = r12.getFamilyCid();
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        int r1 = getAttachPage();
        if (r1 != 2) goto L8;
        EntryInfo r2 = new EntryInfo(FirstEntType.FRIENDS, "3", "1");
    L27:
        EnterParam.b r3 = EnterParam.of(r0).Z(EnterParam.e.q).a0(r2).g0(false);
        Long r13 = r12.getCreatorUid();
        if (r13 == null) goto L30;
        String r14 = r13.toString();
    L31:
        EnterParam r15 = r3.o0("follow_uid", r14).V();
        Message r4 = Message.obtain();
        r4.what = com.yy.appbase.a.d.f;
        r4.obj = r15;
        com.yy.framework.core.v.r().v(r4);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "square_channel_card_click").p("room_id", r0));
        return;
    L30:
        r14 = null;
        goto L31
    L8:
        if (r1 != 3) goto L10;
        r2 = new EntryInfo(FirstEntType.FRIENDS, "1", "1");
        goto L27
    L10:
        if (r1 != 6) goto L12;
    L24:
        r2 = new EntryInfo(FirstEntType.FRIENDS, "6", "1");
        goto L27
    L12:
        if (r1 != 19) goto L14;
        r2 = new EntryInfo(FirstEntType.FRIENDS, "7", "1");
        goto L27
    L14:
        if (r1 == 21) goto L24;
        if (r1 == 23) goto L22;
        switch(r1) {
            case 8: goto L21;
            case 9: goto L20;
            case 10: goto L19;
            default: goto L18;
        };
    L18:
        r2 = new EntryInfo(FirstEntType.FRIENDS, null, null, 6, null);
        goto L27
    L19:
        r2 = new EntryInfo(FirstEntType.BIG_PROFILE_CARD, "3", "1");
        goto L27
    L20:
        r2 = new EntryInfo(FirstEntType.FRIENDS, "5", "1");
        goto L27
    L21:
        r2 = new EntryInfo(FirstEntType.FRIENDS, "4", "1");
        goto L27
    L22:
        r2 = new EntryInfo(FirstEntType.FRIENDS, "2", "1");
        goto L27
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView
    public void setData(@NotNull final BasePostInfo r15) {
        Intrinsics.checkNotNullParameter(r15, RemoteMessageConst.DATA);
        BasePostInfo.c r0 = r15.getFamilyGroupData();
        if (r0 != null) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l(this.b, "family cid: " + r15.getFamilyCid() + " , info: " + r0, new Object[0]);
        if (com.yy.hiyo.bbs.base.bean.sectioninfo.o.d(r15) == null) goto L10;
        RecycleImageView r1 = this.c;
        int r2 = R.drawable.bg_image_post_family;
    L8:
        r1.setImageResource(r2);
    L12:
        ImageListView.i(this.d, kotlin.collections.r.X0(r0.e()), null, 0, 6, null);
        this.f.setText(x0.l(R.string.tips_square_family_post, new Object[]{Long.valueOf(r0.b())}));
        com.yy.weight.extensions.k.k(this, 0, new AnonymousClass1(this, r15), 1, null);
        com.yy.weight.extensions.k.k(this.g, 0, new AnonymousClass2(this, r15), 1, null);
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "square_channel_card_show");
        String r16 = r15.getFamilyCid();
        if (r16 != null) goto L15;
        r16 = "";
    L15:
        com.yy.yylite.commonbase.hiido.i.O(r3.p("room_id", r16));
        return;
    L10:
        if (com.yy.hiyo.bbs.base.bean.sectioninfo.o.h(r15) == null) goto L12;
        r1 = this.c;
        r2 = R.drawable.bg_text_post_family;
        goto L8
    }
}
