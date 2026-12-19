package com.google.firebase.platforminfo;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class GlobalLibraryVersionRegistrar {
    private static volatile GlobalLibraryVersionRegistrar INSTANCE;
    private final Set<LibraryVersion> infos;

    GlobalLibraryVersionRegistrar() {
        this.infos = new HashSet();
    }

    public static GlobalLibraryVersionRegistrar getInstance() {
        GlobalLibraryVersionRegistrar r0 = INSTANCE;
        if (r0 == null) goto L5;
    L14:
        return r0;
    L5:
        monitor-enter(GlobalLibraryVersionRegistrar.class);
        r0 = INSTANCE;     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new GlobalLibraryVersionRegistrar();     // Catch: Throwable -> L11
        INSTANCE = r0;     // Catch: Throwable -> L11
    L9:
        monitor-exit(GlobalLibraryVersionRegistrar.class);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    Set<LibraryVersion> getRegisteredVersions() {
        Set<LibraryVersion> r0 = this.infos;
        monitor-enter(r0);
        Set<LibraryVersion> r1 = Collections.unmodifiableSet(this.infos);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public void registerVersion(String r3, String r4) {
        Set<LibraryVersion> r0 = this.infos;
        monitor-enter(r0);
        this.infos.add(LibraryVersion.create(r3, r4));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
