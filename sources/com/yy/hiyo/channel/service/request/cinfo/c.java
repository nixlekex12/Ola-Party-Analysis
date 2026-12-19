package com.yy.hiyo.channel.service.request.cinfo;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.appbase.unifyconfig.config.c5;
import com.yy.appbase.unifyconfig.e;
import com.yy.base.taskexecutor.u;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @SourceDebugExtension
    public static final class a implements e<c5> {
        final /* synthetic */ com.yy.appbase.callback.b<List<GroupChatClassificationData>> a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.cinfo.c$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1734a implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;

            public RunnableC1734a(com.yy.appbase.callback.b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.appbase.callback.b r0 = this.a;
                if (r0 == null) goto L6;
                r0.W8(-1, "config is null", new Object[0]);
                return;
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;
            final /* synthetic */ ArrayList b;

            public b(com.yy.appbase.callback.b r1, ArrayList r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.appbase.callback.b r0 = this.a;
                if (r0 == null) goto L6;
                r0.O1(this.b, new Object[0]);
                return;
            }
        }

        a(com.yy.appbase.callback.b<List<GroupChatClassificationData>> r1) {
            this.a = r1;
        }

        public void a(@Nullable c5 r4) {
            UnifyConfig.INSTANCE.unregisterListener(BssCode.GROUP_CHAT_CLASSIFICATION, this);
            if (r4 == null) goto L5;
            List<GroupChatClassificationData> r5 = r4.a();
        L7:
            if (r5 != null) goto L14;
            com.yy.appbase.callback.b<List<GroupChatClassificationData>> r6 = this.a;
            if (u.O() == false) goto L12;
            if (r6 == null) goto L19;
            r6.W8(-1, "config is null", new Object[0]);
            return;
        L19:
            return;
        L12:
            Runnable r0 = new RunnableC1734a(r6);
        L13:
            u.W(r0);
            return;
        L14:
            ArrayList r1 = new ArrayList(r5);
            com.yy.appbase.callback.b<List<GroupChatClassificationData>> r7 = this.a;
            if (u.O() == false) goto L18;
            if (r7 == null) goto L22;
            r7.O1(r1, new Object[0]);
            return;
        L22:
            return;
        L18:
            r0 = new b(r7, r1);
            goto L13
        L5:
            r5 = null;
            goto L7
        }

        @Override // com.yy.appbase.unifyconfig.e
        public /* bridge */ /* synthetic */ void le(com.yy.appbase.unifyconfig.config.a r1) {
            a((c5) r1);
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<List<? extends GroupChatClassificationData>> {
        final /* synthetic */ int a;
        final /* synthetic */ com.yy.appbase.callback.b<GroupChatClassificationData> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ List a;
            final /* synthetic */ int b;
            final /* synthetic */ com.yy.appbase.callback.b c;

            public a(List r1, int r2, com.yy.appbase.callback.b r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                List r0 = this.a;
                if (r0 == null) goto L5;
                GroupChatClassificationData r1 = d.a(this.b, r0);
                if (u.O() == false) goto L11;
                this.c.O1(r1, new Object[0]);
                return;
            L11:
                u.W(new RunnableC1736c(this.c, r1));
                return;
            L5:
                if (u.O() == false) goto L7;
                this.c.W8(-1, "config is null", new Object[0]);
                return;
            L7:
                u.W(new RunnableC1735b(this.c));
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.cinfo.c$b$b, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1735b implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;

            public RunnableC1735b(com.yy.appbase.callback.b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.W8(-1, "config is null", new Object[0]);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.cinfo.c$b$c, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1736c implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;
            final /* synthetic */ GroupChatClassificationData b;

            public RunnableC1736c(com.yy.appbase.callback.b r1, GroupChatClassificationData r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.O1(this.b, new Object[0]);
            }
        }

        b(int r1, com.yy.appbase.callback.b<GroupChatClassificationData> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends GroupChatClassificationData> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            this.b.W8(r4, r5, new Object[]{r6});
        }

        public void a(@Nullable List<GroupChatClassificationData> r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            int r5 = this.a;
            com.yy.appbase.callback.b<GroupChatClassificationData> r0 = this.b;
            if (u.O() == false) goto L6;
            u.S(new a(r3, r5, r0));
            return;
        L6:
            if (r3 == null) goto L8;
            GroupChatClassificationData r6 = d.a(r5, r3);
            if (u.O() == false) goto L14;
            r0.O1(r6, new Object[0]);
            return;
        L14:
            u.W(new RunnableC1736c(r0, r6));
            return;
        L8:
            if (u.O() == false) goto L10;
            r0.W8(-1, "config is null", new Object[0]);
            return;
        L10:
            u.W(new RunnableC1735b(r0));
        }
    }

    public c() {
    }

    public final void a(@Nullable com.yy.appbase.callback.b<List<GroupChatClassificationData>> r4) {
        UnifyConfig.INSTANCE.getConfigData(BssCode.GROUP_CHAT_CLASSIFICATION, new a(r4));
    }

    @Nullable
    public final List<GroupChatClassificationData> b() {
        c5 r0 = (c5) UnifyConfig.INSTANCE.getConfigData(BssCode.GROUP_CHAT_CLASSIFICATION);
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.a();
    }

    public final void c(int r2, @NotNull com.yy.appbase.callback.b<GroupChatClassificationData> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        a(new b(r2, r3));
    }

    @Nullable
    public final GroupChatClassificationData d(int r2) {
        List<GroupChatClassificationData> r0 = b();
        if (r0 != null) goto L7;
        return null;
    L7:
        return d.a(r2, r0);
    }
}
