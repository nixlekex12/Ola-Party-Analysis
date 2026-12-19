package com.google.firebase.platforminfo;

import android.content.Context;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.Dependency;

/* JADX INFO: loaded from: classes2.dex */
public class LibraryVersionComponent {

    public interface VersionExtractor<T> {
        String extract(T r1);
    }

    private LibraryVersionComponent() {
    }

    public static /* synthetic */ LibraryVersion a(String r0, VersionExtractor r1, ComponentContainer r2) {
        return lambda$fromContext$0(r0, r1, r2);
    }

    public static Component<?> create(String r0, String r1) {
        return Component.intoSet(LibraryVersion.create(r0, r1), LibraryVersion.class);
    }

    public static Component<?> fromContext(final String r2, final VersionExtractor<Context> r3) {
        return Component.intoSetBuilder(LibraryVersion.class).add(Dependency.required(Context.class)).factory(new b(r2, r3)).build();
    }

    private static /* synthetic */ LibraryVersion lambda$fromContext$0(String r1, VersionExtractor r2, ComponentContainer r3) {
        return LibraryVersion.create(r1, r2.extract((Context) r3.get(Context.class)));
    }
}
