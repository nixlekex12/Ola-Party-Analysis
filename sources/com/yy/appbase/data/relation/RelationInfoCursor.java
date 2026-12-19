package com.yy.appbase.data.relation;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.internal.b;

/* JADX INFO: loaded from: classes5.dex */
public final class RelationInfoCursor extends Cursor<RelationInfo> {
    private static final RelationInfo_.a l = null;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private final RelationConverter k;

    @Internal
    static final class a implements b<RelationInfo> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<RelationInfo> a(Transaction r2, long r3, BoxStore r5) {
            return new RelationInfoCursor(r2, r3, r5);
        }
    }

    static {
        l = RelationInfo_.__ID_GETTER;
        m = RelationInfo_.uid.id;
        n = RelationInfo_.relation.id;
        o = RelationInfo_.path.id;
    }

    public RelationInfoCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, RelationInfo_.__INSTANCE, r10);
        this.k = new RelationConverter();
    }

    public long B(RelationInfo r22) {
        Relation r2 = r22.getRelation();
        if (r2 == null) goto L5;
        int r12 = n;
    L6:
        long r4 = this.b;
        long r6 = r22.id;
        int r9 = m;
        long r10 = r22.getUid();
        if (r12 == 0) goto L9;
        long r3 = this.k.convertToDatabaseValue2(r2).intValue();
    L10:
        long r5 = Cursor.collect004000(r4, r6, 3, r9, r10, r12, r3, o, r22.getPath(), 0, 0);
        r22.id = r5;
        return r5;
    L9:
        r3 = 0;
        goto L10
    L5:
        r12 = 0;
        goto L6
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(RelationInfo r3) {
        return w(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(RelationInfo r3) {
        return B(r3);
    }

    public long w(RelationInfo r3) {
        return l.b(r3);
    }
}
