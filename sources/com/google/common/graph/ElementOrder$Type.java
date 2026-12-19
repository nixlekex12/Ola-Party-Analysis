package com.google.common.graph;

/* JADX INFO: loaded from: classes2.dex */
public final enum ElementOrder$Type extends Enum<ElementOrder$Type> {
    private static final /* synthetic */ ElementOrder$Type[] $VALUES = null;
    public static final ElementOrder$Type INSERTION = null;
    public static final ElementOrder$Type SORTED = null;
    public static final ElementOrder$Type STABLE = null;
    public static final ElementOrder$Type UNORDERED = null;

    private static /* synthetic */ ElementOrder$Type[] $values() {
        return new ElementOrder$Type[]{UNORDERED, STABLE, INSERTION, SORTED};
    }

    static {
        UNORDERED = new ElementOrder$Type("UNORDERED", 0);
        STABLE = new ElementOrder$Type("STABLE", 1);
        INSERTION = new ElementOrder$Type("INSERTION", 2);
        SORTED = new ElementOrder$Type("SORTED", 3);
        $VALUES = $values();
    }

    private ElementOrder$Type(String r1, int r2) {
        super(r1, r2);
    }

    public static ElementOrder$Type valueOf(String r1) {
        return (ElementOrder$Type) Enum.valueOf(ElementOrder$Type.class, r1);
    }

    public static ElementOrder$Type[] values() {
        return (ElementOrder$Type[]) $VALUES.clone();
    }
}
