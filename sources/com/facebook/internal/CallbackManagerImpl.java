package com.facebook.internal;

import android.content.Intent;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class CallbackManagerImpl implements com.facebook.i {

    @NotNull
    public static final b b = null;

    @NotNull
    private static final Map<Integer, a> c = null;

    @NotNull
    private final Map<Integer, a> a;

    @Metadata
    public static final enum RequestCodeOffset extends Enum<RequestCodeOffset> {
        private static final /* synthetic */ RequestCodeOffset[] $VALUES = null;
        public static final RequestCodeOffset AppGroupCreate = null;
        public static final RequestCodeOffset AppGroupJoin = null;
        public static final RequestCodeOffset AppInvite = null;
        public static final RequestCodeOffset DeviceShare = null;
        public static final RequestCodeOffset GameRequest = null;
        public static final RequestCodeOffset GamingContextChoose = null;
        public static final RequestCodeOffset GamingContextCreate = null;
        public static final RequestCodeOffset GamingContextSwitch = null;
        public static final RequestCodeOffset GamingFriendFinder = null;
        public static final RequestCodeOffset GamingGroupIntegration = null;
        public static final RequestCodeOffset Like = null;
        public static final RequestCodeOffset Login = null;
        public static final RequestCodeOffset Message = null;
        public static final RequestCodeOffset Referral = null;
        public static final RequestCodeOffset Share = null;
        public static final RequestCodeOffset TournamentJoinDialog = null;
        public static final RequestCodeOffset TournamentShareDialog = null;
        private final int offset;

        private static final /* synthetic */ RequestCodeOffset[] $values() {
            return new RequestCodeOffset[]{Login, Share, Message, Like, GameRequest, AppGroupCreate, AppGroupJoin, AppInvite, DeviceShare, GamingFriendFinder, GamingGroupIntegration, Referral, GamingContextCreate, GamingContextSwitch, GamingContextChoose, TournamentShareDialog, TournamentJoinDialog};
        }

        static {
            Login = new RequestCodeOffset("Login", 0, 0);
            Share = new RequestCodeOffset("Share", 1, 1);
            Message = new RequestCodeOffset("Message", 2, 2);
            Like = new RequestCodeOffset("Like", 3, 3);
            GameRequest = new RequestCodeOffset("GameRequest", 4, 4);
            AppGroupCreate = new RequestCodeOffset("AppGroupCreate", 5, 5);
            AppGroupJoin = new RequestCodeOffset("AppGroupJoin", 6, 6);
            AppInvite = new RequestCodeOffset("AppInvite", 7, 7);
            DeviceShare = new RequestCodeOffset("DeviceShare", 8, 8);
            GamingFriendFinder = new RequestCodeOffset("GamingFriendFinder", 9, 9);
            GamingGroupIntegration = new RequestCodeOffset("GamingGroupIntegration", 10, 10);
            Referral = new RequestCodeOffset("Referral", 11, 11);
            GamingContextCreate = new RequestCodeOffset("GamingContextCreate", 12, 12);
            GamingContextSwitch = new RequestCodeOffset("GamingContextSwitch", 13, 13);
            GamingContextChoose = new RequestCodeOffset("GamingContextChoose", 14, 14);
            TournamentShareDialog = new RequestCodeOffset("TournamentShareDialog", 15, 15);
            TournamentJoinDialog = new RequestCodeOffset("TournamentJoinDialog", 16, 16);
            $VALUES = $values();
        }

        private RequestCodeOffset(String r1, int r2, int r3) {
            super(r1, r2);
            this.offset = r3;
        }

        public static RequestCodeOffset valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (RequestCodeOffset) Enum.valueOf(RequestCodeOffset.class, r1);
        }

        public static RequestCodeOffset[] values() {
            RequestCodeOffset[] r0 = $VALUES;
            return (RequestCodeOffset[]) Arrays.copyOf(r0, r0.length);
        }

        public final int toRequestCode() {
            return com.facebook.w.r() + this.offset;
        }
    }

    @Metadata
    public interface a {
        boolean a(int r1, @Nullable Intent r2);
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ boolean a(b r0, int r1, int r2, Intent r3) {
            return r0.d(r1, r2, r3);
        }

        @JvmStatic
        private final synchronized a b(int r2) {
            monitor-enter(this);
            a r3 = (a) CallbackManagerImpl.a().get(Integer.valueOf(r2));     // Catch: Throwable -> L6
            monitor-exit(this);
            return r3;
        L6:
            th = move-exception;
            throw th;
        }

        @JvmStatic
        private final boolean d(int r1, int r2, Intent r3) {
            a r4 = b(r1);
            if (r4 != null) goto L6;
            return false;
        L6:
            return r4.a(r2, r3);
        }

        @JvmStatic
        public final synchronized void c(int r3, @NotNull a r4) {
            monitor-enter(this);
            Intrinsics.checkNotNullParameter(r4, "callback");     // Catch: Throwable -> L10
            if (CallbackManagerImpl.a().containsKey(Integer.valueOf(r3)) == false) goto L7;
            monitor-exit(this);
            return;
        L7:
            CallbackManagerImpl.a().put(Integer.valueOf(r3), r4);     // Catch: Throwable -> L10
            monitor-exit(this);
            return;
        L10:
            th = move-exception;
            throw th;
        }
    }

    static {
        b = new b(null);
        c = new HashMap();
    }

    public CallbackManagerImpl() {
        this.a = new HashMap();
    }

    public static final /* synthetic */ Map a() {
        return c;
    }

    public final void b(int r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a.put(Integer.valueOf(r2), r3);
    }

    @Override // com.facebook.i
    public boolean onActivityResult(int r3, int r4, @Nullable Intent r5) {
        a r0 = this.a.get(Integer.valueOf(r3));
        if (r0 != null) goto L6;
        return b.a(b, r3, r4, r5);
    L6:
        return r0.a(r4, r5);
    }
}
