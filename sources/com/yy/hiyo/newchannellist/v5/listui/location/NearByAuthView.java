package com.yy.hiyo.newchannellist.v5.listui.location;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.newchannellist.NewChannelListData;
import com.yy.hiyo.newchannellist.h;
import com.yy.hiyo.newchannellist.i0;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NearByAuthView extends YYRelativeLayout {

    @NotNull
    private final YYTextView a;

    @NotNull
    private final YYTextView b;

    @NotNull
    private final RoundImageView c;

    @NotNull
    private com.yy.base.event.kvo.helper.a d;

    @Nullable
    private Function0<Unit> f;

    @JvmOverloads
    public NearByAuthView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        this.d = new com.yy.base.event.kvo.helper.a(this);
        View.inflate(r3, R.layout.layout_channellist_v5_nearby_empty, this);
        View r5 = findViewById(R.id.lsne_logo);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.lsne_logo)");
        this.c = (RoundImageView) r5;
        View r6 = findViewById(R.id.lsne_open);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.lsne_open)");
        YYTextView r7 = (YYTextView) r6;
        this.b = r7;
        k.O(r7, 0.0f, 1, null);
        View r8 = findViewById(R.id.lsne_text2);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.lsne_text2)");
        this.a = (YYTextView) r8;
        setOnClickListener(new b());
        this.d.d(((h) ServiceManagerProxy.getService(h.class)).M());
    }

    public /* synthetic */ NearByAuthView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void S(i0 r0, NearByAuthView r1, View r2) {
        X(r0, r1, r2);
    }

    public static /* synthetic */ void T(View r0) {
        U(r0);
    }

    private static final void U(View r0) {
    }

    private final void V() {
        m.l("NearByAuthView", "hideAndRefresh", new Object[0]);
        Function0<Unit> r0 = this.f;
        if (r0 == null) goto L6;
        r0.invoke();
        return;
    }

    private final void W(final i0 r4) {
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        g.Q(this.c, r0.avatar);
        boolean r1 = r4.c();
        int r2 = R.string.tips_v5_tab_nearby_no_location_permission;
        if (r1 == true) goto L7;
    L4:
        YYTextView r3 = this.b;
        Intrinsics.e(r3);
        r3.setText(R.string.tips_v5_tab_nearby_action_open_location_permission);
        YYTextView r5 = this.a;
        Intrinsics.e(r5);
    L5:
        r5.setText(r2);
        YYTextView r6 = this.b;
        Intrinsics.e(r6);
        r6.setOnClickListener(new c(r4, this));
        return;
    L7:
        if (r4.d() == false) goto L4;
        YYTextView r7 = this.b;
        Intrinsics.e(r7);
        r7.setText(R.string.tips_v5_tab_nearby_action_cancel_hide_location);
        r5 = this.a;
        Intrinsics.e(r5);
        r2 = R.string.tips_v5_tab_nearby_hide_location;
        goto L5
    }

    private static final void X(i0 r0, NearByAuthView r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$status");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r0.d() == false) goto L5;
    L8:
        ((h) ServiceManagerProxy.getService(h.class)).rH();
        return;
    L5:
        if (r0.c() == false) goto L8;
        r1.V();
    }

    @KvoMethodAnnotation(name = "nearByStatus", sourceClass = NewChannelListData.class, thread = 1)
    private final void statusChanged(com.yy.base.event.kvo.b r2) {
        Object r3 = r2.o();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.newchannellist.V5NearByStatus");
        i0 r4 = (i0) r3;
        if (r4.e() == false) goto L5;
        W(r4);
        return;
    L5:
        V();
    }

    @Nullable
    public final Function0<Unit> getOnRefresh() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setOnRefresh(@Nullable Function0<Unit> r1) {
        this.f = r1;
    }
}
