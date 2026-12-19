package com.yy.hiyo.bbs.home.header;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.e0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class FollowHeaderView$itemDecoration$2 extends Lambda implements Function0<a> {
    public static final FollowHeaderView$itemDecoration$2 INSTANCE = null;

    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r5, @NotNull View r6, @NotNull RecyclerView r7, @NotNull RecyclerView.x r8) {
            Intrinsics.checkNotNullParameter(r5, "outRect");
            Intrinsics.checkNotNullParameter(r6, "view");
            Intrinsics.checkNotNullParameter(r7, "parent");
            Intrinsics.checkNotNullParameter(r8, "state");
            super.getItemOffsets(r5, r6, r7, r8);
            RecyclerView.a0 r9 = r7.findContainingViewHolder(r6);
            if (r9 == null) goto L5;
            int r10 = r9.getAdapterPosition();
        L6:
            RecyclerView.Adapter r11 = r7.getAdapter();
            boolean r12 = false;
            if (r11 == null) goto L9;
            int r13 = r11.getItemCount();
        L11:
            if (e0.i() == false) goto L21;
            if (r10 != 0) goto L15;
            r5.right = CommonExtensionsKt.d(12).intValue();
        L14:
            r5.left = CommonExtensionsKt.d(8).intValue();
            return;
        L15:
            if (1 <= r10) goto L17;
        L19:
            if (r12 == true) goto L14;
            return;
        L17:
            if (r10 >= (r13 - 1)) goto L19;
            r12 = true;
            goto L19
        L21:
            if (r10 != 0) goto L24;
            r5.left = CommonExtensionsKt.d(12).intValue();
        L23:
            r5.right = CommonExtensionsKt.d(8).intValue();
            return;
        L24:
            if (1 <= r10) goto L26;
        L28:
            if (r12 == true) goto L23;
            return;
        L26:
            if (r10 >= (r13 - 1)) goto L28;
            r12 = true;
            goto L28
        L9:
            r13 = 0;
            goto L11
        L5:
            r10 = -1;
            goto L6
        }
    }

    static {
        INSTANCE = new FollowHeaderView$itemDecoration$2();
    }

    FollowHeaderView$itemDecoration$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final a invoke() {
        return new a();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ a invoke() {
        return invoke();
    }
}
