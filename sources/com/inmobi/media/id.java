package com.inmobi.media;

/* JADX INFO: loaded from: classes4.dex */
public final enum id extends Enum<id> {
    public static final id a = null;
    public static final id b = null;
    public static final /* synthetic */ id[] c = null;

    static {
        id r0 = new id("SDK", 0);
        a = r0;
        id r1 = new id("TEMPLATE", 1);
        b = r1;
        c = new id[]{r0, r1};
    }

    public id(String r1, int r2) {
        super(r1, r2);
    }

    public static id valueOf(String r1) {
        return (id) Enum.valueOf(id.class, r1);
    }

    public static id[] values() {
        return (id[]) c.clone();
    }
}
