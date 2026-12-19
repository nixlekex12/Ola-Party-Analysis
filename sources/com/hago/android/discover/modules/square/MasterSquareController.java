package com.hago.android.discover.modules.square;

import android.content.Context;
import android.os.Message;
import com.hago.android.discover.data.DiscoverCountryItem;
import com.hago.android.discover.data.DiscoverModuleData;
import com.hago.android.discover.data.DiscoverModuleType;
import com.hago.android.discover.f;
import com.yy.base.utils.SystemUtils;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import java.util.Iterator;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class MasterSquareController extends l {

    @Nullable
    private MasterSquareWindow a;

    @NotNull
    private final j b;

    public MasterSquareController(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.b = k.a(LazyThreadSafetyMode.NONE, MasterSquareController$moduleData$2.INSTANCE);
    }

    private final DiscoverModuleData tO() {
        return (DiscoverModuleData) this.b.getValue();
    }

    private final void vO() {
        if ((!h.C(tO().getSelectedCountry().getCountryCode())) == false) goto L5;
        return;
    L5:
        String r0 = SystemUtils.e();
        Iterator<DiscoverCountryItem> r2 = tO().getCountryList().iterator();
    L7:
        if (r2.hasNext() == false) goto L11;
        DiscoverCountryItem r3 = r2.next();
        if (h.z(r3.getCountryCode(), r0, true) == false) goto L7;
    L12:
        DiscoverCountryItem r4 = r3;
        DiscoverModuleData r1 = tO();
        if (r4 == null) goto L16;
        DiscoverCountryItem r5 = r1.getSelectedCountry();
        r5.setCountryCode(r4.getCountryCode());
        r5.setCountryIcon(r4.getCountryIcon());
        r5.setCountryName(r4.getCountryName());
        return;
    L16:
        DiscoverCountryItem r6 = (DiscoverCountryItem) r.j0(r1.getCountryList());
        if (r6 != null) goto L19;
        return;
    L19:
        DiscoverCountryItem r7 = tO().getSelectedCountry();
        r7.setCountryCode(r6.getCountryCode());
        r7.setCountryIcon(r6.getCountryIcon());
        r7.setCountryName(r6.getCountryName());
        return;
    L11:
        r3 = null;
        goto L12
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        boolean r1 = false;
        if (r5 != null) goto L5;
    L7:
        if (r1 == false) goto L13;
        vO();
        if (this.a != null) goto L11;
        Object r6 = r5.obj;
        Intrinsics.f(r6, "null cannot be cast to non-null type com.hago.android.discover.data.DiscoverModuleType");
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        this.a = new MasterSquareWindow(r2, this, (DiscoverModuleType) r6);
    L11:
        this.mWindowMgr.r(this.a, true);
        return;
    L13:
        return;
    L5:
        if (r5.what != f.a.b()) goto L7;
        r1 = true;
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }

    public final void uO() {
        MasterSquareWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }
}
