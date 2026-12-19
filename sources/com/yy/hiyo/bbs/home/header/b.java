package com.yy.hiyo.bbs.home.header;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
public final class b extends YYLinearLayout {

    @NotNull
    private final YYTextView a;

    @NotNull
    private EmptyType b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[EmptyType.values().length];
            r0[EmptyType.NO_FOLLOW.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[EmptyType.NO_POST.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[EmptyType.NONE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public b(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.b = EmptyType.NONE;
        r();
        View r3 = findViewById(R.id.tip_tv);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.tip_tv)");
        this.a = (YYTextView) r3;
    }

    private final void r() {
        setOrientation(1);
        setGravity(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        View.inflate(getContext(), R.layout.view_bbs_follow_empty, this);
    }

    @NotNull
    public final EmptyType getType() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setType(@NotNull EmptyType r4) {
        Intrinsics.checkNotNullParameter(r4, "value");
        YYTextView r0 = this.a;
        int r1 = a.a[r4.ordinal()];
        if (r1 != 1) goto L5;
        int r2 = R.string.tips_home_discover_follow_no_follow;
    L13:
        String r3 = x0.k(r2);
    L14:
        r0.setText(r3);
        this.b = r4;
        return;
    L5:
        if (r1 != 2) goto L7;
        r2 = R.string.tips_home_discover_follow_no_content;
        goto L13
    L7:
        if (r1 != 3) goto L10;
        r3 = "";
        goto L14
    L10:
        throw new NoWhenBranchMatchedException();
    }
}
