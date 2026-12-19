package com.yy.hiyo.user.profile.family;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.user.profile.base.BaseProfileModuleView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class FamilyModuleView extends BaseProfileModuleView {

    @Nullable
    private View c;

    @Nullable
    private String d;

    public FamilyModuleView(@NotNull Context r7, @Nullable AttributeSet r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7, r8);
        String r9 = x0.k(R.string.profile_family_title);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.profile_family_title)");
        setTitle(r9);
        k.k(this, 0, new AnonymousClass1(this), 1, null);
    }

    public static final /* synthetic */ void A(FamilyModuleView r0) {
        r0.B();
    }

    private final void B() {
        View r0 = this.c;
        if (r0 == null) goto L6;
        r(r0);
        return;
    }

    public static final /* synthetic */ String u(FamilyModuleView r0) {
        return r0.d;
    }

    public static final /* synthetic */ void z(FamilyModuleView r0, String r1) {
        r0.d = r1;
    }

    @Override // com.yy.hiyo.user.profile.base.BaseProfileModuleView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.user.profile.base.BaseProfileModuleView
    public void s() {
        if (getUid() > 0) goto L5;
        return;
    L5:
        n r0 = (n) ServiceManagerProxy.getService(n.class);
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        this.c = r0.d8(r1, getUid(), new FamilyModuleView$requestData$1(this));
    }
}
