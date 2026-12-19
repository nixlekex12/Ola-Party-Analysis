package com.yy.hiyo.im.view;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.im.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends YYConstraintLayout {

    @NotNull
    private final Context d;
    private final boolean f;

    @Nullable
    private h g;

    @Nullable
    private a h;

    public interface a {
        void a(@Nullable String r1);
    }

    public c(@NotNull Context r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        super(r2);
        this.d = r2;
        this.f = r3;
        s3();
    }

    public static /* synthetic */ void r3(c r0, View r1) {
        t3(r0, r1);
    }

    private final void s3() {
        if (this.f == false) goto L5;
        Context r0 = getContext();
        int r1 = R.layout.view_im_msg_post_send;
    L6:
        View.inflate(r0, r1, this);
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        setOnClickListener(new b(this));
        return;
    L5:
        r0 = getContext();
        r1 = R.layout.view_im_msg_post_receive;
        goto L6
    }

    private static final void t3(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.h;
        if (r2 == null) goto L10;
        h r3 = r0.g;
        if (r3 == null) goto L7;
        String r4 = r3.f();
    L8:
        r2.a(r4);
        return;
    L7:
        r4 = null;
        goto L8
    }

    @NotNull
    public final Context getMContext() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@Nullable h r2) {
        this.g = r2;
        ((MiniPostView) findViewById(R.id.miniPostview)).setData(r2);
    }

    public final void setOnPostEventListener(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "l");
        this.h = r2;
    }
}
