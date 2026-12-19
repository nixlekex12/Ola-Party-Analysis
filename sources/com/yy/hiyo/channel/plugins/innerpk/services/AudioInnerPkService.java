package com.yy.hiyo.channel.plugins.innerpk.services;

import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.g;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.l;
import com.yy.hiyo.channel.plugins.innerpk.services.data.AudioInnerPkDataImpl;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.innerpk.ExitPkReq;
import net.ihago.channel.srv.innerpk.ExitPkRes;
import net.ihago.channel.srv.innerpk.GetConfigReq;
import net.ihago.channel.srv.innerpk.GetConfigRes;
import net.ihago.channel.srv.innerpk.GetEntryReq;
import net.ihago.channel.srv.innerpk.GetEntryRes;
import net.ihago.channel.srv.innerpk.GetStatusReq;
import net.ihago.channel.srv.innerpk.GetStatusRes;
import net.ihago.channel.srv.innerpk.JoinReq;
import net.ihago.channel.srv.innerpk.JoinRes;
import net.ihago.channel.srv.innerpk.PunishText;
import net.ihago.channel.srv.innerpk.StartPkReq;
import net.ihago.channel.srv.innerpk.StartPkRes;
import net.ihago.channel.srv.innerpk.Status;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class AudioInnerPkService extends com.yy.hiyo.channel.plugins.innerpk.services.b {

    @NotNull
    private final j d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private volatile String g;

    @Nullable
    private com.yy.hiyo.pk.base.audio.e h;

    public static final class a extends k<ExitPkRes> {
        final /* synthetic */ Function2<Integer, String, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super Integer, ? super String, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ExitPkRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            Function2<Integer, String, Unit> r0 = this.g;
            if (r0 == null) goto L5;
            r0.invoke(Integer.valueOf(r4), r3);
        L5:
            m.d("FTA_InnerPk_Data", "ExitPkReq error code=" + r4 + ", reason=" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ExitPkRes) r1, r2, r4);
        }

        public void x(@NotNull ExitPkRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            Function2<Integer, String, Unit> r4 = this.g;
            if (r4 == null) goto L6;
            r4.invoke(Integer.valueOf((int) r3), r5);
        L6:
            if (r.u(r3) == true) goto L9;
            m.d("FTA_InnerPk_Data", "ExitPkReq error code=" + r3 + ", reason=" + r5, new Object[0]);
            return;
        }
    }

    @SourceDebugExtension
    public static final class b extends k<GetConfigRes> {
        final /* synthetic */ n<g, Long, String, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        b(n<? super g, ? super Long, ? super String, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            this.g.invoke(null, Long.valueOf(r5), r4);
            m.d("FTA_InnerPk_Data", "GetConfigReq error code=" + r5 + ", reason=" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetConfigRes) r1, r2, r4);
        }

        public void x(@NotNull GetConfigRes r27, long r28, @Nullable String r30) {
            Intrinsics.checkNotNullParameter(r27, "res");
            super.w(r27, r28, r30);
            if (r.u(r28) == false) goto L12;
            List<PunishText> r1 = r27.punish_texts;
            Intrinsics.checkNotNullExpressionValue(r1, "res.punish_texts");
            ArrayList r3 = new ArrayList(kotlin.collections.r.w(r1, 10));
            Iterator<T> r2 = r1.iterator();
        L6:
            if (r2.hasNext() == false) goto L9;
            PunishText r4 = (PunishText) r2.next();
            String r6 = r4.id;
            Intrinsics.checkNotNullExpressionValue(r6, "it.id");
            String r7 = r4.text;
            Intrinsics.checkNotNullExpressionValue(r7, "it.text");
            r3.add(new l(r6, r7, false, 4, null));
            goto L6
        L9:
            if (r3.isEmpty() == false) goto L11;
            r3 = new ArrayList();
            String r8 = x0.k(R.string.tips_default_punish);
            Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.tips_default_punish)");
            r3.add(new l("99999", r8, false, 4, null));
        L11:
            this.g.invoke(new g(300, false, 0, 0, r3, 0, 0, 0, null, null, 1006, null), Long.valueOf(r28), r30);
            return;
        L12:
            this.g.invoke(null, Long.valueOf(r28), r30);
            m.d("FTA_InnerPk_Data", "GetConfigReq error code=" + r28 + ", reason=" + r30, new Object[0]);
        }
    }

    public static final class c extends k<GetEntryRes> {
        final /* synthetic */ n<Long, String, Boolean, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        c(n<? super Long, ? super String, ? super Boolean, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetEntryRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            m.d("FTA_InnerPk_Data", "GetEntryReq error code=" + r5 + ", reason=" + r4, new Object[0]);
            n<Long, String, Boolean, Unit> r0 = this.g;
            if (r0 == null) goto L6;
            r0.invoke(Long.valueOf(r5), r4, Boolean.FALSE);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetEntryRes) r1, r2, r4);
        }

        public void x(@NotNull GetEntryRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            super.w(r4, r5, r7);
            n<Long, String, Boolean, Unit> r0 = this.g;
            if (r0 == null) goto L6;
            Long r1 = Long.valueOf(r5);
            Boolean r6 = r4.show;
            Intrinsics.checkNotNullExpressionValue(r6, "res.show");
            r0.invoke(r1, r7, r6);
        L6:
            if (r.u(r5) == true) goto L9;
            m.d("FTA_InnerPk_Data", "GetEntryReq error code=" + r5 + ", reason=" + r7, new Object[0]);
            return;
        }
    }

    public static final class d extends k<JoinRes> {
        final /* synthetic */ AudioInnerPkService g;
        final /* synthetic */ String h;
        final /* synthetic */ n<Integer, String, Long, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        d(AudioInnerPkService r1, String r2, n<? super Integer, ? super String, ? super Long, Unit> r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((JoinRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            m.d("FTA_InnerPk_Data", "JoinReq error code=" + r5 + ", reason=" + r4, new Object[0]);
            n<Integer, String, Long, Unit> r0 = this.i;
            if (r0 == null) goto L6;
            r0.invoke(Integer.valueOf(r5), r4, 0L);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((JoinRes) r1, r2, r4);
        }

        public void x(@NotNull JoinRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (r.u(r4) == false) goto L8;
            AudioInnerPkDataImpl r5 = (AudioInnerPkDataImpl) AudioInnerPkService.fi(this.g).get(this.h);
            if (r5 == null) goto L9;
            r5.setOwnIsJoin(true);
        L9:
            n<Integer, String, Long, Unit> r7 = this.i;
            if (r7 == null) goto L13;
            r7.invoke(Integer.valueOf((int) r4), r6, 0L);
            return;
        L13:
            return;
        L8:
            m.d("FTA_InnerPk_Data", "JoinReq error code=" + r4 + ", reason=" + r6, new Object[0]);
            goto L9
        }
    }

    public static final class e extends k<GetStatusRes> {
        final /* synthetic */ AudioInnerPkService g;
        final /* synthetic */ n<Integer, String, com.yy.hiyo.pk.base.audio.bean.n, Unit> h;
        final /* synthetic */ String i;

        /* JADX WARN: Multi-variable type inference failed */
        e(AudioInnerPkService r1, n<? super Integer, ? super String, ? super com.yy.hiyo.pk.base.audio.bean.n, Unit> r2, String r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            AudioInnerPkService.gi(this.g, "");
            n<Integer, String, com.yy.hiyo.pk.base.audio.bean.n, Unit> r0 = this.h;
            if (r0 == null) goto L5;
            r0.invoke(Integer.valueOf(r5), r4, null);
        L5:
            m.d("FTA_InnerPk_Data", "GetStatusReq error code=" + r5 + ", reason=" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetStatusRes) r1, r2, r4);
        }

        public void x(@NotNull GetStatusRes r12, long r13, @Nullable String r15) {
            Intrinsics.checkNotNullParameter(r12, "res");
            super.w(r12, r13, r15);
            AudioInnerPkService.gi(this.g, "");
            if (r.u(r13) == false) goto L12;
            Status r14 = r12.status;
            AudioInnerPkService r0 = this.g;
            String r4 = this.i;
            com.yy.hiyo.pk.base.audio.e r5 = AudioInnerPkService.ci(r0);
            if (r5 != null) goto L7;
        L9:
            n<Integer, String, com.yy.hiyo.pk.base.audio.bean.n, Unit> r16 = this.h;
            if (r16 == null) goto L17;
            r16.invoke(Integer.valueOf((int) r13), r15, null);
            return;
        L17:
            return;
        L7:
            if (Intrinsics.c(r5.x(), r4) == false) goto L9;
            int r6 = r0.Nh(r4).getPkState();
            String r7 = r0.Nh(r4).getPkId();
            com.yy.hiyo.pk.base.audio.bean.l r8 = com.yy.hiyo.pk.base.audio.bean.l.a;
            Integer r9 = r14.state;
            Intrinsics.checkNotNullExpressionValue(r9, "status.state");
            int r10 = r8.a(r9.intValue());
            m.l("FTA_InnerPk_Data", "GetStatusReq: lastState>" + r6 + ", state>" + r10 + ", left>" + r14.teams.left.users + ", right>" + r14.teams.right.users + ", pkFinishTime " + r14.pk_finish_timestamp, new Object[0]);
            AudioInnerPkDataImpl r1 = r0.Nh(r4);
            Intrinsics.checkNotNullExpressionValue(r14, "status");
            r1.transform(r14);
            String r17 = r14.pk_id;
            Intrinsics.checkNotNullExpressionValue(r17, "status.pk_id");
            r5.a(r7, r17, r6, r10);
            goto L9
        L12:
            n<Integer, String, com.yy.hiyo.pk.base.audio.bean.n, Unit> r18 = this.h;
            if (r18 == null) goto L15;
            r18.invoke(Integer.valueOf((int) r12.result.errcode.longValue()), r12.result.errmsg, null);
        L15:
            m.d("FTA_InnerPk_Data", "GetStatusReq error code=" + ((int) r12.result.errcode.longValue()) + ", reason=" + r12.result.errmsg, new Object[0]);
        }
    }

    public static final class f extends k<StartPkRes> {
        final /* synthetic */ Function2<Integer, String, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        f(Function2<? super Integer, ? super String, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((StartPkRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            Function2<Integer, String, Unit> r0 = this.g;
            if (r0 == null) goto L5;
            r0.invoke(Integer.valueOf(r4), r3);
        L5:
            m.d("FTA_InnerPk_Data", "StartPkReq error code=" + r4 + ", reason=" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((StartPkRes) r1, r2, r4);
        }

        public void x(@NotNull StartPkRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            Function2<Integer, String, Unit> r4 = this.g;
            if (r4 == null) goto L6;
            r4.invoke(Integer.valueOf((int) r3), r5);
        L6:
            if (r.u(r3) == true) goto L9;
            m.d("FTA_InnerPk_Data", "StartPkReq error code=" + r3 + ", reason=" + r5, new Object[0]);
            return;
        }
    }

    public AudioInnerPkService(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.d = r2;
        this.f = kotlin.k.b(AudioInnerPkService$mData$2.INSTANCE);
        this.g = "";
    }

    private final void Q0(String r3) {
        if (hi().containsKey(r3) == false) goto L6;
        hi().remove(r3);
        m.l("FTA_InnerPk_Data", "resetData cid: " + r3, new Object[0]);
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.pk.base.audio.e ci(AudioInnerPkService r0) {
        return r0.h;
    }

    public static final /* synthetic */ LinkedHashMap fi(AudioInnerPkService r0) {
        return r0.hi();
    }

    public static final /* synthetic */ void gi(AudioInnerPkService r0, String r1) {
        r0.g = r1;
    }

    private final LinkedHashMap<String, AudioInnerPkDataImpl> hi() {
        return (LinkedHashMap) this.f.getValue();
    }

    @Override // com.yy.hiyo.pk.base.audio.d
    public void K1(@NotNull String r4, @Nullable n<? super Integer, ? super String, ? super Long, Unit> r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        m.l("FTA_InnerPk_Data", "JoinReq cid=" + r4, new Object[0]);
        r.o().N(r4, new JoinReq.Builder().pk_id(Nh(r4).getPkId()).team_flag(Integer.valueOf(r6)).build(), new d(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.plugins.innerpk.services.b
    @NotNull
    public AudioInnerPkDataImpl Nh(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        if (hi().containsKey(r3) == true) goto L5;
        hi().put(r3, new AudioInnerPkDataImpl(r3));
    L5:
        AudioInnerPkDataImpl r4 = hi().get(r3);
        Intrinsics.e(r4);
        return r4;
    }

    @Override // com.yy.hiyo.channel.plugins.innerpk.services.b
    public void Th(@NotNull String r4, @Nullable Function2<? super Integer, ? super String, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        ExitPkReq r0 = new ExitPkReq.Builder().build();
        r.o().N(r4, r0, new a(r5));
    }

    @Override // com.yy.hiyo.channel.plugins.innerpk.services.b
    public void Wh(@NotNull String r4, @NotNull n<? super g, ? super Long, ? super String, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "callback");
        GetConfigReq r0 = new GetConfigReq.Builder().build();
        r.o().N(r4, r0, new b(r5));
    }

    @Override // com.yy.hiyo.channel.plugins.innerpk.services.b
    public void Zh(@NotNull String r4, @Nullable n<? super Long, ? super String, ? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        GetEntryReq r0 = new GetEntryReq.Builder().cid(r4).build();
        r.o().N(r4, r0, new c(r5));
    }

    @Override // com.yy.hiyo.channel.plugins.innerpk.services.b
    public void bi(@NotNull String r2, @NotNull String r3, long r4, @NotNull String r6, boolean r7, @Nullable Function2<? super Integer, ? super String, Unit> r8) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "punishText");
        Intrinsics.checkNotNullParameter(r6, "punishId");
        StartPkReq r5 = new StartPkReq.Builder().custom_punish_text(r3).pk_seconds(Long.valueOf(r4)).punish_id(r6).play_again(Boolean.valueOf(r7)).build();
        r.o().N(r2, r5, new f(r8));
    }

    @Override // com.yy.hiyo.pk.base.audio.d
    public void g1(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.hiyo.pk.base.audio.e r0 = this.h;
        if (r0 != null) goto L5;
    L7:
        Q0(r2);
        return;
    L5:
        if (Intrinsics.c(r0.x(), r2) == false) goto L7;
        this.h = null;
        goto L7
    }

    @Override // com.yy.hiyo.pk.base.audio.d
    public void he(@NotNull com.yy.hiyo.pk.base.audio.e r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.h = r2;
    }

    @Override // com.yy.hiyo.pk.base.audio.d
    public void n7(@NotNull String r4, @Nullable n<? super Integer, ? super String, ? super com.yy.hiyo.pk.base.audio.bean.n, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        if (Intrinsics.c(r4, this.g) == false) goto L6;
        m.l("FTA_InnerPk_Data", "getPkStatus mRequestingStatusCid: " + r4 + ", return", new Object[0]);
        return;
    L6:
        this.g = r4;
        r.o().N(r4, new GetStatusReq.Builder().build(), new e(this, r5, r4));
    }
}
