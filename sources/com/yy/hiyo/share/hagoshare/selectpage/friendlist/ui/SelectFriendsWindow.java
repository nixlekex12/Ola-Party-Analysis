package com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.util.a0;
import com.yy.appbase.util.b0;
import com.yy.architecture.ViewModelWindow;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.relation.base.data.LoadState;
import com.yy.hiyo.relation.base.friend.data.FriendInfoList;
import com.yy.hiyo.share.base.g;
import com.yy.hiyo.share.databinding.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import kotlin.text.h;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class SelectFriendsWindow extends ViewModelWindow {

    @NotNull
    private final com.yy.hiyo.share.hagoshare.data.a d;

    @NotNull
    private final List<Object> f;

    @NotNull
    private final j g;

    @NotNull
    private final k h;

    @SourceDebugExtension
    public static final class a<T> implements Comparator {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r4, T r5) {
            String r6 = ((com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.a) r4).a().nick;
            Intrinsics.checkNotNullExpressionValue(r6, "it.userInfoKs.nick");
            Locale r1 = Locale.ROOT;
            String r7 = r6.toUpperCase(r1);
            Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            String r8 = ((com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.a) r5).a().nick;
            Intrinsics.checkNotNullExpressionValue(r8, "it.userInfoKs.nick");
            String r9 = r8.toUpperCase(r1);
            Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            return kotlin.comparisons.a.d(r7, r9);
        }
    }

    public SelectFriendsWindow(@NotNull Context r6, @NotNull g0 r7, @NotNull com.yy.hiyo.share.hagoshare.data.a r8) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "callbacks");
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.PARAM);
        String r3 = null;
        super(PageMvpContext.b.d(PageMvpContext.k, (FragmentActivity) r6, null, 2, null), r7, "SelectFriendsWindow");
        this.d = r8;
        this.f = new ArrayList();
        this.g = kotlin.k.a(LazyThreadSafetyMode.NONE, new SelectFriendsWindow$adapter$2(this));
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r10 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");     // Catch: Exception -> L5
        k r11 = k.c(r10, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(null, Win…tFriendsBinding::inflate)");
        this.h = r11;
        Kc();
        Tc();
        r11.d.setOnStatusClickListener(new c());
        if (Intrinsics.c(this.d.b().get(RemoteMessageConst.FROM), "channel") == false) goto L33;
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "share_friends_show");
        Object r13 = this.d.b().get("is_me_anchor_in_room");
        Boolean r14 = Boolean.TRUE;
        if (Intrinsics.c(r13, r14) == false) goto L13;
        String r15 = "1";
    L16:
        com.yy.yylite.commonbase.hiido.a r16 = r12.p("user_type", r15);
        Object r17 = this.d.b().get("roomid");
        if ((r17 instanceof String) == false) goto L19;
        String r18 = (String) r17;
    L20:
        String r0 = "";
        if (r18 != null) goto L23;
        r18 = "";
    L23:
        com.yy.yylite.commonbase.hiido.a r19 = r16.p("roomid", r18);
        Object r20 = this.d.b().get("gid");
        if ((r20 instanceof String) == false) goto L26;
        r3 = (String) r20;
    L26:
        if (r3 == null) goto L29;
        r0 = r3;
    L29:
        com.yy.yylite.commonbase.hiido.a r21 = r19.p("gid", r0);
        Intrinsics.checkNotNullExpressionValue(r21, "obtain()\n               …Y_GID] as? String) ?: \"\")");
        com.yy.appbase.extensions.e.b(r21);
        return;
    L19:
        r18 = null;
        goto L20
    L13:
        if (Intrinsics.c(this.d.b().get("is_seat_in_room"), r14) == false) goto L15;
        r15 = "2";
        goto L16
    L15:
        r15 = "3";
        goto L16
    L33:
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r22 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r22, "from(context)");
        r11 = k.c(r22, null, false);
        goto L7
    }

    public static /* synthetic */ void Ac(SimpleTitleBar r0, View r1) {
        Mc(r0, r1);
    }

    public static /* synthetic */ void Bc(View r0) {
        Fc(r0);
    }

    public static /* synthetic */ void Cc(SelectFriendsWindow r0, String r1) {
        Nc(r0, r1);
    }

    public static /* synthetic */ void Ec(SelectFriendsWindow r0) {
        Sc(r0);
    }

    private static final void Fc(View r1) {
        ((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.friend.a.class)).Yh(false);
    }

    public static final /* synthetic */ List Ic(SelectFriendsWindow r0) {
        return r0.f;
    }

    public static final /* synthetic */ void Jc(SelectFriendsWindow r0, int r1, com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.a r2) {
        r0.Oc(r1, r2);
    }

    private final void Kc() {
        getBaseLayer().addView(this.h.b());
        final SimpleTitleBar r1 = this.h.f;
        r1.C3(R.drawable.icon_nav_back, new d(r1));
        r1.setLeftTitle(x0.k(R.string.title_choose_friend));
        this.h.c.setLetters(new String[]{"*", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "#"});
        this.h.c.setOnTouchingLetterChangedListener(new e(this));
        getAdapter().w(String.class, com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.viewholder.a.c.a());
        getAdapter().w(com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.a.class, com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.viewholder.c.d.a(new SelectFriendsWindow$createView$3(this)));
        this.h.b.setAdapter(getAdapter());
        this.h.b.setItemAnimator(null);
    }

    private static final void Mc(SimpleTitleBar r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$this_apply");
        Activity r2 = com.yy.weight.extensions.k.n(r0);
        if (r2 == null) goto L6;
        r2.onBackPressed();
        return;
    }

    private static final void Nc(SelectFriendsWindow r5, String r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Iterator<Object> r0 = r5.f.iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        if (Intrinsics.c(r0.next(), r6) == true) goto L10;
        r2 = r2 + 1;
    L10:
        if (r2 == (-1)) goto L28;
        RecyclerView.m r7 = r5.h.b.getLayoutManager();
        if ((r7 instanceof LinearLayoutManager) == false) goto L14;
        LinearLayoutManager r8 = (LinearLayoutManager) r7;
    L15:
        if (r8 == null) goto L24;
        r8.scrollToPositionWithOffset(r2, 0);
    L24:
        Object r9 = r5.getContext().getSystemService("vibrator");     // Catch: Exception -> L22
        Intrinsics.f(r9, "null cannot be cast to non-null type android.os.Vibrator");     // Catch: Exception -> L22
        Vibrator r10 = (Vibrator) r9;     // Catch: Exception -> L22
        if (Build.VERSION.SDK_INT < 26) goto L20;
        b0.a(r10, a0.a(5, -1));     // Catch: Exception -> L22
    L23:
        return;
    L20:
        r10.vibrate(5);     // Catch: Exception -> L22
    L29:
        return;
    L14:
        r8 = null;
        goto L15
    L28:
        return;
    L9:
        r2 = -1;
        goto L10
    }

    private final void Oc(int r8, com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.a r9) {
        this.d.a().setToUid(r9.a().uid);
        com.yy.hiyo.share.hagoshare.selectpage.a.a.a(this.d.a());
        if (4 != this.d.a().getSource()) goto L5;
    L8:
        u.X(new b(this), 100);
    L9:
        r9.d(true);
        getAdapter().notifyItemChanged(r8);
        g r10 = this.d.c();
        if (r10 == null) goto L12;
        g.a r3 = new g.a(1, "success");
        r3.f(this.d.a().getToUid());
        r10.a(r3);
    L12:
        y r11 = y.a(com.yy.appbase.notify.a.E0);
        Boolean r4 = Boolean.TRUE;
        r11.b = j0.k(new Pair[]{o.a("channel_id", 13), o.a("target_type", "im"), o.a("recent_chat", r4), o.a("second_page", r4), o.a("target_uid", Long.valueOf(r9.a().uid))});
        z.i().l(r11);
        if (Intrinsics.c(this.d.b().get(RemoteMessageConst.FROM), "channel") == false) goto L36;
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "share_friends_click");
        if (Intrinsics.c(this.d.b().get("is_me_anchor_in_room"), r4) == false) goto L18;
        String r0 = "1";
    L21:
        com.yy.yylite.commonbase.hiido.a r13 = r12.p("user_type", r0);
        Object r1 = this.d.b().get("roomid");
        String r5 = null;
        if ((r1 instanceof String) == false) goto L24;
        String r2 = (String) r1;
    L25:
        String r6 = "";
        if (r2 != null) goto L28;
        r2 = "";
    L28:
        com.yy.yylite.commonbase.hiido.a r14 = r13.p("roomid", r2);
        Object r7 = this.d.b().get("gid");
        if ((r7 instanceof String) == false) goto L31;
        r5 = (String) r7;
    L31:
        if (r5 == null) goto L34;
        r6 = r5;
    L34:
        com.yy.yylite.commonbase.hiido.a r15 = r14.p("gid", r6).p("other_uid", String.valueOf(r9.a().uid));
        Intrinsics.checkNotNullExpressionValue(r15, "obtain()\n               …serInfoKs.uid.toString())");
        com.yy.appbase.extensions.e.b(r15);
        return;
    L24:
        r2 = null;
        goto L25
    L18:
        if (Intrinsics.c(this.d.b().get("is_seat_in_room"), r4) == false) goto L20;
        r0 = "2";
        goto L21
    L20:
        r0 = "3";
        goto L21
    L36:
        return;
    L5:
        if (3 == this.d.a().getSource()) goto L8;
        com.yy.hiyo.share.hagoshare.core.c.a.d(this.d.a());
        goto L9
    }

    private static final void Sc(SelectFriendsWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.share.hagoshare.core.c.a.d(r1.d.a());
    }

    private final void Tc() {
        com.yy.base.event.kvo.a.c(((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.friend.a.class)).Yh(false), this);
        com.yy.hiyo.share.hagoshare.selectpage.b.a.q();
    }

    private final f getAdapter() {
        return (f) this.g.getValue();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g r0 = this.d.c();
        if (r0 == null) goto L5;
        r0.a(new g.a(2, "click back"));
    L5:
        com.yy.hiyo.share.hagoshare.selectpage.b.a.o();
    }

    @KvoMethodAnnotation(name = "friendList", sourceClass = FriendInfoList.class, thread = 1)
    public final void onFriendsList(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        com.yy.base.event.kvo.e r9 = r8.t();
        Intrinsics.checkNotNullExpressionValue(r9, "event.source()");
        FriendInfoList r10 = (FriendInfoList) r9;
        String r2 = null;
        if (r10.getLoadState() != LoadState.SUCCESS) goto L37;
        if (r10.getUidList().isEmpty() == false) goto L7;
        this.h.d.showNoDataCenter(R.drawable.icon_connect_facebook, x0.k(R.string.send_list_empty), null);
        return;
    L7:
        this.h.d.hideAllStatus();
        this.f.clear();
        List<Object> r0 = this.f;
        List<com.yy.hiyo.relation.base.friend.data.a> r11 = r10.getFriendList();
        ArrayList r1 = new ArrayList(r.w(r11, 10));
        Iterator<T> r12 = r11.iterator();
    L9:
        if (r12.hasNext() == false) goto L11;
        r1.add(new com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.a(((com.yy.hiyo.relation.base.friend.data.a) r12.next()).a()));
        goto L9
    L11:
        List r13 = r.J0(r1, new a());
        LinkedHashMap r3 = new LinkedHashMap();
        Iterator r14 = r13.iterator();
    L13:
        if (r14.hasNext() == false) goto L31;
        Object r4 = r14.next();
        String r5 = ((com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.a) r4).a().nick;
        Intrinsics.checkNotNullExpressionValue(r5, "friendItem.userInfoKs.nick");
        Character r6 = h.n1(r5);
        if (r6 == null) goto L17;
        String r7 = String.valueOf(r6.charValue());
        Intrinsics.f(r7, "null cannot be cast to non-null type java.lang.String");
        String r15 = r7.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r15, "this as java.lang.String).toUpperCase(Locale.ROOT)");
    L19:
        if (r15 != null) goto L22;
    L20:
        r15 = "*";
    L27:
        Object r16 = r3.get(r15);
        if (r16 != null) goto L30;
        r16 = new ArrayList();
        r3.put(r15, r16);
    L30:
        ((List) r16).add(r4);
        goto L13
    L22:
        if (r15.compareTo("A") < 0) goto L20;
        if (r15.compareTo("Z") <= 0) goto L27;
        r15 = "#";
        goto L27
    L17:
        r15 = null;
        goto L19
    L31:
        ArrayList r17 = new ArrayList();
        Iterator r18 = r3.entrySet().iterator();
    L33:
        if (r18.hasNext() == false) goto L35;
        Map.Entry r19 = (Map.Entry) r18.next();
        ArrayList r20 = new ArrayList();
        r20.add(r19.getKey());
        r20.addAll((Collection) r19.getValue());
        r.A(r17, r20);
        goto L33
    L35:
        r0.addAll(r17);
        getAdapter().notifyDataSetChanged();
        return;
    L37:
        if (r10.getLoadState() != LoadState.FAIL) goto L43;
        Object[] r21 = new Object[1];
        com.yy.hiyo.relation.base.data.b r22 = r10.getFailStateMsg();
        if (r22 == null) goto L41;
        r2 = r22.a();
    L41:
        r21[0] = r2;
        m.l("SelectFriendsWindow", "load friend list fail %s", r21);
        this.h.d.showError();
        return;
    L43:
        if (r10.getLoadState() != LoadState.LOADING) goto L54;
        this.h.d.showLoading();
        return;
    }
}
