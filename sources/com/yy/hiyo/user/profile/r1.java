package com.yy.hiyo.user.profile;

import android.os.SystemClock;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.user.profile.bean.ChannelExtInfo;
import com.yy.hiyo.user.profile.bean.ModelData;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class r1 {

    @NotNull
    public static final a e = null;
    private final long a;

    @NotNull
    private final String b;

    @NotNull
    private final ModelData c;
    private long d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final r1 a(long r2) {
            return new r1(r2);
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.channel.base.l.f {
        final /* synthetic */ r1 a;

        b(r1 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r5, @Nullable Exception r6) {
            com.yy.base.logger.m.l(r1.a(this.a), "requestDatas onError uid:" + this.a.f() + " e:" + r5 + ", e:" + r6, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(@Nullable ArrayList<MyJoinChannelItem> r12) {
            com.yy.base.logger.m.l(r1.a(this.a), "requestDatas uid:" + this.a.f() + ", success, data:" + r12, new Object[0]);
            if (com.yy.base.utils.r.f(r12) == false) goto L5;
            this.a.e().setValue("rawChannels", new ArrayList());
            return;
        L5:
            Intrinsics.e(r12);
            r1 r0 = this.a;
            ArrayList r3 = new ArrayList();
            Iterator<T> r13 = r12.iterator();
            com.yy.hiyo.user.profile.bean.b r5 = null;
            int r6 = 0;
        L7:
            if (r13.hasNext() == false) goto L35;
            Object r7 = r13.next();
            int r8 = r6 + 1;
            if (r6 >= 0) goto L11;
            kotlin.collections.r.v();
        L11:
            MyJoinChannelItem r9 = (MyJoinChannelItem) r7;
            if (r9.isPrivate == true) goto L27;
            ChannelPluginData r10 = r9.mPluginData;
            boolean r11 = true;
            if (r10 != null) goto L16;
        L18:
            r11 = false;
        L19:
            if (r11 == false) goto L27;
            if (r9.isFamily() == true) goto L27;
            String r14 = r9.cid;
            Intrinsics.checkNotNullExpressionValue(r14, "it\n                                        .cid");
            com.yy.hiyo.user.profile.bean.b r15 = new com.yy.hiyo.user.profile.bean.b(r14, r9, new ChannelExtInfo());
            if (Intrinsics.c("hago.family", r9.source) == false) goto L26;
            r5 = r15;
        L26:
            r1.b(r0, r15);
        L32:
            if (r15 == null) goto L34;
            r3.add(r15);
        L34:
            r6 = r8;
            goto L7
        L16:
            if (r10.mode != 1) goto L18;
        L27:
            String r16 = r1.a(r0);
            StringBuilder r17 = new StringBuilder();
            r17.append("channel:");
            r17.append(r9.cid);
            r17.append(" not add!!! pri:");
            r17.append(r9.isPrivate);
            r17.append(", mode:");
            ChannelPluginData r18 = r9.mPluginData;
            if (r18 == null) goto L30;
            Integer r19 = Integer.valueOf(r18.mode);
        L31:
            r17.append(r19);
            com.yy.base.logger.m.l(r16, r17.toString(), new Object[0]);
            r15 = null;
            goto L32
        L30:
            r19 = null;
            goto L31
        L35:
            r1 r110 = this.a;
            r110.e().setValue("rawChannels", r3);
            if (r5 == null) goto L43;
            r1.c(r110, r5.a(), r110.f(), r5);
            return;
        }
    }

    public static final class c implements com.yy.appbase.callback.b<com.yy.hiyo.channel.base.bean.z> {
        final /* synthetic */ r1 a;
        final /* synthetic */ long b;
        final /* synthetic */ String c;
        final /* synthetic */ com.yy.hiyo.user.profile.bean.b d;

        c(r1 r1, long r2, String r4, com.yy.hiyo.user.profile.bean.b r5) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.base.bean.z r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            com.yy.base.logger.m.l(r1.a(this.a), "requestFamilyInfo uid:" + this.b + ", cid:" + this.c + ", item:" + this.d + ", fail:" + r4 + ", msg:" + r5, new Object[0]);
        }

        public void a(@Nullable com.yy.hiyo.channel.base.bean.z r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            com.yy.base.logger.m.l(r1.a(this.a), "requestFamilyInfo uid:" + this.b + ", cid:" + this.c + ", item:" + this.d + ", success:" + r4, new Object[0]);
            this.d.b().setValue("rawChannels", r4);
        }
    }

    static {
        e = new a(null);
    }

    public r1(long r1) {
        this.a = r1;
        this.b = "ProfileChannelModel";
        this.c = new ModelData();
    }

    public static final /* synthetic */ String a(r1 r0) {
        return r0.b;
    }

    public static final /* synthetic */ void b(r1 r0, com.yy.hiyo.user.profile.bean.b r1) {
        r0.g(r1);
    }

    public static final /* synthetic */ void c(r1 r0, String r1, long r2, com.yy.hiyo.user.profile.bean.b r4) {
        r0.i(r1, r2, r4);
    }

    private final void g(com.yy.hiyo.user.profile.bean.b r3) {
        MyJoinChannelItem r0 = r3.c();
        int r1 = r0.secondType;
        if (r1 != 0) goto L9;
        r1 = r0.firstType;
        if (r1 != 0) goto L9;
        r1 = 0;
    L9:
        GroupChatClassificationData r2 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).Lg(r1);
        r3.b().setValue("category", r2);
    }

    private final void i(String r9, long r10, com.yy.hiyo.user.profile.bean.b r12) {
        com.yy.base.logger.m.l(this.b, "requestFamilyInfo uid:" + r10 + ", cid:" + r9 + ", item:" + r12 + ", start", new Object[0]);
        com.yy.hiyo.channel.base.service.g0 r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r9).E3();
        if (r0 == null) goto L6;
        r0.t6(r10, new c(this, r10, r9, r12));
        return;
    }

    public final void d() {
    }

    @NotNull
    public final ModelData e() {
        return this.c;
    }

    public final long f() {
        return this.a;
    }

    @NotNull
    public final ModelData h(@NotNull com.yy.appbase.callback.b<ModelData> r8) {
        Intrinsics.checkNotNullParameter(r8, "callback");
        long r0 = SystemClock.elapsedRealtime();
        long r2 = r0 - this.d;
        com.yy.base.logger.m.l(this.b, "requestDatas uid:" + this.a + ", gap:" + r2, new Object[0]);
        if (r2 <= 2000) goto L5;
        this.d = r0;
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).Aa(this.a, new com.yy.hiyo.channel.base.l.i(true, 2), new b(this));
        return this.c;
    L5:
        return this.c;
    }
}
