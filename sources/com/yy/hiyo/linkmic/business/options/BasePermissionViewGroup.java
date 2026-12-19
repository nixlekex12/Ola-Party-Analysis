package com.yy.hiyo.linkmic.business.options;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.ToastUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class BasePermissionViewGroup extends YYFrameLayout {

    public static final class a implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ Function0<Unit> a;
        final /* synthetic */ BasePermissionViewGroup b;

        a(Function0<Unit> r1, BasePermissionViewGroup r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            ToastUtils.l(this.b.getContext(), R.string.tips_no_audio_permission);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            this.a.invoke();
        }
    }

    public static final class b implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ BasePermissionViewGroup a;
        final /* synthetic */ Function0<Unit> b;

        b(BasePermissionViewGroup r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            ToastUtils.l(this.a.getContext(), R.string.tips_no_video_permission);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            this.a.jc(this.b);
        }
    }

    public BasePermissionViewGroup(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
    }

    protected final boolean gc() {
        Context r0 = getContext();
        if ((r0 instanceof Activity) == false) goto L5;
        Activity r1 = (Activity) r0;
    L6:
        if (r1 != null) goto L8;
        return false;
    L8:
        return com.yy.appbase.permission.helper.e.z(r1);
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    protected final boolean hc() {
        Context r0 = getContext();
        if ((r0 instanceof Activity) == false) goto L5;
        Activity r1 = (Activity) r0;
    L6:
        if (r1 != null) goto L8;
        return false;
    L8:
        return com.yy.appbase.permission.helper.e.q(r1);
    L5:
        r1 = null;
        goto L6
    }

    protected final void jc(@NotNull Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        Context r0 = getContext();
        if ((r0 instanceof Activity) == false) goto L5;
        Activity r1 = (Activity) r0;
    L6:
        if (r1 == null) goto L9;
        com.yy.appbase.permission.helper.e.J(r1, new a(r3, this));
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    protected final void lc(@NotNull Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        Context r0 = getContext();
        if ((r0 instanceof Activity) == false) goto L5;
        Activity r1 = (Activity) r0;
    L6:
        if (r1 == null) goto L9;
        com.yy.appbase.permission.helper.e.D(r1, new b(this, r3));
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }
}
