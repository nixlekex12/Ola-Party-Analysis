package com.yy.hiyo.channel.plugins.audiopk.invite.data;

import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.roompk.GetConfigRes;
import net.ihago.channel.srv.roompk.InviteListRes;
import net.ihago.channel.srv.roompk.PunishText;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AudioPkInviteDataManager {

    @NotNull
    private h a;

    @SourceDebugExtension
    public static final class a implements a0 {
        final /* synthetic */ InviteListRes a;
        final /* synthetic */ AudioPkInviteDataManager b;
        final /* synthetic */ Function1<Boolean, Unit> c;
        final /* synthetic */ boolean d;

        /* JADX WARN: Multi-variable type inference failed */
        a(InviteListRes r1, AudioPkInviteDataManager r2, Function1<? super Boolean, Unit> r3, boolean r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r2, @Nullable String r3, @Nullable String r4) {
            m.l("FTAPkInviteDataManager", "getUserInfo is Empty!", new Object[0]);
            if (AudioPkInviteDataManager.a(this.b).b().f() != null) goto L5;
            AudioPkInviteDataManager.a(this.b).b().n(new f(new ArrayList(), new r.d()));
        L5:
            this.c.invoke(Boolean.valueOf(this.d));
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r13, @Nullable List<UserInfoKS> r14) {
            if (r14 != null) goto L4;
        L15:
            m.l("FTAPkInviteDataManager", "getUserInfo is Empty!", new Object[0]);
            if (AudioPkInviteDataManager.a(this.b).b().f() != null) goto L18;
            AudioPkInviteDataManager.a(this.b).b().n(new f(new ArrayList(), new r.d()));
        L18:
            this.c.invoke(Boolean.valueOf(this.d));
            return;
        L4:
            if ((!r14.isEmpty()) == false) goto L15;
            ArrayList r15 = new ArrayList(kotlin.collections.r.w(r14, 10));
            Iterator<T> r16 = r14.iterator();
        L7:
            if (r16.hasNext() == false) goto L9;
            UserInfoKS r0 = (UserInfoKS) r16.next();
            long r2 = r0.uid;
            String r4 = r0.nick;
            Intrinsics.checkNotNullExpressionValue(r4, "it.nick");
            String r5 = r0.avatar;
            Intrinsics.checkNotNullExpressionValue(r5, "it.avatar");
            r15.add(new k(r2, r4, r5, 0, null, null, 48, null));
            goto L7
        L9:
            r.d r17 = r.y(this.a.page);
            ArrayList r1 = new ArrayList();
            f r3 = AudioPkInviteDataManager.a(this.b).b().f();
            if (r3 == null) goto L14;
            List<k> r6 = r3.b();
            if (r6 == null) goto L14;
            r1.addAll(r6);
        L14:
            r1.addAll(r15);
            Intrinsics.checkNotNullExpressionValue(r17, "page");
            AudioPkInviteDataManager.a(this.b).b().n(new f(r1, r17));
            goto L18
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    public AudioPkInviteDataManager() {
        this.a = new h();
    }

    public static final /* synthetic */ h a(AudioPkInviteDataManager r0) {
        return r0.a;
    }

    private final void b(InviteListRes r4, boolean r5, Function1<? super Boolean, Unit> r6) {
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r4.uids, new a(r4, this, r6, r5));
    }

    @NotNull
    public final h c() {
        return this.a;
    }

    public final void d(long r18, @Nullable GetConfigRes r20, @NotNull i r21) {
        Intrinsics.checkNotNullParameter(r21, "ownerIncomeInfo");
        if (r.u(r18) == false) goto L14;
        if (r20 == null) goto L14;
        List<PunishText> r2 = r20.punish_text;
        Intrinsics.checkNotNullExpressionValue(r2, "res.punish_text");
        ArrayList r3 = new ArrayList(kotlin.collections.r.w(r2, 10));
        Iterator<T> r4 = r2.iterator();
    L7:
        if (r4.hasNext() == false) goto L10;
        PunishText r5 = (PunishText) r4.next();
        String r6 = r5.punish_id;
        Intrinsics.checkNotNullExpressionValue(r6, "it.punish_id");
        String r7 = r5.text;
        Intrinsics.checkNotNullExpressionValue(r7, "it.text");
        r3.add(new l(r6, r7, false, 4, null));
        goto L7
    L10:
        if (r3.isEmpty() == false) goto L12;
        ArrayList r8 = new ArrayList();
        String r9 = x0.k(R.string.tips_default_punish);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.tips_default_punish)");
        r8.add(new l("99999", r9, false, 4, null));
        ArrayList r11 = r8;
    L13:
        long r10 = r20.pk_seconds.intValue();
        Boolean r12 = r20.match_entry.show;
        Intrinsics.checkNotNullExpressionValue(r12, "res.match_entry.show");
        boolean r13 = r12.booleanValue();
        long r14 = 1000;
        long r15 = r20.match_entry.match_entry_time.begin.longValue() * r14;
        long r16 = r14 * r20.match_entry.match_entry_time.end.longValue();
        Integer r17 = r20.invite_seconds;
        Intrinsics.checkNotNullExpressionValue(r17, "res.invite_seconds");
        int r19 = r17.intValue();
        Integer r22 = r20.surrender_seconds;
        Intrinsics.checkNotNullExpressionValue(r22, "res.surrender_seconds");
        int r110 = r22.intValue();
        Integer r23 = r20.match_seconds;
        Intrinsics.checkNotNullExpressionValue(r23, "res.match_seconds");
        this.a.a().n(new g(r10, r13, r15, r16, r11, r19, r110, r23.intValue(), r20.match_invite_switch, r21));
        com.yy.appbase.safelivedata.a<LoadState> r1 = this.a.c();
        LoadState r24 = LoadState.SUCCESS;
    L15:
        r1.n(r24);
        return;
    L12:
        r11 = r3;
    L14:
        r1 = this.a.c();
        r24 = LoadState.FAIL;
        goto L15
    }

    public final void e(long r1, @Nullable InviteListRes r3) {
        if (r.u(r1) == false) goto L6;
        if (r3 == null) goto L6;
        this.a.b().q(null);
        b(r3, false, AudioPkInviteDataManager$updateInviteData$1.INSTANCE);
        return;
    L6:
        this.a.b().n(null);
    }

    public final void f(long r2, @Nullable InviteListRes r4, @NotNull Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        if (r.u(r2) == false) goto L6;
        if (r4 == null) goto L6;
        b(r4, true, r5);
        return;
    L6:
        r5.invoke(Boolean.TRUE);
    }
}
