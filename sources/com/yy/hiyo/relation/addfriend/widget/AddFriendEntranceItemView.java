package com.yy.hiyo.relation.addfriend.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.extension.c;
import com.yy.hiyo.relation.databinding.g;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class AddFriendEntranceItemView extends ConstraintLayout {
    private int a;

    @NotNull
    private final g b;

    @JvmOverloads
    public AddFriendEntranceItemView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public AddFriendEntranceItemView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        g r8 = g.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, ImN…TypeItemBinding::inflate)");
        this.b = r8;
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = g.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ AddFriendEntranceItemView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void setUiType(int r2) {
        if (r2 != 1) goto L5;
        this.b.d.setImageResource(R.drawable.ico_mail);
        YYTextView r3 = this.b.g;
        int r0 = R.string.contact_friends;
    L12:
        r3.setText(x0.k(r0));
        return;
    L5:
        if (r2 != 2) goto L7;
        this.b.d.setImageResource(R.drawable.ico_share_facebook);
        r3 = this.b.g;
        r0 = R.string.fb_friends;
        goto L12
    L7:
        if (r2 != 3) goto L14;
        this.b.d.setImageResource(R.drawable.ico_share_zalo);
        r3 = this.b.g;
        r0 = R.string.zalo_friend_text;
        goto L12
    }

    public final void setRedDotText(long r7) {
        YYTextView r0 = this.b.f;
        if (r7 >= 100) goto L5;
        String r1 = String.valueOf(r7);
    L7:
        if (r7 <= 0) goto L9;
        r0.setText(r1);
        YYTextView r2 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.redDotText");
        k.Y(r2);
    L10:
        ViewGroup.LayoutParams r8 = r0.getLayoutParams();
        if (r7 >= 10) goto L13;
        r8.width = w0.d(18.0f);
        ViewGroup.LayoutParams r9 = r0.getLayoutParams();
        r9.height = w0.d(18.0f);
        r0.setPadding(0, 0, 0, 0);
    L14:
        r0.requestLayout();
        return;
    L13:
        r8.width = -2;
        r0.getLayoutParams().height = -2;
        int r10 = w0.d(4.0f);
        int r11 = (int) (((double) r10) * 1.5d);
        r0.setPadding(r11, r10, r11, r10);
        goto L14
    L9:
        YYTextView r3 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.redDotText");
        k.E(r3);
        goto L10
    L5:
        r1 = "99+";
        goto L7
    }

    public final void setType(int r1) {
        this.a = r1;
        setUiType(r1);
    }
}
