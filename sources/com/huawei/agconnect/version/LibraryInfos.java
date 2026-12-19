package com.huawei.agconnect.version;

/* JADX INFO: loaded from: classes4.dex */
public class LibraryInfos {
    private static final LibraryInfos INSTANCE = null;
    private String libraryType;

    static {
        INSTANCE = new LibraryInfos();
    }

    LibraryInfos() {
        this.libraryType = "Java";
    }

    public static LibraryInfos getInstance() {
        return INSTANCE;
    }

    public String getLibraryType() {
        return this.libraryType;
    }

    public void registerLibraryType(String r1) {
        this.libraryType = r1;
    }
}
