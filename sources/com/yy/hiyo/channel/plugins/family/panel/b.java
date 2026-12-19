package com.yy.hiyo.channel.plugins.family.panel;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import biz.CInfo;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.bean.q1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.plugins.family.base.c;
import com.yy.hiyo.channel.plugins.family.base.component.FamilyBadgeView;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b extends YYConstraintLayout {

    @NotNull
    private final e0 d;

    @NotNull
    private final c f;

    @NotNull
    private final com.yy.hiyo.channel.plugins.family.databinding.b g;

    @Nullable
    private DefaultWindow h;

    @Nullable
    private l i;

    public static final class a implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@NotNull String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            b.t3(this.a).i.setText(r2);
        }
    }

    public b(@NotNull e0 r4, @NotNull c r5, @NotNull Context r6) {
        Intrinsics.checkNotNullParameter(r4, "curChannel");
        Intrinsics.checkNotNullParameter(r5, "familyInfo");
        Intrinsics.checkNotNullParameter(r6, "context");
        super(r6);
        this.d = r4;
        this.f = r5;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.family.databinding.b r9 = com.yy.hiyo.channel.plugins.family.databinding.b.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Dia…reFamilyBinding::inflate)");
        this.g = r9;
        setBackgroundResource(R.drawable.bg_dialog_share_family);
        int r10 = w0.d(15);
        setPadding(r10, r10, r10, r10);
        r9.b.setOnClickListener(new com.yy.hiyo.channel.plugins.family.panel.a(this));
        YYTextView r11 = r9.h;
        CInfo r12 = this.f.a();
        if (r12 == null) goto L10;
        String r13 = r12.name;
    L11:
        r11.setText(r13);
        YYTextView r14 = r9.k;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.memberInfo");
        k.H(r14);
        YYTextView r15 = r9.k;
        StringBuilder r16 = new StringBuilder();
        r16.append(this.f.k());
        r16.append('/');
        r16.append(this.f.g());
        r15.setText(r16.toString());
        RoundedImageView r17 = r9.g;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.familyCover");
        String r18 = this.f.c();
        float r1 = 70;
        HgImageLoader.t(r17).l(r18).y(w0.d(r1), w0.d(r1)).m();
        n r19 = (n) ServiceManagerProxy.getService(n.class);
        Integer r20 = this.f.a().first_type;
        Intrinsics.checkNotNullExpressionValue(r20, "familyInfo.cInfo.first_type");
        int r21 = r20.intValue();
        Integer r2 = this.f.a().second_type;
        Intrinsics.checkNotNullExpressionValue(r2, "familyInfo.cInfo.second_type");
        r19.i6(r21, r2.intValue(), new a(this));
        r9.d.setSource("7");
        FamilyBadgeView r22 = r9.d;
        Intrinsics.checkNotNullExpressionValue(r22, "binding.familyBadge");
        FamilyBadgeView.k(r22, this.f, false, 2, null);
        return;
    L10:
        r13 = null;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r23 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r23, "from(context)");
        r9 = com.yy.hiyo.channel.plugins.family.databinding.b.b(r23, this);
        goto L7
    }

    public static /* synthetic */ void r3(b r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(b r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        CInfo r5 = r3.f.a();
        if (r5 == null) goto L9;
        String r6 = r5.cid;
        if (r6 == null) goto L9;
        q1 r0 = new q1(r6);
        r0.q(1);
        v0 r1 = r3.d.u3();
        if (r1 == null) goto L9;
        r1.C8(r0, r3.d.e(), true);
    L9:
        DefaultWindow r7 = r3.h;
        if (r7 == null) goto L15;
        com.yy.framework.core.ui.e0 r8 = r7.getPanelLayer();
        if (r8 == null) goto L16;
        r8.jc(r3.i, false);
        return;
    L16:
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.family.databinding.b t3(b r0) {
        return r0.g;
    }

    @NotNull
    public final e0 getCurChannel() {
        return this.d;
    }

    @NotNull
    public final c getFamilyInfo() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void x(@NotNull DefaultWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "window");
        this.h = r4;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        if (this.i != null) goto L5;
        l r1 = new l(getContext());
        r1.setShowAnim(r1.createBottomShowAnimation());
        r1.setHideAnim(r1.createBottomHideAnimation());
        this.i = r1;
    L5:
        l r2 = this.i;
        if (r2 == null) goto L8;
        r2.setContent(this, r0);
    L8:
        com.yy.framework.core.ui.e0 r5 = r4.getPanelLayer();
        if (r5 == null) goto L12;
        r5.xc(this.i, true);
        return;
    }
}
