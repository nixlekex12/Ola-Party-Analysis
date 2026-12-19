package com.yy.im.pushnotify;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.comnotify.Button;
import net.ihago.money.api.comnotify.OutSideMsg;
import net.ihago.money.api.comnotify.OutSideStyleNormal;
import net.ihago.money.api.comnotify.ResourceType;
import net.ihago.money.api.comnotify.RichTxt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class h extends f {

    @NotNull
    private final OutSideMsg o;

    @NotNull
    private final RecycleImageView p;

    @NotNull
    private final YYTextView q;

    @NotNull
    private final YYTextView r;

    @NotNull
    private final YYImageView s;

    @NotNull
    private final YYTextView t;

    @NotNull
    private final YYSvgaImageView u;

    @NotNull
    private final View v;

    public h(@NotNull Context r10, @NotNull OutSideMsg r11, @NotNull final MessageToastView.c r12) {
        Intrinsics.checkNotNullParameter(r10, "context");
        Intrinsics.checkNotNullParameter(r11, "info");
        Intrinsics.checkNotNullParameter(r12, "callback");
        super(r10);
        this.o = r11;
        LayoutInflater.from(r10).inflate(R.layout.layout_common_message_toast_view, this, true);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        View r0 = findViewById(R.id.llContainer);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.llContainer)");
        this.v = r0;
        View r1 = findViewById(R.id.leftIcon);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.leftIcon)");
        RecycleImageView r2 = (RecycleImageView) r1;
        this.p = r2;
        View r3 = findViewById(R.id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.tvTitle)");
        YYTextView r4 = (YYTextView) r3;
        this.q = r4;
        View r5 = findViewById(R.id.tvContent);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.tvContent)");
        YYTextView r6 = (YYTextView) r5;
        this.r = r6;
        View r7 = findViewById(R.id.bgJoin);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.bgJoin)");
        YYImageView r8 = (YYImageView) r7;
        this.s = r8;
        View r9 = findViewById(R.id.btnJoin);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.btnJoin)");
        YYTextView r13 = (YYTextView) r9;
        this.t = r13;
        View r14 = findViewById(R.id.svgaJoin);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.svgaJoin)");
        YYSvgaImageView r15 = (YYSvgaImageView) r14;
        this.u = r15;
        FontUtils.FontType r16 = FontUtils.FontType.ROBOTO_MEDIUM;
        FontUtils.d(r4, FontUtils.a(r10, r16));
        FontUtils.d(r13, FontUtils.a(r10, r16));
        r8.setOnClickListener(new g(r12, this));
        if (CommonExtensionsKt.k(r11.normal.title) == false) goto L5;
        r4.setText(r11.normal.title);
        r4.setVisibility(0);
        r6.setMaxLines(1);
    L7:
        if (CommonExtensionsKt.k(r11.normal.body) == false) goto L9;
        Yc(r6, "#0b0505");
        r6.setVisibility(0);
    L10:
        OutSideStyleNormal r17 = r11.normal;
        if (r17 == null) goto L15;
        Button r18 = r17.button;
        if (r18 == null) goto L15;
        String r19 = r18.btn_txt;
    L17:
        if (CommonExtensionsKt.k(r19) == false) goto L34;
        r13.setText(r11.normal.button.btn_txt);
        r13.setVisibility(0);
        r8.setVisibility(0);
        if (CommonExtensionsKt.k(r11.normal.button.btn_color) == false) goto L22;
        r8.setColorFilter(com.yy.base.utils.i.f(r11.normal.button.btn_color, -16777216));
    L22:
        if (CommonExtensionsKt.k(r11.normal.button.left_res.res_value) == false) goto L35;
        Integer r110 = r11.normal.button.left_res.res_type;
        int r20 = ResourceType.kResTypeJPG.getValue();
        if (r110 != null) goto L27;
    L28:
        Integer r111 = r11.normal.button.left_res.res_type;
        int r21 = ResourceType.kResTypeSVGA.getValue();
        if (r111 == null) goto L35;
        if (r111.intValue() != r21) goto L35;
    L33:
        r15.setVisibility(0);
        com.yy.framework.core.ui.svga.i.m(r15, r11.normal.button.left_res.res_value, true);
    L36:
        Integer r112 = r11.normal.left_res.res_type;
        int r113 = ResourceType.kResTypeJPG.getValue();
        if (r112 != null) goto L40;
        return;
    L40:
        if (r112.intValue() != r113) goto L43;
        com.yy.base.imageloader.g.R(r2, CommonExtensionsKt.C(r11.normal.left_res.res_value, 35, 0, false, 6, null), R.drawable.icon_avatar_default_male);
        return;
    L43:
        return;
    L27:
        if (r110.intValue() == r20) goto L33;
    L35:
        r15.setVisibility(8);
        goto L36
    L34:
        r13.setVisibility(8);
        r8.setVisibility(8);
    L15:
        r19 = null;
        goto L17
    L9:
        r6.setVisibility(8);
        goto L10
    L5:
        r4.setVisibility(8);
        r6.setMaxLines(2);
        goto L7
    }

    public static /* synthetic */ void Uc(MessageToastView.c r0, h r1, View r2) {
        Vc(r0, r1, r2);
    }

    private static final void Vc(MessageToastView.c r0, h r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        OutSideStyleNormal r3 = r1.o.normal;
        if (r3 == null) goto L7;
        Button r4 = r3.button;
        if (r4 == null) goto L7;
        String r5 = r4.jump_url;
    L8:
        if (r5 != null) goto L10;
        r5 = "";
    L10:
        r0.eF(r5);
        return;
    L7:
        r5 = null;
        goto L8
    }

    public final void Yc(@NotNull YYTextView r14, @NotNull String r15) {
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r15, "defaultColor");
        List<RichTxt> r0 = this.o.normal.rich_txts;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        r14.setText(this.o.normal.body);
    L11:
        SpannableStringBuilder r2 = new SpannableStringBuilder(this.o.normal.body);
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        Resources r4 = r14.getResources();
        Intrinsics.checkNotNullExpressionValue(r4, "content.resources");
        com.yy.weight.utils.f r11 = new com.yy.weight.utils.f(r3, r4);
        Iterator<RichTxt> r12 = this.o.normal.rich_txts.iterator();
    L13:
        if (r12.hasNext() == false) goto L36;
        RichTxt r5 = r12.next();
        Integer r6 = r5.value.res_type;
        int r7 = ResourceType.kResTypeTxt.getValue();
        if (r6 == null) goto L30;
        if (r6.intValue() != r7) goto L30;
        String r8 = r5.key;
        Intrinsics.checkNotNullExpressionValue(r8, "textHighLight.key");
        String r9 = r5.value.res_value;
        Intrinsics.checkNotNullExpressionValue(r9, "textHighLight.value.res_value");
        String r10 = r5.color;
        if (r10 != null) goto L22;
    L25:
        boolean r13 = true;
    L26:
        if (r13 == false) goto L28;
        String r16 = r15;
    L29:
        Intrinsics.checkNotNullExpressionValue(r16, "if (textHighLight.color.…      textHighLight.color");
        r11.r(r8, r9, r16, r2);
        goto L13
    L28:
        r16 = r5.color;
        goto L29
    L22:
        if (r10.length() == 0) goto L25;
        r13 = false;
    L30:
        Integer r17 = r5.value.res_type;
        int r18 = ResourceType.kResTypeJPG.getValue();
        if (r17 == null) goto L13;
        if (r17.intValue() != r18) goto L13;
        String r19 = r5.key;
        Intrinsics.checkNotNullExpressionValue(r19, "textHighLight.key");
        String r20 = r5.value.res_value;
        Intrinsics.checkNotNullExpressionValue(r20, "textHighLight.value.res_value");
        com.yy.weight.utils.f.n(r11, r19, r2, r20, r14, false, 16, null);
        goto L13
    L36:
        r14.setText(r2);
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.yy.im.pushnotify.f
    @NotNull
    public View getContentLayout() {
        return this.v;
    }

    @NotNull
    public final OutSideMsg getInfo() {
        return this.o;
    }

    @Override // com.yy.im.pushnotify.f, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.im.pushnotify.f
    public void uc() {
    }

    @Override // com.yy.im.pushnotify.f
    public void wc() {
        this.v.setVisibility(0);
        super.wc();
    }
}
