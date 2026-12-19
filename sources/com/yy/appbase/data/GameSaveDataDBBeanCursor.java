package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class GameSaveDataDBBeanCursor extends Cursor<GameSaveDataDBBean> {
    private static final GameSaveDataDBBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<GameSaveDataDBBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<GameSaveDataDBBean> a(Transaction r2, long r3, BoxStore r5) {
            return new GameSaveDataDBBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = GameSaveDataDBBean_.__ID_GETTER;
        l = GameSaveDataDBBean_.key.id;
        m = GameSaveDataDBBean_.value.id;
        n = GameSaveDataDBBean_.context.id;
        o = GameSaveDataDBBean_.ts.id;
    }

    public GameSaveDataDBBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, GameSaveDataDBBean_.__INSTANCE, r10);
    }

    public long B(GameSaveDataDBBean r35) {
        String r7 = r35.key;
        if (r7 == null) goto L5;
        int r6 = l;
    L6:
        String r9 = r35.value;
        if (r9 == null) goto L9;
        int r8 = m;
    L10:
        String r11 = r35.context;
        if (r11 == null) goto L13;
        int r10 = n;
    L14:
        long r1 = Cursor.collect313311(this.b, r35.id, 3, r6, r7, r8, r9, r10, r11, 0, null, o, r35.ts, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r35.id = r1;
        return r1;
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
    public /* bridge */ /* synthetic */ long h(GameSaveDataDBBean r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(GameSaveDataDBBean r3) {
        return B(r3);
    }

    public long w(GameSaveDataDBBean r3) {
        return k.b(r3);
    }
}
