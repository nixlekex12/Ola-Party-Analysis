package com.yy.hiyo.relation.addfriend.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.e0;
import com.yy.hiyo.relation.base.addfriend.b;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class AddFriendEntranceView extends YYLinearLayout {

    @Nullable
    private com.yy.hiyo.relation.addfriend.callback.a a;

    @Nullable
    private AddFriendEntranceItemView b;

    @Nullable
    private AddFriendEntranceItemView c;

    @Nullable
    private AddFriendEntranceItemView d;

    @JvmOverloads
    public AddFriendEntranceView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public AddFriendEntranceView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        setOrientation(1);
        z();
    }

    public /* synthetic */ AddFriendEntranceView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void r(AddFriendEntranceView r0, int r1, View r2) {
        u(r0, r1, r2);
    }

    private final AddFriendEntranceItemView s(final int r8) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        AddFriendEntranceItemView r6 = new AddFriendEntranceItemView(r1, null, 0, 6, null);
        r6.setOnClickListener(new a(this, r8));
        r6.setType(r8);
        return r6;
    }

    private static final void u(AddFriendEntranceView r0, int r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.relation.addfriend.callback.a r3 = r0.a;
        if (r3 == null) goto L6;
        r3.a(r1);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setAddFriendEntranceCallback(@NotNull com.yy.hiyo.relation.addfriend.callback.a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    public final void setFriendRedPoint(@NotNull b r4) {
        Intrinsics.checkNotNullParameter(r4, "bean");
        AddFriendEntranceItemView r0 = this.b;
        if (r0 == null) goto L5;
        r0.setRedDotText(r4.c());
    L5:
        AddFriendEntranceItemView r1 = this.c;
        if (r1 == null) goto L8;
        r1.setRedDotText(r4.b());
    L8:
        AddFriendEntranceItemView r2 = this.d;
        if (r2 == null) goto L12;
        r2.setRedDotText(r4.d());
        return;
    }

    public final void z() {
        if (com.yy.appbase.account.b.o() != 2) goto L8;
        this.b = s(1);
        this.c = s(2);
    L5:
        addView(this.b);
        AddFriendEntranceItemView r0 = this.c;
    L6:
        addView(r0);
        return;
    L8:
        if (com.yy.appbase.account.b.o() != 1) goto L11;
        this.b = s(1);
        AddFriendEntranceItemView r1 = s(2);
        this.c = r1;
        addView(r1);
        r0 = this.b;
        goto L6
    L11:
        if (com.yy.appbase.account.b.o() != 7) goto L13;
        this.d = s(3);
        this.b = s(1);
        this.c = s(2);
        addView(this.d);
        goto L5
    L13:
        this.b = s(1);
        this.c = s(2);
        addView(this.b);
        addView(this.c);
        if (e0.k() == false) goto L17;
        r0 = s(3);
        this.d = r0;
        goto L6
    }
}
