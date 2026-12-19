package com.yy.hiyo.channel.component.invite.online;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class OnlineListWithInvite extends YYLinearLayout implements com.yy.hiyo.channel.component.invite.base.a {

    @NotNull
    private final View a;

    @Nullable
    private i b;

    @JvmOverloads
    public OnlineListWithInvite(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, null, 0, 6, null);
    }

    @JvmOverloads
    public OnlineListWithInvite(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public OnlineListWithInvite(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        setOrientation(1);
        View.inflate(r2, R.layout.layout_invite_item, this);
        View r5 = findViewById(R.id.inviteLayout);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById<View>(R.id.inviteLayout)");
        this.a = r5;
        r5.setVisibility(8);
    }

    public /* synthetic */ OnlineListWithInvite(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.component.invite.base.a
    @NotNull
    public View getPage() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.invite.base.a
    public void onHide() {
        i r0 = this.b;
        if (r0 == null) goto L6;
        r0.onHide();
        return;
    }

    @Override // com.yy.hiyo.channel.component.invite.base.a
    public void onShow() {
        i r0 = this.b;
        if (r0 == null) goto L6;
        r0.onShow();
        return;
    }

    public final void r(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "onlineView");
        addView(r2.getPage());
        this.b = r2;
    }

    public final void s(boolean r2) {
        View r0 = this.a;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public final void setInviteClickListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a.setOnClickListener(r2);
    }
}
