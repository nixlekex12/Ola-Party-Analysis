package com.yy.hiyo.channel.component.invite.online.search.ui;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.util.n;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a0;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.OnlineUserInviteStatus;
import com.yy.hiyo.channel.base.bean.OnlineUserSearchData;
import com.yy.hiyo.channel.base.bean.z0;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.y0;
import com.yy.hiyo.channel.component.invite.online.search.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class OnlineUserSearchDialog extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private final FragmentActivity a;

    @NotNull
    private final d b;

    @NotNull
    private final String c;
    private YYView d;
    private RecycleImageView f;
    private YYEditText g;
    private RecycleImageView h;
    private CommonStatusLayout i;
    private YYRecyclerView j;

    @NotNull
    private final List<z0> k;

    @NotNull
    private final f l;

    @Nullable
    private n.a m;

    @NotNull
    private final j n;

    @NotNull
    private final com.yy.base.event.kvo.helper.a o;

    @Nullable
    private d p;

    public static final class a implements d {
        final /* synthetic */ OnlineUserSearchDialog a;

        a(OnlineUserSearchDialog r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.invite.online.search.d
        public /* synthetic */ void a() {
            com.yy.hiyo.channel.component.invite.online.search.c.a(this);
        }

        @Override // com.yy.hiyo.channel.component.invite.online.search.d
        public void b(long r2) {
            OnlineUserSearchDialog.z(this.a).b(r2);
        }

        @Override // com.yy.hiyo.channel.component.invite.online.search.d
        public void c(@NotNull z0 r2) {
            Intrinsics.checkNotNullParameter(r2, "searchInfo");
            OnlineUserSearchDialog.B(this.a, r2);
        }
    }

    public static final class b extends n.a {
        final /* synthetic */ OnlineUserSearchDialog k;

        b(View r1, OnlineUserSearchDialog r2) {
            this.k = r2;
            super(r1);
        }

        @Override // com.yy.appbase.util.n.a
        public void d(boolean r1, int r2) {
            if (r1 == true) goto L5;
            this.k.dismiss();
            return;
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.z0 {
        final /* synthetic */ OnlineUserSearchDialog a;
        final /* synthetic */ z0 b;

        c(OnlineUserSearchDialog r1, z0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void R(long r4) {
            m.d(OnlineUserSearchDialog.v(this.a), "makeSitDown failed: " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void onSuccess() {
            m.l(OnlineUserSearchDialog.v(this.a), "makeSitDown success", new Object[0]);
            OnlineUserSearchDialog.C(this.a, this.b);
        }
    }

    public OnlineUserSearchDialog(@NotNull FragmentActivity r2, @NotNull d r3) {
        Intrinsics.checkNotNullParameter(r2, "ctx");
        Intrinsics.checkNotNullParameter(r3, "uiCallback");
        super(r2, R.style.cTransparentDialog);
        this.a = r2;
        this.b = r3;
        this.c = "OnlineUserSearchDialog";
        ArrayList r4 = new ArrayList();
        this.k = r4;
        this.l = new f(r4);
        this.n = k.b(OnlineUserSearchDialog$currentChannel$2.INSTANCE);
        this.o = new com.yy.base.event.kvo.helper.a(this);
        createView();
    }

    public static final /* synthetic */ void B(OnlineUserSearchDialog r0, z0 r1) {
        r0.P(r1);
    }

    public static final /* synthetic */ void C(OnlineUserSearchDialog r0, z0 r1) {
        r0.R(r1);
    }

    private final com.yy.hiyo.channel.base.service.j D() {
        return (com.yy.hiyo.channel.base.service.j) this.n.getValue();
    }

    private final d E() {
        if (this.p != null) goto L6;
        this.p = new a(this);
    L6:
        return this.p;
    }

    private final void F() {
        FragmentActivity r0 = this.a;
        YYEditText r1 = this.g;
        if (r1 != null) goto L5;
        Intrinsics.x("inputView");
        r1 = null;
    L5:
        a0.b(r0, r1);
    }

    private final void H() {
        this.l.w(z0.class, OnlineUserItemHolder.j.a(E()));
        YYRecyclerView r0 = this.j;
        if (r0 != null) goto L5;
        Intrinsics.x("listView");
        r0 = null;
    L5:
        r0.setAdapter(this.l);
    }

    private final void I() {
        YYView r0 = this.d;
        if (r0 != null) goto L5;
        Intrinsics.x("elseView");
        YYView r2 = null;
    L6:
        com.yy.weight.extensions.k.k(r2, 0, new OnlineUserSearchDialog$initClickEvent$1(this), 1, null);
        RecycleImageView r1 = this.f;
        if (r1 != null) goto L9;
        Intrinsics.x("backView");
        RecycleImageView r3 = null;
    L10:
        com.yy.weight.extensions.k.k(r3, 0, new OnlineUserSearchDialog$initClickEvent$2(this), 1, null);
        RecycleImageView r4 = this.h;
        if (r4 != null) goto L13;
        Intrinsics.x("clearView");
        RecycleImageView r5 = null;
    L14:
        com.yy.weight.extensions.k.k(r5, 0, new OnlineUserSearchDialog$initClickEvent$3(this), 1, null);
        return;
    L13:
        r5 = r4;
        goto L14
    L9:
        r3 = r1;
        goto L10
    L5:
        r2 = r0;
        goto L6
    }

    private final void K(View r3) {
        setOnDismissListener(new com.yy.hiyo.channel.component.invite.online.search.ui.a(this));
        b r0 = new b(r3, this);
        this.m = r0;
        r0.f(true);
        CommonStatusLayout r4 = this.i;
        YYEditText r1 = null;
        if (r4 != null) goto L5;
        Intrinsics.x("statusView");
        r4 = null;
    L5:
        n.d(r4, this.m);
        YYEditText r5 = this.g;
        if (r5 != null) goto L8;
        Intrinsics.x("inputView");
    L9:
        r1.setOnEditorActionListener(new com.yy.hiyo.channel.component.invite.online.search.ui.b(this));
        return;
    L8:
        r1 = r5;
        goto L9
    }

    private static final void L(OnlineUserSearchDialog r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.F();
        r0.S();
    }

    private static final boolean N(OnlineUserSearchDialog r4, TextView r5, int r6, KeyEvent r7) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r6 != 3) goto L29;
        com.yy.hiyo.channel.base.service.j r8 = r4.D();
        CommonStatusLayout r9 = null;
        if (r8 == null) goto L7;
        String r10 = r8.e();
    L8:
        if (r10 != null) goto L10;
        r10 = "";
    L10:
        YYEditText r11 = r4.g;
        if (r11 != null) goto L13;
        Intrinsics.x("inputView");
        r11 = null;
    L13:
        long r0 = p1.X(r11.getText().toString());
        if (r0 != 0) goto L16;
        ToastUtils.q(r4.a, x0.k(R.string.tips_room_online_user_search_invalid_id), 0);
    L26:
        com.yy.hiyo.channel.component.invite.online.search.a.a.g();
        return true;
    L16:
        com.yy.hiyo.channel.base.service.j r12 = r4.D();
        if (r12 == null) goto L21;
        y0 r13 = r12.l3();
        if (r13 == null) goto L21;
        r13.i0(r10, r0);
    L21:
        CommonStatusLayout r14 = r4.i;
        if (r14 != null) goto L24;
        Intrinsics.x("statusView");
    L25:
        r9.showLoading();
        goto L26
    L24:
        r9 = r14;
        goto L25
    L7:
        r10 = null;
        goto L8
    L29:
        return true;
    }

    private final void P(z0 r6) {
        com.yy.hiyo.channel.base.service.j r0 = D();
        if (r0 == null) goto L8;
        h1 r1 = r0.T2();
        if (r1 == null) goto L9;
        r1.Z1(-1, r6.d(), new c(this, r6));
        return;
    L9:
        return;
    }

    private final void R(z0 r3) {
        int r0 = this.k.indexOf(r3);
        if (r0 < 0) goto L6;
        r3.f(OnlineUserInviteStatus.INVITED);
        this.l.notifyItemChanged(r0);
        return;
    }

    private final void S() {
        CommonStatusLayout r0 = this.i;
        if (r0 != null) goto L5;
        Intrinsics.x("statusView");
        r0 = null;
    L5:
        n.c(r0, this.m);
        this.m = null;
        this.p = null;
        this.o.a();
        com.yy.hiyo.channel.base.service.j r1 = D();
        if (r1 == null) goto L10;
        y0 r2 = r1.l3();
        if (r2 == null) goto L10;
        r2.resetData();
    L10:
        this.b.a();
    }

    private final void U() {
        YYEditText r0 = this.g;
        YYEditText r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("inputView");
        r0 = null;
    L5:
        r0.requestFocus();
        FragmentActivity r2 = this.a;
        YYEditText r3 = this.g;
        if (r3 != null) goto L8;
        Intrinsics.x("inputView");
    L9:
        a0.e(r2, r1);
        return;
    L8:
        r1 = r3;
        goto L9
    }

    private final void createView() {
        View r0 = View.inflate(this.a, R.layout.dialog_room_online_user_search, null);
        View r1 = r0.findViewById(R.id.else_view);
        Intrinsics.checkNotNullExpressionValue(r1, "rootView.findViewById(R.id.else_view)");
        this.d = (YYView) r1;
        View r2 = r0.findViewById(R.id.back_iv);
        Intrinsics.checkNotNullExpressionValue(r2, "rootView.findViewById(R.id.back_iv)");
        this.f = (RecycleImageView) r2;
        View r3 = r0.findViewById(R.id.input_view);
        Intrinsics.checkNotNullExpressionValue(r3, "rootView.findViewById(R.id.input_view)");
        this.g = (YYEditText) r3;
        View r4 = r0.findViewById(R.id.clear_iv);
        Intrinsics.checkNotNullExpressionValue(r4, "rootView.findViewById(R.id.clear_iv)");
        this.h = (RecycleImageView) r4;
        View r5 = r0.findViewById(R.id.status_layout);
        Intrinsics.checkNotNullExpressionValue(r5, "rootView.findViewById(R.id.status_layout)");
        this.i = (CommonStatusLayout) r5;
        View r6 = r0.findViewById(R.id.online_user_list_view);
        Intrinsics.checkNotNullExpressionValue(r6, "rootView.findViewById(R.id.online_user_list_view)");
        this.j = (YYRecyclerView) r6;
        setContentView(r0);
        Window r7 = getWindow();
        if (r7 == null) goto L5;
        r7.clearFlags(131072);
    L5:
        Window r8 = getWindow();
        if (r8 == null) goto L8;
        r8.setSoftInputMode(4);
    L8:
        I();
        H();
        Intrinsics.checkNotNullExpressionValue(r0, "rootView");
        K(r0);
        com.yy.hiyo.channel.base.service.j r9 = D();
        if (r9 == null) goto L16;
        y0 r10 = r9.l3();
        if (r10 == null) goto L17;
        OnlineUserSearchData r11 = r10.y7();
        if (r11 == null) goto L18;
        this.o.d(r11);
        return;
    L18:
        return;
    L17:
        return;
    }

    public static /* synthetic */ void p(OnlineUserSearchDialog r0, DialogInterface r1) {
        L(r0, r1);
    }

    public static /* synthetic */ boolean r(OnlineUserSearchDialog r0, TextView r1, int r2, KeyEvent r3) {
        return N(r0, r1, r2, r3);
    }

    public static final /* synthetic */ YYEditText s(OnlineUserSearchDialog r0) {
        return r0.g;
    }

    public static final /* synthetic */ String v(OnlineUserSearchDialog r0) {
        return r0.c;
    }

    public static final /* synthetic */ d z(OnlineUserSearchDialog r0) {
        return r0.b;
    }

    public final void T() {
        show();
        U();
    }

    @KvoMethodAnnotation(name = "online_user_list", sourceClass = OnlineUserSearchData.class)
    public final void onOnlineUserListChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        if (r4.i() == false) goto L5;
        return;
    L5:
        CommonStatusLayout r0 = this.i;
        CommonStatusLayout r1 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("statusView");
        r0 = null;
    L8:
        r0.hideLoading();
        Object r5 = r4.n(r.m());
        Intrinsics.checkNotNullExpressionValue(r5, "eventIntent.caseNewValue…<OnlineUserSearchInfo>())");
        List r6 = (List) r5;
        if (r6.isEmpty() == false) goto L15;
        CommonStatusLayout r7 = this.i;
        if (r7 != null) goto L13;
        Intrinsics.x("statusView");
    L14:
        r1.showNoData(R.string.title_search_result_no_data);
        com.yy.hiyo.channel.component.invite.online.search.a.a.e();
        return;
    L13:
        r1 = r7;
        goto L14
    L15:
        CommonStatusLayout r2 = this.i;
        if (r2 != null) goto L18;
        Intrinsics.x("statusView");
    L19:
        r1.showContent();
        this.k.clear();
        this.k.addAll(r6);
        this.l.notifyDataSetChanged();
        com.yy.hiyo.channel.component.invite.online.search.a.a.f();
        return;
    L18:
        r1 = r2;
        goto L19
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        Window r0 = getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L8;
        r1.gravity = 80;
        r1.width = -1;
        r1.height = -2;
    L8:
        Window r2 = getWindow();
        if (r2 == null) goto L13;
        View r3 = r2.getDecorView();
        if (r3 == null) goto L13;
        r3.setPadding(0, 0, 0, 0);
    L13:
        Window r4 = getWindow();
        if (r4 == null) goto L18;
        r4.setAttributes(r1);
        return;
    L18:
        return;
    L5:
        r1 = null;
        goto L6
    }
}
