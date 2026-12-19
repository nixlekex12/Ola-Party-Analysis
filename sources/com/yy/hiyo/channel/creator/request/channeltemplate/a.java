package com.yy.hiyo.channel.creator.request.channeltemplate;

import androidx.annotation.NonNull;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.cbase.e;
import com.yy.hiyo.channel.creator.bean.ChannelTemplateData;
import com.yy.hiyo.channel.creator.bean.ChannelTemplatePartyData;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ChannelTemplate;
import net.ihago.channel.srv.mgr.ChannelTemplatePartyInfo;
import net.ihago.channel.srv.mgr.GetChannelTemplateReq;
import net.ihago.channel.srv.mgr.GetChannelTemplateRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends com.yy.hiyo.channel.base.a {

    @NotNull
    private final String b;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.creator.request.channeltemplate.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1385a extends k<GetChannelTemplateRes> {
        final /* synthetic */ a g;
        final /* synthetic */ long h;
        final /* synthetic */ com.yy.appbase.callback.b<List<ChannelTemplateData>> i;

        C1385a(a r1, long r2, com.yy.appbase.callback.b<List<ChannelTemplateData>> r4) {
            this.g = r1;
            this.h = r2;
            this.i = r4;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetChannelTemplateRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            m.d(a.p(this.g), "request onError code: " + r6 + " , reason: " + r5, new Object[0]);
            com.yy.appbase.callback.b<List<ChannelTemplateData>> r0 = this.i;
            if (r5 != null) goto L5;
            r5 = "";
        L5:
            r0.W8(r6, r5, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetChannelTemplateRes) r1, r2, r4);
        }

        public void x(@NotNull GetChannelTemplateRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            super.w(r5, r6, r8);
            m.l(a.p(this.g), "request onResponse code: " + r6 + " , msg: " + r8, new Object[0]);
            if (r.u(r6) == false) goto L16;
            long r7 = this.h;
            Long r9 = r5.version;
            if (r9 != null) goto L8;
        L10:
            a r10 = this.g;
            Long r11 = r5.version;
            Intrinsics.checkNotNullExpressionValue(r11, "res.version");
            a.r(r10, r11.longValue());
            List<ChannelTemplate> r12 = r5.channel_templates;
            Intrinsics.checkNotNullExpressionValue(r12, "res.channel_templates");
            a r13 = this.g;
            ArrayList r14 = new ArrayList(kotlin.collections.r.w(r12, 10));
            Iterator<T> r15 = r12.iterator();
        L12:
            if (r15.hasNext() == false) goto L14;
            ChannelTemplate r16 = (ChannelTemplate) r15.next();
            Intrinsics.checkNotNullExpressionValue(r16, "it");
            r14.add(a.q(r13, r16));
            goto L12
        L14:
            List<ChannelTemplateData> r17 = r14;
        L15:
            this.i.O1(r17, new Object[0]);
            return;
        L8:
            if (r7 != r9.longValue()) goto L10;
            r17 = kotlin.collections.r.m();
            goto L15
        L16:
            com.yy.appbase.callback.b<List<ChannelTemplateData>> r18 = this.i;
            int r19 = (int) r6;
            if (r8 != null) goto L19;
            r8 = "";
        L19:
            r18.W8(r19, r8, new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ long a;

        public b(long r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            e.b.putLong("key_last_channel_template_ver", this.a);
        }
    }

    public a() {
        this.b = "ChannelTemplateRequestManager";
    }

    public static final /* synthetic */ String p(a r0) {
        return r0.b;
    }

    public static final /* synthetic */ ChannelTemplateData q(a r0, ChannelTemplate r1) {
        return r0.t(r1);
    }

    public static final /* synthetic */ void r(a r0, long r1) {
        r0.v(r1);
    }

    private final long s() {
        return e.b.getLong("key_last_channel_template_ver", 0);
    }

    private final ChannelTemplateData t(ChannelTemplate r11) {
        List<ChannelTemplatePartyInfo> r0 = r11.party_infos;
        Intrinsics.checkNotNullExpressionValue(r0, "template.party_infos");
        ArrayList r9 = new ArrayList(kotlin.collections.r.w(r0, 10));
        Iterator<T> r1 = r0.iterator();
    L3:
        String r2 = "";
        if (r1.hasNext() == false) goto L16;
        ChannelTemplatePartyInfo r3 = (ChannelTemplatePartyInfo) r1.next();
        String r4 = r3.icon;
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        String r5 = r3.room_name;
        if (r5 != null) goto L11;
        r5 = "";
    L11:
        String r6 = r3.text;
        if (r6 == null) goto L15;
        r2 = r6;
    L15:
        r9.add(new ChannelTemplatePartyData(r4, r5, r2));
        goto L3
    L16:
        String r7 = r11.id;
        if (r7 != null) goto L19;
        String r8 = "";
    L20:
        String r10 = r11.icon;
        if (r10 != null) goto L23;
        String r12 = "";
    L24:
        String r13 = r11.title;
        if (r13 != null) goto L27;
        String r14 = "";
    L28:
        String r15 = r11.abstract_;
        if (r15 != null) goto L31;
        String r16 = "";
    L32:
        String r17 = r11.text1;
        if (r17 != null) goto L35;
        String r18 = "";
    L36:
        String r19 = r11.text2;
        if (r19 != null) goto L39;
        String r20 = "";
    L41:
        return new ChannelTemplateData(r8, r12, r14, r16, r18, r20, r9);
    L39:
        r20 = r19;
        goto L41
    L35:
        r18 = r17;
        goto L36
    L31:
        r16 = r15;
        goto L32
    L27:
        r14 = r13;
        goto L28
    L23:
        r12 = r10;
        goto L24
    L19:
        r8 = r7;
        goto L20
    }

    private final void v(long r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new b(r5), 0, r0.a());
    }

    public final void u(@NonNull @NotNull com.yy.appbase.callback.b<List<ChannelTemplateData>> r6) {
        Intrinsics.checkNotNullParameter(r6, "callback");
        long r0 = s();
        GetChannelTemplateReq r2 = new GetChannelTemplateReq.Builder().version(Long.valueOf(r0)).build();
        r.o().H(r2, new C1385a(this, r0, r6));
    }
}
