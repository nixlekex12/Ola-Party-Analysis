package com.yy.hiyo.channel.component.channellist.content.viewmodel;

import androidx.lifecycle.t;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class MultiVideoViewModel extends CommonContentViewModel {

    @NotNull
    public static final a g = null;

    @NotNull
    private final t<List<String>> c;
    private int d;

    @NotNull
    private final List<String> f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public MultiVideoViewModel() {
        this.c = new t();
        this.d = -1;
        this.f = new ArrayList();
    }
}
