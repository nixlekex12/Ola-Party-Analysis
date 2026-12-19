package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.channel.base.bean.ShareLinkBean;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareLinkMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class s6 extends e<ShareLinkMsg> {

    @NotNull
    public static final a z = null;

    @NotNull
    private String s;

    @NotNull
    private String t;

    @NotNull
    private String u;

    @NotNull
    private final ColorDrawable v;
    private final TextView w;
    private final RecycleImageView x;
    private final RecycleImageView y;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        z = new a(null);
    }

    public s6(@NotNull View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, r3);
        this.s = "";
        this.t = "";
        this.u = "";
        this.v = new ColorDrawable(Color.rgb(238, 238, 238));
        this.w = (TextView) r2.findViewById(R.id.tv_share_link_title);
        RecycleImageView r4 = (RecycleImageView) r2.findViewById(R.id.img_play_btn);
        this.x = r4;
        RecycleImageView r5 = (RecycleImageView) r2.findViewById(R.id.img_share_link_thumb);
        this.y = r5;
        r5.setOnClickListener(new q6(this));
        r4.setOnClickListener(new r6(this));
    }

    public static /* synthetic */ void i0(s6 r0, View r1) {
        k0(r0, r1);
    }

    public static /* synthetic */ void j0(s6 r0, View r1) {
        l0(r0, r1);
    }

    private static final void k0(s6 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.n0();
    }

    private static final void l0(s6 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.n0();
    }

    private final void n0() {
        if (this.s.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L12;
        com.yy.hiyo.component.publicscreen.callback.e r1 = this.d;
        Object r3 = null;
        if (r1 == null) goto L10;
        r3 = r1.c("myRole", new Object[]{null});
    L10:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045757").p("function_id", "share_u_like_vedio_click").p("user_role", String.valueOf(r3)).p("link_detail", this.t).p("link_title", this.u));
        com.yy.framework.core.v.r().d(com.yy.appbase.a.d.p0, 0, 0, this.s + "&role=" + r3);
        return;
    L12:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        m0((ShareLinkMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    @NotNull
    protected View[] F() {
        View r1 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r1, "itemView");
        RecycleImageView r2 = this.y;
        Intrinsics.checkNotNullExpressionValue(r2, "imgThumb");
        return new View[]{r1, r2};
    }

    public void m0(@Nullable ShareLinkMsg r3, int r4) {
        super.A(r3, r4);
        if (r3 == null) goto L37;
        ShareLinkBean r5 = r3.getShareLinkInfo();
        String r0 = "";
        if (r5 == null) goto L8;
        String r6 = r5.getOpenLink();
        if (r6 == null) goto L8;
    L9:
        this.s = r6;
        ShareLinkBean r7 = r3.getShareLinkInfo();
        if (r7 == null) goto L13;
        String r8 = r7.getOriginUrl();
        if (r8 == null) goto L13;
    L14:
        this.t = r8;
        ShareLinkBean r9 = r3.getShareLinkInfo();
        if (r9 == null) goto L20;
        String r10 = r9.getTitle();
        if (r10 == null) goto L20;
        r0 = r10;
    L20:
        this.u = r0;
        TextView r11 = this.w;
        ShareLinkBean r1 = r3.getShareLinkInfo();
        String r2 = null;
        if (r1 == null) goto L23;
        String r12 = r1.getTitle();
    L24:
        r11.setText(r12);
        ShareLinkBean r13 = r3.getShareLinkInfo();
        if (r13 == null) goto L38;
        String r14 = r13.getThumb();
        if (r14 != null) goto L29;
        return;
    L29:
        if (r14.length() <= 0) goto L31;
        boolean r15 = true;
    L32:
        if (r15 == false) goto L34;
        r2 = r14;
    L34:
        if (r2 == null) goto L40;
        com.yy.base.imageloader.g.Q(this.y, r2);
        return;
    L40:
        return;
    L31:
        r15 = false;
        goto L32
    L38:
        return;
    L23:
        r12 = null;
    L13:
        r8 = "";
    L8:
        r6 = "";
        goto L9
    }
}
