package com.yy.hiyo.channel.creator.seat.chat;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a c = null;
    private final int a;

    @NotNull
    private final List<Integer> b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public b(int r1) {
        this.a = r1;
        this.b = new ArrayList();
    }

    @NotNull
    public final List<Integer> a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }
}
