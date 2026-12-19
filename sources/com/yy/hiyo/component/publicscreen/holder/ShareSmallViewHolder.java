package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareSmallCardMsg;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ShareSmallViewHolder extends e<ShareSmallCardMsg> {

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

    public ShareSmallViewHolder(@NotNull final View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, r3);
        this.s = kotlin.k.b(new ShareSmallViewHolder$tvTitle$2(r2));
        this.t = kotlin.k.b(new ShareSmallViewHolder$ivEnter$2(r2));
        this.u = kotlin.k.b(new ShareSmallViewHolder$rcivAvatar$2(r2));
        this.v = kotlin.k.b(new ShareSmallViewHolder$civAvatar$2(r2));
        this.w = kotlin.k.b(new ShareSmallViewHolder$tvSubtitle$2(r2));
        this.x = kotlin.k.b(new ShareSmallViewHolder$tvDescription$2(r2));
        this.y = kotlin.k.b(new ShareSmallViewHolder$civSmallAvatar$2(r2));
        r2.setOnClickListener(new t6(this));
    }

    private final CircleImageView getCivAvatar() {
        return (CircleImageView) this.v.getValue();
    }

    private final CircleImageView getCivSmallAvatar() {
        return (CircleImageView) this.y.getValue();
    }

    private final RoundConerImageView getRcivAvatar() {
        return (RoundConerImageView) this.u.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getShareSource() {
        long r0 = com.yy.base.utils.p1.P(((ShareSmallCardMsg) E()).getId());
        if (r0 >= 10000) goto L6;
        return "5";
    L6:
        if (((ShareSmallCardMsg) E()).getFrom() != r0) goto L8;
        return "7";
    L8:
        return "6";
    }

    private final YYTextView getTvDescription() {
        return (YYTextView) this.x.getValue();
    }

    private final YYTextView getTvSubtitle() {
        return (YYTextView) this.w.getValue();
    }

    private final YYTextView getTvTitle() {
        return (YYTextView) this.s.getValue();
    }

    public static /* synthetic */ void i0(ShareSmallViewHolder r0, View r1) {
        j0(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void j0(ShareSmallViewHolder r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ShareSmallCardMsg r2 = (ShareSmallCardMsg) r0.E();
        if (r2 == null) goto L6;
        r0.k0(r2);
        r0.l0(r2);
        return;
    }

    private final void k0(ShareSmallCardMsg r3) {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.P;
        r0.obj = r3;
        com.yy.hiyo.component.publicscreen.callback.e r4 = this.d;
        if (r4 == null) goto L6;
        r4.b(r0);
        return;
    }

    private final void l0(ShareSmallCardMsg r6) {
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

    private final void m0(ShareSmallCardMsg r6) {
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
        n0((ShareSmallCardMsg) r1);
    }

    public void n0(@Nullable ShareSmallCardMsg r5) {
        super.P(r5);
        if (r5 == null) goto L21;
        getTvSubtitle().setText(r5.getSubTitle());
        getTvTitle().setText(r5.getTitle());
        getTvDescription().setText(r5.getContent());
        if (r5.getImgUrl().length() <= 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == true) goto L10;
        CircleImageView r1 = getCivAvatar();
        Intrinsics.checkNotNullExpressionValue(r1, "civAvatar");
        com.yy.weight.extensions.k.E(r1);
        RoundConerImageView r2 = getRcivAvatar();
        Intrinsics.checkNotNullExpressionValue(r2, "rcivAvatar");
        com.yy.weight.extensions.k.E(r2);
    L16:
        if (CommonExtensionsKt.k(r5.getSmallImageUrl()) == false) goto L18;
        getCivSmallAvatar().setVisibility(0);
        com.yy.base.imageloader.g.R(getCivSmallAvatar(), r5.getSmallImageUrl(), R.drawable.icon_avatar_default_male);
    L19:
        m0(r5);
        return;
    L18:
        getCivSmallAvatar().setVisibility(8);
        goto L19
    L10:
        if (r5.isShowCircleIcon() == false) goto L12;
        getCivAvatar().setVisibility(0);
        getRcivAvatar().setVisibility(4);
        ImageView r3 = getCivAvatar();
    L13:
        com.yy.base.imageloader.g.R(r3, r5.getImgUrl(), R.drawable.icon_default_photo);
        goto L16
    L12:
        getCivAvatar().setVisibility(4);
        getRcivAvatar().setVisibility(0);
        r3 = getRcivAvatar();
        goto L13
    L7:
        r0 = false;
        goto L8
    }
}
