package com.yy.hiyo.channel.cbase.roomfollow;

import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.follow.room.RoomFollowData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.channel.srv.follow.EFollowPath;
import net.ihago.channel.srv.follow.FollowResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class RoomFollowService implements com.yy.hiyo.channel.follow.room.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final Map<String, RoomFollowData> a;

    @NotNull
    private final j b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> a;
        final /* synthetic */ String b;
        final /* synthetic */ RoomFollowService c;

        b(com.yy.appbase.callback.b<Boolean> r1, String r2, RoomFollowService r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            com.yy.appbase.callback.b<Boolean> r0 = this.a;
            if (r0 == null) goto L6;
            r0.W8(r4, r5, new Object[]{r6});
            return;
        }

        public void a(@Nullable Boolean r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            com.yy.appbase.callback.b<Boolean> r0 = this.a;
            if (r0 == null) goto L5;
            r0.O1(r5, new Object[]{r6});
        L5:
            m.l("RoomFollowService", "followRoom success " + this.b, new Object[0]);
            this.c.d7(this.b).setFollowStatus(1);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.appbase.callback.b<List<? extends FollowResult>> {
        final /* synthetic */ com.yy.appbase.callback.b<RoomFollowData> a;
        final /* synthetic */ RoomFollowService b;
        final /* synthetic */ String c;

        c(com.yy.appbase.callback.b<RoomFollowData> r1, RoomFollowService r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends FollowResult> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            com.yy.appbase.callback.b<RoomFollowData> r0 = this.a;
            if (r0 == null) goto L6;
            r0.W8(r4, r5, new Object[]{r6});
            return;
        }

        public void a(@Nullable List<FollowResult> r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            if (r5 == null) goto L18;
            String r0 = this.c;
            Iterator<T> r7 = r5.iterator();
        L6:
            if (r7.hasNext() == false) goto L10;
            Object r1 = r7.next();
            if (Intrinsics.c(((FollowResult) r1).cids, r0) == false) goto L6;
        L11:
            FollowResult r2 = (FollowResult) r1;
            if (r2 == null) goto L18;
            RoomFollowService r8 = this.b;
            String r3 = this.c;
            RoomFollowData r9 = r8.d7(r3);
            m.l("RoomFollowService", "reqRoomFollowStatus success " + r3 + ", is_follows " + r2.is_follows, new Object[0]);
            Boolean r4 = r2.is_follows;
            Intrinsics.checkNotNullExpressionValue(r4, "it.is_follows");
            if (r4.booleanValue() == false) goto L16;
            int r10 = 1;
        L17:
            r9.setFollowStatus(r10);
            goto L18
        L16:
            r10 = 2;
            goto L17
        L10:
            r1 = null;
        L18:
            com.yy.appbase.callback.b<RoomFollowData> r11 = this.a;
            if (r11 == null) goto L25;
            r11.O1(this.b.d7(this.c), new Object[0]);
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.appbase.callback.b<List<? extends FollowResult>> {
        final /* synthetic */ com.yy.appbase.callback.b<List<RoomFollowData>> a;
        final /* synthetic */ RoomFollowService b;

        d(com.yy.appbase.callback.b<List<RoomFollowData>> r1, RoomFollowService r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends FollowResult> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            com.yy.appbase.callback.b<List<RoomFollowData>> r0 = this.a;
            if (r0 == null) goto L6;
            r0.W8(r4, r5, new Object[]{r6});
            return;
        }

        public void a(@Nullable List<FollowResult> r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r8, "ext");
            ArrayList r9 = new ArrayList();
            if (r7 == null) goto L12;
            RoomFollowService r1 = this.b;
            Iterator<T> r10 = r7.iterator();
        L6:
            if (r10.hasNext() == false) goto L12;
            FollowResult r2 = (FollowResult) r10.next();
            m.l("RoomFollowService", "reqRoomFollowStatus list success " + r2.cids + ", is_follows " + r2.is_follows, new Object[0]);
            String r3 = r2.cids;
            Intrinsics.checkNotNullExpressionValue(r3, "it.cids");
            RoomFollowData r4 = r1.d7(r3);
            Boolean r5 = r2.is_follows;
            Intrinsics.checkNotNullExpressionValue(r5, "it.is_follows");
            if (r5.booleanValue() == false) goto L10;
            int r6 = 1;
        L11:
            r4.setFollowStatus(r6);
            r9.add(r4);
            goto L6
        L10:
            r6 = 2;
        L12:
            com.yy.appbase.callback.b<List<RoomFollowData>> r11 = this.a;
            if (r11 == null) goto L19;
            r11.O1(r9, new Object[0]);
            return;
        }
    }

    public static final class e implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> a;
        final /* synthetic */ String b;
        final /* synthetic */ RoomFollowService c;

        e(com.yy.appbase.callback.b<Boolean> r1, String r2, RoomFollowService r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            com.yy.appbase.callback.b<Boolean> r0 = this.a;
            if (r0 == null) goto L6;
            r0.W8(r4, r5, new Object[]{r6});
            return;
        }

        public void a(@Nullable Boolean r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            com.yy.appbase.callback.b<Boolean> r0 = this.a;
            if (r0 == null) goto L5;
            r0.O1(r4, new Object[]{r5});
        L5:
            m.l("RoomFollowService", "unFollowRoom success " + this.b, new Object[0]);
            this.c.d7(this.b).setFollowStatus(2);
        }
    }

    static {
        c = new a(null);
    }

    public RoomFollowService() {
        this.a = new LinkedHashMap();
        this.b = k.b(RoomFollowService$dataModel$2.INSTANCE);
    }

    private final com.yy.hiyo.channel.cbase.roomfollow.a b() {
        return (com.yy.hiyo.channel.cbase.roomfollow.a) this.b.getValue();
    }

    @Override // com.yy.hiyo.channel.follow.room.a
    public void D8(@NotNull List<String> r3, @Nullable com.yy.appbase.callback.b<List<RoomFollowData>> r4) {
        Intrinsics.checkNotNullParameter(r3, "list");
        b().b(r3, new d(r4, this));
    }

    @Override // com.yy.hiyo.channel.follow.room.a
    public void Vb(@NotNull String r4, @Nullable com.yy.appbase.callback.b<RoomFollowData> r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        b().b(r.e(r4), new c(r5, this, r4));
    }

    @Override // com.yy.hiyo.channel.follow.room.a
    public void Xh(@NotNull String r3, @NotNull EFollowPath r4, @Nullable com.yy.appbase.callback.b<Boolean> r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "path");
        b().a(r3, r4, new b(r5, r3, this));
    }

    @Override // com.yy.hiyo.channel.follow.room.a
    @NotNull
    public RoomFollowData d7(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        if (r3.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L13;
        if (g.f == false) goto L13;
        throw new RuntimeException("cid can not be empty");
    L13:
        if (this.a.containsKey(r3) == true) goto L15;
        RoomFollowData r1 = new RoomFollowData(r3);
        this.a.put(r3, r1);
    L15:
        RoomFollowData r4 = this.a.get(r3);
        Intrinsics.e(r4);
        return r4;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.follow.room.a
    public void eo(@NotNull String r3, @Nullable com.yy.appbase.callback.b<Boolean> r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        b().c(r3, new e(r4, r3, this));
    }
}
