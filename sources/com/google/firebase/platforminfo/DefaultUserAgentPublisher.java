package com.google.firebase.platforminfo;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.Dependency;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultUserAgentPublisher implements UserAgentPublisher {
    private final GlobalLibraryVersionRegistrar gamesSDKRegistrar;
    private final String javaSDKVersionUserAgent;

    DefaultUserAgentPublisher(Set<LibraryVersion> r1, GlobalLibraryVersionRegistrar r2) {
        this.javaSDKVersionUserAgent = toUserAgent(r1);
        this.gamesSDKRegistrar = r2;
    }

    public static /* synthetic */ UserAgentPublisher a(ComponentContainer r0) {
        return lambda$component$0(r0);
    }

    public static Component<UserAgentPublisher> component() {
        return Component.builder(UserAgentPublisher.class).add(Dependency.setOf(LibraryVersion.class)).factory(new a()).build();
    }

    private static /* synthetic */ UserAgentPublisher lambda$component$0(ComponentContainer r2) {
        return new DefaultUserAgentPublisher(r2.setOf(LibraryVersion.class), GlobalLibraryVersionRegistrar.getInstance());
    }

    private static String toUserAgent(Set<LibraryVersion> r3) {
        StringBuilder r0 = new StringBuilder();
        Iterator<LibraryVersion> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        LibraryVersion r1 = r4.next();
        r0.append(r1.getLibraryName());
        r0.append('/');
        r0.append(r1.getVersion());
        if (r4.hasNext() == false) goto L4;
        r0.append(' ');
        goto L4
    L9:
        return r0.toString();
    }

    @Override // com.google.firebase.platforminfo.UserAgentPublisher
    public String getUserAgent() {
        if (this.gamesSDKRegistrar.getRegisteredVersions().isEmpty() == false) goto L7;
        return this.javaSDKVersionUserAgent;
    L7:
        return this.javaSDKVersionUserAgent + ' ' + toUserAgent(this.gamesSDKRegistrar.getRegisteredVersions());
    }
}
