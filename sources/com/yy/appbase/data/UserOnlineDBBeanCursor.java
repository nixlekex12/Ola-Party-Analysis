package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class UserOnlineDBBeanCursor extends Cursor<UserOnlineDBBean> {
    private static final UserOnlineDBBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;
    private static final int r = 0;
    private static final int s = 0;
    private static final int t = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<UserOnlineDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<UserOnlineDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new UserOnlineDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = UserOnlineDBBean_.__ID_GETTER;
        l = UserOnlineDBBean_.uid.id;
        m = UserOnlineDBBean_.isOnline.id;
        n = UserOnlineDBBean_.isBackground.id;
        o = UserOnlineDBBean_.isInGame.id;
        p = UserOnlineDBBean_.gameId.id;
        q = UserOnlineDBBean_.isInRoom.id;
        r = UserOnlineDBBean_.channelId.id;
        s = UserOnlineDBBean_.channelPlugin.id;
        t = UserOnlineDBBean_.updateTimestamp.id;
    }

    public UserOnlineDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, UserOnlineDBBean_.__INSTANCE, r10);
    }

    public long B(UserOnlineDBBean r38) {
        String r7 = r38.getGameId();
        if (r7 == null) goto L5;
        int r6 = p;
    L6:
        String r9 = r38.getChannelId();
        if (r9 == null) goto L9;
        int r8 = r;
    L10:
        String r11 = r38.getChannelPlugin();
        if (r11 == null) goto L13;
        int r10 = s;
    L14:
        long r1 = this.b;
        long r3 = r38.id;
        int r14 = l;
        long r13 = r38.uid;
        int r18 = t;
        long r19 = r38.getUpdateTimestamp();
        int r21 = m;
        if (r38.isOnline() == false) goto L17;
        long r22 = 1;
    L18:
        int r24 = n;
        boolean r25 = r38.isBackground();
        int r26 = o;
        boolean r27 = r38.isInGame();
        int r28 = q;
        boolean r34 = r38.isInRoom();
        long r2 = Cursor.collect313311(r1, r3, 3, r6, r7, r8, r9, r10, r11, 0, null, r14, r13, r18, r19, r21, r22, r24, r25 ? 1 : 0, r26, r27 ? 1 : 0, r28, r34 ? 1 : 0, 0, 0.0f, 0, 0.0d);
        r38.id = r2;
        return r2;
    L17:
        r22 = 0;
        goto L18
    L13:
        r10 = 0;
        goto L14
    L9:
        r8 = 0;
        goto L10
    L5:
        r6 = 0;
        goto L6
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(UserOnlineDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(UserOnlineDBBean r3) {
        return B(r3);
    }

    public long w(UserOnlineDBBean r3) {
        return k.b(r3);
    }
}
