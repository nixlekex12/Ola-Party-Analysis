package com.yy.hiyo.user.profile;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class m1 extends RecyclerView.a0 {

    @Nullable
    private YYTextView b;

    public m1(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2);
        this.b = (YYTextView) r2.findViewById(R.id.tv_title);
    }

    public final void s(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "p1");
        YYTextView r0 = this.b;
        if (r0 == null) goto L7;
        r0.setText(r2.a());
        return;
    }
}
