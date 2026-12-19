package com.yy.hiyo.channel.component.invite.friendV2;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class CurrentHolderPosition {

    @NotNull
    public static final a c = null;

    @NotNull
    private static final CurrentHolderPosition d = null;
    private final int a;

    @NotNull
    private final From b;

    public static final enum From extends Enum<From> {
        private static final /* synthetic */ From[] $VALUES = null;
        public static final From DEFAULT = null;
        public static final From USER = null;

        private static final /* synthetic */ From[] $values() {
            return new From[]{DEFAULT, USER};
        }

        static {
            DEFAULT = new From("DEFAULT", 0);
            USER = new From("USER", 1);
            $VALUES = $values();
        }

        private From(String r1, int r2) {
            super(r1, r2);
        }

        public static From valueOf(String r1) {
            return (From) Enum.valueOf(From.class, r1);
        }

        public static From[] values() {
            return (From[]) $VALUES.clone();
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final CurrentHolderPosition a() {
            return CurrentHolderPosition.a();
        }
    }

    static {
        c = new a(null);
        d = new CurrentHolderPosition(0, From.DEFAULT);
    }

    public CurrentHolderPosition(int r2, @NotNull From r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.FROM);
        this.a = r2;
        this.b = r3;
    }

    public static final /* synthetic */ CurrentHolderPosition a() {
        return d;
    }

    public final int b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CurrentHolderPosition) == true) goto L8;
        return false;
    L8:
        CurrentHolderPosition r6 = (CurrentHolderPosition) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "CurrentHolderPosition(position=" + this.a + ", from=" + this.b + ')';
    }
}
