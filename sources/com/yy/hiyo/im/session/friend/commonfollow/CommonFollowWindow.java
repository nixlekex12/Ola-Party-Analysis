package com.yy.hiyo.im.session.friend.commonfollow;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import biz.UserInfo;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.im.session.databinding.f1;
import com.yy.hiyo.im.session.follow.c;
import com.yy.hiyo.im.session.friend.base.l;
import com.yy.yylite.commonbase.hiido.i;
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
public final class CommonFollowWindow extends DefaultWindow {

    @Nullable
    private c a;

    @NotNull
    private final com.yy.hiyo.im.session.friend.fans.a b;

    @NotNull
    private final f1 c;

    public CommonFollowWindow(@Nullable Context r5, @Nullable c r6) {
        super(r5, r6, "CommonFollowWindow");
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
        r9.b.setLeftTitle(x0.k(R.string.title_follow_follow_list));
        r9.b.C3(R.drawable.icon_nav_back, new b(this));
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "commen_friends_list_show"));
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

    public static /* synthetic */ void uc(CommonFollowWindow r0, View r1) {
        wc(r0, r1);
    }

    private static final void wc(CommonFollowWindow r0, View r1) {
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

    public final void setData(@NotNull List<UserInfo> r24) {
        Intrinsics.checkNotNullParameter(r24, "list");
        com.yy.hiyo.im.session.friend.fans.a r2 = this.b;
        ArrayList r3 = new ArrayList(r.w(r24, 10));
        Iterator<T> r4 = r24.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        UserInfo r5 = (UserInfo) r4.next();
        Long r6 = r5.uid;
        String r10 = r5.nick;
        String r11 = r5.avatar;
        int r12 = (int) r5.sex.longValue();
        String r13 = r5.birthday;
        int r18 = m.e(r13);
        String r14 = r5.hometown;
        Intrinsics.checkNotNullExpressionValue(r6, "uid");
        long r8 = r6.longValue();
        Intrinsics.checkNotNullExpressionValue(r10, "nick");
        Intrinsics.checkNotNullExpressionValue(r11, "avatar");
        Intrinsics.checkNotNullExpressionValue(r13, "birthday");
        Intrinsics.checkNotNullExpressionValue(r14, "hometown");
        r3.add(new com.yy.hiyo.im.session.friend.bean.a(r8, r10, r11, r12, r13, r14, 0, false, r18, -1, null, false, false));
        goto L4
    L6:
        r2.setData(r3);
        this.b.setCountVisible(0);
        YYTextView r7 = this.b.getMTitleCount$im_session_release();
        if (r7 == null) goto L9;
        r7.setBackgroundColor(com.yy.base.utils.i.e("#f7f8fb"));
    L9:
        YYTextView r9 = this.b.getMTitleCount$im_session_release();
        if (r9 == null) goto L12;
        r9.setTextSize(2, 11.0f);
    L12:
        YYTextView r15 = this.b.getMTitleCount$im_session_release();
        if (r15 == null) goto L18;
        r15.setText(x0.l(R.string.title_follow_follow_desc, new Object[]{String.valueOf(r24.size())}));
        return;
    }
}
