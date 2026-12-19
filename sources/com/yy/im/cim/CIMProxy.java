package com.yy.im.cim;

import android.content.Context;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kmm.com.hummer.im._internals.log.HummerLog;
import kmm.com.hummer.im.service.MQService;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class CIMProxy {

    @NotNull
    public static final CIMProxy a = null;

    @NotNull
    private static com.yy.im.cim.a b;

    public static final enum ChannelState extends Enum<ChannelState> {
        private static final /* synthetic */ ChannelState[] $VALUES = null;
        public static final ChannelState Connected = null;
        public static final ChannelState Connecting = null;
        public static final ChannelState Disconnected = null;

        private static final /* synthetic */ ChannelState[] $values() {
            return new ChannelState[]{Disconnected, Connecting, Connected};
        }

        static {
            Disconnected = new ChannelState("Disconnected", 0);
            Connecting = new ChannelState("Connecting", 1);
            Connected = new ChannelState("Connected", 2);
            $VALUES = $values();
        }

        private ChannelState(String r1, int r2) {
            super(r1, r2);
        }

        public static ChannelState valueOf(String r1) {
            return (ChannelState) Enum.valueOf(ChannelState.class, r1);
        }

        public static ChannelState[] values() {
            return (ChannelState[]) $VALUES.clone();
        }
    }

    public static final enum FetchStrategy extends Enum<FetchStrategy> {
        private static final /* synthetic */ FetchStrategy[] $VALUES = null;
        public static final FetchStrategy Continuously = null;
        public static final FetchStrategy IgnoreBefore = null;
        public static final FetchStrategy ReloadHistories = null;
        public static final FetchStrategy SkipFetched = null;

        private static final /* synthetic */ FetchStrategy[] $values() {
            return new FetchStrategy[]{Continuously, SkipFetched, ReloadHistories, IgnoreBefore};
        }

        static {
            Continuously = new FetchStrategy("Continuously", 0);
            SkipFetched = new FetchStrategy("SkipFetched", 1);
            ReloadHistories = new FetchStrategy("ReloadHistories", 2);
            IgnoreBefore = new FetchStrategy("IgnoreBefore", 3);
            $VALUES = $values();
        }

        private FetchStrategy(String r1, int r2) {
            super(r1, r2);
        }

        public static FetchStrategy valueOf(String r1) {
            return (FetchStrategy) Enum.valueOf(FetchStrategy.class, r1);
        }

        public static FetchStrategy[] values() {
            return (FetchStrategy[]) $VALUES.clone();
        }
    }

    public static final class MessageReference {

        @NotNull
        public static final a b = null;

        @NotNull
        private final kmm.com.hummer.im.model.chat.replyInfo.MessageReference a;

        public static final enum Type extends Enum<Type> {
            private static final /* synthetic */ Type[] $VALUES = null;
            public static final Type Children = null;
            public static final Type Default = null;
            public static final Type Root = null;

            private static final /* synthetic */ Type[] $values() {
                return new Type[]{Default, Children, Root};
            }

            static {
                Default = new Type("Default", 0);
                Children = new Type("Children", 1);
                Root = new Type("Root", 2);
                $VALUES = $values();
            }

            private Type(String r1, int r2) {
                super(r1, r2);
            }

            public static Type valueOf(String r1) {
                return (Type) Enum.valueOf(Type.class, r1);
            }

            public static Type[] values() {
                return (Type[]) $VALUES.clone();
            }
        }

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            @JvmStatic
            @NotNull
            public final MessageReference a() {
                return new MessageReference(kmm.com.hummer.im.model.chat.replyInfo.MessageReference.d.a());
            }
        }

        static {
            b = new a(null);
        }

        public MessageReference(@Nullable String r3, long r4, @Nullable Type r6) {
            if (r6 == null) goto L6;
            kmm.com.hummer.im.model.chat.replyInfo.MessageReference.Type r7 = com.yy.im.cim.b.a.s(r6);
            if (r7 == null) goto L6;
        L7:
            this(new kmm.com.hummer.im.model.chat.replyInfo.MessageReference(r3, r4, r7));
            return;
        L6:
            r7 = kmm.com.hummer.im.model.chat.replyInfo.MessageReference.Type.Root;
            goto L7
        }

        public MessageReference(@NotNull kmm.com.hummer.im.model.chat.replyInfo.MessageReference r2) {
            Intrinsics.checkNotNullParameter(r2, "kmmMessageReference");
            this.a = r2;
        }

        @NotNull
        public final kmm.com.hummer.im.model.chat.replyInfo.MessageReference a() {
            return this.a;
        }
    }

    public static final enum RevokeType extends Enum<RevokeType> {
        private static final /* synthetic */ RevokeType[] $VALUES = null;
        public static final RevokeType ReportRevoke = null;
        public static final RevokeType Unrecognized = null;
        public static final RevokeType UserRevoke = null;

        private static final /* synthetic */ RevokeType[] $values() {
            return new RevokeType[]{UserRevoke, ReportRevoke, Unrecognized};
        }

        static {
            UserRevoke = new RevokeType("UserRevoke", 0);
            ReportRevoke = new RevokeType("ReportRevoke", 1);
            Unrecognized = new RevokeType("Unrecognized", 2);
            $VALUES = $values();
        }

        private RevokeType(String r1, int r2) {
            super(r1, r2);
        }

        public static RevokeType valueOf(String r1) {
            return (RevokeType) Enum.valueOf(RevokeType.class, r1);
        }

        public static RevokeType[] values() {
            return (RevokeType[]) $VALUES.clone();
        }
    }

    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State Closed = null;
        public static final State Closing = null;
        public static final State Opened = null;
        public static final State Opening = null;
        public static final State Unavailable = null;

        private static final /* synthetic */ State[] $values() {
            return new State[]{Unavailable, Opening, Opened, Closing, Closed};
        }

        static {
            Unavailable = new State("Unavailable", 0);
            Opening = new State("Opening", 1);
            Opened = new State("Opened", 2);
            Closing = new State("Closing", 3);
            Closed = new State("Closed", 4);
            $VALUES = $values();
        }

        private State(String r1, int r2) {
            super(r1, r2);
        }

        public static State valueOf(String r1) {
            return (State) Enum.valueOf(State.class, r1);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    public static final class a extends h {
        private final int c;

        public a(int r1) {
            this.c = r1;
        }

        @Override // kmm.com.hummer.im.model.chat.b
        public int a() {
            return this.c;
        }
    }

    public static final class a0 {

        @NotNull
        private final kmm.com.hummer.im.model.chat.roaming.d a;

        public a0() {
            this.a = new kmm.com.hummer.im.model.chat.roaming.d();
        }

        @NotNull
        public final kmm.com.hummer.im.model.chat.roaming.d a() {
            return this.a;
        }

        @NotNull
        public final a0 b(@Nullable n r2) {
            kmm.com.hummer.im.model.chat.roaming.d r0 = this.a;
            if (r2 == null) goto L5;
            kmm.com.hummer.im.model.chat.c r3 = r2.c();
        L6:
            r0.f(r3);
            return this;
        L5:
            r3 = null;
            goto L6
        }

        @NotNull
        public final a0 c(int r2) {
            this.a.g(r2);
            return this;
        }
    }

    public static final class b extends k {

        @Nullable
        private final String a;
        private final long b;

        @Nullable
        private final String c;

        @NotNull
        private final kmm.com.hummer.im.model.id.a d;

        public b(@Nullable String r2, long r3, @Nullable String r5) {
            this.a = r2;
            this.b = r3;
            this.c = r5;
            if (r2 != null) goto L5;
            r2 = "";
        L5:
            this.d = new kmm.com.hummer.im.model.id.a(r2, r3, r5);
        }

        @Override // com.yy.im.cim.CIMProxy.k
        public long a() {
            return this.b;
        }

        @NotNull
        public final kmm.com.hummer.im.model.id.a b() {
            return this.d;
        }

        @Nullable
        public final String c() {
            return this.a;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if (r8 == null) goto L8;
            Class<?> r2 = r8.getClass();
        L10:
            if (Intrinsics.c(b.class, r2) == true) goto L12;
            return false;
        L12:
            Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.im.cim.CIMProxy.AppSession");
            b r9 = (b) r8;
            if (Intrinsics.c(this.a, r9.a) == true) goto L16;
            return false;
        L16:
            if (this.b == r9.b) goto L19;
            return false;
        L19:
            if (Intrinsics.c(this.c, r9.c) == true) goto L21;
            return false;
        L21:
            return true;
        L8:
            r2 = null;
            goto L10
        }

        public int hashCode() {
            String r0 = this.a;
            int r1 = 0;
            if (r0 == null) goto L5;
            int r2 = r0.hashCode();
        L6:
            int r3 = ((r2 * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31;
            String r4 = this.c;
            if (r4 == null) goto L10;
            r1 = r4.hashCode();
        L10:
            return r3 + r1;
        L5:
            r2 = 0;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class b0 {

        @NotNull
        private final kmm.com.hummer.im.model.chat.roaming.e a;

        public b0(@NotNull kmm.com.hummer.im.model.chat.roaming.e r2) {
            Intrinsics.checkNotNullParameter(r2, "kmmResult");
            this.a = r2;
        }

        public final boolean a() {
            return this.a.a();
        }

        @Nullable
        public final List<n> b() {
            List<kmm.com.hummer.im.model.chat.c> r0 = this.a.b();
            if (r0 == null) goto L8;
            ArrayList r1 = new ArrayList(kotlin.collections.r.w(r0, 10));
            Iterator<T> r2 = r0.iterator();
        L6:
            if (r2.hasNext() == false) goto L11;
            r1.add(new n((kmm.com.hummer.im.model.chat.c) r2.next()));
            goto L6
        L11:
            return r1;
        L8:
            return null;
        }

        public final boolean c() {
            return this.a.c();
        }
    }

    public static final class c implements com.yy.im.cim.service.c {

        @Nullable
        private final kmm.com.hummer.im.service.b a;

        public c(@Nullable kmm.com.hummer.im.service.b r1) {
            this.a = r1;
        }

        @Override // com.yy.im.cim.service.c
        public void f(@NotNull n r3, @Nullable e r4) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            kmm.com.hummer.im.service.b r0 = this.a;
            if (r0 == null) goto L10;
            kmm.com.hummer.im.model.chat.c r5 = r3.c();
            if (r4 == null) goto L7;
            kmm.com.hummer.im.a r6 = com.yy.im.cim.b.a.m(r4);
        L8:
            r0.b(r5, r6);
            return;
        L7:
            r6 = null;
            goto L8
        }

        @Override // com.yy.im.cim.service.c
        public void g(@NotNull n r3, @Nullable e r4) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            kmm.com.hummer.im.service.b r0 = this.a;
            if (r0 == null) goto L10;
            kmm.com.hummer.im.model.chat.c r5 = r3.c();
            if (r4 == null) goto L7;
            kmm.com.hummer.im.a r6 = com.yy.im.cim.b.a.m(r4);
        L8:
            r0.p(r5, r6);
            return;
        L7:
            r6 = null;
            goto L8
        }

        @Override // com.yy.im.cim.service.c
        public void j(@Nullable k r3, @NotNull o r4) {
            Intrinsics.checkNotNullParameter(r4, "listener");
            kmm.com.hummer.im.service.b r0 = this.a;
            if (r0 == null) goto L9;
            if (r3 == null) goto L6;
            kmm.com.hummer.im.model.id.d r5 = com.yy.im.cim.b.a.t(r3);
        L7:
            r0.m(r5, com.yy.im.cim.b.a.v(r4));
            return;
        L6:
            r5 = null;
            goto L7
        }
    }

    @SourceDebugExtension
    public static final class c0 implements com.yy.im.cim.service.f {

        @NotNull
        public static final a b = null;

        @Nullable
        private static com.yy.im.cim.service.f c;

        @NotNull
        private final Map<z, Object> a;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final synchronized com.yy.im.cim.service.f a() {
                monitor-enter(this);
                com.yy.im.cim.service.f r0 = c0.s();     // Catch: Throwable -> L8
                if (r0 != null) goto L6;
                r0 = new c0(null);     // Catch: Throwable -> L8
                c0.t(r0);     // Catch: Throwable -> L8
            L6:
                monitor-exit(this);
                return r0;
            L8:
                th = move-exception;
                throw th;
            }
        }

        @SourceDebugExtension
        public static final class b implements kmm.com.hummer.im.b<List<? extends kmm.com.hummer.im.model.chat.roaming.c>> {
            final /* synthetic */ f<List<y>> a;

            b(f<List<y>> r1) {
                this.a = r1;
            }

            @Override // kmm.com.hummer.im.b
            public void a(@NotNull kmm.com.hummer.im.f r3) {
                Intrinsics.checkNotNullParameter(r3, "err");
                f<List<y>> r0 = this.a;
                if (r0 == null) goto L6;
                r0.a(com.yy.im.cim.b.a.c(r3));
                return;
            }

            public void b(@NotNull List<kmm.com.hummer.im.model.chat.roaming.c> r5) {
                Intrinsics.checkNotNullParameter(r5, "arg");
                f<List<y>> r0 = this.a;
                if (r0 == null) goto L11;
                ArrayList r1 = new ArrayList(kotlin.collections.r.w(r5, 10));
                Iterator<T> r6 = r5.iterator();
            L6:
                if (r6.hasNext() == false) goto L8;
                r1.add(new y((kmm.com.hummer.im.model.chat.roaming.c) r6.next()));
                goto L6
            L8:
                r0.onSuccess(r1);
                return;
            }

            @Override // kmm.com.hummer.im.b
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends kmm.com.hummer.im.model.chat.roaming.c> r1) {
                b(r1);
            }
        }

        public static final class c implements kmm.com.hummer.im.b<kmm.com.hummer.im.model.chat.roaming.e> {
            final /* synthetic */ f<b0> a;

            c(f<b0> r1) {
                this.a = r1;
            }

            @Override // kmm.com.hummer.im.b
            public void a(@NotNull kmm.com.hummer.im.f r3) {
                Intrinsics.checkNotNullParameter(r3, "err");
                f<b0> r0 = this.a;
                if (r0 == null) goto L6;
                r0.a(com.yy.im.cim.b.a.c(r3));
                return;
            }

            public void b(@NotNull kmm.com.hummer.im.model.chat.roaming.e r3) {
                Intrinsics.checkNotNullParameter(r3, "arg");
                f<b0> r0 = this.a;
                if (r0 == null) goto L6;
                r0.onSuccess(new b0(r3));
                return;
            }

            @Override // kmm.com.hummer.im.b
            public /* bridge */ /* synthetic */ void onSuccess(kmm.com.hummer.im.model.chat.roaming.e r1) {
                b(r1);
            }
        }

        static {
            b = new a(null);
        }

        private c0() {
            this.a = new LinkedHashMap();
        }

        public /* synthetic */ c0(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ com.yy.im.cim.service.f s() {
            return c;
        }

        public static final /* synthetic */ void t(com.yy.im.cim.service.f r0) {
            c = r0;
        }

        private final kmm.com.hummer.im.service.d u() {
            return (kmm.com.hummer.im.service.d) kmm.com.hummer.im.e.d(kotlin.jvm.internal.z.b(kmm.com.hummer.im.service.d.class));
        }

        @Override // com.yy.im.cim.service.f
        public void e(@Nullable z r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            Map<z, Object> r0 = this.a;
            monitor-enter(r0);
            kmm.com.hummer.im.service.d.a r1 = com.yy.im.cim.b.a.x(r4);     // Catch: Throwable -> L11
            this.a.put(r4, r1);     // Catch: Throwable -> L11
            kmm.com.hummer.im.service.d r5 = u();     // Catch: Throwable -> L11
            if (r5 == null) goto L9;
            r5.p(r1);     // Catch: Throwable -> L11
            Unit r6 = Unit.a;     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);
            return;
        L11:
            th = move-exception;
            throw th;
        }

        @Override // com.yy.im.cim.service.f
        public void k(@Nullable z r3) {
            Map<z, Object> r0 = this.a;
            monitor-enter(r0);
            Object r4 = kotlin.jvm.internal.e0.d(this.a).remove(r3);     // Catch: Throwable -> L12
            if (r4 == null) goto L9;
            kmm.com.hummer.im.service.d r1 = u();     // Catch: Throwable -> L12
            if (r1 == null) goto L9;
            r1.o((kmm.com.hummer.im.service.d.a) r4);     // Catch: Throwable -> L12
        L9:
            Unit r5 = Unit.a;     // Catch: Throwable -> L12
            monitor-exit(r0);
            return;
        L12:
            th = move-exception;
            throw th;
        }

        @Override // com.yy.im.cim.service.f
        public void m(@NotNull k r3, @NotNull a0 r4, boolean r5, @Nullable f<b0> r6) {
            Intrinsics.checkNotNullParameter(r3, "target");
            Intrinsics.checkNotNullParameter(r4, "params");
            kmm.com.hummer.im.service.d r0 = u();
            if (r0 == null) goto L6;
            r0.b(com.yy.im.cim.b.a.t(r3), r4.a(), r5, new c(r6));
            return;
        }

        @Override // com.yy.im.cim.service.f
        public void n(@NotNull List<x> r4, @Nullable f<List<y>> r5) {
            Intrinsics.checkNotNullParameter(r4, "roamingChats");
            kmm.com.hummer.im.service.d r0 = u();
            if (r0 == null) goto L11;
            ArrayList r1 = new ArrayList(kotlin.collections.r.w(r4, 10));
            Iterator<T> r6 = r4.iterator();
        L6:
            if (r6.hasNext() == false) goto L8;
            r1.add(((x) r6.next()).a());
            goto L6
        L8:
            r0.a(r1, new b(r5));
            return;
        }

        @Override // com.yy.im.cim.service.f
        public void o(@NotNull n r3, @Nullable e r4) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            kmm.com.hummer.im.service.d r0 = u();
            if (r0 == null) goto L10;
            kmm.com.hummer.im.model.chat.c r5 = r3.c();
            if (r4 == null) goto L7;
            kmm.com.hummer.im.a r6 = com.yy.im.cim.b.a.m(r4);
        L8:
            r0.m(r5, r6);
            return;
        L7:
            r6 = null;
            goto L8
        }
    }

    public interface d {
        @NotNull
        h a(@Nullable byte[] r1);

        @NotNull
        byte[] b(@Nullable h r1);

        int type();
    }

    public static final class d0 {

        @NotNull
        private final a a;

        public interface a {
        }

        public static final class b implements a {

            @NotNull
            private final String a;

            public b(@NotNull String r2) {
                Intrinsics.checkNotNullParameter(r2, "topic");
                this.a = r2;
            }

            @NotNull
            public final String a() {
                return this.a;
            }
        }

        public static final class c implements a {
            private final long a;

            @NotNull
            private final String b;

            @Nullable
            private final String c;

            @Nullable
            private final FetchStrategy d;

            @JvmOverloads
            public c(long r10, @NotNull String r12, @Nullable String r13) {
                Intrinsics.checkNotNullParameter(r12, "topic");
                this(r10, r12, r13, null, 8, null);
            }

            @JvmOverloads
            public c(long r2, @NotNull String r4, @Nullable String r5, @Nullable FetchStrategy r6) {
                Intrinsics.checkNotNullParameter(r4, "topic");
                this.a = r2;
                this.b = r4;
                this.c = r5;
                this.d = r6;
            }

            public /* synthetic */ c(long r7, String r9, String r10, FetchStrategy r11, int r12, DefaultConstructorMarker r13) {
                if ((r12 & 8) == 0) goto L5;
                r11 = null;
            L5:
                this(r7, r9, r10, r11);
            }

            @Nullable
            public final String a() {
                return this.c;
            }

            public final long b() {
                return this.a;
            }

            @Nullable
            public final FetchStrategy c() {
                return this.d;
            }

            @NotNull
            public final String d() {
                return this.b;
            }
        }

        public d0(@NotNull a r2) {
            Intrinsics.checkNotNullParameter(r2, "mode");
            this.a = r2;
        }

        @NotNull
        public final a a() {
            return this.a;
        }
    }

    public interface e {
        void a(@NotNull i r1);

        void onSuccess();
    }

    public interface e0 {
        void a();

        void b();

        void onChannelDisconnected();
    }

    public interface f<Argument> {
        void a(@NotNull i r1);

        void onSuccess(Argument r1);
    }

    public interface f0 {
        void a(@NotNull State r1, @NotNull State r2);
    }

    public interface g<Argument1, Argument2> {
        void a(@NotNull i r1);

        void b(Argument1 r1, Argument2 r2);
    }

    public static final class g0 extends k {
        private final long a;

        @NotNull
        private final kmm.com.hummer.im.model.id.e b;

        public g0(long r2) {
            this.a = r2;
            this.b = new kmm.com.hummer.im.model.id.e(r2);
        }

        @Override // com.yy.im.cim.CIMProxy.k
        public long a() {
            return this.a;
        }

        @NotNull
        public final kmm.com.hummer.im.model.id.e b() {
            return this.b;
        }

        public final boolean c() {
            if (this.a > 0) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if (r8 == null) goto L8;
            Class<?> r2 = r8.getClass();
        L10:
            if (Intrinsics.c(g0.class, r2) == true) goto L12;
            return false;
        L12:
            Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.im.cim.CIMProxy.User");
            if (this.a == ((g0) r8).a) goto L15;
            return false;
        L15:
            return true;
        L8:
            r2 = null;
            goto L10
        }

        public int hashCode() {
            return androidx.privacysandbox.ads.adservices.adselection.b.a(this.a);
        }
    }

    public static abstract class h implements kmm.com.hummer.im.model.chat.b {

        @NotNull
        public static final a b = null;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            @JvmStatic
            public final void a(@NotNull d r3) {
                Intrinsics.checkNotNullParameter(r3, "codec");
                kmm.com.hummer.im.model.chat.b.a.d(com.yy.im.cim.b.a.q(r3));
            }
        }

        static {
            b = new a(null);
        }

        public h() {
        }

        @JvmStatic
        public static final void b(@NotNull d r1) {
            b.a(r1);
        }
    }

    public static final class i {

        @NotNull
        private final kmm.com.hummer.im.f a;

        @JvmField
        public final int b;

        @JvmField
        @NotNull
        public final String c;

        @JvmOverloads
        public i() {
            this(0, null, null, 7, null);
        }

        @JvmOverloads
        public i(int r8, @NotNull String r9) {
            Intrinsics.checkNotNullParameter(r9, "desc");
            this(r8, r9, null, 4, null);
        }

        @JvmOverloads
        public i(int r2, @NotNull String r3, @Nullable Object r4) {
            Intrinsics.checkNotNullParameter(r3, "desc");
            this(new kmm.com.hummer.im.f(r2, r3, r4));
        }

        public /* synthetic */ i(int r1, String r2, Object r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L6;
            r1 = -1;
        L6:
            if ((r4 & 2) == 0) goto L9;
            r2 = "";
        L9:
            if ((r4 & 4) == 0) goto L11;
            r3 = null;
        L11:
            this(r1, r2, r3);
        }

        public i(@NotNull kmm.com.hummer.im.f r2) {
            Intrinsics.checkNotNullParameter(r2, "kmmerror");
            this.a = r2;
            this.b = r2.a;
            this.c = r2.b;
        }

        @NotNull
        public final kmm.com.hummer.im.f a() {
            return this.a;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof i) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.a, ((i) r4).a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(kmmerror=" + this.a + ')';
        }
    }

    public static final class j extends t {

        @NotNull
        private final kmm.com.hummer.im._internals.c<?, ?> b;

        public j(@NotNull kmm.com.hummer.im._internals.c<?, ?> r2) {
            Intrinsics.checkNotNullParameter(r2, "kmmimrpc");
            super(r2);
            this.b = r2;
        }

        @NotNull
        public final String d() {
            return this.b.h();
        }
    }

    public static abstract class k {
        public k() {
        }

        public abstract long a();
    }

    public static final class l {

        @NotNull
        public static final l a = null;

        static {
            a = new l();
        }

        private l() {
        }

        public static /* synthetic */ void a(Function2 r0, int r1, String r2) {
            c(r0, r1, r2);
        }

        @JvmStatic
        public static final void b(@NotNull final Function2<? super Integer, ? super String, Unit> r1) {
            Intrinsics.checkNotNullParameter(r1, "logger");
            HummerLog.f(new com.yy.im.cim.j(r1));
        }

        private static final void c(Function2 r1, int r2, String r3) {
            Intrinsics.checkNotNullParameter(r1, "$logger");
            Integer r4 = Integer.valueOf(r2);
            Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.MessageBody.MSG);
            r1.invoke(r4, r3);
        }
    }

    public static final class m implements com.yy.im.cim.service.d {

        @Nullable
        private final MQService a;

        public m(@Nullable MQService r1) {
            this.a = r1;
        }

        @Override // com.yy.im.cim.service.d
        public void b(@Nullable d0 r2) {
            if (this.a == null) goto L10;
            if (r2 == null) goto L6;
            kmm.com.hummer.im._internals.mq.w r3 = com.yy.im.cim.b.a.p(r2);
        L7:
            if (r3 == null) goto L11;
            this.a.k(r3);
            return;
        L11:
            return;
        L6:
            r3 = null;
            goto L7
        }

        @Override // com.yy.im.cim.service.d
        public void d(@Nullable d0 r2) {
            if (this.a == null) goto L10;
            if (r2 == null) goto L6;
            kmm.com.hummer.im._internals.mq.w r3 = com.yy.im.cim.b.a.p(r2);
        L7:
            if (r3 == null) goto L11;
            this.a.o(r3);
            return;
        L11:
            return;
        L6:
            r3 = null;
            goto L7
        }
    }

    public static final class n {

        @NotNull
        private final kmm.com.hummer.im.model.chat.c a;

        public static final class a implements g {

            @NotNull
            public static final a a = null;

            static {
                a = new a();
            }

            private a() {
            }
        }

        public static final class b implements g {

            @NotNull
            public static final b a = null;

            static {
                a = new b();
            }

            private b() {
            }
        }

        public static final class c implements g {

            @NotNull
            public static final c a = null;

            static {
                a = new c();
            }

            private c() {
            }
        }

        public static final class d implements g {

            @NotNull
            public static final d a = null;

            static {
                a = new d();
            }

            private d() {
            }
        }

        public static final class e implements g {

            @NotNull
            public static final e a = null;

            static {
                a = new e();
            }

            private e() {
            }
        }

        public static final class f implements g {

            @NotNull
            public static final f a = null;

            static {
                a = new f();
            }

            private f() {
            }
        }

        public interface g {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public n() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public n(@NotNull kmm.com.hummer.im.model.chat.c r2) {
            Intrinsics.checkNotNullParameter(r2, "kmmmessage");
            this.a = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ n(kmm.com.hummer.im.model.chat.c r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            kmm.com.hummer.im.model.id.d r4 = null;
            Object[] r5 = 0 == true ? 1 : 0;
            r1 = new kmm.com.hummer.im.model.chat.c(r4, r5, 3, 0 == true ? 1 : 0);
        L5:
            this(r1);
        }

        private final g a(kmm.com.hummer.im.model.chat.c.a r2) {
            if ((r2 instanceof kmm.com.hummer.im.model.chat.states.c) == false) goto L6;
            return c.a;
        L6:
            if ((r2 instanceof kmm.com.hummer.im.model.chat.states.b) == false) goto L9;
            return b.a;
        L9:
            if ((r2 instanceof kmm.com.hummer.im.model.chat.states.e) == false) goto L12;
            return e.a;
        L12:
            if ((r2 instanceof kmm.com.hummer.im.model.chat.states.a) == false) goto L15;
            return a.a;
        L15:
            if ((r2 instanceof kmm.com.hummer.im.model.chat.states.f) == false) goto L18;
            return f.a;
        L18:
            return d.a;
        }

        @Nullable
        public final h b() {
            kmm.com.hummer.im.model.chat.b r0 = this.a.b();
            if (r0 != null) goto L7;
            return null;
        L7:
            return com.yy.im.cim.b.a.b(r0);
        }

        @NotNull
        public final kmm.com.hummer.im.model.chat.c c() {
            return this.a;
        }

        @Nullable
        public final Map<String, String> d() {
            return this.a.c();
        }

        @Nullable
        public final s e() {
            kmm.com.hummer.im.model.chat.d r0 = this.a.d();
            if (r0 != null) goto L7;
            return null;
        L7:
            return com.yy.im.cim.b.a.g(r0);
        }

        @Nullable
        public final k f() {
            kmm.com.hummer.im.model.id.d r0 = this.a.e();
            if (r0 != null) goto L7;
            return null;
        L7:
            return com.yy.im.cim.b.a.d(r0);
        }

        @NotNull
        public final u g() {
            return com.yy.im.cim.b.a.h(this.a.f());
        }

        @Nullable
        public final RevokeType h() {
            kmm.com.hummer.im.model.chat.RevokeType r0 = this.a.g();
            if (r0 != null) goto L7;
            return null;
        L7:
            return com.yy.im.cim.b.a.i(r0);
        }

        @Nullable
        public final Map<String, String> i() {
            return this.a.h();
        }

        @Nullable
        public final k j() {
            kmm.com.hummer.im.model.id.d r0 = this.a.i();
            if (r0 != null) goto L7;
            return null;
        L7:
            return com.yy.im.cim.b.a.d(r0);
        }

        public final long k() {
            return this.a.j();
        }

        @Nullable
        public final g l() {
            kmm.com.hummer.im.model.chat.c.a r0 = this.a.k();
            if (r0 != null) goto L7;
            return null;
        L7:
            return a(r0);
        }

        @Nullable
        public final List<Integer> m() {
            return this.a.m();
        }

        public final long n() {
            return this.a.o();
        }

        @Nullable
        public final String o() {
            return this.a.p();
        }

        public final boolean p() {
            return this.a.q();
        }

        public final boolean q() {
            return this.a.r();
        }

        public final void r(@Nullable h r2) {
            this.a.u(r2);
        }

        public final void s(@Nullable Map<String, String> r2) {
            this.a.w(r2);
        }

        public final void t(@Nullable s r3) {
            kmm.com.hummer.im.model.chat.c r0 = this.a;
            if (r3 == null) goto L5;
            kmm.com.hummer.im.model.chat.d r4 = com.yy.im.cim.b.a.r(r3);
        L6:
            r0.y(r4);
            return;
        L5:
            r4 = null;
            goto L6
        }

        public final void u(@Nullable k r3) {
            kmm.com.hummer.im.model.chat.c r0 = this.a;
            if (r3 == null) goto L5;
            kmm.com.hummer.im.model.id.d r4 = com.yy.im.cim.b.a.t(r3);
        L6:
            r0.A(r4);
            return;
        L5:
            r4 = null;
            goto L6
        }

        public final void v(@Nullable k r3) {
            kmm.com.hummer.im.model.chat.c r0 = this.a;
            if (r3 == null) goto L5;
            kmm.com.hummer.im.model.id.d r4 = com.yy.im.cim.b.a.t(r3);
        L6:
            r0.E(r4);
            return;
        L5:
            r4 = null;
            goto L6
        }

        public final void w(@Nullable p r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            this.a.J(r2.a());
        }

        public final void x(@Nullable List<Integer> r2) {
            this.a.K(r2);
        }

        public final void y(long r2) {
            this.a.L(r2);
        }

        public final void z(@Nullable String r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            this.a.M(r2);
        }
    }

    public interface o {
        void a(@NotNull n r1);

        void b(@NotNull n r1);

        void c(@NotNull n r1);

        void d(@NotNull n r1);

        void e(@Nullable n r1);

        void f(@NotNull n r1);
    }

    public static final class p {

        @NotNull
        private final kmm.com.hummer.im.model.chat.store.a a;

        public p() {
            this(new kmm.com.hummer.im.model.chat.store.a());
        }

        public p(@NotNull kmm.com.hummer.im.model.chat.store.a r2) {
            Intrinsics.checkNotNullParameter(r2, "kmmStoreStrategy");
            this.a = r2;
        }

        @NotNull
        public final kmm.com.hummer.im.model.chat.store.a a() {
            return this.a;
        }

        public final void b(boolean r2) {
            this.a.b(r2);
        }
    }

    public static final class q extends h {

        @NotNull
        private final kmm.com.hummer.im.model.chat.contents.a c;

        public q(@NotNull kmm.com.hummer.im.model.chat.contents.a r2) {
            Intrinsics.checkNotNullParameter(r2, "kmmNotification");
            this.c = r2;
        }

        @Override // kmm.com.hummer.im.model.chat.b
        public int a() {
            return Integer.MAX_VALUE;
        }

        @Nullable
        public final byte[] c() {
            return this.c.b();
        }
    }

    public interface r {
        void a(@Nullable String r1, @Nullable String r2, @Nullable byte[] r3);
    }

    public static final class s {

        @NotNull
        private final kmm.com.hummer.im.model.chat.d a;

        public s(@Nullable String r3, @Nullable String r4, @Nullable byte[] r5, @Nullable String r6) {
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            if (r4 != null) goto L7;
            r4 = "";
        L7:
            if (r5 != null) goto L9;
            r5 = new byte[0];
        L9:
            if (r6 != null) goto L11;
            r6 = "";
        L11:
            this(new kmm.com.hummer.im.model.chat.d(r3, r4, r5, r6));
        }

        public s(@NotNull kmm.com.hummer.im.model.chat.d r2) {
            Intrinsics.checkNotNullParameter(r2, "kmmPushContent");
            this.a = r2;
        }

        @Nullable
        public final String a() {
            return this.a.a();
        }

        @Nullable
        public final String b() {
            return this.a.b();
        }

        @Nullable
        public final byte[] c() {
            return this.a.c();
        }

        @Nullable
        public final String d() {
            return this.a.d();
        }
    }

    public static class t {

        @NotNull
        private final kmm.com.hummer.im.service.a.c a;

        public t(@NotNull kmm.com.hummer.im.service.a.c r2) {
            Intrinsics.checkNotNullParameter(r2, "kmmrpc");
            this.a = r2;
        }

        @Nullable
        public final byte[] a() {
            return this.a.a();
        }

        public final void b(@NotNull i r2) {
            Intrinsics.checkNotNullParameter(r2, "error");
            this.a.b(r2.a());
        }

        public final void c(@NotNull byte[] r2) {
            Intrinsics.checkNotNullParameter(r2, "responseBytes");
            this.a.c(r2);
        }
    }

    public static final class u {

        @NotNull
        private final kmm.com.hummer.im.model.chat.replyInfo.a a;

        public u(@NotNull kmm.com.hummer.im.model.chat.replyInfo.a r2) {
            Intrinsics.checkNotNullParameter(r2, "kmmReplyInfo");
            this.a = r2;
        }

        public final int a() {
            return this.a.a();
        }

        public final boolean b() {
            return this.a.b();
        }

        public final boolean c() {
            return this.a.c();
        }
    }

    public static final class v {

        @NotNull
        private final kmm.com.hummer.im.model.chat.replyInfo.b a;

        public v() {
            this(new kmm.com.hummer.im.model.chat.replyInfo.b());
        }

        public v(@NotNull kmm.com.hummer.im.model.chat.replyInfo.b r2) {
            Intrinsics.checkNotNullParameter(r2, "kmmReplyInfoFetchingParams");
            this.a = r2;
        }

        @NotNull
        public final kmm.com.hummer.im.model.chat.replyInfo.b a() {
            return this.a;
        }

        @NotNull
        public final v b(int r2) {
            this.a.e(r2);
            return this;
        }

        @NotNull
        public final v c(@Nullable MessageReference r2) {
            kmm.com.hummer.im.model.chat.replyInfo.b r0 = this.a;
            if (r2 == null) goto L5;
            kmm.com.hummer.im.model.chat.replyInfo.MessageReference r3 = r2.a();
        L6:
            r0.f(r3);
            return this;
        L5:
            r3 = null;
            goto L6
        }

        @NotNull
        public final v d(@Nullable MessageReference r2) {
            kmm.com.hummer.im.model.chat.replyInfo.b r0 = this.a;
            if (r2 == null) goto L5;
            kmm.com.hummer.im.model.chat.replyInfo.MessageReference r3 = r2.a();
        L6:
            r0.g(r3);
            return this;
        L5:
            r3 = null;
            goto L6
        }
    }

    public static final class w implements com.yy.im.cim.service.e {

        @Nullable
        private final kmm.com.hummer.im.service.c a;

        @SourceDebugExtension
        public static final class a implements kmm.com.hummer.im.c<List<? extends kmm.com.hummer.im.model.chat.c>, Boolean> {
            final /* synthetic */ g<List<n>, Boolean> a;

            a(g<List<n>, Boolean> r1) {
                this.a = r1;
            }

            @Override // kmm.com.hummer.im.c
            public void a(@NotNull kmm.com.hummer.im.f r3) {
                Intrinsics.checkNotNullParameter(r3, "err");
                g<List<n>, Boolean> r0 = this.a;
                if (r0 == null) goto L6;
                r0.a(com.yy.im.cim.b.a.c(r3));
                return;
            }

            @Override // kmm.com.hummer.im.c
            public /* bridge */ /* synthetic */ void b(List<? extends kmm.com.hummer.im.model.chat.c> r1, Boolean r2) {
                c(r1, r2.booleanValue());
            }

            public void c(@NotNull List<kmm.com.hummer.im.model.chat.c> r5, boolean r6) {
                Intrinsics.checkNotNullParameter(r5, "arg1");
                g<List<n>, Boolean> r0 = this.a;
                if (r0 == null) goto L11;
                ArrayList r1 = new ArrayList(kotlin.collections.r.w(r5, 10));
                Iterator<T> r7 = r5.iterator();
            L6:
                if (r7.hasNext() == false) goto L8;
                kmm.com.hummer.im.model.chat.c r2 = (kmm.com.hummer.im.model.chat.c) r7.next();
                r1.add(com.yy.im.cim.b.a.e(r2));
                goto L6
            L8:
                r0.b(r1, Boolean.valueOf(r6));
                return;
            }
        }

        public w(@Nullable kmm.com.hummer.im.service.c r1) {
            this.a = r1;
        }

        @Override // com.yy.im.cim.service.e
        public void l(@NotNull k r3, @Nullable v r4, @Nullable g<List<n>, Boolean> r5) {
            Intrinsics.checkNotNullParameter(r3, "target");
            kmm.com.hummer.im.service.c r0 = this.a;
            if (r0 == null) goto L10;
            kmm.com.hummer.im.model.id.d r6 = com.yy.im.cim.b.a.t(r3);
            if (r4 == null) goto L7;
            kmm.com.hummer.im.model.chat.replyInfo.b r7 = r4.a();
        L8:
            r0.a(r6, r7, new a(r5));
            return;
        L7:
            r7 = null;
            goto L8
        }
    }

    public static final class x {

        @NotNull
        private final kmm.com.hummer.im.model.chat.roaming.b a;

        public x() {
            this(new kmm.com.hummer.im.model.chat.roaming.b());
        }

        public x(@NotNull kmm.com.hummer.im.model.chat.roaming.b r2) {
            Intrinsics.checkNotNullParameter(r2, "kmmRoamingChat");
            this.a = r2;
        }

        @NotNull
        public final kmm.com.hummer.im.model.chat.roaming.b a() {
            return this.a;
        }

        @NotNull
        public final x b(long r2) {
            this.a.c(r2);
            return this;
        }

        @NotNull
        public final x c(@Nullable k r3) {
            kmm.com.hummer.im.model.chat.roaming.b r0 = this.a;
            if (r3 == null) goto L5;
            kmm.com.hummer.im.model.id.d r4 = com.yy.im.cim.b.a.t(r3);
        L6:
            r0.d(r4);
            return this;
        L5:
            r4 = null;
            goto L6
        }
    }

    public static final class y {

        @NotNull
        private final kmm.com.hummer.im.model.chat.roaming.c a;

        public y(@NotNull kmm.com.hummer.im.model.chat.roaming.c r2) {
            Intrinsics.checkNotNullParameter(r2, "kmmRoamingChatInfo");
            this.a = r2;
        }

        @Nullable
        public final n a() {
            kmm.com.hummer.im.model.chat.c r0 = this.a.a();
            if (r0 != null) goto L7;
            return null;
        L7:
            return com.yy.im.cim.b.a.e(r0);
        }

        @Nullable
        public final k b() {
            kmm.com.hummer.im.model.id.d r0 = this.a.b();
            if (r0 != null) goto L7;
            return null;
        L7:
            return com.yy.im.cim.b.a.d(r0);
        }

        public final int c() {
            return this.a.c();
        }
    }

    public interface z {
        void a(@Nullable List<? extends k> r1);
    }

    static {
        a = new CIMProxy();
        b = new com.yy.im.cim.impl.a();
    }

    private CIMProxy() {
    }

    @JvmStatic
    public static final synchronized void a(@NotNull f0 r2) {
        monitor-enter(CIMProxy.class);
        Intrinsics.checkNotNullParameter(r2, "listener");     // Catch: Throwable -> L7
        b.c(r2);     // Catch: Throwable -> L7
        monitor-exit(CIMProxy.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final void b(@Nullable e r2) {
        b.b(r2);
        com.yy.base.logger.m.l("CIMProxy", "close", new Object[0]);
    }

    @JvmStatic
    @Nullable
    public static final g0 c() {
        return b.e();
    }

    @JvmStatic
    @Nullable
    public static final <Service extends com.yy.im.cim.service.a> Service d(@NotNull Class<Service> r1) {
        Intrinsics.checkNotNullParameter(r1, "serviceClass");
        return (Service) b.U(r1);
    }

    @JvmStatic
    @NotNull
    public static final State e() {
        return b.getState();
    }

    @JvmStatic
    @NotNull
    public static final String f() {
        return b.h();
    }

    @JvmStatic
    public static final void g(@NotNull Context r1, long r2) {
        Intrinsics.checkNotNullParameter(r1, "appContext");
        b.d(r1, r2);
        com.yy.base.logger.m.l("CIMProxy", "init: appId = " + r2, new Object[0]);
    }

    @JvmStatic
    public static final void h(long r7, @NotNull String r9, @Nullable Set<String> r10, @Nullable e r11) {
        Intrinsics.checkNotNullParameter(r9, "region");
        b.a(r7, r9, r10, r11);
        com.yy.base.logger.m.l("CIMProxy", "open: uid = " + r7, new Object[0]);
    }

    @JvmStatic
    public static final synchronized void i(@NotNull com.yy.im.cim.service.b r3) {
        monitor-enter(CIMProxy.class);
        Intrinsics.checkNotNullParameter(r3, "channel");     // Catch: Throwable -> L7
        b.g(r3);     // Catch: Throwable -> L7
        com.yy.base.logger.m.l("CIMProxy", "registerChannel", new Object[0]);     // Catch: Throwable -> L7
        monitor-exit(CIMProxy.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final synchronized void j(@NotNull f0 r2) {
        monitor-enter(CIMProxy.class);
        Intrinsics.checkNotNullParameter(r2, "listener");     // Catch: Throwable -> L7
        b.f(r2);     // Catch: Throwable -> L7
        monitor-exit(CIMProxy.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
