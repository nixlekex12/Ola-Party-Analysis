package com.yy.hiyo.channel.follow.room;

import com.hgrouter.service.b;
import java.util.List;
import net.ihago.channel.srv.follow.EFollowPath;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface a extends b {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.follow.room.a$a, reason: collision with other inner class name */
    public static final class C1391a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(a r0, String r1, EFollowPath r2, com.yy.appbase.callback.b r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 4) == 0) goto L6;
            r3 = null;
        L6:
            r0.Xh(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: followRoom");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(a r0, String r1, com.yy.appbase.callback.b r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.Vb(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqRoomFollowStatus");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void c(a r0, List r1, com.yy.appbase.callback.b r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.D8(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqRoomFollowStatus");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void d(a r0, String r1, com.yy.appbase.callback.b r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.eo(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unFollowRoom");
        }
    }

    void D8(@NotNull List<String> r1, @Nullable com.yy.appbase.callback.b<List<RoomFollowData>> r2);

    void Vb(@NotNull String r1, @Nullable com.yy.appbase.callback.b<RoomFollowData> r2);

    void Xh(@NotNull String r1, @NotNull EFollowPath r2, @Nullable com.yy.appbase.callback.b<Boolean> r3);

    @NotNull
    RoomFollowData d7(@NotNull String r1);

    void eo(@NotNull String r1, @Nullable com.yy.appbase.callback.b<Boolean> r2);
}
