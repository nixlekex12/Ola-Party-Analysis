package com.yy.im.module.room.refactor.viewmodel;

import android.text.method.LinkMovementMethod;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.im.chatim.IMContext;
import com.yy.im.module.room.holder.ChatBaseHolder;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PrivacyGuideHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final View binding;

    @NotNull
    private final TextView tvTips;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final r0 a(@NotNull IMContext r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new r0(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public PrivacyGuideHolder(@NotNull IMContext r2, @NotNull ViewGroup r3, @NotNull View r4, @NotNull TextView r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "parent");
        Intrinsics.checkNotNullParameter(r4, "binding");
        Intrinsics.checkNotNullParameter(r5, "tvTips");
        super(r4, r2);
        this.binding = r4;
        this.tvTips = r5;
        r5.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public /* synthetic */ PrivacyGuideHolder(IMContext r2, ViewGroup r3, View r4, TextView r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 4) == 0) goto L6;
        r4 = LayoutInflater.from(r2.getContext()).inflate(R.layout.im_item_privacy_link_app_guide_tips, r3, false);
        Intrinsics.checkNotNullExpressionValue(r4, "from(context.context)\n  …uide_tips, parent, false)");
    L6:
        if ((r6 & 8) == 0) goto L8;
        View r8 = r4.findViewById(R.id.tvTips);
        Intrinsics.checkNotNullExpressionValue(r8, "binding.findViewById(R.id.tvTips)");
        r5 = (TextView) r8;
    L8:
        this(r2, r3, r4, r5);
    }

    private final CharSequence spannableMsg() {
        String r1 = x0.k(R.string.im_no_link_hago_apps_on_tips);
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.MessageBody.MSG);
        int r0 = r1.length();
        int r3 = 0;
    L3:
        int r4 = -1;
        if (r3 >= r0) goto L12;
        if (r1.charAt(r3) != '{') goto L8;
        boolean r5 = true;
    L9:
        if (r5 == true) goto L10;
        r3 = r3 + 1;
        goto L3
    L10:
        int r2 = r3;
    L13:
        int r6 = r1.length();
        int r7 = 0;
    L14:
        if (r7 >= r6) goto L22;
        if (r1.charAt(r7) != '}') goto L18;
        boolean r8 = true;
    L19:
        if (r8 == true) goto L20;
        r7 = r7 + 1;
        goto L14
    L20:
        r4 = r7;
        goto L22
    L18:
        r8 = false;
    L22:
        int r9 = r4 - 1;
        IChainSpan r10 = ChainSpan.b.c(ChainSpan.h, null, 1, null).append(kotlin.text.h.J(kotlin.text.h.J(r1, "{", "", false, 4, null), "}", "", false, 4, null));
        TextAppearanceSpan r11 = com.yy.weight.span.f.d().e(12).c(-34816).b();
        Intrinsics.checkNotNullExpressionValue(r11, "of().size(12).color(0xffFF7800.toInt()).build()");
        return r10.i(r11, r2, r9).i(new ChainSpan.ClickSpan(true, -34816, AnonymousClass1.INSTANCE), r2, r9).l();
    L8:
        r5 = false;
        goto L9
    L12:
        r2 = -1;
        goto L13
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull com.yy.im.model.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.tvTips.setText(spannableMsg());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
