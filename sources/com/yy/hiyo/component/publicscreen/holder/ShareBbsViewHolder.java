package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareBbsCardMsg;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ShareBbsViewHolder extends e<ShareBbsCardMsg> {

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

    @NotNull
    private final kotlin.j F;

    @NotNull
    private final androidx.constraintlayout.widget.b G;

    @NotNull
    private final kotlin.j s;

    @NotNull
    private final kotlin.j t;

    @NotNull
    private final kotlin.j u;

    @NotNull
    private final kotlin.j v;

    @NotNull
    private final kotlin.j w;

    @NotNull
    private final kotlin.j x;

    @NotNull
    private final kotlin.j y;

    @NotNull
    private final kotlin.j z;

    public ShareBbsViewHolder(@NotNull final View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, r3);
        this.s = kotlin.k.b(new ShareBbsViewHolder$tvTitle$2(r2));
        this.t = kotlin.k.b(new ShareBbsViewHolder$ivEnter$2(r2));
        this.u = kotlin.k.b(new ShareBbsViewHolder$rcivAvatar$2(r2));
        this.v = kotlin.k.b(new ShareBbsViewHolder$civAvatar$2(r2));
        this.w = kotlin.k.b(new ShareBbsViewHolder$tvTime$2(r2));
        this.x = kotlin.k.b(new ShareBbsViewHolder$tvDescription$2(r2));
        this.y = kotlin.k.b(new ShareBbsViewHolder$tvContent$2(r2));
        this.z = kotlin.k.b(new ShareBbsViewHolder$contentLayout$2(r2));
        this.A = kotlin.k.b(new ShareBbsViewHolder$avatar1$2(r2));
        this.B = kotlin.k.b(new ShareBbsViewHolder$avatar2$2(r2));
        this.C = kotlin.k.b(new ShareBbsViewHolder$avatar3$2(r2));
        this.D = kotlin.k.b(new ShareBbsViewHolder$tvCount$2(r2));
        this.E = kotlin.k.b(new ShareBbsViewHolder$bottomView$2(r2));
        this.F = kotlin.k.b(new ShareBbsViewHolder$gradientView$2(r2));
        this.G = new androidx.constraintlayout.widget.b();
        r2.setOnClickListener(new c6(this));
    }

    private final CircleImageView getAvatar1() {
        return (CircleImageView) this.A.getValue();
    }

    private final CircleImageView getAvatar2() {
        return (CircleImageView) this.B.getValue();
    }

    private final CircleImageView getAvatar3() {
        return (CircleImageView) this.C.getValue();
    }

    private final YYView getBottomView() {
        return (YYView) this.E.getValue();
    }

    private final CircleImageView getCivAvatar() {
        return (CircleImageView) this.v.getValue();
    }

    private final ConstraintLayout getContentLayout() {
        return (ConstraintLayout) this.z.getValue();
    }

    private final YYView getGradientView() {
        return (YYView) this.F.getValue();
    }

    private final RoundConerImageView getRcivAvatar() {
        return (RoundConerImageView) this.u.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getShareSource() {
        long r0 = com.yy.base.utils.p1.P(((ShareBbsCardMsg) E()).getId());
        if (r0 >= 10000) goto L6;
        return "5";
    L6:
        if (((ShareBbsCardMsg) E()).getFrom() != r0) goto L8;
        return "7";
    L8:
        return "6";
    }

    private final YYTextView getTvContent() {
        return (YYTextView) this.y.getValue();
    }

    private final YYTextView getTvCount() {
        return (YYTextView) this.D.getValue();
    }

    private final YYTextView getTvDescription() {
        return (YYTextView) this.x.getValue();
    }

    private final YYTextView getTvTitle() {
        return (YYTextView) this.s.getValue();
    }

    public static /* synthetic */ void i0(ShareBbsViewHolder r0, View r1) {
        j0(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void j0(ShareBbsViewHolder r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ShareBbsCardMsg r2 = (ShareBbsCardMsg) r0.E();
        if (r2 == null) goto L6;
        r0.k0(r2);
        r0.l0(r2);
        return;
    }

    private final void k0(ShareBbsCardMsg r3) {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.R;
        r0.obj = r3;
        com.yy.hiyo.component.publicscreen.callback.e r4 = this.d;
        if (r4 == null) goto L6;
        r4.b(r0);
        return;
    }

    private final void l0(ShareBbsCardMsg r6) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_link_click").p("share_content_type", "2");
        String r2 = r6.getType();
        switch(r2.hashCode()) {
            case -1530663951: goto L16;
            case -386266821: goto L12;
            case 138064630: goto L9;
            case 818848229: goto L6;
            default: goto L19;
        };
    L19:
        String r7 = r6.getId();
    L20:
        com.yy.yylite.commonbase.hiido.a r8 = r0.p("share_content_id", r7);
    L21:
        com.yy.yylite.commonbase.hiido.i.O(r8);
        return;
    L6:
        if (r2.equals("video_list_host") == false) goto L19;
    L14:
        r8 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "video_aggregation_ landing_click").p("originators_uid", r6.getId()).p("share_source", getShareSource());
        goto L21
    L9:
        if (r2.equals("voice_channel") == false) goto L19;
    L18:
        r0 = r0.p("room_id", r6.getId());
        r7 = r6.getPluginId();
        goto L20
    L12:
        if (r2.equals("video_list_guest") == true) goto L14;
    L16:
        if (r2.equals("text_channel") == true) goto L18;
        goto L18
    }

    private final void m0(ShareBbsCardMsg r6) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_link_show").p("share_content_type", "2");
        String r2 = r6.getType();
        switch(r2.hashCode()) {
            case -1530663951: goto L16;
            case -386266821: goto L12;
            case 138064630: goto L9;
            case 818848229: goto L6;
            default: goto L19;
        };
    L19:
        String r7 = r6.getId();
    L20:
        com.yy.yylite.commonbase.hiido.a r8 = r0.p("share_content_id", r7);
    L21:
        com.yy.yylite.commonbase.hiido.i.O(r8);
        return;
    L6:
        if (r2.equals("video_list_host") == false) goto L19;
    L14:
        r8 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "video_aggregation_land_show").p("originators_uid", r6.getId()).p("share_source", getShareSource());
        goto L21
    L9:
        if (r2.equals("voice_channel") == false) goto L19;
    L18:
        r0 = r0.p("room_id", r6.getId());
        r7 = r6.getPluginId();
        goto L20
    L12:
        if (r2.equals("video_list_guest") == true) goto L14;
    L16:
        if (r2.equals("text_channel") == true) goto L18;
        goto L18
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    @NotNull
    protected View[] F() {
        View r1 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r1, "itemView");
        return new View[]{r1};
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        n0((ShareBbsCardMsg) r1);
    }

    public void n0(@Nullable ShareBbsCardMsg r14) {
        super.P(r14);
        if (r14 == null) goto L48;
        getTvTitle().setText(r14.getTitle());
        YYTextView r0 = getTvDescription();
        Intrinsics.checkNotNullExpressionValue(r0, "tvDescription");
        com.yy.weight.extensions.k.E(r0);
        if (CommonExtensionsKt.k(r14.getContent()) == false) goto L8;
        YYTextView r1 = getTvDescription();
        Intrinsics.checkNotNullExpressionValue(r1, "tvDescription");
        com.yy.weight.extensions.k.Y(r1);
        getTvDescription().setText(r14.getContent());
    L8:
        if (CommonExtensionsKt.k(r14.getImgUrl()) == true) goto L10;
        RoundConerImageView r2 = getRcivAvatar();
        Intrinsics.checkNotNullExpressionValue(r2, "rcivAvatar");
        com.yy.weight.extensions.k.E(r2);
        getRcivAvatar().requestLayout();
        if (r14.getSource() != 7) goto L17;
        getRcivAvatar().setVisibility(0);
        com.yy.base.imageloader.g.R(getRcivAvatar(), r14.getImgUrl(), R.drawable.icon_default_photo);
    L22:
        getTvCount().setVisibility(8);
        getBottomView().setVisibility(8);
        if (CommonExtensionsKt.k(r14.getSmallImageUrl()) == false) goto L25;
        getCivAvatar().setVisibility(0);
        com.yy.base.imageloader.g.R(getCivAvatar(), r14.getSmallImageUrl() + com.yy.base.utils.x1.r(), R.drawable.icon_avatar_default_male);
    L27:
        if (r14.getSource() != 7) goto L45;
        getGradientView().setVisibility(0);
        if (CommonExtensionsKt.k(r14.getReverse()) == false) goto L31;
        getTvCount().setVisibility(0);
        getTvCount().setText(r14.getReverse());
    L33:
        if (CommonExtensionsKt.k(r14.getExtra()) == false) goto L46;
        List r3 = kotlin.text.h.J0(r14.getExtra(), new String[]{",,"}, false, 0, 6, null);
        if (r3.size() != 1) goto L40;
        CircleImageView r4 = getAvatar1();
        StringBuilder r5 = new StringBuilder();
        Object r6 = r3.get(0);
    L37:
        r5.append((String) r6);
        r5.append(com.yy.base.utils.x1.r());
        String r7 = r5.toString();
    L38:
        com.yy.base.imageloader.g.Q(r4, r7);
        goto L46
    L40:
        if (r3.size() != 2) goto L43;
        com.yy.base.imageloader.g.Q(getAvatar1(), ((String) r3.get(0)) + com.yy.base.utils.x1.r());
        r4 = getAvatar2();
        r7 = ((String) r3.get(1)) + com.yy.base.utils.x1.r();
        goto L38
    L43:
        if (r3.size() <= 2) goto L46;
        com.yy.base.imageloader.g.Q(getAvatar1(), ((String) r3.get(0)) + com.yy.base.utils.x1.r());
        com.yy.base.imageloader.g.Q(getAvatar2(), ((String) r3.get(1)) + com.yy.base.utils.x1.r());
        r4 = getAvatar3();
        r5 = new StringBuilder();
        r6 = r3.get(2);
    L46:
        m0(r14);
        return;
    L31:
        getTvCount().setVisibility(8);
        goto L33
    L45:
        getGradientView().setVisibility(8);
        goto L46
    L25:
        getCivAvatar().setVisibility(8);
        getBottomView().setVisibility(0);
        goto L27
    L17:
        if (CommonExtensionsKt.k(r14.getSubTitle()) == false) goto L20;
        getTvContent().setVisibility(0);
        getTvContent().setText(r14.getSubTitle());
        this.G.l(getContentLayout());
        androidx.constraintlayout.widget.b r8 = this.G;
        int r9 = getCivAvatar().getId();
        View r10 = getTvContent();
    L19:
        r8.n(r9, 3, r10.getId(), 4);
        this.G.d(getContentLayout());
        goto L22
    L20:
        getTvContent().setVisibility(8);
        goto L22
    L10:
        if (r14.isShowCircleIcon() == false) goto L12;
        getRcivAvatar().setVisibility(4);
        ImageView r11 = getCivAvatar();
    L13:
        com.yy.base.imageloader.g.R(r11, r14.getImgUrl(), R.drawable.icon_default_photo);
        this.G.l(getContentLayout());
        r8 = this.G;
        r9 = getCivAvatar().getId();
        r10 = getRcivAvatar();
        goto L19
    L12:
        getRcivAvatar().setVisibility(0);
        r11 = getRcivAvatar();
        goto L13
    }
}
