package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class GamePlayInfoDBBeanCursor extends Cursor<GamePlayInfoDBBean> {
    private static final GamePlayInfoDBBean_.a k = null;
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
    static final class a implements io.objectbox.internal.b<GamePlayInfoDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<GamePlayInfoDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new GamePlayInfoDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = GamePlayInfoDBBean_.__ID_GETTER;
        l = GamePlayInfoDBBean_.gameId.id;
        m = GamePlayInfoDBBean_.startTs.id;
        n = GamePlayInfoDBBean_.endTs.id;
        o = GamePlayInfoDBBean_.gamingTs.id;
        p = GamePlayInfoDBBean_.gameMode.id;
        q = GamePlayInfoDBBean_.from.id;
        r = GamePlayInfoDBBean_.uid.id;
        s = GamePlayInfoDBBean_.ext.id;
        t = GamePlayInfoDBBean_.lastVersion.id;
    }

    public GamePlayInfoDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, GamePlayInfoDBBean_.__INSTANCE, r10);
    }

    public long B(GamePlayInfoDBBean r53) {
        String r8 = r53.gameId;
        if (r8 == null) goto L5;
        int r7 = l;
    L6:
        String r10 = r53.ext;
        if (r10 == null) goto L9;
        int r9 = s;
    L10:
        String r12 = r53.lastVersion;
        if (r12 == null) goto L13;
        int r11 = t;
    L14:
        Cursor.collect313311(this.b, 0, 1, r7, r8, r9, r10, r11, r12, 0, null, m, r53.startTs, n, r53.endTs, o, r53.gamingTs, p, r53.gameMode, q, r53.from, 0, 0, 0, 0.0f, 0, 0.0d);
        long r2 = Cursor.collect004000(this.b, r53.id, 2, r, r53.uid, 0, 0, 0, 0, 0, 0);
        r53.id = r2;
        return r2;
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
    public /* bridge */ /* synthetic */ long h(GamePlayInfoDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(GamePlayInfoDBBean r3) {
        return B(r3);
    }

    public long w(GamePlayInfoDBBean r3) {
        return k.b(r3);
    }
}
