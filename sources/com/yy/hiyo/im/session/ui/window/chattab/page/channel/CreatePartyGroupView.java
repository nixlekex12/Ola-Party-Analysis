package com.yy.hiyo.im.session.ui.window.chattab.page.channel;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class CreatePartyGroupView extends YYFrameLayout {
    private CreatePartyView a;
    private YYTextView b;

    public CreatePartyGroupView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public CreatePartyGroupView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        View r5 = View.inflate(r2, R.layout.im_channel_create_party_group_layout, this);
        View r6 = r5.findViewById(R.id.createPartyView);
        Intrinsics.checkNotNullExpressionValue(r6, "mView.findViewById(R.id.createPartyView)");
        this.a = (CreatePartyView) r6;
        View r7 = r5.findViewById(R.id.noCreatePartyView);
        Intrinsics.checkNotNullExpressionValue(r7, "mView.findViewById(R.id.noCreatePartyView)");
        this.b = (YYTextView) r7;
    }

    public final boolean gc() {
        CreatePartyView r0 = this.a;
        if (r0 != null) goto L6;
        Intrinsics.x("createPartyView");
        r0 = null;
    L6:
        if (r0.getVisibility() != 0) goto L8;
        return true;
    L8:
        return false;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hc(boolean r6) {
        YYTextView r4 = null;
        if (r6 == false) goto L12;
        CreatePartyView r7 = this.a;
        if (r7 != null) goto L7;
        Intrinsics.x("createPartyView");
        r7 = null;
    L7:
        r7.setVisibility(0);
        YYTextView r8 = this.b;
        if (r8 != null) goto L10;
        Intrinsics.x("noCreatePartyView");
    L11:
        r4.setVisibility(8);
        return;
    L10:
        r4 = r8;
        goto L11
    L12:
        CreatePartyView r9 = this.a;
        if (r9 != null) goto L15;
        Intrinsics.x("createPartyView");
        r9 = null;
    L15:
        r9.setVisibility(8);
        YYTextView r10 = this.b;
        if (r10 != null) goto L18;
        Intrinsics.x("noCreatePartyView");
    L19:
        r4.setVisibility(0);
        return;
    L18:
        r4 = r10;
        goto L19
    }

    public final void setClickCreateListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "l");
        CreatePartyView r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("createPartyView");
        r0 = null;
    L5:
        r0.setOnClickListener(r2);
    }
}
