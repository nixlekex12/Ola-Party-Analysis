package com.yy.hiyo.user.profile.widget.profilesetting;

import com.duowan.hiyo.soloshow.base.ProfileSetData;
import com.duowan.hiyo.soloshow.base.e;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.b;
import com.yy.framework.core.ui.l;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a extends l {
    private long a;

    @NotNull
    private final j b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;
    private long d;

    public static final /* synthetic */ void U(a r0, int r1) {
        r0.setProfileSetData(r1);
    }

    private final void V() {
        getSoloShowService().Y1(this.a).getMSwitch();
        throw null;
    }

    private final e getSoloShowService() {
        return (e) this.b.getValue();
    }

    private final void setProfileSetData(int r8) {
        long r0 = System.currentTimeMillis();
        if ((r0 - this.d) < 700) goto L10;
        this.d = r0;
        e r1 = getSoloShowService();
        long r2 = this.a;
        if (r8 != 0) goto L7;
        boolean r9 = true;
    L8:
        r1.qD(r2, r9);
        return;
    L7:
        r9 = false;
        goto L8
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.a();
    }

    @KvoMethodAnnotation(name = "kvo_profile_set_switch", sourceClass = ProfileSetData.class)
    public final void profileSettingDataChange(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        V();
    }
}
