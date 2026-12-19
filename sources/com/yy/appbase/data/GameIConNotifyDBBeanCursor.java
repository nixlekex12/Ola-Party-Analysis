package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class GameIConNotifyDBBeanCursor extends Cursor<GameIConNotifyDBBean> {
    private static final GameIConNotifyDBBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;
    private static final int r = 0;
    private static final int s = 0;
    private static final int t = 0;
    private static final int u = 0;
    private static final int v = 0;
    private static final int w = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<GameIConNotifyDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<GameIConNotifyDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new GameIConNotifyDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = GameIConNotifyDBBean_.__ID_GETTER;
        l = GameIConNotifyDBBean_.seq.id;
        m = GameIConNotifyDBBean_.gameId.id;
        n = GameIConNotifyDBBean_.iconUrl.id;
        o = GameIConNotifyDBBean_.content.id;
        p = GameIConNotifyDBBean_.priority.id;
        q = GameIConNotifyDBBean_.startTs.id;
        r = GameIConNotifyDBBean_.endTs.id;
        s = GameIConNotifyDBBean_.hasRead.id;
        t = GameIConNotifyDBBean_.notifySendTime.id;
        u = GameIConNotifyDBBean_.limit.id;
        v = GameIConNotifyDBBean_.key.id;
        w = GameIConNotifyDBBean_.intervalLimit.id;
    }

    public GameIConNotifyDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, GameIConNotifyDBBean_.__INSTANCE, r10);
    }

    public long B(GameIConNotifyDBBean r67) {
        String r8 = r67.seq;
        if (r8 == null) goto L5;
        int r7 = l;
    L6:
        String r10 = r67.gameId;
        if (r10 == null) goto L9;
        int r9 = m;
    L10:
        String r12 = r67.iconUrl;
        if (r12 == null) goto L13;
        int r11 = n;
    L14:
        String r14 = r67.content;
        if (r14 == null) goto L17;
        int r13 = o;
    L18:
        Cursor.collect400000(this.b, 0, 1, r7, r8, r9, r10, r11, r12, r13, r14);
        String r2 = r67.key;
        if (r2 == null) goto L21;
        int r21 = v;
    L22:
        Cursor.collect313311(this.b, 0, 0, r21, r2, 0, null, 0, null, 0, null, q, r67.startTs, r, r67.endTs, t, r67.notifySendTime, p, r67.priority, u, r67.limit, w, r67.intervalLimit, 0, 0.0f, 0, 0.0d);
        long r3 = this.b;
        long r4 = r67.id;
        int r54 = s;
        if (r67.hasRead == false) goto L25;
        long r6 = 1;
    L26:
        long r5 = Cursor.collect004000(r3, r4, 2, r54, r6, 0, 0, 0, 0, 0, 0);
        r67.id = r5;
        return r5;
    L25:
        r6 = 0;
        goto L26
    L21:
        r21 = 0;
        goto L22
    L17:
        r13 = 0;
        goto L18
    L13:
        r11 = 0;
        goto L14
    L9:
        r9 = 0;
        goto L10
    L5:
        r7 = 0;
        goto L6
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(GameIConNotifyDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(GameIConNotifyDBBean r3) {
        return B(r3);
    }

    public long w(GameIConNotifyDBBean r3) {
        return k.b(r3);
    }
}
