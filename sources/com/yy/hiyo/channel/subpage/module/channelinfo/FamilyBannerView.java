package com.yy.hiyo.channel.subpage.module.channelinfo;

import android.content.Context;
import android.util.AttributeSet;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.widget.banner.Banner;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlin.text.h;
import net.ihago.money.api.appconfigcenter.ActivityBannerInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyBannerView extends Banner {

    @NotNull
    private final f U;

    @Nullable
    private String V;

    @JvmOverloads
    public FamilyBannerView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        f r4 = new f();
        this.U = r4;
        cd(3000);
        dd(6);
        Nc(true);
        Vc(r4);
        ed(R.drawable.right_banner_dot_on);
        gd(R.drawable.right_banner_dot);
    }

    @Override // com.yy.appbase.ui.widget.banner.Banner, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setChannelId(@Nullable String r2) {
        this.U.j(r2);
    }

    public final void setTargetBannerIds(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "bannerIds");
        if (r8.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L14;
        Result.a r1 = Result.Companion;     // Catch: Throwable -> L9
        this.V = (String) r.j0(h.J0(r8, new String[]{","}, false, 0, 6, null));     // Catch: Throwable -> L9
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        Result.a r2 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        return;
    L14:
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void setupData(@NotNull List<ActivityBannerInfo> r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        List<ActivityBannerInfo> r0 = r.X0(r5);
        String r1 = this.V;
        if (r1 == null) goto L14;
        Iterator<T> r6 = r5.iterator();
    L6:
        if (r6.hasNext() == false) goto L10;
        Object r2 = r6.next();
        if (Intrinsics.c(String.valueOf(((ActivityBannerInfo) r2).id), r1) == false) goto L6;
    L11:
        ActivityBannerInfo r3 = (ActivityBannerInfo) r2;
        if (r3 == null) goto L14;
        r0.remove(r3);
        r0.add(0, r3);
        goto L14
    L10:
        r2 = null;
    L14:
        this.U.k(r0);
    }
}
