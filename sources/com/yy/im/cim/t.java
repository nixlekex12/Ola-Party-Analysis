package com.yy.im.cim;

import biz.IMMsgItem;

/* JADX INFO: loaded from: classes9.dex */
public class t extends CIMProxy.h {
    private String c;
    private IMMsgItem d;

    class a implements CIMProxy.d {
        a() {
        }

        @Override // com.yy.im.cim.CIMProxy.d
        public CIMProxy.h a(byte[] r1) {
            return t.c(r1);
        }

        @Override // com.yy.im.cim.CIMProxy.d
        public byte[] b(CIMProxy.h r1) {
            return t.d((t) r1).getBytes();
        }

        public String toString() {
            return "GroupCimMsg";
        }

        @Override // com.yy.im.cim.CIMProxy.d
        public int type() {
            return 10001;
        }
    }

    public t() {
    }

    public t(IMMsgItem r1) {
        this.d = r1;
    }

    static /* synthetic */ t c(byte[] r0) {
        return e(r0);
    }

    static /* synthetic */ String d(t r0) {
        return r0.c;
    }

    private static t e(byte[] r1) {
        IMMsgItem r2 = IMMsgItem.ADAPTER.decode(r1);     // Catch: Exception -> L4
    L9:
        return new t(r2);
    L4:
        e = move-exception;
        if (com.yy.base.g.f == true) goto L11;
        com.yy.base.logger.m.e("GroupCimMsg", e);
        r2 = null;
        goto L9
    L11:
        throw new RuntimeException(e);
    }

    public static void g() {
        CIMProxy.h.b(new a());
    }

    @Override // kmm.com.hummer.im.model.chat.b
    public int a() {
        return 10001;
    }

    public IMMsgItem f() {
        return this.d;
    }

    public String toString() {
        return "GroupCimMsg:" + this.d;
    }
}
