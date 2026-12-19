package com.yy.hiyo.channel.component.invite.pvp;

import android.os.Message;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.base.bean.invite.InviteData;
import com.yy.hiyo.channel.component.invite.InvitePanelFrom;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.mvp.base.PageMvpContext;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends com.yy.framework.core.k {

    @Nullable
    private WeakReference<com.yy.framework.core.ui.l> a;

    public static final class a implements com.yy.hiyo.channel.component.invite.a {
        final /* synthetic */ PvpInviteBehavior a;

        a(PvpInviteBehavior r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.invite.a
        @NotNull
        public List<com.yy.hiyo.channel.component.invite.b.a> a(@NotNull com.yy.hiyo.mvp.base.h r4) {
            Intrinsics.checkNotNullParameter(r4, "mvpContext");
            String r1 = this.a.b();
            e r2 = new e(r4);
            r2.setFriendInviteBehavior(this.a);
            r2.setFriendDataProvider(new com.yy.hiyo.channel.component.invite.pvp.a());
            Unit r5 = Unit.a;
            return r.r(new com.yy.hiyo.channel.component.invite.b.a[]{new com.yy.hiyo.channel.component.invite.b.a(r1, r2)});
        }

        @Override // com.yy.hiyo.channel.component.invite.a
        @Nullable
        public com.yy.weight.tablayout.e b() {
            return null;
        }
    }

    public o(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r6) {
        super.handleMessage(r6);
        boolean r0 = false;
        if (r6 != null) goto L5;
    L7:
        if (r0 == false) goto L17;
        AbstractWindow r1 = getCurrentWindow();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.framework.core.ui.DefaultWindow");
        DefaultWindow r2 = (DefaultWindow) r1;
        PageMvpContext r3 = PageMvpContext.k.c(r2);
        Object r7 = r6.obj;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack");
        PvpInviteBehavior r4 = new PvpInviteBehavior(r3, (IComGameCallAppCallBack) r7);
        r4.h(new InviteData());
        WeakReference<com.yy.framework.core.ui.l> r8 = this.a;
        if (r8 == null) goto L15;
        if (r8 == null) goto L12;
        com.yy.framework.core.ui.l r9 = r8.get();
    L13:
        if (r9 == null) goto L15;
        e0 r10 = r2.getPanelLayer();
        WeakReference<com.yy.framework.core.ui.l> r5 = this.a;
        Intrinsics.e(r5);
        r10.jc(r5.get(), true);
        goto L15
    L12:
        r9 = null;
    L15:
        com.yy.hiyo.channel.component.invite.b r11 = new com.yy.hiyo.channel.component.invite.b(r3, new a(r4));
        r11.setPanelFrom(InvitePanelFrom.CHANNEL_ACTIVITY);
        r2.getPanelLayer().xc(r11, true);
        this.a = new WeakReference(r11);
        return;
    L17:
        return;
    L5:
        if (r6.what != com.yy.appbase.a.d.q0) goto L7;
        r0 = true;
        goto L7
    }
}
