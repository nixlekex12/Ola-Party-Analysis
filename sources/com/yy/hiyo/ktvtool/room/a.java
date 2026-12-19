package com.yy.hiyo.ktvtool.room;

import com.yy.hiyo.ktvtool.base.inter.operator.d;
import com.yy.hiyo.ktvtool.base.inter.operator.e;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes8.dex */
public class a implements e {
    private e.a a;

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.room.a$a, reason: collision with other inner class name */
    class C2008a implements e.a {
        final /* synthetic */ a a;

        C2008a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.inter.operator.e.a
        public /* synthetic */ boolean a(com.yy.base.callback.a r1) {
            return d.a(this, r1);
        }
    }

    class b implements e.a {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.inter.operator.e.a
        public /* synthetic */ boolean a(com.yy.base.callback.a r1) {
            return d.a(this, r1);
        }
    }

    public a() {
        this.a = new C2008a(this);
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.operator.e
    public void e(e.a r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.operator.e
    @Nonnull
    public e.a u() {
        e.a r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new b(this);
    }
}
