package com.yy.hiyo.component.publicscreen.holder;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.cbase.publicscreen.msg.RevenueBodyMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.comnotify.ResourceType;
import net.ihago.money.api.roommsg.Button;
import net.ihago.money.api.roommsg.RichTxt;
import net.ihago.money.api.roommsg.RoomMsgStyleBody;
import net.ihago.money.api.roommsg.ShapeType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class r5 extends d<RevenueBodyMsg> {

    @NotNull
    private final YYThemeTextView r;

    @NotNull
    private final YYThemeTextView s;

    @NotNull
    private final com.yy.weight.utils.f t;

    public r5(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "itemView");
        super(r5, false);
        View r6 = this.itemView.findViewById(R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.tv_content)");
        this.r = (YYThemeTextView) r6;
        View r7 = this.itemView.findViewById(R.id.tv_btn_check);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.tv_btn_check)");
        YYThemeTextView r8 = (YYThemeTextView) r7;
        this.s = r8;
        Context r1 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.context");
        Resources r2 = this.itemView.getResources();
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.resources");
        com.yy.weight.utils.f r0 = new com.yy.weight.utils.f(r1, r2);
        r0.u(com.yy.base.utils.w0.d(25));
        this.t = r0;
        r8.setOnClickListener(new q5(this));
    }

    public static /* synthetic */ void e0(r5 r0, View r1) {
        f0(r0, r1);
    }

    private static final void f0(r5 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        RevenueBodyMsg r2 = r0.E();
        if (r2 == null) goto L14;
        RoomMsgStyleBody r3 = r2.getMsgStyleBody();
        if (r3 == null) goto L15;
        Button r4 = r3.button;
        if (r4 == null) goto L16;
        String r5 = r4.jump_url;
        if (r5 == null) goto L17;
        com.yy.appbase.service.i0 r6 = (com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class);
        if (r6 == null) goto L18;
        r6.nO(r5);
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    L15:
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        g0((RevenueBodyMsg) r1, r2);
    }

    public void g0(@Nullable RevenueBodyMsg r9, int r10) {
        super.A(r9, r10);
        YYThemeTextView r11 = this.s;
        RevenueBodyMsg r0 = E();
        String r1 = null;
        if (r0 == null) goto L9;
        RoomMsgStyleBody r2 = r0.getMsgStyleBody();
        if (r2 == null) goto L9;
        Button r3 = r2.button;
        if (r3 == null) goto L9;
        String r4 = r3.btn_txt;
    L10:
        r11.setText(r4);
        if (r9 == null) goto L15;
        RoomMsgStyleBody r5 = r9.getMsgStyleBody();
        if (r5 == null) goto L15;
        r1 = r5.body;
    L15:
        SpannableStringBuilder r12 = new SpannableStringBuilder(r1);
        if (r9 == null) goto L51;
        RoomMsgStyleBody r13 = r9.getMsgStyleBody();
        if (r13 == null) goto L51;
        List<RichTxt> r14 = r13.rich_txts;
        if (r14 == null) goto L51;
        Iterator<T> r15 = r14.iterator();
    L23:
        if (r15.hasNext() == false) goto L51;
        RichTxt r6 = (RichTxt) r15.next();
        Integer r7 = r6.value.res_type;
        int r8 = ResourceType.kResTypeTxt.getValue();
        boolean r16 = false;
        if (r7 == null) goto L38;
        if (r7.intValue() != r8) goto L38;
        com.yy.weight.utils.f r17 = this.t;
        String r18 = r6.key;
        Intrinsics.checkNotNullExpressionValue(r18, "textHighLight.key");
        String r19 = r6.value.res_value;
        Intrinsics.checkNotNullExpressionValue(r19, "textHighLight.value.res_value");
        String r20 = r6.color;
        if (r20 != null) goto L32;
    L33:
        r16 = true;
    L34:
        if (r16 == false) goto L36;
        String r21 = "#ffffff";
    L37:
        Intrinsics.checkNotNullExpressionValue(r21, "if (textHighLight.color.…      textHighLight.color");
        r17.r(r18, r19, r21, r12);
        goto L23
    L36:
        r21 = r6.color;
        goto L37
    L32:
        if (r20.length() != 0) goto L34;
    L38:
        Integer r22 = r6.value.res_type;
        int r23 = ResourceType.kResTypeJPG.getValue();
        if (r22 == null) goto L23;
        if (r22.intValue() != r23) goto L23;
        com.yy.weight.utils.f r24 = this.t;
        String r25 = r6.key;
        Intrinsics.checkNotNullExpressionValue(r25, "textHighLight.key");
        String r26 = r6.value.res_value;
        Intrinsics.checkNotNullExpressionValue(r26, "textHighLight.value.res_value");
        YYThemeTextView r27 = this.r;
        Integer r28 = r6.shape_type;
        int r29 = ShapeType.kShapeTypeCircular.getValue();
        if (r28 != null) goto L47;
    L49:
        boolean r30 = false;
    L50:
        r24.m(r25, r12, r26, r27, r30);
        goto L23
    L47:
        if (r28.intValue() != r29) goto L49;
        r30 = true;
    L51:
        this.r.setText(r12);
        return;
    L9:
        r4 = null;
        goto L10
    }
}
