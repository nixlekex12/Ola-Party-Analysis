package com.google.android.datatransport.runtime.dagger.internal;

import com.google.android.datatransport.runtime.dagger.MembersInjector;

/* JADX INFO: loaded from: classes2.dex */
public final class MembersInjectors {

    private static final enum NoOpMembersInjector extends Enum<NoOpMembersInjector> implements MembersInjector<Object> {
        private static final /* synthetic */ NoOpMembersInjector[] $VALUES = null;
        public static final NoOpMembersInjector INSTANCE = null;

        static {
            NoOpMembersInjector r0 = new NoOpMembersInjector("INSTANCE", 0);
            INSTANCE = r0;
            $VALUES = new NoOpMembersInjector[]{r0};
        }

        private NoOpMembersInjector(String r1, int r2) {
            super(r1, r2);
        }

        public static NoOpMembersInjector valueOf(String r1) {
            return (NoOpMembersInjector) Enum.valueOf(NoOpMembersInjector.class, r1);
        }

        public static NoOpMembersInjector[] values() {
            return (NoOpMembersInjector[]) $VALUES.clone();
        }

        @Override // com.google.android.datatransport.runtime.dagger.MembersInjector
        public void injectMembers(Object r2) {
            Preconditions.checkNotNull(r2, "Cannot inject members into a null reference");
        }
    }

    private MembersInjectors() {
    }

    public static <T> MembersInjector<T> noOp() {
        return NoOpMembersInjector.INSTANCE;
    }
}
