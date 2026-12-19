package com.yy.hiyo.app.web.grace;

/* JADX INFO: loaded from: classes5.dex */
public final enum IWebResType extends Enum<IWebResType> {
    private static final /* synthetic */ IWebResType[] $VALUES = null;
    public static final IWebResType HTML_FILE = null;
    public static final IWebResType HTTP = null;
    public static final IWebResType IMAGE = null;
    public static final IWebResType RES_FILE = null;
    public static final IWebResType SVGA = null;
    public static final IWebResType UNSUPPORT = null;

    private static final /* synthetic */ IWebResType[] $values() {
        return new IWebResType[]{SVGA, IMAGE, HTTP, HTML_FILE, RES_FILE, UNSUPPORT};
    }

    static {
        SVGA = new IWebResType("SVGA", 0);
        IMAGE = new IWebResType("IMAGE", 1);
        HTTP = new IWebResType("HTTP", 2);
        HTML_FILE = new IWebResType("HTML_FILE", 3);
        RES_FILE = new IWebResType("RES_FILE", 4);
        UNSUPPORT = new IWebResType("UNSUPPORT", 5);
        $VALUES = $values();
    }

    private IWebResType(String r1, int r2) {
        super(r1, r2);
    }

    public static IWebResType valueOf(String r1) {
        return (IWebResType) Enum.valueOf(IWebResType.class, r1);
    }

    public static IWebResType[] values() {
        return (IWebResType[]) $VALUES.clone();
    }
}
