package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.RoomActivityMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActBookMsg;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.ActMsg;
import net.ihago.channel.srv.callact.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class a6 extends d<RoomActivityMsg> {

    @NotNull
    private final com.yy.hiyo.component.publicscreen.databinding.j r;

    public static final class a implements com.yy.appbase.service.callback.t {
        final /* synthetic */ a6 a;

        a(a6 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            UserInfoKS r6 = (UserInfoKS) kotlin.collections.r.j0(r5);
            if (r6 == null) goto L6;
            this.a.h0().f.setText(com.yy.base.utils.x0.l(R.string.tips_room_activity_published_msg, new Object[]{r6.nick}));
            return;
        }
    }

    public a6(@NotNull com.yy.hiyo.component.publicscreen.databinding.j r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        super(r3.b(), false);
        this.r = r3;
    }

    public static /* synthetic */ void e0(ActInfo r0, View r1) {
        g0(r0, r1);
    }

    private static final void g0(ActInfo r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$this_apply");
        String r2 = CommonExtensionsKt.h(r0.jump_url);
        if (r2 == null) goto L6;
        ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO(r2);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        f0((RoomActivityMsg) r1, r2);
    }

    public void f0(@Nullable RoomActivityMsg r5, int r6) {
        super.A(r5, r6);
        if (r5 == null) goto L20;
        ActMsg r7 = r5.getChannelActivityBean();
        if (r7 == null) goto L21;
        final ActInfo r8 = null;
        int r0 = r7.uri.intValue();
        if (r0 != Uri.UriActCreate.getValue()) goto L10;
        r8 = r7.act_create_msg.act_info;
        Intrinsics.e(r8);
        Long r9 = r8.uid;
        com.yy.appbase.service.g0 r1 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        Intrinsics.checkNotNullExpressionValue(r9, "creator");
        r1.EB(r9.longValue(), new a(this));
    L17:
        if (r8 == null) goto L22;
        com.yy.base.imageloader.g.Q(this.r.d, r8.cover);
        com.yy.base.imageloader.g.C(this.r.d, r8.cover, 30, 30);
        this.r.b().setOnClickListener(new z5(r8));
        return;
    L22:
        return;
    L10:
        if (r0 != Uri.UriActBook.getValue()) goto L13;
        ActBookMsg r10 = r7.act_book_msg;
        r8 = r10.act_info;
        String r11 = r10.book_user.nick;
        this.r.f.setText(com.yy.base.utils.x0.l(R.string.tips_room_activity_booked_msg, new Object[]{r11}));
        goto L17
    L13:
        if (r0 == Uri.UriActEnd.getValue()) goto L17;
        if (r0 == Uri.UriActCancel.getValue()) goto L17;
        Uri.UriActStart.getValue();
        goto L17
    L21:
        return;
    }

    @NotNull
    public final com.yy.hiyo.component.publicscreen.databinding.j h0() {
        return this.r;
    }
}
