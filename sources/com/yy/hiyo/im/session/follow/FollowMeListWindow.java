package com.yy.hiyo.im.session.follow;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.bbs.base.bean.t;
import com.yy.hiyo.im.session.databinding.f1;
import com.yy.hiyo.im.session.friend.base.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class FollowMeListWindow extends DefaultWindow {

    @Nullable
    private c a;

    @NotNull
    private final com.yy.hiyo.im.session.friend.fans.a b;

    @NotNull
    private final f1 c;

    public FollowMeListWindow(@Nullable Context r5, @Nullable c r6) {
        super(r5, r6, "NoticeFollowList");
        this.a = r6;
        if (r6 == null) goto L5;
        l r7 = r6.Yd();
    L6:
        this.b = new com.yy.hiyo.im.session.friend.fans.a(null, r5, 10, r7);
        ViewGroup r8 = getBaseLayer();
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        LayoutInflater r2 = LayoutInflater.from(r1);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L9
        f1 r9 = f1.c(r2, r8, true);     // Catch: Exception -> L9
    L11:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(baseLayer…MeWindowBinding::inflate)");
        this.c = r9;
        r9.c.addView(this.b);
        this.b.setCountVisible(8);
        this.b.mc(false);
        this.b.pc(false);
        r9.b.setLeftTitle(x0.k(R.string.title_follow_list_window));
        r9.b.C3(R.drawable.icon_nav_back, new b(this));
        return;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r3 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");
        r9 = f1.c(r3, r8, true);
        goto L11
    L5:
        r7 = null;
        goto L6
    }

    public static /* synthetic */ void uc(FollowMeListWindow r0, View r1) {
        wc(r0, r1);
    }

    private static final void wc(FollowMeListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.xc();
    }

    private final void xc() {
        c r0 = this.a;
        if (r0 == null) goto L6;
        r0.d();
        return;
    }

    @Nullable
    public final c getCallBacks() {
        return this.a;
    }

    public final void setCallBacks(@Nullable c r1) {
        this.a = r1;
    }

    public final void setData(@NotNull List<t> r22) {
        Intrinsics.checkNotNullParameter(r22, "list");
        com.yy.hiyo.im.session.friend.fans.a r2 = this.b;
        ArrayList r3 = new ArrayList(r.w(r22, 10));
        Iterator<T> r0 = r22.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        t r4 = (t) r0.next();
        long r6 = r4.h();
        String r8 = r4.e();
        String r9 = r4.b();
        int r10 = r4.f();
        String r11 = r4.c();
        int r16 = r4.a();
        r3.add(new com.yy.hiyo.im.session.friend.bean.a(r6, r8, r9, r10, r11, r4.d(), r4.g(), r4.i(), r16, -1, null, false, false));
        goto L4
    L6:
        r2.setData(r3);
    }
}
