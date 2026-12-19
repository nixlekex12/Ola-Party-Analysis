package com.yy.hiyo.wallet.prop.common.pannel.expiration.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.i;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.expiration.bean.ChangeFaceGiftItemInfo;
import com.yy.hiyo.wallet.base.expiration.bean.ChangeFaceUserData;
import com.yy.hiyo.wallet.base.expiration.bean.RoomChangeFaceMuduleData;
import com.yy.hiyo.wallet.databinding.y;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class UserGiftExpirationView extends YYConstraintLayout {

    @NotNull
    public static final a l = null;

    @NotNull
    private final y d;

    @NotNull
    private final f f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @NotNull
    private final j h;

    @Nullable
    private List<ChangeFaceGiftItemInfo> i;

    @Nullable
    private i j;
    private boolean k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new a(null);
    }

    public UserGiftExpirationView(@NotNull Context r5, @NotNull AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "attributeSet");
        super(r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        y r8 = y.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…tionViewBinding::inflate)");
        this.d = r8;
        f r0 = new f();
        this.f = r0;
        this.g = new com.yy.base.event.kvo.helper.a(this);
        this.h = k.b(UserGiftExpirationView$service$2.INSTANCE);
        r8.d.setAdapter(r0);
        r8.d.setLayoutManager(new LinearLayoutManager(r5, 0, false));
        r0.w(ChangeFaceGiftItemInfo.class, b.f.a(r5));
        com.yy.weight.extensions.k.E(this);
        r8.b.setOnClickListener(new d(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = y.c(r9, this, true);
        goto L7
    }

    private final com.yy.hiyo.wallet.base.expiration.a getService() {
        return (com.yy.hiyo.wallet.base.expiration.a) this.h.getValue();
    }

    public static /* synthetic */ void r3(UserGiftExpirationView r0) {
        v3(r0);
    }

    public static /* synthetic */ void s3(UserGiftExpirationView r0, View r1) {
        t3(r0, r1);
    }

    private static final void t3(UserGiftExpirationView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r0.getService().getData().getJumpUrl());
    }

    private final void u3() {
        String r1 = null;
        if (getService().getData().getSelectUserData() != null) goto L8;
        com.yy.weight.extensions.k.E(this);
        i r0 = this.j;
        if (r0 == null) goto L7;
        r0.stop();
    L7:
        this.j = null;
        return;
    L8:
        com.yy.weight.extensions.k.Y(this);
        CircleImageView r2 = this.d.b;
        ChangeFaceUserData r3 = getService().getData().getSelectUserData();
        if (r3 == null) goto L13;
        UserInfoKS r4 = r3.getUserInfo();
        if (r4 == null) goto L13;
        r1 = r4.avatar;
    L13:
        float r5 = 20;
        g.C(r2, r1, w0.d(r5), w0.d(r5));
        ChangeFaceUserData r6 = getService().getData().getSelectUserData();
        if (r6 == null) goto L17;
        List<ChangeFaceGiftItemInfo> r7 = r6.getGiftList();
        if (r7 == null) goto L17;
    L18:
        this.i = r7;
        f r8 = this.f;
        Intrinsics.e(r7);
        r8.y(r7);
        this.f.notifyDataSetChanged();
        if (this.j != null) goto L26;
        i r9 = u.j(new c(this), 1000, true);
        this.j = r9;
        if (r9 == null) goto L23;
        r9.start();
    L23:
        w3();
        return;
    L26:
        return;
    L17:
        r7 = new ArrayList();
        goto L18
    }

    @KvoMethodAnnotation(name = "key_select_user", sourceClass = RoomChangeFaceMuduleData.class, thread = 1)
    private final void updateGiftExpiration(com.yy.base.event.kvo.b r2) {
        this.g.d(getService().getData().getSelectUserData());
        u3();
    }

    @KvoMethodAnnotation(name = "key_gift_expiration", sourceClass = ChangeFaceUserData.class, thread = 1)
    private final void updateGiftList(com.yy.base.event.kvo.b r1) {
        u3();
    }

    private static final void v3(UserGiftExpirationView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.w3();
    }

    private final void w3() {
        long r0 = getService().cO();
        List<ChangeFaceGiftItemInfo> r2 = this.i;
        if (r2 == null) goto L11;
        Iterator<T> r3 = r2.iterator();
        long r5 = 0;
    L6:
        if (r3.hasNext() == false) goto L13;
        ChangeFaceGiftItemInfo r7 = (ChangeFaceGiftItemInfo) r3.next();
        if (r7.getExpiration() > r0) goto L9;
        r7.setExpirationSecond(0);
        goto L6
    L9:
        r5 = r7.getExpiration();
        r7.setExpirationSecond(r7.getExpiration() - r0);
    L13:
        if ((r5 - r0) > 0) goto L25;
        m.l("UserGiftExpirationView", "updateExpiration stop", new Object[0]);
        i r1 = this.j;
        if (r1 == null) goto L17;
        r1.stop();
    L17:
        this.j = null;
        return;
    L25:
        return;
    L11:
        r5 = 0;
        goto L13
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g.a();
        i r0 = this.j;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        this.j = null;
    }

    public final void onHide() {
        this.k = false;
        this.g.a();
        i r0 = this.j;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        this.j = null;
    }

    public final void onShow() {
        this.k = true;
        this.g.d(getService().getData());
    }
}
